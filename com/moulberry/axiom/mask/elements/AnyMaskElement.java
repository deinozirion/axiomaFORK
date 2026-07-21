/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ 
/*    */ public class AnyMaskElement
/*    */   implements MaskElement {
/*    */   private final MaskElement[] children;
/*    */   
/*    */   public AnyMaskElement(MaskElement[] children) {
/* 11 */     this.children = children;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 16 */     for (MaskElement child : this.children) {
/* 17 */       if (child.test(context, x, y, z)) return true; 
/*    */     } 
/* 19 */     return false;
/*    */   }
/*    */   
/*    */   public MaskElement[] getChildren() {
/* 23 */     return this.children;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\AnyMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */