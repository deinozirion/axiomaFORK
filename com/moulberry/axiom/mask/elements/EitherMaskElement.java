/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ 
/*    */ public class EitherMaskElement
/*    */   implements MaskElement {
/*    */   private final MaskElement child1;
/*    */   private final MaskElement child2;
/*    */   
/*    */   public EitherMaskElement(MaskElement child1, MaskElement child2) {
/* 12 */     this.child1 = child1;
/* 13 */     this.child2 = child2;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 18 */     return (this.child1.test(context, x, y, z) || this.child2.test(context, x, y, z));
/*    */   }
/*    */   
/*    */   public MaskElement getChild1() {
/* 22 */     return this.child1;
/*    */   }
/*    */   
/*    */   public MaskElement getChild2() {
/* 26 */     return this.child2;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\EitherMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */