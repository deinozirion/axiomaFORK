/*     */ package imgui;
/*     */ 
/*     */ import imgui.binding.ImGuiStructDestroyable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ImFontConfig
/*     */   extends ImGuiStructDestroyable
/*     */ {
/*     */   private short[] glyphRanges;
/*     */   
/*     */   public ImFontConfig() {
/*  14 */     setFontDataOwnedByAtlas(false);
/*     */   }
/*     */   
/*     */   ImFontConfig(long ptr) {
/*  18 */     super(ptr);
/*  19 */     setFontDataOwnedByAtlas(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected long create() {
/*  30 */     return nCreate();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nCreate();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native byte[] getFontData();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setFontData(byte[] paramArrayOfbyte);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getFontDataSize();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setFontDataSize(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getFontDataOwnedByAtlas();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setFontDataOwnedByAtlas(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getFontNo();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setFontNo(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getSizePixels();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setSizePixels(float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getOversampleH();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setOversampleH(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getOversampleV();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setOversampleV(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getPixelSnapH();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPixelSnapH(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getGlyphExtraSpacing() {
/* 168 */     ImVec2 value = new ImVec2();
/* 169 */     getGlyphExtraSpacing(value);
/* 170 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getGlyphExtraSpacing(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getGlyphExtraSpacingX();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getGlyphExtraSpacingY();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setGlyphExtraSpacing(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getGlyphOffset() {
/* 206 */     ImVec2 value = new ImVec2();
/* 207 */     getGlyphOffset(value);
/* 208 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getGlyphOffset(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getGlyphOffsetX();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getGlyphOffsetY();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setGlyphOffset(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public short[] getGlyphRanges() {
/* 245 */     return this.glyphRanges;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setGlyphRanges(short[] glyphRanges) {
/* 253 */     this.glyphRanges = glyphRanges;
/* 254 */     nSetGlyphRanges(glyphRanges);
/*     */   }
/*     */   
/*     */   private native void nSetGlyphRanges(short[] paramArrayOfshort);
/*     */   
/*     */   public native float getGlyphMinAdvanceX();
/*     */   
/*     */   public native void setGlyphMinAdvanceX(float paramFloat);
/*     */   
/*     */   public native float getGlyphMaxAdvanceX();
/*     */   
/*     */   public native void setGlyphMaxAdvanceX(float paramFloat);
/*     */   
/*     */   public native boolean getMergeMode();
/*     */   
/*     */   public native void setMergeMode(boolean paramBoolean);
/*     */   
/*     */   public native int getFontBuilderFlags();
/*     */   
/*     */   public native void setFontBuilderFlags(int paramInt);
/*     */   
/*     */   public native float getRasterizerMultiply();
/*     */   
/*     */   public native void setRasterizerMultiply(float paramFloat);
/*     */   
/*     */   public native short getEllipsisChar();
/*     */   
/*     */   public native void setEllipsisChar(int paramInt);
/*     */   
/*     */   public native void setName(String paramString);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImFontConfig.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */