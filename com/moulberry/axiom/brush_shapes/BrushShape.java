/*    */ package com.moulberry.axiom.brush_shapes;
/*    */ 
/*    */ import com.moulberry.axiom.utils.Box;
/*    */ import org.joml.Quaternionf;
/*    */ 
/*    */ public interface BrushShape
/*    */ {
/*    */   static boolean isQuaternionIdentity(Quaternionf q) {
/*  9 */     return (Math.abs(q.x) < 1.0E-4D && Math.abs(q.y) < 1.0E-4D && Math.abs(q.z) < 1.0E-4D && Math.abs(q.w - 1.0F) < 1.0E-4D);
/*    */   }
/*    */ 
/*    */   
/*    */   boolean isInsideShape(int paramInt1, int paramInt2, int paramInt3);
/*    */   
/*    */   default float sdf(int x, int y, int z) {
/* 16 */     return (float)Math.sqrt(sdfSq(x, y, z));
/*    */   }
/*    */   
/*    */   float sdfSq(int paramInt1, int paramInt2, int paramInt3);
/*    */   
/*    */   Box boundingBox();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\brush_shapes\BrushShape.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */