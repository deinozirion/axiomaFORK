/*    */ package imgui.extension.nodeditor;
/*    */ 
/*    */ import imgui.binding.ImGuiStructDestroyable;
/*    */ 
/*    */ public final class NodeEditorContext
/*    */   extends ImGuiStructDestroyable {
/*    */   public NodeEditorContext() {}
/*    */   
/*    */   public NodeEditorContext(NodeEditorConfig config) {
/* 10 */     this(nCreate(config.ptr));
/*    */   }
/*    */   
/*    */   public NodeEditorContext(long ptr) {
/* 14 */     super(ptr);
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
/* 27 */     return nCreate();
/*    */   }
/*    */ 
/*    */   
/*    */   public void destroy() {
/* 32 */     nDestroyEditorContext();
/*    */   }
/*    */   
/*    */   private native long nCreate();
/*    */   
/*    */   private static native long nCreate(long paramLong);
/*    */   
/*    */   private native void nDestroyEditorContext();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\nodeditor\NodeEditorContext.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */