/*     */ package com.moulberry.axiom.buildertools;
/*     */ 
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.axiom.collections.Position2ObjectMap;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.hooks.ScreenRenderHook;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.EffectRenderer;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.utils.Box;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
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
/*     */ 
/*     */ public class SmearBuilderTool
/*     */   implements BuilderTool
/*     */ {
/*  38 */   private class_2338.class_2339 pos1 = null;
/*  39 */   private class_2338.class_2339 pos2 = null;
/*  40 */   private class_2338.class_2339 smearDirections = null;
/*  41 */   private final ChunkedBlockRegion blockRegion = new ChunkedBlockRegion();
/*     */ 
/*     */   
/*     */   public void renderScreen(class_332 guiGraphics, int screenWidth, int screenHeight, float partialTick) {
/*  45 */     if (this.pos1 == null) {
/*  46 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  47 */           AxiomI18n.get("axiom.buildertool.first_point"), (class_310.method_1551()).field_1690.field_1886, 0);
/*  48 */     } else if (this.pos2 == null) {
/*  49 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  50 */           AxiomI18n.get("axiom.buildertool.second_point"), (class_310.method_1551()).field_1690.field_1904, 0);
/*  51 */     } else if (this.smearDirections == null) {
/*  52 */       if (ClientEvents.builderToolNudgeScrollKeyBind.method_1434()) {
/*  53 */         BuilderTool.renderScrollHelp(guiGraphics, screenWidth, screenHeight, 
/*  54 */             AxiomI18n.get("axiom.buildertool.scroll_nudge"), 0);
/*     */       } else {
/*  56 */         BuilderTool.renderScrollHelp(guiGraphics, screenWidth, screenHeight, 
/*  57 */             AxiomI18n.get("axiom.buildertool.smear.scroll"), 0);
/*  58 */         BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  59 */             AxiomI18n.get("axiom.buildertool.scroll_extend"), (class_310.method_1551()).field_1690.field_1871, 1);
/*     */       } 
/*     */     } else {
/*  62 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  63 */           AxiomI18n.get("axiom.buildertool.cancel"), (class_310.method_1551()).field_1690.field_1886, 0);
/*  64 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  65 */           AxiomI18n.get("axiom.buildertool.confirm"), (class_310.method_1551()).field_1690.field_1904, 1);
/*  66 */       BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/*  67 */           AxiomI18n.get("axiom.buildertool.smear.smear_to"), (class_310.method_1551()).field_1690.field_1871, 2);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleInput(boolean nudgeForwards, boolean nudgeBackwards) {
/*  73 */     if (nudgeForwards) {
/*  74 */       nudge(1);
/*     */     }
/*  76 */     if (nudgeBackwards) {
/*  77 */       nudge(-1);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderWorld(class_4184 camera, long time, class_4587 matrices, Matrix4f projection) {
/*  83 */     if (this.smearDirections != null) {
/*  84 */       this.blockRegion.render(camera, class_243.field_1353, matrices, projection, 0.8F, 0.0F);
/*     */     }
/*     */     
/*  87 */     if (this.pos1 != null && (class_310.method_1551()).field_1755 == null && Keybinds.BUILDER_TOOL_DELETE.isDown()) {
/*  88 */       if (this.smearDirections == null) {
/*  89 */         BuilderTool.delete((class_2338)this.pos1, (this.pos2 != null) ? (class_2338)this.pos2 : (class_2338)this.pos1);
/*     */       }
/*  91 */       reset(false);
/*     */     } 
/*     */     
/*  94 */     if (this.pos1 != null && this.pos2 != null) {
/*  95 */       int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/*  96 */       int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/*  97 */       int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/*  98 */       int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/*  99 */       int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 100 */       int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */       
/* 102 */       if (this.smearDirections != null) {
/* 103 */         minX += this.smearDirections.method_10263();
/* 104 */         minY += this.smearDirections.method_10264();
/* 105 */         minZ += this.smearDirections.method_10260();
/* 106 */         maxX += this.smearDirections.method_10263();
/* 107 */         maxY += this.smearDirections.method_10264();
/* 108 */         maxZ += this.smearDirections.method_10260();
/*     */       } 
/*     */       
/* 111 */       BuilderTool.renderBoxWithArrow(BuilderTool.calculateDirection(), camera, time, matrices, projection, minX, minY, minZ, maxX, maxY, maxZ);
/* 112 */     } else if (this.pos1 != null) {
/* 113 */       float x = this.pos1.method_10263();
/* 114 */       float y = this.pos1.method_10264();
/* 115 */       float z = this.pos1.method_10260();
/*     */       
/* 117 */       EffectRenderer.renderBoundingBox(camera, time, matrices, new class_243(x, y, z), new class_243((x + 1.0F), (y + 1.0F), (z + 1.0F)), 3);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setPos1(class_2338 position) {
/* 124 */     if (this.smearDirections == null) {
/* 125 */       this.pos1 = position.method_25503();
/* 126 */       showTextInActionBar();
/*     */     } 
/* 128 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setPos2(class_2338 position) {
/* 133 */     if (this.smearDirections == null) {
/* 134 */       this.pos2 = position.method_25503();
/* 135 */       showTextInActionBar();
/*     */     } 
/* 137 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void leftClick(class_239 hitResult) {
/* 142 */     if (this.smearDirections != null) {
/* 143 */       reset(false);
/* 144 */     } else if (hitResult.method_17783() == class_239.class_240.field_1332) {
/* 145 */       this.pos1 = ((class_3965)hitResult).method_17777().method_25503();
/* 146 */       showTextInActionBar();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void rightClick(class_239 hitResult) {
/* 152 */     if (this.smearDirections != null) {
/* 153 */       reset(true);
/* 154 */     } else if (this.pos1 != null && hitResult.method_17783() == class_239.class_240.field_1332) {
/* 155 */       this.pos2 = ((class_3965)hitResult).method_17777().method_25503();
/* 156 */       showTextInActionBar();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void middleClick(class_239 hitResult) {
/* 162 */     if (hitResult.method_17783() == class_239.class_240.field_1332 && hitResult instanceof class_3965) { class_3965 blockHitResult = (class_3965)hitResult;
/* 163 */       if (this.smearDirections != null) {
/* 164 */         int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 165 */         int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 166 */         int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 167 */         int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 168 */         int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 169 */         int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */         
/* 171 */         class_2338 target = blockHitResult.method_17777().method_10093(blockHitResult.method_17780());
/*     */         
/* 173 */         if (target.method_10263() < minX) {
/* 174 */           this.smearDirections.method_33097(target.method_10263() - minX);
/* 175 */         } else if (target.method_10263() > maxX) {
/* 176 */           this.smearDirections.method_33097(target.method_10263() - maxX);
/*     */         } else {
/* 178 */           this.smearDirections.method_33097(0);
/*     */         } 
/*     */         
/* 181 */         if (target.method_10264() < minY) {
/* 182 */           this.smearDirections.method_33098(target.method_10264() - minY);
/* 183 */         } else if (target.method_10264() > maxY) {
/* 184 */           this.smearDirections.method_33098(target.method_10264() - maxY);
/*     */         } else {
/* 186 */           this.smearDirections.method_33098(0);
/*     */         } 
/*     */         
/* 189 */         if (target.method_10260() < minZ) {
/* 190 */           this.smearDirections.method_33099(target.method_10260() - minZ);
/* 191 */         } else if (target.method_10260() > maxZ) {
/* 192 */           this.smearDirections.method_33099(target.method_10260() - maxZ);
/*     */         } else {
/* 194 */           this.smearDirections.method_33099(0);
/*     */         } 
/*     */         
/* 197 */         updateSmear();
/* 198 */       } else if (this.pos1 == null) {
/* 199 */         this.pos1 = blockHitResult.method_17777().method_25503();
/* 200 */       } else if (this.pos2 == null) {
/* 201 */         this.pos2 = blockHitResult.method_17777().method_25503();
/*     */       } else {
/* 203 */         class_2338 pos = ((class_3965)hitResult).method_17777();
/* 204 */         BuilderTool.extend(pos, this.pos1, this.pos2);
/*     */       } 
/* 206 */       showTextInActionBar(); }
/*     */   
/*     */   }
/*     */   
/*     */   private void apply() {
/* 211 */     if (this.smearDirections != null && (this.smearDirections.method_10263() != 0 || this.smearDirections.method_10264() != 0 || this.smearDirections.method_10260() != 0)) {
/* 212 */       String description = AxiomI18n.get("axiom.history_description.smeared", new Object[] { NumberFormat.getInstance().format(this.blockRegion.count()) });
/*     */       
/* 214 */       int flags = HistoryEntry.MODIFIER_CAN_BE_UNDONE_INGAME;
/* 215 */       if (BuilderToolManager.keepExisting) {
/* 216 */         flags |= HistoryEntry.MODIFIER_KEEP_EXISTING;
/*     */       }
/* 218 */       RegionHelper.pushBlockRegionChangeWithNBT(this.blockRegion, description, flags, null);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean scroll(int scroll) {
/* 224 */     if (this.pos1 == null || this.pos2 == null) return false; 
/* 225 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/* 226 */     if (class_638 == null) return false; 
/* 227 */     class_746 player = (class_310.method_1551()).field_1724;
/* 228 */     if (player == null) return false;
/*     */     
/* 230 */     if (!BuilderTool.applyLimitBounds(this.pos1, this.pos2)) return true;
/*     */     
/* 232 */     class_2350 dir = BuilderTool.calculateDirection();
/*     */     
/* 234 */     if (this.smearDirections == null) {
/* 235 */       if (ClientEvents.builderToolNudgeScrollKeyBind.method_1434()) {
/* 236 */         nudge(scroll);
/* 237 */         return true;
/*     */       } 
/* 239 */       this.smearDirections = new class_2338.class_2339();
/*     */     } 
/*     */ 
/*     */     
/* 243 */     this.smearDirections.method_10104(dir, scroll);
/* 244 */     showTextInActionBar();
/* 245 */     updateSmear();
/*     */     
/* 247 */     return true;
/*     */   }
/*     */   
/*     */   private void updateSmear() {
/* 251 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/* 252 */     if (class_638 == null)
/*     */       return; 
/* 254 */     this.blockRegion.clear();
/*     */     
/* 256 */     int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 257 */     int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 258 */     int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 259 */     int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 260 */     int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 261 */     int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/*     */     
/* 263 */     int smearX = this.smearDirections.method_10263();
/* 264 */     int smearY = this.smearDirections.method_10264();
/* 265 */     int smearZ = this.smearDirections.method_10260();
/*     */     
/* 267 */     int maxSmear = Math.max(Math.abs(smearX), Math.max(Math.abs(smearY), Math.abs(smearZ)));
/* 268 */     if (maxSmear == 0)
/*     */       return; 
/* 270 */     static final class BlockStateWithDistance extends Record { private final class_2680 blockState; private final int distanceSq; BlockStateWithDistance(class_2680 blockState, int distanceSq) { this.blockState = blockState; this.distanceSq = distanceSq; } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/buildertools/SmearBuilderTool$1BlockStateWithDistance;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #270	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/* 270 */         //   0	7	0	this	Lcom/moulberry/axiom/buildertools/SmearBuilderTool$1BlockStateWithDistance; } public class_2680 blockState() { return this.blockState; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/buildertools/SmearBuilderTool$1BlockStateWithDistance;)I
/*     */         //   6: ireturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #270	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lcom/moulberry/axiom/buildertools/SmearBuilderTool$1BlockStateWithDistance; } public final boolean equals(Object o) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/buildertools/SmearBuilderTool$1BlockStateWithDistance;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #270	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lcom/moulberry/axiom/buildertools/SmearBuilderTool$1BlockStateWithDistance;
/* 270 */         //   0	8	1	o	Ljava/lang/Object; } public int distanceSq() { return this.distanceSq; } };
/* 271 */     Position2ObjectMap<BlockStateWithDistance> blockMap = new Position2ObjectMap(k -> new BlockStateWithDistance[4096]);
/*     */     
/* 273 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 274 */     for (int x = minX; x <= maxX; x++) {
/* 275 */       for (int y = minY; y <= maxY; y++) {
/* 276 */         for (int z = minZ; z <= maxZ; z++) {
/* 277 */           class_2680 blockState = class_638.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/* 278 */           if (BuilderToolManager.copyAir || !blockState.method_26215()) {
/* 279 */             for (int driver = 1; driver <= maxSmear; driver++) {
/* 280 */               int nx = x + Math.round((driver * smearX) / maxSmear);
/* 281 */               int ny = y + Math.round((driver * smearY) / maxSmear);
/* 282 */               int nz = z + Math.round((driver * smearZ) / maxSmear);
/*     */               
/* 284 */               if (BuilderToolManager.copyAir) {
/* 285 */                 if (!blockState.method_26215()) {
/* 286 */                   if (nx >= minX && nx <= maxX && ny >= minY && ny <= maxY && nz >= minZ && nz <= maxZ)
/*     */                     continue; 
/* 288 */                   if (!class_638.method_8320((class_2338)mutableBlockPos.method_10103(nx, ny, nz)).method_45474()) {
/*     */                     break;
/*     */                   }
/*     */                 } 
/* 292 */               } else if (!class_638.method_8320((class_2338)mutableBlockPos.method_10103(nx, ny, nz)).method_45474()) {
/* 293 */                 if (nx >= minX && nx <= maxX && ny >= minY && ny <= maxY && nz >= minZ && nz <= maxZ) {
/*     */                   continue;
/*     */                 }
/*     */                 
/*     */                 break;
/*     */               } 
/*     */               
/* 300 */               BlockStateWithDistance bswd = (BlockStateWithDistance)blockMap.get(nx, ny, nz);
/* 301 */               int distanceSq = (nx - x) * (nx - x) + (ny - y) * (ny - y) + (nz - z) * (nz - z);
/* 302 */               if (bswd == null || distanceSq < bswd.distanceSq) {
/* 303 */                 blockMap.put(nx, ny, nz, new BlockStateWithDistance(blockState, distanceSq));
/*     */               }
/*     */               continue;
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/* 311 */     blockMap.forEachEntry((x, y, z, bswd) -> this.blockRegion.addBlock(x, y, z, bswd.blockState));
/*     */   }
/*     */   
/*     */   private void nudge(int amount) {
/* 315 */     if (this.smearDirections != null || this.pos1 == null)
/* 316 */       return;  BuilderTool.nudge(this.pos1, this.pos2, amount);
/* 317 */     showTextInActionBar();
/*     */   }
/*     */   
/*     */   private void showTextInActionBar() {
/* 321 */     if (this.smearDirections != null) {
/* 322 */       ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Smear Offset: ").method_27692(class_124.field_1054)
/* 323 */           .method_10852((class_2561)class_2561.method_43470("" + this.smearDirections.method_10263() + " ").method_27692(class_124.field_1061))
/* 324 */           .method_10852((class_2561)class_2561.method_43470("" + this.smearDirections.method_10264() + " ").method_27692(class_124.field_1060))
/* 325 */           .method_10852((class_2561)class_2561.method_43470("" + this.smearDirections.method_10260()).method_27692(class_124.field_1075)));
/* 326 */     } else if (this.pos1 != null && this.pos2 != null) {
/* 327 */       int sizeX = Math.abs(this.pos1.method_10263() - this.pos2.method_10263()) + 1;
/* 328 */       int sizeY = Math.abs(this.pos1.method_10264() - this.pos2.method_10264()) + 1;
/* 329 */       int sizeZ = Math.abs(this.pos1.method_10260() - this.pos2.method_10260()) + 1;
/* 330 */       ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Size: ").method_27692(class_124.field_1054)
/* 331 */           .method_10852((class_2561)class_2561.method_43470("" + sizeX + " ").method_27692(class_124.field_1061))
/* 332 */           .method_10852((class_2561)class_2561.method_43470("" + sizeY + " ").method_27692(class_124.field_1060))
/* 333 */           .method_10852((class_2561)class_2561.method_43470("" + sizeZ).method_27692(class_124.field_1075)));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRenderBlockOutline(class_2338 blockPos) {
/* 339 */     if (this.pos1 != null) {
/* 340 */       if (this.pos2 != null) {
/* 341 */         if (this.smearDirections != null) return false;
/*     */         
/* 343 */         int minX = Math.min(this.pos1.method_10263(), this.pos2.method_10263());
/* 344 */         int minY = Math.min(this.pos1.method_10264(), this.pos2.method_10264());
/* 345 */         int minZ = Math.min(this.pos1.method_10260(), this.pos2.method_10260());
/* 346 */         int maxX = Math.max(this.pos1.method_10263(), this.pos2.method_10263());
/* 347 */         int maxY = Math.max(this.pos1.method_10264(), this.pos2.method_10264());
/* 348 */         int maxZ = Math.max(this.pos1.method_10260(), this.pos2.method_10260());
/* 349 */         int x = blockPos.method_10263();
/* 350 */         int y = blockPos.method_10264();
/* 351 */         int z = blockPos.method_10260();
/*     */         
/* 353 */         return (x < minX || x > maxX || y < minY || y > maxY || z < minZ || z > maxZ);
/*     */       } 
/* 355 */       return !blockPos.equals(this.pos1);
/*     */     } 
/*     */     
/* 358 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 363 */     return AxiomI18n.get("axiom.buildertool.smear");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeReset() {
/* 368 */     return (this.pos1 != null || this.pos2 != null || this.smearDirections != null);
/*     */   }
/*     */   
/*     */   public void reset(boolean apply) {
/* 372 */     if (apply && this.pos1 != null && this.pos2 != null && this.smearDirections != null) {
/* 373 */       apply();
/*     */     }
/*     */     
/* 376 */     this.pos1 = null;
/* 377 */     this.pos2 = null;
/* 378 */     this.blockRegion.clear();
/* 379 */     this.smearDirections = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Box getBox() {
/* 384 */     if (this.pos1 == null || this.smearDirections != null) return null; 
/* 385 */     return new Box((class_2338)this.pos1, (class_2338)this.pos2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBox(Box box) {
/* 390 */     this.pos1 = box.pos1().method_25503();
/* 391 */     this.pos2 = (box.pos2() == null) ? null : box.pos2().method_25503();
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 396 */     return EnumSet.of(AxiomPermission.BUILDERTOOL_SMEAR, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\buildertools\SmearBuilderTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */