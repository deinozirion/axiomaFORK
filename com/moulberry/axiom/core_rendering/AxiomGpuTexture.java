/*    */ package com.moulberry.axiom.core_rendering;
/*    */ 
/*    */ import com.mojang.blaze3d.platform.GlStateManager;
/*    */ 
/*    */ public class AxiomGpuTexture
/*    */   implements AutoCloseable {
/*    */   private final int glId;
/*    */   
/*    */   public AxiomGpuTexture(int glId) {
/* 10 */     this.glId = glId;
/*    */   }
/*    */   
/*    */   public int glId() {
/* 14 */     return this.glId;
/*    */   }
/*    */ 
/*    */   
/*    */   public void close() {
/* 19 */     GlStateManager._deleteTexture(this.glId);
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 24 */     return "AxiomGpuTexture{glId=" + this.glId + "}";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\core_rendering\AxiomGpuTexture.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */