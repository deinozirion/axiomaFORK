/*     */ package com.moulberry.axiom.render;
/*     */ 
/*     */ import net.minecraft.class_1087;
/*     */ import net.minecraft.class_1920;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2464;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3610;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4588;
/*     */ import net.minecraft.class_4608;
/*     */ import net.minecraft.class_5819;
/*     */ import net.minecraft.class_776;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Matrix4fc;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BlockTessellator
/*     */ {
/*     */   private final boolean useAmbientOcclusion;
/*     */   private final boolean cacheModel;
/*     */   
/*     */   public BlockTessellator(boolean useAmbientOcclusion, boolean cacheModel) {
/*  33 */     this.useAmbientOcclusion = useAmbientOcclusion;
/*  34 */     this.cacheModel = cacheModel;
/*     */   }
/*     */   
/*     */   public BlockTessellator() {
/*  38 */     this(class_310.method_1588(), true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tessellateBlockAndLiquidWithOffset(class_287 bufferBuilder, class_776 renderManager, class_2338.class_2339 blockPos, class_5819 randomSource, class_4587 poseStack, class_1920 region, Matrix4f currentPoseMatrix, Matrix4f basePoseMatrix, int x, int y, int z, class_2680 blockState) {
/*  44 */     randomSource.method_43052(42L);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  84 */     class_2464 renderShape = blockState.method_26217();
/*  85 */     if (renderShape == class_2464.field_11458) {
/*  86 */       class_1087 bakedModel = renderManager.method_3349(blockState);
/*  87 */       currentPoseMatrix.set((Matrix4fc)basePoseMatrix);
/*  88 */       currentPoseMatrix.translate(x, y, z);
/*  89 */       if (!this.cacheModel) {
/*  90 */         class_243 offset = blockState.method_26226((class_2338)blockPos);
/*  91 */         currentPoseMatrix.translate((float)offset.field_1352, (float)offset.field_1351, (float)offset.field_1350);
/*     */       } 
/*  93 */       if (this.useAmbientOcclusion && blockState.method_26213() == 0 && bakedModel.method_4708()) {
/*  94 */         renderManager.method_3350().method_3361(region, bakedModel, blockState, (class_2338)blockPos, poseStack, (class_4588)bufferBuilder, true, randomSource, blockState
/*     */             
/*  96 */             .method_26190((class_2338)blockPos), class_4608.field_21444);
/*     */       } else {
/*  98 */         renderManager.method_3350().method_3373(region, bakedModel, blockState, (class_2338)blockPos, poseStack, (class_4588)bufferBuilder, true, randomSource, blockState
/*     */             
/* 100 */             .method_26190((class_2338)blockPos), class_4608.field_21444);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 105 */     class_3610 fluid = blockState.method_26227();
/* 106 */     if (!fluid.method_15769()) {
/* 107 */       renderManager.method_3352((class_2338)blockPos, region, (class_4588)bufferBuilder, blockState, fluid);
/*     */     }
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void tessellateBlock(class_776 renderManager, class_2680 blockState, class_1920 region, class_2338 blockPos, class_287 bufferBuilder, class_5819 randomSource, class_4587 poseStack) {
/* 148 */     class_2464 renderShape = blockState.method_26217();
/* 149 */     if (renderShape == class_2464.field_11458) {
/* 150 */       if (!this.cacheModel) {
/* 151 */         class_243 offset = blockState.method_26226(blockPos);
/* 152 */         poseStack.method_46416((float)offset.field_1352, (float)offset.field_1351, (float)offset.field_1350);
/*     */       } 
/* 154 */       class_1087 bakedModel = renderManager.method_3349(blockState);
/* 155 */       if (this.useAmbientOcclusion && blockState.method_26213() == 0 && bakedModel.method_4708()) {
/* 156 */         renderManager.method_3350().method_3361(region, bakedModel, blockState, blockPos, poseStack, (class_4588)bufferBuilder, true, randomSource, blockState
/*     */             
/* 158 */             .method_26190(blockPos), class_4608.field_21444);
/*     */       } else {
/* 160 */         renderManager.method_3350().method_3373(region, bakedModel, blockState, blockPos, poseStack, (class_4588)bufferBuilder, true, randomSource, blockState
/*     */             
/* 162 */             .method_26190(blockPos), class_4608.field_21444);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\BlockTessellator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */