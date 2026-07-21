/*     */ package imgui;
/*     */ 
/*     */ import imgui.binding.ImGuiStruct;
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
/*     */ public final class ImDrawList
/*     */   extends ImGuiStruct
/*     */ {
/*     */   public ImDrawList(long ptr) {
/*  18 */     super(ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getImDrawListFlags();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setImDrawListFlags(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addImDrawListFlags(int flags) {
/*  45 */     setImDrawListFlags(getImDrawListFlags() | flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeImDrawListFlags(int flags) {
/*  52 */     setImDrawListFlags(getImDrawListFlags() & (flags ^ 0xFFFFFFFF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasImDrawListFlags(int flags) {
/*  59 */     return ((getImDrawListFlags() & flags) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void pushClipRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void pushClipRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void pushClipRectFullScreen();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void popClipRect();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void pushTextureId(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void popTextureId();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getClipRectMin() {
/*  97 */     ImVec2 value = new ImVec2();
/*  98 */     getClipRectMin(value);
/*  99 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getClipRectMin(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getClipRectMinX();
/*     */ 
/*     */   
/*     */   public native float getClipRectMinY();
/*     */ 
/*     */   
/*     */   public ImVec2 getClipRectMax() {
/* 115 */     ImVec2 value = new ImVec2();
/* 116 */     getClipRectMax(value);
/* 117 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getClipRectMax(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getClipRectMaxX();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getClipRectMaxY();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addLine(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addLine(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt, float paramFloat5);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt, float paramFloat5);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt1, float paramFloat5, int paramInt2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt1, float paramFloat5, int paramInt2, float paramFloat6);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addRectFilled(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addRectFilled(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt, float paramFloat5);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addRectFilled(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt1, float paramFloat5, int paramInt2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addRectFilledMultiColor(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, long paramLong1, long paramLong2, long paramLong3, long paramLong4);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addQuad(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addQuad(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, int paramInt, float paramFloat9);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addQuadFilled(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addTriangle(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addTriangle(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt, float paramFloat7);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addTriangleFilled(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addCircle(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addCircle(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addCircle(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2, float paramFloat4);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addCircleFilled(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addCircleFilled(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addNgon(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addNgon(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2, float paramFloat4);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addNgonFilled(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native void addText(float paramFloat1, float paramFloat2, int paramInt, String paramString);
/*     */ 
/*     */ 
/*     */   
/*     */   public void addText(ImFont imFont, float fontSize, float posX, float posY, int col, String text) {
/* 240 */     nAddText(imFont.ptr, fontSize, posX, posY, col, text);
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nAddText(long paramLong, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, String paramString);
/*     */ 
/*     */   
/*     */   public void addText(ImFont imFont, float fontSize, float posX, float posY, int col, String text, float wrapWidth) {
/* 248 */     nAddText(imFont.ptr, fontSize, posX, posY, col, text, wrapWidth);
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nAddText(long paramLong, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, String paramString, float paramFloat4);
/*     */ 
/*     */   
/*     */   public void addText(ImFont imFont, float fontSize, float posX, float posY, int col, String text, float wrapWidth, float cpuFineClipRectX, float cpuFineClipRectY, float cpuFineClipRectZ, float cpuFineClipRectV) {
/* 256 */     nAddText(imFont.ptr, fontSize, posX, posY, col, text, wrapWidth, cpuFineClipRectX, cpuFineClipRectY, cpuFineClipRectZ, cpuFineClipRectV);
/*     */   }
/*     */   
/*     */   private native void nAddText(long paramLong, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, String paramString, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8);
/*     */   
/*     */   public native void addPolyline(ImVec2[] paramArrayOfImVec2, int paramInt1, int paramInt2, int paramInt3, float paramFloat);
/*     */   
/*     */   public native void addConvexPolyFilled(ImVec2[] paramArrayOfImVec2, int paramInt1, int paramInt2);
/*     */   
/*     */   public native void addBezierCubic(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, int paramInt, float paramFloat9);
/*     */   
/*     */   public native void addBezierCubic(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, int paramInt1, float paramFloat9, int paramInt2);
/*     */   
/*     */   public native void addBezierQuadratic(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt, float paramFloat7);
/*     */   
/*     */   public native void addBezierQuadratic(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt1, float paramFloat7, int paramInt2);
/*     */   
/*     */   public native void addImage(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */   
/*     */   public native void addImage(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6);
/*     */   
/*     */   public native void addImage(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8);
/*     */   
/*     */   public native void addImage(int paramInt1, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, int paramInt2);
/*     */   
/*     */   public native void addImageQuad(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8);
/*     */   
/*     */   public native void addImageQuad(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10);
/*     */   
/*     */   public native void addImageQuad(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12);
/*     */   
/*     */   public native void addImageQuad(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14);
/*     */   
/*     */   public native void addImageQuad(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14, float paramFloat15, float paramFloat16);
/*     */   
/*     */   public native void addImageQuad(int paramInt1, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14, float paramFloat15, float paramFloat16, int paramInt2);
/*     */   
/*     */   public native void addImageRounded(int paramInt1, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, int paramInt2, float paramFloat9);
/*     */   
/*     */   public native void addImageRounded(int paramInt1, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, int paramInt2, float paramFloat9, int paramInt3);
/*     */   
/*     */   public native void pathClear();
/*     */   
/*     */   public native void pathLineTo(float paramFloat1, float paramFloat2);
/*     */   
/*     */   public native void pathLineToMergeDuplicate(float paramFloat1, float paramFloat2);
/*     */   
/*     */   public native void pathFillConvex(int paramInt);
/*     */   
/*     */   public native void pathStroke(int paramInt1, int paramInt2);
/*     */   
/*     */   public native void pathStroke(int paramInt1, int paramInt2, float paramFloat);
/*     */   
/*     */   public native void pathArcTo(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5);
/*     */   
/*     */   public native void pathArcTo(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, int paramInt);
/*     */   
/*     */   public native void pathArcToFast(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2);
/*     */   
/*     */   public native void pathBezierCubicCurveTo(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6);
/*     */   
/*     */   public native void pathBezierCubicCurveTo(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt);
/*     */   
/*     */   public native void pathBezierQuadraticCurveTo(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */   
/*     */   public native void pathBezierQuadraticCurveTo(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt);
/*     */   
/*     */   public native void pathRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */   
/*     */   public native void pathRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5);
/*     */   
/*     */   public native void pathRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, int paramInt);
/*     */   
/*     */   public native void channelsSplit(int paramInt);
/*     */   
/*     */   public native void channelsMerge();
/*     */   
/*     */   public native void channelsSetCurrent(int paramInt);
/*     */   
/*     */   public native void primReserve(int paramInt1, int paramInt2);
/*     */   
/*     */   public native void primUnreserve(int paramInt1, int paramInt2);
/*     */   
/*     */   public native void primRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt);
/*     */   
/*     */   public native void primRectUV(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, int paramInt);
/*     */   
/*     */   public native void primQuadUV(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14, float paramFloat15, float paramFloat16, int paramInt);
/*     */   
/*     */   public native void primWriteVtx(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt);
/*     */   
/*     */   public native void primVtx(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImDrawList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */