/*     */ package imgui.extension.nodeditor;
/*     */ 
/*     */ import imgui.ImDrawList;
/*     */ import imgui.ImVec2;
/*     */ import imgui.type.ImLong;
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
/*     */ public final class NodeEditor
/*     */ {
/*  24 */   private static final ImDrawList HINT_FOREGROUND_DRAW_LIST = new ImDrawList(0L);
/*  25 */   private static final ImDrawList HINT_BACKGROUND_DRAW_LIST = new ImDrawList(0L);
/*  26 */   private static final ImDrawList NODE_BACKGROUND_DRAW_LIST = new ImDrawList(0L);
/*     */   
/*  28 */   private static final NodeEditorStyle STYLE = new NodeEditorStyle(0L);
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
/*     */   public static NodeEditorContext createEditor() {
/*  43 */     return new NodeEditorContext();
/*     */   }
/*     */   
/*     */   public static NodeEditorContext createEditor(NodeEditorConfig config) {
/*  47 */     return new NodeEditorContext(config);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void destroyEditor(NodeEditorContext editorContext) {
/*  54 */     editorContext.destroy();
/*     */   }
/*     */   
/*     */   public static void setCurrentEditor(NodeEditorContext editorContext) {
/*  58 */     nSetCurrentEditor(editorContext.ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nSetCurrentEditor(long paramLong);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void begin(String paramString);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void beginNode(long paramLong);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void group(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native boolean beginGroupHint(long paramLong);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void beginPin(long paramLong, int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void endGroupHint();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void endPin();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void endNode();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void end();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getScreenSizeX();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getScreenSizeY();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float toCanvasX(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float toCanvasY(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float toScreenX(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float toScreenY(float paramFloat);
/*     */ 
/*     */   
/*     */   public static NodeEditorStyle getStyle() {
/* 127 */     STYLE.ptr = nGetStyle();
/* 128 */     return STYLE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native long nGetStyle();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native String getStyleColorName(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void pushStyleColor(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void popStyleColor(int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void pushStyleVar(int paramInt, float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void pushStyleVar(int paramInt, float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void pushStyleVar(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void popStyleVar(int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getGroupMinX();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getGroupMinY();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getGroupMaxX();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getGroupMaxY();
/*     */ 
/*     */ 
/*     */   
/*     */   public static ImDrawList getHintForegroundDrawList() {
/* 185 */     HINT_FOREGROUND_DRAW_LIST.ptr = nGetHintForegroundDrawList();
/* 186 */     return HINT_FOREGROUND_DRAW_LIST;
/*     */   }
/*     */   
/*     */   public static ImDrawList getHintBackgroundDrawList() {
/* 190 */     HINT_BACKGROUND_DRAW_LIST.ptr = nGetHintBackgroundDrawList();
/* 191 */     return HINT_BACKGROUND_DRAW_LIST;
/*     */   }
/*     */   
/*     */   public static ImDrawList getNodeBackgroundDrawList(long nodeId) {
/* 195 */     NODE_BACKGROUND_DRAW_LIST.ptr = nGetNodeBackgroundDrawList(nodeId);
/* 196 */     return NODE_BACKGROUND_DRAW_LIST;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static native long nGetHintForegroundDrawList();
/*     */ 
/*     */ 
/*     */   
/*     */   private static native long nGetHintBackgroundDrawList();
/*     */ 
/*     */ 
/*     */   
/*     */   private static native long nGetNodeBackgroundDrawList(long paramLong);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native long getDoubleClickedNode();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native long getDoubleClickedPin();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native long getDoubleClickedLink();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native boolean isBackgroundClicked();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native boolean isBackgroundDoubleClicked();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native boolean pinHadAnyLinks(long paramLong);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getCurrentZoom();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void pinRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void pinPivotRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void pinPivotSize(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void pinPivotScale(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public static native void pinPivotAlignment(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public static boolean showNodeContextMenu(ImLong nodeId) {
/* 260 */     return nShowNodeContextMenu(nodeId.getData());
/*     */   }
/*     */ 
/*     */   
/*     */   private static native boolean nShowNodeContextMenu(long[] paramArrayOflong);
/*     */ 
/*     */   
/*     */   public static boolean showPinContextMenu(ImLong pinId) {
/* 268 */     return nShowPinContextMenu(pinId.getData());
/*     */   }
/*     */ 
/*     */   
/*     */   private static native boolean nShowPinContextMenu(long[] paramArrayOflong);
/*     */ 
/*     */   
/*     */   public static boolean showLinkContextMenu(ImLong linkId) {
/* 276 */     return nShowLinkContextMenu(linkId.getData());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native boolean nShowLinkContextMenu(long[] paramArrayOflong);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native long getNodeWithContextMenu();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native long getPinWithContextMenu();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native long getLinkWithContextMenu();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native boolean showBackgroundContextMenu();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void restoreNodeState(long paramLong);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void suspend();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void resume();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native boolean isSuspended();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native boolean isActive();
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void setNodePosition(long paramLong, float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */   
/*     */   public static void link(long id, long startPinId, long endPinId) {
/* 335 */     link(id, startPinId, endPinId, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void link(long paramLong1, long paramLong2, long paramLong3, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void flow(long paramLong);
/*     */ 
/*     */   
/*     */   public static boolean beginCreate() {
/* 348 */     return beginCreate(1.0F, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public static native boolean beginCreate(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5);
/*     */ 
/*     */   
/*     */   public static boolean queryNewLink(ImLong startId, ImLong endId) {
/* 356 */     return nQueryNewLink(startId.getData(), endId.getData(), 1.0F, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */   
/*     */   public static boolean queryNewLink(ImLong startId, ImLong endId, float r, float g, float b, float a, float thickness) {
/* 360 */     return nQueryNewLink(startId.getData(), endId.getData(), r, g, b, a, thickness);
/*     */   }
/*     */ 
/*     */   
/*     */   private static native boolean nQueryNewLink(long[] paramArrayOflong1, long[] paramArrayOflong2, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5);
/*     */ 
/*     */   
/*     */   public static boolean acceptNewItem() {
/* 368 */     return acceptNewItem(1.0F, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public static native boolean acceptNewItem(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5);
/*     */ 
/*     */   
/*     */   public static void rejectNewItem() {
/* 376 */     rejectNewItem(1.0F, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void rejectNewItem(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void endCreate();
/*     */ 
/*     */   
/*     */   public static native boolean beginDelete();
/*     */ 
/*     */   
/*     */   public static boolean queryDeletedLink(ImLong linkId, ImLong startId, ImLong endId) {
/* 392 */     return nQueryDeletedLink(linkId.getData(), startId.getData(), endId.getData());
/*     */   }
/*     */ 
/*     */   
/*     */   private static native boolean nQueryDeletedLink(long[] paramArrayOflong1, long[] paramArrayOflong2, long[] paramArrayOflong3);
/*     */ 
/*     */   
/*     */   public static boolean queryDeletedNode(ImLong nodeId) {
/* 400 */     return nQueryDeletedNode(nodeId.getData());
/*     */   }
/*     */   
/*     */   private static native boolean nQueryDeletedNode(long[] paramArrayOflong);
/*     */   
/*     */   public static native boolean acceptDeletedItem();
/*     */   
/*     */   public static native void rejectDeletedItem();
/*     */   
/*     */   public static native void endDelete();
/*     */   
/*     */   public static native void navigateToContent(float paramFloat);
/*     */   
/*     */   public static native void navigateToSelection(boolean paramBoolean, float paramFloat);
/*     */   
/*     */   public static native void getNodePosition(long paramLong, ImVec2 paramImVec2);
/*     */   
/*     */   public static native float getNodePositionX(long paramLong);
/*     */   
/*     */   public static native float getNodePositionY(long paramLong);
/*     */   
/*     */   public static native float getNodeSizeX(long paramLong);
/*     */   
/*     */   public static native float getNodeSizeY(long paramLong);
/*     */   
/*     */   public static native void centerNodeOnScreen(long paramLong);
/*     */   
/*     */   public static native boolean hasSelectionChanged();
/*     */   
/*     */   public static native int getSelectedObjectCount();
/*     */   
/*     */   public static native int getSelectedNodes(long[] paramArrayOflong, int paramInt);
/*     */   
/*     */   public static native int getSelectedLinks(long[] paramArrayOflong, int paramInt);
/*     */   
/*     */   public static native void clearSelection();
/*     */   
/*     */   public static native void selectNode(long paramLong, boolean paramBoolean);
/*     */   
/*     */   public static native void selectLink(long paramLong, boolean paramBoolean);
/*     */   
/*     */   public static native void deselectNode(long paramLong);
/*     */   
/*     */   public static native void deselectLink(long paramLong);
/*     */   
/*     */   public static native boolean deleteNode(long paramLong);
/*     */   
/*     */   public static native boolean deleteLink(long paramLong);
/*     */   
/*     */   public static native void enableShortcuts(boolean paramBoolean);
/*     */   
/*     */   public static native boolean areShortcutsEnabled();
/*     */   
/*     */   public static native boolean beginShortcut();
/*     */   
/*     */   public static native boolean acceptCut();
/*     */   
/*     */   public static native boolean acceptCopy();
/*     */   
/*     */   public static native boolean acceptPaste();
/*     */   
/*     */   public static native boolean acceptDuplicate();
/*     */   
/*     */   public static native boolean acceptCreateNode();
/*     */   
/*     */   public static native int getActionContextSize();
/*     */   
/*     */   public static native int getActionContextNodes(long[] paramArrayOflong, int paramInt);
/*     */   
/*     */   public static native int getActionContextLinks(long[] paramArrayOflong, int paramInt);
/*     */   
/*     */   public static native void endShortcut();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\nodeditor\NodeEditor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */