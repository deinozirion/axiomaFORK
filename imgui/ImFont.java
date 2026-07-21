/*     */ package imgui;
/*     */ 
/*     */ import imgui.binding.ImGuiStructDestroyable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ImFont
/*     */   extends ImGuiStructDestroyable
/*     */ {
/*  10 */   private final ImFontGlyph fallbackGlyph = new ImFontGlyph(0L);
/*  11 */   private final ImFontGlyph foundGlyph = new ImFontGlyph(0L);
/*     */ 
/*     */   
/*     */   public ImFont() {}
/*     */   
/*     */   public ImFont(long ptr) {
/*  17 */     super(ptr);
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
/*  28 */     return nCreate();
/*     */   }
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
/*     */   public native float getFallbackAdvanceX();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setFallbackAdvanceX(float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getFontSize();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFontGlyph getFallbackGlyph() {
/*  64 */     this.fallbackGlyph.ptr = nGetFallbackGlyphPtr();
/*  65 */     return this.fallbackGlyph;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nGetFallbackGlyphPtr();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native short getConfigDataCount();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native short getFallbackChar();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native short getEllipsisChar();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setEllipsisChar(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native short getDotChar();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setDotChar(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getDirtyLookupTables();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setDirtyLookupTables(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getScale();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setScale(float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getAscent();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setAscent(float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getDescent();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setDescent(float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getMetricsTotalSurface();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setMetricsTotalSurface(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFontGlyph findGlyph(int c) {
/* 184 */     this.foundGlyph.ptr = nFindGlyph(c);
/* 185 */     return this.foundGlyph;
/*     */   }
/*     */ 
/*     */   
/*     */   private native long nFindGlyph(int paramInt);
/*     */ 
/*     */   
/*     */   public ImFontGlyph findGlyphNoFallback(int c) {
/* 193 */     this.foundGlyph.ptr = nFindGlyphNoFallback(c);
/* 194 */     return this.foundGlyph;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nFindGlyphNoFallback(int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getCharAdvance(int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean isLoaded();
/*     */ 
/*     */   
/*     */   public native String getDebugName();
/*     */ 
/*     */   
/*     */   public ImVec2 calcTextSizeA(float size, float maxWidth, float wrapWidth, String text) {
/* 214 */     ImVec2 value = new ImVec2();
/* 215 */     calcTextSizeA(value, size, maxWidth, wrapWidth, text);
/* 216 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void calcTextSizeA(ImVec2 paramImVec2, float paramFloat1, float paramFloat2, float paramFloat3, String paramString);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float calcTextSizeAX(float paramFloat1, float paramFloat2, float paramFloat3, String paramString);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float calcTextSizeAY(float paramFloat1, float paramFloat2, float paramFloat3, String paramString);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native String calcWordWrapPositionA(float paramFloat1, String paramString1, String paramString2, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderChar(ImDrawList drawList, float size, float posX, float posY, int col, int c) {
/* 248 */     nRenderChar(drawList.ptr, size, posX, posY, col, c);
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nRenderChar(long paramLong, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2);
/*     */ 
/*     */   
/*     */   public void renderText(ImDrawList drawList, float size, float posX, float posY, int col, float clipRectX, float clipRectY, float clipRectW, float clipRectZ, String text, String textEnd) {
/* 256 */     nRenderText(drawList.ptr, size, posX, posY, col, clipRectX, clipRectY, clipRectW, clipRectZ, text, textEnd, 0.0F, false);
/*     */   }
/*     */   
/*     */   public void renderText(ImDrawList drawList, float size, float posX, float posY, int col, float clipRectX, float clipRectY, float clipRectW, float clipRectZ, String text, String textEnd, float wrapWidth) {
/* 260 */     nRenderText(drawList.ptr, size, posX, posY, col, clipRectX, clipRectY, clipRectW, clipRectZ, text, textEnd, wrapWidth, false);
/*     */   }
/*     */   
/*     */   public void renderText(ImDrawList drawList, float size, float posX, float posY, int col, float clipRectX, float clipRectY, float clipRectW, float clipRectZ, String text, String textEnd, float wrapWidth, boolean cpuFineClip) {
/* 264 */     nRenderText(drawList.ptr, size, posX, posY, col, clipRectX, clipRectY, clipRectW, clipRectZ, text, textEnd, wrapWidth, cpuFineClip);
/*     */   }
/*     */   
/*     */   private native void nRenderText(long paramLong, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, String paramString1, String paramString2, float paramFloat8, boolean paramBoolean);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImFont.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */