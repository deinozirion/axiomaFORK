/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ 
/*    */ public class OffsetMaskElement
/*    */   implements MaskElement {
/*    */   private final MaskElement child;
/*    */   private final int offsetX;
/*    */   private final int offsetY;
/*    */   private final int offsetZ;
/*    */   
/*    */   public OffsetMaskElement(MaskElement child, int offsetX, int offsetY, int offsetZ) {
/* 14 */     this.child = child;
/* 15 */     this.offsetX = offsetX;
/* 16 */     this.offsetY = offsetY;
/* 17 */     this.offsetZ = offsetZ;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 22 */     context.reset();
/* 23 */     boolean result = this.child.test(context, x + this.offsetX, y + this.offsetY, z + this.offsetZ);
/* 24 */     context.reset();
/* 25 */     return result;
/*    */   }
/*    */   
/*    */   public MaskElement getChild() {
/* 29 */     return this.child;
/*    */   }
/*    */   
/*    */   public int getOffsetX() {
/* 33 */     return this.offsetX;
/*    */   }
/*    */   
/*    */   public int getOffsetY() {
/* 37 */     return this.offsetY;
/*    */   }
/*    */   
/*    */   public int getOffsetZ() {
/* 41 */     return this.offsetZ;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\OffsetMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */