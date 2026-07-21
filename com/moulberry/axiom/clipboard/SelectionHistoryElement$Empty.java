/*    */ package com.moulberry.axiom.clipboard;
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
/*    */ public class Empty
/*    */   implements SelectionHistoryElement
/*    */ {
/*    */   public void applyToSelection() {
/* 21 */     Selection.clearSelectionNoHistory();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\clipboard\SelectionHistoryElement$Empty.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */