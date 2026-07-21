/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.Selection;
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ 
/*    */ public class SelectedMaskElement
/*    */   implements MaskElement, GenericSingleMaskElement
/*    */ {
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 11 */     return Selection.contains(x, y, z);
/*    */   }
/*    */ 
/*    */   
/*    */   public String cmdStringName() {
/* 16 */     return "selected";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\SelectedMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */