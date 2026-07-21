/*    */ package com.moulberry.axiom.editor;
/*    */ 
/*    */ import net.minecraft.class_276;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class CleanState
/*    */   implements Runnable, AutoCloseable
/*    */ {
/* 47 */   private class_276 textureTarget = null;
/*    */ 
/*    */   
/*    */   public void run() {
/* 51 */     EditorUI.deferredClose(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public void close() {
/* 56 */     this.textureTarget.method_1238();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\BlueprintPreview$CleanState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */