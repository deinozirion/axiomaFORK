/*   */ package imgui.internal;
/*   */ 
/*   */ import imgui.binding.ImGuiStruct;
/*   */ 
/*   */ public class ImGuiWindow extends ImGuiStruct {
/*   */   public ImGuiWindow(long ptr) {
/* 7 */     super(ptr);
/*   */   }
/*   */   
/*   */   public native boolean isScrollbarX();
/*   */   
/*   */   public native boolean isScrollbarY();
/*   */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\internal\ImGuiWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */