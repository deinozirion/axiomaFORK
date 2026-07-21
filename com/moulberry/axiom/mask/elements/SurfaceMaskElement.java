/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ 
/*    */ public class SurfaceMaskElement
/*    */   implements MaskElement, GenericSingleMaskElement
/*    */ {
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 10 */     if (!context.getBlockState(x, y, z, 0, 0, 0).method_51366()) return false;
/*    */     
/* 12 */     if (!context.getBlockState(x, y, z, -1, 0, 0).method_51366()) return true; 
/* 13 */     if (!context.getBlockState(x, y, z, 1, 0, 0).method_51366()) return true; 
/* 14 */     if (!context.getBlockState(x, y, z, 0, -1, 0).method_51366()) return true; 
/* 15 */     if (!context.getBlockState(x, y, z, 0, 1, 0).method_51366()) return true; 
/* 16 */     if (!context.getBlockState(x, y, z, 0, 0, -1).method_51366()) return true; 
/* 17 */     if (!context.getBlockState(x, y, z, 0, 0, 1).method_51366()) return true; 
/* 18 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String cmdStringName() {
/* 23 */     return "surface";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\SurfaceMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */