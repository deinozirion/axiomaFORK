/*     */ package com.moulberry.axiom.world_modification;
/*     */ 
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_746;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UndoRedoTracer
/*     */ {
/*     */   private final class_243[] points;
/*     */   private final int colour;
/*     */   private final boolean reverse;
/*     */   private int progress;
/*     */   
/*     */   public UndoRedoTracer(class_243 target, int colour, boolean reverse) {
/*  33 */     class_746 player = (class_310.method_1551()).field_1724;
/*     */     
/*  35 */     class_243 look = getLookVector(player);
/*  36 */     class_243 chest = player.method_19538().method_1031(0.0D, 1.0D, 0.0D);
/*     */     
/*  38 */     class_243 p1 = chest.method_1020(look);
/*     */     
/*  40 */     float distance = (float)target.method_1022(p1);
/*  41 */     class_243 p2 = player.method_19538().method_1031(0.0D, 1.0D, 0.0D).method_1019(look.method_1021((distance / 3.0F)));
/*     */     
/*  43 */     this.points = bezierQuad(p1, p2, target, 70);
/*  44 */     this.colour = colour;
/*  45 */     this.reverse = reverse;
/*     */   }
/*     */   
/*     */   public boolean tick() {
/*  49 */     return (++this.progress >= 20);
/*     */   }
/*     */   
/*     */   public void render(class_4587 matrices, class_4184 camera, float partialTick) {
/*  53 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/*  54 */     class_287 vertices = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*     */     
/*  56 */     class_243 first = this.points[0];
/*     */     
/*  58 */     matrices.method_22903();
/*  59 */     matrices.method_22904(first.field_1352 - (camera.method_19326()).field_1352, first.field_1351 - (camera.method_19326()).field_1351, first.field_1350 - (camera.method_19326()).field_1350);
/*     */     
/*  61 */     class_4587.class_4665 pose = matrices.method_23760();
/*     */     
/*  63 */     class_243 last = null;
/*  64 */     float lastAlpha = 0.0F;
/*  65 */     int pointIndex = (int)(((this.progress - 5) + partialTick) * 5.0F);
/*     */     
/*  67 */     for (int i = Math.max(pointIndex, 0); i <= pointIndex + 40 && i < this.points.length; i++) {
/*  68 */       int j = i;
/*  69 */       if (this.reverse) {
/*  70 */         j = this.points.length - 1 - i;
/*     */       }
/*  72 */       class_243 point = this.points[j];
/*  73 */       float alpha = Math.min(1.0F, 1.0F - Math.abs(i - pointIndex - 20) / 20.0F);
/*  74 */       if (last == null) {
/*  75 */         last = point;
/*  76 */         lastAlpha = alpha;
/*     */       }
/*     */       else {
/*     */         
/*  80 */         class_243 delta = last.method_1020(point).method_1029();
/*     */         
/*  82 */         vertices.method_22918(pose.method_23761(), (float)(last.method_10216() - first.field_1352), (float)(last.method_10214() - first.field_1351), (float)(last.method_10215() - first.field_1350))
/*  83 */           .method_39415((int)(lastAlpha * 255.0F) << 24 | this.colour)
/*  84 */           .method_60831(pose, (float)delta.method_10216(), (float)delta.method_10214(), (float)delta.method_10215());
/*  85 */         vertices.method_22918(pose.method_23761(), (float)(point.method_10216() - first.field_1352), (float)(point.method_10214() - first.field_1351), (float)(point.method_10215() - first.field_1350))
/*  86 */           .method_39415((int)(alpha * 255.0F) << 24 | this.colour)
/*  87 */           .method_60831(pose, (float)delta.method_10216(), (float)delta.method_10214(), (float)delta.method_10215());
/*     */         
/*  89 */         last = point;
/*  90 */         lastAlpha = alpha;
/*     */       } 
/*     */     } 
/*  93 */     matrices.method_22909();
/*     */     
/*  95 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*  96 */     AxiomRenderPipelines.LINES_IGNORE_DEPTH.render(provider.build());
/*     */   }
/*     */   
/*     */   private static class_243 getLookVector(class_746 player) {
/* 100 */     float f = player.method_36455() * 0.017453292F;
/* 101 */     float g = -player.method_5791() * 0.017453292F;
/* 102 */     float h = class_3532.method_15362(g);
/* 103 */     float i = class_3532.method_15374(g);
/* 104 */     float j = class_3532.method_15362(f);
/* 105 */     float k = class_3532.method_15374(f);
/* 106 */     return new class_243((i * j), -k, (h * j));
/*     */   }
/*     */   
/*     */   private static class_243[] bezierQuad(class_243 p1, class_243 p2, class_243 p3, int num) {
/* 110 */     class_243[] points = new class_243[num];
/*     */     
/* 112 */     for (int i = 0; i < num; i++) {
/* 113 */       double f = i / (num - 1.0D);
/* 114 */       double c1 = (1.0D - f) * (1.0D - f);
/* 115 */       double c2 = 2.0D * (1.0D - f) * f;
/* 116 */       double c3 = f * f;
/*     */       
/* 118 */       points[i] = new class_243(p1
/* 119 */           .method_10216() * c1 + p2.method_10216() * c2 + p3.method_10216() * c3, p1
/* 120 */           .method_10214() * c1 + p2.method_10214() * c2 + p3.method_10214() * c3, p1
/* 121 */           .method_10215() * c1 + p2.method_10215() * c2 + p3.method_10215() * c3);
/*     */     } 
/*     */ 
/*     */     
/* 125 */     return points;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modification\UndoRedoTracer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */