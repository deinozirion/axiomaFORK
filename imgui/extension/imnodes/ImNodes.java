/*     */ package imgui.extension.imnodes;
/*     */ 
/*     */ import imgui.ImVec2;
/*     */ import imgui.type.ImBoolean;
/*     */ import imgui.type.ImInt;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ImNodes
/*     */ {
/*  15 */   private static final ImNodesStyle STYLE = new ImNodesStyle(0L);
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
/*     */   public static ImNodesContext editorContextCreate() {
/*  31 */     return new ImNodesContext();
/*     */   }
/*     */   
/*     */   public static void editorContextFree(ImNodesContext context) {
/*  35 */     context.destroy();
/*     */   }
/*     */   
/*     */   public static void editorContextSet(ImNodesContext context) {
/*  39 */     nEditorContextSet(context.ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nEditorContextSet(long paramLong);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void createContext();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void destroyContext();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ImNodesStyle getStyle() {
/*  61 */     STYLE.ptr = nGetStyle();
/*  62 */     return STYLE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native long nGetStyle();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void styleColorsDark();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void styleColorsClassic();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void styleColorsLight();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void pushColorStyle(int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void popColorStyle();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void pushStyleVar(int paramInt, float paramFloat);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void pushStyleVar(int paramInt, float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void popStyleVar();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void beginNodeEditor();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void endNodeEditor();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void beginNode(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void endNode();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void link(int paramInt1, int paramInt2, int paramInt3);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void beginNodeTitleBar();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void endNodeTitleBar();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void beginStaticAttribute(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void endStaticAttribute();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void beginInputAttribute(int id) {
/* 174 */     beginInputAttribute(id, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void beginInputAttribute(int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void endInputAttribute();
/*     */ 
/*     */ 
/*     */   
/*     */   public static void beginOutputAttribute(int id) {
/* 189 */     beginOutputAttribute(id, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void beginOutputAttribute(int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void pushAttributeFlag(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void endOutputAttribute();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native boolean isEditorHovered();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native int getHoveredNode();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native int getHoveredLink();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native int getHoveredPin();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native int getActiveAttribute();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native boolean isAttributeActive();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isLinkStarted(ImInt startAtAttributeId) {
/* 271 */     return nIsLinkStarted(startAtAttributeId.getData());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native boolean nIsLinkStarted(int[] paramArrayOfint);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isLinkDropped(ImInt startedAtAttributeId, boolean includingDetachedLinks) {
/* 287 */     return nIsLinkDropped(startedAtAttributeId.getData(), includingDetachedLinks);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native boolean nIsLinkDropped(int[] paramArrayOfint, boolean paramBoolean);
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isLinkCreated(ImInt startedAtAttributeId, ImInt endedAtAttributeId) {
/* 298 */     return nIsLinkCreated(startedAtAttributeId.getData(), endedAtAttributeId.getData());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static native boolean nIsLinkCreated(int[] paramArrayOfint1, int[] paramArrayOfint2);
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isLinkCreated(ImInt startedAtNodeId, ImInt startedAtAttributeId, ImInt endedAtNodeId, ImInt endedAtAttributeId, ImBoolean createdFromSnap) {
/* 308 */     return nIsLinkCreated(startedAtNodeId.getData(), startedAtAttributeId.getData(), endedAtNodeId.getData(), endedAtAttributeId.getData(), createdFromSnap.getData());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native boolean nIsLinkCreated(int[] paramArrayOfint1, int[] paramArrayOfint2, int[] paramArrayOfint3, int[] paramArrayOfint4, boolean[] paramArrayOfboolean);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isLinkDestroyed(ImInt linkId) {
/* 320 */     return nIsLinkDestroyed(linkId.getData());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native boolean nIsLinkDestroyed(int[] paramArrayOfint);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native int numSelectedNodes();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native int numSelectedLinks();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void getSelectedNodes(int[] paramArrayOfint);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void getSelectedLinks(int[] paramArrayOfint);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void clearNodeSelection();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void clearNodeSelection(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void clearLinkSelection();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void clearLinkSelection(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void selectNode(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void selectLink(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native boolean isNodeSelected(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native boolean isLinkSelected(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void setNodeDraggable(int paramInt, boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void getNodeDimensions(int paramInt, ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getNodeDimensionsX(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getNodeDimensionsY(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void setNodeScreenSpacePos(int paramInt, float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void setNodeEditorSpacePos(int paramInt, float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void setNodeGridSpacePos(int paramInt, float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void getNodeScreenSpacePos(int paramInt, ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getNodeScreenSpacePosX(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getNodeScreenSpacePosY(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void getNodeEditorSpacePos(int paramInt, ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getNodeEditorSpacePosX(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getNodeEditorSpacePosY(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void getNodeGridSpacePos(int paramInt, ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getNodeGridSpacePosX(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native float getNodeGridSpacePosY(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void editorResetPanning(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void editorContextGetPanning(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void editorMoveToNode(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native String saveCurrentEditorStateToIniString();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String saveEditorStateToIniString(ImNodesContext context) {
/* 494 */     return nSaveEditorStateToIniString(context.ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static native String nSaveEditorStateToIniString(long paramLong);
/*     */ 
/*     */   
/*     */   public static native void loadCurrentEditorStateFromIniString(String paramString, int paramInt);
/*     */ 
/*     */   
/*     */   public static void loadEditorStateFromIniString(ImNodesContext context, String data, int dataSize) {
/* 506 */     nLoadEditorStateFromIniString(context.ptr, data, dataSize);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nLoadEditorStateFromIniString(long paramLong, String paramString, int paramInt);
/*     */ 
/*     */   
/*     */   public static native void saveCurrentEditorStateToIniFile(String paramString);
/*     */ 
/*     */   
/*     */   public static void saveEditorStateToIniFile(ImNodesContext context, String fileName) {
/* 518 */     nSaveEditorStateToIniFile(context.ptr, fileName);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nSaveEditorStateToIniFile(long paramLong, String paramString);
/*     */ 
/*     */   
/*     */   public static native void loadCurrentEditorStateFromIniFile(String paramString);
/*     */ 
/*     */   
/*     */   public static void loadEditorStateFromIniFile(ImNodesContext context, String fileName) {
/* 530 */     nLoadEditorStateFromIniFile(context.ptr, fileName);
/*     */   }
/*     */   
/*     */   private static native void nLoadEditorStateFromIniFile(long paramLong, String paramString);
/*     */   
/*     */   public static native void miniMap(float paramFloat, int paramInt);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\imnodes\ImNodes.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */