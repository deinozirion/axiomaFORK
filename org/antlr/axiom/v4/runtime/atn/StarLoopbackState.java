/*    */ package org.antlr.axiom.v4.runtime.atn;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class StarLoopbackState
/*    */   extends ATNState
/*    */ {
/*    */   public final StarLoopEntryState getLoopEntryState() {
/* 11 */     return (StarLoopEntryState)(transition(0)).target;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getStateType() {
/* 16 */     return 9;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\StarLoopbackState.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */