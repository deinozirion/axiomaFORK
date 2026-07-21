/*    */ package com.typesafe.config;
/*    */ 
/*    */ import java.math.BigInteger;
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
/*    */ public final class ConfigMemorySize
/*    */ {
/*    */   private BigInteger bytes;
/*    */   
/*    */   private ConfigMemorySize(BigInteger bytes) {
/* 20 */     if (bytes.signum() < 0)
/* 21 */       throw new IllegalArgumentException("Attempt to construct ConfigMemorySize with negative number: " + bytes); 
/* 22 */     this.bytes = bytes;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ConfigMemorySize ofBytes(BigInteger bytes) {
/* 33 */     return new ConfigMemorySize(bytes);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ConfigMemorySize ofBytes(long bytes) {
/* 43 */     return new ConfigMemorySize(BigInteger.valueOf(bytes));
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
/*    */   public long toBytes() {
/* 56 */     if (this.bytes.bitLength() < 64) {
/* 57 */       return this.bytes.longValue();
/*    */     }
/* 59 */     throw new IllegalArgumentException("size-in-bytes value is out of range for a 64-bit long: '" + this.bytes + "'");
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
/*    */   public BigInteger toBytesBigInteger() {
/* 72 */     return this.bytes;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 77 */     return "ConfigMemorySize(" + this.bytes + ")";
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object other) {
/* 82 */     if (other instanceof ConfigMemorySize) {
/* 83 */       return ((ConfigMemorySize)other).bytes.equals(this.bytes);
/*    */     }
/* 85 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 92 */     return this.bytes.hashCode();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\ConfigMemorySize.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */