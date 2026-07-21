/*     */ package com.moulberry.axiom.tools;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.editor.tutorial.Tutorial;
/*     */ import com.moulberry.axiom.render.Shapes;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import java.util.EnumSet;
/*     */ import java.util.concurrent.ExecutorService;
/*     */ import java.util.concurrent.Executors;
/*     */ import java.util.concurrent.ForkJoinPool;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_265;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3486;
/*     */ import net.minecraft.class_3726;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ 
/*     */ public interface Tool
/*     */ {
/*  43 */   public static final ExecutorService sharedSingleThreadExecutor = Executors.newSingleThreadExecutor();
/*  44 */   public static final ForkJoinPool sharedPoolThreadExecutor = (ForkJoinPool)Executors.newWorkStealingPool();
/*     */   
/*     */   static class_2680 getActiveBlock() {
/*  47 */     if (EditorUI.isActive()) {
/*  48 */       return EditorUI.getActiveBlock();
/*     */     }
/*  50 */     return class_2246.field_10340.method_9564();
/*     */   }
/*     */   @Nullable
/*     */   static class_243 getLookDirection() {
/*  54 */     if ((class_310.method_1551()).field_1755 != null) return null;
/*     */     
/*  56 */     if (EditorUI.isActive()) {
/*  57 */       if (EditorUI.isMovingCamera()) return null; 
/*  58 */       return EditorUI.getMouseLookVector();
/*  59 */     }  if (class_310.method_1551().method_1560() != null) {
/*  60 */       return class_310.method_1551().method_1560().method_5720();
/*     */     }
/*  62 */     return null;
/*     */   }
/*     */   
/*     */   static boolean isShiftDown() {
/*  66 */     if (EditorUI.isActive()) {
/*  67 */       return EditorUI.getIO().getKeyShift();
/*     */     }
/*  69 */     long window = class_310.method_1551().method_22683().method_4490();
/*  70 */     return (GLFW.glfwGetKey(window, 340) != 0 || GLFW.glfwGetKey(window, 344) != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   static boolean isMouseDown(int button) {
/*  75 */     if (EditorUI.isActive()) {
/*  76 */       if (button == 1) {
/*  77 */         return Keybinds.USE_TOOL.isDownIgnoreMods();
/*     */       }
/*  79 */       return EditorUI.getIO().getMouseDown(button);
/*     */     } 
/*  81 */     if (button == 0)
/*  82 */       return (class_310.method_1551()).field_1690.field_1886.method_1434(); 
/*  83 */     if (button == 1)
/*  84 */       return (class_310.method_1551()).field_1690.field_1904.method_1434(); 
/*  85 */     if (button == 2) {
/*  86 */       return (class_310.method_1551()).field_1690.field_1871.method_1434();
/*     */     }
/*  88 */     throw new UnsupportedOperationException("Unknown mouse button id: " + button);
/*     */   }
/*     */ 
/*     */   
/*     */   static boolean cancelUsing() {
/*  93 */     return ((class_310.method_1551()).field_1687 == null || (class_310.method_1551()).field_1724 == null || (class_310.method_1551()).field_1755 != null || 
/*  94 */       !EditorUI.isEnabled());
/*     */   }
/*     */   static boolean defaultIncludeFluids() {
/*  97 */     return Axiom.configuration.blockAttributes.makeFluidHitboxesSolid;
/*     */   }
/*     */   
/*     */   static RayCaster.RaycastResult raycastBlock() {
/* 101 */     return raycastBlock(false, true, defaultIncludeFluids());
/*     */   }
/*     */   
/*     */   static RayCaster.RaycastResult raycastBlock(boolean includeSelection, boolean includeNonSolid, boolean includeFluids) {
/* 105 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/* 106 */     if (class_638 == null) return null;
/*     */     
/* 108 */     class_1297 entity = class_310.method_1551().method_1560();
/* 109 */     if (entity == null) return null;
/*     */     
/* 111 */     class_243 view = getLookDirection();
/* 112 */     if (view == null) return null;
/*     */     
/* 114 */     class_243 start = entity.method_5836(1.0F);
/*     */     
/* 116 */     int i = includeFluids & ((!entity.method_5777(class_3486.field_15517) && !entity.method_5777(class_3486.field_15518)) ? 1 : 0);
/* 117 */     return RayCaster.raycast((class_1937)class_638, start, view, includeSelection, i, includeNonSolid);
/*     */   }
/*     */   
/*     */   static void renderRaycastOverlay(RayCaster.RaycastResult result, class_4587 matrices, class_4184 camera) {
/* 121 */     if (result != null) {
/* 122 */       renderRaycastOverlay(result.blockPos(), matrices, camera);
/*     */     }
/*     */   }
/*     */   
/*     */   static void renderRaycastOverlay(class_2338 pos, class_4587 matrices, class_4184 camera) {
/* 127 */     if (pos != null) {
/* 128 */       class_638 level = (class_310.method_1551()).field_1687;
/* 129 */       if (level == null) {
/*     */         return;
/*     */       }
/*     */       
/* 133 */       VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 134 */       class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*     */       
/* 136 */       matrices.method_22903();
/* 137 */       matrices.method_22904(pos.method_10263() - (camera.method_19326()).field_1352, pos.method_10264() - (camera.method_19326()).field_1351, pos.method_10260() - (camera.method_19326()).field_1350);
/*     */       
/* 139 */       class_2680 blockState = level.method_8320(pos);
/* 140 */       class_265 voxelShape = blockState.method_26172((class_1922)level, pos, class_3726.method_16195(camera.method_19331()));
/*     */       
/* 142 */       Shapes.blockOutline(bufferBuilder, matrices.method_23760(), voxelShape, -668862);
/*     */       
/* 144 */       AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/* 145 */       AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH.render(bufferBuilder.method_60794());
/*     */       
/* 147 */       matrices.method_22909();
/*     */     } 
/*     */   }
/*     */   
/*     */   default UserAction.ActionResult callAction(UserAction action, Object object) {
/* 152 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */   default void displayImguiOptions() {}
/*     */   void reset();
/*     */   
/*     */   default void toolDeselected() {}
/*     */   
/*     */   void render(class_4184 paramclass_4184, float paramFloat, long paramLong, class_4587 paramclass_4587, Matrix4f paramMatrix4f);
/*     */   
/*     */   default class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 162 */     return mouseDelta;
/*     */   }
/*     */   default boolean initiateAdjustment() {
/* 165 */     return false;
/*     */   }
/*     */   String name();
/*     */   
/*     */   default Tutorial getTutorial() {
/* 170 */     return null;
/*     */   }
/*     */   
/*     */   default String listenForEsc() {
/* 174 */     return null;
/*     */   }
/*     */   default String listenForEnter() {
/* 177 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   default void afterBlockBufferUndo() {}
/*     */ 
/*     */   
/*     */   default void afterBlockBufferRedo() {}
/*     */ 
/*     */   
/*     */   default boolean showToolSmoothing() {
/* 188 */     return false;
/*     */   } void writeSettings(class_2487 paramclass_2487); void loadSettings(class_2487 paramclass_2487);
/*     */   char iconChar();
/*     */   String keybindId();
/*     */   default int defaultKeybind() {
/* 193 */     return 0;
/*     */   }
/*     */   
/*     */   EnumSet<AxiomPermission> requiredPermissions();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\Tool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */