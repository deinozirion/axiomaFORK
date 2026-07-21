/*    */ package imgui.extension.memedit;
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
/*    */ public final class MemoryEditorSizes
/*    */   extends ImGuiStructDestroyable
/*    */ {
/*    */   public MemoryEditorSizes() {}
/*    */   
/*    */   public MemoryEditorSizes(long ptr) {
/* 18 */     super(ptr);
/*    */   }
/*    */ 
/*    */   
/*    */   protected long create() {
/* 23 */     return nCreate();
/*    */   }
/*    */   
/*    */   private native long nCreate();
/*    */   
/*    */   public native void setAddrDigitsCount(int paramInt);
/*    */   
/*    */   public native int getAddrDigitsCount();
/*    */   
/*    */   public native void setLineHeight(float paramFloat);
/*    */   
/*    */   public native float getLineHeight();
/*    */   
/*    */   public native void setGlyphWidth(float paramFloat);
/*    */   
/*    */   public native float getGlyphWidth();
/*    */   
/*    */   public native void setHexCellWidth(float paramFloat);
/*    */   
/*    */   public native float getHexCellWidth();
/*    */   
/*    */   public native void setSpacingBetweenMidCols(float paramFloat);
/*    */   
/*    */   public native float getSpacingBetweenMidCols();
/*    */   
/*    */   public native void setPosHexStart(float paramFloat);
/*    */   
/*    */   public native float getPosHexStart();
/*    */   
/*    */   public native void setPosHexEnd(float paramFloat);
/*    */   
/*    */   public native float getPosHexEnd();
/*    */   
/*    */   public native void setPosAsciiStart(float paramFloat);
/*    */   
/*    */   public native float getPosAsciiStart();
/*    */   
/*    */   public native void setPosAsciiEnd(float paramFloat);
/*    */   
/*    */   public native float getPosAsciiEnd();
/*    */   
/*    */   public native void setWindowWidth(float paramFloat);
/*    */   
/*    */   public native float getWindowWidth();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\memedit\MemoryEditorSizes.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */