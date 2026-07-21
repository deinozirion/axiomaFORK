/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ 
/*    */ public class CanSeeSkyMaskElement
/*    */   implements MaskElement, GenericSingleMaskElement
/*    */ {
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 10 */     return (y >= context.getHighestBlock(x, z));
/*    */   }
/*    */ 
/*    */   
/*    */   public String cmdStringName() {
/* 15 */     return "sky";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\CanSeeSkyMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */