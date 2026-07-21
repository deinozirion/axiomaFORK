/*    */ package imgui;
/*    */ 
/*    */ import imgui.binding.ImGuiStruct;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ImGuiPlatformMonitor
/*    */   extends ImGuiStruct
/*    */ {
/*    */   public ImGuiPlatformMonitor(long ptr) {
/* 11 */     super(ptr);
/*    */   }
/*    */   
/*    */   public native void getMainPos(ImVec2 paramImVec2);
/*    */   
/*    */   public native float getMainPosX();
/*    */   
/*    */   public native float getMainPosY();
/*    */   
/*    */   public native void setMainPos(float paramFloat1, float paramFloat2);
/*    */   
/*    */   public native void getMainSize(ImVec2 paramImVec2);
/*    */   
/*    */   public native float getMainSizeX();
/*    */   
/*    */   public native float getMainSizeY();
/*    */   
/*    */   public native void setMainSize(float paramFloat1, float paramFloat2);
/*    */   
/*    */   public native void getWorkPos(ImVec2 paramImVec2);
/*    */   
/*    */   public native float getWorkPosX();
/*    */   
/*    */   public native float getWorkPosY();
/*    */   
/*    */   public native void setWorkPos(float paramFloat1, float paramFloat2);
/*    */   
/*    */   public native void getWorkSize(ImVec2 paramImVec2);
/*    */   
/*    */   public native float getWorkSizeX();
/*    */   
/*    */   public native float getWorkSizeY();
/*    */   
/*    */   public native void setWorkSize(float paramFloat1, float paramFloat2);
/*    */   
/*    */   public native float getDpiScale();
/*    */   
/*    */   public native void setDpiScale(float paramFloat);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImGuiPlatformMonitor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */