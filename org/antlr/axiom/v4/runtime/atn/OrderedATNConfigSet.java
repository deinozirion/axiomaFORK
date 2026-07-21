/*    */ package org.antlr.axiom.v4.runtime.atn;
/*    */ 
/*    */ import org.antlr.axiom.v4.runtime.misc.AbstractEqualityComparator;
/*    */ import org.antlr.axiom.v4.runtime.misc.ObjectEqualityComparator;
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
/*    */ public class OrderedATNConfigSet
/*    */   extends ATNConfigSet
/*    */ {
/*    */   public static class LexerConfigHashSet
/*    */     extends ATNConfigSet.AbstractConfigHashSet
/*    */   {
/*    */     public LexerConfigHashSet() {
/* 23 */       super((AbstractEqualityComparator<? super ATNConfig>)ObjectEqualityComparator.INSTANCE);
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\OrderedATNConfigSet.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */