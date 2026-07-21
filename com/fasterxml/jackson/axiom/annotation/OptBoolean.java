/*    */ package com.fasterxml.jackson.axiom.annotation;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum OptBoolean
/*    */ {
/* 23 */   TRUE,
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 29 */   FALSE,
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 37 */   DEFAULT;
/*    */   
/*    */   public Boolean asBoolean() {
/* 40 */     if (this == DEFAULT) return null; 
/* 41 */     return (this == TRUE) ? Boolean.TRUE : Boolean.FALSE;
/*    */   }
/*    */   
/*    */   public boolean asPrimitive() {
/* 45 */     return (this == TRUE);
/*    */   }
/*    */   
/*    */   public static OptBoolean fromBoolean(Boolean b) {
/* 49 */     if (b == null) {
/* 50 */       return DEFAULT;
/*    */     }
/* 52 */     return b.booleanValue() ? TRUE : FALSE;
/*    */   }
/*    */   
/*    */   public static boolean equals(Boolean b1, Boolean b2) {
/* 56 */     if (b1 == null) {
/* 57 */       return (b2 == null);
/*    */     }
/* 59 */     return b1.equals(b2);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\annotation\OptBoolean.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */