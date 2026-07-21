/*     */ package imgui.internal;
/*     */ 
/*     */ import imgui.ImGuiWindowClass;
/*     */ import imgui.ImVec2;
/*     */ import imgui.binding.ImGuiStruct;
/*     */ 
/*     */ public final class ImGuiDockNode extends ImGuiStruct {
/*   8 */   private static final ImGuiDockNode PARENT_NODE = new ImGuiDockNode(0L);
/*   9 */   private static final ImGuiDockNode CHILD_NODE_FIRST = new ImGuiDockNode(0L);
/*  10 */   private static final ImGuiDockNode CHILD_NODE_SECOND = new ImGuiDockNode(0L);
/*  11 */   private static final ImGuiWindowClass WINDOW_CLASS = new ImGuiWindowClass(0L);
/*  12 */   private static final ImGuiDockNode CENTRAL_NODE = new ImGuiDockNode(0L);
/*  13 */   private static final ImGuiDockNode ONLY_NODE_WITH_WINDOWS = new ImGuiDockNode(0L);
/*  14 */   private static final ImRect RECT = new ImRect();
/*     */   
/*     */   public ImGuiDockNode(long ptr) {
/*  17 */     super(ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getID();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setID(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getSharedFlags();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setSharedFlags(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addSharedFlags(int flags) {
/*  54 */     setSharedFlags(getSharedFlags() | flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeSharedFlags(int flags) {
/*  61 */     setSharedFlags(getSharedFlags() & (flags ^ 0xFFFFFFFF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getLocalFlags();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setLocalFlags(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addLocalFlags(int flags) {
/*  82 */     setLocalFlags(getLocalFlags() | flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeLocalFlags(int flags) {
/*  89 */     setLocalFlags(getLocalFlags() & (flags ^ 0xFFFFFFFF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getLocalFlagsInWindows();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setLocalFlagsInWindows(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addLocalFlagsInWindows(int flags) {
/* 109 */     setLocalFlagsInWindows(getLocalFlagsInWindows() | flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeLocalFlagsInWindows(int flags) {
/* 116 */     setLocalFlagsInWindows(getLocalFlagsInWindows() & (flags ^ 0xFFFFFFFF));
/*     */   }
/*     */ 
/*     */   
/*     */   public native int getMergedFlags();
/*     */ 
/*     */   
/*     */   public ImGuiDockNode getParentNode() {
/* 124 */     PARENT_NODE.ptr = nGetParentNode();
/* 125 */     return PARENT_NODE;
/*     */   }
/*     */ 
/*     */   
/*     */   private native long nGetParentNode();
/*     */ 
/*     */   
/*     */   public void setParentNode(ImGuiDockNode imGuiDockNode) {
/* 133 */     nSetParentNode(imGuiDockNode.ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetParentNode(long paramLong);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImGuiDockNode getChildNodeFirst() {
/* 144 */     CHILD_NODE_FIRST.ptr = nGetChildNodeFirst();
/* 145 */     return CHILD_NODE_FIRST;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nGetChildNodeFirst();
/*     */ 
/*     */ 
/*     */   
/*     */   public void setChildNodeFirst(ImGuiDockNode imGuiDockNode) {
/* 156 */     nSetChildNodeFirst(imGuiDockNode.ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetChildNodeFirst(long paramLong);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImGuiDockNode getChildNodeSecond() {
/* 167 */     CHILD_NODE_SECOND.ptr = nGetChildNodeSecond();
/* 168 */     return CHILD_NODE_SECOND;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nGetChildNodeSecond();
/*     */ 
/*     */ 
/*     */   
/*     */   public void setChildNodeSecond(ImGuiDockNode imGuiDockNode) {
/* 179 */     nSetChildNodeSecond(imGuiDockNode.ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetChildNodeSecond(long paramLong);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImGuiWindowClass getWindowClass() {
/* 192 */     WINDOW_CLASS.ptr = nGetWindowClass();
/* 193 */     return WINDOW_CLASS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nGetWindowClass();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWindowClass(ImGuiWindowClass imGuiWindowClass) {
/* 207 */     nSetWindowClass(imGuiWindowClass.ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetWindowClass(long paramLong);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getPos() {
/* 221 */     ImVec2 value = new ImVec2();
/* 222 */     getPos(value);
/* 223 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getPos(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPosX();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPosY();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPos(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getSize() {
/* 259 */     ImVec2 value = new ImVec2();
/* 260 */     getSize(value);
/* 261 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getSize(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getSizeX();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getSizeY();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setSize(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getSizeRef() {
/* 297 */     ImVec2 value = new ImVec2();
/* 298 */     getSizeRef(value);
/* 299 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getSizeRef(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getSizeRefX();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getSizeRefY();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setSizeRef(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getSplitAxis();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setSplitAxis(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getState();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setState(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImGuiDockNode getCentralNode() {
/* 361 */     CENTRAL_NODE.ptr = nGetCentralNode();
/* 362 */     return PARENT_NODE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nGetCentralNode();
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCentralNode(ImGuiDockNode imGuiDockNode) {
/* 373 */     nSetCentralNode(imGuiDockNode.ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetCentralNode(long paramLong);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImGuiDockNode getOnlyNodeWithWindows() {
/* 384 */     ONLY_NODE_WITH_WINDOWS.ptr = nGetOnlyNodeWithWindows();
/* 385 */     return PARENT_NODE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nGetOnlyNodeWithWindows();
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOnlyNodeWithWindows(ImGuiDockNode imGuiDockNode) {
/* 396 */     nSetOnlyNodeWithWindows(imGuiDockNode.ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nSetOnlyNodeWithWindows(long paramLong);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getLastFrameAlive();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setLastFrameAlive(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getLastFrameActive();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setLastFrameActive(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getLastFrameFocused();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setLastFrameFocused(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getLastFocusedNodeId();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setLastFocusedNodeId(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getSelectedTabId();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setSelectedTabId(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getWantCloseTabId();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setWantCloseTabId(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getAuthorityForPos();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setAuthorityForPos(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getAuthorityForSize();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setAuthorityForSize(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getAuthorityForViewport();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setAuthorityForViewport(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getIsVisible();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setIsVisible(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getIsFocused();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setIsFocused(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getHasCloseButton();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setHasCloseButton(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getHasWindowMenuButton();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setHasWindowMenuButton(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getWantCloseAll();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setWantCloseAll(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getWantLockSizeOnce();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setWantLockSizeOnce(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getWantMouseMove();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setWantMouseMove(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getWantHiddenTabBarUpdate();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setWantHiddenTabBarUpdate(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getWantHiddenTabBarToggle();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setWantHiddenTabBarToggle(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean isRootNode();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean isDockSpace();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean isFloatingNode();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean isCentralNode();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean isHiddenTabBar();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean isNoTabBar();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean isSplitNode();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean isLeafNode();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean isEmpty();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImRect rect() {
/* 662 */     nRect(RECT.min, RECT.max);
/* 663 */     return RECT;
/*     */   }
/*     */   
/*     */   private native void nRect(ImVec2 paramImVec21, ImVec2 paramImVec22);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\internal\ImGuiDockNode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */