/*    */ package imgui;
/*    */ 
/*    */ import imgui.callback.ImListClipperCallback;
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
/*    */ public final class ImGuiListClipper
/*    */ {
/*    */   public static void forEach(int itemsCount, ImListClipperCallback callback) {
/* 50 */     forEach(itemsCount, -1, callback);
/*    */   }
/*    */   
/*    */   public static native void forEach(int paramInt1, int paramInt2, ImListClipperCallback paramImListClipperCallback);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImGuiListClipper.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */