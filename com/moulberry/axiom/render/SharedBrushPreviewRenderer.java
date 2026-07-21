/*    */ package com.moulberry.axiom.render;
/*    */ 
/*    */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*    */ import com.moulberry.axiom.utils.Box;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_4184;
/*    */ import net.minecraft.class_4587;
/*    */ import org.joml.Matrix4f;
/*    */ 
/*    */ public class SharedBrushPreviewRenderer
/*    */ {
/* 13 */   private static BrushShape lastBrushShape = null;
/* 14 */   private static final ChunkedBooleanRegion booleanRegion = new ChunkedBooleanRegion();
/*    */ 
/*    */   
/*    */   public static void render(BrushShape brushShape, class_4184 camera, class_243 translation, class_4587 matrix, Matrix4f projection, long time, int effects) {
/* 18 */     if (!brushShape.equals(lastBrushShape)) {
/* 19 */       lastBrushShape = brushShape;
/*    */       
/* 21 */       booleanRegion.clear();
/*    */       
/* 23 */       Box bounding = brushShape.boundingBox();
/* 24 */       int minX = bounding.pos1().method_10263();
/* 25 */       int minY = bounding.pos1().method_10264();
/* 26 */       int minZ = bounding.pos1().method_10260();
/* 27 */       int maxX = bounding.pos2().method_10263();
/* 28 */       int maxY = bounding.pos2().method_10264();
/* 29 */       int maxZ = bounding.pos2().method_10260();
/* 30 */       for (int x = minX; x <= maxX; x++) {
/* 31 */         for (int y = minY; y <= maxY; y++) {
/* 32 */           for (int z = minZ; z <= maxZ; z++) {
/* 33 */             if (brushShape.isInsideShape(x, y, z)) {
/* 34 */               booleanRegion.add(x, y, z);
/*    */             }
/*    */           } 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 41 */     booleanRegion.render(camera, translation, matrix, projection, time, effects);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\SharedBrushPreviewRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */