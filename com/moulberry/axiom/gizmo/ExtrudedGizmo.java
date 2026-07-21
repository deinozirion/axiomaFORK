/*    */ package com.moulberry.axiom.gizmo;
/*    */ 
/*    */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*    */ import com.moulberry.axiom.render.Shapes;
/*    */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2382;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_287;
/*    */ import net.minecraft.class_290;
/*    */ import net.minecraft.class_293;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_4184;
/*    */ import net.minecraft.class_4587;
/*    */ import net.minecraft.class_746;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.joml.Intersectionf;
/*    */ import org.joml.Vector3f;
/*    */ import org.joml.Vector3fc;
/*    */ 
/*    */ public class ExtrudedGizmo
/*    */ {
/*    */   private final Vector3f normal;
/*    */   
/*    */   public ExtrudedGizmo(class_746 player, Gizmo extrudeGizmoFrom) {
/* 26 */     this.normal = player.method_5720().method_46409().mul(-1.0F);
/* 27 */     this.from = extrudeGizmoFrom.getTargetPosition();
/* 28 */     this.extrudeGizmoFrom = extrudeGizmoFrom;
/*    */   }
/*    */   private final class_2338 from; public final Gizmo extrudeGizmoFrom;
/*    */   public void render(class_4587 matrices, class_4184 camera, class_243 lookDirection) {
/* 32 */     class_2338 target = getBlockPos(lookDirection);
/* 33 */     if (target == null)
/*    */       return; 
/* 35 */     class_243 offset = class_243.method_24953((class_2382)target);
/*    */     
/* 37 */     float distanceMultiplier = (float)camera.method_19326().method_1022(offset) / 20.0F;
/* 38 */     if (distanceMultiplier < 0.5F) distanceMultiplier = 0.5F; 
/* 39 */     float boxSize = 0.3F * distanceMultiplier;
/*    */     
/* 41 */     matrices.method_22903();
/*    */     
/* 43 */     matrices.method_22904(offset.field_1352 - (camera.method_19326()).field_1352, offset.field_1351 - 
/* 44 */         (camera.method_19326()).field_1351, offset.field_1350 - 
/* 45 */         (camera.method_19326()).field_1350);
/*    */     
/* 47 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/*    */ 
/*    */     
/* 50 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*    */     
/* 52 */     class_4587.class_4665 pose = matrices.method_23760();
/*    */     
/* 54 */     class_243 fromDelta = this.from.method_46558().method_1020(offset);
/*    */     
/* 56 */     float length = (float)fromDelta.method_1033();
/* 57 */     float nx = (float)fromDelta.field_1352 / length;
/* 58 */     float ny = (float)fromDelta.field_1351 / length;
/* 59 */     float nz = (float)fromDelta.field_1350 / length;
/*    */     
/* 61 */     bufferBuilder.method_56824(pose, 0.0F, 0.0F, 0.0F).method_39415(-16777216)
/* 62 */       .method_60831(pose, nx, ny, nz);
/* 63 */     bufferBuilder.method_56824(pose, (float)fromDelta.field_1352, (float)fromDelta.field_1351, (float)fromDelta.field_1350).method_39415(-16777216)
/* 64 */       .method_60831(pose, nx, ny, nz);
/*    */     
/* 66 */     AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH.render(provider.build());
/*    */     
/* 68 */     matrices.method_46416(-boxSize, -boxSize, -boxSize);
/*    */ 
/*    */     
/* 71 */     Shapes.shadedBox(provider, matrices.method_23760().method_23761(), 2.0F * boxSize, 2.0F * boxSize, 2.0F * boxSize, -1);
/* 72 */     AxiomRenderPipelines.POSITION_COLOR_IGNORE_DEPTH.render(provider.build());
/*    */     
/* 74 */     matrices.method_22909();
/*    */   }
/*    */   @Nullable
/*    */   public class_2338 getBlockPos(class_243 lookDirection) {
/* 78 */     class_746 player = (class_310.method_1551()).field_1724;
/* 79 */     Vector3f origin = player.method_33571().method_46409();
/* 80 */     Vector3f ray = lookDirection.method_46409();
/* 81 */     Vector3f pointOnPlane = class_243.method_24953((class_2382)this.from).method_46409();
/*    */     
/* 83 */     float t = Intersectionf.intersectRayPlane((Vector3fc)origin, (Vector3fc)ray, (Vector3fc)pointOnPlane, (Vector3fc)this.normal, 1.0E-5F);
/*    */     
/* 85 */     if (t < 0.0F) {
/* 86 */       return null;
/*    */     }
/* 88 */     Vector3f intersection = origin.add((Vector3fc)ray.mul(t));
/*    */     
/* 90 */     int x = (int)Math.floor(intersection.x);
/* 91 */     int y = (int)Math.floor(intersection.y);
/* 92 */     int z = (int)Math.floor(intersection.z);
/* 93 */     return new class_2338(x, y, z);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\gizmo\ExtrudedGizmo.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */