/*    */ package imgui;
/*    */ 
/*    */ import imgui.binding.ImGuiStructDestroyable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ImFontGlyph
/*    */   extends ImGuiStructDestroyable
/*    */ {
/*    */   public ImFontGlyph() {}
/*    */   
/*    */   public ImFontGlyph(long ptr) {
/* 14 */     super(ptr);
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
/* 25 */     return nCreate();
/*    */   }
/*    */   
/*    */   private native long nCreate();
/*    */   
/*    */   public native int getColored();
/*    */   
/*    */   public native void setColored(int paramInt);
/*    */   
/*    */   public native int getVisible();
/*    */   
/*    */   public native void setVisible(int paramInt);
/*    */   
/*    */   public native int getCodepoint();
/*    */   
/*    */   public native void setCodepoint(int paramInt);
/*    */   
/*    */   public native float getAdvanceX();
/*    */   
/*    */   public native void setAdvanceX(float paramFloat);
/*    */   
/*    */   public native float getX0();
/*    */   
/*    */   public native void setX0(float paramFloat);
/*    */   
/*    */   public native float getY0();
/*    */   
/*    */   public native void setY0(float paramFloat);
/*    */   
/*    */   public native float getX1();
/*    */   
/*    */   public native void setX1(float paramFloat);
/*    */   
/*    */   public native float getY1();
/*    */   
/*    */   public native void setY1(float paramFloat);
/*    */   
/*    */   public native float getU0();
/*    */   
/*    */   public native void setU0(float paramFloat);
/*    */   
/*    */   public native float getV0();
/*    */   
/*    */   public native void setV0(float paramFloat);
/*    */   
/*    */   public native float getU1();
/*    */   
/*    */   public native void setU1(float paramFloat);
/*    */   
/*    */   public native float getV1();
/*    */   
/*    */   public native void setV1(float paramFloat);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImFontGlyph.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */