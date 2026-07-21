/*     */ package com.moulberry.axiom.buildertools;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.Dummy;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.EffectRenderer;
/*     */ import com.moulberry.axiom.render.Shapes;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.restrictions.ClientRestrictions;
/*     */ import com.moulberry.axiom.utils.Box;
/*     */ import com.moulberry.axiom.utils.IntMatrix;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import com.moulberry.axiom.utils.RenderHelper;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_304;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_3675;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_746;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ 
/*     */ public interface BuilderTool
/*     */ {
/*     */   default void middleClick(class_239 hitResult) {}
/*     */   
/*     */   default boolean setPos1(class_2338 position) {
/*  59 */     return false;
/*     */   }
/*     */   default boolean setPos2(class_2338 position) {
/*  62 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   default List<String> getKeyHints() {
/*  68 */     return List.of();
/*     */   }
/*     */   default boolean canBeReset() {
/*  71 */     return false;
/*     */   }
/*     */   
/*     */   default void handleInput(boolean nudgeForwards, boolean nudgeBackwards) {}
/*     */   
/*     */   default Box getBox() {
/*  77 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   default void setBox(Box box) {}
/*     */   
/*     */   static boolean shouldEntityByCopied(class_1297 entity) {
/*  84 */     return (entity.method_5805() && !entity.method_5765() && !(entity instanceof net.minecraft.class_1657));
/*     */   }
/*     */   
/*  87 */   public static final class_2960 MOUSE_LEFT = class_2960.method_60654("axiom:mouse/left.png");
/*  88 */   public static final class_2960 MOUSE_RIGHT = class_2960.method_60654("axiom:mouse/right.png");
/*  89 */   public static final class_2960 MOUSE_SCROLL = class_2960.method_60654("axiom:mouse/scroll.png");
/*     */   static void renderKeybindHelp(class_332 guiGraphics, int screenWidth, int screenHeight, String text, class_304 mapping, int index) {
/*  91 */     class_310 mc = class_310.method_1551();
/*  92 */     Objects.requireNonNull(mc.field_1772); int y = screenHeight / 2 + (9 + 4) * (1 + index);
/*     */     
/*  94 */     int value = mapping.field_1655.method_1444();
/*  95 */     if (mapping.field_1655.method_1442() == class_3675.class_307.field_1672 && (value == 0 || value == 1 || value == 2)) {
/*     */       class_2960 mouse;
/*  97 */       if (value == 0) {
/*  98 */         mouse = MOUSE_LEFT;
/*  99 */       } else if (value == 1) {
/* 100 */         mouse = MOUSE_RIGHT;
/*     */       } else {
/* 102 */         mouse = MOUSE_SCROLL;
/*     */       } 
/*     */       
/* 105 */       int i = mc.field_1772.method_1727(text);
/* 106 */       guiGraphics.method_25303(mc.field_1772, text, screenWidth / 2 - i / 2, y, -2130706433);
/* 107 */       RenderHelper.tryFlush(guiGraphics);
/* 108 */       guiGraphics.method_25291(VersionUtilsClient.pipelineToLegacyFunction(Dummy.GUI_TEXTURED), mouse, screenWidth / 2 - i / 2 - 16, y - 4, 0.0F, 0.0F, 16, 16, 16, 16, -2130706433);
/* 109 */       RenderHelper.tryFlush(guiGraphics);
/*     */       
/*     */       return;
/*     */     } 
/* 113 */     String key = mapping.field_1655.method_27445().getString();
/* 114 */     text = "[" + key + "] " + text;
/* 115 */     int width = mc.field_1772.method_1727(text);
/* 116 */     guiGraphics.method_25303(mc.field_1772, text, screenWidth / 2 - width / 2, y, -2130706433);
/* 117 */     RenderHelper.tryFlush(guiGraphics);
/*     */   }
/*     */   
/*     */   static boolean applyLimitBounds(class_2338.class_2339 one, class_2338.class_2339 two) {
/* 121 */     Box globalBounds = ClientRestrictions.restrictions.globalBounds;
/* 122 */     if (globalBounds != null) {
/* 123 */       if (Math.max(one.method_10263(), two.method_10263()) < globalBounds.pos1().method_10263()) return false; 
/* 124 */       if (Math.max(one.method_10264(), two.method_10264()) < globalBounds.pos1().method_10264()) return false; 
/* 125 */       if (Math.max(one.method_10260(), two.method_10260()) < globalBounds.pos1().method_10260()) return false; 
/* 126 */       if (Math.min(one.method_10263(), two.method_10263()) > globalBounds.pos2().method_10263()) return false; 
/* 127 */       if (Math.min(one.method_10264(), two.method_10264()) > globalBounds.pos2().method_10264()) return false; 
/* 128 */       if (Math.min(one.method_10260(), two.method_10260()) > globalBounds.pos2().method_10260()) return false;
/*     */       
/* 130 */       one.method_33097(Math.min(Math.max(one.method_10263(), globalBounds.pos1().method_10263()), globalBounds.pos2().method_10263()));
/* 131 */       one.method_33098(Math.min(Math.max(one.method_10264(), globalBounds.pos1().method_10264()), globalBounds.pos2().method_10264()));
/* 132 */       one.method_33099(Math.min(Math.max(one.method_10260(), globalBounds.pos1().method_10260()), globalBounds.pos2().method_10260()));
/* 133 */       two.method_33097(Math.min(Math.max(two.method_10263(), globalBounds.pos1().method_10263()), globalBounds.pos2().method_10263()));
/* 134 */       two.method_33098(Math.min(Math.max(two.method_10264(), globalBounds.pos1().method_10264()), globalBounds.pos2().method_10264()));
/* 135 */       two.method_33099(Math.min(Math.max(two.method_10260(), globalBounds.pos1().method_10260()), globalBounds.pos2().method_10260()));
/*     */     } 
/* 137 */     return true;
/*     */   }
/*     */   
/*     */   static void setOffsetFromBlock(class_3965 hitResult, class_2338.class_2339 offset, class_2338 pos1, class_2338 pos2) {
/* 141 */     class_2350.class_2351 axis = hitResult.method_17780().method_10166();
/* 142 */     int pos1Axis = pos1.method_30558(axis);
/* 143 */     int pos2Axis = pos2.method_30558(axis);
/*     */     
/* 145 */     int max = Math.max(pos1Axis, pos2Axis);
/* 146 */     int min = Math.min(pos1Axis, pos2Axis);
/*     */     
/* 148 */     int count = (max - min + 1) / 2 + 1;
/*     */     
/* 150 */     if (Math.abs(max - min) % 2 == 1) {
/* 151 */       class_2350.class_2352 biasDirection = (Math.abs(max) > Math.abs(min)) ? class_2350.class_2352.field_11056 : class_2350.class_2352.field_11060;
/* 152 */       if (biasDirection == hitResult.method_17780().method_10171())
/*     */       {
/* 154 */         count--;
/*     */       }
/*     */     } 
/*     */     
/* 158 */     offset.method_10101((class_2382)hitResult.method_17777().method_10079(hitResult.method_17780(), count));
/*     */   }
/*     */   
/*     */   static void delete(class_2338 one, class_2338 two) {
/* 162 */     int minX = Math.min(one.method_10263(), two.method_10263());
/* 163 */     int minY = Math.min(one.method_10264(), two.method_10264());
/* 164 */     int minZ = Math.min(one.method_10260(), two.method_10260());
/* 165 */     int maxX = Math.max(one.method_10263(), two.method_10263());
/* 166 */     int maxY = Math.max(one.method_10264(), two.method_10264());
/* 167 */     int maxZ = Math.max(one.method_10260(), two.method_10260());
/*     */     
/* 169 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/*     */     
/* 171 */     BlockBuffer setOperation = new BlockBuffer();
/* 172 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/* 174 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 176 */     int changeCount = 0;
/*     */     
/* 178 */     class_2680 air = class_2246.field_10124.method_9564();
/* 179 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*     */     
/* 181 */     for (int x = minX; x <= maxX; x++) {
/* 182 */       for (int y = minY; y <= maxY; y++) {
/* 183 */         for (int z = minZ; z <= maxZ; z++) {
/* 184 */           class_2680 oldState = class_638.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/* 185 */           if (!oldState.method_26215()) {
/* 186 */             setOperation.set(x, y, z, air);
/* 187 */             previousBlocksForUndo.set(x, y, z, oldState);
/*     */             
/* 189 */             if (oldState.method_31709()) {
/* 190 */               long pos = class_2338.method_10064(x, y, z);
/* 191 */               ((List<RegionHelper.NbtTarget>)long2ObjectOpenHashMap.computeIfAbsent(pos, k -> new ArrayList())).add(new RegionHelper.NbtTarget(false, x, y, z));
/*     */             } 
/*     */             
/* 194 */             changeCount++;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 200 */     class_2338 center = new class_2338((minX + maxX) / 2, (minY + maxY) / 2, (minZ + maxZ) / 2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 206 */     String countString = NumberFormat.getInstance().format(changeCount);
/* 207 */     String historyDescription = AxiomI18n.get("axiom.history_description.deleted", new Object[] { countString });
/*     */     
/* 209 */     RegionHelper.pushBlockBufferChangeWithNBT((class_1937)class_638, setOperation, previousBlocksForUndo, center, historyDescription, HistoryEntry.MODIFIER_CAN_BE_UNDONE_INGAME, (Long2ObjectMap)long2ObjectOpenHashMap, true);
/*     */   }
/*     */ 
/*     */   
/*     */   static void renderScrollHelp(class_332 guiGraphics, int screenWidth, int screenHeight, String text, int index) {
/* 214 */     class_310 mc = class_310.method_1551();
/* 215 */     Objects.requireNonNull(mc.field_1772); int y = screenHeight / 2 + (9 + 4) * (1 + index);
/* 216 */     int width = mc.field_1772.method_1727(text);
/* 217 */     guiGraphics.method_25303(mc.field_1772, text, screenWidth / 2 - width / 2, y, -2130706433);
/* 218 */     RenderHelper.tryFlush(guiGraphics);
/* 219 */     guiGraphics.method_25291(VersionUtilsClient.pipelineToLegacyFunction(Dummy.GUI_TEXTURED), MOUSE_SCROLL, screenWidth / 2 - width / 2 - 16, y - 4, 0.0F, 0.0F, 16, 16, 16, 16, -2130706433);
/* 220 */     RenderHelper.tryFlush(guiGraphics);
/*     */   }
/*     */   
/*     */   static void nudge(@NotNull class_2338.class_2339 pos1, @Nullable class_2338.class_2339 pos2, int amount) {
/* 224 */     class_2350 direction = calculateDirection();
/*     */     
/* 226 */     if (pos2 == null) {
/* 227 */       pos1.method_10104(direction, amount);
/*     */     } else {
/* 229 */       class_2350.class_2351 axis = direction.method_10166();
/*     */       
/* 231 */       boolean facingNegative = (direction.method_10171() == class_2350.class_2352.field_11060);
/*     */       
/* 233 */       if (pos1.method_30558(axis) == pos2.method_30558(axis) && amount < 0) {
/* 234 */         pos1.method_10104(direction, amount);
/* 235 */         pos2.method_10104(direction, amount);
/* 236 */       } else if (((pos1.method_30558(axis) < pos2.method_30558(axis))) == facingNegative) {
/* 237 */         pos1.method_10104(direction, amount);
/*     */       } else {
/* 239 */         pos2.method_10104(direction, amount);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   static class_2350 calculateDirection() {
/* 245 */     class_746 player = (class_310.method_1551()).field_1724;
/* 246 */     if (player == null) return class_2350.field_11036;
/*     */     
/* 248 */     class_2350[] directions = class_2350.method_10159((class_1297)player);
/*     */     
/* 250 */     if (Axiom.configuration.builderTools.directionLock) {
/* 251 */       if (GLFW.glfwGetKey(class_310.method_1551().method_22683().method_4490(), 88) != 0) {
/* 252 */         for (class_2350 direction : directions) {
/* 253 */           if (direction.method_10166() == class_2350.class_2351.field_11048) return direction;
/*     */         
/*     */         } 
/*     */       }
/* 257 */       if (GLFW.glfwGetKey(class_310.method_1551().method_22683().method_4490(), 89) != 0) {
/* 258 */         for (class_2350 direction : directions) {
/* 259 */           if (direction.method_10166() == class_2350.class_2351.field_11052) return direction;
/*     */         
/*     */         } 
/*     */       }
/* 263 */       if (GLFW.glfwGetKey(class_310.method_1551().method_22683().method_4490(), 90) != 0) {
/* 264 */         for (class_2350 direction : directions) {
/* 265 */           if (direction.method_10166() == class_2350.class_2351.field_11051) return direction;
/*     */         
/*     */         } 
/*     */       }
/*     */     } 
/* 270 */     return directions[0];
/*     */   }
/*     */ 
/*     */   
/*     */   static ChunkedBlockRegion handleMoveableBlockBuffer(class_4184 camera, long time, class_4587 matrices, Matrix4f projection, ChunkedBlockRegion blockRegion, class_2338 regionOffset, IntMatrix matrix, boolean rotatePressed, boolean flipPressed) {
/* 275 */     class_2350 direction = calculateDirection();
/*     */ 
/*     */     
/* 278 */     if (rotatePressed) {
/* 279 */       blockRegion = blockRegion.rotate(class_2350.class_2351.field_11052, -1);
/* 280 */       matrix.rotateY(-1);
/*     */     } 
/*     */ 
/*     */     
/* 284 */     if (flipPressed) {
/* 285 */       blockRegion = blockRegion.flip(direction.method_10166());
/* 286 */       matrix.flip(direction.method_10166());
/*     */     } 
/*     */ 
/*     */     
/* 290 */     class_2338 min = blockRegion.min();
/* 291 */     class_2338 max = blockRegion.max();
/* 292 */     int minX = Math.min(min.method_10263(), max.method_10263());
/* 293 */     int minY = Math.min(min.method_10264(), max.method_10264());
/* 294 */     int minZ = Math.min(min.method_10260(), max.method_10260());
/* 295 */     int maxX = Math.max(min.method_10263(), max.method_10263());
/* 296 */     int maxY = Math.max(min.method_10264(), max.method_10264());
/* 297 */     int maxZ = Math.max(min.method_10260(), max.method_10260());
/*     */     
/* 299 */     class_243 blockOffset = class_243.method_24954((class_2382)regionOffset);
/*     */     
/* 301 */     float partialX = ((maxX - minX) % 2) / 2.0F;
/* 302 */     float partialY = ((maxY - minY) % 2) / 2.0F;
/* 303 */     float partialZ = ((maxZ - minZ) % 2) / 2.0F;
/* 304 */     int shiftX = (int)-Math.floor(matrix.transformDoubleX(partialX, partialY, partialZ));
/* 305 */     int shiftY = (int)-Math.floor(matrix.transformDoubleY(partialX, partialY, partialZ));
/* 306 */     int shiftZ = (int)-Math.floor(matrix.transformDoubleZ(partialX, partialY, partialZ));
/*     */     
/* 308 */     blockOffset = blockOffset.method_1031(shiftX, shiftY, shiftZ);
/* 309 */     minX += shiftX;
/* 310 */     maxX += shiftX;
/* 311 */     minY += shiftY;
/* 312 */     maxY += shiftY;
/* 313 */     minZ += shiftZ;
/* 314 */     maxZ += shiftZ;
/*     */ 
/*     */     
/* 317 */     blockRegion.render(camera, blockOffset, matrices, projection, 0.75F, 0.0F);
/*     */     
/* 319 */     minX += regionOffset.method_10263();
/* 320 */     minY += regionOffset.method_10264();
/* 321 */     minZ += regionOffset.method_10260();
/* 322 */     maxX += regionOffset.method_10263();
/* 323 */     maxY += regionOffset.method_10264();
/* 324 */     maxZ += regionOffset.method_10260();
/*     */     
/* 326 */     renderBoxWithArrow(direction, camera, time, matrices, projection, minX, minY, minZ, maxX, maxY, maxZ);
/*     */     
/* 328 */     return blockRegion;
/*     */   }
/*     */   
/*     */   static void extend(class_2338 to, class_2338.class_2339 pos1, class_2338.class_2339 pos2) {
/* 332 */     if (pos1.method_10263() < pos2.method_10263()) {
/* 333 */       if (to.method_10263() < pos1.method_10263()) pos1.method_33097(to.method_10263()); 
/* 334 */       if (to.method_10263() > pos2.method_10263()) pos2.method_33097(to.method_10263()); 
/*     */     } else {
/* 336 */       if (to.method_10263() < pos2.method_10263()) pos2.method_33097(to.method_10263()); 
/* 337 */       if (to.method_10263() > pos1.method_10263()) pos1.method_33097(to.method_10263()); 
/*     */     } 
/* 339 */     if (pos1.method_10264() < pos2.method_10264()) {
/* 340 */       if (to.method_10264() < pos1.method_10264()) pos1.method_33098(to.method_10264()); 
/* 341 */       if (to.method_10264() > pos2.method_10264()) pos2.method_33098(to.method_10264()); 
/*     */     } else {
/* 343 */       if (to.method_10264() < pos2.method_10264()) pos2.method_33098(to.method_10264()); 
/* 344 */       if (to.method_10264() > pos1.method_10264()) pos1.method_33098(to.method_10264()); 
/*     */     } 
/* 346 */     if (pos1.method_10260() < pos2.method_10260()) {
/* 347 */       if (to.method_10260() < pos1.method_10260()) pos1.method_33099(to.method_10260()); 
/* 348 */       if (to.method_10260() > pos2.method_10260()) pos2.method_33099(to.method_10260()); 
/*     */     } else {
/* 350 */       if (to.method_10260() < pos2.method_10260()) pos2.method_33099(to.method_10260()); 
/* 351 */       if (to.method_10260() > pos1.method_10260()) pos1.method_33099(to.method_10260());
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   static void renderBoxWithArrow(class_2350 dir, class_4184 camera, long time, class_4587 matrices, Matrix4f projection, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
/* 357 */     class_746 class_746 = (class_310.method_1551()).field_1724;
/* 358 */     if (class_746 == null)
/*     */       return; 
/* 360 */     EffectRenderer.renderBoundingBox(camera, time, matrices, new class_243((minX - 0.01F), (minY - 0.01F), (minZ - 0.01F)), new class_243((maxX + 1.01F), (maxY + 1.01F), (maxZ + 1.01F)), 3);
/*     */ 
/*     */ 
/*     */     
/* 364 */     if (dir == null)
/*     */       return; 
/* 366 */     float mX = 0.0F;
/* 367 */     float mY = 0.0F;
/* 368 */     float mZ = 0.0F;
/* 369 */     switch (dir) { case field_11033:
/* 370 */         mY = -1.0F; break;
/* 371 */       case field_11036: mY = 1.0F; break;
/* 372 */       case field_11043: mZ = -1.0F; break;
/* 373 */       case field_11035: mZ = 1.0F; break;
/* 374 */       case field_11039: mX = -1.0F; break;
/* 375 */       case field_11034: mX = 1.0F; break; }
/*     */     
/* 377 */     switch (dir) { default: throw new IncompatibleClassChangeError();
/*     */       case field_11033: case field_11036: 
/*     */       case field_11043: case field_11035: 
/* 380 */       case field_11039: case field_11034: break; }  int colour = 12517376;
/*     */     
/* 382 */     float arrowX = (minX + maxX + 1) / 2.0F + (maxX + 1 - minX) / 2.0F * mX;
/* 383 */     float arrowY = (minY + maxY + 1) / 2.0F + (maxY + 1 - minY) / 2.0F * mY;
/* 384 */     float arrowZ = (minZ + maxZ + 1) / 2.0F + (maxZ + 1 - minZ) / 2.0F * mZ;
/*     */     
/* 386 */     matrices.method_22903();
/* 387 */     matrices.method_22904(arrowX - (camera.method_19326()).field_1352, arrowY - (camera.method_19326()).field_1351, arrowZ - (camera.method_19326()).field_1350);
/*     */     
/* 389 */     float distanceMultiplier = (float)Math.sqrt(class_746.method_5707(new class_243(arrowX, arrowY, arrowZ))) / 20.0F;
/* 390 */     if (distanceMultiplier < 0.5F) distanceMultiplier = 0.5F; 
/* 391 */     float axisLen = 4.0F * distanceMultiplier;
/* 392 */     float coneLen = axisLen / 5.0F;
/* 393 */     float coneRadius = coneLen / 3.0F;
/*     */     
/* 395 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 396 */     class_4587.class_4665 pose = matrices.method_23760();
/* 397 */     Matrix4f matrix4f = pose.method_23761();
/*     */ 
/*     */     
/* 400 */     Shapes.drawCone(provider, matrix4f, new class_243((mX * axisLen), (mY * axisLen), (mZ * axisLen)), new class_243((mX * (axisLen + coneLen)), (mY * (axisLen + coneLen)), (mZ * (axisLen + coneLen))), 
/*     */         
/* 402 */         (mX != 0.0F) ? 0 : ((mY != 0.0F) ? 1 : 2), coneRadius, 0x40000000 | colour, AxiomRenderPipelines.POSITION_COLOR_IGNORE_DEPTH);
/*     */     
/* 404 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 405 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, 0.0F).method_39415(0x40000000 | colour)
/* 406 */       .method_60831(pose, mX, mY, mZ);
/* 407 */     bufferBuilder.method_22918(matrix4f, mX * axisLen, mY * axisLen, mZ * axisLen).method_39415(0x40000000 | colour)
/* 408 */       .method_60831(pose, mX, mY, mZ);
/*     */     
/* 410 */     AxiomRenderPipelines.LINES_IGNORE_DEPTH.render(provider.build());
/*     */ 
/*     */     
/* 413 */     Shapes.drawCone(provider, matrix4f, new class_243((mX * axisLen), (mY * axisLen), (mZ * axisLen)), new class_243((mX * (axisLen + coneLen)), (mY * (axisLen + coneLen)), (mZ * (axisLen + coneLen))), 
/*     */         
/* 415 */         (mX != 0.0F) ? 0 : ((mY != 0.0F) ? 1 : 2), coneRadius, 0xAA000000 | colour, AxiomRenderPipelines.POSITION_COLOR_WITHOUT_WRITE_DEPTH);
/*     */     
/* 417 */     bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 418 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, 0.0F).method_39415(0xAA000000 | colour)
/* 419 */       .method_60831(pose, mX, mY, mZ);
/* 420 */     bufferBuilder.method_22918(matrix4f, mX * axisLen, mY * axisLen, mZ * axisLen).method_39415(0xAA000000 | colour)
/* 421 */       .method_60831(pose, mX, mY, mZ);
/* 422 */     AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH.render(provider.build());
/*     */     
/* 424 */     matrices.method_22909();
/*     */   }
/*     */   
/*     */   void renderScreen(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat);
/*     */   
/*     */   void renderWorld(class_4184 paramclass_4184, long paramLong, class_4587 paramclass_4587, Matrix4f paramMatrix4f);
/*     */   
/*     */   void leftClick(class_239 paramclass_239);
/*     */   
/*     */   void rightClick(class_239 paramclass_239);
/*     */   
/*     */   boolean scroll(int paramInt);
/*     */   
/*     */   boolean shouldRenderBlockOutline(class_2338 paramclass_2338);
/*     */   
/*     */   String getName();
/*     */   
/*     */   void reset(boolean paramBoolean);
/*     */   
/*     */   EnumSet<AxiomPermission> requiredPermissions();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\buildertools\BuilderTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */