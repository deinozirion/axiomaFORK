/*     */ package com.moulberry.axiom.buildertools;
/*     */ 
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.hooks.ScreenRenderHook;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundManipulateEntity;
/*     */ import com.moulberry.axiom.packets.SupportedProtocol;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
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
/*     */ import com.moulberry.axiom.world_modification.undo.MoveEntityAdditionalUndoOperation;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ThreadLocalRandom;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1530;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_238;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2680;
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
/*     */ 
/*     */ public class MoveBuilderTool
/*     */   implements BuilderTool
/*     */ {
/*  57 */   private class_2338.class_2339 pos1 = null;
/*  58 */   private class_2338.class_2339 pos2 = null;
/*     */   private boolean overridingChunkRender = false;
/*  60 */   private final IntMatrix transformMatrix = new IntMatrix();
/*  61 */   private class_2338.class_2339 regionOffset = null;
/*     */   
/*  63 */   private ChunkedBlockRegion blockRegion = null;
/*  64 */   private Long2ObjectMap<CompressedBlockEntity> blockEntities = null;
/*     */   
/*  66 */   private final PendingAction pendingAction = new PendingAction();
/*  67 */   private int pendingCopyId = 0;
/*     */ 
/*     */   
/*     */   public void renderScreen(class_332 guiGraphics, int screenWidth, int screenHeight, float partialTick) {
/*  71 */     if (this.pos1 == null) {
/*  72 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  73 */           AxiomI18n.get("axiom.buildertool.first_point"), (class_310.method_1551()).field_1690.field_1886, 0);
/*  74 */     } else if (this.pos2 == null) {
/*  75 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  76 */           AxiomI18n.get("axiom.buildertool.second_point"), (class_310.method_1551()).field_1690.field_1904, 0);
/*  77 */     } else if (this.regionOffset == null) {
/*  78 */       if (ClientEvents.builderToolNudgeScrollKeyBind.method_1434()) {
/*  79 */         BuilderTool.renderScrollHelp(guiGraphics, screenWidth, screenHeight, 
/*  80 */             AxiomI18n.get("axiom.buildertool.scroll_nudge"), 0);
/*     */       } else {
/*  82 */         BuilderTool.renderScrollHelp(guiGraphics, screenWidth, screenHeight, 
/*  83 */             AxiomI18n.get("axiom.buildertool.move.scroll"), 0);
/*  84 */         BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  85 */             AxiomI18n.get("axiom.buildertool.scroll_extend"), (class_310.method_1551()).field_1690.field_1871, 1);
/*     */       } 
/*     */     } else {
/*  88 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  89 */           AxiomI18n.get("axiom.buildertool.cancel"), (class_310.method_1551()).field_1690.field_1886, 0);
/*  90 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  91 */           AxiomI18n.get("axiom.buildertool.confirm"), (class_310.method_1551()).field_1690.field_1904, 1);
/*  92 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  93 */           AxiomI18n.get("axiom.buildertool.move_to"), (class_310.method_1551()).field_1690.field_1871, 2);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleInput(boolean nudgeForwards, boolean nudgeBackwards) {
/*  99 */     if (nudgeForwards) {
/* 100 */       nudge(1);
/*     */     }
/* 102 */     if (nudgeBackwards) {
/* 103 */       nudge(-1);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderWorld(class_4184 camera, long time, class_4587 matrices, Matrix4f projection) {
/* 109 */     if (this.pos1 != null && (class_310.method_1551()).field_1755 == null && Keybinds.BUILDER_TOOL_DELETE.isDown()) {
/* 110 */       BuilderTool.delete((class_2338)this.pos1, (this.pos2 != null) ? (class_2338)this.pos2 : (class_2338)this.pos1);
/* 111 */       reset(false);
/*     */     } 
/*     */     
/* 114 */     if (this.regionOffset != null) {
/* 115 */       boolean rotatePressed = Keybinds.ROTATE_PLACEMENT.isPressed(false);
/* 116 */       boolean flipPressed = Keybinds.FLIP_PLACEMENT.isPressed(false);
/* 117 */       this.blockRegion = BuilderTool.handleMoveableBlockBuffer(camera, time, matrices, projection, this.blockRegion, (class_2338)this.regionOffset, this.transformMatrix, rotatePressed, flipPressed);
/*     */     }
/* 119 */     else if (this.pos1 != null && this.pos2 != null) {
/* 120 */       boolean rotatePressed = Keybinds.ROTATE_PLACEMENT.isPressed(false);
/* 121 */       boolean flipPressed = Keybinds.FLIP_PLACEMENT.isPressed(false);
/* 122 */       if (rotatePressed || flipPressed) {
/* 123 */         initiateMovement();
/*     */       }
/* 125 */       if (this.blockRegion != null) {
/* 126 */         if (rotatePressed) {
/* 127 */           this.blockRegion = this.blockRegion.rotate(class_2350.class_2351.field_11052, -1);
/* 128 */           this.transformMatrix.rotateY(-1);
/*     */         } 
/* 130 */         if (flipPressed) {
/* 131 */           class_2350 direction = BuilderTool.calculateDirection();
/* 132 */           this.blockRegion = this.blockRegion.flip(direction.method_10166());
/* 133 */           this.transformMatrix.flip(direction.method_10166());
/*     */         } 
/*     */       } else {
/* 136 */         if (rotatePressed) {
/* 137 */           this.pendingAction.rotateY(-1);
/*     */         }
/* 139 */         if (flipPressed) {
/* 140 */           class_2350 direction = BuilderTool.calculateDirection();
/* 141 */           switch (direction.method_10166()) { case field_11048:
/* 142 */               this.pendingAction.flipX(); break;
/* 143 */             case field_11052: this.pendingAction.flipY(); break;
/* 144 */             case field_11051: this.pendingAction.flipZ();
/*     */               break; }
/*     */         
/*     */         } 
/*     */       } 
/* 149 */       int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 150 */       int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 151 */       int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 152 */       int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 153 */       int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 154 */       int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */       
/* 156 */       BuilderTool.renderBoxWithArrow(BuilderTool.calculateDirection(), camera, time, matrices, projection, minX, minY, minZ, maxX, maxY, maxZ);
/* 157 */     } else if (this.pos1 != null) {
/* 158 */       float x = this.pos1.method_10263();
/* 159 */       float y = this.pos1.method_10264();
/* 160 */       float z = this.pos1.method_10260();
/*     */       
/* 162 */       if (this.regionOffset != null) {
/* 163 */         x += this.regionOffset.method_10263();
/* 164 */         y += this.regionOffset.method_10264();
/* 165 */         z += this.regionOffset.method_10260();
/*     */       } 
/*     */       
/* 168 */       EffectRenderer.renderBoundingBox(camera, time, matrices, new class_243(x, y, z), new class_243((x + 1.0F), (y + 1.0F), (z + 1.0F)), 3);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setPos1(class_2338 position) {
/* 175 */     if (this.regionOffset == null) {
/* 176 */       this.pos1 = position.method_25503();
/* 177 */       showTextInActionBar();
/*     */     } 
/* 179 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setPos2(class_2338 position) {
/* 184 */     if (this.regionOffset == null) {
/* 185 */       this.pos2 = position.method_25503();
/* 186 */       showTextInActionBar();
/*     */     } 
/* 188 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void leftClick(class_239 hitResult) {
/* 193 */     if (this.regionOffset != null) {
/* 194 */       reset(false);
/* 195 */     } else if (hitResult.method_17783() == class_239.class_240.field_1332) {
/* 196 */       this.pos1 = ((class_3965)hitResult).method_17777().method_25503();
/* 197 */       showTextInActionBar();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void rightClick(class_239 hitResult) {
/* 203 */     if (this.regionOffset != null) {
/* 204 */       reset(true);
/* 205 */     } else if (this.pos1 != null && hitResult.method_17783() == class_239.class_240.field_1332) {
/* 206 */       this.pos2 = ((class_3965)hitResult).method_17777().method_25503();
/* 207 */       showTextInActionBar();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void middleClick(class_239 hitResult) {
/* 213 */     if (hitResult.method_17783() == class_239.class_240.field_1333 && this.regionOffset != null && (class_310.method_1551()).field_1724 != null)
/* 214 */     { this.regionOffset.method_10101((class_2382)(class_310.method_1551()).field_1724.method_24515());
/* 215 */       showTextInActionBar(); }
/* 216 */     else if (hitResult.method_17783() == class_239.class_240.field_1332 && hitResult instanceof class_3965) { class_3965 blockHitResult = (class_3965)hitResult;
/* 217 */       if (this.regionOffset != null) {
/* 218 */         BuilderTool.setOffsetFromBlock(blockHitResult, this.regionOffset, (class_2338)this.pos1, (class_2338)this.pos2);
/* 219 */       } else if (this.pos1 == null) {
/* 220 */         this.pos1 = blockHitResult.method_17777().method_25503();
/* 221 */       } else if (this.pos2 == null) {
/* 222 */         this.pos2 = blockHitResult.method_17777().method_25503();
/*     */       } else {
/* 224 */         class_2338 pos = ((class_3965)hitResult).method_17777();
/* 225 */         BuilderTool.extend(pos, this.pos1, this.pos2);
/*     */       } 
/* 227 */       showTextInActionBar(); }
/*     */   
/*     */   }
/*     */   
/*     */   private void apply() {
/* 232 */     if (this.regionOffset != null) {
/* 233 */       Long2ObjectOpenHashMap long2ObjectOpenHashMap; MoveEntityAdditionalUndoOperation moveEntityAdditionalUndoOperation; class_2338 offset = this.regionOffset.method_10062();
/*     */       
/* 235 */       ChunkedBlockRegion blockRegion = this.blockRegion;
/* 236 */       class_2338 min = blockRegion.min();
/* 237 */       class_2338 max = blockRegion.max();
/* 238 */       int minX = Math.min(min.method_10263(), max.method_10263());
/* 239 */       int minY = Math.min(min.method_10264(), max.method_10264());
/* 240 */       int minZ = Math.min(min.method_10260(), max.method_10260());
/* 241 */       int maxX = Math.max(min.method_10263(), max.method_10263());
/* 242 */       int maxY = Math.max(min.method_10264(), max.method_10264());
/* 243 */       int maxZ = Math.max(min.method_10260(), max.method_10260());
/*     */       
/* 245 */       float partialX = ((maxX - minX) % 2) / 2.0F;
/* 246 */       float partialY = ((maxY - minY) % 2) / 2.0F;
/* 247 */       float partialZ = ((maxZ - minZ) % 2) / 2.0F;
/* 248 */       int shiftX = (int)-Math.floor(this.transformMatrix.transformDoubleX(partialX, partialY, partialZ));
/* 249 */       int shiftY = (int)-Math.floor(this.transformMatrix.transformDoubleY(partialX, partialY, partialZ));
/* 250 */       int shiftZ = (int)-Math.floor(this.transformMatrix.transformDoubleZ(partialX, partialY, partialZ));
/*     */       
/* 252 */       offset = offset.method_10069(shiftX, shiftY, shiftZ);
/*     */       
/* 254 */       minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263()) - offset.method_10263();
/* 255 */       minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264()) - offset.method_10264();
/* 256 */       minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260()) - offset.method_10260();
/* 257 */       maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263()) - offset.method_10263();
/* 258 */       maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264()) - offset.method_10264();
/* 259 */       maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260()) - offset.method_10260();
/*     */       
/* 261 */       String description = AxiomI18n.get("axiom.history_description.moved", new Object[] { NumberFormat.getInstance().format(blockRegion.count()) });
/*     */       
/* 263 */       if (BuilderToolManager.keepExisting) {
/* 264 */         class_638 class_638 = (class_310.method_1551()).field_1687;
/* 265 */         if (class_638 != null) {
/* 266 */           blockRegion = new ChunkedBlockRegion();
/* 267 */           ChunkedBlockRegion blockRegionF = blockRegion;
/* 268 */           int offsetX = offset.method_10263();
/* 269 */           int offsetY = offset.method_10264();
/* 270 */           int offsetZ = offset.method_10260();
/* 271 */           int minXF = minX;
/* 272 */           int minYF = minY;
/* 273 */           int minZF = minZ;
/* 274 */           int maxXF = maxX;
/* 275 */           int maxYF = maxY;
/* 276 */           int maxZF = maxZ;
/* 277 */           class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 278 */           this.blockRegion.forEachEntry((x, y, z, blockState) -> {
/*     */                 if (x >= minXF && x <= maxXF && y >= minYF && y <= maxYF && z >= minZF && z <= maxZF) {
/*     */                   blockRegionF.addBlock(x, y, z, blockState);
/*     */                   
/*     */                   return;
/*     */                 } 
/*     */                 class_2680 existingState = level.method_8320((class_2338)mutableBlockPos.method_10103(x + offsetX, y + offsetY, z + offsetZ));
/*     */                 if (existingState.method_26215()) {
/*     */                   blockRegionF.addBlock(x, y, z, blockState);
/*     */                 }
/*     */               });
/*     */         } 
/*     */       } 
/* 291 */       for (int x = minX; x <= maxX; x++) {
/* 292 */         for (int y = minY; y <= maxY; y++) {
/* 293 */           for (int z = minZ; z <= maxZ; z++) {
/* 294 */             blockRegion.addBlockIfNotPresent(x, y, z, class_2246.field_10124.method_9564());
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 300 */       if (this.blockEntities.isEmpty() || this.transformMatrix.isIdentity()) {
/* 301 */         Long2ObjectMap<CompressedBlockEntity> blockEntities = this.blockEntities;
/*     */       } else {
/* 303 */         long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/* 304 */         for (ObjectIterator<Long2ObjectMap.Entry<CompressedBlockEntity>> objectIterator = this.blockEntities.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<CompressedBlockEntity> entry = objectIterator.next();
/* 305 */           long pos = entry.getLongKey();
/* 306 */           int i = class_2338.method_10061(pos);
/* 307 */           int y = class_2338.method_10071(pos);
/* 308 */           int z = class_2338.method_10083(pos);
/*     */           
/* 310 */           int nx = this.transformMatrix.transformX(i, y, z);
/* 311 */           int ny = this.transformMatrix.transformY(i, y, z);
/* 312 */           int nz = this.transformMatrix.transformZ(i, y, z);
/*     */           
/* 314 */           if (!blockRegion.getBlockStateOrAir(nx, ny, nz).method_26215()) {
/* 315 */             long2ObjectOpenHashMap.put(class_2338.method_10064(nx, ny, nz), entry.getValue());
/*     */           } }
/*     */       
/*     */       } 
/*     */       
/* 320 */       if (blockRegion.isEmpty())
/*     */         return; 
/* 322 */       AdditionalUndoOperation additionalUndoOperation = null;
/*     */       
/* 324 */       List<AxiomServerboundManipulateEntity.ManipulateEntry> manipulateEntries = new ArrayList<>();
/*     */       
/* 326 */       class_638 level = (class_310.method_1551()).field_1687;
/* 327 */       if (level != null && ClientEvents.serverSupportsProtocol(SupportedProtocol.MANIPULATE_ENTITY) && BuilderToolManager.copyEntities) {
/* 328 */         minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 329 */         minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 330 */         minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 331 */         maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 332 */         maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 333 */         maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */         
/* 335 */         class_238 bounds = new class_238(new class_243(minX, minY, minZ), new class_243((maxX + 1), (maxY + 1), (maxZ + 1)));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 340 */         int originalOffsetX = Math.floorDiv(minX + maxX, 2);
/* 341 */         int originalOffsetY = Math.floorDiv(minY + maxY, 2);
/* 342 */         int originalOffsetZ = Math.floorDiv(minZ + maxZ, 2);
/*     */         
/* 344 */         List<class_1297> entities = level.method_8333((class_1297)(class_310.method_1551()).field_1724, bounds, BuilderTool::shouldEntityByCopied);
/*     */         
/* 346 */         if (!entities.isEmpty()) {
/* 347 */           List<MoveEntityAdditionalUndoOperation.UUIDAndPosition> positions = new ArrayList<>();
/*     */           
/* 349 */           for (class_1297 entity : entities) {
/*     */             class_243 entityPos, position; float newYaw, newPitch;
/* 351 */             if (entity instanceof class_1530) { class_1530 hangingEntity = (class_1530)entity;
/* 352 */               entityPos = class_243.method_24953((class_2382)hangingEntity.method_59940()); }
/*     */             else
/* 354 */             { entityPos = entity.method_19538(); }
/*     */ 
/*     */             
/* 357 */             double d1 = entityPos.field_1352 - originalOffsetX - 0.5D;
/* 358 */             double y = entityPos.field_1351 - originalOffsetY - 0.5D;
/* 359 */             double z = entityPos.field_1350 - originalOffsetZ - 0.5D;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 365 */             if (this.transformMatrix.isIdentity()) {
/* 366 */               position = new class_243(d1 + offset.method_10263() + 0.5D, y + offset.method_10264() + 0.5D, z + offset.method_10260() + 0.5D);
/* 367 */               newYaw = entity.method_36454();
/* 368 */               newPitch = entity.method_36455();
/*     */             } else {
/* 370 */               double nx = this.transformMatrix.transformDoubleX(d1, y, z);
/* 371 */               double ny = this.transformMatrix.transformDoubleY(d1, y, z);
/* 372 */               double nz = this.transformMatrix.transformDoubleZ(d1, y, z);
/*     */               
/* 374 */               position = new class_243(nx + offset.method_10263() + 0.5D, ny + offset.method_10264() + 0.5D, nz + offset.method_10260() + 0.5D);
/*     */               
/* 376 */               class_243 viewVector = entity.method_5828(1.0F);
/*     */               
/* 378 */               double viewX = this.transformMatrix.transformDoubleX(viewVector.field_1352, viewVector.field_1351, viewVector.field_1350);
/* 379 */               double viewY = this.transformMatrix.transformDoubleY(viewVector.field_1352, viewVector.field_1351, viewVector.field_1350);
/* 380 */               double viewZ = this.transformMatrix.transformDoubleZ(viewVector.field_1352, viewVector.field_1351, viewVector.field_1350);
/*     */               
/* 382 */               double viewXZ = Math.sqrt(viewX * viewX + viewZ * viewZ);
/* 383 */               newPitch = class_3532.method_15393((float)-(class_3532.method_15349(viewY, viewXZ) * 57.2957763671875D));
/* 384 */               newYaw = class_3532.method_15393((float)(class_3532.method_15349(viewZ, viewX) * 57.2957763671875D) - 90.0F);
/* 385 */               newPitch = Math.round(newPitch * 256.0F) / 256.0F;
/* 386 */               newYaw = Math.round(newYaw * 256.0F) / 256.0F;
/*     */             } 
/*     */             
/* 389 */             manipulateEntries.add(new AxiomServerboundManipulateEntity.ManipulateEntry(entity
/* 390 */                   .method_5667(), Set.of(), position, newYaw, newPitch, null));
/*     */ 
/*     */             
/* 393 */             positions.add(new MoveEntityAdditionalUndoOperation.UUIDAndPosition(entity.method_5667(), entityPos, entity
/* 394 */                   .method_36454(), entity.method_36455()));
/*     */           } 
/*     */           
/* 397 */           moveEntityAdditionalUndoOperation = new MoveEntityAdditionalUndoOperation(positions);
/*     */         } 
/*     */       } 
/*     */       
/* 401 */       RegionHelper.pushBlockRegionChangeOffset(blockRegion, (Long2ObjectMap)long2ObjectOpenHashMap, offset, description, HistoryEntry.MODIFIER_CAN_BE_UNDONE_INGAME, (AdditionalUndoOperation)moveEntityAdditionalUndoOperation);
/*     */ 
/*     */       
/* 404 */       if (!manipulateEntries.isEmpty()) {
/* 405 */         (new AxiomServerboundManipulateEntity(manipulateEntries)).send();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean scroll(int scroll) {
/* 412 */     if (this.pos1 == null || this.pos2 == null) return false; 
/* 413 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/* 414 */     if (class_638 == null) return false; 
/* 415 */     class_746 player = (class_310.method_1551()).field_1724;
/* 416 */     if (player == null) return false;
/*     */     
/* 418 */     if (this.regionOffset == null) {
/* 419 */       if (ClientEvents.builderToolNudgeScrollKeyBind.method_1434()) {
/* 420 */         nudge(scroll);
/* 421 */         return true;
/*     */       } 
/* 423 */       initiateMovement();
/*     */     } 
/*     */     
/* 426 */     if (this.regionOffset != null) {
/* 427 */       this.regionOffset.method_10104(BuilderTool.calculateDirection(), scroll);
/* 428 */       showTextInActionBar();
/*     */     } else {
/* 430 */       this.pendingAction.move(BuilderTool.calculateDirection(), scroll);
/*     */     } 
/* 432 */     return true;
/*     */   }
/*     */   
/*     */   private void nudge(int amount) {
/* 436 */     if (this.regionOffset != null || this.pos1 == null)
/* 437 */       return;  BuilderTool.nudge(this.pos1, this.pos2, amount);
/* 438 */     showTextInActionBar();
/*     */   }
/*     */   
/*     */   private void showTextInActionBar() {
/* 442 */     if (this.regionOffset != null) {
/* 443 */       int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 444 */       int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 445 */       int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 446 */       int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 447 */       int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 448 */       int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */       
/* 450 */       int offsetX = Math.floorDiv(minX + maxX, 2);
/* 451 */       int offsetY = Math.floorDiv(minY + maxY, 2);
/* 452 */       int offsetZ = Math.floorDiv(minZ + maxZ, 2);
/*     */       
/* 454 */       ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Offset: ").method_27692(class_124.field_1054)
/* 455 */           .method_10852((class_2561)class_2561.method_43470("" + this.regionOffset.method_10263() - offsetX + " ").method_27692(class_124.field_1061))
/* 456 */           .method_10852((class_2561)class_2561.method_43470("" + this.regionOffset.method_10264() - offsetY + " ").method_27692(class_124.field_1060))
/* 457 */           .method_10852((class_2561)class_2561.method_43470("" + this.regionOffset.method_10260() - offsetZ).method_27692(class_124.field_1075)));
/* 458 */     } else if (this.pos1 != null && this.pos2 != null) {
/* 459 */       int sizeX = Math.abs(this.pos1.method_10263() - this.pos2.method_10263()) + 1;
/* 460 */       int sizeY = Math.abs(this.pos1.method_10264() - this.pos2.method_10264()) + 1;
/* 461 */       int sizeZ = Math.abs(this.pos1.method_10260() - this.pos2.method_10260()) + 1;
/* 462 */       ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Size: ").method_27692(class_124.field_1054)
/* 463 */           .method_10852((class_2561)class_2561.method_43470("" + sizeX + " ").method_27692(class_124.field_1061))
/* 464 */           .method_10852((class_2561)class_2561.method_43470("" + sizeY + " ").method_27692(class_124.field_1060))
/* 465 */           .method_10852((class_2561)class_2561.method_43470("" + sizeZ).method_27692(class_124.field_1075)));
/*     */     } 
/*     */   }
/*     */   
/*     */   private void initiateMovement() {
/* 470 */     if (this.pendingCopyId != 0)
/*     */       return; 
/* 472 */     if (!BuilderTool.applyLimitBounds(this.pos1, this.pos2))
/*     */       return; 
/* 474 */     int randomId = ThreadLocalRandom.current().nextInt();
/* 475 */     int copyId = (randomId == 0) ? 1 : randomId;
/* 476 */     this.pendingCopyId = copyId;
/* 477 */     this.pendingAction.reset();
/*     */     
/* 479 */     int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 480 */     int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 481 */     int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 482 */     int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 483 */     int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 484 */     int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */     
/* 486 */     int offsetX = Math.floorDiv(minX + maxX, 2);
/* 487 */     int offsetY = Math.floorDiv(minY + maxY, 2);
/* 488 */     int offsetZ = Math.floorDiv(minZ + maxZ, 2);
/*     */     
/* 490 */     SelectionBuffer.AABB aABB = new SelectionBuffer.AABB(new class_2338(minX, minY, minZ), new class_2338(maxX, maxY, maxZ));
/* 491 */     SelectionBuffer selectionBuffer = ClientRestrictions.constrainSelection((SelectionBuffer)aABB);
/* 492 */     selectionBuffer.callCopy(false, BuilderToolManager.copyAir).thenAccept(copyResult -> {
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
/*     */           if (!this.overridingChunkRender) {
/*     */             ChunkRenderOverrider.INSTANCE.acquire("MoveBuilderTool");
/*     */             this.overridingChunkRender = true;
/*     */           } 
/*     */           this.blockRegion.forEachEntry(());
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldRenderBlockOutline(class_2338 blockPos) {
/* 542 */     if (this.pos1 != null) {
/* 543 */       if (this.pos2 != null) {
/* 544 */         if (this.regionOffset != null) return false;
/*     */         
/* 546 */         int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 547 */         int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 548 */         int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 549 */         int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 550 */         int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 551 */         int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/* 552 */         int x = blockPos.method_10263();
/* 553 */         int y = blockPos.method_10264();
/* 554 */         int z = blockPos.method_10260();
/*     */         
/* 556 */         return (x < minX || x > maxX || y < minY || y > maxY || z < minZ || z > maxZ);
/*     */       } 
/* 558 */       return !blockPos.equals(this.pos1);
/*     */     } 
/*     */     
/* 561 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 566 */     return AxiomI18n.get("axiom.buildertool.move");
/*     */   }
/*     */ 
/*     */   
/*     */   public List<String> getKeyHints() {
/* 571 */     if (this.regionOffset != null) {
/* 572 */       return List.of("Ctrl+R - Rotate", "Ctrl+F - Flip");
/*     */     }
/* 574 */     return List.of();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canBeReset() {
/* 580 */     return (this.pos1 != null || this.pos2 != null || this.regionOffset != null);
/*     */   }
/*     */   
/*     */   public void reset(boolean apply) {
/* 584 */     if (apply && this.pos1 != null && this.pos2 != null && this.regionOffset != null) {
/* 585 */       apply();
/*     */     }
/*     */     
/* 588 */     this.pos1 = null;
/* 589 */     this.pos2 = null;
/* 590 */     this.pendingCopyId = 0;
/* 591 */     this.pendingAction.reset();
/* 592 */     this.blockRegion = null;
/* 593 */     this.transformMatrix.identity();
/* 594 */     this.regionOffset = null;
/*     */     
/* 596 */     if (this.overridingChunkRender) {
/* 597 */       ChunkRenderOverrider.INSTANCE.release("MoveBuilderTool");
/* 598 */       this.overridingChunkRender = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Box getBox() {
/* 604 */     if (this.pos1 == null || this.regionOffset != null) return null; 
/* 605 */     return new Box((class_2338)this.pos1, (class_2338)this.pos2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBox(Box box) {
/* 610 */     this.pos1 = box.pos1().method_25503();
/* 611 */     this.pos2 = (box.pos2() == null) ? null : box.pos2().method_25503();
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 616 */     return EnumSet.of(AxiomPermission.BUILDERTOOL_MOVE, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\buildertools\MoveBuilderTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */