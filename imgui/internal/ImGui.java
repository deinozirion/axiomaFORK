/*     */ package imgui.internal;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImVec2;
/*     */ import imgui.type.ImFloat;
/*     */ import imgui.type.ImInt;
/*     */ 
/*     */ public final class ImGui extends ImGui {
/*   8 */   private static final ImGuiDockNode DOCK_NODE = new ImGuiDockNode(0L);
/*     */   
/*  10 */   private static final ImGuiWindow IMGUI_CURRENT_WINDOW = new ImGuiWindow(0L);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ImVec2 calcItemSize(float sizeX, float sizeY, float defaultW, float defaultH) {
/*  20 */     ImVec2 value = new ImVec2();
/*  21 */     calcItemSize(sizeX, sizeY, defaultW, defaultH, value);
/*  22 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void calcItemSize(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float calcItemSizeX(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float calcItemSizeY(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void pushItemFlag(int paramInt, boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void popItemFlag();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void dockBuilderDockWindow(String paramString, int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ImGuiDockNode dockBuilderGetNode(int nodeId) {
/*  60 */     DOCK_NODE.ptr = nDockBuilderGetNode(nodeId);
/*  61 */     return DOCK_NODE;
/*     */   }
/*     */ 
/*     */   
/*     */   private static native long nDockBuilderGetNode(int paramInt);
/*     */ 
/*     */   
/*     */   public static ImGuiDockNode dockBuilderGetCentralNode(int nodeId) {
/*  69 */     DOCK_NODE.ptr = nDockBuilderGetCentralNode(nodeId);
/*  70 */     return DOCK_NODE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native long nDockBuilderGetCentralNode(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native int dockBuilderAddNode();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native int dockBuilderAddNode(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native int dockBuilderAddNode(int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void dockBuilderRemoveNode(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void dockBuilderRemoveNodeDockedWindows(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void dockBuilderRemoveNodeDockedWindows(int paramInt, boolean paramBoolean);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void dockBuilderRemoveNodeChildNodes(int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void dockBuilderSetNodePos(int paramInt, float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void dockBuilderSetNodeSize(int paramInt, float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */   
/*     */   public static int dockBuilderSplitNode(int nodeId, int splitDir, float sizeRatioForNodeAtDir, ImInt outIdAtDir, ImInt outIdAtOppositeDir) {
/* 123 */     if (outIdAtDir == null && outIdAtOppositeDir != null)
/* 124 */       return nDockBuilderSplitNode(nodeId, splitDir, sizeRatioForNodeAtDir, 0, outIdAtOppositeDir.getData()); 
/* 125 */     if (outIdAtDir != null && outIdAtOppositeDir == null)
/* 126 */       return nDockBuilderSplitNode(nodeId, splitDir, sizeRatioForNodeAtDir, outIdAtDir.getData()); 
/* 127 */     if (outIdAtDir != null) {
/* 128 */       return nDockBuilderSplitNode(nodeId, splitDir, sizeRatioForNodeAtDir, outIdAtDir.getData(), outIdAtOppositeDir.getData());
/*     */     }
/* 130 */     return nDockBuilderSplitNode(nodeId, splitDir, sizeRatioForNodeAtDir);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native int nDockBuilderSplitNode(int paramInt1, int paramInt2, float paramFloat, int[] paramArrayOfint1, int[] paramArrayOfint2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native int nDockBuilderSplitNode(int paramInt1, int paramInt2, float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native int nDockBuilderSplitNode(int paramInt1, int paramInt2, float paramFloat, int[] paramArrayOfint);
/*     */ 
/*     */ 
/*     */   
/*     */   private static native int nDockBuilderSplitNode(int paramInt1, int paramInt2, float paramFloat, int paramInt3, int[] paramArrayOfint);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void dockBuilderCopyWindowSettings(String paramString1, String paramString2);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void dockBuilderFinish(int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean splitterBehavior(float bbMinX, float bbMinY, float bbMaxX, float bbMaxY, int id, int imGuiAxis, ImFloat size1, ImFloat size2, float minSize1, float minSize2) {
/* 163 */     return splitterBehavior(bbMinX, bbMinY, bbMaxX, bbMaxY, id, imGuiAxis, size1, size2, minSize1, minSize2, 0.0F, 0.0F, 0);
/*     */   }
/*     */   
/*     */   public static boolean splitterBehavior(float bbMinX, float bbMinY, float bbMaxX, float bbMaxY, int id, int imGuiAxis, ImFloat size1, ImFloat size2, float minSize1, float minSize2, float hoverExtend) {
/* 167 */     return splitterBehavior(bbMinX, bbMinY, bbMaxX, bbMaxY, id, imGuiAxis, size1, size2, minSize1, minSize2, hoverExtend, 0.0F, 0);
/*     */   }
/*     */   
/*     */   public static boolean splitterBehavior(float bbMinX, float bbMinY, float bbMaxX, float bbMaxY, int id, int imGuiAxis, ImFloat size1, ImFloat size2, float minSize1, float minSize2, float hoverExtend, float hoverVisibilityDelay, int bgCol) {
/* 171 */     return nSplitterBehaviour(bbMinX, bbMinY, bbMaxX, bbMaxY, id, imGuiAxis, size1.getData(), size2.getData(), minSize1, minSize2, hoverExtend, hoverVisibilityDelay, bgCol);
/*     */   }
/*     */ 
/*     */   
/*     */   private static native boolean nSplitterBehaviour(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt1, int paramInt2, float[] paramArrayOffloat1, float[] paramArrayOffloat2, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, int paramInt3);
/*     */ 
/*     */   
/*     */   public static ImGuiWindow getCurrentWindow() {
/* 179 */     IMGUI_CURRENT_WINDOW.ptr = nGetCurrentWindow();
/* 180 */     return IMGUI_CURRENT_WINDOW;
/*     */   }
/*     */ 
/*     */   
/*     */   private static native long nGetCurrentWindow();
/*     */ 
/*     */   
/*     */   public static ImRect getWindowScrollbarRect(ImGuiWindow imGuiWindow, int axis) {
/* 188 */     ImRect imRect = new ImRect();
/* 189 */     nGetWindowScrollbarRect(imGuiWindow.ptr, axis, imRect.min, imRect.max);
/* 190 */     return imRect;
/*     */   }
/*     */   
/*     */   private static native void nGetWindowScrollbarRect(long paramLong, int paramInt, ImVec2 paramImVec21, ImVec2 paramImVec22);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\internal\ImGui.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */