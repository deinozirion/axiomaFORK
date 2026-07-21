/*    */ package imgui.binding;
/*    */ 
/*    */ import imgui.ImGui;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class ImGuiStruct
/*    */ {
/*    */   public long ptr;
/*    */   
/*    */   public ImGuiStruct(long ptr) {
/* 17 */     ImGui.init();
/* 18 */     this.ptr = ptr;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final boolean isValidPtr() {
/* 27 */     return (this.ptr != 0L);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final boolean isNotValidPtr() {
/* 36 */     return !isValidPtr();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\binding\ImGuiStruct.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */