/*    */ package org.antlr.axiom.v4.runtime.atn;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EmptyPredictionContext
/*    */   extends SingletonPredictionContext
/*    */ {
/*    */   public EmptyPredictionContext() {
/* 11 */     super(null, 2147483647);
/*    */   }
/*    */   
/*    */   public boolean isEmpty() {
/* 15 */     return true;
/*    */   }
/*    */   
/*    */   public int size() {
/* 19 */     return 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public PredictionContext getParent(int index) {
/* 24 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getReturnState(int index) {
/* 29 */     return this.returnState;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 34 */     return (this == o);
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 39 */     return "$";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\EmptyPredictionContext.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */