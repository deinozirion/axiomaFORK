/*     */ package imgui.extension.implot;
/*     */ 
/*     */ import imgui.ImVec2;
/*     */ import imgui.ImVec4;
/*     */ import imgui.binding.ImGuiStruct;
/*     */ 
/*     */ public final class ImPlotStyle
/*     */   extends ImGuiStruct {
/*     */   public ImPlotStyle(long ptr) {
/*  10 */     super(ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getLineWeight();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setLineWeight(float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getMarker();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setMarker(float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getMarkerSize();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setMarkerSize(float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getMarkerWeight();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setMarkerWeight(float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getFillAlpha();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setFillAlpha(float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getErrorBarSize();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setErrorBarSize(float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getErrorBarWeight();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setErrorBarWeight(float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getDigitalBitHeight();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setDigitalBitHeight(float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getDigitalBitGap();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setDigitalBitGap(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPlotBorderSize();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPlotBorderSize(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getMinorAlpha();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setMinorAlpha(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getMajorTickLen() {
/* 121 */     ImVec2 vec = new ImVec2();
/* 122 */     nGetMajorTickLen(vec);
/* 123 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetMajorTickLen(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setMajorTickLen(ImVec2 majorTickLen) {
/* 131 */     nSetMajorTickLen(majorTickLen.x, majorTickLen.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetMajorTickLen(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getMinorTickLen() {
/* 140 */     ImVec2 vec = new ImVec2();
/* 141 */     nGetMinorTickLen(vec);
/* 142 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetMinorTickLen(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setMinorTickLen(ImVec2 minorTickLen) {
/* 150 */     nSetMinorTickLen(minorTickLen.x, minorTickLen.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetMinorTickLen(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getMajorTickSize() {
/* 159 */     ImVec2 vec = new ImVec2();
/* 160 */     nGetMajorTickSize(vec);
/* 161 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetMajorTickSize(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setMajorTickSize(ImVec2 majorTickSize) {
/* 169 */     nSetMajorTickSize(majorTickSize.x, majorTickSize.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetMajorTickSize(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getMinorTickSize() {
/* 178 */     ImVec2 vec = new ImVec2();
/* 179 */     nGetMinorTickSize(vec);
/* 180 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetMinorTickSize(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setMinorTickSize(ImVec2 minorTickSize) {
/* 188 */     nSetMinorTickSize(minorTickSize.x, minorTickSize.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetMinorTickSize(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getMajorGridSize() {
/* 197 */     ImVec2 vec = new ImVec2();
/* 198 */     nGetMajorGridSize(vec);
/* 199 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetMajorGridSize(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setMajorGridSize(ImVec2 majorGridSize) {
/* 207 */     nSetMajorGridSize(majorGridSize.x, majorGridSize.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetMajorGridSize(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getMinorGridSize() {
/* 216 */     ImVec2 vec = new ImVec2();
/* 217 */     nGetMinorGridSize(vec);
/* 218 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetMinorGridSize(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setMinorGridSize(ImVec2 minorGridSize) {
/* 226 */     nSetMinorGridSize(minorGridSize.x, minorGridSize.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetMinorGridSize(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getPlotPadding() {
/* 235 */     ImVec2 vec = new ImVec2();
/* 236 */     nGetPlotPadding(vec);
/* 237 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetPlotPadding(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setPlotPadding(ImVec2 plotPadding) {
/* 245 */     nSetPlotPadding(plotPadding.x, plotPadding.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetPlotPadding(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getLabelPadding() {
/* 254 */     ImVec2 vec = new ImVec2();
/* 255 */     nGetLabelPadding(vec);
/* 256 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetLabelPadding(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setLabelPadding(ImVec2 labelPadding) {
/* 264 */     nSetLabelPadding(labelPadding.x, labelPadding.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetLabelPadding(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getLegendPadding() {
/* 273 */     ImVec2 vec = new ImVec2();
/* 274 */     nGetLegendPadding(vec);
/* 275 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetLegendPadding(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setLegendPadding(ImVec2 legendPadding) {
/* 283 */     nSetLegendPadding(legendPadding.x, legendPadding.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetLegendPadding(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getLegendInnerPadding() {
/* 292 */     ImVec2 vec = new ImVec2();
/* 293 */     nGetLegendInnerPadding(vec);
/* 294 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetLegendInnerPadding(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setLegendInnerPadding(ImVec2 legendInnerPadding) {
/* 302 */     nSetLegendInnerPadding(legendInnerPadding.x, legendInnerPadding.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetLegendInnerPadding(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getLegendSpacing() {
/* 311 */     ImVec2 vec = new ImVec2();
/* 312 */     nGetLegendSpacing(vec);
/* 313 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetLegendSpacing(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setLegendSpacing(ImVec2 legendSpacing) {
/* 321 */     nSetLegendSpacing(legendSpacing.x, legendSpacing.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetLegendSpacing(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getMousePosPadding() {
/* 330 */     ImVec2 vec = new ImVec2();
/* 331 */     nGetMousePosPadding(vec);
/* 332 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetMousePosPadding(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setMousePosPadding(ImVec2 mousePosPadding) {
/* 340 */     nSetMousePosPadding(mousePosPadding.x, mousePosPadding.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetMousePosPadding(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getAnnotationPadding() {
/* 349 */     ImVec2 vec = new ImVec2();
/* 350 */     nGetAnnotationPadding(vec);
/* 351 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetAnnotationPadding(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setAnnotationPadding(ImVec2 annotationPadding) {
/* 359 */     nSetAnnotationPadding(annotationPadding.x, annotationPadding.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetAnnotationPadding(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getFitPadding() {
/* 368 */     ImVec2 vec = new ImVec2();
/* 369 */     nGetFitPadding(vec);
/* 370 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetFitPadding(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setFitPadding(ImVec2 fitPadding) {
/* 378 */     nSetFitPadding(fitPadding.x, fitPadding.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetFitPadding(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getPlotDefaultSize() {
/* 387 */     ImVec2 vec = new ImVec2();
/* 388 */     nGetPlotDefaultSize(vec);
/* 389 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetPlotDefaultSize(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setPlotDefaultSize(ImVec2 plotDefaultSize) {
/* 397 */     nSetPlotDefaultSize(plotDefaultSize.x, plotDefaultSize.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetPlotDefaultSize(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getPlotMinSize() {
/* 406 */     ImVec2 vec = new ImVec2();
/* 407 */     nGetPlotMinSize(vec);
/* 408 */     return vec;
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nGetPlotMinSize(ImVec2 paramImVec2);
/*     */ 
/*     */   
/*     */   public void setPlotMinSize(ImVec2 plotMinSize) {
/* 416 */     nSetPlotMinSize(plotMinSize.x, plotMinSize.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetPlotMinSize(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec4[] getColors() {
/* 425 */     float[] w = new float[25];
/* 426 */     float[] x = new float[25];
/* 427 */     float[] y = new float[25];
/* 428 */     float[] z = new float[25];
/*     */     
/* 430 */     nGetColors(w, x, y, z, 25);
/*     */     
/* 432 */     ImVec4[] colors = new ImVec4[25];
/* 433 */     for (int i = 0; i < 25; i++) {
/* 434 */       colors[i] = new ImVec4(w[i], x[i], y[i], z[i]);
/*     */     }
/* 436 */     return colors;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nGetColors(float[] paramArrayOffloat1, float[] paramArrayOffloat2, float[] paramArrayOffloat3, float[] paramArrayOffloat4, int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColors(ImVec4[] colors) {
/* 453 */     float[] w = new float[25];
/* 454 */     float[] x = new float[25];
/* 455 */     float[] y = new float[25];
/* 456 */     float[] z = new float[25];
/*     */     
/* 458 */     for (int i = 0; i < 25; i++) {
/* 459 */       w[i] = (colors[i]).w;
/* 460 */       x[i] = (colors[i]).x;
/* 461 */       y[i] = (colors[i]).y;
/* 462 */       z[i] = (colors[i]).z;
/*     */     } 
/*     */     
/* 465 */     nSetColors(w, x, y, z, 25);
/*     */   }
/*     */   
/*     */   private native void nSetColors(float[] paramArrayOffloat1, float[] paramArrayOffloat2, float[] paramArrayOffloat3, float[] paramArrayOffloat4, int paramInt);
/*     */   
/*     */   public native int getColormap();
/*     */   
/*     */   public native void setColormap(int paramInt);
/*     */   
/*     */   public native boolean isAntiAliasedLines();
/*     */   
/*     */   public native void setAntiAliasedLines(boolean paramBoolean);
/*     */   
/*     */   public native boolean isUseLocalTime();
/*     */   
/*     */   public native void setUseLocalTime(boolean paramBoolean);
/*     */   
/*     */   public native boolean isUseISO8601();
/*     */   
/*     */   public native void setUseISO8601(boolean paramBoolean);
/*     */   
/*     */   public native boolean isUse24HourClock();
/*     */   
/*     */   public native void setUse24HourClock(boolean paramBoolean);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\implot\ImPlotStyle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */