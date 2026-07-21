/*    */ package imgui.extension.nodeditor;
/*    */ 
/*    */ import imgui.binding.ImGuiStructDestroyable;
/*    */ 
/*    */ public final class NodeEditorConfig
/*    */   extends ImGuiStructDestroyable {
/*    */   public NodeEditorConfig() {}
/*    */   
/*    */   public NodeEditorConfig(long ptr) {
/* 10 */     super(ptr);
/*    */   }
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
/*    */   protected long create() {
/* 23 */     return nCreate();
/*    */   }
/*    */   
/*    */   private native long nCreate();
/*    */   
/*    */   public native String getSettingsFile();
/*    */   
/*    */   public native void setSettingsFile(String paramString);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\nodeditor\NodeEditorConfig.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */