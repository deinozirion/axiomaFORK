/*    */ package com.moulberry.axiom;
/*    */ 
/*    */ import com.mojang.blaze3d.systems.RenderSystem;
/*    */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*    */ import net.minecraft.class_1043;
/*    */ 
/*    */ 
/*    */ public class MissingTextureImage
/*    */ {
/* 10 */   private static class_1043 missingTexture = null;
/*    */   
/*    */   public static class_1043 getDynamicTexture() {
/* 13 */     if (missingTexture == null && RenderSystem.isOnRenderThread()) {
/* 14 */       missingTexture = VersionUtilsClient.helperCreateNewWithSizeDynamicTexture((String)null, 16, 16, false);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 20 */       int width = 16;
/* 21 */       int height = 16;
/* 22 */       for (int y = 0; y < height; y++) {
/* 23 */         for (int x = 0; x < width; x++) {
/* 24 */           if ((((y < height / 2) ? 1 : 0) ^ ((x < width / 2) ? 1 : 0)) != 0) {
/* 25 */             missingTexture.method_4525().method_61941(x, y, -524040);
/*    */           } else {
/* 27 */             missingTexture.method_4525().method_61941(x, y, -16777216);
/*    */           } 
/*    */         } 
/*    */       } 
/* 31 */       missingTexture.method_4524();
/*    */     } 
/* 33 */     return missingTexture;
/*    */   }
/*    */   
/*    */   public static AxiomGpuTexture getTextureId() {
/* 37 */     return new AxiomGpuTexture(getDynamicTexture().method_4624());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\MissingTextureImage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */