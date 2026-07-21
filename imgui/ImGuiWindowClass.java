/*     */ package imgui;
/*     */ 
/*     */ import imgui.binding.ImGuiStructDestroyable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ImGuiWindowClass
/*     */   extends ImGuiStructDestroyable
/*     */ {
/*     */   public ImGuiWindowClass() {}
/*     */   
/*     */   public ImGuiWindowClass(long ptr) {
/*  19 */     super(ptr);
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
/*     */   public native int geClassId();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setClassId(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getParentViewportId();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setParentViewportId(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getViewportFlagsOverrideSet();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setViewportFlagsOverrideSet(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getViewportFlagsOverrideClear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setViewportFlagsOverrideClear(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getTabItemFlagsOverrideSet();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setTabItemFlagsOverrideSet(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getDockNodeFlagsOverrideSet();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setDockNodeFlagsOverrideSet(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addDockNodeFlagsOverrideSet(int flags) {
/* 133 */     setDockNodeFlagsOverrideSet(getDockNodeFlagsOverrideSet() | flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeDockNodeFlagsOverrideSet(int flags) {
/* 140 */     setDockNodeFlagsOverrideSet(getDockNodeFlagsOverrideSet() & (flags ^ 0xFFFFFFFF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasDockNodeFlagsOverrideSet(int flags) {
/* 147 */     return ((getDockNodeFlagsOverrideSet() & flags) != 0);
/*     */   }
/*     */   
/*     */   public native boolean getDockingAlwaysTabBar();
/*     */   
/*     */   public native void setDockingAlwaysTabBar(boolean paramBoolean);
/*     */   
/*     */   public native boolean getDockingAllowUnclassed();
/*     */   
/*     */   public native void setDockingAllowUnclassed(boolean paramBoolean);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImGuiWindowClass.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */