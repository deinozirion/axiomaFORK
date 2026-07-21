/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ 
/*    */ public class ConstantMaskElement
/*    */   implements MaskElement {
/*    */   private final boolean constant;
/*    */   
/*    */   public ConstantMaskElement(boolean constant) {
/* 11 */     this.constant = constant;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 16 */     return this.constant;
/*    */   }
/*    */   
/*    */   public boolean getConstant() {
/* 20 */     return this.constant;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\ConstantMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */