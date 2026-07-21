/*     */ package imgui;
/*     */ 
/*     */ import imgui.binding.ImGuiStructDestroyable;
/*     */ import imgui.type.ImInt;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ImFontAtlas
/*     */   extends ImGuiStructDestroyable
/*     */ {
/*  29 */   private ByteBuffer alpha8pixels = null;
/*  30 */   private ByteBuffer rgba32pixels = null;
/*     */ 
/*     */   
/*     */   public ImFontAtlas() {}
/*     */   
/*     */   public ImFontAtlas(long ptr) {
/*  36 */     super(ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static native void nInit();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected long create() {
/*  57 */     return nCreate();
/*     */   }
/*     */ 
/*     */   
/*     */   private native long nCreate();
/*     */ 
/*     */   
/*     */   public ImFont addFont(ImFontConfig imFontConfig) {
/*  65 */     return new ImFont(nAddFont(imFontConfig.ptr));
/*     */   }
/*     */ 
/*     */   
/*     */   private native long nAddFont(long paramLong);
/*     */ 
/*     */   
/*     */   public ImFont addFontDefault() {
/*  73 */     return new ImFont(nAddFontDefault());
/*     */   }
/*     */ 
/*     */   
/*     */   private native long nAddFontDefault();
/*     */ 
/*     */   
/*     */   public ImFont addFontDefault(ImFontConfig imFontConfig) {
/*  81 */     return new ImFont(nAddFontDefault(imFontConfig.ptr));
/*     */   }
/*     */ 
/*     */   
/*     */   private native long nAddFontDefault(long paramLong);
/*     */ 
/*     */   
/*     */   public ImFont addFontFromFileTTF(String filename, float sizePixels) {
/*  89 */     return new ImFont(nAddFontFromFileTTF(filename, sizePixels));
/*     */   }
/*     */ 
/*     */   
/*     */   private native long nAddFontFromFileTTF(String paramString, float paramFloat);
/*     */ 
/*     */   
/*     */   public ImFont addFontFromFileTTF(String filename, float sizePixels, ImFontConfig imFontConfig) {
/*  97 */     return new ImFont(nAddFontFromFileTTF(filename, sizePixels, imFontConfig.ptr));
/*     */   }
/*     */ 
/*     */   
/*     */   private native long nAddFontFromFileTTF(String paramString, float paramFloat, long paramLong);
/*     */ 
/*     */   
/*     */   public ImFont addFontFromFileTTF(String filename, float sizePixels, short[] glyphRanges) {
/* 105 */     return new ImFont(nAddFontFromFileTTF(filename, sizePixels, glyphRanges));
/*     */   }
/*     */ 
/*     */   
/*     */   private native long nAddFontFromFileTTF(String paramString, float paramFloat, short[] paramArrayOfshort);
/*     */ 
/*     */   
/*     */   public ImFont addFontFromFileTTF(String filename, float sizePixels, ImFontConfig imFontConfig, short[] glyphRanges) {
/* 113 */     return new ImFont(nAddFontFromFileTTF(filename, sizePixels, imFontConfig.ptr, glyphRanges));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nAddFontFromFileTTF(String paramString, float paramFloat, long paramLong, short[] paramArrayOfshort);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFont addFontFromMemoryTTF(byte[] fontData, float sizePixels) {
/* 125 */     return new ImFont(nAddFontFromMemoryTTF(fontData, fontData.length, sizePixels));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nAddFontFromMemoryTTF(byte[] paramArrayOfbyte, int paramInt, float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFont addFontFromMemoryTTF(byte[] fontData, float sizePixels, ImFontConfig imFontConfig) {
/* 138 */     return new ImFont(nAddFontFromMemoryTTF(fontData, fontData.length, sizePixels, imFontConfig.ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nAddFontFromMemoryTTF(byte[] paramArrayOfbyte, int paramInt, float paramFloat, long paramLong);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFont addFontFromMemoryTTF(byte[] fontData, float sizePixels, short[] glyphRanges) {
/* 150 */     return new ImFont(nAddFontFromMemoryTTF(fontData, fontData.length, sizePixels, glyphRanges));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nAddFontFromMemoryTTF(byte[] paramArrayOfbyte, int paramInt, float paramFloat, short[] paramArrayOfshort);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFont addFontFromMemoryTTF(byte[] fontData, float sizePixels, ImFontConfig imFontConfig, short[] glyphRanges) {
/* 162 */     return new ImFont(nAddFontFromMemoryTTF(fontData, fontData.length, sizePixels, imFontConfig.ptr, glyphRanges));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nAddFontFromMemoryTTF(byte[] paramArrayOfbyte, int paramInt, float paramFloat, long paramLong, short[] paramArrayOfshort);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFont addFontFromMemoryCompressedTTF(byte[] compressedFontData, float sizePixels) {
/* 173 */     return new ImFont(nAddFontFromMemoryCompressedTTF(compressedFontData, compressedFontData.length, sizePixels));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nAddFontFromMemoryCompressedTTF(byte[] paramArrayOfbyte, int paramInt, float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFont addFontFromMemoryCompressedTTF(byte[] compressedFontData, float sizePixels, ImFontConfig imFontConfig) {
/* 184 */     return new ImFont(nAddFontFromMemoryCompressedTTF(compressedFontData, compressedFontData.length, sizePixels, imFontConfig.ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nAddFontFromMemoryCompressedTTF(byte[] paramArrayOfbyte, int paramInt, float paramFloat, long paramLong);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFont addFontFromMemoryCompressedTTF(byte[] compressedFontData, float sizePixels, short[] glyphRanges) {
/* 195 */     return new ImFont(nAddFontFromMemoryCompressedTTF(compressedFontData, compressedFontData.length, sizePixels, glyphRanges));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nAddFontFromMemoryCompressedTTF(byte[] paramArrayOfbyte, int paramInt, float paramFloat, short[] paramArrayOfshort);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFont addFontFromMemoryCompressedTTF(byte[] compressedFontData, float sizePixels, ImFontConfig imFontConfig, short[] glyphRanges) {
/* 206 */     return new ImFont(nAddFontFromMemoryCompressedTTF(compressedFontData, compressedFontData.length, sizePixels, imFontConfig.ptr, glyphRanges));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nAddFontFromMemoryCompressedTTF(byte[] paramArrayOfbyte, int paramInt, float paramFloat, long paramLong, short[] paramArrayOfshort);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFont addFontFromMemoryCompressedBase85TTF(String compressedFontDataBase85, float sizePixels) {
/* 217 */     return new ImFont(nAddFontFromMemoryCompressedBase85TTF(compressedFontDataBase85, sizePixels));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nAddFontFromMemoryCompressedBase85TTF(String paramString, float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFont addFontFromMemoryCompressedBase85TTF(String compressedFontDataBase85, float sizePixels, ImFontConfig imFontConfig) {
/* 228 */     return new ImFont(nAddFontFromMemoryCompressedBase85TTF(compressedFontDataBase85, sizePixels, imFontConfig.ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nAddFontFromMemoryCompressedBase85TTF(String paramString, float paramFloat, long paramLong);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFont addFontFromMemoryCompressedBase85TTF(String compressedFontDataBase85, float sizePixels, short[] glyphRanges) {
/* 239 */     return new ImFont(nAddFontFromMemoryCompressedBase85TTF(compressedFontDataBase85, sizePixels, glyphRanges));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nAddFontFromMemoryCompressedBase85TTF(String paramString, float paramFloat, short[] paramArrayOfshort);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImFont addFontFromMemoryCompressedBase85TTF(String compressedFontDataBase85, float sizePixels, ImFontConfig imFontConfig, short[] glyphRanges) {
/* 250 */     return new ImFont(nAddFontFromMemoryCompressedBase85TTF(compressedFontDataBase85, sizePixels, imFontConfig.ptr, glyphRanges));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nAddFontFromMemoryCompressedBase85TTF(String paramString, float paramFloat, long paramLong, short[] paramArrayOfshort);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void clearInputData();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void clearTexData();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void clearFonts();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean build();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer getTexDataAsAlpha8(ImInt outWidth, ImInt outHeight) {
/* 302 */     return getTexDataAsAlpha8(outWidth, outHeight, new ImInt());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer getTexDataAsAlpha8(ImInt outWidth, ImInt outHeight, ImInt outBytesPerPixel) {
/* 309 */     getTexDataAsAlpha8(outWidth.getData(), outHeight.getData(), outBytesPerPixel.getData());
/* 310 */     return this.alpha8pixels;
/*     */   }
/*     */   
/*     */   private ByteBuffer createAlpha8Pixels(int size) {
/* 314 */     if (this.alpha8pixels == null || this.alpha8pixels.limit() != size) {
/* 315 */       this.alpha8pixels = ByteBuffer.allocateDirect(size).order(ByteOrder.nativeOrder());
/*     */     } else {
/* 317 */       this.alpha8pixels.clear();
/*     */     } 
/*     */     
/* 320 */     return this.alpha8pixels;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native void getTexDataAsAlpha8(int[] paramArrayOfint1, int[] paramArrayOfint2, int[] paramArrayOfint3);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer getTexDataAsRGBA32(ImInt outWidth, ImInt outHeight) {
/* 339 */     return getTexDataAsRGBA32(outWidth, outHeight, new ImInt());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer getTexDataAsRGBA32(ImInt outWidth, ImInt outHeight, ImInt outBytesPerPixel) {
/* 346 */     nGetTexDataAsRGBA32(outWidth.getData(), outHeight.getData(), outBytesPerPixel.getData());
/* 347 */     return this.rgba32pixels;
/*     */   }
/*     */   
/*     */   private ByteBuffer createRgba32Pixels(int size) {
/* 351 */     if (this.rgba32pixels == null || this.rgba32pixels.limit() != size) {
/* 352 */       this.rgba32pixels = ByteBuffer.allocateDirect(size).order(ByteOrder.nativeOrder());
/*     */     } else {
/* 354 */       this.rgba32pixels.clear();
/*     */     } 
/*     */     
/* 357 */     return this.rgba32pixels;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nGetTexDataAsRGBA32(int[] paramArrayOfint1, int[] paramArrayOfint2, int[] paramArrayOfint3);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean isBuilt();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setTexID(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native short[] getGlyphRangesDefault();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native short[] getGlyphRangesKorean();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native short[] getGlyphRangesJapanese();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native short[] getGlyphRangesChineseFull();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native short[] getGlyphRangesChineseSimplifiedCommon();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native short[] getGlyphRangesCyrillic();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native short[] getGlyphRangesThai();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native short[] getGlyphRangesVietnamese();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int addCustomRectRegular(int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addCustomRectFontGlyph(ImFont imFont, short id, int width, int height, float advanceX) {
/* 471 */     return nAddCustomRectFontGlyph(imFont.ptr, id, width, height, advanceX);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native int nAddCustomRectFontGlyph(long paramLong, short paramShort, int paramInt1, int paramInt2, float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public int addCustomRectFontGlyph(ImFont imFont, short id, int width, int height, float advanceX, float offsetX, float offsetY) {
/* 482 */     return nAddCustomRectFontGlyph(imFont.ptr, id, width, height, advanceX, offsetX, offsetY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native int nAddCustomRectFontGlyph(long paramLong, short paramShort, int paramInt1, int paramInt2, float paramFloat1, float paramFloat2, float paramFloat3);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getLocked();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setLocked(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getFlags();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setFlags(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addFlags(int flags) {
/* 527 */     setFlags(getFlags() | flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeFlags(int flags) {
/* 534 */     setFlags(getFlags() & (flags ^ 0xFFFFFFFF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasFlags(int flags) {
/* 541 */     return ((getFlags() & flags) != 0);
/*     */   }
/*     */   
/*     */   public native int getTexID();
/*     */   
/*     */   public native int getTexDesiredWidth();
/*     */   
/*     */   public native void setTexDesiredWidth(int paramInt);
/*     */   
/*     */   public native int getTexGlyphPadding();
/*     */   
/*     */   public native void setTexGlyphPadding(int paramInt);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImFontAtlas.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */