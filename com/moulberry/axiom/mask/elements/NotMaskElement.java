/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ 
/*    */ public class NotMaskElement
/*    */   implements MaskElement {
/*    */   private final MaskElement child;
/*    */   
/*    */   public NotMaskElement(MaskElement child) {
/* 11 */     this.child = child;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 16 */     return !this.child.test(context, x, y, z);
/*    */   }
/*    */   
/*    */   public MaskElement getChild() {
/* 20 */     return this.child;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\NotMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */