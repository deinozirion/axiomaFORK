/*     */ package com.moulberry.axiom.screen;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.moulberry.axiom.Dummy;
/*     */ import com.moulberry.axiom.VersionUtils;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.displayentity.DisplayEntityHelper;
/*     */ import com.moulberry.axiom.displayentity.DisplayEntityManipulator;
/*     */ import com.moulberry.axiom.displayentity.DisplayEntityObject;
/*     */ import com.moulberry.axiom.displayentity.GizmoMode;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundManipulateEntity;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSpawnEntity;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_238;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2509;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2583;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_339;
/*     */ import net.minecraft.class_342;
/*     */ import net.minecraft.class_357;
/*     */ import net.minecraft.class_364;
/*     */ import net.minecraft.class_4185;
/*     */ import net.minecraft.class_4590;
/*     */ import net.minecraft.class_5244;
/*     */ import net.minecraft.class_5676;
/*     */ import net.minecraft.class_8113;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Matrix4fc;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Quaternionfc;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector3fc;
/*     */ 
/*     */ public class EditDisplayEntityScreen extends class_437 {
/*  47 */   private static final class_2960 BACKGROUND = class_2960.method_60654("axiom:background");
/*     */   
/*     */   private int leftPos;
/*     */   
/*     */   private int topPos;
/*     */   private int menuWidth;
/*     */   private int menuHeight;
/*     */   private UUID editingEntityUuid;
/*     */   private boolean showGroupWithNearby = false;
/*  56 */   private float groupNearbyRange = 1.0F;
/*     */   
/*     */   private boolean editTransformationScreen = false;
/*     */   
/*     */   private Vector3f translation;
/*     */   private Quaternionf left;
/*     */   private Vector3f scale;
/*     */   private Quaternionf right;
/*     */   
/*     */   public EditDisplayEntityScreen(UUID editingEntityUuid) {
/*  66 */     super((class_2561)class_2561.method_43470("Display Entity"));
/*  67 */     this.editingEntityUuid = editingEntityUuid;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25421() {
/*  72 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_25426() {
/*  77 */     super.method_25426();
/*     */     
/*  79 */     method_37067();
/*     */     
/*  81 */     if (this.editTransformationScreen) {
/*  82 */       initEditTransformation();
/*     */     } else {
/*  84 */       initMain();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void initMain() {
/*  89 */     this.menuWidth = 320;
/*  90 */     this.menuHeight = 195;
/*  91 */     this.leftPos = (this.field_22789 - this.menuWidth) / 2;
/*  92 */     this.topPos = (this.field_22790 - this.menuHeight) / 2;
/*     */     
/*  94 */     int y = this.topPos + 17;
/*  95 */     int x = this.leftPos + 8;
/*     */     
/*  97 */     int itemWidth = 150;
/*     */     
/*  99 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Edit Properties..."), button -> {
/*     */             DisplayEntityObject input = DisplayEntityHelper.getObjectFromEntity(DisplayEntityManipulator.getActiveDisplayEntity());
/*     */ 
/*     */ 
/*     */             
/*     */             class_310.method_1551().method_1507(new CreateDisplayEntityScreen(input, (), true));
/* 105 */           }).method_46434(x, y, itemWidth, 20).method_46431());
/*     */     
/* 107 */     y += 24;
/*     */     
/* 109 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Edit Transformation..."), button -> {
/*     */             this.editTransformationScreen = true;
/*     */             method_25426();
/* 112 */           }).method_46434(x, y, itemWidth, 20).method_46431());
/*     */     
/* 114 */     y += 24;
/*     */     
/* 116 */     class_8113 currentDisplay = DisplayEntityManipulator.getActiveDisplayEntity();
/* 117 */     Vector3f currentTranslation = (Vector3f)currentDisplay.method_5841().method_12789(class_8113.field_42401);
/* 118 */     Quaternionf currentLeft = (Quaternionf)currentDisplay.method_5841().method_12789(class_8113.field_42403);
/* 119 */     Vector3f currentScale = (Vector3f)currentDisplay.method_5841().method_12789(class_8113.field_42402);
/* 120 */     Quaternionf currentRight = (Quaternionf)currentDisplay.method_5841().method_12789(class_8113.field_42367);
/*     */     
/* 122 */     class_339 resetTranslation = (class_339)method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Reset Translation"), button -> {
/*     */             if (closeSanityCheck()) {
/*     */               return;
/*     */             }
/*     */             
/*     */             class_8113 display = DisplayEntityManipulator.getActiveDisplayEntity();
/*     */             
/*     */             Quaternionf left = (Quaternionf)display.method_5841().method_12789(class_8113.field_42403);
/*     */             
/*     */             Vector3f scale = (Vector3f)display.method_5841().method_12789(class_8113.field_42402);
/*     */             Quaternionf right = (Quaternionf)display.method_5841().method_12789(class_8113.field_42367);
/*     */             Matrix4f matrix = new Matrix4f();
/*     */             matrix.rotate((Quaternionfc)left);
/*     */             matrix.scale((Vector3fc)scale);
/*     */             matrix.rotate((Quaternionfc)right);
/*     */             DisplayEntityHelper.applyTransformation(display, matrix);
/*     */             method_25426();
/* 139 */           }).method_46434(x, y, itemWidth, 20).method_46431());
/*     */     
/* 141 */     if (currentTranslation.x == 0.0F && currentTranslation.y == 0.0F && currentTranslation.z == 0.0F) {
/* 142 */       resetTranslation.field_22763 = false;
/*     */     }
/*     */     
/* 145 */     y += 24;
/*     */     
/* 147 */     class_339 resetRotation = (class_339)method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Reset Rotation"), button -> {
/*     */             if (closeSanityCheck()) {
/*     */               return;
/*     */             }
/*     */             
/*     */             class_8113 display = DisplayEntityManipulator.getActiveDisplayEntity();
/*     */             
/*     */             Vector3f translation = (Vector3f)display.method_5841().method_12789(class_8113.field_42401);
/*     */             
/*     */             Vector3f scale = (Vector3f)display.method_5841().method_12789(class_8113.field_42402);
/*     */             Matrix4f matrix = new Matrix4f();
/*     */             matrix.translate((Vector3fc)translation);
/*     */             matrix.scale((Vector3fc)scale);
/*     */             DisplayEntityHelper.applyTransformation(display, matrix);
/*     */             method_25426();
/* 162 */           }).method_46434(x, y, itemWidth, 20).method_46431());
/*     */     
/* 164 */     if (BrushShape.isQuaternionIdentity(currentLeft) && BrushShape.isQuaternionIdentity(currentRight)) {
/* 165 */       resetRotation.field_22763 = false;
/*     */     }
/*     */     
/* 168 */     y += 24;
/*     */     
/* 170 */     class_339 resetScale = (class_339)method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Reset Scale"), button -> {
/*     */             if (closeSanityCheck()) {
/*     */               return;
/*     */             }
/*     */             
/*     */             class_8113 display = DisplayEntityManipulator.getActiveDisplayEntity();
/*     */             
/*     */             Vector3f translation = (Vector3f)display.method_5841().method_12789(class_8113.field_42401);
/*     */             
/*     */             Quaternionf left = (Quaternionf)display.method_5841().method_12789(class_8113.field_42403);
/*     */             Quaternionf right = (Quaternionf)display.method_5841().method_12789(class_8113.field_42367);
/*     */             Matrix4f matrix = new Matrix4f();
/*     */             matrix.translate((Vector3fc)translation);
/*     */             matrix.rotate((Quaternionfc)left);
/*     */             matrix.rotate((Quaternionfc)right);
/*     */             DisplayEntityHelper.applyTransformation(display, matrix);
/*     */             method_25426();
/* 187 */           }).method_46434(x, y, itemWidth, 20).method_46431());
/*     */     
/* 189 */     if (Math.abs(currentScale.x - 1.0F) < 1.0E-5D && Math.abs(currentScale.y - 1.0F) < 1.0E-5D && Math.abs(currentScale.z - 1.0F) < 1.0E-5D) {
/* 190 */       resetScale.field_22763 = false;
/*     */     }
/*     */     
/* 193 */     y += 24;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 198 */     class_5676<?> gizmoModeButton = class_5676.method_32606(CreateDisplayEntityScreen::toComponent).method_32624((Object[])GizmoMode.values()).method_32619(DisplayEntityManipulator.gizmoMode).method_32617(x, y, itemWidth, 20, (class_2561)class_2561.method_43470("Gizmo Mode"), (button, value) -> DisplayEntityManipulator.gizmoMode = value);
/*     */ 
/*     */     
/* 201 */     method_37063((class_364)gizmoModeButton);
/*     */     
/* 203 */     x = this.leftPos + 8 + 160 - 6;
/* 204 */     y = this.topPos + 17;
/*     */     
/* 206 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Duplicate"), button -> {
/*     */             if (closeSanityCheck()) {
/*     */               return;
/*     */             }
/*     */             
/*     */             class_8113 display = DisplayEntityManipulator.getActiveDisplayEntity();
/*     */             
/*     */             (new AxiomServerboundSpawnEntity(List.of(new AxiomServerboundSpawnEntity.SpawnEntry(UUID.randomUUID(), display.method_19538(), display.method_36454(), display.method_36455(), display.method_5667(), null)))).send();
/*     */             class_310.method_1551().method_1507(null);
/* 215 */           }).method_46434(x, y, itemWidth, 20).method_46431());
/*     */     
/* 217 */     y += 24;
/*     */     
/* 219 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Grouping"), button -> {
/*     */             this.showGroupWithNearby = !this.showGroupWithNearby;
/*     */             method_25426();
/* 222 */           }).method_46434(x, y, itemWidth, 20).method_46431());
/*     */     
/* 224 */     if (this.showGroupWithNearby) {
/* 225 */       y += 20;
/*     */       
/* 227 */       method_37063((class_364)new class_357(x, y, itemWidth, 20, 
/* 228 */             (class_2561)class_2561.method_43470("Range: " + String.format("%.2f", new Object[] { Float.valueOf(this.groupNearbyRange) })), (this.groupNearbyRange / 16.0F))
/*     */           {
/*     */             protected void method_25346() {
/* 231 */               method_25355((class_2561)class_2561.method_43470("Range: " + String.format("%.2f", new Object[] { Float.valueOf(this.this$0.groupNearbyRange) })));
/*     */             }
/*     */ 
/*     */             
/*     */             protected void method_25344() {
/* 236 */               EditDisplayEntityScreen.this.groupNearbyRange = (float)this.field_22753 * 16.0F;
/*     */             }
/*     */           });
/*     */       
/* 240 */       y += 20;
/*     */       
/* 242 */       method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Group with nearby in range"), button -> {
/*     */               if (closeSanityCheck()) {
/*     */                 return;
/*     */               }
/*     */               
/*     */               class_8113 display = DisplayEntityManipulator.getActiveDisplayEntity();
/*     */               
/*     */               if (display.method_5765()) {
/*     */                 return;
/*     */               }
/*     */               
/*     */               List<AxiomServerboundManipulateEntity.ManipulateEntry> entries = new ArrayList<>();
/*     */               
/*     */               class_243 displayPos = display.method_19538();
/*     */               
/*     */               float range = this.groupNearbyRange + 0.01F;
/*     */               
/*     */               class_238 aabb = new class_238(displayPos.field_1352 - range, displayPos.field_1351 - range, displayPos.field_1350 - range, displayPos.field_1352 + range, displayPos.field_1351 + range, displayPos.field_1350 + range);
/*     */               
/*     */               List<UUID> passengers = new ArrayList<>();
/*     */               
/*     */               removeYawPitchDisplay(display, entries);
/*     */               
/*     */               for (class_8113 nearby : display.method_37908().method_18467(class_8113.class, aabb)) {
/*     */                 if (nearby.method_5765() || nearby == display) {
/*     */                   continue;
/*     */                 }
/*     */                 class_243 deltaToMain = nearby.method_19538().method_1020(displayPos);
/*     */                 offsetDisplayRecursive(nearby, deltaToMain, display.method_19538(), entries);
/*     */                 passengers.add(nearby.method_5667());
/*     */               } 
/*     */               entries.add(new AxiomServerboundManipulateEntity.ManipulateEntry(display.method_5667(), AxiomServerboundManipulateEntity.PassengerManipulation.ADD_LIST, passengers));
/*     */               (new AxiomServerboundManipulateEntity(entries)).send();
/*     */               DisplayEntityManipulator.disableActive();
/*     */               class_310.method_1551().method_1507(null);
/* 277 */             }).method_46434(x, y, itemWidth, 20).method_46431());
/*     */       
/* 279 */       y += 20;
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
/*     */ 
/*     */ 
/*     */       
/* 315 */       class_4185 ungroupChildren = class_4185.method_46430((class_2561)class_2561.method_43470("Ungroup children"), button -> { if (closeSanityCheck()) return;  class_8113 display = DisplayEntityManipulator.getActiveDisplayEntity(); List<AxiomServerboundManipulateEntity.ManipulateEntry> entries = new ArrayList<>(); removeYawPitchDisplay(display, entries); entries.add(new AxiomServerboundManipulateEntity.ManipulateEntry(display.method_5667(), AxiomServerboundManipulateEntity.PassengerManipulation.REMOVE_ALL, List.of())); for (class_1297 passenger : display.method_5685()) { if (passenger instanceof class_8113) { class_8113 displayPassenger = (class_8113)passenger; Matrix4f matrix4f = DisplayEntityManipulator.getTransformationMatrix(displayPassenger); if (passenger instanceof class_8113.class_8115) matrix4f.translate(0.5F, 0.5F, 0.5F);  Quaternionf orientation = calculateStaticOrientation(displayPassenger.method_49777(), displayPassenger, new Quaternionf()); matrix4f.rotateLocal((Quaternionfc)orientation); Vector3f translation = matrix4f.getTranslation(new Vector3f()); class_243 position = display.method_19538().method_1031(translation.x, translation.y, translation.z); offsetDisplayRecursive(displayPassenger, new class_243(translation.negate()), position, entries); }  }  (new AxiomServerboundManipulateEntity(entries)).send(); DisplayEntityManipulator.disableActive(); class_310.method_1551().method_1507(null); }).method_46434(x, y, itemWidth, 20).method_46431();
/* 316 */       if (DisplayEntityManipulator.getActiveDisplayEntity().method_5685().isEmpty()) {
/* 317 */         ungroupChildren.field_22763 = false;
/*     */       }
/* 319 */       method_37063((class_364)ungroupChildren);
/*     */     } 
/*     */     
/* 322 */     y += 24;
/*     */     
/* 324 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Remove"), button -> {
/*     */             if (closeSanityCheck()) {
/*     */               return;
/*     */             }
/*     */             DisplayEntityHelper.killRecursive(DisplayEntityManipulator.getActiveDisplayEntity());
/*     */             class_310.method_1551().method_1507(null);
/* 330 */           }).method_46434(x, y, itemWidth, 20).method_46431());
/*     */     
/* 332 */     y += 24;
/*     */     
/* 334 */     if (!this.showGroupWithNearby) {
/* 335 */       method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Copy Summon Command"), button -> {
/*     */               if (closeSanityCheck())
/*     */                 return;  DisplayEntityManipulator.tryCopyToClipboard();
/*     */               class_310.method_1551().method_1507(null);
/* 339 */             }).method_46434(x, y, itemWidth, 20).method_46431());
/*     */       
/* 341 */       y += 24;
/*     */       
/* 343 */       method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Copy Coordinates"), button -> {
/*     */               if (closeSanityCheck())
/*     */                 return;  class_8113 display = DisplayEntityManipulator.getActiveDisplayEntity();
/*     */               String coordinates = "" + (display.method_19538()).field_1352 + " " + (display.method_19538()).field_1352 + " " + (display.method_19538()).field_1351;
/*     */               (class_310.method_1551()).field_1774.method_1455(coordinates);
/*     */               class_310.method_1551().method_1507(null);
/* 349 */             }).method_46434(x, y, itemWidth, 20).method_46431());
/*     */       
/* 351 */       y += 24;
/*     */       
/* 353 */       method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Copy Transform Command"), button -> {
/*     */               if (closeSanityCheck())
/*     */                 return;  DisplayEntityManipulator.tryCopyInterpolateToClipboard();
/*     */               class_310.method_1551().method_1507(null);
/* 357 */             }).method_46434(x, y, itemWidth, 20).method_46431());
/*     */     } 
/*     */     
/* 360 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Done"), button -> class_310.method_1551().method_1507(null))
/*     */         
/* 362 */         .method_46434(this.leftPos + 8, this.topPos + this.menuHeight - 20 - 8, this.menuWidth - 16, 20).method_46431());
/*     */   }
/*     */   
/*     */   public static Quaternionf calculateStaticOrientation(class_8113.class_8229 renderState, class_8113 display, Quaternionf quaternionf) {
/* 366 */     if (renderState == null) return quaternionf; 
/* 367 */     return calculateStaticOrientation(renderState.comp_1329(), display, quaternionf);
/*     */   }
/*     */   
/*     */   private static Quaternionf calculateStaticOrientation(class_8113.class_8114 billboardConstraints, class_8113 display, Quaternionf quaternionf) {
/* 371 */     if (billboardConstraints == null) return quaternionf;
/*     */     
/* 373 */     switch (billboardConstraints) { default: throw new IncompatibleClassChangeError();case field_42406: case field_42408: case field_42407: case field_42409: break; }  return 
/*     */ 
/*     */ 
/*     */       
/* 377 */       quaternionf.rotationYXZ(0.0F, 0.0F, 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void removeYawPitchDisplay(class_8113 display, List<AxiomServerboundManipulateEntity.ManipulateEntry> entries) {
/* 382 */     Matrix4f matrix4f = DisplayEntityManipulator.getTransformationMatrix(display);
/*     */     
/* 384 */     Quaternionf orientation = calculateStaticOrientation(display.method_49777(), display, new Quaternionf());
/* 385 */     matrix4f.rotateLocal((Quaternionfc)orientation);
/*     */     
/* 387 */     class_4590 transformation = VersionUtils.helperTransformationNew((Matrix4fc)matrix4f);
/* 388 */     transformation.method_22937();
/* 389 */     class_4590.field_42532.encodeStart((DynamicOps)class_2509.field_11560, transformation).result().ifPresent(tag -> {
/*     */           class_2487 root = new class_2487();
/*     */ 
/*     */           
/*     */           root.method_10566("transformation", tag);
/*     */           
/*     */           entries.add(new AxiomServerboundManipulateEntity.ManipulateEntry(display.method_5667(), Set.of(), display.method_19538(), 0.0F, 0.0F, root));
/*     */         });
/*     */     
/* 398 */     for (class_1297 passenger : display.method_5685()) {
/* 399 */       if (passenger instanceof class_8113) { class_8113 displayPassenger = (class_8113)passenger;
/* 400 */         removeYawPitchDisplay(displayPassenger, entries); }
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void offsetDisplayRecursive(class_8113 display, class_243 delta, @Nullable class_243 newPosition, List<AxiomServerboundManipulateEntity.ManipulateEntry> entries) {
/* 406 */     Matrix4f matrix4f = DisplayEntityManipulator.getTransformationMatrix(display);
/*     */     
/* 408 */     Quaternionf orientation = calculateStaticOrientation(display.method_49777(), display, new Quaternionf());
/*     */     
/* 410 */     matrix4f.rotateLocal((Quaternionfc)orientation);
/* 411 */     matrix4f.translateLocal((float)delta.field_1352, (float)delta.field_1351, (float)delta.field_1350);
/*     */     
/* 413 */     class_4590 transformation = VersionUtils.helperTransformationNew((Matrix4fc)matrix4f);
/* 414 */     transformation.method_22937();
/* 415 */     class_4590.field_42532.encodeStart((DynamicOps)class_2509.field_11560, transformation).result().ifPresent(tag -> {
/*     */           class_2487 root = new class_2487();
/*     */ 
/*     */           
/*     */           root.method_10566("transformation", tag);
/*     */           
/*     */           entries.add(new AxiomServerboundManipulateEntity.ManipulateEntry(display.method_5667(), Set.of(), (newPosition != null) ? newPosition : display.method_19538(), 0.0F, 0.0F, root));
/*     */         });
/*     */     
/* 424 */     for (class_1297 passenger : display.method_5685()) {
/* 425 */       if (passenger instanceof class_8113) { class_8113 displayPassenger = (class_8113)passenger;
/* 426 */         offsetDisplayRecursive(displayPassenger, delta, (class_243)null, entries); }
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void initEditTransformation() {
/* 433 */     this.menuWidth = 195;
/* 434 */     this.menuHeight = 176;
/* 435 */     this.leftPos = (this.field_22789 - this.menuWidth) / 2;
/* 436 */     this.topPos = (this.field_22790 - this.menuHeight) / 2;
/*     */     
/* 438 */     int halfWidth = (this.menuWidth - 16) / 2 - 1;
/*     */     
/* 440 */     class_8113 originalDisplay = DisplayEntityManipulator.getActiveDisplayEntity();
/*     */     
/* 442 */     this.translation = new Vector3f((Vector3fc)originalDisplay.method_5841().method_12789(class_8113.field_42401));
/* 443 */     this.left = new Quaternionf((Quaternionfc)originalDisplay.method_5841().method_12789(class_8113.field_42403));
/* 444 */     this.scale = new Vector3f((Vector3fc)originalDisplay.method_5841().method_12789(class_8113.field_42402));
/* 445 */     this.right = new Quaternionf((Quaternionfc)originalDisplay.method_5841().method_12789(class_8113.field_42367));
/*     */     
/* 447 */     int x = this.leftPos + 8;
/* 448 */     int y = this.topPos + 6;
/*     */     
/* 450 */     method_37063((class_364)new CreateDisplayEntityScreen.BasicStringWidget(x + 1, y + 1, 0, 0, 
/* 451 */           (class_2561)class_2561.method_43470("Translation (Offset)").method_27696(class_2583.field_24360.method_36139(4210752)), this.field_22793));
/*     */     
/* 453 */     y += 10;
/*     */     
/* 455 */     createEditBox(this.translation.x, f -> this.translation.x = f.floatValue(), x, y, 0, 3);
/* 456 */     createEditBox(this.translation.y, f -> this.translation.y = f.floatValue(), x, y, 1, 3);
/* 457 */     createEditBox(this.translation.z, f -> this.translation.z = f.floatValue(), x, y, 2, 3);
/*     */     
/* 459 */     y += 24;
/*     */     
/* 461 */     method_37063((class_364)new CreateDisplayEntityScreen.BasicStringWidget(x + 1, y + 1, 0, 0, 
/* 462 */           (class_2561)class_2561.method_43470("Left Rotation (Quaternion)").method_27696(class_2583.field_24360.method_36139(4210752)), this.field_22793));
/*     */     
/* 464 */     y += 10;
/*     */     
/* 466 */     createEditBox(this.left.x, f -> this.left.x = f.floatValue(), x, y, 0, 4);
/* 467 */     createEditBox(this.left.y, f -> this.left.y = f.floatValue(), x, y, 1, 4);
/* 468 */     createEditBox(this.left.z, f -> this.left.z = f.floatValue(), x, y, 2, 4);
/* 469 */     createEditBox(this.left.w, f -> this.left.w = f.floatValue(), x, y, 3, 4);
/*     */     
/* 471 */     y += 24;
/*     */     
/* 473 */     method_37063((class_364)new CreateDisplayEntityScreen.BasicStringWidget(x + 1, y + 1, 0, 0, 
/* 474 */           (class_2561)class_2561.method_43470("Scale").method_27696(class_2583.field_24360.method_36139(4210752)), this.field_22793));
/*     */     
/* 476 */     y += 10;
/*     */     
/* 478 */     createEditBox(this.scale.x, f -> this.scale.x = f.floatValue(), x, y, 0, 3);
/* 479 */     createEditBox(this.scale.y, f -> this.scale.y = f.floatValue(), x, y, 1, 3);
/* 480 */     createEditBox(this.scale.z, f -> this.scale.z = f.floatValue(), x, y, 2, 3);
/*     */     
/* 482 */     y += 24;
/*     */     
/* 484 */     method_37063((class_364)new CreateDisplayEntityScreen.BasicStringWidget(x + 1, y + 1, 0, 0, 
/* 485 */           (class_2561)class_2561.method_43470("Right Rotation (Quaternion)").method_27696(class_2583.field_24360.method_36139(4210752)), this.field_22793));
/*     */     
/* 487 */     y += 10;
/*     */     
/* 489 */     createEditBox(this.right.x, f -> this.right.x = f.floatValue(), x, y, 0, 4);
/* 490 */     createEditBox(this.right.y, f -> this.right.y = f.floatValue(), x, y, 1, 4);
/* 491 */     createEditBox(this.right.z, f -> this.right.z = f.floatValue(), x, y, 2, 4);
/* 492 */     createEditBox(this.right.w, f -> this.right.w = f.floatValue(), x, y, 3, 4);
/*     */     
/* 494 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Cancel"), button -> class_310.method_1551().method_1507(null))
/*     */         
/* 496 */         .method_46434(this.leftPos + 8, this.topPos + this.menuHeight - 20 - 8, halfWidth, 20).method_46431());
/*     */     
/* 498 */     method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470("Done"), button -> method_25419())
/*     */         
/* 500 */         .method_46434(this.leftPos + 8 + halfWidth + 1, this.topPos + this.menuHeight - 20 - 8, halfWidth, 20).method_46431());
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25419() {
/* 505 */     super.method_25419();
/* 506 */     if (closeSanityCheck())
/*     */       return; 
/* 508 */     if (this.editTransformationScreen) {
/* 509 */       class_8113 display = DisplayEntityManipulator.getActiveDisplayEntity();
/*     */       
/* 511 */       Matrix4f matrix = new Matrix4f();
/*     */       
/* 513 */       matrix.translate((Vector3fc)this.translation);
/* 514 */       matrix.rotate((Quaternionfc)this.left);
/* 515 */       matrix.scale((Vector3fc)this.scale);
/* 516 */       matrix.rotate((Quaternionfc)this.right);
/*     */       
/* 518 */       DisplayEntityHelper.applyTransformation(display, matrix);
/*     */       
/* 520 */       DisplayEntityManipulator.disableActive();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void createEditBox(float initialValue, Consumer<Float> setter, int x, int y, int index, int count) {
/* 525 */     int width = 179 / count;
/*     */     
/* 527 */     class_342 editBox = new class_342(this.field_22793, x + (width + 1) * index, y, width, 20, class_5244.field_39003);
/* 528 */     if (Math.round(initialValue) * 1000 == Math.round(initialValue * 1000.0F)) {
/* 529 */       editBox.method_1852(String.valueOf(Math.round(initialValue)));
/*     */     } else {
/* 531 */       editBox.method_1852(String.format(Locale.ROOT, "%.3f", new Object[] { Float.valueOf(initialValue) }));
/*     */     } 
/* 533 */     editBox.method_1863(string -> {
/*     */           try {
/*     */             setter.accept(Float.valueOf(Float.parseFloat(string)));
/*     */             editBox.method_1868(-1);
/* 537 */           } catch (Exception e) {
/*     */             editBox.method_1868(-65536);
/*     */           } 
/*     */         });
/* 541 */     method_37063((class_364)editBox);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void method_25420(class_332 guiGraphics, int mouseX, int mouseY, float partialTick) {
/* 547 */     super.method_25420(guiGraphics, mouseX, mouseY, partialTick);
/* 548 */     VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, this.menuWidth, this.menuHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 guiGraphics, int mouseX, int mouseY, float partialTick) {
/* 554 */     super.method_25394(guiGraphics, mouseX, mouseY, partialTick);
/* 555 */     if (closeSanityCheck())
/*     */       return; 
/* 557 */     if (!this.editTransformationScreen) {
/* 558 */       int y = this.topPos + 6;
/*     */ 
/*     */       
/* 561 */       guiGraphics.method_51439(this.field_22793, this.field_22785, this.leftPos + 8, y, -12566464, false);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean closeSanityCheck() {
/* 566 */     class_8113 display = DisplayEntityManipulator.getActiveDisplayEntity();
/* 567 */     if (display == null || display.method_31481() || display.method_5667() != this.editingEntityUuid) {
/* 568 */       class_310.method_1551().method_1507(null);
/* 569 */       return true;
/*     */     } 
/* 571 */     return false;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\screen\EditDisplayEntityScreen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */