/*    */ package imgui;
/*    */ 
/*    */ import imgui.binding.ImGuiStructDestroyable;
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
/*    */ public final class ImGuiStorage
/*    */   extends ImGuiStructDestroyable
/*    */ {
/*    */   public ImGuiStorage() {}
/*    */   
/*    */   public ImGuiStorage(long ptr) {
/* 20 */     super(ptr);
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
/* 31 */     return nCreate();
/*    */   }
/*    */   
/*    */   private native long nCreate();
/*    */   
/*    */   public native void clear();
/*    */   
/*    */   public native int getInt(int paramInt);
/*    */   
/*    */   public native int getInt(int paramInt1, int paramInt2);
/*    */   
/*    */   public native void setInt(int paramInt1, int paramInt2);
/*    */   
/*    */   public native boolean getBool(int paramInt);
/*    */   
/*    */   public native boolean getBool(int paramInt, boolean paramBoolean);
/*    */   
/*    */   public native void setBool(int paramInt, boolean paramBoolean);
/*    */   
/*    */   public native float getFloat(int paramInt);
/*    */   
/*    */   public native float getFloat(int paramInt, float paramFloat);
/*    */   
/*    */   public native void setFloat(int paramInt, float paramFloat);
/*    */   
/*    */   public native void setAllInt(int paramInt);
/*    */   
/*    */   public native void buildSortByKey();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImGuiStorage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */