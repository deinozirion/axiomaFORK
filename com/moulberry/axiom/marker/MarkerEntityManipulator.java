/*     */ package com.moulberry.axiom.marker;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.gizmo.Gizmo;
/*     */ import com.moulberry.axiom.hooks.ScreenRenderHook;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundMarkerData;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundManipulateEntity;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundMarkerNbtRequest;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSpawnEntity;
/*     */ import com.moulberry.axiom.render.Shapes;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.ProjectedText;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2519;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_327;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4588;
/*     */ import net.minecraft.class_5625;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_746;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ 
/*     */ public class MarkerEntityManipulator {
/*  49 */   private static final Map<UUID, Gizmo> gizmos = new HashMap<>();
/*  50 */   private static final Map<UUID, MarkerData> markerDataMap = new HashMap<>();
/*     */   
/*  52 */   private static final Map<UUID, class_243> pendingTeleports = new HashMap<>();
/*     */   
/*  54 */   private static MarkerData activeEntity = null;
/*     */   
/*     */   private static boolean hoveredGizmoPart = false;
/*     */   
/*  58 */   private static final List<class_243> undoStates = new ArrayList<>();
/*  59 */   private static final List<class_243> redoStates = new ArrayList<>();
/*     */   
/*     */   private static boolean movementDirty = false;
/*  62 */   private static int teleportTicks = 0;
/*     */   
/*     */   private static boolean copyMarkerEntity = false;
/*     */   
/*     */   public static void tick() {
/*  67 */     if (teleportTicks > 0) teleportTicks--;
/*     */     
/*  69 */     class_746 player = (class_310.method_1551()).field_1724;
/*  70 */     class_638 level = (class_310.method_1551()).field_1687;
/*     */     
/*  72 */     if (player == null || level == null || !AxiomClient.isAxiomActive() || !Axiom.configuration.entityManipulation.showMarkerEntities) {
/*  73 */       if (activeEntity != null) {
/*  74 */         Gizmo gizmo = gizmos.get(activeEntity.uuid());
/*  75 */         if (gizmo != null) {
/*  76 */           gizmo.enableAxes = false;
/*  77 */           gizmo.moveToVec(activeEntity.position());
/*     */         } 
/*     */         
/*  80 */         teleportTicks = 0;
/*  81 */         activeEntity = null;
/*  82 */         movementDirty = false;
/*  83 */         undoStates.clear();
/*  84 */         redoStates.clear();
/*     */       } 
/*     */       
/*  87 */       pendingTeleports.clear();
/*     */       
/*     */       return;
/*     */     } 
/*  91 */     if (!pendingTeleports.isEmpty()) {
/*  92 */       List<AxiomServerboundManipulateEntity.ManipulateEntry> entries = new ArrayList<>();
/*     */       
/*  94 */       for (Map.Entry<UUID, class_243> entry : pendingTeleports.entrySet()) {
/*  95 */         MarkerData markerData = markerDataMap.get(entry.getKey());
/*     */         
/*  97 */         class_2487 mergeData = new class_2487();
/*     */         
/*  99 */         class_243 delta = ((class_243)entry.getValue()).method_1020(markerData.position());
/* 100 */         if (delta.equals(class_243.field_1353)) {
/*     */           continue;
/*     */         }
/*     */         
/* 104 */         class_2487 merge = null;
/* 105 */         if (!mergeData.method_33133()) {
/* 106 */           merge = new class_2487();
/* 107 */           merge.method_10566("data", (class_2520)mergeData);
/*     */         } 
/*     */         
/* 110 */         entries.add(new AxiomServerboundManipulateEntity.ManipulateEntry(entry.getKey(), entry.getValue(), merge));
/*     */       } 
/*     */       
/* 113 */       (new AxiomServerboundManipulateEntity(entries)).send();
/*     */     } 
/*     */     
/* 116 */     pendingTeleports.clear();
/*     */   }
/*     */   
/*     */   public static void render(class_4184 camera, long time, class_4587 poseStack, Matrix4f projection) {
/* 120 */     hoveredGizmoPart = false;
/*     */     
/* 122 */     if (!Axiom.configuration.entityManipulation.showMarkerEntities)
/*     */       return; 
/* 124 */     boolean inEditor = EditorUI.isActive();
/*     */     
/* 126 */     class_243 lookDirection = inEditor ? null : Tool.getLookDirection();
/*     */     
/* 128 */     boolean isLeftDown = (!inEditor && (Axiom.configuration.entityManipulation.swapLeftRightClick ? Tool.isMouseDown(1) : Tool.isMouseDown(0)));
/* 129 */     long window = class_310.method_1551().method_22683().method_4490();
/*     */     
/* 131 */     boolean isCtrlDown = (!inEditor && (class_310.field_1703 ? (GLFW.glfwGetKey(window, 343) != 0 || GLFW.glfwGetKey(window, 347) != 0) : (GLFW.glfwGetKey(window, 341) != 0 || GLFW.glfwGetKey(window, 345) != 0)));
/*     */     
/* 133 */     int rangeSq = Axiom.configuration.entityManipulation.markerEntityRange * Axiom.configuration.entityManipulation.markerEntityRange;
/*     */     
/* 135 */     for (Map.Entry<UUID, Gizmo> entry : gizmos.entrySet()) {
/* 136 */       UUID uuid = entry.getKey();
/* 137 */       Gizmo gizmo = entry.getValue();
/*     */       
/* 139 */       class_243 before = gizmo.getTargetVec();
/*     */       
/* 141 */       boolean isActiveEntity = (activeEntity != null && uuid.equals(activeEntity.uuid()));
/* 142 */       if (before.method_1025(camera.method_19326()) > rangeSq && !isActiveEntity) {
/*     */         continue;
/*     */       }
/*     */       
/* 146 */       if (gizmo.enableAxes) {
/* 147 */         gizmo.setAxisDirections(((camera.method_19326()).field_1352 > (gizmo.getTargetVec()).field_1352), 
/* 148 */             ((camera.method_19326()).field_1351 > (gizmo.getTargetVec()).field_1351), 
/* 149 */             ((camera.method_19326()).field_1350 > (gizmo.getTargetVec()).field_1350));
/*     */       }
/*     */       
/* 152 */       gizmo.update(time, lookDirection, isLeftDown, isCtrlDown, true);
/*     */       
/* 154 */       class_243 position = gizmo.getTargetVec();
/*     */       
/* 156 */       if (!(class_310.method_1551()).field_1690.field_1842) {
/* 157 */         if (!inEditor) {
/* 158 */           gizmo.render(poseStack, camera, isCtrlDown);
/*     */         }
/*     */         
/* 161 */         class_327 font = (class_310.method_1551()).field_1772;
/*     */         
/* 163 */         MarkerData markerData = markerDataMap.get(uuid);
/*     */         
/* 165 */         if (!gizmo.isGrabbed()) {
/* 166 */           poseStack.method_22903();
/* 167 */           poseStack.method_22904(position.field_1352 - (camera.method_19326()).field_1352, position.field_1351 - (camera.method_19326()).field_1351, position.field_1350 - (camera.method_19326()).field_1350);
/*     */           
/* 169 */           ProjectedText.setupProjectedText();
/* 170 */           ProjectedText.renderProjectedText((markerData.name() == null) ? "Unnamed Marker" : markerData.name(), poseStack, projection, 0.0F, 0.15F, 0.0F);
/* 171 */           ProjectedText.finishProjectedText();
/*     */           
/* 173 */           poseStack.method_22909();
/*     */         } 
/* 175 */         if ((isActiveEntity || activeEntity == null) && markerData.minRegion() != null && markerData.maxRegion() != null) {
/* 176 */           class_243 minRegion = markerData.minRegion();
/* 177 */           class_243 maxRegion = markerData.maxRegion();
/*     */           
/* 179 */           boolean renderCustomLine = (markerData.lineArgb() != 0);
/* 180 */           boolean renderCustomFace = (markerData.faceArgb() != 0);
/*     */           
/* 182 */           if (!renderCustomLine) {
/* 183 */             EffectRenderer.renderBoundingBox(camera, time, poseStack, minRegion, maxRegion, 4);
/*     */           }
/*     */           
/* 186 */           if (renderCustomLine || renderCustomFace) {
/* 187 */             float minX = (float)Math.min(minRegion.method_10216(), maxRegion.method_10216()) - 1.0E-4F;
/* 188 */             float minY = (float)Math.min(minRegion.method_10214(), maxRegion.method_10214()) - 1.0E-4F;
/* 189 */             float minZ = (float)Math.min(minRegion.method_10215(), maxRegion.method_10215()) - 1.0E-4F;
/* 190 */             float maxX = (float)Math.max(minRegion.method_10216(), maxRegion.method_10216()) + 1.0E-4F;
/* 191 */             float maxY = (float)Math.max(minRegion.method_10214(), maxRegion.method_10214()) + 1.0E-4F;
/* 192 */             float maxZ = (float)Math.max(minRegion.method_10215(), maxRegion.method_10215()) + 1.0E-4F;
/*     */             
/* 194 */             float thickness = (markerData.lineThickness() < 1.0F) ? 2.0F : markerData.lineThickness();
/*     */ 
/*     */             
/* 197 */             AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/* 198 */             RenderSystem.lineWidth(thickness);
/*     */             
/* 200 */             poseStack.method_22903();
/* 201 */             poseStack.method_22904(minX - (camera.method_19326()).field_1352, minY - (camera.method_19326()).field_1351, minZ - (camera.method_19326()).field_1350);
/* 202 */             RenderHelper.tryApplyModelViewMatrix();
/*     */             
/* 204 */             VertexConsumerProvider provider = VertexConsumerProvider.shared();
/*     */             
/* 206 */             if (renderCustomLine) {
/* 207 */               int argb = markerData.lineArgb();
/* 208 */               float alpha = (argb >> 24 & 0xFF) / 255.0F;
/* 209 */               float red = (argb >> 16 & 0xFF) / 255.0F;
/* 210 */               float green = (argb >> 8 & 0xFF) / 255.0F;
/* 211 */               float blue = (argb & 0xFF) / 255.0F;
/*     */               
/* 213 */               if (alpha < 0.1D) alpha = 1.0F;
/*     */               
/* 215 */               class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 216 */               Shapes.lineBox(poseStack, (class_4588)bufferBuilder, 0.0F, 0.0F, 0.0F, maxX - minX, maxY - minY, maxZ - minZ, red, green, blue, alpha, red, green, blue);
/*     */ 
/*     */               
/* 219 */               AxiomRenderPipelines.LINES_WITH_CUSTOM_WIDTH.render(provider.build());
/*     */             } 
/*     */             
/* 222 */             if (renderCustomFace) {
/* 223 */               int faceArgb = markerData.faceArgb();
/* 224 */               if ((faceArgb >> 24 & 0xFF) == 0) {
/* 225 */                 faceArgb |= 0x40000000;
/*     */               }
/*     */               
/* 228 */               Shapes.shadedBox(provider, poseStack.method_23760().method_23761(), maxX - minX, maxY - minY, maxZ - minZ, faceArgb);
/*     */               
/* 230 */               AxiomRenderPipelines.POSITION_COLOR.render(provider.build());
/*     */             } 
/*     */             
/* 233 */             poseStack.method_22909();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 238 */       if (gizmo.isHovered()) {
/* 239 */         hoveredGizmoPart = true;
/*     */       }
/*     */       
/* 242 */       if (!isActiveEntity)
/*     */         continue; 
/* 244 */       if (gizmo.isGrabbed()) {
/* 245 */         movementDirty = true;
/*     */       } else {
/* 247 */         if (movementDirty) {
/* 248 */           movementDirty = false;
/* 249 */           teleportTicks = 10;
/* 250 */           applyTeleport(uuid, position);
/* 251 */           addTranslationUndoState(position);
/*     */         } 
/* 253 */         if (teleportTicks == 0) {
/* 254 */           gizmo.moveToVec(activeEntity.position());
/*     */         }
/*     */       } 
/*     */       
/* 258 */       if (!position.equals(before)) {
/* 259 */         String paddedPositionX = String.format("%.4f", new Object[] { Double.valueOf(position.field_1352) });
/* 260 */         String paddedPositionY = String.format("%.4f", new Object[] { Double.valueOf(position.field_1351) });
/* 261 */         String paddedPositionZ = String.format("%.4f", new Object[] { Double.valueOf(position.field_1350) });
/*     */         
/* 263 */         ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Position: ").method_27692(class_124.field_1054)
/* 264 */             .method_10852((class_2561)class_2561.method_43470(paddedPositionX + " ").method_27692(class_124.field_1061))
/* 265 */             .method_10852((class_2561)class_2561.method_43470(paddedPositionY + " ").method_27692(class_124.field_1060))
/* 266 */             .method_10852((class_2561)class_2561.method_43470(paddedPositionZ).method_27692(class_124.field_1075)));
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void clear() {
/* 272 */     teleportTicks = 0;
/* 273 */     activeEntity = null;
/* 274 */     movementDirty = false;
/* 275 */     gizmos.clear();
/* 276 */     markerDataMap.clear();
/* 277 */     undoStates.clear();
/* 278 */     redoStates.clear();
/* 279 */     pendingTeleports.clear();
/*     */   }
/*     */   
/*     */   public static void update(AxiomClientboundMarkerData markerData) {
/* 283 */     for (MarkerData entry : markerData.entries) {
/* 284 */       if (activeEntity != null && entry.uuid().equals(activeEntity.uuid())) {
/* 285 */         activeEntity = entry;
/*     */       }
/* 287 */       markerDataMap.put(entry.uuid(), entry);
/*     */       
/* 289 */       Gizmo gizmo = gizmos.get(entry.uuid());
/* 290 */       if (gizmo == null) {
/* 291 */         gizmo = new Gizmo(entry.position());
/* 292 */         gizmo.enableAxes = false;
/* 293 */         gizmo.minVisualScale = 2.0F;
/* 294 */         gizmo.translationSnapping = 16;
/* 295 */         gizmo.centerColour = 16576167;
/* 296 */         gizmos.put(entry.uuid(), gizmo); continue;
/* 297 */       }  if (entry != activeEntity || teleportTicks == 0) {
/* 298 */         gizmo.moveToVec(entry.position());
/*     */       }
/*     */     } 
/* 301 */     if (activeEntity != null && markerData.removedMarkers.contains(activeEntity.uuid())) {
/* 302 */       disableActive();
/*     */     }
/* 304 */     gizmos.keySet().removeAll(markerData.removedMarkers);
/* 305 */     markerDataMap.keySet().removeAll(markerData.removedMarkers);
/*     */   }
/*     */   
/*     */   private static void addTranslationUndoState(class_243 position) {
/* 309 */     class_243 first = undoStates.get(undoStates.size() - 1);
/* 310 */     if (first.equals(position))
/*     */       return; 
/* 312 */     if (undoStates.size() >= 2) {
/* 313 */       class_243 second = undoStates.get(undoStates.size() - 2);
/*     */       
/* 315 */       boolean merge = false;
/*     */       
/* 317 */       if (first.field_1352 == position.field_1352 && first.field_1351 == position.field_1351 && second.field_1352 == position.field_1352 && second.field_1351 == position.field_1351) {
/*     */         
/* 319 */         merge = (Math.abs(first.field_1350 - position.field_1350) < 1.0D && Math.abs(second.field_1350 - position.field_1350) < 1.0D);
/* 320 */       } else if (first.field_1352 == position.field_1352 && first.field_1350 == position.field_1350 && second.field_1352 == position.field_1352 && second.field_1350 == position.field_1350) {
/*     */         
/* 322 */         merge = (Math.abs(first.field_1351 - position.field_1351) < 1.0D && Math.abs(second.field_1351 - position.field_1351) < 1.0D);
/* 323 */       } else if (first.field_1351 == position.field_1351 && first.field_1350 == position.field_1350 && second.field_1351 == position.field_1351 && second.field_1350 == position.field_1350) {
/*     */         
/* 325 */         merge = (Math.abs(first.field_1352 - position.field_1352) < 1.0D && Math.abs(second.field_1352 - position.field_1352) < 1.0D);
/*     */       } 
/*     */       
/* 328 */       if (merge) {
/* 329 */         undoStates.set(undoStates.size() - 1, position);
/* 330 */         redoStates.clear();
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 335 */     undoStates.add(position);
/* 336 */     if (undoStates.size() > 256) undoStates.remove(0); 
/* 337 */     redoStates.clear();
/*     */   }
/*     */   
/*     */   public static void disableActive() {
/* 341 */     if (activeEntity != null) {
/* 342 */       Gizmo gizmo = gizmos.get(activeEntity.uuid());
/* 343 */       if (gizmo != null) {
/* 344 */         gizmo.enableAxes = false;
/* 345 */         gizmo.moveToVec(activeEntity.position());
/*     */       } 
/* 347 */       teleportTicks = 0;
/* 348 */       activeEntity = null;
/* 349 */       movementDirty = false;
/* 350 */       undoStates.clear();
/* 351 */       redoStates.clear();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void deleteActive() {
/* 356 */     if (activeEntity != null) {
/* 357 */       (new AxiomServerboundDeleteEntity(List.of(activeEntity.uuid()))).send();
/*     */     }
/* 359 */     disableActive();
/*     */   }
/*     */   @Nullable
/*     */   public static MarkerData getActiveMarkerData() {
/* 363 */     return activeEntity;
/*     */   }
/*     */   
/*     */   public static boolean hasActiveGizmo() {
/* 367 */     return (activeEntity != null);
/*     */   }
/*     */   
/*     */   public static boolean hoveredGizmoPart() {
/* 371 */     return hoveredGizmoPart;
/*     */   }
/*     */   
/*     */   public static boolean canUndo() {
/* 375 */     return (undoStates.size() >= 2);
/*     */   }
/*     */   
/*     */   public static boolean canRedo() {
/* 379 */     return (redoStates.size() >= 1);
/*     */   }
/*     */   
/*     */   private static void applyTeleport(UUID uuid, class_243 position) {
/* 383 */     Gizmo gizmo = gizmos.get(uuid);
/* 384 */     if (gizmo != null) {
/* 385 */       gizmo.moveToVec(position);
/*     */     }
/*     */     
/* 388 */     pendingTeleports.put(uuid, position);
/*     */   }
/*     */   
/*     */   public static void spawnNewMarkerRegion(class_2338 first, class_2338 second) {
/* 392 */     double minX = Math.min(first.method_10263(), second.method_10263());
/* 393 */     double minY = Math.min(first.method_10264(), second.method_10264());
/* 394 */     double minZ = Math.min(first.method_10260(), second.method_10260());
/* 395 */     double maxX = (Math.max(first.method_10263(), second.method_10263()) + 1);
/* 396 */     double maxY = (Math.max(first.method_10264(), second.method_10264()) + 1);
/* 397 */     double maxZ = (Math.max(first.method_10260(), second.method_10260()) + 1);
/*     */     
/* 399 */     class_243 center = new class_243((minX + maxX) / 2.0D, (minY + maxY) / 2.0D, (minZ + maxZ) / 2.0D);
/*     */     
/* 401 */     class_2499 min = new class_2499();
/* 402 */     min.add(class_2519.method_23256("~" + minX - center.field_1352));
/* 403 */     min.add(class_2519.method_23256("~" + minY - center.field_1351));
/* 404 */     min.add(class_2519.method_23256("~" + minZ - center.field_1350));
/*     */     
/* 406 */     class_2499 max = new class_2499();
/* 407 */     max.add(class_2519.method_23256("~" + maxX - center.field_1352));
/* 408 */     max.add(class_2519.method_23256("~" + maxY - center.field_1351));
/* 409 */     max.add(class_2519.method_23256("~" + maxZ - center.field_1350));
/*     */     
/* 411 */     class_2487 data = new class_2487();
/* 412 */     data.method_10566("min", (class_2520)min);
/* 413 */     data.method_10566("max", (class_2520)max);
/*     */     
/* 415 */     class_2487 tag = new class_2487();
/* 416 */     tag.method_10582("id", "minecraft:marker");
/* 417 */     tag.method_10566("data", (class_2520)data);
/*     */     
/* 419 */     (new AxiomServerboundSpawnEntity(List.of(new AxiomServerboundSpawnEntity.SpawnEntry(
/* 420 */             UUID.randomUUID(), center, 0.0F, 0.0F, null, tag))))
/* 421 */       .send();
/*     */   }
/*     */   
/*     */   public static List<String> getKeyHints() {
/* 425 */     List<String> keyHints = new ArrayList<>();
/*     */     
/* 427 */     keyHints.add("RMB - Edit/Move");
/*     */     
/* 429 */     keyHints.add("Scroll - Nudge");
/*     */     
/* 431 */     Gizmo gizmo = gizmos.get(activeEntity.uuid());
/* 432 */     if (gizmo != null && gizmo.isGrabbed()) {
/* 433 */       keyHints.add("Hold Ctrl - Inc Snapping");
/* 434 */       keyHints.add("Hold Shift - No Snapping");
/*     */     } 
/* 436 */     keyHints.add(Keybinds.COPY_INGAME.shortKeyIdentifier() + " - Copy");
/* 437 */     keyHints.add("Delete - Remove");
/*     */     
/* 439 */     boolean canUndo = canUndo();
/* 440 */     boolean canRedo = canRedo();
/*     */     
/* 442 */     if (canUndo && canRedo) {
/* 443 */       keyHints.add("Ctrl+Z/Y - Undo/Redo");
/* 444 */     } else if (canUndo) {
/* 445 */       keyHints.add("Ctrl+Z - Undo");
/* 446 */     } else if (canRedo) {
/* 447 */       keyHints.add("Ctrl+Y - Redo");
/*     */     } 
/*     */     
/* 450 */     return keyHints;
/*     */   }
/*     */   
/*     */   public static UserAction.ActionResult callAction(UserAction userAction, Object object) {
/* 454 */     if (EditorUI.isActive() || !AxiomClient.isAxiomActive() || !Axiom.configuration.entityManipulation.showMarkerEntities) {
/* 455 */       return UserAction.ActionResult.NOT_HANDLED;
/*     */     }
/* 457 */     switch (userAction) {
/*     */       case COPY:
/* 459 */         if (activeEntity != null) {
/* 460 */           copyMarkerEntity = true;
/* 461 */           (new AxiomServerboundMarkerNbtRequest(activeEntity.uuid(), AxiomServerboundMarkerNbtRequest.REASON_COPY)).send();
/* 462 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/* 464 */         return UserAction.ActionResult.NOT_HANDLED;
/*     */ 
/*     */       
/*     */       case UNDO:
/* 468 */         if (activeEntity != null) {
/* 469 */           Gizmo gizmo = gizmos.get(activeEntity.uuid());
/* 470 */           if (gizmo != null && gizmo.isGrabbed()) return UserAction.ActionResult.USED_STOP;
/*     */           
/* 472 */           if (undoStates.size() >= 2) {
/* 473 */             class_243 current = undoStates.remove(undoStates.size() - 1);
/* 474 */             redoStates.add(current);
/*     */             
/* 476 */             class_243 head = undoStates.get(undoStates.size() - 1);
/* 477 */             applyTeleport(activeEntity.uuid(), head);
/* 478 */             teleportTicks = 10;
/*     */           } 
/* 480 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/* 482 */         return UserAction.ActionResult.NOT_HANDLED;
/*     */ 
/*     */       
/*     */       case REDO:
/* 486 */         if (activeEntity != null) {
/* 487 */           Gizmo gizmo = gizmos.get(activeEntity.uuid());
/* 488 */           if (gizmo != null && gizmo.isGrabbed()) return UserAction.ActionResult.USED_STOP;
/*     */           
/* 490 */           if (redoStates.size() >= 1) {
/* 491 */             class_243 head = redoStates.remove(redoStates.size() - 1);
/* 492 */             undoStates.add(head);
/*     */             
/* 494 */             applyTeleport(activeEntity.uuid(), head);
/* 495 */             teleportTicks = 10;
/*     */           } 
/* 497 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/* 499 */         return UserAction.ActionResult.NOT_HANDLED;
/*     */ 
/*     */       
/*     */       case SCROLL:
/* 503 */         if (activeEntity != null) {
/* 504 */           UserAction.ScrollAmount amount = (UserAction.ScrollAmount)object;
/*     */           
/* 506 */           Gizmo gizmo = gizmos.get(activeEntity.uuid());
/* 507 */           class_243 look = Tool.getLookDirection();
/* 508 */           if (gizmo != null && look != null) {
/* 509 */             long window = class_310.method_1551().method_22683().method_4490();
/*     */             
/* 511 */             boolean isCtrlDown = class_310.field_1703 ? ((GLFW.glfwGetKey(window, 343) != 0 || GLFW.glfwGetKey(window, 347) != 0)) : ((GLFW.glfwGetKey(window, 341) != 0 || GLFW.glfwGetKey(window, 345) != 0));
/*     */             
/* 513 */             gizmo.handleScroll(amount.scrollX(), amount.scrollY(), isCtrlDown, look);
/*     */ 
/*     */ 
/*     */             
/* 517 */             movementDirty = true;
/*     */             
/* 519 */             String paddedPositionX = String.format("%.4f", new Object[] { Double.valueOf((gizmo.getTargetVec()).field_1352) });
/* 520 */             String paddedPositionY = String.format("%.4f", new Object[] { Double.valueOf((gizmo.getTargetVec()).field_1351) });
/* 521 */             String paddedPositionZ = String.format("%.4f", new Object[] { Double.valueOf((gizmo.getTargetVec()).field_1350) });
/*     */             
/* 523 */             ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Position: ").method_27692(class_124.field_1054)
/* 524 */                 .method_10852((class_2561)class_2561.method_43470(paddedPositionX + " ").method_27692(class_124.field_1061))
/* 525 */                 .method_10852((class_2561)class_2561.method_43470(paddedPositionY + " ").method_27692(class_124.field_1060))
/* 526 */                 .method_10852((class_2561)class_2561.method_43470(paddedPositionZ).method_27692(class_124.field_1075)));
/*     */           } 
/*     */           
/* 529 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/* 531 */         return UserAction.ActionResult.NOT_HANDLED;
/*     */ 
/*     */       
/*     */       case LEFT_MOUSE:
/* 535 */         if (Axiom.configuration.entityManipulation.swapLeftRightClick) {
/* 536 */           return handleRightClick();
/*     */         }
/* 538 */         return handleLeftClick();
/*     */ 
/*     */       
/*     */       case RIGHT_MOUSE:
/* 542 */         if (Axiom.configuration.entityManipulation.swapLeftRightClick) {
/* 543 */           return handleLeftClick();
/*     */         }
/* 545 */         return handleRightClick();
/*     */     } 
/*     */ 
/*     */     
/* 549 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   private static UserAction.ActionResult handleRightClick() {
/* 556 */     if (hoveredGizmoPart) {
/*     */       
/* 558 */       if (activeEntity != null) {
/* 559 */         Gizmo gizmo = gizmos.get(activeEntity.uuid());
/* 560 */         if (gizmo != null && gizmo.isHovered()) {
/* 561 */           copyMarkerEntity = false;
/* 562 */           (new AxiomServerboundMarkerNbtRequest(activeEntity.uuid(), AxiomServerboundMarkerNbtRequest.REASON_RIGHT_CLICK)).send();
/* 563 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */       } 
/*     */       
/* 567 */       if ((class_310.method_1551()).field_1719 == null) return UserAction.ActionResult.NOT_HANDLED; 
/* 568 */       class_243 cameraPos = (class_310.method_1551()).field_1719.method_33571();
/*     */       
/* 570 */       int rangeSq = Axiom.configuration.entityManipulation.markerEntityRange * Axiom.configuration.entityManipulation.markerEntityRange;
/*     */       
/* 572 */       for (Map.Entry<UUID, Gizmo> entry : gizmos.entrySet()) {
/* 573 */         UUID uuid = entry.getKey();
/* 574 */         Gizmo gizmo = entry.getValue();
/*     */         
/* 576 */         class_243 before = gizmo.getTargetVec();
/*     */         
/* 578 */         boolean isActiveEntity = (activeEntity != null && uuid.equals(activeEntity.uuid()));
/* 579 */         if (before.method_1025(cameraPos) > rangeSq && !isActiveEntity) {
/*     */           continue;
/*     */         }
/*     */         
/* 583 */         if (gizmo.isHovered()) {
/* 584 */           if (activeEntity != null) {
/* 585 */             Gizmo activeGizmo = gizmos.get(activeEntity.uuid());
/* 586 */             if (activeGizmo != null) {
/* 587 */               activeGizmo.enableAxes = false;
/* 588 */               activeGizmo.moveToVec(activeEntity.position());
/*     */             } 
/*     */             
/* 591 */             teleportTicks = 0;
/* 592 */             activeEntity = null;
/* 593 */             movementDirty = false;
/* 594 */             undoStates.clear();
/* 595 */             redoStates.clear();
/*     */           } 
/*     */           
/* 598 */           gizmo.enableAxes = true;
/*     */ 
/*     */           
/* 601 */           activeEntity = markerDataMap.get(uuid);
/*     */           
/* 603 */           movementDirty = false;
/* 604 */           undoStates.clear();
/* 605 */           redoStates.clear();
/* 606 */           undoStates.add(activeEntity.position());
/*     */           
/* 608 */           copyMarkerEntity = false;
/* 609 */           (new AxiomServerboundMarkerNbtRequest(activeEntity.uuid(), AxiomServerboundMarkerNbtRequest.REASON_RIGHT_CLICK)).send();
/* 610 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 615 */     if (activeEntity != null) {
/* 616 */       class_239 hitResult = (class_310.method_1551()).field_1765;
/*     */       
/* 618 */       if (hitResult instanceof class_3965) { class_3965 blockHitResult = (class_3965)hitResult; if (hitResult.method_17783() == class_239.class_240.field_1332) {
/* 619 */           class_2338 position = blockHitResult.method_17777().method_10093(blockHitResult.method_17780());
/*     */           
/* 621 */           applyTeleport(activeEntity.uuid(), class_243.method_24953((class_2382)position));
/* 622 */           teleportTicks = 10;
/*     */         }  }
/*     */       
/* 625 */       return UserAction.ActionResult.USED_STOP;
/*     */     } 
/*     */     
/* 628 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */   
/*     */   public static void receivedNbtData(UUID uuid, class_2487 data) {
/* 632 */     if (activeEntity != null && activeEntity.uuid().equals(uuid)) {
/* 633 */       if (copyMarkerEntity) {
/* 634 */         class_2487 markerTag = new class_2487();
/* 635 */         markerTag.method_10566("data", (class_2520)data);
/* 636 */         String nbt = (new class_5625("", 0, new ArrayList())).method_32283((class_2520)markerTag);
/* 637 */         String command = "/summon marker ~ ~ ~ " + nbt;
/*     */         
/* 639 */         (class_310.method_1551()).field_1774.method_1455(command);
/*     */         
/* 641 */         class_746 player = (class_310.method_1551()).field_1724;
/* 642 */         player.method_7353((class_2561)class_2561.method_43470("Copied summon command to clipboard (" + command.length() + " characters)").method_27692(class_124.field_1054), false);
/* 643 */         player.method_7353((class_2561)class_2561.method_43470("You can use Ctrl+V to paste the entity").method_27692(class_124.field_1054), false);
/*     */       } else {
/* 645 */         class_310.method_1551().method_1507((class_437)new EditMarkerScreen(uuid, data));
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   private static UserAction.ActionResult handleLeftClick() {
/* 652 */     boolean ret = false;
/*     */ 
/*     */     
/* 655 */     if (activeEntity != null) {
/* 656 */       Gizmo gizmo = gizmos.get(activeEntity.uuid());
/* 657 */       if (gizmo != null) {
/* 658 */         if (gizmo.leftClick()) {
/* 659 */           return UserAction.ActionResult.USED_STOP;
/*     */         }
/* 661 */         gizmo.enableAxes = false;
/* 662 */         gizmo.moveToVec(activeEntity.position());
/* 663 */         ret = true;
/*     */       } 
/*     */ 
/*     */       
/* 667 */       teleportTicks = 0;
/* 668 */       activeEntity = null;
/* 669 */       movementDirty = false;
/* 670 */       undoStates.clear();
/* 671 */       redoStates.clear();
/*     */     } 
/*     */     
/* 674 */     if ((class_310.method_1551()).field_1719 == null) return UserAction.ActionResult.NOT_HANDLED; 
/* 675 */     class_243 cameraPos = (class_310.method_1551()).field_1719.method_33571();
/*     */     
/* 677 */     int rangeSq = Axiom.configuration.entityManipulation.markerEntityRange * Axiom.configuration.entityManipulation.markerEntityRange;
/*     */     
/* 679 */     for (Map.Entry<UUID, Gizmo> entry : gizmos.entrySet()) {
/* 680 */       UUID uuid = entry.getKey();
/* 681 */       Gizmo gizmo = entry.getValue();
/*     */       
/* 683 */       class_243 before = gizmo.getTargetVec();
/*     */       
/* 685 */       boolean isActiveEntity = (activeEntity != null && uuid.equals(activeEntity.uuid()));
/* 686 */       if (before.method_1025(cameraPos) > rangeSq && !isActiveEntity) {
/*     */         continue;
/*     */       }
/*     */       
/* 690 */       if (gizmo.leftClick()) {
/*     */         
/* 692 */         activeEntity = markerDataMap.get(uuid);
/*     */         
/* 694 */         movementDirty = false;
/* 695 */         undoStates.clear();
/* 696 */         redoStates.clear();
/* 697 */         undoStates.add(activeEntity.position());
/*     */         
/* 699 */         return UserAction.ActionResult.USED_STOP;
/*     */       } 
/*     */     } 
/*     */     
/* 703 */     if (ret) {
/* 704 */       return UserAction.ActionResult.USED_STOP;
/*     */     }
/* 706 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\marker\MarkerEntityManipulator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */