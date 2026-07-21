/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ import com.moulberry.axiom.GlobalCleaner;
/*     */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_1043;
/*     */ 
/*     */ public class AutoCleaningDynamicTexture
/*     */   extends class_1043 {
/*     */   private static class CleanState
/*     */     implements Runnable {
/*  13 */     private class_1011 nativeImage = null;
/*  14 */     private AxiomGpuTexture texture = null;
/*     */ 
/*     */     
/*     */     public void run() {
/*  18 */       if (this.nativeImage != null) {
/*  19 */         this.nativeImage.close();
/*  20 */         this.nativeImage = null;
/*     */       } 
/*  22 */       if (this.texture != null) {
/*  23 */         EditorUI.deferredClose((AutoCloseable)this.texture);
/*  24 */         this.texture = null;
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*  29 */   private CleanState cleanState = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AutoCleaningDynamicTexture(class_1011 nativeImage) {
/*  35 */     super(nativeImage);
/*     */     
/*  37 */     if (this.cleanState == null) {
/*  38 */       this.cleanState = new CleanState();
/*     */     }
/*  40 */     this.cleanState.nativeImage = method_4525();
/*     */ 
/*     */ 
/*     */     
/*  44 */     GlobalCleaner.INSTANCE.register(this, this.cleanState);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AutoCleaningDynamicTexture(int width, int height, boolean cleared) {
/*  51 */     super(width, height, cleared);
/*     */     
/*  53 */     if (this.cleanState == null) {
/*  54 */       this.cleanState = new CleanState();
/*     */     }
/*  56 */     this.cleanState.nativeImage = method_4525();
/*     */ 
/*     */ 
/*     */     
/*  60 */     GlobalCleaner.INSTANCE.register(this, this.cleanState);
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_4526(class_1011 nativeImage) {
/*  65 */     super.method_4526(nativeImage);
/*  66 */     if (this.cleanState == null) {
/*  67 */       this.cleanState = new CleanState();
/*     */     }
/*  69 */     this.cleanState.nativeImage = method_4525();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int method_4624() {
/*  79 */     int textureId = super.method_4624();
/*  80 */     if (this.cleanState == null) {
/*  81 */       this.cleanState = new CleanState();
/*     */     }
/*  83 */     if (this.cleanState.texture == null || this.cleanState.texture.glId() != textureId) {
/*  84 */       this.cleanState.texture = new AxiomGpuTexture(textureId);
/*     */     }
/*  86 */     return textureId;
/*     */   }
/*     */   
/*     */   public void method_4528() {
/*  90 */     super.method_4528();
/*  91 */     if (this.cleanState != null) {
/*  92 */       this.cleanState.texture = null;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() {
/*  99 */     super.close();
/* 100 */     if (this.cleanState != null) {
/* 101 */       this.cleanState.nativeImage = null;
/* 102 */       this.cleanState.texture = null;
/* 103 */       this.cleanState = null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\AutoCleaningDynamicTexture.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */