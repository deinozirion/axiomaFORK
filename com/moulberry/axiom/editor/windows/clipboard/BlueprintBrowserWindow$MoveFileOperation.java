/*    */ package com.moulberry.axiom.editor.windows.clipboard;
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
/*    */ class MoveFileOperation
/*    */ {
/*    */   boolean pendingOverwriteConfirmation = false;
/*    */   boolean overwriteConfirmation = false;
/*    */   BlueprintDirectory from;
/*    */   BlueprintDirectory to;
/*    */   BlueprintOrDirectory file;
/*    */   BlueprintOrDirectory repositionReference;
/*    */   boolean repositionBefore;
/*    */   
/*    */   public MoveFileOperation(BlueprintDirectory from, BlueprintDirectory to, BlueprintOrDirectory file) {
/* 70 */     this.from = from;
/* 71 */     this.to = to;
/* 72 */     this.file = file;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\clipboard\BlueprintBrowserWindow$MoveFileOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */