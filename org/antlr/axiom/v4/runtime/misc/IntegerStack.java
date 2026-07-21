/*    */ package org.antlr.axiom.v4.runtime.misc;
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
/*    */ public class IntegerStack
/*    */   extends IntegerList
/*    */ {
/*    */   public IntegerStack() {}
/*    */   
/*    */   public IntegerStack(int capacity) {
/* 18 */     super(capacity);
/*    */   }
/*    */   
/*    */   public IntegerStack(IntegerStack list) {
/* 22 */     super(list);
/*    */   }
/*    */   
/*    */   public final void push(int value) {
/* 26 */     add(value);
/*    */   }
/*    */   
/*    */   public final int pop() {
/* 30 */     return removeAt(size() - 1);
/*    */   }
/*    */   
/*    */   public final int peek() {
/* 34 */     return get(size() - 1);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\misc\IntegerStack.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */