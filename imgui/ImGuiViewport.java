/*     */ package imgui;
/*     */ 
/*     */ import imgui.binding.ImGuiStruct;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ImGuiViewport
/*     */   extends ImGuiStruct
/*     */ {
/*  11 */   private static final ImDrawData DRAW_DATA = new ImDrawData(0L);
/*     */   
/*     */   public ImGuiViewport(long ptr) {
/*  14 */     super(ptr);
/*     */   }
/*     */ 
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
/*     */   
/*     */   public native void setID(int paramInt);
/*     */ 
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
/*     */   
/*     */   public native void setFlags(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addFlags(int flags) {
/*  55 */     setFlags(getFlags() | flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeFlags(int flags) {
/*  62 */     setFlags(getFlags() & (flags ^ 0xFFFFFFFF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasFlags(int flags) {
/*  69 */     return ((getFlags() & flags) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getPos() {
/*  76 */     ImVec2 value = new ImVec2();
/*  77 */     getPos(value);
/*  78 */     return value;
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
/*     */   public native void setPos(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getSize() {
/* 113 */     ImVec2 value = new ImVec2();
/* 114 */     getSize(value);
/* 115 */     return value;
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
/*     */   public native void seSize(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getWorkPos() {
/* 150 */     ImVec2 value = new ImVec2();
/* 151 */     getWorkPos(value);
/* 152 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getWorkPos(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getWorkPosX();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getWorkPosY();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setWorkPos(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getWorkSize() {
/* 187 */     ImVec2 value = new ImVec2();
/* 188 */     getWorkSize(value);
/* 189 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getWorkSize(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getWorkSizeX();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getWorkSizeY();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setWorkSize(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getDpiScale();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setDpiScale(float paramFloat);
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
/*     */   public native void setParentViewportId(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImDrawData getDrawData() {
/* 252 */     DRAW_DATA.ptr = nGetDrawData();
/* 253 */     return DRAW_DATA;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nGetDrawData();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setRendererUserData(Object paramObject);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native Object getRendererUserData();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPlatformUserData(Object paramObject);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native Object getPlatformUserData();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPlatformHandle(long paramLong);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native long getPlatformHandle();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPlatformHandleRaw(long paramLong);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native long getPlatformHandleRaw();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getPlatformRequestMove();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPlatformRequestMove(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getPlatformRequestResize();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPlatformRequestResize(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getPlatformRequestClose();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPlatformRequestClose(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getCenter() {
/* 372 */     ImVec2 value = new ImVec2();
/* 373 */     getCenter(value);
/* 374 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getCenter(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getCenterX();
/*     */ 
/*     */   
/*     */   public native float getCenterY();
/*     */ 
/*     */   
/*     */   public ImVec2 getWorkCenter() {
/* 390 */     ImVec2 value = new ImVec2();
/* 391 */     getWorkCenter(value);
/* 392 */     return value;
/*     */   }
/*     */   
/*     */   public native void getWorkCenter(ImVec2 paramImVec2);
/*     */   
/*     */   public native float getWorkCenterX();
/*     */   
/*     */   public native float getWorkCenterY();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImGuiViewport.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */