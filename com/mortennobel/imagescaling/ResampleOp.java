/*     */ package com.mortennobel.imagescaling;
/*     */ 
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ResampleOp
/*     */   extends AdvancedResizeOp
/*     */ {
/*  23 */   private final int MAX_CHANNEL_VALUE = 255;
/*     */   private int nrChannels;
/*     */   private int srcWidth;
/*     */   private int srcHeight;
/*     */   private int dstWidth;
/*     */   private int dstHeight;
/*     */   private SubSamplingData horizontalSubsamplingData;
/*     */   private SubSamplingData verticalSubsamplingData;
/*     */   private int processedItems;
/*     */   private float totalItems;
/*     */   
/*     */   static class SubSamplingData { private final int[] arrN;
/*     */     private final int[] arrPixel;
/*     */     
/*     */     private SubSamplingData(int[] arrN, int[] arrPixel, float[] arrWeight, int numContributors) {
/*  38 */       this.arrN = arrN;
/*  39 */       this.arrPixel = arrPixel;
/*  40 */       this.arrWeight = arrWeight;
/*  41 */       this.numContributors = numContributors;
/*     */     }
/*     */     private final float[] arrWeight; private final int numContributors;
/*     */     
/*     */     public int getNumContributors() {
/*  46 */       return this.numContributors;
/*     */     }
/*     */     
/*     */     public int[] getArrN() {
/*  50 */       return this.arrN;
/*     */     }
/*     */     
/*     */     public int[] getArrPixel() {
/*  54 */       return this.arrPixel;
/*     */     }
/*     */     
/*     */     public float[] getArrWeight() {
/*  58 */       return this.arrWeight;
/*     */     } }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  68 */   private int numberOfThreads = Runtime.getRuntime().availableProcessors();
/*     */   
/*  70 */   private AtomicInteger multipleInvocationLock = new AtomicInteger();
/*     */   
/*  72 */   private ResampleFilter filter = ResampleFilters.getLanczos3Filter();
/*     */ 
/*     */   
/*     */   public ResampleOp(int destWidth, int destHeight) {
/*  76 */     this(DimensionConstrain.createAbsolutionDimension(destWidth, destHeight));
/*     */   }
/*     */   
/*     */   public ResampleOp(DimensionConstrain dimensionConstrain) {
/*  80 */     super(dimensionConstrain);
/*     */   }
/*     */   
/*     */   public ResampleFilter getFilter() {
/*  84 */     return this.filter;
/*     */   }
/*     */   
/*     */   public void setFilter(ResampleFilter filter) {
/*  88 */     this.filter = filter;
/*     */   }
/*     */   
/*     */   public int getNumberOfThreads() {
/*  92 */     return this.numberOfThreads;
/*     */   }
/*     */   
/*     */   public void setNumberOfThreads(int numberOfThreads) {
/*  96 */     this.numberOfThreads = numberOfThreads;
/*     */   }
/*     */   public BufferedImage doFilter(BufferedImage srcImg, BufferedImage dest, int dstWidth, int dstHeight) {
/*     */     BufferedImage out;
/* 100 */     this.dstWidth = dstWidth;
/* 101 */     this.dstHeight = dstHeight;
/*     */     
/* 103 */     if (dstWidth < 3 || dstHeight < 3) {
/* 104 */       throw new RuntimeException("Error doing rescale. Target size was " + dstWidth + "x" + dstHeight + " but must be at least 3x3.");
/*     */     }
/*     */     
/* 107 */     assert this.multipleInvocationLock.incrementAndGet() == 1 : "Multiple concurrent invocations detected";
/*     */     
/* 109 */     if (srcImg.getType() == 12 || srcImg.getType() == 13 || srcImg.getType() == 0)
/*     */     {
/*     */       
/* 112 */       srcImg = ImageUtils.convert(srcImg, srcImg.getColorModel().hasAlpha() ? 6 : 5);
/*     */     }
/*     */     
/* 115 */     this.nrChannels = ImageUtils.nrChannels(srcImg);
/* 116 */     assert this.nrChannels > 0;
/* 117 */     this.srcWidth = srcImg.getWidth();
/* 118 */     this.srcHeight = srcImg.getHeight();
/*     */     
/* 120 */     byte[][] workPixels = new byte[this.srcHeight][dstWidth * this.nrChannels];
/*     */     
/* 122 */     this.processedItems = 0;
/* 123 */     this.totalItems = (this.srcHeight + dstWidth);
/*     */ 
/*     */     
/* 126 */     this.horizontalSubsamplingData = createSubSampling(this.filter, this.srcWidth, dstWidth);
/* 127 */     this.verticalSubsamplingData = createSubSampling(this.filter, this.srcHeight, dstHeight);
/*     */ 
/*     */     
/* 130 */     final BufferedImage scrImgCopy = srcImg;
/* 131 */     final byte[][] workPixelsCopy = workPixels;
/* 132 */     Thread[] threads = new Thread[this.numberOfThreads - 1];
/* 133 */     for (int i = 1; i < this.numberOfThreads; i++) {
/* 134 */       final int finalI = i;
/* 135 */       threads[i - 1] = new Thread(new Runnable() {
/*     */             public void run() {
/* 137 */               ResampleOp.this.horizontallyFromSrcToWork(scrImgCopy, workPixelsCopy, finalI, ResampleOp.this.numberOfThreads);
/*     */             }
/*     */           });
/* 140 */       threads[i - 1].start();
/*     */     } 
/* 142 */     horizontallyFromSrcToWork(scrImgCopy, workPixelsCopy, 0, this.numberOfThreads);
/* 143 */     waitForAllThreads(threads);
/*     */     
/* 145 */     byte[] outPixels = new byte[dstWidth * dstHeight * this.nrChannels];
/*     */ 
/*     */ 
/*     */     
/* 149 */     final byte[] outPixelsCopy = outPixels;
/* 150 */     for (int j = 1; j < this.numberOfThreads; j++) {
/* 151 */       final int finalI = j;
/* 152 */       threads[j - 1] = new Thread(new Runnable() {
/*     */             public void run() {
/* 154 */               ResampleOp.this.verticalFromWorkToDst(workPixelsCopy, outPixelsCopy, finalI, ResampleOp.this.numberOfThreads);
/*     */             }
/*     */           });
/* 157 */       threads[j - 1].start();
/*     */     } 
/* 159 */     verticalFromWorkToDst(workPixelsCopy, outPixelsCopy, 0, this.numberOfThreads);
/* 160 */     waitForAllThreads(threads);
/*     */ 
/*     */     
/* 163 */     workPixels = (byte[][])null;
/*     */     
/* 165 */     if (dest != null && dstWidth == dest.getWidth() && dstHeight == dest.getHeight()) {
/* 166 */       out = dest;
/* 167 */       int nrDestChannels = ImageUtils.nrChannels(dest);
/* 168 */       if (nrDestChannels != this.nrChannels) {
/* 169 */         String errorMgs = String.format("Destination image must be compatible width source image. Source image had %d channels destination image had %d channels", new Object[] { Integer.valueOf(this.nrChannels), Integer.valueOf(nrDestChannels) });
/* 170 */         throw new RuntimeException(errorMgs);
/*     */       } 
/*     */     } else {
/* 173 */       out = new BufferedImage(dstWidth, dstHeight, getResultBufferedImageType(srcImg));
/*     */     } 
/*     */     
/* 176 */     ImageUtils.setBGRPixels(outPixels, out, 0, 0, dstWidth, dstHeight);
/*     */     
/* 178 */     assert this.multipleInvocationLock.decrementAndGet() == 0 : "Multiple concurrent invocations detected";
/*     */     
/* 180 */     return out;
/*     */   }
/*     */   
/*     */   private void waitForAllThreads(Thread[] threads) {
/*     */     try {
/* 185 */       for (Thread t : threads) {
/* 186 */         t.join(Long.MAX_VALUE);
/*     */       }
/* 188 */     } catch (InterruptedException e) {
/* 189 */       Thread.currentThread().interrupt();
/* 190 */       throw new RuntimeException(e);
/*     */     }  } static SubSamplingData createSubSampling(ResampleFilter filter, int srcSize, int dstSize) {
/*     */     int numContributors;
/*     */     float[] arrWeight;
/*     */     int[] arrPixel;
/* 195 */     float scale = dstSize / srcSize;
/* 196 */     int[] arrN = new int[dstSize];
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 201 */     float fwidth = filter.getSamplingRadius();
/*     */     
/* 203 */     float centerOffset = 0.5F / scale;
/*     */     
/* 205 */     if (scale < 1.0F) {
/* 206 */       float width = fwidth / scale;
/* 207 */       numContributors = (int)(width * 2.0F + 2.0F);
/* 208 */       arrWeight = new float[dstSize * numContributors];
/* 209 */       arrPixel = new int[dstSize * numContributors];
/*     */       
/* 211 */       float fNormFac = (float)(1.0D / Math.ceil(width) / fwidth);
/*     */       
/* 213 */       for (int i = 0; i < dstSize; i++) {
/* 214 */         int subindex = i * numContributors;
/* 215 */         float center = i / scale + centerOffset;
/* 216 */         int left = (int)Math.floor((center - width));
/* 217 */         int right = (int)Math.ceil((center + width));
/* 218 */         for (int j = left; j <= right; j++) {
/*     */           
/* 220 */           float weight = filter.apply((center - j) * fNormFac);
/*     */           
/* 222 */           if (weight != 0.0F) {
/*     */             int n;
/*     */ 
/*     */             
/* 226 */             if (j < 0) {
/* 227 */               n = -j;
/* 228 */             } else if (j >= srcSize) {
/* 229 */               n = srcSize - j + srcSize - 1;
/*     */             } else {
/* 231 */               n = j;
/*     */             } 
/* 233 */             int m = arrN[i];
/*     */             
/* 235 */             arrN[i] = arrN[i] + 1;
/* 236 */             if (n < 0 || n >= srcSize) {
/* 237 */               weight = 0.0F;
/*     */             }
/* 239 */             arrPixel[subindex + m] = n;
/* 240 */             arrWeight[subindex + m] = weight;
/*     */           } 
/*     */         } 
/* 243 */         int max = arrN[i];
/* 244 */         float tot = 0.0F; int k;
/* 245 */         for (k = 0; k < max; k++)
/* 246 */           tot += arrWeight[subindex + k]; 
/* 247 */         if (tot != 0.0F) {
/* 248 */           for (k = 0; k < max; k++) {
/* 249 */             arrWeight[subindex + k] = arrWeight[subindex + k] / tot;
/*     */           }
/*     */         }
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 256 */       numContributors = (int)(fwidth * 2.0F + 1.0F);
/* 257 */       arrWeight = new float[dstSize * numContributors];
/* 258 */       arrPixel = new int[dstSize * numContributors];
/*     */       
/* 260 */       for (int i = 0; i < dstSize; i++) {
/* 261 */         int subindex = i * numContributors;
/* 262 */         float center = i / scale + centerOffset;
/* 263 */         int left = (int)Math.floor((center - fwidth));
/* 264 */         int right = (int)Math.ceil((center + fwidth));
/* 265 */         for (int j = left; j <= right; j++) {
/* 266 */           float weight = filter.apply(center - j);
/* 267 */           if (weight != 0.0F) {
/*     */             int n;
/*     */ 
/*     */             
/* 271 */             if (j < 0) {
/* 272 */               n = -j;
/* 273 */             } else if (j >= srcSize) {
/* 274 */               n = srcSize - j + srcSize - 1;
/*     */             } else {
/* 276 */               n = j;
/*     */             } 
/* 278 */             int m = arrN[i];
/* 279 */             arrN[i] = arrN[i] + 1;
/* 280 */             if (n < 0 || n >= srcSize) {
/* 281 */               weight = 0.0F;
/*     */             }
/* 283 */             arrPixel[subindex + m] = n;
/* 284 */             arrWeight[subindex + m] = weight;
/*     */           } 
/*     */         } 
/* 287 */         int max = arrN[i];
/* 288 */         float tot = 0.0F; int k;
/* 289 */         for (k = 0; k < max; k++)
/* 290 */           tot += arrWeight[subindex + k]; 
/* 291 */         assert tot != 0.0F : "should never happen except bug in filter";
/* 292 */         if (tot != 0.0F)
/* 293 */           for (k = 0; k < max; k++) {
/* 294 */             arrWeight[subindex + k] = arrWeight[subindex + k] / tot;
/*     */           } 
/*     */       } 
/*     */     } 
/* 298 */     return new SubSamplingData(arrN, arrPixel, arrWeight, numContributors);
/*     */   }
/*     */   
/*     */   private void verticalFromWorkToDst(byte[][] workPixels, byte[] outPixels, int start, int delta) {
/* 302 */     if (this.nrChannels == 1) {
/* 303 */       verticalFromWorkToDstGray(workPixels, outPixels, start, this.numberOfThreads);
/*     */       return;
/*     */     } 
/* 306 */     boolean useChannel3 = (this.nrChannels > 3); int x;
/* 307 */     for (x = start; x < this.dstWidth; x += delta) {
/*     */       
/* 309 */       int xLocation = x * this.nrChannels;
/* 310 */       for (int y = this.dstHeight - 1; y >= 0; y--) {
/*     */         
/* 312 */         int yTimesNumContributors = y * this.verticalSubsamplingData.numContributors;
/* 313 */         int max = this.verticalSubsamplingData.arrN[y];
/* 314 */         int sampleLocation = (y * this.dstWidth + x) * this.nrChannels;
/*     */ 
/*     */         
/* 317 */         float sample0 = 0.0F;
/* 318 */         float sample1 = 0.0F;
/* 319 */         float sample2 = 0.0F;
/* 320 */         float sample3 = 0.0F;
/* 321 */         int index = yTimesNumContributors;
/* 322 */         for (int j = max - 1; j >= 0; j--) {
/* 323 */           int valueLocation = this.verticalSubsamplingData.arrPixel[index];
/* 324 */           float arrWeight = this.verticalSubsamplingData.arrWeight[index];
/* 325 */           sample0 += (workPixels[valueLocation][xLocation] & 0xFF) * arrWeight;
/* 326 */           sample1 += (workPixels[valueLocation][xLocation + 1] & 0xFF) * arrWeight;
/* 327 */           sample2 += (workPixels[valueLocation][xLocation + 2] & 0xFF) * arrWeight;
/* 328 */           if (useChannel3) {
/* 329 */             sample3 += (workPixels[valueLocation][xLocation + 3] & 0xFF) * arrWeight;
/*     */           }
/*     */           
/* 332 */           index++;
/*     */         } 
/*     */         
/* 335 */         outPixels[sampleLocation] = toByte(sample0);
/* 336 */         outPixels[sampleLocation + 1] = toByte(sample1);
/* 337 */         outPixels[sampleLocation + 2] = toByte(sample2);
/* 338 */         if (useChannel3) {
/* 339 */           outPixels[sampleLocation + 3] = toByte(sample3);
/*     */         }
/*     */       } 
/*     */       
/* 343 */       this.processedItems++;
/* 344 */       if (start == 0)
/* 345 */         setProgress(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void verticalFromWorkToDstGray(byte[][] workPixels, byte[] outPixels, int start, int delta) {
/*     */     int x;
/* 351 */     for (x = start; x < this.dstWidth; x += delta) {
/*     */       
/* 353 */       int xLocation = x;
/* 354 */       for (int y = this.dstHeight - 1; y >= 0; y--) {
/*     */         
/* 356 */         int yTimesNumContributors = y * this.verticalSubsamplingData.numContributors;
/* 357 */         int max = this.verticalSubsamplingData.arrN[y];
/* 358 */         int sampleLocation = y * this.dstWidth + x;
/*     */ 
/*     */         
/* 361 */         float sample0 = 0.0F;
/* 362 */         int index = yTimesNumContributors;
/* 363 */         for (int j = max - 1; j >= 0; j--) {
/* 364 */           int valueLocation = this.verticalSubsamplingData.arrPixel[index];
/* 365 */           float arrWeight = this.verticalSubsamplingData.arrWeight[index];
/* 366 */           sample0 += (workPixels[valueLocation][xLocation] & 0xFF) * arrWeight;
/*     */           
/* 368 */           index++;
/*     */         } 
/*     */         
/* 371 */         outPixels[sampleLocation] = toByte(sample0);
/*     */       } 
/* 373 */       this.processedItems++;
/* 374 */       if (start == 0) {
/* 375 */         setProgress();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void horizontallyFromSrcToWork(BufferedImage srcImg, byte[][] workPixels, int start, int delta) {
/* 386 */     if (this.nrChannels == 1) {
/* 387 */       horizontallyFromSrcToWorkGray(srcImg, workPixels, start, delta);
/*     */       return;
/*     */     } 
/* 390 */     int[] tempPixels = new int[this.srcWidth];
/* 391 */     byte[] srcPixels = new byte[this.srcWidth * this.nrChannels];
/* 392 */     boolean useChannel3 = (this.nrChannels > 3);
/*     */     
/*     */     int k;
/* 395 */     for (k = start; k < this.srcHeight; k += delta) {
/*     */       
/* 397 */       ImageUtils.getPixelsBGR(srcImg, k, this.srcWidth, srcPixels, tempPixels);
/*     */       
/* 399 */       for (int i = this.dstWidth - 1; i >= 0; i--) {
/*     */         
/* 401 */         int sampleLocation = i * this.nrChannels;
/* 402 */         int max = this.horizontalSubsamplingData.arrN[i];
/*     */         
/* 404 */         float sample0 = 0.0F;
/* 405 */         float sample1 = 0.0F;
/* 406 */         float sample2 = 0.0F;
/* 407 */         float sample3 = 0.0F;
/* 408 */         int index = i * this.horizontalSubsamplingData.numContributors;
/* 409 */         for (int j = max - 1; j >= 0; j--) {
/* 410 */           float arrWeight = this.horizontalSubsamplingData.arrWeight[index];
/* 411 */           int pixelIndex = this.horizontalSubsamplingData.arrPixel[index] * this.nrChannels;
/*     */           
/* 413 */           sample0 += (srcPixels[pixelIndex] & 0xFF) * arrWeight;
/* 414 */           sample1 += (srcPixels[pixelIndex + 1] & 0xFF) * arrWeight;
/* 415 */           sample2 += (srcPixels[pixelIndex + 2] & 0xFF) * arrWeight;
/* 416 */           if (useChannel3) {
/* 417 */             sample3 += (srcPixels[pixelIndex + 3] & 0xFF) * arrWeight;
/*     */           }
/* 419 */           index++;
/*     */         } 
/*     */         
/* 422 */         workPixels[k][sampleLocation] = toByte(sample0);
/* 423 */         workPixels[k][sampleLocation + 1] = toByte(sample1);
/* 424 */         workPixels[k][sampleLocation + 2] = toByte(sample2);
/* 425 */         if (useChannel3) {
/* 426 */           workPixels[k][sampleLocation + 3] = toByte(sample3);
/*     */         }
/*     */       } 
/* 429 */       this.processedItems++;
/* 430 */       if (start == 0) {
/* 431 */         setProgress();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void horizontallyFromSrcToWorkGray(BufferedImage srcImg, byte[][] workPixels, int start, int delta) {
/* 442 */     int[] tempPixels = new int[this.srcWidth];
/* 443 */     byte[] srcPixels = new byte[this.srcWidth];
/*     */     int k;
/* 445 */     for (k = start; k < this.srcHeight; k += delta) {
/*     */       
/* 447 */       ImageUtils.getPixelsBGR(srcImg, k, this.srcWidth, srcPixels, tempPixels);
/*     */       
/* 449 */       for (int i = this.dstWidth - 1; i >= 0; i--) {
/*     */         
/* 451 */         int sampleLocation = i;
/* 452 */         int max = this.horizontalSubsamplingData.arrN[i];
/*     */         
/* 454 */         float sample0 = 0.0F;
/* 455 */         int index = i * this.horizontalSubsamplingData.numContributors;
/* 456 */         for (int j = max - 1; j >= 0; j--) {
/* 457 */           float arrWeight = this.horizontalSubsamplingData.arrWeight[index];
/* 458 */           int pixelIndex = this.horizontalSubsamplingData.arrPixel[index];
/*     */           
/* 460 */           sample0 += (srcPixels[pixelIndex] & 0xFF) * arrWeight;
/* 461 */           index++;
/*     */         } 
/*     */         
/* 464 */         workPixels[k][sampleLocation] = toByte(sample0);
/*     */       } 
/* 466 */       this.processedItems++;
/* 467 */       if (start == 0) {
/* 468 */         setProgress();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private byte toByte(float f) {
/* 474 */     if (f < 0.0F) {
/* 475 */       return 0;
/*     */     }
/* 477 */     if (f > 255.0F) {
/* 478 */       return -1;
/*     */     }
/* 480 */     return (byte)(int)(f + 0.5F);
/*     */   }
/*     */   
/*     */   private void setProgress() {
/* 484 */     fireProgressChanged(this.processedItems / this.totalItems);
/*     */   }
/*     */   
/*     */   protected int getResultBufferedImageType(BufferedImage srcImg) {
/* 488 */     return (this.nrChannels == 3) ? 5 : ((this.nrChannels == 4) ? 6 : ((srcImg.getSampleModel().getDataType() == 1) ? 11 : 10));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\ResampleOp.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */