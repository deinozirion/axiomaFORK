/*    */ package imgui.callback;
/*    */ 
/*    */ import imgui.ImGuiInputTextCallbackData;
/*    */ import java.util.function.Consumer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class ImGuiInputTextCallback
/*    */   implements Consumer<ImGuiInputTextCallbackData>
/*    */ {
/*    */   public final void accept(long ptr) {
/* 15 */     accept(new ImGuiInputTextCallbackData(ptr));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\callback\ImGuiInputTextCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */