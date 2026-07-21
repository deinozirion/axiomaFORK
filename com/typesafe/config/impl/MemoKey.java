/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ final class MemoKey
/*    */ {
/*    */   MemoKey(AbstractConfigValue value, Path restrictToChildOrNull) {
/*  6 */     this.value = value;
/*  7 */     this.restrictToChildOrNull = restrictToChildOrNull;
/*    */   }
/*    */ 
/*    */   
/*    */   private final AbstractConfigValue value;
/*    */   private final Path restrictToChildOrNull;
/*    */   
/*    */   public final int hashCode() {
/* 15 */     int h = System.identityHashCode(this.value);
/* 16 */     if (this.restrictToChildOrNull != null) {
/* 17 */       return h + 41 * (41 + this.restrictToChildOrNull.hashCode());
/*    */     }
/* 19 */     return h;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final boolean equals(Object other) {
/* 25 */     if (other instanceof MemoKey) {
/* 26 */       MemoKey o = (MemoKey)other;
/* 27 */       if (o.value != this.value)
/* 28 */         return false; 
/* 29 */       if (o.restrictToChildOrNull == this.restrictToChildOrNull)
/* 30 */         return true; 
/* 31 */       if (o.restrictToChildOrNull == null || this.restrictToChildOrNull == null) {
/* 32 */         return false;
/*    */       }
/* 34 */       return o.restrictToChildOrNull.equals(this.restrictToChildOrNull);
/*    */     } 
/* 36 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final String toString() {
/* 42 */     return "MemoKey(" + this.value + "@" + System.identityHashCode(this.value) + "," + this.restrictToChildOrNull + ")";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\MemoKey.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */