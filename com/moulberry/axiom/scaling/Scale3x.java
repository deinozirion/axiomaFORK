/*     */ package com.moulberry.axiom.scaling;
/*     */ 
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ public class Scale3x {
/*     */   private static boolean isSolid(class_2680 blockState) {
/*  10 */     return !blockState.method_45474();
/*     */   }
/*     */   
/*     */   private static boolean isSolidOrNonSolid(class_2680 blockState, boolean solid) {
/*  14 */     return (!blockState.method_26215() && blockState.method_45474() != solid);
/*     */   }
/*     */   
/*     */   public static ChunkedBlockRegion scale3x(ChunkedBlockRegion in, boolean postProcessing) {
/*  18 */     ChunkedBlockRegion out = new ChunkedBlockRegion();
/*     */     
/*  20 */     PositionSet solid = new PositionSet();
/*  21 */     PositionSet nonSolid = new PositionSet();
/*     */     
/*  23 */     in.forEachEntry((x, y, z, block) -> {
/*     */           if (block.method_26215()) {
/*     */             return;
/*     */           }
/*     */           
/*     */           boolean isSolid = isSolid(block);
/*     */           
/*     */           PositionSet set = isSolid ? solid : nonSolid;
/*     */           
/*     */           boolean plusXAir = !isSolidOrNonSolid(in.getBlockStateOrAir(x + 1, y, z), isSolid);
/*     */           
/*     */           boolean plusYAir = !isSolidOrNonSolid(in.getBlockStateOrAir(x, y + 1, z), isSolid);
/*     */           boolean plusZAir = !isSolidOrNonSolid(in.getBlockStateOrAir(x, y, z + 1), isSolid);
/*     */           boolean minusXAir = !isSolidOrNonSolid(in.getBlockStateOrAir(x - 1, y, z), isSolid);
/*     */           boolean minusYAir = !isSolidOrNonSolid(in.getBlockStateOrAir(x, y - 1, z), isSolid);
/*     */           boolean minusZAir = !isSolidOrNonSolid(in.getBlockStateOrAir(x, y, z - 1), isSolid);
/*     */           for (int xo = 0; xo < 3; xo++) {
/*     */             for (int yo = 0; yo < 3; yo++) {
/*     */               for (int zo = 0; zo < 3; zo++) {
/*     */                 set.add(x * 3 + xo, y * 3 + yo, z * 3 + zo);
/*     */               }
/*     */             } 
/*     */           } 
/*     */           removeEdge(in, set, x, y, z, -1, 0, 0, 0, -1, 0, 0, 0, 1, isSolid);
/*     */           removeEdge(in, set, x, y, z, 1, 0, 0, 0, -1, 0, 0, 0, 1, isSolid);
/*     */           removeEdge(in, set, x, y, z, -1, 0, 0, 0, 1, 0, 0, 0, 1, isSolid);
/*     */           removeEdge(in, set, x, y, z, 1, 0, 0, 0, 1, 0, 0, 0, 1, isSolid);
/*     */           removeEdge(in, set, x, y, z, -1, 0, 0, 0, 0, -1, 0, 1, 0, isSolid);
/*     */           removeEdge(in, set, x, y, z, 1, 0, 0, 0, 0, -1, 0, 1, 0, isSolid);
/*     */           removeEdge(in, set, x, y, z, -1, 0, 0, 0, 0, 1, 0, 1, 0, isSolid);
/*     */           removeEdge(in, set, x, y, z, 1, 0, 0, 0, 0, 1, 0, 1, 0, isSolid);
/*     */           removeEdge(in, set, x, y, z, 0, -1, 0, 0, 0, -1, 1, 0, 0, isSolid);
/*     */           removeEdge(in, set, x, y, z, 0, 1, 0, 0, 0, -1, 1, 0, 0, isSolid);
/*     */           removeEdge(in, set, x, y, z, 0, -1, 0, 0, 0, 1, 1, 0, 0, isSolid);
/*     */           removeEdge(in, set, x, y, z, 0, 1, 0, 0, 0, 1, 1, 0, 0, isSolid);
/*     */           handleCorner(in, set, x, y, z, plusXAir, plusYAir, plusZAir, 1, 1, 1, isSolid);
/*     */           handleCorner(in, set, x, y, z, minusXAir, plusYAir, plusZAir, -1, 1, 1, isSolid);
/*     */           handleCorner(in, set, x, y, z, plusXAir, minusYAir, plusZAir, 1, -1, 1, isSolid);
/*     */           handleCorner(in, set, x, y, z, minusXAir, minusYAir, plusZAir, -1, -1, 1, isSolid);
/*     */           handleCorner(in, set, x, y, z, plusXAir, plusYAir, minusZAir, 1, 1, -1, isSolid);
/*     */           handleCorner(in, set, x, y, z, minusXAir, plusYAir, minusZAir, -1, 1, -1, isSolid);
/*     */           handleCorner(in, set, x, y, z, plusXAir, minusYAir, minusZAir, 1, -1, -1, isSolid);
/*     */           handleCorner(in, set, x, y, z, minusXAir, minusYAir, minusZAir, -1, -1, -1, isSolid);
/*     */         });
/*  67 */     PositionSet newSolid = new PositionSet();
/*  68 */     PositionSet newNonSolid = new PositionSet();
/*     */     
/*  70 */     in.forEachChunk((cx, cy, cz, blocks) -> {
/*     */           cx <<= 4;
/*     */           
/*     */           cy <<= 4;
/*     */           
/*     */           cz <<= 4;
/*     */           int index = 0;
/*     */           for (int z = 0; z < 16; z++) {
/*     */             for (int y = 0; y < 16; y++) {
/*     */               for (int x = 0; x < 16; x++) {
/*     */                 class_2680 t = blocks[index++];
/*     */                 if (t == null || t.method_26215()) {
/*     */                   addEdges(in, newSolid, cx + x, cy + y, cz + z, true);
/*     */                   addEdges(in, newNonSolid, cx + x, cy + y, cz + z, false);
/*     */                 } else if (!isSolid(t)) {
/*     */                   addEdges(in, newSolid, cx + x, cy + y, cz + z, true);
/*     */                 } else {
/*     */                   addEdges(in, newNonSolid, cx + x, cy + y, cz + z, false);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         });
/*  93 */     Objects.requireNonNull(solid); newSolid.forEach(solid::add);
/*  94 */     Objects.requireNonNull(nonSolid); newNonSolid.forEach(nonSolid::add);
/*     */     
/*  96 */     nonSolid.forEach((x, y, z) -> {
/*     */           class_2680 blockState = getBlockState(in, x, y, z, false);
/*     */           
/*     */           if (!blockState.method_26215()) {
/*     */             out.addBlockWithoutDirty(x, y, z, blockState);
/*     */           }
/*     */         });
/* 103 */     solid.forEach((x, y, z) -> {
/*     */           class_2680 blockState = getBlockState(in, x, y, z, true);
/*     */           
/*     */           if (!blockState.method_26215()) {
/*     */             out.addBlockWithoutDirty(x, y, z, blockState);
/*     */           }
/*     */         });
/* 110 */     out.dirtyAll();
/*     */     
/* 112 */     return out;
/*     */   }
/*     */   
/*     */   private static void addEdges(ChunkedBlockRegion in, PositionSet newSolid, int nx, int ny, int nz, boolean isSolid) {
/* 116 */     addEdge(in, newSolid, nx, ny, nz, -1, 0, 0, 0, -1, 0, 0, 0, 1, isSolid);
/* 117 */     addEdge(in, newSolid, nx, ny, nz, 1, 0, 0, 0, -1, 0, 0, 0, 1, isSolid);
/* 118 */     addEdge(in, newSolid, nx, ny, nz, -1, 0, 0, 0, 1, 0, 0, 0, 1, isSolid);
/* 119 */     addEdge(in, newSolid, nx, ny, nz, 1, 0, 0, 0, 1, 0, 0, 0, 1, isSolid);
/* 120 */     addEdge(in, newSolid, nx, ny, nz, -1, 0, 0, 0, 0, -1, 0, 1, 0, isSolid);
/* 121 */     addEdge(in, newSolid, nx, ny, nz, 1, 0, 0, 0, 0, -1, 0, 1, 0, isSolid);
/* 122 */     addEdge(in, newSolid, nx, ny, nz, -1, 0, 0, 0, 0, 1, 0, 1, 0, isSolid);
/* 123 */     addEdge(in, newSolid, nx, ny, nz, 1, 0, 0, 0, 0, 1, 0, 1, 0, isSolid);
/* 124 */     addEdge(in, newSolid, nx, ny, nz, 0, -1, 0, 0, 0, -1, 1, 0, 0, isSolid);
/* 125 */     addEdge(in, newSolid, nx, ny, nz, 0, 1, 0, 0, 0, -1, 1, 0, 0, isSolid);
/* 126 */     addEdge(in, newSolid, nx, ny, nz, 0, -1, 0, 0, 0, 1, 1, 0, 0, isSolid);
/* 127 */     addEdge(in, newSolid, nx, ny, nz, 0, 1, 0, 0, 0, 1, 1, 0, 0, isSolid);
/*     */   }
/*     */   
/*     */   private static class_2680 getBlockState(ChunkedBlockRegion in, int x, int y, int z, boolean isSolid) {
/* 131 */     int bx = Math.floorDiv(x, 3);
/* 132 */     int by = Math.floorDiv(y, 3);
/* 133 */     int bz = Math.floorDiv(z, 3);
/*     */     
/* 135 */     int xo = x - bx * 3 - 1;
/* 136 */     int yo = y - by * 3 - 1;
/* 137 */     int zo = z - bz * 3 - 1;
/*     */     
/* 139 */     class_2680 center = in.getBlockStateOrAir(bx, by, bz);
/*     */     
/* 141 */     int nonZero = Math.abs(xo) + Math.abs(yo) + Math.abs(zo);
/*     */     
/* 143 */     if (center.method_26215()) {
/* 144 */       if (nonZero == 1) {
/* 145 */         class_2680 state = in.getBlockStateOrAir(bx + xo, by + yo, bz + zo);
/* 146 */         if (isSolidOrNonSolid(state, isSolid)) return state; 
/* 147 */       } else if (nonZero == 2) {
/*     */         class_2680 faceOne;
/*     */         
/*     */         class_2680 faceTwo;
/*     */         class_2680 edge;
/* 152 */         if (xo == 0) {
/* 153 */           faceOne = in.getBlockStateOrAir(bx, by + yo, bz);
/* 154 */           faceTwo = in.getBlockStateOrAir(bx, by, bz + zo);
/* 155 */           edge = in.getBlockStateOrAir(bx, by + yo, bz + zo);
/* 156 */         } else if (yo == 0) {
/* 157 */           faceOne = in.getBlockStateOrAir(bx + xo, by, bz);
/* 158 */           faceTwo = in.getBlockStateOrAir(bx, by, bz + zo);
/* 159 */           edge = in.getBlockStateOrAir(bx + xo, by, bz + zo);
/*     */         } else {
/* 161 */           faceOne = in.getBlockStateOrAir(bx, by + yo, bz);
/* 162 */           faceTwo = in.getBlockStateOrAir(bx + zo, by, bz);
/* 163 */           edge = in.getBlockStateOrAir(bx + zo, by + yo, bz);
/*     */         } 
/*     */         
/* 166 */         if (isSolidOrNonSolid(faceOne, isSolid) && faceOne == edge)
/* 167 */           return faceOne; 
/* 168 */         if (isSolidOrNonSolid(faceTwo, isSolid))
/* 169 */           return faceTwo; 
/* 170 */         if (isSolidOrNonSolid(edge, isSolid)) {
/* 171 */           return edge;
/*     */         }
/* 173 */       } else if (nonZero == 3) {
/*     */         
/* 175 */         class_2680 neighborX = in.getBlockStateOrAir(bx + xo, by, bz);
/* 176 */         class_2680 neighborY = in.getBlockStateOrAir(bx, by + yo, bz);
/* 177 */         class_2680 neighborZ = in.getBlockStateOrAir(bx, by, bz + zo);
/*     */         
/* 179 */         if (isSolidOrNonSolid(neighborY, isSolid)) {
/* 180 */           if (isSolidOrNonSolid(neighborX, isSolid) && neighborX == neighborZ) {
/* 181 */             return neighborX;
/*     */           }
/* 183 */           return neighborY;
/*     */         } 
/* 185 */         if (isSolidOrNonSolid(neighborX, isSolid))
/* 186 */           return neighborX; 
/* 187 */         if (isSolidOrNonSolid(neighborZ, isSolid)) {
/* 188 */           return neighborZ;
/*     */         }
/*     */       } 
/* 191 */     } else if (nonZero == 2) {
/*     */       class_2680 faceOne;
/*     */       
/*     */       class_2680 faceTwo;
/*     */       class_2680 edge;
/* 196 */       if (xo == 0) {
/* 197 */         faceOne = in.getBlockStateOrAir(bx, by + yo, bz);
/* 198 */         faceTwo = in.getBlockStateOrAir(bx, by, bz + zo);
/* 199 */         edge = in.getBlockStateOrAir(bx, by + yo, bz + zo);
/* 200 */       } else if (yo == 0) {
/* 201 */         faceOne = in.getBlockStateOrAir(bx + xo, by, bz);
/* 202 */         faceTwo = in.getBlockStateOrAir(bx, by, bz + zo);
/* 203 */         edge = in.getBlockStateOrAir(bx + xo, by, bz + zo);
/*     */       } else {
/* 205 */         faceOne = in.getBlockStateOrAir(bx, by + yo, bz);
/* 206 */         faceTwo = in.getBlockStateOrAir(bx + zo, by, bz);
/* 207 */         edge = in.getBlockStateOrAir(bx + zo, by + yo, bz);
/*     */       } 
/*     */       
/* 210 */       if (center == edge)
/* 211 */         return center; 
/* 212 */       if (isSolidOrNonSolid(faceOne, isSolid) && faceOne == faceTwo) {
/* 213 */         return faceOne;
/*     */       }
/* 215 */     } else if (nonZero == 3) {
/*     */       
/* 217 */       class_2680 neighborX = in.getBlockStateOrAir(bx + xo, by, bz);
/* 218 */       class_2680 neighborY = in.getBlockStateOrAir(bx, by + yo, bz);
/* 219 */       class_2680 neighborZ = in.getBlockStateOrAir(bx, by, bz + zo);
/* 220 */       if (center == neighborY || center == neighborX || center == neighborZ)
/* 221 */         return center; 
/* 222 */       if (isSolidOrNonSolid(neighborY, isSolid)) {
/* 223 */         if (isSolidOrNonSolid(neighborX, isSolid) && neighborX == neighborZ)
/* 224 */           return neighborX; 
/* 225 */         if (neighborY == neighborX || neighborY == neighborZ) {
/* 226 */           return neighborY;
/*     */         }
/* 228 */       } else if (isSolidOrNonSolid(neighborX, isSolid) && neighborX == neighborZ) {
/* 229 */         return neighborX;
/*     */       } 
/*     */     } 
/*     */     
/* 233 */     if (center.method_26215()) {
/* 234 */       class_2680 state = in.getBlockStateOrAir(bx, by + 1, bz);
/* 235 */       if (isSolidOrNonSolid(state, isSolid)) return state;
/*     */       
/* 237 */       state = in.getBlockStateOrAir(bx, by - 1, bz);
/* 238 */       if (isSolidOrNonSolid(state, isSolid)) return state;
/*     */       
/* 240 */       state = in.getBlockStateOrAir(bx + 1, by, bz);
/* 241 */       if (isSolidOrNonSolid(state, isSolid)) return state;
/*     */       
/* 243 */       state = in.getBlockStateOrAir(bx - 1, by, bz);
/* 244 */       if (isSolidOrNonSolid(state, isSolid)) return state;
/*     */       
/* 246 */       state = in.getBlockStateOrAir(bx, by, bz + 1);
/* 247 */       if (isSolidOrNonSolid(state, isSolid)) return state;
/*     */       
/* 249 */       state = in.getBlockStateOrAir(bx, by, bz - 1);
/* 250 */       if (isSolidOrNonSolid(state, isSolid)) return state;
/*     */     
/*     */     } 
/* 253 */     return center;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void handleCorner(ChunkedBlockRegion in, PositionSet set, int x, int y, int z, boolean airX, boolean airY, boolean airZ, int dirX, int dirY, int dirZ, boolean isSolid) {
/* 258 */     if (airX && airY && airZ && 
/* 259 */       !isSolidOrNonSolid(in.getBlockStateOrAir(x, y + dirY, z + dirZ), isSolid) && !isSolidOrNonSolid(in.getBlockStateOrAir(x + dirX, y, z + dirZ), isSolid) && 
/* 260 */       !isSolidOrNonSolid(in.getBlockStateOrAir(x + dirX, y + dirY, z), isSolid)) {
/* 261 */       if (!isSolidOrNonSolid(in.getBlockStateOrAir(x + dirX, y + dirY, z + dirZ), isSolid)) {
/* 262 */         set.remove(x * 3 + 1 + dirX, y * 3 + 1 + dirY, z * 3 + 1 + dirZ);
/*     */       } else {
/* 264 */         set.add(x * 3 + 1 + dirX, y * 3 + 1 + dirY, z * 3 + 1 + dirZ);
/*     */         
/* 266 */         set.add(x * 3 + 1 + dirX + 1, y * 3 + 1 + dirY, z * 3 + 1 + dirZ);
/* 267 */         set.add(x * 3 + 1 + dirX - 1, y * 3 + 1 + dirY, z * 3 + 1 + dirZ);
/* 268 */         set.add(x * 3 + 1 + dirX, y * 3 + 1 + dirY + 1, z * 3 + 1 + dirZ);
/* 269 */         set.add(x * 3 + 1 + dirX, y * 3 + 1 + dirY - 1, z * 3 + 1 + dirZ);
/* 270 */         set.add(x * 3 + 1 + dirX, y * 3 + 1 + dirY, z * 3 + 1 + dirZ + 1);
/* 271 */         set.add(x * 3 + 1 + dirX, y * 3 + 1 + dirY, z * 3 + 1 + dirZ - 1);
/*     */         
/* 273 */         set.add(x * 3 + 1 + dirX + 1, y * 3 + 1 + dirY + 1, z * 3 + 1 + dirZ);
/* 274 */         set.add(x * 3 + 1 + dirX + 1, y * 3 + 1 + dirY - 1, z * 3 + 1 + dirZ);
/* 275 */         set.add(x * 3 + 1 + dirX - 1, y * 3 + 1 + dirY + 1, z * 3 + 1 + dirZ);
/* 276 */         set.add(x * 3 + 1 + dirX - 1, y * 3 + 1 + dirY - 1, z * 3 + 1 + dirZ);
/* 277 */         set.add(x * 3 + 1 + dirX + 1, y * 3 + 1 + dirY, z * 3 + 1 + dirZ + 1);
/* 278 */         set.add(x * 3 + 1 + dirX + 1, y * 3 + 1 + dirY, z * 3 + 1 + dirZ - 1);
/* 279 */         set.add(x * 3 + 1 + dirX - 1, y * 3 + 1 + dirY, z * 3 + 1 + dirZ + 1);
/* 280 */         set.add(x * 3 + 1 + dirX - 1, y * 3 + 1 + dirY, z * 3 + 1 + dirZ - 1);
/* 281 */         set.add(x * 3 + 1 + dirX, y * 3 + 1 + dirY + 1, z * 3 + 1 + dirZ + 1);
/* 282 */         set.add(x * 3 + 1 + dirX, y * 3 + 1 + dirY + 1, z * 3 + 1 + dirZ - 1);
/* 283 */         set.add(x * 3 + 1 + dirX, y * 3 + 1 + dirY - 1, z * 3 + 1 + dirZ + 1);
/* 284 */         set.add(x * 3 + 1 + dirX, y * 3 + 1 + dirY - 1, z * 3 + 1 + dirZ - 1);
/*     */         
/* 286 */         set.add(x * 3 + 1 + 1, y * 3 + 1 + 1, z * 3 + 1);
/* 287 */         set.add(x * 3 + 1 + 1, y * 3 + 1 - 1, z * 3 + 1);
/* 288 */         set.add(x * 3 + 1 - 1, y * 3 + 1 + 1, z * 3 + 1);
/* 289 */         set.add(x * 3 + 1 - 1, y * 3 + 1 - 1, z * 3 + 1);
/* 290 */         set.add(x * 3 + 1 + 1, y * 3 + 1, z * 3 + 1 + 1);
/* 291 */         set.add(x * 3 + 1 + 1, y * 3 + 1, z * 3 + 1 - 1);
/* 292 */         set.add(x * 3 + 1 - 1, y * 3 + 1, z * 3 + 1 + 1);
/* 293 */         set.add(x * 3 + 1 - 1, y * 3 + 1, z * 3 + 1 - 1);
/* 294 */         set.add(x * 3 + 1, y * 3 + 1 + 1, z * 3 + 1 + 1);
/* 295 */         set.add(x * 3 + 1, y * 3 + 1 + 1, z * 3 + 1 - 1);
/* 296 */         set.add(x * 3 + 1, y * 3 + 1 - 1, z * 3 + 1 + 1);
/* 297 */         set.add(x * 3 + 1, y * 3 + 1 - 1, z * 3 + 1 - 1);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static void addEdge(ChunkedBlockRegion in, PositionSet newSet, int nx, int ny, int nz, int edgeX1, int edgeY1, int edgeZ1, int edgeX2, int edgeY2, int edgeZ2, int edgeX3, int edgeY3, int edgeZ3, boolean isSolid) {
/* 304 */     if (isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX1, ny + edgeY1, nz + edgeZ1), isSolid) && 
/* 305 */       isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX2, ny + edgeY2, nz + edgeZ2), isSolid)) {
/*     */       
/* 307 */       boolean minus1 = isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX1 - edgeX3, ny + edgeY1 - edgeY3, nz + edgeZ1 - edgeZ3), isSolid);
/* 308 */       boolean minus2 = isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX2 - edgeX3, ny + edgeY2 - edgeY3, nz + edgeZ2 - edgeZ3), isSolid);
/* 309 */       boolean plus1 = isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX1 + edgeX3, ny + edgeY1 + edgeY3, nz + edgeZ1 + edgeZ3), isSolid);
/* 310 */       boolean plus2 = isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX2 + edgeX3, ny + edgeY2 + edgeY3, nz + edgeZ2 + edgeZ3), isSolid);
/*     */       
/* 312 */       if ((!minus1 || !minus2) && (!plus1 || !plus2)) {
/*     */         
/* 314 */         boolean minusBoth = isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX1 + edgeX2 - edgeX3, ny + edgeY1 + edgeY2 - edgeY3, nz + edgeZ1 + edgeZ2 - edgeZ3), isSolid);
/*     */         
/* 316 */         boolean plusBoth = isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX1 + edgeX2 + edgeX3, ny + edgeY1 + edgeY2 + edgeY3, nz + edgeZ1 + edgeZ2 + edgeZ3), isSolid);
/*     */         
/* 318 */         if (!minusBoth && !plusBoth) {
/*     */           
/* 320 */           newSet.add(nx * 3 + 1 + edgeX1 + edgeX2 - edgeX3, ny * 3 + 1 + edgeY1 + edgeY2 - edgeY3, nz * 3 + 1 + edgeZ1 + edgeZ2 - edgeZ3);
/* 321 */           newSet.add(nx * 3 + 1 + edgeX1 + edgeX2, ny * 3 + 1 + edgeY1 + edgeY2, nz * 3 + 1 + edgeZ1 + edgeZ2);
/* 322 */           newSet.add(nx * 3 + 1 + edgeX1 + edgeX2 + edgeX3, ny * 3 + 1 + edgeY1 + edgeY2 + edgeY3, nz * 3 + 1 + edgeZ1 + edgeZ2 + edgeZ3);
/*     */ 
/*     */           
/* 325 */           newSet.add(nx * 3 + 1 + edgeX1, ny * 3 + 1 + edgeY1, nz * 3 + 1 + edgeZ1);
/* 326 */           newSet.add(nx * 3 + 1 + edgeX2, ny * 3 + 1 + edgeY2, nz * 3 + 1 + edgeZ2);
/*     */ 
/*     */           
/* 329 */           if (!minus1 && !plus1) {
/* 330 */             newSet.add(nx * 3 + 1 + edgeX1 * 2 - edgeX3, ny * 3 + 1 + edgeY1 * 2 - edgeY3, nz * 3 + 1 + edgeZ1 * 2 - edgeZ3);
/* 331 */             newSet.add(nx * 3 + 1 + edgeX1 * 2 + edgeX3, ny * 3 + 1 + edgeY1 * 2 + edgeY3, nz * 3 + 1 + edgeZ1 * 2 + edgeZ3);
/* 332 */             newSet.add(nx * 3 + 1 + edgeX1 * 2 - edgeX2, ny * 3 + 1 + edgeY1 * 2 - edgeY2, nz * 3 + 1 + edgeZ1 * 2 - edgeZ2);
/*     */           } 
/*     */ 
/*     */           
/* 336 */           if (!minus2 && !plus2) {
/* 337 */             newSet.add(nx * 3 + 1 + edgeX2 * 2 - edgeX3, ny * 3 + 1 + edgeY2 * 2 - edgeY3, nz * 3 + 1 + edgeZ2 * 2 - edgeZ3);
/* 338 */             newSet.add(nx * 3 + 1 + edgeX2 * 2 + edgeX3, ny * 3 + 1 + edgeY2 * 2 + edgeY3, nz * 3 + 1 + edgeZ2 * 2 + edgeZ3);
/* 339 */             newSet.add(nx * 3 + 1 + edgeX2 * 2 - edgeX1, ny * 3 + 1 + edgeY2 * 2 - edgeY1, nz * 3 + 1 + edgeZ2 * 2 - edgeZ1);
/*     */           } 
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/* 345 */       if (minus1 && minus2) {
/* 346 */         newSet.add(nx * 3 + 1 + edgeX1 + edgeX2 - edgeX3, ny * 3 + 1 + edgeY1 + edgeY2 - edgeY3, nz * 3 + 1 + edgeZ1 + edgeZ2 - edgeZ3);
/*     */       }
/*     */       
/* 349 */       newSet.add(nx * 3 + 1 + edgeX1 + edgeX2, ny * 3 + 1 + edgeY1 + edgeY2, nz * 3 + 1 + edgeZ1 + edgeZ2);
/*     */       
/* 351 */       if (plus1 && plus2) {
/* 352 */         newSet.add(nx * 3 + 1 + edgeX1 + edgeX2 + edgeX3, ny * 3 + 1 + edgeY1 + edgeY2 + edgeY3, nz * 3 + 1 + edgeZ1 + edgeZ2 + edgeZ3);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void removeEdge(ChunkedBlockRegion in, PositionSet set, int nx, int ny, int nz, int edgeX1, int edgeY1, int edgeZ1, int edgeX2, int edgeY2, int edgeZ2, int edgeX3, int edgeY3, int edgeZ3, boolean isSolid) {
/* 359 */     if (!isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX1, ny + edgeY1, nz + edgeZ1), isSolid) && 
/* 360 */       !isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX2, ny + edgeY2, nz + edgeZ2), isSolid) && 
/* 361 */       !isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX1 + edgeX2, ny + edgeY1 + edgeY2, nz + edgeZ1 + edgeZ2), isSolid)) {
/* 362 */       if (!isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX1 - edgeX3, ny + edgeY1 - edgeY3, nz + edgeZ1 - edgeZ3), isSolid) && 
/* 363 */         !isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX2 - edgeX3, ny + edgeY2 - edgeY3, nz + edgeZ2 - edgeZ3), isSolid) && 
/* 364 */         !isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX1 + edgeX2 - edgeX3, ny + edgeY1 + edgeY2 - edgeY3, nz + edgeZ1 + edgeZ2 - edgeZ3), isSolid)) {
/* 365 */         set.remove(nx * 3 + 1 + edgeX1 + edgeX2 - edgeX3, ny * 3 + 1 + edgeY1 + edgeY2 - edgeY3, nz * 3 + 1 + edgeZ1 + edgeZ2 - edgeZ3);
/*     */       }
/*     */       
/* 368 */       set.remove(nx * 3 + 1 + edgeX1 + edgeX2, ny * 3 + 1 + edgeY1 + edgeY2, nz * 3 + 1 + edgeZ1 + edgeZ2);
/*     */       
/* 370 */       if (!isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX1 + edgeX3, ny + edgeY1 + edgeY3, nz + edgeZ1 + edgeZ3), isSolid) && 
/* 371 */         !isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX2 + edgeX3, ny + edgeY2 + edgeY3, nz + edgeZ2 + edgeZ3), isSolid) && 
/* 372 */         !isSolidOrNonSolid(in.getBlockStateOrAir(nx + edgeX1 + edgeX2 + edgeX3, ny + edgeY1 + edgeY2 + edgeY3, nz + edgeZ1 + edgeZ2 + edgeZ3), isSolid))
/* 373 */         set.remove(nx * 3 + 1 + edgeX1 + edgeX2 + edgeX3, ny * 3 + 1 + edgeY1 + edgeY2 + edgeY3, nz * 3 + 1 + edgeZ1 + edgeZ2 + edgeZ3); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\scaling\Scale3x.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */