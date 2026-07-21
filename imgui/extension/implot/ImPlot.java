/*      */ package imgui.extension.implot;
/*      */ 
/*      */ import imgui.ImDrawList;
/*      */ import imgui.ImVec2;
/*      */ import imgui.ImVec4;
/*      */ import imgui.type.ImBoolean;
/*      */ import imgui.type.ImDouble;
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class ImPlot
/*      */ {
/*   13 */   private static final ImDrawList IM_DRAW_LIST = new ImDrawList(0L);
/*      */   
/*   15 */   private static final ImPlotContext IMPLOT_CONTEXT = new ImPlotContext(0L);
/*   16 */   private static final ImPlotPoint IMPLOT_POINT = new ImPlotPoint(0L);
/*   17 */   private static final ImPlotLimits IMPLOT_LIMITS = new ImPlotLimits(0L);
/*   18 */   private static final ImPlotStyle IMPLOT_STYLE = new ImPlotStyle(0L);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImPlotContext createContext() {
/*   38 */     IMPLOT_CONTEXT.ptr = nCreateContext();
/*   39 */     return IMPLOT_CONTEXT;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native long nCreateContext();
/*      */ 
/*      */ 
/*      */   
/*      */   public static void destroyContext(ImPlotContext ctx) {
/*   50 */     nDestroyContext(ctx.ptr);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nDestroyContext(long paramLong);
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImPlotContext getCurrentContext() {
/*   61 */     IMPLOT_CONTEXT.ptr = nGetCurrentContext();
/*   62 */     return IMPLOT_CONTEXT;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native long nGetCurrentContext();
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setCurrentContext(ImPlotContext ctx) {
/*   73 */     nSetCurrentContext(ctx.ptr);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nSetCurrentContext(long paramLong);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean beginPlot(String paramString);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean beginPlot(String paramString1, String paramString2, String paramString3);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean beginPlot(String titleID, String xLabel, String yLabel, ImVec2 size) {
/*  146 */     return nBeginPlot(titleID, xLabel, yLabel, size.x, size.y);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native boolean nBeginPlot(String paramString1, String paramString2, String paramString3, float paramFloat1, float paramFloat2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean beginPlot(String titleID, String xLabel, String yLabel, ImVec2 size, int flags, int xFlags, int yFlags) {
/*  175 */     return nBeginPlot(titleID, xLabel, yLabel, size.x, size.y, flags, xFlags, yFlags);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native boolean nBeginPlot(String paramString1, String paramString2, String paramString3, float paramFloat1, float paramFloat2, int paramInt1, int paramInt2, int paramInt3);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean beginPlot(String titleID, String xLabel, String yLabel, ImVec2 size, int flags, int xFlags, int yFlags, int y2Flags, int y3Flags, String y2Label, String y3Label) {
/*  215 */     return nBeginPlot(titleID, xLabel, yLabel, size.x, size.y, flags, xFlags, yFlags, y2Flags, y3Flags, y2Label, y3Label);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native boolean nBeginPlot(String paramString1, String paramString2, String paramString3, float paramFloat1, float paramFloat2, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, String paramString4, String paramString5);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void endPlot();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static <T extends Number> void convertArrays(T[] xs, T[] ys, double[] xsOut, double[] ysOut) {
/*  259 */     if (xs.length != ys.length) {
/*  260 */       throw new IllegalArgumentException("Invalid length for arrays");
/*      */     }
/*      */     
/*  263 */     for (int i = 0; i < xs.length; i++) {
/*  264 */       xsOut[i] = xs[i].doubleValue();
/*  265 */       ysOut[i] = ys[i].doubleValue();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static <T extends Number> void convertArrays(T[] xs, T[] ys1, T[] ys2, double[] xsOut, double[] ysOut1, double[] ysOut2) {
/*  273 */     if (xs.length != ys1.length || xs.length != ys2.length) {
/*  274 */       throw new IllegalArgumentException("Invalid length for arrays");
/*      */     }
/*      */     
/*  277 */     for (int i = 0; i < xs.length; i++) {
/*  278 */       xsOut[i] = xs[i].doubleValue();
/*  279 */       ysOut1[i] = ys1[i].doubleValue();
/*  280 */       ysOut2[i] = ys2[i].doubleValue();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotLine(String labelID, T[] xs, T[] ys) {
/*  289 */     plotLine(labelID, xs, ys, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotLine(String labelID, T[] xs, T[] ys, int offset) {
/*  297 */     double[] x = new double[xs.length];
/*  298 */     double[] y = new double[ys.length];
/*  299 */     convertArrays(xs, ys, x, y);
/*      */     
/*  301 */     nPlotLine(labelID, x, y, x.length, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotLine(String labelID, double[] xs, double[] ys, int size, int offset) {
/*  308 */     nPlotLine(labelID, xs, ys, size, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotLine(String paramString, double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, int paramInt1, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotScatter(String labelID, T[] xs, T[] ys) {
/*  320 */     plotScatter(labelID, xs, ys, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotScatter(String labelID, T[] xs, T[] ys, int offset) {
/*  328 */     double[] x = new double[xs.length];
/*  329 */     double[] y = new double[ys.length];
/*  330 */     convertArrays(xs, ys, x, y);
/*      */     
/*  332 */     nPlotScatter(labelID, x, y, x.length, offset);
/*      */   }
/*      */   
/*      */   public static void plotScatter(String labelID, double[] xs, double[] ys, int size, int offset) {
/*  336 */     nPlotScatter(labelID, xs, ys, size, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotScatter(String paramString, double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, int paramInt1, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotStairs(String labelID, T[] xs, T[] ys) {
/*  348 */     plotStairs(labelID, xs, ys, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotStairs(String labelID, T[] xs, T[] ys, int offset) {
/*  356 */     double[] x = new double[xs.length];
/*  357 */     double[] y = new double[ys.length];
/*  358 */     convertArrays(xs, ys, x, y);
/*      */     
/*  360 */     nPlotStairs(labelID, x, y, x.length, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotStairs(String labelID, double[] xs, double[] ys, int size, int offset) {
/*  367 */     nPlotStairs(labelID, xs, ys, size, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotStairs(String paramString, double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, int paramInt1, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotShaded(String labelID, T[] xs, T[] ys, int yRef) {
/*  379 */     plotShaded(labelID, xs, ys, yRef, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotShaded(String labelID, T[] xs, T[] ys1, T[] ys2) {
/*  387 */     plotShaded(labelID, xs, ys1, ys2, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotShaded(String labelID, T[] xs, T[] ys, int yRef, int offset) {
/*  395 */     double[] x = new double[xs.length];
/*  396 */     double[] y = new double[ys.length];
/*  397 */     convertArrays(xs, ys, x, y);
/*      */     
/*  399 */     nPlotShaded(labelID, x, y, x.length, yRef, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotShaded(String labelID, T[] xs, T[] ys1, T[] ys2, int offset) {
/*  407 */     double[] x = new double[xs.length];
/*  408 */     double[] y1 = new double[ys1.length];
/*  409 */     double[] y2 = new double[ys2.length];
/*  410 */     convertArrays(xs, ys1, ys2, x, y1, y2);
/*      */     
/*  412 */     nPlotShaded(labelID, x, y1, y2, x.length, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotShaded(String labelID, double[] xs, double[] ys, int size, int yRef, int offset) {
/*  419 */     nPlotShaded(labelID, xs, ys, size, yRef, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotShaded(String paramString, double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, int paramInt1, int paramInt2, int paramInt3);
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotShaded(String labelID, double[] xs, double[] ys1, double[] ys2, int size, int offset) {
/*  430 */     nPlotShaded(labelID, xs, ys1, ys2, size, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotShaded(String paramString, double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, double[] paramArrayOfdouble3, int paramInt1, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotBars(String labelID, T[] xs, T[] ys) {
/*  442 */     plotBars(labelID, xs, ys, 0.67F, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotBars(String labelID, T[] xs, T[] ys, float width) {
/*  451 */     plotBars(labelID, xs, ys, width, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotBars(String labelID, T[] xs, T[] ys, float width, int offset) {
/*  460 */     double[] x = new double[xs.length];
/*  461 */     double[] y = new double[ys.length];
/*  462 */     convertArrays(xs, ys, x, y);
/*      */     
/*  464 */     nPlotBars(labelID, x, y, x.length, width, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotBars(String labelID, double[] xs, double[] ys, int size, float width, int offset) {
/*  472 */     nPlotBars(labelID, xs, ys, size, width, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotBars(String paramString, double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, int paramInt1, float paramFloat, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotBarsH(String labelID, T[] xs, T[] ys) {
/*  484 */     plotBarsH(labelID, xs, ys, 0.67F, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotBarsH(String labelID, T[] xs, T[] ys, float height) {
/*  493 */     plotBarsH(labelID, xs, ys, height, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotBarsH(String labelID, T[] xs, T[] ys, float height, int offset) {
/*  502 */     double[] x = new double[xs.length];
/*  503 */     double[] y = new double[ys.length];
/*  504 */     convertArrays(xs, ys, x, y);
/*      */     
/*  506 */     nPlotBarsH(labelID, x, y, x.length, height, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotBarsH(String labelID, double[] xs, double[] ys, int size, float height, int offset) {
/*  514 */     nPlotBarsH(labelID, xs, ys, size, height, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotBarsH(String paramString, double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, int paramInt1, float paramFloat, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotErrorBars(String labelID, T[] xs, T[] ys, T[] err) {
/*  526 */     plotErrorBars(labelID, xs, ys, err, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotErrorBars(String labelID, T[] xs, T[] ys, T[] err, int offset) {
/*  534 */     double[] x = new double[xs.length];
/*  535 */     double[] y = new double[ys.length];
/*  536 */     double[] errOut = new double[err.length];
/*  537 */     convertArrays(xs, ys, x, y);
/*  538 */     convertArrays(xs, err, x, errOut);
/*      */     
/*  540 */     nPlotErrorBars(labelID, x, y, errOut, x.length, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotErrorBars(String labelID, double[] xs, double[] ys, double[] err, int size, int offset) {
/*  547 */     nPlotErrorBars(labelID, xs, ys, err, size, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotErrorBars(String paramString, double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, double[] paramArrayOfdouble3, int paramInt1, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotErrorBarsH(String labelID, T[] xs, T[] ys, T[] err) {
/*  559 */     plotErrorBarsH(labelID, xs, ys, err, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotErrorBarsH(String labelID, T[] xs, T[] ys, T[] err, int offset) {
/*  567 */     double[] x = new double[xs.length];
/*  568 */     double[] y = new double[ys.length];
/*  569 */     double[] errOut = new double[err.length];
/*  570 */     convertArrays(xs, ys, x, y);
/*  571 */     convertArrays(xs, err, x, errOut);
/*      */     
/*  573 */     nPlotErrorBarsH(labelID, x, y, errOut, x.length, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotErrorBarsH(String labelID, double[] xs, double[] ys, double[] err, int size, int offset) {
/*  580 */     nPlotErrorBarsH(labelID, xs, ys, err, size, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotErrorBarsH(String paramString, double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, double[] paramArrayOfdouble3, int paramInt1, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotStems(String labelID, T[] values, int yRef) {
/*  592 */     plotStems(labelID, values, yRef, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotStems(String labelID, T[] values, int yRef, int offset) {
/*  600 */     double[] v = new double[values.length];
/*  601 */     for (int i = 0; i < values.length; i++) {
/*  602 */       v[i] = values[i].doubleValue();
/*      */     }
/*      */     
/*  605 */     nPlotStems(labelID, v, v.length, yRef, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotStems(String labelID, double[] values, int size, int yRef, int offset) {
/*  612 */     nPlotStems(labelID, values, size, yRef, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotStems(String paramString, double[] paramArrayOfdouble, int paramInt1, int paramInt2, int paramInt3);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotVLines(String labelID, T[] values) {
/*  624 */     plotVLines(labelID, values, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotVLines(String labelID, T[] values, int offset) {
/*  632 */     double[] v = new double[values.length];
/*  633 */     for (int i = 0; i < values.length; i++) {
/*  634 */       v[i] = values[i].doubleValue();
/*      */     }
/*      */     
/*  637 */     nPlotVLines(labelID, v, v.length, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotVLines(String labelID, double[] values, int size, int offset) {
/*  644 */     nPlotVLines(labelID, values, size, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotVLines(String paramString, double[] paramArrayOfdouble, int paramInt1, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotHLines(String labelID, T[] values) {
/*  656 */     plotHLines(labelID, values, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotHLines(String labelID, T[] values, int offset) {
/*  664 */     double[] v = new double[values.length];
/*  665 */     for (int i = 0; i < values.length; i++) {
/*  666 */       v[i] = values[i].doubleValue();
/*      */     }
/*      */     
/*  669 */     nPlotHLines(labelID, v, v.length, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotHLines(String labelID, double[] values, int size, int offset) {
/*  676 */     nPlotHLines(labelID, values, size, offset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotHLines(String paramString, double[] paramArrayOfdouble, int paramInt1, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotPieChart(String[] labelIDs, T[] values, double x, double y, double radius) {
/*  688 */     double[] v = new double[values.length];
/*  689 */     for (int i = 0; i < values.length; i++) {
/*  690 */       v[i] = values[i].doubleValue();
/*      */     }
/*      */     
/*  693 */     String labelIDsSs = "";
/*  694 */     boolean first = true;
/*  695 */     int maxSize = 0;
/*  696 */     for (String s : labelIDs) {
/*  697 */       if (first) {
/*  698 */         first = false;
/*      */       } else {
/*      */         
/*  701 */         labelIDsSs = labelIDsSs + "\n";
/*      */         
/*  703 */         if (s.length() > maxSize) {
/*  704 */           maxSize = s.length();
/*      */         }
/*      */         
/*  707 */         labelIDsSs = labelIDsSs + s.replace("\n", "");
/*      */       } 
/*      */     } 
/*  710 */     nPlotPieChart(labelIDsSs, maxSize, v, v.length, x, y, radius);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotPieChart(String labelIDsSs, int strLen, double[] values, int size, double x, double y, double radius) {
/*  717 */     nPlotPieChart(labelIDsSs, strLen, values, size, x, y, radius);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotPieChart(String paramString, int paramInt1, double[] paramArrayOfdouble, int paramInt2, double paramDouble1, double paramDouble2, double paramDouble3);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotHeatmap(String labelID, T[][] values, int offset) {
/*  752 */     double[] v = new double[values.length * (values[0]).length];
/*  753 */     int pos = 0;
/*  754 */     for (T[] a : values) {
/*  755 */       for (T p : a) {
/*  756 */         v[pos++] = p.doubleValue();
/*      */       }
/*      */     } 
/*      */     
/*  760 */     nPlotHeatmap(labelID, v, (values[0]).length, values.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotHeatmap(String labelID, double[] values, int rows, int cols) {
/*  768 */     nPlotHeatmap(labelID, values, rows, cols);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotHeatmap(String paramString, double[] paramArrayOfdouble, int paramInt1, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> double plotHistogram(String labelID, T[] values) {
/*  786 */     double[] v = new double[values.length];
/*  787 */     for (int i = 0; i < values.length; i++) {
/*  788 */       v[i] = values[i].doubleValue();
/*      */     }
/*      */     
/*  791 */     return nPlotHistogram(labelID, v, v.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double plotHistogram(String labelID, double[] values, int size) {
/*  798 */     return nPlotHistogram(labelID, values, size);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native double nPlotHistogram(String paramString, double[] paramArrayOfdouble, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> double plotHistogram2D(String labelID, T[] xs, T[] ys) {
/*  810 */     double[] x = new double[xs.length];
/*  811 */     double[] y = new double[ys.length];
/*  812 */     convertArrays(xs, ys, x, y);
/*      */     
/*  814 */     return nPlotHistogram2D(labelID, x, y, x.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double plotHistogram2D(String labelID, double[] xs, double[] ys, int size) {
/*  821 */     return nPlotHistogram2D(labelID, xs, ys, size);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native double nPlotHistogram2D(String paramString, double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Number> void plotDigital(String labelID, T[] xs, T[] ys) {
/*  838 */     double[] x = new double[xs.length];
/*  839 */     double[] y = new double[ys.length];
/*  840 */     convertArrays(xs, ys, x, y);
/*      */     
/*  842 */     nPlotDigital(labelID, x, y, x.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotDigital(String labelID, double[] xs, double[] ys, int size) {
/*  849 */     nPlotDigital(labelID, xs, ys, size);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotDigital(String paramString, double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void plotText(String text, double x, double y) {
/*  864 */     plotText(text, x, y, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void plotText(String paramString, double paramDouble1, double paramDouble2, boolean paramBoolean);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void plotDummy(String paramString);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void setNextPlotLimits(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void setNextPlotLimitsX(double paramDouble1, double paramDouble2, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void setNextPlotLimitsY(double paramDouble1, double paramDouble2, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void linkNextPlotLimits(ImDouble xmin, ImDouble xmax, ImDouble ymin, ImDouble ymax) {
/*  914 */     linkNextPlotLimits(xmin, xmax, ymin, ymax, null, null, null, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void linkNextPlotLimits(ImDouble xmin, ImDouble xmax, ImDouble ymin, ImDouble ymax, ImDouble ymin2, ImDouble ymax2) {
/*  922 */     linkNextPlotLimits(xmin, xmax, ymin, ymax, ymin2, ymax2, null, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void linkNextPlotLimits(ImDouble xmin, ImDouble xmax, ImDouble ymin, ImDouble ymax, ImDouble ymin2, ImDouble ymax2, ImDouble ymin3, ImDouble ymax3) {
/*  930 */     nLinkNextPlotLimits(xmin.getData(), xmax.getData(), ymin.getData(), ymax.getData(), ymin2.getData(), ymax2.getData(), ymin3.getData(), ymax3.getData());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nLinkNextPlotLimits(double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, double[] paramArrayOfdouble3, double[] paramArrayOfdouble4, double[] paramArrayOfdouble5, double[] paramArrayOfdouble6, double[] paramArrayOfdouble7, double[] paramArrayOfdouble8);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void fitNextPlotAxes() {
/*  942 */     fitNextPlotAxes(true, true, true, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void fitNextPlotAxes(boolean x, boolean y) {
/*  950 */     fitNextPlotAxes(x, y, true, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void fitNextPlotAxes(boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setNextPlotTicksX(double xMin, double xMax, int nTicks) {
/*  967 */     setNextPlotTicksX(xMin, xMax, nTicks, null, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setNextPlotTicksX(double xMin, double xMax, int nTicks, String[] labels, boolean keepDefault) {
/*  975 */     String[] labelStrings = new String[4];
/*  976 */     for (int i = 0; i < 4; i++) {
/*  977 */       if (labels != null && i < labels.length) {
/*  978 */         labelStrings[i] = labels[i];
/*      */       } else {
/*  980 */         labelStrings[i] = null;
/*      */       } 
/*      */     } 
/*      */     
/*  984 */     nSetNextPlotTicksX(xMin, xMax, nTicks, labelStrings[0], labelStrings[1], labelStrings[2], labelStrings[3], keepDefault);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setNextPlotTicksX(double xMin, double xMax, int nTicks, String s1, String s2, String s3, String s4, boolean keepDefault) {
/*  992 */     nSetNextPlotTicksX(xMin, xMax, nTicks, s1, s2, s3, s4, keepDefault);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nSetNextPlotTicksX(double paramDouble1, double paramDouble2, int paramInt, String paramString1, String paramString2, String paramString3, String paramString4, boolean paramBoolean);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setNextPlotTicksY(double xMin, double xMax, int nTicks) {
/* 1005 */     setNextPlotTicksY(xMin, xMax, nTicks, null, false, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setNextPlotTicksY(double xMin, double xMax, int nTicks, String[] labels, boolean keepDefault) {
/* 1013 */     setNextPlotTicksY(xMin, xMax, nTicks, labels, keepDefault, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setNextPlotTicksY(double xMin, double xMax, int nTicks, String[] labels, boolean keepDefault, int yAxis) {
/* 1021 */     String[] labelStrings = new String[4];
/* 1022 */     for (int i = 0; i < 4; i++) {
/* 1023 */       if (labels != null && i < labels.length) {
/* 1024 */         labelStrings[i] = labels[i];
/*      */       } else {
/* 1026 */         labelStrings[i] = null;
/*      */       } 
/*      */     } 
/*      */     
/* 1030 */     nSetNextPlotTicksY(xMin, xMax, nTicks, labelStrings[0], labelStrings[1], labelStrings[2], labelStrings[3], keepDefault, yAxis);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setNextPlotTicksY(double xMin, double xMax, int nTicks, String s1, String s2, String s3, String s4, boolean keepDefault, int yAxis) {
/* 1038 */     nSetNextPlotTicksY(xMin, xMax, nTicks, s1, s2, s3, s4, keepDefault, yAxis);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nSetNextPlotTicksY(double paramDouble1, double paramDouble2, int paramInt1, String paramString1, String paramString2, String paramString3, String paramString4, boolean paramBoolean, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void setNextPlotFormatX(String paramString);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setNextPlotFormatY(String fmt) {
/* 1059 */     setNextPlotFormatY(fmt, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void setNextPlotFormatY(String paramString, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void setPlotYAxis(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void hideNextItem() {
/* 1083 */     hideNextItem(true, 2);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void hideNextItem(boolean paramBoolean, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImPlotPoint pixelsToPlot(ImVec2 pix, int yAxis) {
/* 1099 */     IMPLOT_POINT.ptr = nPixelsToPlot(pix.x, pix.y, yAxis);
/* 1100 */     return IMPLOT_POINT;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImPlotPoint pixelsToPlot(float x, float y, int yAxis) {
/* 1109 */     IMPLOT_POINT.ptr = nPixelsToPlot(x, y, yAxis);
/* 1110 */     return IMPLOT_POINT;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native long nPixelsToPlot(float paramFloat1, float paramFloat2, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImVec2 plotToPixels(ImPlotPoint plt, int yAxis) {
/* 1123 */     return plotToPixels(plt.getX(), plt.getY(), yAxis);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImVec2 plotToPixels(double x, double y, int yAxis) {
/* 1131 */     ImVec2 value = new ImVec2();
/* 1132 */     nPlotToPixels(x, y, yAxis, value);
/* 1133 */     return value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPlotToPixels(double paramDouble1, double paramDouble2, int paramInt, ImVec2 paramImVec2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImVec2 getPlotPos() {
/* 1147 */     ImVec2 value = new ImVec2();
/* 1148 */     getPlotPos(value);
/* 1149 */     return value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void getPlotPos(ImVec2 paramImVec2);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImVec2 getPlotSize() {
/* 1161 */     ImVec2 value = new ImVec2();
/* 1162 */     getPlotSize(value);
/* 1163 */     return value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void getPlotSize(ImVec2 paramImVec2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean isPlotHovered();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean isPlotXAxisHovered();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean isPlotYAxisHovered(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImPlotPoint getPlotMousePos(int yAxis) {
/* 1204 */     IMPLOT_POINT.ptr = nGetPlotMousePos(yAxis);
/* 1205 */     return IMPLOT_POINT;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native long nGetPlotMousePos(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImPlotLimits getPlotLimits(int yAxis) {
/* 1219 */     IMPLOT_LIMITS.ptr = nGetPlotLimits(yAxis);
/* 1220 */     return IMPLOT_LIMITS;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native long nGetPlotLimits(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean isPlotSelected();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImPlotLimits getPlotSelection(int yAxis) {
/* 1242 */     IMPLOT_LIMITS.ptr = nGetPlotSelection(yAxis);
/* 1243 */     return IMPLOT_LIMITS;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native long nGetPlotSelection(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean isPlotQueried();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImPlotLimits getPlotQuery(int yAxis) {
/* 1265 */     IMPLOT_LIMITS.ptr = nGetPlotQuery(yAxis);
/* 1266 */     return IMPLOT_LIMITS;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native long nGetPlotQuery(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setPlotQuery(ImPlotLimits query, int yAxis) {
/* 1279 */     nSetPlotQuery(query.ptr, yAxis);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nSetPlotQuery(long paramLong, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void annotate(double x, double y, ImVec2 pixOffset, String... fmt) {
/* 1296 */     annotate(x, y, pixOffset, new ImVec4(0.0F, 0.0F, 0.0F, 0.0F), fmt);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void annotate(double x, double y, ImVec2 pixOffset, ImVec4 color, String... fmt) {
/* 1303 */     nAnnotate(x, y, pixOffset.x, pixOffset.y, color.w, color.x, color.y, color.z, (fmt.length > 0) ? fmt[0] : null, (fmt.length > 1) ? fmt[1] : null, (fmt.length > 2) ? fmt[2] : null, (fmt.length > 3) ? fmt[3] : null, (fmt.length > 4) ? fmt[4] : null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nAnnotate(double paramDouble1, double paramDouble2, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, String paramString1, String paramString2, String paramString3, String paramString4, String paramString5);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void annotateClamped(double x, double y, ImVec2 pixOffset, String... fmt) {
/* 1332 */     annotateClamped(x, y, pixOffset, new ImVec4(0.0F, 0.0F, 0.0F, 0.0F), fmt);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void annotateClamped(double x, double y, ImVec2 pixOffset, ImVec4 color, String... fmt) {
/* 1339 */     nAnnotateClamped(x, y, pixOffset.x, pixOffset.y, color.w, color.x, color.y, color.z, (fmt.length > 0) ? fmt[0] : null, (fmt.length > 1) ? fmt[1] : null, (fmt.length > 2) ? fmt[2] : null, (fmt.length > 3) ? fmt[3] : null, (fmt.length > 4) ? fmt[4] : null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nAnnotateClamped(double paramDouble1, double paramDouble2, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, String paramString1, String paramString2, String paramString3, String paramString4, String paramString5);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragLineX(String id, double xValue, boolean showLabel, ImVec4 color, float thickness) {
/* 1371 */     return nDragLineX(id, xValue, showLabel, color.w, color.x, color.y, color.z, thickness);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native boolean nDragLineX(String paramString, double paramDouble, boolean paramBoolean, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5);
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragLineY(String id, double yValue, boolean showLabel, ImVec4 color, float thickness) {
/* 1382 */     return nDragLineY(id, yValue, showLabel, color.w, color.x, color.y, color.z, thickness);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native boolean nDragLineY(String paramString, double paramDouble, boolean paramBoolean, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5);
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean dragPoint(String id, double x, double y, boolean showLabel, ImVec4 color, float radius) {
/* 1393 */     return nDragPoint(id, x, y, showLabel, color.w, color.x, color.y, color.z, radius);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native boolean nDragPoint(String paramString, double paramDouble1, double paramDouble2, boolean paramBoolean, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void setLegendLocation(int paramInt1, int paramInt2, boolean paramBoolean);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void setMousePosLocation(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean isLegendEntryHovered(String paramString);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean beginLegendPopup(String labelID) {
/* 1430 */     return beginLegendPopup(labelID, 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean beginLegendPopup(String paramString, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void endLegendPopup();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean beginDragDropTarget();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean beginDragDropTargetX();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean beginDragDropTargetY(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean beginDragDropTargetLegend();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void endDragDropTarget();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean beginDragDropSource(int paramInt1, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean beginDragDropSourceX(int paramInt1, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean beginDragDropSourceY(int paramInt1, int paramInt2, int paramInt3);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean beginDragDropSourceItem(String paramString, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void endDragDropSource();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImPlotStyle getStyle() {
/* 1529 */     IMPLOT_STYLE.ptr = nGetStyle();
/* 1530 */     return IMPLOT_STYLE;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native long nGetStyle();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void styleColorsAuto();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void styleColorsClassic();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void styleColorsDark();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void styleColorsLight();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void pushStyleColor(int paramInt, long paramLong);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void pushStyleColor(int idx, ImVec4 col) {
/* 1576 */     nPushStyleColor(idx, col.w, col.x, col.y, col.z);
/*      */   }
/*      */ 
/*      */   
/*      */   private static native void nPushStyleColor(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*      */ 
/*      */   
/*      */   public static void popStyleColor() {
/* 1584 */     popStyleColor(1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void popStyleColor(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void pushStyleVar(int paramInt, float paramFloat);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void pushStyleVar(int paramInt1, int paramInt2);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void pushStyleVar(int idx, ImVec2 val) {
/* 1609 */     nPushStyleVar(idx, val.x, val.y);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nPushStyleVar(int paramInt, float paramFloat1, float paramFloat2);
/*      */ 
/*      */ 
/*      */   
/*      */   public static void popStyleVar() {
/* 1620 */     popStyleVar(1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void popStyleVar(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImVec4 getLastItemColor() {
/* 1634 */     return new ImVec4(nGetLastItemColorS(0), nGetLastItemColorS(1), nGetLastItemColorS(2), nGetLastItemColorS(3));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native float nGetLastItemColorS(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native String getStyleColorName(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native String getMarkerName(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int addColormap(String name, ImVec4[] cols) {
/* 1672 */     float[] w = new float[cols.length];
/* 1673 */     float[] x = new float[cols.length];
/* 1674 */     float[] y = new float[cols.length];
/* 1675 */     float[] z = new float[cols.length];
/*      */     
/* 1677 */     for (int i = 0; i < cols.length; i++) {
/* 1678 */       w[i] = (cols[i]).w;
/* 1679 */       x[i] = (cols[i]).x;
/* 1680 */       y[i] = (cols[i]).y;
/* 1681 */       z[i] = (cols[i]).z;
/*      */     } 
/*      */     
/* 1684 */     return nAddColormap(name, w, x, y, z, cols.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native int nAddColormap(String paramString, float[] paramArrayOffloat1, float[] paramArrayOffloat2, float[] paramArrayOffloat3, float[] paramArrayOffloat4, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native int getColormapCount();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native String getColormapName(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native int getColormapIndex(String paramString);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void pushColormap(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void pushColormap(String paramString);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void popColormap() {
/* 1735 */     popColormap(1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void popColormap(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImVec4 nextColormapColor() {
/* 1750 */     ImVec4 vec = new ImVec4();
/* 1751 */     nNextColormapColor(vec);
/* 1752 */     return vec;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nNextColormapColor(ImVec4 paramImVec4);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native int getColormapSize(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImVec4 getColormapColor(int idx, int cmap) {
/* 1770 */     ImVec4 vec = new ImVec4();
/* 1771 */     nGetColormapColor(idx, cmap, vec);
/* 1772 */     return vec;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nGetColormapColor(int paramInt1, int paramInt2, ImVec4 paramImVec4);
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImVec4 sampleColormap(float t, int cmap) {
/* 1783 */     ImVec4 vec = new ImVec4();
/* 1784 */     nSampleColormap(t, cmap, vec);
/* 1785 */     return vec;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nSampleColormap(float paramFloat, int paramInt, ImVec4 paramImVec4);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void colormapScale(String paramString, double paramDouble1, double paramDouble2, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean colormapSlider(String paramString, float paramFloat, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean colormapButton(String paramString, int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void bustColorCache() {
/* 1823 */     bustColorCache(null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void bustColorCache(String paramString);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void itemIcon(ImVec4 col) {
/* 1847 */     nItemIcon(col.w, col.x, col.y, col.z);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native void nItemIcon(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void colormapIcon(int paramInt);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ImDrawList getPlotDrawList() {
/* 1865 */     IM_DRAW_LIST.ptr = nGetPlotDrawList();
/* 1866 */     return IM_DRAW_LIST;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static native long nGetPlotDrawList();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void pushPlotClipRect(float paramFloat);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void popPlotClipRect();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean showStyleSelector(String paramString);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native boolean showColormapSelector(String paramString);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void showStyleEditor();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void showUserGuide();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static native void showMetricsWindow();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void showDemoWindow(ImBoolean pOpen) {
/* 1930 */     nShowDemoWindow(pOpen.getData());
/*      */   }
/*      */   
/*      */   private static native void nShowDemoWindow(boolean[] paramArrayOfboolean);
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\implot\ImPlot.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */