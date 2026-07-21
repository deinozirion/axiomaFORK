/*    */ package com.moulberry.axiom.utils;
/*    */ import com.mojang.blaze3d.systems.RenderSystem;
/*    */ import com.moulberry.axiom.GlobalCleaner;
/*    */ import net.minecraft.class_1011;
/*    */ import net.minecraft.class_1043;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class DynamicTextureSupplier implements AutoCloseable {
/*    */   private class_1011 nativeImage;
/*    */   private CleanState cleanState;
/*    */   
/*    */   private static class CleanState implements Runnable {
/* 13 */     private class_1011 nativeImage = null;
/* 14 */     private class_1043 dynamicTexture = null;
/*    */ 
/*    */     
/*    */     public void run() {
/* 18 */       if (this.nativeImage != null) {
/* 19 */         this.nativeImage.close();
/* 20 */         this.nativeImage = null;
/*    */       } 
/* 22 */       if (this.dynamicTexture != null) {
/* 23 */         EditorUI.deferredClose((AutoCloseable)this.dynamicTexture);
/* 24 */         this.dynamicTexture = null;
/*    */       } 
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/* 31 */   private class_1043 dynamicTexture = null;
/*    */   private boolean closed = false;
/*    */   
/*    */   public DynamicTextureSupplier(class_1011 nativeImage) {
/* 35 */     this.nativeImage = nativeImage;
/* 36 */     this.cleanState = new CleanState();
/* 37 */     this.cleanState.nativeImage = nativeImage;
/* 38 */     GlobalCleaner.INSTANCE.register(this, this.cleanState);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public class_1043 get() {
/* 43 */     if (this.closed) return null; 
/* 44 */     if (this.dynamicTexture == null && RenderSystem.isOnRenderThread()) {
/*    */ 
/*    */ 
/*    */       
/* 48 */       this.dynamicTexture = new class_1043(this.nativeImage);
/*    */       
/* 50 */       this.cleanState.dynamicTexture = this.dynamicTexture;
/*    */     } 
/* 52 */     return this.dynamicTexture;
/*    */   }
/*    */   
/*    */   public class_1011 getPixels() {
/* 56 */     return this.nativeImage;
/*    */   }
/*    */   
/*    */   public void close() {
/* 60 */     this.closed = true;
/* 61 */     if (this.dynamicTexture != null) {
/* 62 */       this.dynamicTexture.close();
/* 63 */       this.dynamicTexture = null;
/*    */     } 
/* 65 */     if (this.nativeImage != null) {
/* 66 */       this.nativeImage.close();
/* 67 */       this.nativeImage = null;
/*    */     } 
/* 69 */     if (this.cleanState != null) {
/* 70 */       this.cleanState.nativeImage = null;
/* 71 */       this.cleanState.dynamicTexture = null;
/* 72 */       this.cleanState = null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\DynamicTextureSupplier.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */