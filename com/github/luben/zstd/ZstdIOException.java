/*    */ package com.github.luben.zstd;
/*    */ 
/*    */ import java.io.IOException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ZstdIOException
/*    */   extends IOException
/*    */ {
/*    */   private long code;
/*    */   
/*    */   public ZstdIOException(long paramLong) {
/* 17 */     this(Zstd.getErrorCode(paramLong), Zstd.getErrorName(paramLong));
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
/*    */   public ZstdIOException(long paramLong, String paramString) {
/* 30 */     super(paramString);
/* 31 */     this.code = paramLong;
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
/* 45 */     return this.code;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\ZstdIOException.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */