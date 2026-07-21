/*    */ package imgui;
/*    */ 
/*    */ import imgui.binding.ImGuiStructDestroyable;
/*    */ 
/*    */ 
/*    */ public final class ImGuiTextFilter
/*    */   extends ImGuiStructDestroyable
/*    */ {
/*    */   public ImGuiTextFilter() {
/* 10 */     this("");
/*    */   }
/*    */   
/*    */   public ImGuiTextFilter(String defaultFilter) {
/* 14 */     this.ptr = nCreate(defaultFilter);
/*    */   }
/*    */   
/*    */   ImGuiTextFilter(long ptr) {
/* 18 */     super(ptr);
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
/* 29 */     return nCreate("");
/*    */   }
/*    */ 
/*    */   
/*    */   private native long nCreate(String paramString);
/*    */ 
/*    */   
/*    */   public boolean draw() {
/* 37 */     return draw("Filter (inc,-exc)");
/*    */   }
/*    */   
/*    */   public boolean draw(String label) {
/* 41 */     return draw(label, 0.0F);
/*    */   }
/*    */   
/*    */   public native boolean draw(String paramString, float paramFloat);
/*    */   
/*    */   public native boolean passFilter(String paramString);
/*    */   
/*    */   public native void build();
/*    */   
/*    */   public native void clear();
/*    */   
/*    */   public native boolean isActive();
/*    */   
/*    */   public native String getInputBuffer();
/*    */   
/*    */   public native void setInputBuffer(String paramString);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImGuiTextFilter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */