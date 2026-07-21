/*     */ package imgui.extension.imguizmo;
/*     */ 
/*     */ import imgui.ImDrawList;
/*     */ import imgui.ImGui;
/*     */ 
/*     */ public final class ImGuizmo {
/*   7 */   private static final float[] MATRICES = new float[64];
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nEnabled(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setEnabled(boolean isEnabled) {
/*  24 */     nEnabled(isEnabled);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native boolean nIsUsing();
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isUsing() {
/*  35 */     return nIsUsing();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native boolean nIsOver();
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isOver() {
/*  46 */     return nIsOver();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nSetDrawList(long paramLong);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setDrawList(ImDrawList drawList) {
/*  59 */     nSetDrawList(drawList.ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setDrawList() {
/*  66 */     setDrawList(ImGui.getWindowDrawList());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void beginFrame();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nDecomposeMatrixToComponents(float[] paramArrayOffloat1, float[] paramArrayOffloat2, float[] paramArrayOffloat3, float[] paramArrayOffloat4);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void decomposeMatrixToComponents(float[] modelMatrix, float[] translation, float[] rotation, float[] scale) {
/*  93 */     nDecomposeMatrixToComponents(modelMatrix, translation, rotation, scale);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nRecomposeMatrixFromComponents(float[] paramArrayOffloat1, float[] paramArrayOffloat2, float[] paramArrayOffloat3, float[] paramArrayOffloat4);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void recomposeMatrixFromComponents(float[] modelMatrix, float[] translation, float[] rotation, float[] scale) {
/* 112 */     nRecomposeMatrixFromComponents(modelMatrix, translation, rotation, scale);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static native void nSetRect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setRect(float x, float y, float width, float height) {
/* 128 */     nSetRect(x, y, width, height);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nSetOrthographic(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setOrthographic(boolean ortho) {
/* 139 */     nSetOrthographic(ortho);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nDrawCubes(float[] paramArrayOffloat1, float[] paramArrayOffloat2, float[] paramArrayOffloat3, int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void drawCubes(float[] view, float[] projection, float[]... cubeMatrices) {
/* 154 */     if (cubeMatrices.length > 4) {
/* 155 */       throw new IllegalArgumentException("Drawing cubes with ImGuizmo only supports up to 4 cubes because it should only be used for debugging purposes");
/*     */     }
/*     */     
/* 158 */     for (int i = 0, cubeMatricesLength = cubeMatrices.length; i < cubeMatricesLength; i++) {
/* 159 */       float[] cubeMatrix = cubeMatrices[i];
/* 160 */       System.arraycopy(cubeMatrix, 0, MATRICES, i * cubeMatrix.length, cubeMatrix.length);
/*     */     } 
/*     */     
/* 163 */     nDrawCubes(view, projection, MATRICES, cubeMatrices.length);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nDrawGrid(float[] paramArrayOffloat1, float[] paramArrayOffloat2, float[] paramArrayOffloat3, int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void drawGrid(float[] view, float[] projection, float[] matrix, int gridSize) {
/* 179 */     nDrawGrid(view, projection, matrix, gridSize);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nManipulate(float[] paramArrayOffloat1, float[] paramArrayOffloat2, int paramInt1, int paramInt2, float[] paramArrayOffloat3);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nManipulate(float[] paramArrayOffloat1, float[] paramArrayOffloat2, int paramInt1, int paramInt2, float[] paramArrayOffloat3, float[] paramArrayOffloat4);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nManipulate(float[] paramArrayOffloat1, float[] paramArrayOffloat2, int paramInt1, int paramInt2, float[] paramArrayOffloat3, float[] paramArrayOffloat4, float[] paramArrayOffloat5);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nManipulate(float[] paramArrayOffloat1, float[] paramArrayOffloat2, int paramInt1, int paramInt2, float[] paramArrayOffloat3, float[] paramArrayOffloat4, float[] paramArrayOffloat5, float[] paramArrayOffloat6);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nManipulate(float[] paramArrayOffloat1, float[] paramArrayOffloat2, int paramInt1, int paramInt2, float[] paramArrayOffloat3, float[] paramArrayOffloat4, float[] paramArrayOffloat5, float[] paramArrayOffloat6, float[] paramArrayOffloat7);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void manipulate(float[] view, float[] projection, float[] modelMatrix, int operation, int mode) {
/* 212 */     nManipulate(view, projection, operation, mode, modelMatrix);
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
/*     */ 
/*     */   
/*     */   public static void manipulate(float[] view, float[] projection, float[] modelMatrix, int operation, int mode, float[] snap) {
/* 226 */     nManipulate(view, projection, operation, mode, modelMatrix, snap);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static void manipulate(float[] view, float[] projection, float[] modelMatrix, int operation, int mode, float[] snap, float[] bounds) {
/* 241 */     nManipulate(view, projection, operation, mode, modelMatrix, snap, bounds);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void manipulate(float[] view, float[] projection, float[] modelMatrix, int operation, int mode, float[] snap, float[] bounds, float[] boundsSnap) {
/* 257 */     nManipulate(view, projection, operation, mode, modelMatrix, snap, bounds, boundsSnap);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void manipulate(float[] view, float[] projection, float[] modelMatrix, float[] deltaMatrix, int operation, int mode, float[] snap, float[] bounds, float[] boundsSnap) {
/* 274 */     nManipulate(view, projection, operation, mode, modelMatrix, deltaMatrix, snap, bounds, boundsSnap);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nViewManipulate(float[] paramArrayOffloat1, float paramFloat, float[] paramArrayOffloat2, float[] paramArrayOffloat3, int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void viewManipulate(float[] view, float length, float[] position, float[] size, int color) {
/* 291 */     nViewManipulate(view, length, position, size, color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nSetId(int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setId(int id) {
/* 302 */     nSetId(id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native boolean nIsOver(int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isOver(int operation) {
/* 316 */     return nIsOver(operation);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nSetGizmoSizeClipSpace(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   private static native void nAllowAxisFlip(boolean paramBoolean);
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setAllowAxisFlip(boolean value) {
/* 331 */     nAllowAxisFlip(value);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\imguizmo\ImGuizmo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */