/*     */ package com.mortennobel.imagescaling.experimental;
/*     */ 
/*     */ import com.mortennobel.imagescaling.AdvancedResizeOp;
/*     */ import com.mortennobel.imagescaling.DimensionConstrain;
/*     */ import com.mortennobel.imagescaling.ImageUtils;
/*     */ import com.mortennobel.imagescaling.ResampleFilter;
/*     */ import com.mortennobel.imagescaling.ResampleFilters;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.util.BitSet;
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
/*     */ public class ResampleOpSingleThread
/*     */   extends AdvancedResizeOp
/*     */ {
/*  25 */   private final int MAX_CHANNEL_VALUE = 255;
/*     */   private int nrChannels;
/*     */   private int srcWidth;
/*     */   private int srcHeight;
/*     */   private int dstWidth;
/*     */   private int dstHeight;
/*     */   private SubSamplingData horizontalSubsamplingData;
/*     */   private SubSamplingData verticalSubsamplingData;
/*     */   private int processedItems;
/*     */   private int totalItems;
/*     */   
/*     */   private class SubSamplingData {
/*     */     private final int[] arrN;
/*     */     private final int[] arrPixel;
/*     */     
/*     */     private SubSamplingData(int[] arrN, int[] arrPixel, float[] arrWeight, int numContributors, float width) {
/*  41 */       this.arrN = arrN;
/*  42 */       this.arrPixel = arrPixel;
/*  43 */       this.arrWeight = arrWeight;
/*  44 */       this.numContributors = numContributors;
/*  45 */       this.width = width;
/*     */     }
/*     */ 
/*     */     
/*     */     private final float[] arrWeight;
/*     */     
/*     */     private final int numContributors;
/*     */     
/*     */     private final float width;
/*     */   }
/*  55 */   private ResampleFilter filter = ResampleFilters.getLanczos3Filter();
/*     */   
/*     */   public ResampleOpSingleThread(int destWidth, int destHeight) {
/*  58 */     super(DimensionConstrain.createAbsolutionDimension(destWidth, destHeight));
/*     */   }
/*     */   
/*     */   public ResampleOpSingleThread(DimensionConstrain dimensionConstrain) {
/*  62 */     super(dimensionConstrain);
/*     */   }
/*     */ 
/*     */   
/*     */   public ResampleFilter getFilter() {
/*  67 */     return this.filter;
/*     */   }
/*     */   
/*     */   public void setFilter(ResampleFilter filter) {
/*  71 */     this.filter = filter;
/*     */   }
/*     */   
/*     */   public BufferedImage doFilter(BufferedImage srcImg, BufferedImage dest, int dstWidth, int dstHeight) { BufferedImage out;
/*  75 */     this.dstWidth = dstWidth;
/*  76 */     this.dstHeight = dstHeight;
/*  77 */     if (srcImg.getType() == 12 || srcImg.getType() == 13 || srcImg.getType() == 0)
/*     */     {
/*     */       
/*  80 */       srcImg = ImageUtils.convert(srcImg, srcImg.getColorModel().hasAlpha() ? 6 : 5);
/*     */     }
/*     */     
/*  83 */     this.nrChannels = ImageUtils.nrChannels(srcImg);
/*  84 */     assert this.nrChannels > 0;
/*  85 */     this.srcWidth = srcImg.getWidth();
/*  86 */     this.srcHeight = srcImg.getHeight();
/*     */     
/*  88 */     this.processedItems = 0;
/*  89 */     this.totalItems = this.srcHeight;
/*     */ 
/*     */     
/*  92 */     this.horizontalSubsamplingData = createSubSampling(this.srcWidth, dstWidth);
/*  93 */     this.verticalSubsamplingData = createSubSampling(this.srcHeight, dstHeight);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  98 */     int bufferHeight = (int)Math.ceil(this.verticalSubsamplingData.width) * 2;
/*  99 */     byte[][] workPixels = new byte[this.srcHeight][]; int i;
/* 100 */     for (i = 0; i < bufferHeight && i < this.srcHeight; i++) {
/* 101 */       workPixels[i] = new byte[dstWidth * this.nrChannels];
/*     */     }
/* 103 */     for (i = bufferHeight; i < workPixels.length; i++) {
/* 104 */       workPixels[i] = workPixels[i % bufferHeight];
/*     */     }
/*     */     
/* 107 */     byte[][] workPixelsCopy = workPixels;
/*     */ 
/*     */ 
/*     */     
/* 111 */     if (dest != null && dstWidth == dest.getWidth() && dstHeight == dest.getHeight()) {
/* 112 */       out = dest;
/*     */     } else {
/* 114 */       out = new BufferedImage(dstWidth, dstHeight, getResultBufferedImageType(srcImg));
/*     */     } 
/*     */     
/* 117 */     scale(srcImg, workPixelsCopy, out);
/*     */ 
/*     */     
/* 120 */     return out; } private SubSamplingData createSubSampling(int srcSize, int dstSize) {
/*     */     int numContributors;
/*     */     float[] arrWeight;
/*     */     int[] arrPixel;
/* 124 */     float width, scale = dstSize / srcSize;
/* 125 */     int[] arrN = new int[dstSize];
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     float fwidth = this.filter.getSamplingRadius();
/*     */     
/* 132 */     if (scale < 1.0F) {
/* 133 */       width = fwidth / scale;
/* 134 */       numContributors = (int)(width * 2.0F + 2.0F);
/* 135 */       arrWeight = new float[dstSize * numContributors];
/* 136 */       arrPixel = new int[dstSize * numContributors];
/*     */       
/* 138 */       float fNormFac = (float)(1.0D / Math.ceil(width) / fwidth);
/*     */       
/* 140 */       for (int i = 0; i < dstSize; i++) {
/* 141 */         int subindex = i * numContributors;
/* 142 */         float center = i / scale;
/* 143 */         int left = (int)Math.floor((center - width));
/* 144 */         int right = (int)Math.ceil((center + width));
/*     */         
/* 146 */         assert right - left <= numContributors;
/*     */         
/* 148 */         for (int j = left; j <= right; j++) {
/*     */           
/* 150 */           float weight = this.filter.apply((center - j) * fNormFac);
/*     */           
/* 152 */           if (weight != 0.0F) {
/*     */             int n;
/*     */ 
/*     */             
/* 156 */             if (j < 0) {
/* 157 */               n = -j;
/* 158 */             } else if (j >= srcSize) {
/* 159 */               n = srcSize - j + srcSize - 1;
/*     */             } else {
/* 161 */               n = j;
/*     */             } 
/* 163 */             int m = arrN[i];
/* 164 */             arrN[i] = arrN[i] + 1;
/* 165 */             if (n < 0 || n >= srcSize) {
/* 166 */               weight = 0.0F;
/*     */             }
/* 168 */             arrPixel[subindex + m] = n;
/* 169 */             arrWeight[subindex + m] = weight;
/*     */           } 
/*     */         } 
/* 172 */         int max = arrN[i];
/* 173 */         float tot = 0.0F; int k;
/* 174 */         for (k = 0; k < max; k++)
/* 175 */           tot += arrWeight[subindex + k]; 
/* 176 */         if (tot != 0.0F) {
/* 177 */           for (k = 0; k < max; k++) {
/* 178 */             arrWeight[subindex + k] = arrWeight[subindex + k] / tot;
/*     */           }
/*     */         }
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 185 */       width = fwidth;
/* 186 */       numContributors = (int)(fwidth * 2.0F + 1.0F);
/* 187 */       arrWeight = new float[dstSize * numContributors];
/* 188 */       arrPixel = new int[dstSize * numContributors];
/*     */       
/* 190 */       for (int i = 0; i < dstSize; i++) {
/* 191 */         int subindex = i * numContributors;
/* 192 */         float center = i / scale;
/* 193 */         int left = (int)Math.floor((center - fwidth));
/* 194 */         int right = (int)Math.ceil((center + fwidth));
/*     */         
/* 196 */         for (int j = left; j <= right; j++) {
/* 197 */           float weight = this.filter.apply(center - j);
/* 198 */           if (weight != 0.0F) {
/*     */             int n;
/*     */ 
/*     */             
/* 202 */             if (j < 0) {
/* 203 */               n = -j;
/* 204 */             } else if (j >= srcSize) {
/* 205 */               n = srcSize - j + srcSize - 1;
/*     */             } else {
/* 207 */               n = j;
/*     */             } 
/* 209 */             int m = arrN[i];
/* 210 */             arrN[i] = arrN[i] + 1;
/* 211 */             if (n < 0 || n >= srcSize) {
/* 212 */               weight = 0.0F;
/*     */             }
/* 214 */             arrPixel[subindex + m] = n;
/* 215 */             arrWeight[subindex + m] = weight;
/*     */           } 
/*     */         } 
/* 218 */         int max = arrN[i];
/* 219 */         float tot = 0.0F; int k;
/* 220 */         for (k = 0; k < max; k++)
/* 221 */           tot += arrWeight[subindex + k]; 
/* 222 */         assert tot != 0.0F : "should never happen except bug in filter";
/* 223 */         if (tot != 0.0F)
/* 224 */           for (k = 0; k < max; k++) {
/* 225 */             arrWeight[subindex + k] = arrWeight[subindex + k] / tot;
/*     */           } 
/*     */       } 
/*     */     } 
/* 229 */     return new SubSamplingData(arrN, arrPixel, arrWeight, numContributors, width);
/*     */   }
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
/*     */   private void scale(BufferedImage srcImg, byte[][] workPixels, BufferedImage outImage) {
/* 258 */     int[] tempPixels = new int[this.srcWidth];
/* 259 */     byte[] srcPixels = new byte[this.srcWidth * this.nrChannels];
/*     */     
/* 261 */     byte[] dstPixels = new byte[this.dstWidth * this.nrChannels];
/*     */     
/* 263 */     BitSet isRowInitialized = new BitSet(this.srcHeight);
/*     */     
/* 265 */     for (int dstY = this.dstHeight - 1; dstY >= 0; dstY--) {
/*     */ 
/*     */       
/* 268 */       int yTimesNumContributors = dstY * this.verticalSubsamplingData.numContributors;
/* 269 */       int max = this.verticalSubsamplingData.arrN[dstY];
/*     */ 
/*     */ 
/*     */       
/* 273 */       int index = yTimesNumContributors;
/* 274 */       for (int j = max - 1; j >= 0; j--) {
/* 275 */         int valueLocation = this.verticalSubsamplingData.arrPixel[index];
/* 276 */         index++;
/* 277 */         if (!isRowInitialized.get(valueLocation)) {
/*     */           
/* 279 */           isRowInitialized.set(valueLocation);
/*     */ 
/*     */           
/* 282 */           ImageUtils.getPixelsBGR(srcImg, valueLocation, this.srcWidth, srcPixels, tempPixels);
/*     */           
/* 284 */           for (int channel = this.nrChannels - 1; channel >= 0; channel--) {
/*     */ 
/*     */             
/* 287 */             getSamplesHorizontal(srcPixels, channel, tempPixels);
/*     */             
/* 289 */             for (int i = this.dstWidth - 1; i >= 0; i--) {
/*     */               
/* 291 */               int sampleLocation = i * this.nrChannels;
/* 292 */               int horizontalMax = this.horizontalSubsamplingData.arrN[i];
/*     */               
/* 294 */               float sample = 0.0F;
/* 295 */               int horizontalIndex = i * this.horizontalSubsamplingData.numContributors;
/* 296 */               for (int jj = horizontalMax - 1; jj >= 0; jj--) {
/*     */                 
/* 298 */                 sample += tempPixels[this.horizontalSubsamplingData.arrPixel[horizontalIndex]] * this.horizontalSubsamplingData.arrWeight[horizontalIndex];
/* 299 */                 horizontalIndex++;
/*     */               } 
/*     */               
/* 302 */               putSample(workPixels[valueLocation], channel, (int)sample, sampleLocation);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 309 */       for (int x = 0; x < this.dstWidth; x++) {
/*     */         
/* 311 */         int xLocation = x * this.nrChannels;
/* 312 */         int sampleLocation = x * this.nrChannels;
/*     */         
/* 314 */         for (int channel = this.nrChannels - 1; channel >= 0; channel--) {
/*     */           
/* 316 */           float sample = 0.0F;
/* 317 */           int i = yTimesNumContributors;
/* 318 */           for (int k = max - 1; k >= 0; k--) {
/* 319 */             int valueLocation = this.verticalSubsamplingData.arrPixel[i];
/* 320 */             sample += (workPixels[valueLocation][xLocation + channel] & 0xFF) * this.verticalSubsamplingData.arrWeight[i];
/*     */             
/* 322 */             i++;
/*     */           } 
/*     */           
/* 325 */           putSample(dstPixels, channel, sample, sampleLocation);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 330 */       ImageUtils.setBGRPixels(dstPixels, outImage, 0, dstY, this.dstWidth, 1);
/*     */       
/* 332 */       setProgress(this.processedItems++, this.totalItems);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void putSample(byte[] image, int channel, float sample, int location) {
/* 338 */     int result = (int)sample;
/* 339 */     if (sample < 0.0F) {
/* 340 */       result = 0;
/*     */     }
/* 342 */     else if (result > 255) {
/* 343 */       result = 255;
/*     */     } 
/* 345 */     image[location + channel] = (byte)result;
/*     */   }
/*     */   
/*     */   private void getSamplesHorizontal(byte[] src, int channel, int[] dest) {
/* 349 */     for (int xDest = 0, x = channel; x < src.length; x += this.nrChannels, xDest++) {
/* 350 */       dest[xDest] = src[x] & 0xFF;
/*     */     }
/*     */   }
/*     */   
/*     */   private void setProgress(int zeroBasedIndex, int totalItems) {
/* 355 */     fireProgressChanged(zeroBasedIndex / totalItems);
/*     */   }
/*     */   
/*     */   protected int getResultBufferedImageType(BufferedImage srcImg) {
/* 359 */     return (this.nrChannels == 3) ? 5 : ((this.nrChannels == 4) ? 6 : ((srcImg.getSampleModel().getDataType() == 1) ? 11 : 10));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\experimental\ResampleOpSingleThread.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */