/*      */ package com.moulberry.axiom.displayentity;
/*      */ import com.mojang.brigadier.StringReader;
/*      */ import com.mojang.serialization.DynamicOps;
/*      */ import com.moulberry.axiom.Axiom;
/*      */ import com.moulberry.axiom.AxiomClient;
/*      */ import com.moulberry.axiom.UserAction;
/*      */ import com.moulberry.axiom.VersionUtils;
/*      */ import com.moulberry.axiom.VersionUtilsClient;
/*      */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*      */ import com.moulberry.axiom.editor.EditorUI;
/*      */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*      */ import com.moulberry.axiom.gizmo.Gizmo;
/*      */ import com.moulberry.axiom.hooks.ScreenRenderHook;
/*      */ import com.moulberry.axiom.packets.AxiomServerboundManipulateEntity;
/*      */ import com.moulberry.axiom.packets.AxiomServerboundSpawnEntity;
/*      */ import com.moulberry.axiom.screen.EditDisplayEntityScreen;
/*      */ import com.moulberry.axiom.tools.Tool;
/*      */ import com.moulberry.axiom.utils.ItemStackDataHelper;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.UUID;
/*      */ import net.minecraft.class_124;
/*      */ import net.minecraft.class_1268;
/*      */ import net.minecraft.class_1297;
/*      */ import net.minecraft.class_1299;
/*      */ import net.minecraft.class_1661;
/*      */ import net.minecraft.class_1799;
/*      */ import net.minecraft.class_1802;
/*      */ import net.minecraft.class_1935;
/*      */ import net.minecraft.class_2168;
/*      */ import net.minecraft.class_2267;
/*      */ import net.minecraft.class_2277;
/*      */ import net.minecraft.class_2338;
/*      */ import net.minecraft.class_2350;
/*      */ import net.minecraft.class_238;
/*      */ import net.minecraft.class_239;
/*      */ import net.minecraft.class_243;
/*      */ import net.minecraft.class_2487;
/*      */ import net.minecraft.class_2509;
/*      */ import net.minecraft.class_2520;
/*      */ import net.minecraft.class_2561;
/*      */ import net.minecraft.class_2583;
/*      */ import net.minecraft.class_2680;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_3532;
/*      */ import net.minecraft.class_3965;
/*      */ import net.minecraft.class_4184;
/*      */ import net.minecraft.class_437;
/*      */ import net.minecraft.class_4587;
/*      */ import net.minecraft.class_4590;
/*      */ import net.minecraft.class_634;
/*      */ import net.minecraft.class_638;
/*      */ import net.minecraft.class_6880;
/*      */ import net.minecraft.class_7157;
/*      */ import net.minecraft.class_746;
/*      */ import net.minecraft.class_7733;
/*      */ import net.minecraft.class_7837;
/*      */ import net.minecraft.class_7924;
/*      */ import net.minecraft.class_8113;
/*      */ import org.apache.commons.lang3.tuple.Triple;
/*      */ import org.jetbrains.annotations.NotNull;
/*      */ import org.joml.Matrix3f;
/*      */ import org.joml.Matrix4f;
/*      */ import org.joml.Matrix4fc;
/*      */ import org.joml.Quaternionf;
/*      */ import org.joml.Quaternionfc;
/*      */ import org.joml.Vector3f;
/*      */ import org.joml.Vector3fc;
/*      */ import org.lwjgl.glfw.GLFW;
/*      */ 
/*      */ public class DisplayEntityManipulator {
/*   74 */   private static Map<class_8113, Gizmo> gizmos = new HashMap<>();
/*      */   
/*      */   private static class PendingUpdate {
/*      */     private class_243 position;
/*   78 */     private class_2487 mergeNbt = new class_2487();
/*      */   }
/*   80 */   private static final Map<UUID, PendingUpdate> pendingUpdates = new HashMap<>();
/*      */   
/*   82 */   private static class_8113 activeEntity = null;
/*      */   
/*      */   private static boolean hoveredGizmoPart = false;
/*      */   
/*   86 */   private static Matrix4f overrideMatrix = null;
/*   87 */   private static int overrideMatrixTicks = 0;
/*      */   
/*   89 */   public static GizmoMode gizmoMode = GizmoMode.GLOBAL;
/*      */   private static final class UndoState extends Record { private final class_243 position; private final Map<UUID, Matrix4fc> transformations;
/*   91 */     private UndoState(class_243 position, Map<UUID, Matrix4fc> transformations) { this.position = position; this.transformations = transformations; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/displayentity/DisplayEntityManipulator$UndoState;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #91	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*   91 */       //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityManipulator$UndoState; } public class_243 position() { return this.position; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/displayentity/DisplayEntityManipulator$UndoState;)I
/*      */       //   6: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #91	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*   91 */       //   0	7	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityManipulator$UndoState; } public Map<UUID, Matrix4fc> transformations() { return this.transformations; } public final boolean equals(Object o) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/displayentity/DisplayEntityManipulator$UndoState;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #91	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lcom/moulberry/axiom/displayentity/DisplayEntityManipulator$UndoState;
/*      */       //   0	8	1	o	Ljava/lang/Object; } }
/*   92 */    private static final List<UndoState> undoStates = new ArrayList<>();
/*   93 */   private static final List<UndoState> redoStates = new ArrayList<>();
/*      */   private static boolean movementDirty = false;
/*      */   
/*      */   public static void tick() {
/*   97 */     if (overrideMatrixTicks > 0) {
/*   98 */       overrideMatrixTicks--;
/*      */     }
/*      */     
/*  101 */     class_746 player = (class_310.method_1551()).field_1724;
/*  102 */     class_638 level = (class_310.method_1551()).field_1687;
/*      */     
/*  104 */     if (player == null || level == null || EditorUI.isActive() || !AxiomClient.isAxiomActive() || 
/*  105 */       !AxiomClient.hasPermission(AxiomPermission.ENTITY_MANIPULATE) || !Axiom.configuration.entityManipulation.showDisplayEntities) {
/*      */       
/*  107 */       if (activeEntity != null) {
/*  108 */         if (activeEntity.method_31481()) {
/*  109 */           gizmos.remove(activeEntity);
/*      */         } else {
/*  111 */           Gizmo gizmo = gizmos.get(activeEntity);
/*  112 */           if (gizmo != null) gizmo.enableAxes = false;
/*      */         
/*      */         } 
/*  115 */         activeEntity = null;
/*  116 */         movementDirty = false;
/*  117 */         undoStates.clear();
/*  118 */         redoStates.clear();
/*      */       } 
/*      */       
/*  121 */       pendingUpdates.clear();
/*  122 */       gizmos.clear();
/*      */       
/*      */       return;
/*      */     } 
/*  126 */     if (!pendingUpdates.isEmpty()) {
/*  127 */       List<AxiomServerboundManipulateEntity.ManipulateEntry> entries = new ArrayList<>();
/*      */       
/*  129 */       for (Map.Entry<UUID, PendingUpdate> entry : pendingUpdates.entrySet()) {
/*  130 */         entries.add(new AxiomServerboundManipulateEntity.ManipulateEntry(entry.getKey(), ((PendingUpdate)entry.getValue()).position, ((PendingUpdate)entry.getValue()).mergeNbt));
/*      */       }
/*      */       
/*  133 */       (new AxiomServerboundManipulateEntity(entries)).send();
/*      */     } 
/*      */     
/*  136 */     pendingUpdates.clear();
/*      */     
/*  138 */     class_238 aabb = player.method_5829().method_1014(Math.max(1, Axiom.configuration.entityManipulation.displayEntityRange));
/*      */     
/*  140 */     Map<class_8113, Gizmo> newGizmos = new HashMap<>();
/*      */     
/*  142 */     for (class_8113 display : level.method_18467(class_8113.class, aabb)) {
/*  143 */       if (display.method_5765()) {
/*      */         continue;
/*      */       }
/*      */       
/*  147 */       if (AxiomClient.ignoredDisplayEntities.contains(display.method_5667())) {
/*  148 */         if (display == activeEntity) {
/*  149 */           activeEntity = null;
/*      */         }
/*  151 */         gizmos.remove(display);
/*      */         
/*      */         continue;
/*      */       } 
/*  155 */       Gizmo oldGizmo = gizmos.get(display);
/*  156 */       if (oldGizmo != null) {
/*  157 */         if (!oldGizmo.isGrabbed() && overrideMatrixTicks == 0) {
/*  158 */           oldGizmo.moveToVec(display.method_19538());
/*      */         }
/*  160 */         newGizmos.put(display, oldGizmo); continue;
/*      */       } 
/*  162 */       Gizmo gizmo = new Gizmo(display.method_19538());
/*  163 */       gizmo.enableAxes = false;
/*  164 */       gizmo.enableRotation = true;
/*  165 */       gizmo.enableScale = true;
/*  166 */       gizmo.rotationSnapRadians = (float)Math.toRadians(1.0D);
/*  167 */       gizmo.minVisualScale = 2.0F;
/*  168 */       gizmo.translationSnapping = 16;
/*  169 */       newGizmos.put(display, gizmo);
/*      */     } 
/*      */ 
/*      */     
/*  173 */     if (activeEntity != null) {
/*  174 */       if (activeEntity.method_31481() || activeEntity.method_5765()) {
/*  175 */         newGizmos.remove(activeEntity);
/*  176 */         activeEntity = null;
/*  177 */         movementDirty = false;
/*  178 */         undoStates.clear();
/*  179 */         redoStates.clear();
/*  180 */       } else if (!newGizmos.containsKey(activeEntity)) {
/*  181 */         Gizmo gizmo = gizmos.get(activeEntity);
/*  182 */         if (gizmo != null) {
/*  183 */           newGizmos.put(activeEntity, gizmo);
/*      */         } else {
/*  185 */           activeEntity = null;
/*  186 */           movementDirty = false;
/*  187 */           undoStates.clear();
/*  188 */           redoStates.clear();
/*      */         } 
/*      */       } 
/*      */     }
/*      */     
/*  193 */     gizmos = newGizmos;
/*      */   }
/*      */   
/*      */   public static void render(class_4184 camera, long time, class_4587 poseStack, Matrix4f projection) {
/*  197 */     previewMultiplyTransformMatrix = null;
/*      */     
/*  199 */     hoveredGizmoPart = false;
/*  200 */     if (!Axiom.configuration.entityManipulation.showDisplayEntities)
/*  201 */       return;  if (EditorUI.isActive())
/*      */       return; 
/*  203 */     class_243 lookDirection = Tool.getLookDirection();
/*      */     
/*  205 */     boolean isLeftDown = Axiom.configuration.entityManipulation.swapLeftRightClick ? Tool.isMouseDown(1) : Tool.isMouseDown(0);
/*  206 */     long window = class_310.method_1551().method_22683().method_4490();
/*      */     
/*  208 */     boolean isCtrlDown = class_310.field_1703 ? ((GLFW.glfwGetKey(window, 343) != 0 || GLFW.glfwGetKey(window, 347) != 0)) : ((GLFW.glfwGetKey(window, 341) != 0 || GLFW.glfwGetKey(window, 345) != 0));
/*      */     
/*  210 */     for (Map.Entry<class_8113, Gizmo> entry : gizmos.entrySet()) {
/*  211 */       class_8113 entity = entry.getKey();
/*  212 */       Gizmo gizmo = entry.getValue();
/*      */       
/*  214 */       class_243 before = gizmo.getTargetVec();
/*      */       
/*  216 */       if (gizmo.enableAxes) {
/*  217 */         if (gizmoMode == GizmoMode.LOCAL) {
/*  218 */           Matrix4f matrix4f = getTransformationMatrix(entity);
/*  219 */           Quaternionf orientation = calculateOrientation(entity.method_49777(), entity, new Quaternionf());
/*  220 */           matrix4f.rotateLocal((Quaternionfc)orientation);
/*      */           
/*  222 */           float f = 1.0F / matrix4f.m33();
/*  223 */           Triple<Quaternionf, Vector3f, Quaternionf> triple = class_7837.method_46412((new Matrix3f((Matrix4fc)matrix4f)).scale(f));
/*      */           
/*  225 */           gizmo.localRotation = ((Quaternionf)triple.getLeft()).mul((Quaternionfc)triple.getRight());
/*  226 */           gizmo.setAxisDirections(true, true, true);
/*      */         } else {
/*  228 */           gizmo.localRotation = null;
/*      */           
/*  230 */           gizmo.setAxisDirections(((camera.method_19326()).field_1352 > (gizmo.getTargetVec()).field_1352), 
/*  231 */               ((camera.method_19326()).field_1351 > (gizmo.getTargetVec()).field_1351), 
/*  232 */               ((camera.method_19326()).field_1350 > (gizmo.getTargetVec()).field_1350));
/*      */         } 
/*      */       }
/*      */       
/*  236 */       gizmo.update(time, lookDirection, isLeftDown, isCtrlDown, true);
/*      */       
/*  238 */       if (!(class_310.method_1551()).field_1690.field_1842) {
/*  239 */         gizmo.render(poseStack, camera, isCtrlDown);
/*      */       }
/*      */       
/*  242 */       if (gizmo.isHovered()) {
/*  243 */         hoveredGizmoPart = true;
/*      */       }
/*      */       
/*  246 */       if (entity != activeEntity)
/*      */         continue; 
/*  248 */       if (gizmo.isGrabbed()) {
/*  249 */         movementDirty = true;
/*      */       }
/*      */       
/*  252 */       Gizmo.GizmoRotation gizmoRotation = gizmo.peekGizmoRotation();
/*  253 */       if (gizmoRotation != null) {
/*  254 */         Matrix4f matrix4f = getTransformationMatrix(entity);
/*      */         
/*  256 */         Quaternionf orientation = calculateOrientation(entity.method_49777(), entity, new Quaternionf());
/*      */         
/*  258 */         matrix4f.rotateLocal((Quaternionfc)orientation);
/*  259 */         applyGizmoRotation(matrix4f, gizmoRotation);
/*  260 */         matrix4f.rotateLocal((Quaternionfc)orientation.invert());
/*      */         
/*  262 */         float f = 1.0F / matrix4f.m33();
/*  263 */         Triple<Quaternionf, Vector3f, Quaternionf> triple = class_7837.method_46412((new Matrix3f((Matrix4fc)matrix4f)).scale(f));
/*      */         
/*  265 */         Quaternionf quaternionf = ((Quaternionf)triple.getLeft()).mul((Quaternionfc)triple.getRight());
/*      */         
/*  267 */         Vector3f eulerAngles = new Vector3f();
/*  268 */         float asinFactor = quaternionf.y * quaternionf.z - quaternionf.w * quaternionf.x;
/*      */         
/*  270 */         if (asinFactor >= 0.49999997F) {
/*  271 */           eulerAngles.x = -90.0F;
/*  272 */         } else if (asinFactor <= -0.49999997F) {
/*  273 */           eulerAngles.x = 90.0F;
/*      */         } else {
/*  275 */           eulerAngles.x = (float)Math.asin((-2.0F * asinFactor));
/*  276 */           eulerAngles.x = (float)Math.toDegrees(eulerAngles.x);
/*      */         } 
/*      */         
/*  279 */         eulerAngles.y = (float)Math.atan2((quaternionf.x * quaternionf.z + quaternionf.y * quaternionf.w), (0.5F - quaternionf.y * quaternionf.y - quaternionf.x * quaternionf.x));
/*      */         
/*  281 */         eulerAngles.z = (float)Math.atan2((quaternionf.y * quaternionf.x + quaternionf.w * quaternionf.z), (0.5F - quaternionf.x * quaternionf.x - quaternionf.z * quaternionf.z));
/*      */ 
/*      */         
/*  284 */         eulerAngles.y = (float)Math.toDegrees(eulerAngles.y);
/*  285 */         eulerAngles.z = (float)Math.toDegrees(eulerAngles.z);
/*      */         
/*  287 */         if (eulerAngles.x <= 0.0F && eulerAngles.x > -0.01D) eulerAngles.x = 0.0F; 
/*  288 */         if (eulerAngles.y <= 0.0F && eulerAngles.y > -0.01D) eulerAngles.y = 0.0F; 
/*  289 */         if (eulerAngles.z <= 0.0F && eulerAngles.z > -0.01D) eulerAngles.z = 0.0F;
/*      */         
/*  291 */         String paddedRotationX = String.format("%.2f", new Object[] { Float.valueOf(eulerAngles.x) });
/*  292 */         String paddedRotationY = String.format("%.2f", new Object[] { Float.valueOf(eulerAngles.y) });
/*  293 */         String paddedRotationZ = String.format("%.2f", new Object[] { Float.valueOf(eulerAngles.z) });
/*      */         
/*  295 */         ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Rotation: ").method_27692(class_124.field_1054)
/*  296 */             .method_10852((class_2561)class_2561.method_43470(paddedRotationX + " ").method_27692(class_124.field_1061))
/*  297 */             .method_10852((class_2561)class_2561.method_43470(paddedRotationY + " ").method_27692(class_124.field_1060))
/*  298 */             .method_10852((class_2561)class_2561.method_43470(paddedRotationZ).method_27692(class_124.field_1075)));
/*      */       } 
/*      */       
/*  301 */       gizmoRotation = gizmo.popRotation();
/*  302 */       if (gizmoRotation != null) {
/*  303 */         Map<UUID, Matrix4fc> transforms = new HashMap<>();
/*  304 */         applyGizmoRotationToEntityRecursive(entity, gizmoRotation, transforms);
/*      */         
/*  306 */         movementDirty = false;
/*  307 */         undoStates.add(new UndoState(gizmo.getTargetVec(), transforms));
/*  308 */         if (undoStates.size() > 256) undoStates.remove(0); 
/*  309 */         redoStates.clear();
/*      */       } 
/*      */       
/*  312 */       Gizmo.GizmoScale gizmoScale = gizmo.peekScale();
/*  313 */       if (gizmoScale != null) {
/*  314 */         Matrix4f matrix4f = getTransformationMatrix(entity);
/*      */         
/*  316 */         Quaternionf orientation = calculateOrientation(entity.method_49777(), entity, new Quaternionf());
/*      */         
/*  318 */         matrix4f.rotateLocal((Quaternionfc)orientation);
/*  319 */         applyGizmoScale(matrix4f, gizmoScale);
/*  320 */         matrix4f.rotateLocal((Quaternionfc)orientation.invert());
/*      */         
/*  322 */         float f = 1.0F / matrix4f.m33();
/*  323 */         Triple<Quaternionf, Vector3f, Quaternionf> triple = class_7837.method_46412((new Matrix3f((Matrix4fc)matrix4f)).scale(f));
/*      */         
/*  325 */         Vector3f scale = (Vector3f)triple.getMiddle();
/*      */         
/*  327 */         if (scale.x <= 0.0F && scale.x > -1.0E-4D) scale.x = 0.0F; 
/*  328 */         if (scale.y <= 0.0F && scale.y > -1.0E-4D) scale.y = 0.0F; 
/*  329 */         if (scale.z <= 0.0F && scale.z > -1.0E-4D) scale.z = 0.0F;
/*      */         
/*  331 */         String paddedScaleX = String.format("%.3f", new Object[] { Float.valueOf(scale.x) });
/*  332 */         String paddedScaleY = String.format("%.3f", new Object[] { Float.valueOf(scale.y) });
/*  333 */         String paddedScaleZ = String.format("%.3f", new Object[] { Float.valueOf(scale.z) });
/*      */         
/*  335 */         ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Scale: ").method_27692(class_124.field_1054)
/*  336 */             .method_10852((class_2561)class_2561.method_43470(paddedScaleX + " ").method_27692(class_124.field_1061))
/*  337 */             .method_10852((class_2561)class_2561.method_43470(paddedScaleY + " ").method_27692(class_124.field_1060))
/*  338 */             .method_10852((class_2561)class_2561.method_43470(paddedScaleZ).method_27692(class_124.field_1075)));
/*      */       } 
/*      */       
/*  341 */       gizmoScale = gizmo.popScale();
/*  342 */       if (gizmoScale != null) {
/*  343 */         Map<UUID, Matrix4fc> transforms = new HashMap<>();
/*  344 */         applyGizmoScaleToEntityRecursive(entity, gizmoScale, transforms);
/*      */         
/*  346 */         movementDirty = false;
/*  347 */         undoStates.add(new UndoState(gizmo.getTargetVec(), transforms));
/*  348 */         if (undoStates.size() > 256) undoStates.remove(0); 
/*  349 */         redoStates.clear();
/*      */       } 
/*      */       
/*  352 */       class_243 position = gizmo.getTargetVec();
/*  353 */       if (!position.equals(before)) {
/*  354 */         applyTeleport(entity, position);
/*      */         
/*  356 */         String paddedPositionX = String.format("%.4f", new Object[] { Double.valueOf(position.field_1352) });
/*  357 */         String paddedPositionY = String.format("%.4f", new Object[] { Double.valueOf(position.field_1351) });
/*  358 */         String paddedPositionZ = String.format("%.4f", new Object[] { Double.valueOf(position.field_1350) });
/*      */         
/*  360 */         ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Position: ").method_27692(class_124.field_1054)
/*  361 */             .method_10852((class_2561)class_2561.method_43470(paddedPositionX + " ").method_27692(class_124.field_1061))
/*  362 */             .method_10852((class_2561)class_2561.method_43470(paddedPositionY + " ").method_27692(class_124.field_1060))
/*  363 */             .method_10852((class_2561)class_2561.method_43470(paddedPositionZ).method_27692(class_124.field_1075)));
/*      */       } 
/*      */       
/*  366 */       if (movementDirty && !gizmo.isGrabbed()) {
/*  367 */         movementDirty = false;
/*  368 */         addTranslationUndoState(position);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void addTranslationUndoState(class_243 position) {
/*  374 */     UndoState first = undoStates.get(undoStates.size() - 1);
/*  375 */     if (first.position.equals(position))
/*      */       return; 
/*  377 */     if (undoStates.size() >= 2) {
/*  378 */       UndoState second = undoStates.get(undoStates.size() - 2);
/*      */       
/*  380 */       boolean merge = false;
/*      */       
/*  382 */       if (first.position.field_1352 == position.field_1352 && first.position.field_1351 == position.field_1351 && second.position.field_1352 == position.field_1352 && second.position.field_1351 == position.field_1351) {
/*      */         
/*  384 */         merge = (Math.abs(first.position.field_1350 - position.field_1350) < 1.0D && Math.abs(second.position.field_1350 - position.field_1350) < 1.0D);
/*  385 */       } else if (first.position.field_1352 == position.field_1352 && first.position.field_1350 == position.field_1350 && second.position.field_1352 == position.field_1352 && second.position.field_1350 == position.field_1350) {
/*      */         
/*  387 */         merge = (Math.abs(first.position.field_1351 - position.field_1351) < 1.0D && Math.abs(second.position.field_1351 - position.field_1351) < 1.0D);
/*  388 */       } else if (first.position.field_1351 == position.field_1351 && first.position.field_1350 == position.field_1350 && second.position.field_1351 == position.field_1351 && second.position.field_1350 == position.field_1350) {
/*      */         
/*  390 */         merge = (Math.abs(first.position.field_1352 - position.field_1352) < 1.0D && Math.abs(second.position.field_1352 - position.field_1352) < 1.0D);
/*      */       } 
/*      */       
/*  393 */       if (merge) {
/*  394 */         undoStates.set(undoStates.size() - 1, new UndoState(position, ((UndoState)undoStates.get(undoStates.size() - 1)).transformations));
/*  395 */         redoStates.clear();
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/*  400 */     undoStates.add(new UndoState(position, ((UndoState)undoStates.get(undoStates.size() - 1)).transformations));
/*  401 */     if (undoStates.size() > 256) undoStates.remove(0); 
/*  402 */     redoStates.clear();
/*      */   }
/*      */   
/*      */   public static void disableActive() {
/*  406 */     if (activeEntity != null) {
/*  407 */       Gizmo gizmo = gizmos.get(activeEntity);
/*  408 */       if (gizmo != null) gizmo.enableAxes = false; 
/*  409 */       activeEntity = null;
/*  410 */       movementDirty = false;
/*  411 */       undoStates.clear();
/*  412 */       redoStates.clear();
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void deleteActive() {
/*  417 */     if (activeEntity != null) {
/*  418 */       DisplayEntityHelper.killRecursive(activeEntity);
/*      */     }
/*  420 */     disableActive();
/*      */   }
/*      */   
/*      */   public static void onEntityRemoved(class_1297 entity) {
/*  424 */     if (activeEntity == entity)
/*  425 */       disableActive(); 
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public static class_8113 getActiveDisplayEntity() {
/*  430 */     return activeEntity;
/*      */   }
/*      */   
/*      */   public static boolean hasActiveGizmo() {
/*  434 */     return (activeEntity != null);
/*      */   }
/*      */   
/*      */   public static boolean hasGrabbedNotCenterGizmo() {
/*  438 */     if (activeEntity == null) {
/*  439 */       return false;
/*      */     }
/*  441 */     Gizmo gizmo = gizmos.get(activeEntity);
/*  442 */     if (gizmo == null) {
/*  443 */       return false;
/*      */     }
/*      */     
/*  446 */     return (gizmo.isGrabbed() && !gizmo.isCenterGrabbed());
/*      */   }
/*      */   
/*      */   public static boolean hoveredGizmoPart() {
/*  450 */     return hoveredGizmoPart;
/*      */   }
/*      */   
/*      */   public static boolean canUndo() {
/*  454 */     return (undoStates.size() >= 2);
/*      */   }
/*      */   
/*      */   public static boolean canRedo() {
/*  458 */     return (redoStates.size() >= 1);
/*      */   }
/*      */   
/*  461 */   private static Matrix4f previewMultiplyTransformMatrix = null;
/*      */   
/*      */   private static Matrix4f getPreviewMultiplyTransformMatrix() {
/*  464 */     if (previewMultiplyTransformMatrix != null) return previewMultiplyTransformMatrix; 
/*  465 */     if (activeEntity == null) return null;
/*      */     
/*  467 */     class_8113.class_8229 oldRenderState = activeEntity.method_49777();
/*  468 */     Gizmo gizmo = gizmos.get(activeEntity);
/*      */     
/*  470 */     if (gizmo == null || !gizmo.isGrabbed()) {
/*  471 */       if (overrideMatrixTicks > 0) {
/*  472 */         Matrix4f matrix4f1 = new Matrix4f((Matrix4fc)((class_4590)oldRenderState.comp_1328().method_48888(1.0F)).method_22936());
/*      */         
/*  474 */         Matrix4f newMatrix = (overrideMatrix == null) ? new Matrix4f((Matrix4fc)((class_4590)oldRenderState.comp_1328().method_48888(1.0F)).method_22936()) : new Matrix4f((Matrix4fc)overrideMatrix);
/*      */         
/*  476 */         previewMultiplyTransformMatrix = newMatrix.mul((Matrix4fc)matrix4f1.invert());
/*  477 */         return previewMultiplyTransformMatrix;
/*      */       } 
/*  479 */       return null;
/*      */     } 
/*      */     
/*  482 */     Matrix4f oldMatrix = new Matrix4f((Matrix4fc)((class_4590)oldRenderState.comp_1328().method_48888(1.0F)).method_22936());
/*  483 */     Matrix4f matrix4f = new Matrix4f((Matrix4fc)oldMatrix);
/*      */     
/*  485 */     Quaternionf orientation = calculateOrientation(oldRenderState, activeEntity, new Quaternionf());
/*  486 */     Quaternionf invertedOrientation = (new Quaternionf((Quaternionfc)orientation)).invert();
/*      */     
/*  488 */     Gizmo.GizmoRotation peekedRotation = gizmo.peekGizmoRotation();
/*  489 */     if (peekedRotation != null) {
/*  490 */       matrix4f.rotateLocal((Quaternionfc)orientation);
/*  491 */       applyGizmoRotation(matrix4f, peekedRotation);
/*  492 */       matrix4f.rotateLocal((Quaternionfc)invertedOrientation);
/*      */     } 
/*      */     
/*  495 */     Gizmo.GizmoScale peekedScale = gizmo.peekScale();
/*  496 */     if (peekedScale != null) {
/*  497 */       matrix4f.rotateLocal((Quaternionfc)orientation);
/*  498 */       applyGizmoScale(matrix4f, peekedScale);
/*  499 */       matrix4f.rotateLocal((Quaternionfc)invertedOrientation);
/*      */     } 
/*      */     
/*  502 */     overrideMatrixTicks = 10;
/*  503 */     overrideMatrix = new Matrix4f((Matrix4fc)matrix4f);
/*      */     
/*  505 */     previewMultiplyTransformMatrix = matrix4f.mul((Matrix4fc)oldMatrix.invert());
/*  506 */     return previewMultiplyTransformMatrix;
/*      */   }
/*      */   
/*      */   public static class_8113.class_8229 getModifiedRenderState(class_8113 display) {
/*  510 */     if (activeEntity == null || activeEntity.method_49777() == null) {
/*  511 */       return display.method_49777();
/*      */     }
/*      */     
/*  514 */     class_1297 root = display.method_5668();
/*  515 */     if (root != activeEntity) {
/*  516 */       return display.method_49777();
/*      */     }
/*      */     
/*  519 */     class_8113.class_8229 oldRenderState = display.method_49777();
/*  520 */     if (oldRenderState == null) return null;
/*      */     
/*  522 */     Matrix4f transformBy = getPreviewMultiplyTransformMatrix();
/*  523 */     if (transformBy == null) return oldRenderState;
/*      */     
/*  525 */     Matrix4f matrix4f = new Matrix4f((Matrix4fc)((class_4590)oldRenderState.comp_1328().method_48888(1.0F)).method_22936());
/*      */     
/*  527 */     Quaternionf parentOrientation = calculateOrientation(activeEntity.method_49777(), activeEntity, new Quaternionf());
/*  528 */     Quaternionf parentInvertedOrientation = (new Quaternionf((Quaternionfc)parentOrientation)).invert();
/*      */     
/*  530 */     Quaternionf orientation = calculateOrientation(oldRenderState, display, new Quaternionf());
/*  531 */     Quaternionf invertedOrientation = (new Quaternionf((Quaternionfc)orientation)).invert();
/*      */     
/*  533 */     matrix4f.rotateLocal((Quaternionfc)orientation);
/*  534 */     matrix4f.rotateLocal((Quaternionfc)parentInvertedOrientation);
/*  535 */     matrix4f.mulLocal((Matrix4fc)transformBy);
/*  536 */     matrix4f.rotateLocal((Quaternionfc)parentOrientation);
/*  537 */     matrix4f.rotateLocal((Quaternionfc)invertedOrientation);
/*      */     
/*  539 */     Gizmo gizmo = gizmos.get(activeEntity);
/*  540 */     if (gizmo != null) {
/*  541 */       float partial = VersionUtilsClient.getPartialTick();
/*  542 */       double x = class_3532.method_16436(partial, display.field_6038, display.method_23317());
/*  543 */       double y = class_3532.method_16436(partial, display.field_5971, display.method_23318());
/*  544 */       double z = class_3532.method_16436(partial, display.field_5989, display.method_23321());
/*      */       
/*  546 */       class_243 interpPosition = gizmo.getInterpPosition();
/*  547 */       matrix4f.rotateLocal((Quaternionfc)orientation);
/*  548 */       matrix4f.translateLocal((float)(interpPosition.field_1352 - x), (float)(interpPosition.field_1351 - y), (float)(interpPosition.field_1350 - z));
/*  549 */       matrix4f.rotateLocal((Quaternionfc)invertedOrientation);
/*      */     } 
/*      */     
/*  552 */     class_8113.class_8118<class_4590> transformation = class_8113.class_8118.constant(VersionUtils.helperTransformationNew((Matrix4fc)matrix4f));
/*  553 */     return new class_8113.class_8229(transformation, oldRenderState
/*  554 */         .comp_1329(), oldRenderState.comp_1330(), oldRenderState
/*  555 */         .comp_1331(), oldRenderState.comp_1332(), oldRenderState.comp_1333());
/*      */   }
/*      */   
/*      */   private static Quaternionf calculateOrientation(class_8113.class_8229 renderState, class_8113 display, Quaternionf quaternionf) {
/*  559 */     if (renderState == null) return quaternionf; 
/*  560 */     return calculateOrientation(renderState.comp_1329(), display, quaternionf);
/*      */   }
/*      */   
/*      */   private static Quaternionf calculateOrientation(class_8113.class_8114 billboardConstraints, class_8113 display, Quaternionf quaternionf) {
/*  564 */     if (billboardConstraints == null) return quaternionf;
/*      */     
/*  566 */     class_4184 camera = (class_310.method_1551().method_1561()).field_4686;
/*  567 */     switch (billboardConstraints) { default: throw new IncompatibleClassChangeError();case COPY: case UNDO: case REDO: case SCROLL: break; }  return 
/*      */ 
/*      */ 
/*      */       
/*  571 */       quaternionf.rotationYXZ(-0.017453292F * (camera.method_19330() - 180.0F), 0.017453292F * -camera.method_19329(), 0.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   private static void applyGizmoRotationToEntityRecursive(class_8113 display, Gizmo.GizmoRotation gizmoRotation, Map<UUID, Matrix4fc> transforms) {
/*  576 */     if (!display.method_31481()) {
/*  577 */       Matrix4f originalMatrix = getTransformationMatrix(display);
/*  578 */       Matrix4f newMatrix = new Matrix4f((Matrix4fc)originalMatrix);
/*      */       
/*  580 */       int billboardId = ((Byte)display.method_5841().method_12789(class_8113.field_42368)).byteValue();
/*  581 */       class_8113.class_8114 billboardConstraints = class_8113.class_8114.field_42411.apply(billboardId);
/*  582 */       Quaternionf orientation = calculateOrientation(billboardConstraints, display, new Quaternionf());
/*  583 */       Quaternionf invertedOrientation = (new Quaternionf((Quaternionfc)orientation)).invert();
/*      */       
/*  585 */       newMatrix.rotateLocal((Quaternionfc)orientation);
/*  586 */       applyGizmoRotation(newMatrix, gizmoRotation);
/*  587 */       newMatrix.rotateLocal((Quaternionfc)invertedOrientation);
/*      */       
/*  589 */       transforms.put(display.method_5667(), new Matrix4f((Matrix4fc)newMatrix));
/*      */       
/*  591 */       class_4590 transformation = VersionUtils.helperTransformationNew((Matrix4fc)newMatrix);
/*  592 */       transformation.method_22937();
/*  593 */       class_4590.field_42532.encodeStart((DynamicOps)class_2509.field_11560, transformation).result().ifPresent(createTagConsumer(display.method_5667()));
/*      */       
/*  595 */       Matrix4f childTransform = newMatrix.mul((Matrix4fc)originalMatrix.invert());
/*  596 */       for (class_1297 passenger : display.method_5685()) {
/*  597 */         if (passenger instanceof class_8113) { class_8113 display1 = (class_8113)passenger;
/*  598 */           transformSelfAndChildren(display1, childTransform, orientation, invertedOrientation, transforms); }
/*      */       
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private static Consumer<class_2520> createTagConsumer(UUID uuid) {
/*  605 */     return tag -> {
/*      */         class_2487 root = new class_2487();
/*      */         root.method_10566("transformation", tag);
/*      */         PendingUpdate pendingUpdate = pendingUpdates.computeIfAbsent(uuid, ());
/*      */         pendingUpdate.mergeNbt = pendingUpdate.mergeNbt.method_10543(root);
/*      */       };
/*      */   }
/*      */ 
/*      */   
/*      */   private static void applyGizmoScaleToEntityRecursive(class_8113 display, Gizmo.GizmoScale gizmoScale, Map<UUID, Matrix4fc> transforms) {
/*  615 */     if (!display.method_31481()) {
/*  616 */       Matrix4f originalMatrix = getTransformationMatrix(display);
/*  617 */       Matrix4f newMatrix = new Matrix4f((Matrix4fc)originalMatrix);
/*      */       
/*  619 */       int billboardId = ((Byte)display.method_5841().method_12789(class_8113.field_42368)).byteValue();
/*  620 */       class_8113.class_8114 billboardConstraints = class_8113.class_8114.field_42411.apply(billboardId);
/*  621 */       Quaternionf orientation = calculateOrientation(billboardConstraints, display, new Quaternionf());
/*  622 */       Quaternionf invertedOrientation = (new Quaternionf((Quaternionfc)orientation)).invert();
/*      */       
/*  624 */       newMatrix.rotateLocal((Quaternionfc)orientation);
/*  625 */       applyGizmoScale(newMatrix, gizmoScale);
/*  626 */       newMatrix.rotateLocal((Quaternionfc)invertedOrientation);
/*      */       
/*  628 */       transforms.put(display.method_5667(), new Matrix4f((Matrix4fc)newMatrix));
/*      */       
/*  630 */       class_4590 transformation = VersionUtils.helperTransformationNew((Matrix4fc)newMatrix);
/*  631 */       transformation.method_22937();
/*  632 */       class_4590.field_42532.encodeStart((DynamicOps)class_2509.field_11560, transformation).result().ifPresent(createTagConsumer(display.method_5667()));
/*      */       
/*  634 */       Matrix4f childTransform = newMatrix.mul((Matrix4fc)originalMatrix.invert());
/*  635 */       for (class_1297 passenger : display.method_5685()) {
/*  636 */         if (passenger instanceof class_8113) { class_8113 display1 = (class_8113)passenger;
/*  637 */           transformSelfAndChildren(display1, childTransform, orientation, invertedOrientation, transforms); }
/*      */       
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static void transformSelfAndChildren(class_8113 display, Matrix4f transform, Quaternionf parentOrientation, Quaternionf parentInvertedOrientation, Map<UUID, Matrix4fc> transforms) {
/*  645 */     for (class_1297 passenger : display.method_5685()) {
/*  646 */       if (passenger instanceof class_8113) { class_8113 display1 = (class_8113)passenger;
/*  647 */         transformSelfAndChildren(display1, transform, parentOrientation, parentInvertedOrientation, transforms); }
/*      */     
/*      */     } 
/*      */     
/*  651 */     if (!display.method_31481()) {
/*  652 */       Matrix4f matrix4f = getTransformationMatrix(display);
/*      */       
/*  654 */       int billboardId = ((Byte)display.method_5841().method_12789(class_8113.field_42368)).byteValue();
/*  655 */       class_8113.class_8114 billboardConstraints = class_8113.class_8114.field_42411.apply(billboardId);
/*  656 */       Quaternionf orientation = calculateOrientation(billboardConstraints, display, new Quaternionf());
/*  657 */       Quaternionf invertedOrientation = (new Quaternionf((Quaternionfc)orientation)).invert();
/*      */       
/*  659 */       matrix4f.rotateLocal((Quaternionfc)orientation);
/*  660 */       matrix4f.rotateLocal((Quaternionfc)parentInvertedOrientation);
/*  661 */       matrix4f.mulLocal((Matrix4fc)transform);
/*  662 */       matrix4f.rotateLocal((Quaternionfc)parentOrientation);
/*  663 */       matrix4f.rotateLocal((Quaternionfc)invertedOrientation);
/*      */       
/*  665 */       transforms.put(display.method_5667(), new Matrix4f((Matrix4fc)matrix4f));
/*      */       
/*  667 */       class_4590 transformation = VersionUtils.helperTransformationNew((Matrix4fc)matrix4f);
/*  668 */       transformation.method_22937();
/*  669 */       class_4590.field_42532.encodeStart((DynamicOps)class_2509.field_11560, transformation).result().ifPresent(createTagConsumer(display.method_5667()));
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void transformSelfAndChildren(class_8113 display, Map<UUID, Matrix4fc> transforms) {
/*  674 */     for (class_1297 passenger : display.method_5685()) {
/*  675 */       if (passenger instanceof class_8113) { class_8113 display1 = (class_8113)passenger;
/*  676 */         transformSelfAndChildren(display1, transforms); }
/*      */     
/*      */     } 
/*      */     
/*  680 */     if (!display.method_31481()) {
/*  681 */       Matrix4fc matrix4f = transforms.get(display.method_5667());
/*  682 */       if (matrix4f == null)
/*      */         return; 
/*  684 */       class_4590 transformation = VersionUtils.helperTransformationNew(matrix4f);
/*  685 */       transformation.method_22937();
/*  686 */       class_4590.field_42532.encodeStart((DynamicOps)class_2509.field_11560, transformation).result().ifPresent(createTagConsumer(display.method_5667()));
/*      */     } 
/*      */   }
/*      */   
/*      */   public static Matrix4f getTransformationMatrix(class_8113 display) {
/*  691 */     Vector3f translation = (Vector3f)display.method_5841().method_12789(class_8113.field_42401);
/*  692 */     Quaternionf left = (Quaternionf)display.method_5841().method_12789(class_8113.field_42403);
/*  693 */     Vector3f scale = (Vector3f)display.method_5841().method_12789(class_8113.field_42402);
/*  694 */     Quaternionf right = (Quaternionf)display.method_5841().method_12789(class_8113.field_42367);
/*      */     
/*  696 */     Matrix4f matrix = new Matrix4f();
/*      */     
/*  698 */     matrix.translate((Vector3fc)translation);
/*  699 */     matrix.rotate((Quaternionfc)left);
/*  700 */     matrix.scale((Vector3fc)scale);
/*  701 */     matrix.rotate((Quaternionfc)right);
/*      */     
/*  703 */     return matrix;
/*      */   }
/*      */ 
/*      */   
/*      */   private static void applyGizmoRotation(Matrix4f matrix4f, Gizmo.GizmoRotation gizmoRotation) {
/*  708 */     float f = 1.0F / matrix4f.m33();
/*  709 */     Triple<Quaternionf, Vector3f, Quaternionf> triple = class_7837.method_46412((new Matrix3f((Matrix4fc)matrix4f)).scale(f));
/*  710 */     Vector3f translation = matrix4f.getTranslation(new Vector3f()).mul(f);
/*  711 */     Quaternionf leftRotation = (Quaternionf)triple.getLeft();
/*  712 */     Vector3f scale = (Vector3f)triple.getMiddle();
/*  713 */     Quaternionf rightRotation = (Quaternionf)triple.getRight();
/*      */ 
/*      */     
/*  716 */     Quaternionf totalRotation = new Quaternionf();
/*  717 */     totalRotation.mul((Quaternionfc)leftRotation);
/*  718 */     totalRotation.mul((Quaternionfc)rightRotation);
/*      */     
/*  720 */     Quaternionf oldRotation = new Quaternionf((Quaternionfc)totalRotation);
/*      */     
/*  722 */     if (gizmoMode == GizmoMode.LOCAL) {
/*  723 */       switch (gizmoRotation.axis()) { case COPY:
/*  724 */           totalRotation.rotateX(gizmoRotation.radians()); break;
/*  725 */         case UNDO: totalRotation.rotateY(gizmoRotation.radians()); break;
/*  726 */         case REDO: totalRotation.rotateZ(gizmoRotation.radians()); break; }
/*      */     
/*      */     } else {
/*  729 */       switch (gizmoRotation.axis()) { case COPY:
/*  730 */           totalRotation.rotateLocalX(gizmoRotation.radians()); break;
/*  731 */         case UNDO: totalRotation.rotateLocalY(gizmoRotation.radians()); break;
/*  732 */         case REDO: totalRotation.rotateLocalZ(gizmoRotation.radians());
/*      */           break; }
/*      */     
/*      */     } 
/*  736 */     if (!isShiftDown()) {
/*  737 */       float sinX = -2.0F * (totalRotation.y * totalRotation.z - totalRotation.w * totalRotation.x);
/*  738 */       boolean useAlternative = (sinX <= -0.999D || sinX >= 0.999D);
/*      */       
/*  740 */       Vector3f eulerAngles = new Vector3f();
/*  741 */       if (useAlternative) {
/*  742 */         totalRotation.getEulerAnglesXYZ(eulerAngles);
/*      */       } else {
/*  744 */         totalRotation.getEulerAnglesYXZ(eulerAngles);
/*      */       } 
/*      */       
/*  747 */       eulerAngles.x = (float)Math.toRadians(((float)Math.round(Math.toDegrees(eulerAngles.x) * 10.0D) / 10.0F));
/*  748 */       eulerAngles.y = (float)Math.toRadians(((float)Math.round(Math.toDegrees(eulerAngles.y) * 10.0D) / 10.0F));
/*  749 */       eulerAngles.z = (float)Math.toRadians(((float)Math.round(Math.toDegrees(eulerAngles.z) * 10.0D) / 10.0F));
/*      */       
/*  751 */       totalRotation.identity();
/*  752 */       if (useAlternative) {
/*  753 */         totalRotation.rotateXYZ(eulerAngles.x, eulerAngles.y, eulerAngles.z);
/*      */       } else {
/*  755 */         totalRotation.rotateYXZ(eulerAngles.y, eulerAngles.x, eulerAngles.z);
/*      */       } 
/*      */     } 
/*      */     
/*  759 */     oldRotation.transformInverse(translation);
/*  760 */     totalRotation.transform(translation);
/*      */     
/*  762 */     Quaternionf newLeftRotation = totalRotation.div((Quaternionfc)rightRotation);
/*      */ 
/*      */     
/*  765 */     Matrix4f newMatrix = new Matrix4f();
/*      */     
/*  767 */     newMatrix.translate((Vector3fc)translation);
/*  768 */     newMatrix.rotate((Quaternionfc)newLeftRotation);
/*  769 */     newMatrix.scale((Vector3fc)scale);
/*  770 */     newMatrix.rotate((Quaternionfc)rightRotation);
/*      */     
/*  772 */     matrix4f.set((Matrix4fc)newMatrix);
/*      */   }
/*      */   
/*      */   private static void applyTeleport(class_8113 display, class_243 position) {
/*  776 */     Gizmo gizmo = gizmos.get(display);
/*  777 */     if (gizmo != null) {
/*  778 */       gizmo.moveToVec(position);
/*      */     }
/*      */     
/*  781 */     PendingUpdate pendingUpdate = pendingUpdates.computeIfAbsent(display.method_5667(), k -> new PendingUpdate());
/*  782 */     pendingUpdate.position = position;
/*      */   }
/*      */   
/*      */   private static boolean isShiftDown() {
/*  786 */     long window = class_310.method_1551().method_22683().method_4490();
/*  787 */     return (GLFW.glfwGetKey(window, 340) != 0 || GLFW.glfwGetKey(window, 344) != 0);
/*      */   }
/*      */   
/*      */   private static void applyGizmoScale(Matrix4f matrix4f, Gizmo.GizmoScale gizmoScale) {
/*  791 */     boolean doHinting = !isShiftDown();
/*      */     
/*  793 */     if (gizmoScale.scaleAll()) {
/*  794 */       if (gizmoMode == GizmoMode.LOCAL) {
/*      */         float oldScale, scale;
/*      */         
/*  797 */         switch (gizmoScale.axis()) { case COPY:
/*  798 */             oldScale = (float)Math.sqrt((matrix4f.m00() * matrix4f.m00() + matrix4f.m01() * matrix4f.m01() + matrix4f.m02() * matrix4f.m02())); break;
/*  799 */           case UNDO: oldScale = (float)Math.sqrt((matrix4f.m10() * matrix4f.m10() + matrix4f.m11() * matrix4f.m11() + matrix4f.m12() * matrix4f.m12())); break;
/*  800 */           case REDO: oldScale = (float)Math.sqrt((matrix4f.m20() * matrix4f.m20() + matrix4f.m21() * matrix4f.m21() + matrix4f.m22() * matrix4f.m22())); break;
/*  801 */           default: throw new FaultyImplementationError(); }
/*      */ 
/*      */         
/*  804 */         if (oldScale == 0.0F) oldScale = 1.0F;
/*      */ 
/*      */         
/*  807 */         if (oldScale < 1.0F && gizmoScale.scale() > 1.0F) {
/*  808 */           scale = (gizmoScale.scale() - 1.0F) / oldScale + 1.0F;
/*      */         } else {
/*  810 */           scale = gizmoScale.scale();
/*      */         } 
/*      */         
/*  813 */         if (doHinting) {
/*  814 */           scale = Math.round(oldScale * scale * 16.0F) / 16.0F / oldScale;
/*      */         }
/*      */         
/*  817 */         if (scale < 1.0E-4D / oldScale) scale = 1.0E-4F / oldScale; 
/*  818 */         matrix4f.scale(scale, scale, scale);
/*      */       } else {
/*      */         float oldScale, scale;
/*      */         
/*  822 */         switch (gizmoScale.axis()) { case COPY:
/*  823 */             oldScale = (float)Math.sqrt((matrix4f.m00() * matrix4f.m00() + matrix4f.m10() * matrix4f.m10() + matrix4f.m20() * matrix4f.m20())); break;
/*  824 */           case UNDO: oldScale = (float)Math.sqrt((matrix4f.m01() * matrix4f.m01() + matrix4f.m11() * matrix4f.m11() + matrix4f.m21() * matrix4f.m21())); break;
/*  825 */           case REDO: oldScale = (float)Math.sqrt((matrix4f.m02() * matrix4f.m02() + matrix4f.m12() * matrix4f.m12() + matrix4f.m22() * matrix4f.m22())); break;
/*  826 */           default: throw new FaultyImplementationError(); }
/*      */ 
/*      */         
/*  829 */         if (oldScale == 0.0F) oldScale = 1.0F;
/*      */ 
/*      */         
/*  832 */         if (oldScale < 1.0F && gizmoScale.scale() > 1.0F) {
/*  833 */           scale = (gizmoScale.scale() - 1.0F) / oldScale + 1.0F;
/*      */         } else {
/*  835 */           scale = gizmoScale.scale();
/*      */         } 
/*      */         
/*  838 */         if (doHinting) {
/*  839 */           scale = Math.round(oldScale * scale * 16.0F) / 16.0F / oldScale;
/*      */         }
/*      */         
/*  842 */         if (scale < 1.0E-4D / oldScale) scale = 1.0E-4F / oldScale; 
/*  843 */         matrix4f.scaleLocal(scale, scale, scale);
/*      */       } 
/*      */     } else {
/*  846 */       class_2350.class_2351 axis = gizmoScale.axis();
/*  847 */       if (gizmoMode == GizmoMode.LOCAL) {
/*  848 */         float scale, a = matrix4f.get(axis.ordinal(), 0);
/*  849 */         float b = matrix4f.get(axis.ordinal(), 1);
/*  850 */         float c = matrix4f.get(axis.ordinal(), 2);
/*  851 */         float oldScale = (float)Math.sqrt((a * a + b * b + c * c));
/*      */         
/*  853 */         if (oldScale == 0.0F) oldScale = 1.0F;
/*      */ 
/*      */         
/*  856 */         if (oldScale < 1.0F && gizmoScale.scale() > 1.0F) {
/*  857 */           scale = (gizmoScale.scale() - 1.0F) / oldScale + 1.0F;
/*      */         } else {
/*  859 */           scale = gizmoScale.scale();
/*      */         } 
/*      */         
/*  862 */         if (doHinting) {
/*  863 */           scale = Math.round(oldScale * scale * 16.0F) / 16.0F / oldScale;
/*      */         }
/*      */         
/*  866 */         if (scale < 1.0E-4D / oldScale) scale = 1.0E-4F / oldScale; 
/*  867 */         matrix4f.scale((float)axis.method_10172(scale, 1.0D, 1.0D), (float)axis.method_10172(1.0D, scale, 1.0D), (float)axis.method_10172(1.0D, 1.0D, scale));
/*      */       } else {
/*  869 */         float scale, a = matrix4f.get(0, axis.ordinal());
/*  870 */         float b = matrix4f.get(1, axis.ordinal());
/*  871 */         float c = matrix4f.get(2, axis.ordinal());
/*  872 */         float oldScale = (float)Math.sqrt((a * a + b * b + c * c));
/*      */         
/*  874 */         if (oldScale == 0.0F) oldScale = 1.0F;
/*      */ 
/*      */         
/*  877 */         if (oldScale < 1.0F && gizmoScale.scale() > 1.0F) {
/*  878 */           scale = (gizmoScale.scale() - 1.0F) / oldScale + 1.0F;
/*      */         } else {
/*  880 */           scale = gizmoScale.scale();
/*      */         } 
/*      */         
/*  883 */         if (doHinting) {
/*  884 */           scale = Math.round(oldScale * scale * 16.0F) / 16.0F / oldScale;
/*      */         }
/*      */         
/*  887 */         if (scale < 1.0E-4D / oldScale) scale = 1.0E-4F / oldScale; 
/*  888 */         matrix4f.scaleLocal((float)axis.method_10172(scale, 1.0D, 1.0D), (float)axis.method_10172(1.0D, scale, 1.0D), (float)axis.method_10172(1.0D, 1.0D, scale));
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static List<String> getKeyHints() {
/*  894 */     List<String> keyHints = new ArrayList<>();
/*      */     
/*  896 */     keyHints.add("RMB - Edit/Move");
/*      */     
/*  898 */     keyHints.add("Scroll - Nudge");
/*      */     
/*  900 */     Gizmo gizmo = gizmos.get(activeEntity);
/*  901 */     if (gizmo != null && gizmo.isGrabbed()) {
/*  902 */       if (gizmo.isScaleGrabbed()) {
/*  903 */         keyHints.add("Hold Ctrl - Scale All");
/*      */       } else {
/*  905 */         keyHints.add("Hold Ctrl - Inc Snapping");
/*      */       } 
/*  907 */       keyHints.add("Hold Shift - No Snapping");
/*      */     } 
/*  909 */     keyHints.add(Keybinds.COPY_INGAME.shortKeyIdentifier() + " - Copy");
/*  910 */     keyHints.add("Delete - Remove");
/*      */     
/*  912 */     boolean canUndo = canUndo();
/*  913 */     boolean canRedo = canRedo();
/*      */     
/*  915 */     if (canUndo && canRedo) {
/*  916 */       keyHints.add("Ctrl+Z/Y - Undo/Redo");
/*  917 */     } else if (canUndo) {
/*  918 */       keyHints.add("Ctrl+Z - Undo");
/*  919 */     } else if (canRedo) {
/*  920 */       keyHints.add("Ctrl+Y - Redo");
/*      */     } 
/*      */     
/*  923 */     return keyHints;
/*      */   }
/*      */   
/*      */   public static UserAction.ActionResult callAction(UserAction userAction, Object object) {
/*  927 */     if (EditorUI.isActive() || !AxiomClient.isAxiomActive()) {
/*  928 */       return UserAction.ActionResult.NOT_HANDLED;
/*      */     }
/*  930 */     if (userAction == UserAction.PASTE) {
/*  931 */       String clipboard = (class_310.method_1551()).field_1774.method_1460();
/*      */       
/*  933 */       if (clipboard != null && clipboard.startsWith("/summon")) {
/*  934 */         StringReader stringReader = new StringReader(clipboard.substring("/summon".length()).trim());
/*      */         
/*  936 */         class_634 connection = class_310.method_1551().method_1562();
/*  937 */         class_746 player = (class_310.method_1551()).field_1724;
/*      */         
/*  939 */         if (connection == null || player == null) return UserAction.ActionResult.NOT_HANDLED;
/*      */         
/*  941 */         class_7157 buildContext = class_7157.method_46722((class_7225.class_7874)connection.method_29091(), connection.method_45735()); try {
/*      */           class_243 position;
/*      */           class_2487 compoundTag;
/*  944 */           stringReader.skipWhitespace();
/*      */           
/*  946 */           class_7733<class_1299<?>> resourceArgument = class_7733.method_45603(buildContext, class_7924.field_41266);
/*  947 */           class_6880.class_6883<class_1299<?>> entity = resourceArgument.method_45600(stringReader);
/*      */           
/*  949 */           stringReader.skipWhitespace();
/*      */ 
/*      */ 
/*      */           
/*  953 */           if (stringReader.canRead()) {
/*  954 */             class_2267 coordinates = class_2277.method_9737().method_9738(stringReader);
/*      */ 
/*      */             
/*  957 */             class_2168 commandSourceStack = new class_2168(null, player.method_19538(), player.method_5802(), null, 2, null, class_5244.field_39003, null, (class_1297)player);
/*      */ 
/*      */             
/*  960 */             position = coordinates.method_9708(commandSourceStack);
/*      */           } else {
/*  962 */             position = player.method_19538();
/*      */           } 
/*      */           
/*  965 */           stringReader.skipWhitespace();
/*      */ 
/*      */ 
/*      */           
/*  969 */           if (stringReader.canRead()) {
/*  970 */             compoundTag = class_2179.method_9284().method_9286(stringReader);
/*      */           } else {
/*  972 */             compoundTag = new class_2487();
/*      */           } 
/*      */           
/*  975 */           compoundTag.method_10582("id", entity.method_40237().method_29177().toString());
/*      */           
/*  977 */           (new AxiomServerboundSpawnEntity(List.of(new AxiomServerboundSpawnEntity.SpawnEntry(
/*  978 */                   UUID.randomUUID(), position, 0.0F, 0.0F, null, compoundTag)))).send();
/*      */           
/*  980 */           player.method_7353((class_2561)class_2561.method_43470("Pasted entity").method_27692(class_124.field_1054), false);
/*      */           
/*  982 */           disableActive();
/*      */           
/*  984 */           return UserAction.ActionResult.USED_STOP;
/*  985 */         } catch (Exception e) {
/*  986 */           e.printStackTrace();
/*      */           
/*  988 */           return UserAction.ActionResult.NOT_HANDLED;
/*      */         } 
/*  990 */       }  return UserAction.ActionResult.NOT_HANDLED;
/*      */     } 
/*      */     
/*  993 */     if (!Axiom.configuration.entityManipulation.showDisplayEntities) {
/*  994 */       return UserAction.ActionResult.NOT_HANDLED;
/*      */     }
/*  996 */     switch (userAction) {
/*      */       case COPY:
/*  998 */         if (tryCopyToClipboard()) {
/*  999 */           return UserAction.ActionResult.USED_STOP;
/*      */         }
/* 1001 */         return UserAction.ActionResult.NOT_HANDLED;
/*      */ 
/*      */       
/*      */       case UNDO:
/* 1005 */         if (activeEntity != null) {
/* 1006 */           Gizmo gizmo = gizmos.get(activeEntity);
/* 1007 */           if (gizmo != null && gizmo.isGrabbed()) return UserAction.ActionResult.USED_STOP;
/*      */           
/* 1009 */           if (undoStates.size() >= 2) {
/* 1010 */             UndoState current = undoStates.remove(undoStates.size() - 1);
/* 1011 */             redoStates.add(current);
/*      */             
/* 1013 */             UndoState head = undoStates.get(undoStates.size() - 1);
/* 1014 */             applyTeleport(activeEntity, head.position);
/* 1015 */             transformSelfAndChildren(activeEntity, head.transformations);
/*      */             
/* 1017 */             overrideMatrixTicks = 10;
/* 1018 */             overrideMatrix = null;
/*      */           } 
/* 1020 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/* 1022 */         return UserAction.ActionResult.NOT_HANDLED;
/*      */ 
/*      */       
/*      */       case REDO:
/* 1026 */         if (activeEntity != null) {
/* 1027 */           Gizmo gizmo = gizmos.get(activeEntity);
/* 1028 */           if (gizmo != null && gizmo.isGrabbed()) return UserAction.ActionResult.USED_STOP;
/*      */           
/* 1030 */           if (redoStates.size() >= 1) {
/* 1031 */             UndoState head = redoStates.remove(redoStates.size() - 1);
/* 1032 */             undoStates.add(head);
/*      */             
/* 1034 */             applyTeleport(activeEntity, head.position);
/* 1035 */             transformSelfAndChildren(activeEntity, head.transformations);
/*      */             
/* 1037 */             overrideMatrixTicks = 10;
/* 1038 */             overrideMatrix = null;
/*      */           } 
/* 1040 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/* 1042 */         return UserAction.ActionResult.NOT_HANDLED;
/*      */ 
/*      */       
/*      */       case SCROLL:
/* 1046 */         if (activeEntity != null) {
/* 1047 */           UserAction.ScrollAmount amount = (UserAction.ScrollAmount)object;
/*      */           
/* 1049 */           Gizmo gizmo = gizmos.get(activeEntity);
/* 1050 */           class_243 look = Tool.getLookDirection();
/* 1051 */           if (gizmo != null && look != null) {
/* 1052 */             long window = class_310.method_1551().method_22683().method_4490();
/*      */             
/* 1054 */             boolean isCtrlDown = class_310.field_1703 ? ((GLFW.glfwGetKey(window, 343) != 0 || GLFW.glfwGetKey(window, 347) != 0)) : ((GLFW.glfwGetKey(window, 341) != 0 || GLFW.glfwGetKey(window, 345) != 0));
/*      */             
/* 1056 */             gizmo.handleScroll(amount.scrollX(), amount.scrollY(), isCtrlDown, look);
/*      */             
/* 1058 */             applyTeleport(activeEntity, gizmo.getTargetVec());
/* 1059 */             movementDirty = true;
/*      */             
/* 1061 */             String paddedPositionX = String.format("%.4f", new Object[] { Double.valueOf((gizmo.getTargetVec()).field_1352) });
/* 1062 */             String paddedPositionY = String.format("%.4f", new Object[] { Double.valueOf((gizmo.getTargetVec()).field_1351) });
/* 1063 */             String paddedPositionZ = String.format("%.4f", new Object[] { Double.valueOf((gizmo.getTargetVec()).field_1350) });
/*      */             
/* 1065 */             ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Position: ").method_27692(class_124.field_1054)
/* 1066 */                 .method_10852((class_2561)class_2561.method_43470(paddedPositionX + " ").method_27692(class_124.field_1061))
/* 1067 */                 .method_10852((class_2561)class_2561.method_43470(paddedPositionY + " ").method_27692(class_124.field_1060))
/* 1068 */                 .method_10852((class_2561)class_2561.method_43470(paddedPositionZ).method_27692(class_124.field_1075)));
/*      */             
/* 1070 */             overrideMatrixTicks = 10;
/* 1071 */             overrideMatrix = null;
/*      */           } 
/*      */           
/* 1074 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/* 1076 */         return UserAction.ActionResult.NOT_HANDLED;
/*      */ 
/*      */       
/*      */       case LEFT_MOUSE:
/* 1080 */         if (Axiom.configuration.entityManipulation.swapLeftRightClick) {
/* 1081 */           return handleRightClick();
/*      */         }
/* 1083 */         return handleLeftClick();
/*      */ 
/*      */       
/*      */       case RIGHT_MOUSE:
/* 1087 */         if (Axiom.configuration.entityManipulation.swapLeftRightClick) {
/* 1088 */           return handleLeftClick();
/*      */         }
/* 1090 */         return handleRightClick();
/*      */ 
/*      */       
/*      */       case MIDDLE_MOUSE:
/* 1094 */         return handleMiddleClick();
/*      */     } 
/*      */     
/* 1097 */     return UserAction.ActionResult.NOT_HANDLED;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean tryCopyToClipboard() {
/* 1103 */     if (activeEntity != null) {
/* 1104 */       String command = DisplayEntityHelper.getSummonCommandForDisplay(activeEntity);
/*      */       
/* 1106 */       (class_310.method_1551()).field_1774.method_1455(command);
/*      */       
/* 1108 */       class_746 player = (class_310.method_1551()).field_1724;
/* 1109 */       player.method_7353((class_2561)class_2561.method_43470("Copied summon command to clipboard (" + command.length() + " characters)").method_27692(class_124.field_1054), false);
/* 1110 */       player.method_7353((class_2561)class_2561.method_43470("You can use Ctrl+V to paste the entity").method_27692(class_124.field_1054), false);
/* 1111 */       return true;
/*      */     } 
/* 1113 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public static void tryCopyInterpolateToClipboard() {
/* 1118 */     if (activeEntity != null) {
/* 1119 */       String command = DisplayEntityHelper.getInterpolateCommandForDisplay(activeEntity);
/*      */       
/* 1121 */       (class_310.method_1551()).field_1774.method_1455(command);
/*      */       
/* 1123 */       class_746 player = (class_310.method_1551()).field_1724;
/* 1124 */       player.method_7353((class_2561)class_2561.method_43470("Copied interpolate command to clipboard (" + command.length() + " characters)").method_27692(class_124.field_1054), false);
/*      */     } 
/*      */   }
/*      */   
/*      */   @NotNull
/*      */   private static UserAction.ActionResult handleRightClick() {
/* 1130 */     if (hoveredGizmoPart) {
/*      */       
/* 1132 */       if (activeEntity != null) {
/* 1133 */         Gizmo gizmo = gizmos.get(activeEntity);
/* 1134 */         if (gizmo != null && gizmo.isHovered()) {
/* 1135 */           class_310.method_1551().method_1507((class_437)new EditDisplayEntityScreen(activeEntity.method_5667()));
/* 1136 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*      */       } 
/*      */       
/* 1140 */       for (Map.Entry<class_8113, Gizmo> entry : gizmos.entrySet()) {
/* 1141 */         if (((Gizmo)entry.getValue()).isHovered()) {
/* 1142 */           if (activeEntity != null) {
/* 1143 */             Gizmo gizmo = gizmos.get(activeEntity);
/* 1144 */             if (gizmo != null) gizmo.enableAxes = false;
/*      */             
/* 1146 */             activeEntity = null;
/* 1147 */             movementDirty = false;
/* 1148 */             undoStates.clear();
/* 1149 */             redoStates.clear();
/*      */           } 
/*      */           
/* 1152 */           ((Gizmo)entry.getValue()).enableAxes = true;
/*      */ 
/*      */           
/* 1155 */           activeEntity = entry.getKey();
/*      */           
/* 1157 */           Map<UUID, Matrix4fc> transforms = new HashMap<>();
/* 1158 */           putTransformRecursive(activeEntity, transforms);
/*      */           
/* 1160 */           movementDirty = false;
/* 1161 */           undoStates.clear();
/* 1162 */           redoStates.clear();
/* 1163 */           undoStates.add(new UndoState(activeEntity.method_19538(), transforms));
/*      */           
/* 1165 */           class_310.method_1551().method_1507((class_437)new EditDisplayEntityScreen(activeEntity.method_5667()));
/* 1166 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1171 */     if (activeEntity != null) {
/* 1172 */       class_239 hitResult = (class_310.method_1551()).field_1765;
/*      */       
/* 1174 */       if (hitResult instanceof class_3965) { class_3965 blockHitResult = (class_3965)hitResult; if (hitResult.method_17783() == class_239.class_240.field_1332) {
/* 1175 */           class_2338 position = blockHitResult.method_17777().method_10093(blockHitResult.method_17780());
/*      */           
/* 1177 */           applyTeleport(activeEntity, class_243.method_24953((class_2382)position));
/*      */         }  }
/*      */       
/* 1180 */       return UserAction.ActionResult.USED_STOP;
/*      */     } 
/*      */     
/* 1183 */     return UserAction.ActionResult.NOT_HANDLED;
/*      */   }
/*      */ 
/*      */   
/*      */   private static UserAction.ActionResult handleMiddleClick() {
/* 1188 */     if (activeEntity != null) {
/* 1189 */       Gizmo gizmo = gizmos.get(activeEntity);
/* 1190 */       if (gizmo != null && 
/* 1191 */         gizmo.isCenterHovered()) {
/* 1192 */         handleMiddleClick(activeEntity);
/* 1193 */         disableActive();
/* 1194 */         return UserAction.ActionResult.USED_STOP;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1199 */     for (Map.Entry<class_8113, Gizmo> entry : gizmos.entrySet()) {
/* 1200 */       if (((Gizmo)entry.getValue()).isCenterHovered()) {
/* 1201 */         handleMiddleClick(entry.getKey());
/* 1202 */         return UserAction.ActionResult.USED_STOP;
/*      */       } 
/*      */     } 
/*      */     
/* 1206 */     return UserAction.ActionResult.NOT_HANDLED;
/*      */   }
/*      */   private static void handleMiddleClick(class_8113 display) {
/*      */     class_1799 placerItemStack;
/* 1210 */     class_746 player = (class_310.method_1551()).field_1724;
/* 1211 */     if (player == null) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1216 */     class_2487 displayNbt = DisplayEntityHelper.getDisplayEntityTagWithId(display);
/*      */ 
/*      */ 
/*      */     
/* 1220 */     if (display instanceof class_8113.class_8122) { class_8113.class_8122 itemDisplay = (class_8113.class_8122)display;
/* 1221 */       placerItemStack = ((class_1799)itemDisplay.method_5841().method_12789(class_8113.class_8122.field_42423)).method_7972(); }
/* 1222 */     else if (display instanceof class_8113.class_8115) { class_8113.class_8115 blockDisplay = (class_8113.class_8115)display;
/* 1223 */       class_2680 blockState = (class_2680)blockDisplay.method_5841().method_12789(class_8113.class_8115.field_42416);
/* 1224 */       CustomBlockState customBlockState = ServerCustomBlocks.getCustomStateFor(blockState);
/* 1225 */       if (customBlockState != null) {
/* 1226 */         placerItemStack = customBlockState.getCustomBlock().axiom$asItemStack();
/*      */       } else {
/* 1228 */         placerItemStack = new class_1799((class_1935)blockState.method_26204().method_8389());
/*      */       }  }
/* 1230 */     else if (display instanceof class_8113.class_8123)
/* 1231 */     { placerItemStack = new class_1799((class_1935)class_1802.field_8788); }
/*      */     else
/* 1233 */     { placerItemStack = new class_1799((class_1935)class_1802.field_8694); }
/*      */     
/* 1235 */     if (placerItemStack.method_7960()) {
/* 1236 */       placerItemStack = new class_1799((class_1935)class_1802.field_8694);
/*      */     }
/* 1238 */     ItemStackDataHelper.setEntityPlacer(placerItemStack, displayNbt);
/* 1239 */     ItemStackDataHelper.setName(placerItemStack, (class_2561)display.method_5477().method_27661().method_27692(class_124.field_1054));
/* 1240 */     ItemStackDataHelper.setLore(placerItemStack, List.of(
/* 1241 */           class_2561.method_43470("Right Click to place with rotation (90° snapping)").method_10862(class_2583.field_24360.method_10978(Boolean.valueOf(false)).method_27706(class_124.field_1080)), 
/* 1242 */           class_2561.method_43470("Sneak+Right Click to place with rotation (1° snapping)").method_10862(class_2583.field_24360.method_10978(Boolean.valueOf(false)).method_27706(class_124.field_1080))));
/*      */ 
/*      */ 
/*      */     
/* 1246 */     class_1661 inventory = player.method_31548();
/* 1247 */     inventory.method_65126(placerItemStack);
/* 1248 */     (class_310.method_1551()).field_1761.method_2909(player.method_5998(class_1268.field_5808), 36 + inventory.field_7545);
/*      */   }
/*      */   
/*      */   @NotNull
/*      */   private static UserAction.ActionResult handleLeftClick() {
/* 1253 */     boolean ret = false;
/*      */ 
/*      */     
/* 1256 */     if (activeEntity != null) {
/* 1257 */       Gizmo gizmo = gizmos.get(activeEntity);
/* 1258 */       if (gizmo != null) {
/* 1259 */         if (gizmo.leftClick()) {
/* 1260 */           return UserAction.ActionResult.USED_STOP;
/*      */         }
/* 1262 */         gizmo.enableAxes = false;
/* 1263 */         ret = true;
/*      */       } 
/*      */ 
/*      */       
/* 1267 */       activeEntity = null;
/* 1268 */       movementDirty = false;
/* 1269 */       undoStates.clear();
/* 1270 */       redoStates.clear();
/*      */     } 
/*      */     
/* 1273 */     for (Map.Entry<class_8113, Gizmo> entry : gizmos.entrySet()) {
/* 1274 */       if (((Gizmo)entry.getValue()).leftClick()) {
/*      */         
/* 1276 */         activeEntity = entry.getKey();
/*      */         
/* 1278 */         Map<UUID, Matrix4fc> transforms = new HashMap<>();
/* 1279 */         putTransformRecursive(activeEntity, transforms);
/*      */         
/* 1281 */         movementDirty = false;
/* 1282 */         undoStates.clear();
/* 1283 */         redoStates.clear();
/* 1284 */         undoStates.add(new UndoState(activeEntity.method_19538(), transforms));
/*      */         
/* 1286 */         return UserAction.ActionResult.USED_STOP;
/*      */       } 
/*      */     } 
/*      */     
/* 1290 */     if (ret) {
/* 1291 */       return UserAction.ActionResult.USED_STOP;
/*      */     }
/* 1293 */     return UserAction.ActionResult.NOT_HANDLED;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void trySelectDisplayEntity(class_8113 display) {
/* 1299 */     disableActive();
/*      */     
/* 1301 */     Gizmo gizmo = gizmos.get(display);
/* 1302 */     if (gizmo != null) {
/* 1303 */       gizmo.enableAxes = true;
/*      */       
/* 1305 */       activeEntity = display;
/*      */       
/* 1307 */       Map<UUID, Matrix4fc> transforms = new HashMap<>();
/* 1308 */       putTransformRecursive(activeEntity, transforms);
/*      */       
/* 1310 */       movementDirty = false;
/* 1311 */       undoStates.clear();
/* 1312 */       redoStates.clear();
/* 1313 */       undoStates.add(new UndoState(activeEntity.method_19538(), transforms));
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void putTransformRecursive(class_8113 display, Map<UUID, Matrix4fc> transforms) {
/* 1318 */     Vector3f vector3f = (Vector3f)display.method_5841().method_12789(class_8113.field_42401);
/* 1319 */     Quaternionf quaternionf = (Quaternionf)display.method_5841().method_12789(class_8113.field_42403);
/* 1320 */     Vector3f vector3f2 = (Vector3f)display.method_5841().method_12789(class_8113.field_42402);
/* 1321 */     Quaternionf quaternionf2 = (Quaternionf)display.method_5841().method_12789(class_8113.field_42367);
/* 1322 */     Matrix4f matrix4f = (new class_4590(vector3f, quaternionf, vector3f2, quaternionf2)).method_22936();
/*      */     
/* 1324 */     transforms.put(display.method_5667(), matrix4f);
/*      */     
/* 1326 */     for (class_1297 passenger : display.method_5685()) {
/* 1327 */       if (passenger instanceof class_8113) { class_8113 displayPassenger = (class_8113)passenger;
/* 1328 */         putTransformRecursive(displayPassenger, transforms); }
/*      */     
/*      */     } 
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\displayentity\DisplayEntityManipulator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */