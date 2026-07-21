/*     */ package com.moulberry.axiom;
/*     */ 
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_238;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_265;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2806;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_3610;
/*     */ import net.minecraft.class_3726;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_746;
/*     */ import org.joml.Vector3d;
/*     */ import org.joml.Vector3dc;
/*     */ 
/*     */ public class RayCaster {
/*     */   public static final class RaycastResult extends Record {
/*     */     private final class_2338 blockPos;
/*     */     private final class_243 worldPos;
/*     */     private final class_2350 direction;
/*     */     
/*  30 */     public class_2338 blockPos() { return this.blockPos; } private final boolean isSelection; public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/RayCaster$RaycastResult;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #30	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/RayCaster$RaycastResult; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/RayCaster$RaycastResult;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #30	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/RayCaster$RaycastResult; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/RayCaster$RaycastResult;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #30	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/RayCaster$RaycastResult;
/*  30 */       //   0	8	1	o	Ljava/lang/Object; } public class_243 worldPos() { return this.worldPos; } public class_2350 direction() { return this.direction; } public boolean isSelection() { return this.isSelection; }
/*     */     
/*  32 */     public RaycastResult(class_2338 blockPos, class_243 worldPos, class_2350 direction, boolean isSelection) { blockPos = blockPos.method_10062();
/*     */       this.blockPos = blockPos;
/*     */       this.worldPos = worldPos;
/*     */       this.direction = direction;
/*  36 */       this.isSelection = isSelection; } public class_243 getPositionWithinBlock() { double x = Math.max(this.blockPos.method_10263() + 0.01D, Math.min(this.blockPos.method_10263() + 0.99D, this.worldPos.field_1352));
/*  37 */       double y = Math.max(this.blockPos.method_10264() + 0.01D, Math.min(this.blockPos.method_10264() + 0.99D, this.worldPos.field_1351));
/*  38 */       double z = Math.max(this.blockPos.method_10260() + 0.01D, Math.min(this.blockPos.method_10260() + 0.99D, this.worldPos.field_1350));
/*  39 */       return new class_243(x, y, z); }
/*     */ 
/*     */     
/*     */     public class_2338 getBlockPos() {
/*  43 */       return blockPos();
/*     */     }
/*     */     
/*     */     public class_2350 getDirection() {
/*  47 */       return direction();
/*     */     }
/*     */     
/*     */     public class_243 getLocation() {
/*  51 */       return worldPos();
/*     */     }
/*     */   }
/*     */   
/*     */   public static RaycastResult raycast(class_1937 level, class_243 from, class_243 direction, boolean includeSelection, boolean includeFluids) {
/*  56 */     return raycast(level, new Vector3d(from.field_1352, from.field_1351, from.field_1350), new Vector3d(direction.field_1352, direction.field_1351, direction.field_1350), includeSelection, includeFluids);
/*     */   }
/*     */   
/*     */   public static RaycastResult raycast(class_1937 level, Vector3d from, Vector3d direction, boolean includeSelection, boolean includeFluids) {
/*  60 */     return raycast(level, from, direction, includeSelection, includeFluids, true);
/*     */   }
/*     */   
/*     */   public static RaycastResult raycast(class_1937 level, class_243 from, class_243 direction, boolean includeSelection, boolean includeFluids, boolean includeNonSolid) {
/*  64 */     return raycast(level, new Vector3d(from.field_1352, from.field_1351, from.field_1350), new Vector3d(direction.field_1352, direction.field_1351, direction.field_1350), includeSelection, includeFluids, includeNonSolid);
/*     */   }
/*     */   
/*     */   public static RaycastResult raycast(class_1937 level, Vector3d from, Vector3d direction, boolean includeSelection, boolean includeFluids, boolean includeNonSolid) {
/*  68 */     if (Selection.getSelectionBuffer().isEmpty()) includeSelection = false; 
/*  69 */     direction.normalize();
/*     */     
/*  71 */     if (from.y < level.method_31607()) {
/*  72 */       double yTarget = level.method_31607() + 0.01D;
/*  73 */       if (direction.y <= 0.0D) return null; 
/*  74 */       double steps = (yTarget - from.y) / direction.y;
/*     */       
/*  76 */       from.x += direction.x * steps;
/*  77 */       from.y = yTarget;
/*  78 */       from.z += direction.z * steps;
/*  79 */     } else if (from.y >= (level.method_31600() + 1)) {
/*  80 */       double yTarget = (level.method_31600() + 1) - 0.01D;
/*  81 */       if (direction.y >= 0.0D) return null; 
/*  82 */       double steps = (yTarget - from.y) / direction.y;
/*     */       
/*  84 */       from.x += direction.x * steps;
/*  85 */       from.y = yTarget;
/*  86 */       from.z += direction.z * steps;
/*     */     } 
/*     */     
/*  89 */     class_243 fromVec3 = new class_243(from.x, from.y, from.z);
/*     */ 
/*     */     
/*  92 */     int mapX = (int)Math.floor(from.x);
/*  93 */     int mapY = (int)Math.floor(from.y);
/*  94 */     int mapZ = (int)Math.floor(from.z);
/*     */ 
/*     */     
/*  97 */     double deltaDistX = Math.abs(1.0D / direction.x);
/*  98 */     double deltaDistY = Math.abs(1.0D / direction.y);
/*  99 */     double deltaDistZ = Math.abs(1.0D / direction.z);
/*     */ 
/*     */     
/* 102 */     int stepX = (direction.x < 0.0D) ? -1 : 1;
/* 103 */     int stepY = (direction.y < 0.0D) ? -1 : 1;
/* 104 */     int stepZ = (direction.z < 0.0D) ? -1 : 1;
/*     */ 
/*     */     
/* 107 */     double sideDistX = ((direction.x > 0.0D) ? (1.0D - from.x + mapX) : (from.x - mapX)) * deltaDistX;
/* 108 */     double sideDistY = ((direction.y > 0.0D) ? (1.0D - from.y + mapY) : (from.y - mapY)) * deltaDistY;
/* 109 */     double sideDistZ = ((direction.z > 0.0D) ? (1.0D - from.z + mapZ) : (from.z - mapZ)) * deltaDistZ;
/*     */     
/* 111 */     if (Double.isNaN(sideDistX)) sideDistX = Double.POSITIVE_INFINITY; 
/* 112 */     if (Double.isNaN(sideDistY)) sideDistY = Double.POSITIVE_INFINITY; 
/* 113 */     if (Double.isNaN(sideDistZ)) sideDistZ = Double.POSITIVE_INFINITY;
/*     */     
/* 115 */     int oldChunkX = mapX >> 4;
/* 116 */     int oldChunkY = mapY >> 4;
/* 117 */     int oldChunkZ = mapZ >> 4;
/*     */     
/* 119 */     class_2818 chunk = (class_2818)level.method_8402(oldChunkX, oldChunkZ, class_2806.field_12803, false);
/* 120 */     if (chunk == null) return null;
/*     */     
/* 122 */     int sectionIndex = chunk.method_31603(oldChunkY);
/* 123 */     class_2826 section = chunk.method_38259(sectionIndex);
/* 124 */     class_2841<class_2680> container = section.method_12265();
/* 125 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 127 */     class_746 player = (class_310.method_1551()).field_1724;
/* 128 */     class_3726 collisionContext = (player == null) ? class_3726.method_16194() : class_3726.method_16195((class_1297)player);
/*     */     
/* 130 */     class_2680 currentBlock = (class_2680)container.method_12321(mapX & 0xF, mapY & 0xF, mapZ & 0xF);
/* 131 */     boolean isInsideBlock = currentBlock.method_26216();
/* 132 */     Vector3d exitPosition = null;
/*     */ 
/*     */     
/* 135 */     int limit = 0;
/*     */     while (true) {
/* 137 */       if (limit++ >= 3000) {
/* 138 */         return null;
/*     */       }
/*     */ 
/*     */       
/* 142 */       if (sideDistZ < sideDistX && sideDistZ < sideDistY) {
/* 143 */         sideDistZ += deltaDistZ;
/* 144 */         mapZ += stepZ;
/* 145 */       } else if (sideDistX < sideDistY) {
/* 146 */         sideDistX += deltaDistX;
/* 147 */         mapX += stepX;
/*     */       } else {
/* 149 */         sideDistY += deltaDistY;
/* 150 */         mapY += stepY;
/*     */       } 
/*     */       
/* 153 */       int newChunkX = mapX >> 4;
/* 154 */       int newChunkY = mapY >> 4;
/* 155 */       int newChunkZ = mapZ >> 4;
/*     */       
/* 157 */       boolean updateSection = (newChunkY != oldChunkY);
/*     */       
/* 159 */       if (newChunkX != oldChunkX || newChunkZ != oldChunkZ) {
/* 160 */         oldChunkX = newChunkX;
/* 161 */         oldChunkZ = newChunkZ;
/* 162 */         chunk = (class_2818)level.method_8402(oldChunkX, oldChunkZ, class_2806.field_12803, false);
/* 163 */         if (chunk == null) {
/* 164 */           return null;
/*     */         }
/* 166 */         updateSection = true;
/*     */       } 
/*     */       
/* 169 */       if (updateSection) {
/* 170 */         oldChunkY = newChunkY;
/*     */         
/* 172 */         if (oldChunkY < chunk.method_32891() || oldChunkY > chunk.method_31597()) {
/* 173 */           return null;
/*     */         }
/*     */         
/* 176 */         sectionIndex = chunk.method_31603(oldChunkY);
/* 177 */         section = chunk.method_38259(sectionIndex);
/* 178 */         container = section.method_12265();
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 184 */       if (includeSelection && Selection.contains(mapX, mapY, mapZ)) {
/* 185 */         return new RaycastResult(new class_2338(mapX, mapY, mapZ), class_243.method_24953((class_2382)new class_2338(mapX, mapY, mapZ)), class_2350.field_11036, true);
/*     */       }
/*     */       
/* 188 */       class_2680 blockState = (class_2680)container.method_12321(mapX & 0xF, mapY & 0xF, mapZ & 0xF);
/* 189 */       if (blockState.method_26215()) {
/* 190 */         isInsideBlock = false; continue;
/*     */       } 
/* 192 */       mutableBlockPos.method_10103(mapX, mapY, mapZ);
/*     */ 
/*     */       
/* 195 */       class_243 toVec3 = fromVec3.method_1031(direction.x * (limit + 5), direction.y * (limit + 5), direction.z * (limit + 5));
/*     */       
/* 197 */       class_3965 result = null;
/*     */       
/* 199 */       boolean clipBlockShape = (includeNonSolid || blockState.method_51366());
/*     */ 
/*     */       
/* 202 */       if (!clipBlockShape && ToolManager.isToolActive() && ToolManager.getCurrentTool() instanceof com.moulberry.axiom.tools.annotation.AnnotationTool && blockState.method_28498((class_2769)class_2741.field_12536)) {
/* 203 */         clipBlockShape = true;
/*     */       }
/*     */       
/* 206 */       if (clipBlockShape) {
/* 207 */         class_265 voxelShape = blockState.method_26172((class_1922)level, (class_2338)mutableBlockPos, collisionContext);
/*     */         
/* 209 */         if (voxelShape == class_259.method_1073() || voxelShape.method_1110()) {
/* 210 */           isInsideBlock = false;
/*     */         } else {
/* 212 */           result = class_238.method_1010(voxelShape.method_1090(), fromVec3, toVec3, (class_2338)mutableBlockPos);
/*     */ 
/*     */           
/* 215 */           if (result != null && isInsideBlock) {
/* 216 */             class_243 enter = result.method_17784();
/* 217 */             if (exitPosition != null && exitPosition.distanceSquared(enter.field_1352, enter.field_1351, enter.field_1350) > 0.00390625D) {
/* 218 */               isInsideBlock = false;
/*     */             } else {
/* 220 */               class_3965 reverseResult = class_238.method_1010(voxelShape.method_1090(), toVec3, fromVec3, (class_2338)mutableBlockPos);
/* 221 */               if (reverseResult != null) {
/* 222 */                 class_243 exit = reverseResult.method_17784();
/* 223 */                 if (exitPosition == null) {
/* 224 */                   exitPosition = new Vector3d(exit.field_1352, exit.field_1351, exit.field_1350);
/*     */                 } else {
/* 226 */                   exitPosition.set(exit.field_1352, exit.field_1351, exit.field_1350);
/*     */                 } 
/* 228 */                 result = null;
/*     */               } else {
/* 230 */                 isInsideBlock = false;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 237 */       if (includeFluids) {
/* 238 */         class_3610 fluidState = blockState.method_26227();
/*     */         
/* 240 */         if (!fluidState.method_15769()) {
/* 241 */           class_265 fluidVoxelShape = fluidState.method_17776((class_1922)level, (class_2338)mutableBlockPos);
/* 242 */           if (fluidVoxelShape != class_259.method_1073() && !fluidVoxelShape.method_1110()) {
/* 243 */             isInsideBlock = false;
/*     */             
/* 245 */             class_3965 fluidBlockHitResult = class_238.method_1010(fluidVoxelShape.method_1090(), fromVec3, toVec3, (class_2338)mutableBlockPos);
/*     */             
/* 247 */             if (result == null || result.method_17783() != class_239.class_240.field_1332) {
/* 248 */               result = fluidBlockHitResult;
/* 249 */             } else if (fluidBlockHitResult != null && fluidBlockHitResult.method_17783() == class_239.class_240.field_1332) {
/* 250 */               double blockDistance = fromVec3.method_1025(result.method_17784());
/* 251 */               double fluidDistance = fromVec3.method_1025(fluidBlockHitResult.method_17784());
/* 252 */               if (fluidDistance < blockDistance) {
/* 253 */                 result = fluidBlockHitResult;
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 260 */       if (result != null && result.method_17783() == class_239.class_240.field_1332) {
/* 261 */         return new RaycastResult(result.method_17777(), result.method_17784(), result.method_17780(), false);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void ddaSkip(Vector3d from, Vector3d to, class_1937 level, boolean skipNonSolid, TriIntConsumer consumer) {
/* 268 */     if (from.y < level.method_31607()) {
/* 269 */       Vector3d direction = to.sub((Vector3dc)from, new Vector3d()).normalize();
/*     */       
/* 271 */       double yTarget = level.method_31607() + 0.01D;
/* 272 */       if (direction.y <= 0.0D)
/* 273 */         return;  double steps = (yTarget - from.y) / direction.y;
/*     */       
/* 275 */       from.x += direction.x * steps;
/* 276 */       from.y = yTarget;
/* 277 */       from.z += direction.z * steps;
/* 278 */     } else if (from.y >= (level.method_31600() + 1)) {
/* 279 */       Vector3d direction = to.sub((Vector3dc)from, new Vector3d()).normalize();
/*     */       
/* 281 */       double yTarget = (level.method_31600() + 1) - 0.01D;
/* 282 */       if (direction.y >= 0.0D)
/* 283 */         return;  double steps = (yTarget - from.y) / direction.y;
/*     */       
/* 285 */       from.x += direction.x * steps;
/* 286 */       from.y = yTarget;
/* 287 */       from.z += direction.z * steps;
/*     */     } 
/*     */     
/* 290 */     int fromMapX = (int)Math.floor(from.x);
/* 291 */     int fromMapY = (int)Math.floor(from.y);
/* 292 */     int fromMapZ = (int)Math.floor(from.z);
/* 293 */     int toMapX = (int)Math.floor(to.x);
/* 294 */     int toMapY = (int)Math.floor(to.y);
/* 295 */     int toMapZ = (int)Math.floor(to.z);
/*     */     
/* 297 */     if (toMapX == fromMapX && toMapY == fromMapY && toMapZ == fromMapZ) {
/*     */       return;
/*     */     }
/*     */     
/* 301 */     Vector3d ray = to.sub((Vector3dc)from, new Vector3d()).normalize();
/*     */ 
/*     */     
/* 304 */     int mapX = fromMapX;
/* 305 */     int mapY = fromMapY;
/* 306 */     int mapZ = fromMapZ;
/*     */ 
/*     */     
/* 309 */     double deltaDistX = Math.abs(1.0D / ray.x);
/* 310 */     double deltaDistY = Math.abs(1.0D / ray.y);
/* 311 */     double deltaDistZ = Math.abs(1.0D / ray.z);
/*     */ 
/*     */     
/* 314 */     int stepX = (ray.x() < 0.0D) ? -1 : 1;
/* 315 */     int stepY = (ray.y() < 0.0D) ? -1 : 1;
/* 316 */     int stepZ = (ray.z() < 0.0D) ? -1 : 1;
/*     */ 
/*     */     
/* 319 */     double sideDistX = ((ray.x > 0.0D) ? (1.0D - from.x + mapX) : (from.x - mapX)) * deltaDistX;
/* 320 */     double sideDistY = ((ray.y > 0.0D) ? (1.0D - from.y + mapY) : (from.y - mapY)) * deltaDistY;
/* 321 */     double sideDistZ = ((ray.z > 0.0D) ? (1.0D - from.z + mapZ) : (from.z - mapZ)) * deltaDistZ;
/*     */     
/* 323 */     if (Double.isNaN(sideDistX)) sideDistX = Double.POSITIVE_INFINITY; 
/* 324 */     if (Double.isNaN(sideDistY)) sideDistY = Double.POSITIVE_INFINITY; 
/* 325 */     if (Double.isNaN(sideDistZ)) sideDistZ = Double.POSITIVE_INFINITY;
/*     */     
/* 327 */     int oldChunkX = mapX >> 4;
/* 328 */     int oldChunkY = mapY >> 4;
/* 329 */     int oldChunkZ = mapZ >> 4;
/*     */     
/* 331 */     class_2818 chunk = (class_2818)level.method_8402(oldChunkX, oldChunkZ, class_2806.field_12803, false);
/* 332 */     if (chunk == null)
/*     */       return; 
/* 334 */     int sectionIndex = chunk.method_31603(oldChunkY);
/* 335 */     class_2826 section = chunk.method_38259(sectionIndex);
/* 336 */     class_2841<class_2680> container = section.method_12265();
/*     */     
/* 338 */     class_2680 blockState = (class_2680)container.method_12321(mapX & 0xF, mapY & 0xF, mapZ & 0xF);
/* 339 */     if (blockState.method_51366() == skipNonSolid) {
/* 340 */       consumer.accept(mapX, mapY, mapZ);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     while (true) {
/* 346 */       if (sideDistZ < sideDistX && sideDistZ < sideDistY) {
/* 347 */         sideDistZ += deltaDistZ;
/* 348 */         mapZ += stepZ;
/* 349 */       } else if (sideDistX < sideDistY) {
/* 350 */         sideDistX += deltaDistX;
/* 351 */         mapX += stepX;
/*     */       } else {
/* 353 */         sideDistY += deltaDistY;
/* 354 */         mapY += stepY;
/*     */       } 
/*     */       
/* 357 */       if (mapX * stepX > toMapX * stepX || mapY * stepY > toMapY * stepY || mapZ * stepZ > toMapZ * stepZ)
/*     */         return; 
/* 359 */       int newChunkX = mapX >> 4;
/* 360 */       int newChunkY = mapY >> 4;
/* 361 */       int newChunkZ = mapZ >> 4;
/*     */       
/* 363 */       boolean updateSection = (newChunkY != oldChunkY);
/*     */       
/* 365 */       if (newChunkX != oldChunkX || newChunkZ != oldChunkZ) {
/* 366 */         oldChunkX = newChunkX;
/* 367 */         oldChunkZ = newChunkZ;
/* 368 */         chunk = (class_2818)level.method_8402(oldChunkX, oldChunkZ, class_2806.field_12803, false);
/* 369 */         if (chunk == null) {
/*     */           return;
/*     */         }
/* 372 */         updateSection = true;
/*     */       } 
/*     */       
/* 375 */       if (updateSection) {
/* 376 */         oldChunkY = newChunkY;
/*     */         
/* 378 */         if (oldChunkY < chunk.method_32891() || oldChunkY > chunk.method_31597()) {
/*     */           return;
/*     */         }
/*     */         
/* 382 */         sectionIndex = chunk.method_31603(oldChunkY);
/* 383 */         section = chunk.method_38259(sectionIndex);
/* 384 */         container = section.method_12265();
/*     */       } 
/*     */       
/* 387 */       blockState = (class_2680)container.method_12321(mapX & 0xF, mapY & 0xF, mapZ & 0xF);
/* 388 */       if (blockState.method_51366() == skipNonSolid)
/* 389 */         consumer.accept(mapX, mapY, mapZ); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\RayCaster.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */