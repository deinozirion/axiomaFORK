/*    */ package imgui;
/*    */ 
/*    */ import imgui.binding.ImGuiStruct;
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
/*    */ public class ImGuiInputTextCallbackData
/*    */   extends ImGuiStruct
/*    */ {
/*    */   public ImGuiInputTextCallbackData(long ptr) {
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
/*    */   
/*    */   public native int getEventFlag();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public native int getFlags();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public native int getEventChar();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setEventChar(char c) {
/* 60 */     setEventChar(c);
/*    */   }
/*    */   
/*    */   public native void setEventChar(int paramInt);
/*    */   
/*    */   public native int getEventKey();
/*    */   
/*    */   public native String getBuf();
/*    */   
/*    */   public native boolean getBufDirty();
/*    */   
/*    */   public native void setBufDirty(boolean paramBoolean);
/*    */   
/*    */   public native int getCursorPos();
/*    */   
/*    */   public native void setCursorPos(int paramInt);
/*    */   
/*    */   public native int getSelectionStart();
/*    */   
/*    */   public native void setSelectionStart(int paramInt);
/*    */   
/*    */   public native int getSelectionEnd();
/*    */   
/*    */   public native void setSelectionEnd(int paramInt);
/*    */   
/*    */   public native void deleteChars(int paramInt1, int paramInt2);
/*    */   
/*    */   public native void insertChars(int paramInt, String paramString);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImGuiInputTextCallbackData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */