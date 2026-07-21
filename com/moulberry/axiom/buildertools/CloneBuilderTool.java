/*     */ package com.moulberry.axiom.buildertools;
/*     */ 
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.hooks.ScreenRenderHook;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSpawnEntity;
/*     */ import com.moulberry.axiom.packets.SupportedProtocol;
/*     */ import com.moulberry.axiom.render.EffectRenderer;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.restrictions.ClientRestrictions;
/*     */ import com.moulberry.axiom.utils.Box;
/*     */ import com.moulberry.axiom.utils.IntMatrix;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import com.moulberry.axiom.world_modification.undo.AdditionalUndoOperation;
/*     */ import com.moulberry.axiom.world_modification.undo.DeleteEntityAdditionalUndoOperation;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import java.util.concurrent.ThreadLocalRandom;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1530;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_238;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_746;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class CloneBuilderTool
/*     */   implements BuilderTool
/*     */ {
/*  54 */   private class_2338.class_2339 pos1 = null;
/*  55 */   private class_2338.class_2339 pos2 = null;
/*  56 */   private final IntMatrix transformMatrix = new IntMatrix();
/*  57 */   private class_2338.class_2339 regionOffset = null;
/*     */   
/*     */   private boolean reclone = false;
/*  60 */   private ChunkedBlockRegion blockRegion = null;
/*  61 */   private Long2ObjectMap<CompressedBlockEntity> blockEntities = null;
/*     */   
/*  63 */   private final PendingAction pendingAction = new PendingAction();
/*  64 */   private int pendingCopyId = 0;
/*     */ 
/*     */   
/*     */   public void renderScreen(class_332 guiGraphics, int screenWidth, int screenHeight, float partialTick) {
/*  68 */     if (this.pos1 == null) {
/*  69 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  70 */           AxiomI18n.get("axiom.buildertool.first_point"), (class_310.method_1551()).field_1690.field_1886, 0);
/*  71 */     } else if (this.pos2 == null) {
/*  72 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  73 */           AxiomI18n.get("axiom.buildertool.second_point"), (class_310.method_1551()).field_1690.field_1904, 0);
/*  74 */     } else if (this.regionOffset == null) {
/*  75 */       if (ClientEvents.builderToolNudgeScrollKeyBind.method_1434()) {
/*  76 */         BuilderTool.renderScrollHelp(guiGraphics, screenWidth, screenHeight, 
/*  77 */             AxiomI18n.get("axiom.buildertool.scroll_nudge"), 0);
/*     */       } else {
/*  79 */         BuilderTool.renderScrollHelp(guiGraphics, screenWidth, screenHeight, 
/*  80 */             AxiomI18n.get("axiom.buildertool.clone.scroll"), 0);
/*  81 */         BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  82 */             AxiomI18n.get("axiom.buildertool.scroll_extend"), (class_310.method_1551()).field_1690.field_1871, 1);
/*     */       } 
/*  84 */     } else if (this.reclone) {
/*  85 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  86 */           AxiomI18n.get("axiom.buildertool.clone.finish"), (class_310.method_1551()).field_1690.field_1886, 0);
/*  87 */       BuilderTool.renderScrollHelp(guiGraphics, screenWidth, screenHeight, 
/*  88 */           AxiomI18n.get("axiom.buildertool.clone.scroll"), 1);
/*     */     } else {
/*  90 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  91 */           AxiomI18n.get("axiom.buildertool.cancel"), (class_310.method_1551()).field_1690.field_1886, 0);
/*  92 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  93 */           AxiomI18n.get("axiom.buildertool.confirm"), (class_310.method_1551()).field_1690.field_1904, 1);
/*  94 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  95 */           AxiomI18n.get("axiom.buildertool.move_to"), (class_310.method_1551()).field_1690.field_1871, 2);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleInput(boolean nudgeForwards, boolean nudgeBackwards) {
/* 101 */     if (nudgeForwards) {
/* 102 */       nudge(1);
/*     */     }
/* 104 */     if (nudgeBackwards) {
/* 105 */       nudge(-1);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderWorld(class_4184 camera, long time, class_4587 matrices, Matrix4f projection) {
/* 111 */     if (this.pos1 != null && (class_310.method_1551()).field_1755 == null && Keybinds.BUILDER_TOOL_DELETE.isDown()) {
/* 112 */       if (this.regionOffset == null) {
/* 113 */         BuilderTool.delete((class_2338)this.pos1, (this.pos2 != null) ? (class_2338)this.pos2 : (class_2338)this.pos1);
/*     */       }
/* 115 */       reset(false);
/*     */     } 
/*     */     
/* 118 */     if (this.regionOffset != null) {
/* 119 */       boolean rotatePressed = Keybinds.ROTATE_PLACEMENT.isPressed(false);
/* 120 */       boolean flipPressed = Keybinds.FLIP_PLACEMENT.isPressed(false);
/* 121 */       ChunkedBlockRegion newBlockRegion = BuilderTool.handleMoveableBlockBuffer(camera, time, matrices, projection, this.blockRegion, (class_2338)this.regionOffset, this.transformMatrix, rotatePressed, flipPressed);
/*     */       
/* 123 */       if (this.blockRegion != newBlockRegion) {
/* 124 */         this.blockRegion = newBlockRegion;
/* 125 */         this.reclone = false;
/*     */       } 
/* 127 */     } else if (this.pos1 != null && this.pos2 != null) {
/* 128 */       boolean rotatePressed = Keybinds.ROTATE_PLACEMENT.isPressed(false);
/* 129 */       boolean flipPressed = Keybinds.FLIP_PLACEMENT.isPressed(false);
/* 130 */       if (rotatePressed || flipPressed) {
/* 131 */         initiateClone((class_1937)(class_310.method_1551()).field_1687);
/*     */       }
/* 133 */       if (this.blockRegion != null) {
/* 134 */         if (rotatePressed) {
/* 135 */           this.blockRegion = this.blockRegion.rotate(class_2350.class_2351.field_11052, -1);
/* 136 */           this.transformMatrix.rotateY(-1);
/*     */         } 
/* 138 */         if (flipPressed) {
/* 139 */           class_2350 direction = BuilderTool.calculateDirection();
/* 140 */           this.blockRegion = this.blockRegion.flip(direction.method_10166());
/* 141 */           this.transformMatrix.flip(direction.method_10166());
/*     */         } 
/*     */       } else {
/* 144 */         if (rotatePressed) {
/* 145 */           this.pendingAction.rotateY(-1);
/*     */         }
/* 147 */         if (flipPressed) {
/* 148 */           class_2350 direction = BuilderTool.calculateDirection();
/* 149 */           switch (direction.method_10166()) { case field_11048:
/* 150 */               this.pendingAction.flipX(); break;
/* 151 */             case field_11052: this.pendingAction.flipY(); break;
/* 152 */             case field_11051: this.pendingAction.flipZ();
/*     */               break; }
/*     */         
/*     */         } 
/*     */       } 
/* 157 */       int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 158 */       int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 159 */       int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 160 */       int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 161 */       int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 162 */       int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */       
/* 164 */       if (this.regionOffset != null) {
/* 165 */         minX += this.regionOffset.method_10263();
/* 166 */         minY += this.regionOffset.method_10264();
/* 167 */         minZ += this.regionOffset.method_10260();
/* 168 */         maxX += this.regionOffset.method_10263();
/* 169 */         maxY += this.regionOffset.method_10264();
/* 170 */         maxZ += this.regionOffset.method_10260();
/*     */       } 
/*     */       
/* 173 */       BuilderTool.renderBoxWithArrow(BuilderTool.calculateDirection(), camera, time, matrices, projection, minX, minY, minZ, maxX, maxY, maxZ);
/* 174 */     } else if (this.pos1 != null) {
/* 175 */       float x = this.pos1.method_10263();
/* 176 */       float y = this.pos1.method_10264();
/* 177 */       float z = this.pos1.method_10260();
/*     */       
/* 179 */       if (this.regionOffset != null) {
/* 180 */         x += this.regionOffset.method_10263();
/* 181 */         y += this.regionOffset.method_10264();
/* 182 */         z += this.regionOffset.method_10260();
/*     */       } 
/*     */       
/* 185 */       EffectRenderer.renderBoundingBox(camera, time, matrices, new class_243(x, y, z), new class_243((x + 1.0F), (y + 1.0F), (z + 1.0F)), 3);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setPos1(class_2338 position) {
/* 192 */     if (this.regionOffset == null) {
/* 193 */       this.pos1 = position.method_25503();
/* 194 */       showTextInActionBar();
/*     */     } 
/* 196 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setPos2(class_2338 position) {
/* 201 */     if (this.regionOffset == null) {
/* 202 */       this.pos2 = position.method_25503();
/* 203 */       showTextInActionBar();
/*     */     } 
/* 205 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void leftClick(class_239 hitResult) {
/* 210 */     if (this.regionOffset != null) {
/* 211 */       reset(false);
/* 212 */     } else if (hitResult.method_17783() == class_239.class_240.field_1332) {
/* 213 */       this.pos1 = ((class_3965)hitResult).method_17777().method_25503();
/* 214 */       showTextInActionBar();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void rightClick(class_239 hitResult) {
/* 220 */     if (this.regionOffset != null) {
/* 221 */       if (this.reclone)
/* 222 */         return;  apply();
/* 223 */       this.reclone = true;
/* 224 */     } else if (this.pos1 != null && hitResult.method_17783() == class_239.class_240.field_1332) {
/* 225 */       this.pos2 = ((class_3965)hitResult).method_17777().method_25503();
/* 226 */       showTextInActionBar();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void middleClick(class_239 hitResult) {
/* 232 */     if (hitResult.method_17783() == class_239.class_240.field_1333 && this.regionOffset != null && (class_310.method_1551()).field_1724 != null)
/* 233 */     { this.regionOffset.method_10101((class_2382)(class_310.method_1551()).field_1724.method_24515());
/* 234 */       this.reclone = false;
/* 235 */       showTextInActionBar(); }
/* 236 */     else if (hitResult.method_17783() == class_239.class_240.field_1332 && hitResult instanceof class_3965) { class_3965 blockHitResult = (class_3965)hitResult;
/* 237 */       if (this.regionOffset != null) {
/* 238 */         BuilderTool.setOffsetFromBlock(blockHitResult, this.regionOffset, (class_2338)this.pos1, (class_2338)this.pos2);
/* 239 */         this.reclone = false;
/* 240 */       } else if (this.pos1 == null) {
/* 241 */         this.pos1 = blockHitResult.method_17777().method_25503();
/* 242 */       } else if (this.pos2 == null) {
/* 243 */         this.pos2 = blockHitResult.method_17777().method_25503();
/*     */       } else {
/* 245 */         class_2338 pos = ((class_3965)hitResult).method_17777();
/* 246 */         BuilderTool.extend(pos, this.pos1, this.pos2);
/*     */       } 
/* 248 */       showTextInActionBar(); }
/*     */   
/*     */   }
/*     */   
/*     */   private void apply() {
/* 253 */     if (this.regionOffset != null) {
/* 254 */       Long2ObjectOpenHashMap long2ObjectOpenHashMap; DeleteEntityAdditionalUndoOperation deleteEntityAdditionalUndoOperation; class_2338 offset = this.regionOffset.method_10062();
/*     */       
/* 256 */       class_2338 min = this.blockRegion.min();
/* 257 */       class_2338 max = this.blockRegion.max();
/* 258 */       int minX = Math.min(min.method_10263(), max.method_10263());
/* 259 */       int minY = Math.min(min.method_10264(), max.method_10264());
/* 260 */       int minZ = Math.min(min.method_10260(), max.method_10260());
/* 261 */       int maxX = Math.max(min.method_10263(), max.method_10263());
/* 262 */       int maxY = Math.max(min.method_10264(), max.method_10264());
/* 263 */       int maxZ = Math.max(min.method_10260(), max.method_10260());
/*     */       
/* 265 */       float partialX = ((maxX - minX) % 2) / 2.0F;
/* 266 */       float partialY = ((maxY - minY) % 2) / 2.0F;
/* 267 */       float partialZ = ((maxZ - minZ) % 2) / 2.0F;
/* 268 */       int shiftX = (int)-Math.floor(this.transformMatrix.transformDoubleX(partialX, partialY, partialZ));
/* 269 */       int shiftY = (int)-Math.floor(this.transformMatrix.transformDoubleY(partialX, partialY, partialZ));
/* 270 */       int shiftZ = (int)-Math.floor(this.transformMatrix.transformDoubleZ(partialX, partialY, partialZ));
/*     */       
/* 272 */       offset = offset.method_10069(shiftX, shiftY, shiftZ);
/*     */       
/* 274 */       String description = AxiomI18n.get("axiom.history_description.cloned", new Object[] { NumberFormat.getInstance().format(this.blockRegion.count()) });
/*     */ 
/*     */       
/* 277 */       if (this.blockEntities.isEmpty() || this.transformMatrix.isIdentity()) {
/* 278 */         Long2ObjectMap<CompressedBlockEntity> blockEntities = this.blockEntities;
/*     */       } else {
/* 280 */         long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/* 281 */         for (ObjectIterator<Long2ObjectMap.Entry<CompressedBlockEntity>> objectIterator = this.blockEntities.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<CompressedBlockEntity> entry = objectIterator.next();
/* 282 */           long pos = entry.getLongKey();
/* 283 */           int x = class_2338.method_10061(pos);
/* 284 */           int y = class_2338.method_10071(pos);
/* 285 */           int z = class_2338.method_10083(pos);
/*     */           
/* 287 */           int nx = this.transformMatrix.transformX(x, y, z);
/* 288 */           int ny = this.transformMatrix.transformY(x, y, z);
/* 289 */           int nz = this.transformMatrix.transformZ(x, y, z);
/*     */           
/* 291 */           if (!this.blockRegion.getBlockStateOrAir(nx, ny, nz).method_26215()) {
/* 292 */             long2ObjectOpenHashMap.put(class_2338.method_10064(nx, ny, nz), entry.getValue());
/*     */           } }
/*     */       
/*     */       } 
/*     */       
/* 297 */       if (this.blockRegion.isEmpty())
/*     */         return; 
/* 299 */       AdditionalUndoOperation additionalUndoOperation = null;
/*     */       
/* 301 */       List<AxiomServerboundSpawnEntity.SpawnEntry> spawnEntries = new ArrayList<>();
/*     */       
/* 303 */       class_638 level = (class_310.method_1551()).field_1687;
/* 304 */       if (level != null && ClientEvents.serverSupportsProtocol(SupportedProtocol.CREATE_ENTITY) && BuilderToolManager.copyEntities) {
/* 305 */         minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 306 */         minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 307 */         minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 308 */         maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 309 */         maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 310 */         maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */         
/* 312 */         class_238 bounds = new class_238(new class_243(minX, minY, minZ), new class_243((maxX + 1), (maxY + 1), (maxZ + 1)));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 317 */         int originalOffsetX = Math.floorDiv(minX + maxX, 2);
/* 318 */         int originalOffsetY = Math.floorDiv(minY + maxY, 2);
/* 319 */         int originalOffsetZ = Math.floorDiv(minZ + maxZ, 2);
/*     */         
/* 321 */         List<class_1297> entities = level.method_8333((class_1297)(class_310.method_1551()).field_1724, bounds, BuilderTool::shouldEntityByCopied);
/*     */         
/* 323 */         if (!entities.isEmpty()) {
/* 324 */           List<UUID> uuids = new ArrayList<>();
/*     */           
/* 326 */           for (class_1297 entity : entities) {
/*     */             class_243 entityPos, position; float newYaw, newPitch;
/* 328 */             if (entity instanceof class_1530) { class_1530 hangingEntity = (class_1530)entity;
/* 329 */               entityPos = class_243.method_24953((class_2382)hangingEntity.method_59940()); }
/*     */             else
/* 331 */             { entityPos = entity.method_19538(); }
/*     */ 
/*     */             
/* 334 */             double x = entityPos.field_1352 - originalOffsetX - 0.5D;
/* 335 */             double y = entityPos.field_1351 - originalOffsetY - 0.5D;
/* 336 */             double z = entityPos.field_1350 - originalOffsetZ - 0.5D;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 342 */             if (this.transformMatrix.isIdentity()) {
/* 343 */               position = new class_243(x + offset.method_10263() + 0.5D, y + offset.method_10264() + 0.5D, z + offset.method_10260() + 0.5D);
/* 344 */               newYaw = entity.method_36454();
/* 345 */               newPitch = entity.method_36455();
/*     */             } else {
/* 347 */               double nx = this.transformMatrix.transformDoubleX(x, y, z);
/* 348 */               double ny = this.transformMatrix.transformDoubleY(x, y, z);
/* 349 */               double nz = this.transformMatrix.transformDoubleZ(x, y, z);
/*     */               
/* 351 */               position = new class_243(nx + offset.method_10263() + 0.5D, ny + offset.method_10264() + 0.5D, nz + offset.method_10260() + 0.5D);
/*     */               
/* 353 */               class_243 viewVector = entity.method_5828(1.0F);
/*     */               
/* 355 */               double viewX = this.transformMatrix.transformDoubleX(viewVector.field_1352, viewVector.field_1351, viewVector.field_1350);
/* 356 */               double viewY = this.transformMatrix.transformDoubleY(viewVector.field_1352, viewVector.field_1351, viewVector.field_1350);
/* 357 */               double viewZ = this.transformMatrix.transformDoubleZ(viewVector.field_1352, viewVector.field_1351, viewVector.field_1350);
/*     */               
/* 359 */               double viewXZ = Math.sqrt(viewX * viewX + viewZ * viewZ);
/* 360 */               newPitch = class_3532.method_15393((float)-(class_3532.method_15349(viewY, viewXZ) * 57.2957763671875D));
/* 361 */               newYaw = class_3532.method_15393((float)(class_3532.method_15349(viewZ, viewX) * 57.2957763671875D) - 90.0F);
/* 362 */               newPitch = Math.round(newPitch * 256.0F) / 256.0F;
/* 363 */               newYaw = Math.round(newYaw * 256.0F) / 256.0F;
/*     */             } 
/*     */             
/* 366 */             UUID newUuid = UUID.randomUUID();
/*     */             
/* 368 */             spawnEntries.add(new AxiomServerboundSpawnEntity.SpawnEntry(newUuid, position, newYaw, newPitch, entity
/*     */                   
/* 370 */                   .method_5667(), null));
/* 371 */             uuids.add(newUuid);
/*     */           } 
/*     */           
/* 374 */           deleteEntityAdditionalUndoOperation = new DeleteEntityAdditionalUndoOperation(uuids);
/*     */         } 
/*     */       } 
/*     */       
/* 378 */       int flags = HistoryEntry.MODIFIER_CAN_BE_UNDONE_INGAME;
/* 379 */       if (BuilderToolManager.keepExisting) {
/* 380 */         flags |= HistoryEntry.MODIFIER_KEEP_EXISTING;
/*     */       }
/* 382 */       RegionHelper.pushBlockRegionChangeOffset(this.blockRegion, (Long2ObjectMap)long2ObjectOpenHashMap, offset, description, flags, (AdditionalUndoOperation)deleteEntityAdditionalUndoOperation);
/*     */       
/* 384 */       if (!spawnEntries.isEmpty()) {
/* 385 */         (new AxiomServerboundSpawnEntity(spawnEntries)).send();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean scroll(int scroll) {
/* 392 */     if (this.pos1 == null || this.pos2 == null) return false; 
/* 393 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/* 394 */     if (class_638 == null) return false; 
/* 395 */     class_746 player = (class_310.method_1551()).field_1724;
/* 396 */     if (player == null) return false;
/*     */     
/* 398 */     this.reclone = false;
/*     */     
/* 400 */     if (this.regionOffset == null) {
/* 401 */       if (ClientEvents.builderToolNudgeScrollKeyBind.method_1434()) {
/* 402 */         nudge(scroll);
/* 403 */         return true;
/*     */       } 
/* 405 */       initiateClone((class_1937)class_638);
/*     */     } 
/*     */     
/* 408 */     if (this.regionOffset != null) {
/* 409 */       this.regionOffset.method_10104(BuilderTool.calculateDirection(), scroll);
/* 410 */       showTextInActionBar();
/*     */     } else {
/* 412 */       this.pendingAction.move(BuilderTool.calculateDirection(), scroll);
/*     */     } 
/* 414 */     return true;
/*     */   }
/*     */   
/*     */   private void nudge(int amount) {
/* 418 */     if (this.regionOffset != null || this.pos1 == null)
/* 419 */       return;  BuilderTool.nudge(this.pos1, this.pos2, amount);
/* 420 */     showTextInActionBar();
/*     */   }
/*     */   
/*     */   private void showTextInActionBar() {
/* 424 */     if (this.regionOffset != null) {
/* 425 */       int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 426 */       int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 427 */       int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 428 */       int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 429 */       int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 430 */       int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */       
/* 432 */       int offsetX = Math.floorDiv(minX + maxX, 2);
/* 433 */       int offsetY = Math.floorDiv(minY + maxY, 2);
/* 434 */       int offsetZ = Math.floorDiv(minZ + maxZ, 2);
/*     */       
/* 436 */       ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Offset: ").method_27692(class_124.field_1054)
/* 437 */           .method_10852((class_2561)class_2561.method_43470("" + this.regionOffset.method_10263() - offsetX + " ").method_27692(class_124.field_1061))
/* 438 */           .method_10852((class_2561)class_2561.method_43470("" + this.regionOffset.method_10264() - offsetY + " ").method_27692(class_124.field_1060))
/* 439 */           .method_10852((class_2561)class_2561.method_43470("" + this.regionOffset.method_10260() - offsetZ).method_27692(class_124.field_1075)));
/* 440 */     } else if (this.pos1 != null && this.pos2 != null) {
/* 441 */       int sizeX = Math.abs(this.pos1.method_10263() - this.pos2.method_10263()) + 1;
/* 442 */       int sizeY = Math.abs(this.pos1.method_10264() - this.pos2.method_10264()) + 1;
/* 443 */       int sizeZ = Math.abs(this.pos1.method_10260() - this.pos2.method_10260()) + 1;
/* 444 */       ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Size: ").method_27692(class_124.field_1054)
/* 445 */           .method_10852((class_2561)class_2561.method_43470("" + sizeX + " ").method_27692(class_124.field_1061))
/* 446 */           .method_10852((class_2561)class_2561.method_43470("" + sizeY + " ").method_27692(class_124.field_1060))
/* 447 */           .method_10852((class_2561)class_2561.method_43470("" + sizeZ).method_27692(class_124.field_1075)));
/*     */     } 
/*     */   }
/*     */   
/*     */   private void initiateClone(class_1937 level) {
/* 452 */     if (this.pendingCopyId != 0)
/*     */       return; 
/* 454 */     if (!BuilderTool.applyLimitBounds(this.pos1, this.pos2))
/*     */       return; 
/* 456 */     int randomId = ThreadLocalRandom.current().nextInt();
/* 457 */     int copyId = (randomId == 0) ? 1 : randomId;
/* 458 */     this.pendingCopyId = copyId;
/* 459 */     this.pendingAction.reset();
/* 460 */     this.reclone = false;
/*     */     
/* 462 */     int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 463 */     int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 464 */     int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 465 */     int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 466 */     int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 467 */     int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */     
/* 469 */     int offsetX = Math.floorDiv(minX + maxX, 2);
/* 470 */     int offsetY = Math.floorDiv(minY + maxY, 2);
/* 471 */     int offsetZ = Math.floorDiv(minZ + maxZ, 2);
/*     */     
/* 473 */     SelectionBuffer.AABB aABB = new SelectionBuffer.AABB(new class_2338(minX, minY, minZ), new class_2338(maxX, maxY, maxZ));
/* 474 */     SelectionBuffer selectionBuffer = ClientRestrictions.constrainSelection((SelectionBuffer)aABB);
/* 475 */     selectionBuffer.callCopy(false, BuilderToolManager.copyAir).thenAccept(copyResult -> {
/*     */           if (this.pendingCopyId != copyId) {
/*     */             return;
/*     */           }
/*     */           this.pendingCopyId = 0;
/*     */           if (copyResult.chunkedBlockRegion().isEmpty()) {
/*     */             reset(false);
/*     */             return;
/*     */           } 
/*     */           this.transformMatrix.identity();
/*     */           this.blockRegion = copyResult.chunkedBlockRegion();
/*     */           this.blockEntities = copyResult.blockEntities();
/*     */           this.regionOffset = new class_2338.class_2339(offsetX, offsetY, offsetZ);
/*     */           this.regionOffset.method_10100(this.pendingAction.moveX, this.pendingAction.moveY, this.pendingAction.moveZ);
/*     */           showTextInActionBar();
/*     */           this.blockRegion = this.blockRegion.rotate(class_2350.class_2351.field_11052, this.pendingAction.rotateY);
/*     */           this.transformMatrix.rotateY(this.pendingAction.rotateY);
/*     */           if (this.pendingAction.flipX) {
/*     */             this.blockRegion = this.blockRegion.flip(class_2350.class_2351.field_11048);
/*     */             this.transformMatrix.flip(class_2350.class_2351.field_11048);
/*     */           } 
/*     */           if (this.pendingAction.flipY) {
/*     */             this.blockRegion = this.blockRegion.flip(class_2350.class_2351.field_11052);
/*     */             this.transformMatrix.flip(class_2350.class_2351.field_11052);
/*     */           } 
/*     */           if (this.pendingAction.flipZ) {
/*     */             this.blockRegion = this.blockRegion.flip(class_2350.class_2351.field_11051);
/*     */             this.transformMatrix.flip(class_2350.class_2351.field_11051);
/*     */           } 
/*     */           this.pendingAction.reset();
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldRenderBlockOutline(class_2338 blockPos) {
/* 516 */     if (this.pos1 != null) {
/* 517 */       if (this.pos2 != null) {
/* 518 */         if (this.regionOffset != null) return false;
/*     */         
/* 520 */         int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 521 */         int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 522 */         int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 523 */         int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 524 */         int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 525 */         int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/* 526 */         int x = blockPos.method_10263();
/* 527 */         int y = blockPos.method_10264();
/* 528 */         int z = blockPos.method_10260();
/*     */         
/* 530 */         return (x < minX || x > maxX || y < minY || y > maxY || z < minZ || z > maxZ);
/*     */       } 
/* 532 */       return !blockPos.equals(this.pos1);
/*     */     } 
/*     */     
/* 535 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 540 */     return AxiomI18n.get("axiom.buildertool.clone");
/*     */   }
/*     */ 
/*     */   
/*     */   public List<String> getKeyHints() {
/* 545 */     if (this.regionOffset != null) {
/* 546 */       return List.of("Ctrl+R - Rotate", "Ctrl+F - Flip");
/*     */     }
/* 548 */     return List.of();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canBeReset() {
/* 554 */     return ((this.pos1 != null || this.pos2 != null || this.regionOffset != null) && !this.reclone);
/*     */   }
/*     */   
/*     */   public void reset(boolean apply) {
/* 558 */     if (apply && this.pos1 != null && this.pos2 != null && this.regionOffset != null && !this.reclone) {
/* 559 */       apply();
/*     */     }
/*     */     
/* 562 */     this.reclone = false;
/* 563 */     this.pos1 = null;
/* 564 */     this.pos2 = null;
/* 565 */     this.pendingCopyId = 0;
/* 566 */     this.pendingAction.reset();
/* 567 */     this.blockRegion = null;
/* 568 */     this.transformMatrix.identity();
/* 569 */     this.regionOffset = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Box getBox() {
/* 574 */     if (this.pos1 == null || this.regionOffset != null || this.reclone) return null; 
/* 575 */     return new Box((class_2338)this.pos1, (class_2338)this.pos2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBox(Box box) {
/* 580 */     this.pos1 = box.pos1().method_25503();
/* 581 */     this.pos2 = (box.pos2() == null) ? null : box.pos2().method_25503();
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 586 */     return EnumSet.of(AxiomPermission.BUILDERTOOL_CLONE, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\buildertools\CloneBuilderTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */