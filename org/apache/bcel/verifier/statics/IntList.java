/*    */ package org.apache.bcel.verifier.statics;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IntList
/*    */ {
/* 32 */   private final List<Integer> list = new ArrayList<>();
/*    */ 
/*    */ 
/*    */   
/*    */   void add(int i) {
/* 37 */     this.list.add(Integer.valueOf(i));
/*    */   }
/*    */ 
/*    */   
/*    */   boolean contains(int i) {
/* 42 */     return this.list.contains(Integer.valueOf(i));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\statics\IntList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */