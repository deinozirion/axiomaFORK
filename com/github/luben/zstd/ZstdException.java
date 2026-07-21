/*    */ package com.github.luben.zstd;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ZstdException
/*    */   extends RuntimeException
/*    */ {
/*    */   private long code;
/*    */   
/*    */   public ZstdException(long paramLong) {
/* 15 */     this(Zstd.getErrorCode(paramLong), Zstd.getErrorName(paramLong));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ZstdException(long paramLong, String paramString) {
/* 28 */     super(paramString);
/* 29 */     this.code = paramLong;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public long getErrorCode() {
/* 43 */     return this.code;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\ZstdException.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */