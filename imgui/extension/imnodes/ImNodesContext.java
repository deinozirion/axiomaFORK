/*    */ package imgui.extension.imnodes;
/*    */ 
/*    */ import imgui.binding.ImGuiStructDestroyable;
/*    */ 
/*    */ public final class ImNodesContext
/*    */   extends ImGuiStructDestroyable {
/*    */   public ImNodesContext() {}
/*    */   
/*    */   public ImNodesContext(long ptr) {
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
/*    */   protected long create() {
/* 21 */     return nCreate();
/*    */   }
/*    */ 
/*    */   
/*    */   public void destroy() {
/* 26 */     nDestroy();
/*    */   }
/*    */   
/*    */   private native long nCreate();
/*    */   
/*    */   private native void nDestroy();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\imnodes\ImNodesContext.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */