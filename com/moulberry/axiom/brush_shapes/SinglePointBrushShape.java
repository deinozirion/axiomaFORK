/*    */ package com.moulberry.axiom.brush_shapes;
/*    */ 
/*    */ import com.moulberry.axiom.utils.Box;
/*    */ 
/*    */ public class SinglePointBrushShape
/*    */   implements BrushShape {
/*    */   public boolean isInsideShape(int x, int y, int z) {
/*  8 */     return (x == 0 && y == 0 && z == 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public float sdfSq(int x, int y, int z) {
/* 13 */     return (x * x + y * y + z * z);
/*    */   }
/*    */ 
/*    */   
/*    */   public Box boundingBox() {
/* 18 */     return new Box(0, 0, 0, 0, 0, 0);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\brush_shapes\SinglePointBrushShape.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */