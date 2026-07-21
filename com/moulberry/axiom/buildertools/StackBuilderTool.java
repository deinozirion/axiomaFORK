/*     */ package com.moulberry.axiom.buildertools;
/*     */ 
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.hooks.ScreenRenderHook;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSpawnEntity;
/*     */ import com.moulberry.axiom.packets.SupportedProtocol;
/*     */ import com.moulberry.axiom.render.EffectRenderer;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.utils.Box;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import com.moulberry.axiom.world_modification.undo.AdditionalUndoOperation;
/*     */ import com.moulberry.axiom.world_modification.undo.DeleteEntityAdditionalUndoOperation;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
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
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_746;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StackBuilderTool
/*     */   implements BuilderTool
/*     */ {
/*  49 */   private class_2338.class_2339 pos1 = null;
/*  50 */   private class_2338.class_2339 pos2 = null;
/*  51 */   private class_2338.class_2339 stackDirections = null;
/*  52 */   private final ChunkedBlockRegion blockRegion = new ChunkedBlockRegion();
/*     */ 
/*     */   
/*     */   public void renderScreen(class_332 guiGraphics, int screenWidth, int screenHeight, float partialTick) {
/*  56 */     if (this.pos1 == null) {
/*  57 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  58 */           AxiomI18n.get("axiom.buildertool.first_point"), (class_310.method_1551()).field_1690.field_1886, 0);
/*  59 */     } else if (this.pos2 == null) {
/*  60 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  61 */           AxiomI18n.get("axiom.buildertool.second_point"), (class_310.method_1551()).field_1690.field_1904, 0);
/*  62 */     } else if (this.stackDirections == null) {
/*  63 */       if (ClientEvents.builderToolNudgeScrollKeyBind.method_1434()) {
/*  64 */         BuilderTool.renderScrollHelp(guiGraphics, screenWidth, screenHeight, 
/*  65 */             AxiomI18n.get("axiom.buildertool.scroll_nudge"), 0);
/*     */       } else {
/*  67 */         BuilderTool.renderScrollHelp(guiGraphics, screenWidth, screenHeight, 
/*  68 */             AxiomI18n.get("axiom.buildertool.stack.scroll"), 0);
/*  69 */         BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  70 */             AxiomI18n.get("axiom.buildertool.scroll_extend"), (class_310.method_1551()).field_1690.field_1871, 1);
/*     */       } 
/*     */     } else {
/*  73 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  74 */           AxiomI18n.get("axiom.buildertool.cancel"), (class_310.method_1551()).field_1690.field_1886, 0);
/*  75 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  76 */           AxiomI18n.get("axiom.buildertool.confirm"), (class_310.method_1551()).field_1690.field_1904, 1);
/*  77 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  78 */           AxiomI18n.get("axiom.buildertool.stack.stack_to"), (class_310.method_1551()).field_1690.field_1871, 2);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleInput(boolean nudgeForwards, boolean nudgeBackwards) {
/*  84 */     if (nudgeForwards) {
/*  85 */       nudge(1);
/*     */     }
/*  87 */     if (nudgeBackwards) {
/*  88 */       nudge(-1);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderWorld(class_4184 camera, long time, class_4587 matrices, Matrix4f projection) {
/*  94 */     if (this.stackDirections != null) {
/*  95 */       this.blockRegion.render(camera, class_243.field_1353, matrices, projection, 0.8F, 0.0F);
/*     */     }
/*     */     
/*  98 */     if (this.pos1 != null && (class_310.method_1551()).field_1755 == null && Keybinds.BUILDER_TOOL_DELETE.isDown()) {
/*  99 */       if (this.stackDirections == null) {
/* 100 */         BuilderTool.delete((class_2338)this.pos1, (this.pos2 != null) ? (class_2338)this.pos2 : (class_2338)this.pos1);
/*     */       }
/* 102 */       reset(false);
/*     */     } 
/*     */     
/* 105 */     if (this.pos1 != null && this.pos2 != null) {
/* 106 */       int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 107 */       int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 108 */       int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 109 */       int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 110 */       int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 111 */       int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */       
/* 113 */       if (this.stackDirections != null) {
/* 114 */         int stackDX = maxX - minX + 1;
/* 115 */         int stackDY = maxY - minY + 1;
/* 116 */         int stackDZ = maxZ - minZ + 1;
/*     */         
/* 118 */         if (this.stackDirections.method_10263() < 0) {
/* 119 */           minX += stackDX * this.stackDirections.method_10263();
/*     */         } else {
/* 121 */           maxX += stackDX * this.stackDirections.method_10263();
/*     */         } 
/* 123 */         if (this.stackDirections.method_10264() < 0) {
/* 124 */           minY += stackDY * this.stackDirections.method_10264();
/*     */         } else {
/* 126 */           maxY += stackDY * this.stackDirections.method_10264();
/*     */         } 
/* 128 */         if (this.stackDirections.method_10260() < 0) {
/* 129 */           minZ += stackDZ * this.stackDirections.method_10260();
/*     */         } else {
/* 131 */           maxZ += stackDZ * this.stackDirections.method_10260();
/*     */         } 
/*     */       } 
/*     */       
/* 135 */       BuilderTool.renderBoxWithArrow(BuilderTool.calculateDirection(), camera, time, matrices, projection, minX, minY, minZ, maxX, maxY, maxZ);
/* 136 */     } else if (this.pos1 != null) {
/* 137 */       float x = this.pos1.method_10263();
/* 138 */       float y = this.pos1.method_10264();
/* 139 */       float z = this.pos1.method_10260();
/*     */       
/* 141 */       EffectRenderer.renderBoundingBox(camera, time, matrices, new class_243(x, y, z), new class_243((x + 1.0F), (y + 1.0F), (z + 1.0F)), 3);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setPos1(class_2338 position) {
/* 148 */     if (this.stackDirections == null) {
/* 149 */       this.pos1 = position.method_25503();
/* 150 */       showTextInActionBar();
/*     */     } 
/* 152 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setPos2(class_2338 position) {
/* 157 */     if (this.stackDirections == null) {
/* 158 */       this.pos2 = position.method_25503();
/* 159 */       showTextInActionBar();
/*     */     } 
/* 161 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void leftClick(class_239 hitResult) {
/* 166 */     if (this.stackDirections != null) {
/* 167 */       reset(false);
/* 168 */     } else if (hitResult.method_17783() == class_239.class_240.field_1332) {
/* 169 */       this.pos1 = ((class_3965)hitResult).method_17777().method_25503();
/* 170 */       showTextInActionBar();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void rightClick(class_239 hitResult) {
/* 176 */     if (this.stackDirections != null) {
/* 177 */       reset(true);
/* 178 */     } else if (this.pos1 != null && hitResult.method_17783() == class_239.class_240.field_1332) {
/* 179 */       this.pos2 = ((class_3965)hitResult).method_17777().method_25503();
/* 180 */       showTextInActionBar();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void middleClick(class_239 hitResult) {
/* 186 */     if (hitResult.method_17783() == class_239.class_240.field_1332) {
/* 187 */       class_2338 blockPos = ((class_3965)hitResult).method_17777();
/* 188 */       if (this.stackDirections != null) {
/*     */ 
/*     */ 
/*     */         
/* 192 */         class_2338 newStackDirections = new class_2338(calculateStackToForAxis(blockPos, class_2350.class_2351.field_11048), calculateStackToForAxis(blockPos, class_2350.class_2351.field_11052), calculateStackToForAxis(blockPos, class_2350.class_2351.field_11051));
/*     */         
/* 194 */         if (!this.stackDirections.equals(newStackDirections)) {
/* 195 */           this.stackDirections.method_10101((class_2382)newStackDirections);
/* 196 */           recalculate((class_1937)(class_310.method_1551()).field_1687);
/*     */         }  return;
/*     */       } 
/* 199 */       if (this.pos1 == null) {
/* 200 */         this.pos1 = blockPos.method_25503();
/* 201 */       } else if (this.pos2 == null) {
/* 202 */         this.pos2 = blockPos.method_25503();
/*     */       } else {
/* 204 */         class_2338 pos = ((class_3965)hitResult).method_17777();
/* 205 */         BuilderTool.extend(pos, this.pos1, this.pos2);
/*     */       } 
/* 207 */       showTextInActionBar();
/*     */     } 
/*     */   }
/*     */   
/*     */   private int calculateStackToForAxis(class_2338 blockPos, class_2350.class_2351 axis) {
/* 212 */     int min = Math.min(this.pos1.method_30558(axis), this.pos2.method_30558(axis));
/* 213 */     int max = Math.max(this.pos1.method_30558(axis), this.pos2.method_30558(axis));
/* 214 */     int size = max - min + 1;
/* 215 */     if (blockPos.method_30558(axis) < min) {
/* 216 */       int delta = blockPos.method_30558(axis) - min;
/* 217 */       return (delta - size - 1) / size;
/* 218 */     }  if (blockPos.method_30558(axis) > max) {
/* 219 */       int delta = blockPos.method_30558(axis) - max;
/* 220 */       return (delta + size - 1) / size;
/*     */     } 
/* 222 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private void apply() {
/* 227 */     if (this.stackDirections != null && (this.stackDirections.method_10263() != 0 || this.stackDirections.method_10264() != 0 || this.stackDirections.method_10260() != 0)) {
/* 228 */       DeleteEntityAdditionalUndoOperation deleteEntityAdditionalUndoOperation; String description = AxiomI18n.get("axiom.history_description.stacked", new Object[] { NumberFormat.getInstance().format(this.blockRegion.count()) });
/*     */       
/* 230 */       int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 231 */       int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 232 */       int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 233 */       int sizeX = Math.abs(this.pos1.method_10263() - this.pos2.method_10263()) + 1;
/* 234 */       int sizeY = Math.abs(this.pos1.method_10264() - this.pos2.method_10264()) + 1;
/* 235 */       int sizeZ = Math.abs(this.pos1.method_10260() - this.pos2.method_10260()) + 1;
/*     */       
/* 237 */       AdditionalUndoOperation additionalUndoOperation = null;
/*     */       
/* 239 */       if (this.blockRegion.isEmpty())
/*     */         return; 
/* 241 */       List<AxiomServerboundSpawnEntity.SpawnEntry> spawnEntries = new ArrayList<>();
/*     */       
/* 243 */       class_638 level = (class_310.method_1551()).field_1687;
/* 244 */       if (level != null && ClientEvents.serverSupportsProtocol(SupportedProtocol.CREATE_ENTITY) && BuilderToolManager.copyEntities) {
/* 245 */         int posMinX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 246 */         int posMinY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 247 */         int posMinZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 248 */         int posMaxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 249 */         int posMaxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 250 */         int posMaxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */         
/* 252 */         class_238 bounds = new class_238(new class_243(posMinX, posMinY, posMinZ), new class_243((posMaxX + 1), (posMaxY + 1), (posMaxZ + 1)));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 257 */         List<class_1297> entities = level.method_8333((class_1297)(class_310.method_1551()).field_1724, bounds, BuilderTool::shouldEntityByCopied);
/*     */         
/* 259 */         if (!entities.isEmpty()) {
/* 260 */           List<UUID> uuids = new ArrayList<>();
/*     */           
/* 262 */           class_2487 emptyTag = new class_2487();
/*     */           
/* 264 */           int stackDX = (posMaxX - posMinX + 1) * (int)Math.signum(this.stackDirections.method_10263());
/* 265 */           int stackDY = (posMaxY - posMinY + 1) * (int)Math.signum(this.stackDirections.method_10264());
/* 266 */           int stackDZ = (posMaxZ - posMinZ + 1) * (int)Math.signum(this.stackDirections.method_10260());
/*     */           
/* 268 */           int stackMaxX = Math.abs(this.stackDirections.method_10263());
/* 269 */           int stackMaxY = Math.abs(this.stackDirections.method_10264());
/* 270 */           int stackMaxZ = Math.abs(this.stackDirections.method_10260());
/*     */           
/* 272 */           for (class_1297 entity : entities) {
/*     */             class_243 entityPos;
/* 274 */             if (entity instanceof class_1530) { class_1530 hangingEntity = (class_1530)entity;
/* 275 */               entityPos = class_243.method_24953((class_2382)hangingEntity.method_59940()); }
/*     */             else
/* 277 */             { entityPos = entity.method_19538(); }
/*     */ 
/*     */             
/* 280 */             double x = entityPos.field_1352;
/* 281 */             double y = entityPos.field_1351;
/* 282 */             double z = entityPos.field_1350;
/*     */             
/* 284 */             for (int stackX = 0; stackX <= stackMaxX; stackX++) {
/* 285 */               for (int stackY = 0; stackY <= stackMaxY; stackY++) {
/* 286 */                 for (int stackZ = 0; stackZ <= stackMaxZ; stackZ++) {
/* 287 */                   if (stackX != 0 || stackY != 0 || stackZ != 0) {
/*     */                     
/* 289 */                     class_243 position = new class_243(x + (stackX * stackDX), y + (stackY * stackDY), z + (stackZ * stackDZ));
/*     */                     
/* 291 */                     UUID uuid = UUID.randomUUID();
/* 292 */                     spawnEntries.add(new AxiomServerboundSpawnEntity.SpawnEntry(uuid, position, entity
/* 293 */                           .method_36454(), entity.method_36455(), entity
/* 294 */                           .method_5667(), emptyTag));
/* 295 */                     uuids.add(uuid);
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/* 301 */           deleteEntityAdditionalUndoOperation = new DeleteEntityAdditionalUndoOperation(uuids);
/*     */         } 
/*     */       } 
/*     */       
/* 305 */       int flags = HistoryEntry.MODIFIER_CAN_BE_UNDONE_INGAME;
/* 306 */       if (BuilderToolManager.keepExisting) {
/* 307 */         flags |= HistoryEntry.MODIFIER_KEEP_EXISTING;
/*     */       }
/* 309 */       RegionHelper.pushBlockRegionChangeWithNBT(this.blockRegion, description, flags, pos -> { int x = class_2338.method_10061(pos); int y = class_2338.method_10071(pos); int z = class_2338.method_10083(pos); x -= minX; y -= minY; z -= minZ; x %= sizeX; y %= sizeY; z %= sizeZ; if (x < 0) x += sizeX;  if (y < 0) y += sizeY;  if (z < 0) z += sizeZ;  return class_2338.method_10064(x + minX, y + minY, z + minZ); }(AdditionalUndoOperation)deleteEntityAdditionalUndoOperation);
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
/* 328 */       if (!spawnEntries.isEmpty()) {
/* 329 */         (new AxiomServerboundSpawnEntity(spawnEntries)).send();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean scroll(int scroll) {
/* 336 */     if (this.pos1 == null || this.pos2 == null) return false; 
/* 337 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/* 338 */     if (class_638 == null) return false; 
/* 339 */     class_746 player = (class_310.method_1551()).field_1724;
/* 340 */     if (player == null) return false;
/*     */     
/* 342 */     if (!BuilderTool.applyLimitBounds(this.pos1, this.pos2)) return true;
/*     */     
/* 344 */     class_2350 dir = BuilderTool.calculateDirection();
/*     */     
/* 346 */     if (this.stackDirections == null) {
/* 347 */       if (ClientEvents.builderToolNudgeScrollKeyBind.method_1434()) {
/* 348 */         nudge(scroll);
/* 349 */         return true;
/*     */       } 
/* 351 */       this.stackDirections = new class_2338.class_2339();
/*     */     } 
/*     */ 
/*     */     
/* 355 */     this.stackDirections.method_10104(dir, scroll);
/* 356 */     showTextInActionBar();
/*     */     
/* 358 */     recalculate((class_1937)class_638);
/*     */     
/* 360 */     return true;
/*     */   }
/*     */   
/*     */   private void recalculate(class_1937 level) {
/* 364 */     this.blockRegion.clear();
/*     */     
/* 366 */     int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 367 */     int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 368 */     int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 369 */     int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 370 */     int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 371 */     int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */     
/* 373 */     int stackDX = (maxX - minX + 1) * (int)Math.signum(this.stackDirections.method_10263());
/* 374 */     int stackDY = (maxY - minY + 1) * (int)Math.signum(this.stackDirections.method_10264());
/* 375 */     int stackDZ = (maxZ - minZ + 1) * (int)Math.signum(this.stackDirections.method_10260());
/*     */     
/* 377 */     int stackMaxX = Math.abs(this.stackDirections.method_10263());
/* 378 */     int stackMaxY = Math.abs(this.stackDirections.method_10264());
/* 379 */     int stackMaxZ = Math.abs(this.stackDirections.method_10260());
/*     */     
/* 381 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 382 */     for (int x = minX; x <= maxX; x++) {
/* 383 */       for (int y = minY; y <= maxY; y++) {
/* 384 */         for (int z = minZ; z <= maxZ; z++) {
/* 385 */           class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/* 386 */           if (BuilderToolManager.copyAir || !blockState.method_26215())
/* 387 */             for (int stackX = 0; stackX <= stackMaxX; stackX++) {
/* 388 */               for (int stackY = 0; stackY <= stackMaxY; stackY++) {
/* 389 */                 for (int stackZ = 0; stackZ <= stackMaxZ; stackZ++) {
/* 390 */                   if (stackX != 0 || stackY != 0 || stackZ != 0)
/*     */                   {
/* 392 */                     this.blockRegion.addBlock(x + stackX * stackDX, y + stackY * stackDY, z + stackZ * stackDZ, blockState);
/*     */                   }
/*     */                 } 
/*     */               } 
/*     */             }  
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void nudge(int amount) {
/* 403 */     if (this.stackDirections != null || this.pos1 == null)
/* 404 */       return;  BuilderTool.nudge(this.pos1, this.pos2, amount);
/* 405 */     showTextInActionBar();
/*     */   }
/*     */   
/*     */   private void showTextInActionBar() {
/* 409 */     if (this.stackDirections != null) {
/* 410 */       ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Stacks: ").method_27692(class_124.field_1054)
/* 411 */           .method_10852((class_2561)class_2561.method_43470("" + this.stackDirections.method_10263() + " ").method_27692(class_124.field_1061))
/* 412 */           .method_10852((class_2561)class_2561.method_43470("" + this.stackDirections.method_10264() + " ").method_27692(class_124.field_1060))
/* 413 */           .method_10852((class_2561)class_2561.method_43470("" + this.stackDirections.method_10260()).method_27692(class_124.field_1075)));
/* 414 */     } else if (this.pos1 != null && this.pos2 != null) {
/* 415 */       int sizeX = Math.abs(this.pos1.method_10263() - this.pos2.method_10263()) + 1;
/* 416 */       int sizeY = Math.abs(this.pos1.method_10264() - this.pos2.method_10264()) + 1;
/* 417 */       int sizeZ = Math.abs(this.pos1.method_10260() - this.pos2.method_10260()) + 1;
/* 418 */       ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Size: ").method_27692(class_124.field_1054)
/* 419 */           .method_10852((class_2561)class_2561.method_43470("" + sizeX + " ").method_27692(class_124.field_1061))
/* 420 */           .method_10852((class_2561)class_2561.method_43470("" + sizeY + " ").method_27692(class_124.field_1060))
/* 421 */           .method_10852((class_2561)class_2561.method_43470("" + sizeZ).method_27692(class_124.field_1075)));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRenderBlockOutline(class_2338 blockPos) {
/* 427 */     if (this.pos1 != null) {
/* 428 */       if (this.pos2 != null) {
/* 429 */         if (this.stackDirections != null) return false;
/*     */         
/* 431 */         int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 432 */         int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 433 */         int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 434 */         int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 435 */         int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 436 */         int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/* 437 */         int x = blockPos.method_10263();
/* 438 */         int y = blockPos.method_10264();
/* 439 */         int z = blockPos.method_10260();
/*     */         
/* 441 */         return (x < minX || x > maxX || y < minY || y > maxY || z < minZ || z > maxZ);
/*     */       } 
/* 443 */       return !blockPos.equals(this.pos1);
/*     */     } 
/*     */     
/* 446 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 451 */     return AxiomI18n.get("axiom.buildertool.stack");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeReset() {
/* 456 */     return (this.pos1 != null || this.pos2 != null || this.stackDirections != null);
/*     */   }
/*     */   
/*     */   public void reset(boolean apply) {
/* 460 */     if (apply && this.pos1 != null && this.pos2 != null && this.stackDirections != null) {
/* 461 */       apply();
/*     */     }
/*     */     
/* 464 */     this.pos1 = null;
/* 465 */     this.pos2 = null;
/* 466 */     this.blockRegion.clear();
/* 467 */     this.stackDirections = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Box getBox() {
/* 472 */     if (this.pos1 == null || this.stackDirections != null) return null; 
/* 473 */     return new Box((class_2338)this.pos1, (class_2338)this.pos2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBox(Box box) {
/* 478 */     this.pos1 = box.pos1().method_25503();
/* 479 */     this.pos2 = (box.pos2() == null) ? null : box.pos2().method_25503();
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 484 */     return EnumSet.of(AxiomPermission.BUILDERTOOL_STACK, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\buildertools\StackBuilderTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */