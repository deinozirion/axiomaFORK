/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import net.minecraft.class_1011;
/*    */ import net.minecraft.class_1043;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class CleanState
/*    */   implements Runnable
/*    */ {
/* 13 */   private class_1011 nativeImage = null;
/* 14 */   private class_1043 dynamicTexture = null;
/*    */ 
/*    */   
/*    */   public void run() {
/* 18 */     if (this.nativeImage != null) {
/* 19 */       this.nativeImage.close();
/* 20 */       this.nativeImage = null;
/*    */     } 
/* 22 */     if (this.dynamicTexture != null) {
/* 23 */       EditorUI.deferredClose((AutoCloseable)this.dynamicTexture);
/* 24 */       this.dynamicTexture = null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\DynamicTextureSupplier$CleanState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */