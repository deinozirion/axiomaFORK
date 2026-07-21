/*     */ package imgui;
/*     */ 
/*     */ import imgui.binding.ImGuiStruct;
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
/*     */ public final class ImDrawData
/*     */   extends ImGuiStruct
/*     */ {
/*     */   public static final int SIZEOF_IM_DRAW_IDX = 2;
/*     */   public static final int SIZEOF_IM_DRAW_VERT = 20;
/*     */   private static final int RESIZE_FACTOR = 5000;
/*  22 */   private static ByteBuffer dataBuffer = ByteBuffer.allocateDirect(25000).order(ByteOrder.nativeOrder());
/*     */   
/*  24 */   private static final ImGuiViewport OWNER_VIEWPORT = new ImGuiViewport(0L);
/*     */   
/*     */   public ImDrawData(long ptr) {
/*  27 */     super(ptr);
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
/*     */   public native int getCmdListCmdBufferSize(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getCmdListCmdBufferElemCount(int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec4 getCmdListCmdBufferClipRect(int cmdListIdx, int cmdBufferIdx) {
/*  57 */     ImVec4 value = new ImVec4();
/*  58 */     getCmdListCmdBufferClipRect(cmdListIdx, cmdBufferIdx, value);
/*  59 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getCmdListCmdBufferClipRect(int paramInt1, int paramInt2, ImVec4 paramImVec4);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getCmdListCmdBufferTextureId(int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getCmdListCmdBufferVtxOffset(int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getCmdListCmdBufferIdxOffset(int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getCmdListIdxBufferSize(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer getCmdListIdxBufferData(int cmdListIdx) {
/* 100 */     int idxBufferCapacity = getCmdListIdxBufferSize(cmdListIdx) * sizeOfImDrawIdx();
/* 101 */     if (dataBuffer.capacity() < idxBufferCapacity) {
/* 102 */       dataBuffer.clear();
/* 103 */       dataBuffer = ByteBuffer.allocateDirect(idxBufferCapacity + 5000).order(ByteOrder.nativeOrder());
/*     */     } 
/*     */     
/* 106 */     nGetCmdListIdxBufferData(cmdListIdx, dataBuffer, idxBufferCapacity);
/*     */     
/* 108 */     dataBuffer.position(0);
/* 109 */     dataBuffer.limit(idxBufferCapacity);
/*     */     
/* 111 */     return dataBuffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nGetCmdListIdxBufferData(int paramInt1, ByteBuffer paramByteBuffer, int paramInt2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getCmdListVtxBufferSize(int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer getCmdListVtxBufferData(int cmdListIdx) {
/* 126 */     int vtxBufferCapacity = getCmdListVtxBufferSize(cmdListIdx) * sizeOfImDrawVert();
/* 127 */     if (dataBuffer.capacity() < vtxBufferCapacity) {
/* 128 */       dataBuffer.clear();
/* 129 */       dataBuffer = ByteBuffer.allocateDirect(vtxBufferCapacity + 5000).order(ByteOrder.nativeOrder());
/*     */     } 
/*     */     
/* 132 */     nGetCmdListVtxBufferData(cmdListIdx, dataBuffer, vtxBufferCapacity);
/*     */     
/* 134 */     dataBuffer.position(0);
/* 135 */     dataBuffer.limit(vtxBufferCapacity);
/*     */     
/* 137 */     return dataBuffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native void nGetCmdListVtxBufferData(int paramInt1, ByteBuffer paramByteBuffer, int paramInt2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native int sizeOfImDrawVert();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native int sizeOfImDrawIdx();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean getValid();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getCmdListsCount();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getTotalIdxCount();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native int getTotalVtxCount();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getDisplayPos() {
/* 186 */     ImVec2 value = new ImVec2();
/* 187 */     getDisplayPos(value);
/* 188 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getDisplayPos(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getDisplayPosX();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getDisplayPosY();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getDisplaySize() {
/* 217 */     ImVec2 value = new ImVec2();
/* 218 */     getDisplaySize(value);
/* 219 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getDisplaySize(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getDisplaySizeX();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getDisplaySizeY();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getFramebufferScale() {
/* 250 */     ImVec2 value = new ImVec2();
/* 251 */     getFramebufferScale(value);
/* 252 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getFramebufferScale(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getFramebufferScaleX();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getFramebufferScaleY();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImGuiViewport getOwnerViewport() {
/* 280 */     OWNER_VIEWPORT.ptr = nGetOwnerViewport();
/* 281 */     return OWNER_VIEWPORT;
/*     */   }
/*     */   
/*     */   private native long nGetOwnerViewport();
/*     */   
/*     */   public native void deIndexAllBuffers();
/*     */   
/*     */   public native void scaleClipRects(float paramFloat1, float paramFloat2);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImDrawData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */