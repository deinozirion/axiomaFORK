/*    */ package com.github.luben.zstd;
/*    */ 
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class ZstdDictTrainer {
/*    */   private final int allocatedSize;
/*    */   private final ByteBuffer trainingSamples;
/*    */   private final List<Integer> sampleSizes;
/*    */   private final int dictSize;
/*    */   private long filledSize;
/*    */   
/*    */   public ZstdDictTrainer(int paramInt1, int paramInt2) {
/* 15 */     this.trainingSamples = ByteBuffer.allocateDirect(paramInt1);
/* 16 */     this.sampleSizes = new ArrayList<Integer>();
/* 17 */     this.allocatedSize = paramInt1;
/* 18 */     this.dictSize = paramInt2;
/*    */   }
/*    */   
/*    */   public synchronized boolean addSample(byte[] paramArrayOfbyte) {
/* 22 */     if (this.filledSize + paramArrayOfbyte.length > this.allocatedSize) {
/* 23 */       return false;
/*    */     }
/* 25 */     this.trainingSamples.put(paramArrayOfbyte);
/* 26 */     this.sampleSizes.add(Integer.valueOf(paramArrayOfbyte.length));
/* 27 */     this.filledSize += paramArrayOfbyte.length;
/* 28 */     return true;
/*    */   }
/*    */   
/*    */   public ByteBuffer trainSamplesDirect() throws ZstdException {
/* 32 */     return trainSamplesDirect(false);
/*    */   }
/*    */   
/*    */   public synchronized ByteBuffer trainSamplesDirect(boolean paramBoolean) throws ZstdException {
/* 36 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(this.dictSize);
/* 37 */     long l = Zstd.trainFromBufferDirect(this.trainingSamples, copyToIntArray(this.sampleSizes), byteBuffer, paramBoolean);
/* 38 */     if (Zstd.isError(l)) {
/* 39 */       byteBuffer.limit(0);
/* 40 */       throw new ZstdException(l);
/*    */     } 
/* 42 */     byteBuffer.limit(Long.valueOf(l).intValue());
/* 43 */     return byteBuffer;
/*    */   }
/*    */   
/*    */   public byte[] trainSamples() throws ZstdException {
/* 47 */     return trainSamples(false);
/*    */   }
/*    */   
/*    */   public byte[] trainSamples(boolean paramBoolean) throws ZstdException {
/* 51 */     ByteBuffer byteBuffer = trainSamplesDirect(paramBoolean);
/* 52 */     byte[] arrayOfByte = new byte[byteBuffer.remaining()];
/* 53 */     byteBuffer.get(arrayOfByte);
/* 54 */     return arrayOfByte;
/*    */   }
/*    */   
/*    */   private int[] copyToIntArray(List<Integer> paramList) {
/* 58 */     int[] arrayOfInt = new int[paramList.size()];
/* 59 */     byte b = 0;
/* 60 */     for (Integer integer : paramList) {
/* 61 */       arrayOfInt[b] = integer.intValue();
/* 62 */       b++;
/*    */     } 
/* 64 */     return arrayOfInt;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\ZstdDictTrainer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */