/*     */ package com.moulberry.axiom.collections;
/*     */ 
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.utils.BlockCondition;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import java.util.Arrays;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2841;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChunkedPredicateDistanceField
/*     */ {
/*     */   private static final int CHAMFER_A = 108;
/*     */   private static final int CHAMFER_B = 153;
/*     */   private static final int CHAMFER_C = 187;
/*     */   private static final int MAX_VALUE = 2147483460;
/*  28 */   private final Long2ByteOpenHashMap sectionFlags = new Long2ByteOpenHashMap();
/*  29 */   private final Long2ObjectMap<int[]> map = (Long2ObjectMap<int[]>)new Long2ObjectOpenHashMap();
/*     */   
/*     */   private final SectionProvider sectionProvider;
/*     */   
/*     */   private final BlockCondition predicate;
/*     */   private static final int FLAG_PROPAGATE_EDGE_X = 1;
/*     */   private static final int FLAG_PROPAGATE_EDGE_Y = 2;
/*     */   private static final int FLAG_PROPAGATE_EDGE_Z = 4;
/*     */   private static final int FLAG_PROPAGATE_FACE_X = 14;
/*     */   private static final int FLAG_PROPAGATE_FACE_Y = 21;
/*     */   private static final int FLAG_PROPAGATE_FACE_Z = 35;
/*     */   private static final int FLAG_PROPAGATE_ALL = 127;
/*  41 */   private long lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  42 */   private int[] lastChunk = null;
/*     */   
/*     */   public ChunkedPredicateDistanceField(SectionProvider sectionProvider, BlockCondition predicate) {
/*  45 */     this.sectionProvider = sectionProvider;
/*  46 */     this.predicate = predicate;
/*     */   }
/*     */   
/*     */   private int[] computeCorner(int cx, int cy, int cz) {
/*  50 */     long key = class_2338.method_10064(cx, cy, cz);
/*  51 */     if (this.map.containsKey(key)) {
/*  52 */       return (int[])this.map.get(key);
/*     */     }
/*     */     
/*  55 */     int[] distances = new int[5832];
/*  56 */     Arrays.fill(distances, 2147483460);
/*     */     
/*  58 */     class_2841<class_2680> container = this.sectionProvider.get(cx, cy, cz);
/*  59 */     if (container != null) {
/*  60 */       propagateInitial(distances, container);
/*     */     }
/*     */     
/*  63 */     this.map.put(key, distances);
/*  64 */     return distances;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int[] computeEdge(int cx, int cy, int cz, int[] p, int[] n, class_2350.class_2351 axis) {
/*     */     int aStep, bStep, cStep, propagateFlag, distances[];
/*     */     boolean initial;
/*  73 */     switch (axis) {
/*     */       case field_11048:
/*  75 */         aStep = 1;
/*  76 */         bStep = 18;
/*  77 */         cStep = 324;
/*  78 */         propagateFlag = 1;
/*     */         break;
/*     */       case field_11052:
/*  81 */         aStep = 18;
/*  82 */         bStep = 1;
/*  83 */         cStep = 324;
/*  84 */         propagateFlag = 2;
/*     */         break;
/*     */       case field_11051:
/*  87 */         aStep = 324;
/*  88 */         bStep = 1;
/*  89 */         cStep = 18;
/*  90 */         propagateFlag = 4; break;
/*     */       default:
/*  92 */         throw new FaultyImplementationError();
/*     */     } 
/*     */     
/*  95 */     long key = class_2338.method_10064(cx, cy, cz);
/*     */ 
/*     */     
/*  98 */     if (this.map.containsKey(key)) {
/*  99 */       distances = (int[])this.map.get(key);
/* 100 */       if ((this.sectionFlags.get(key) & propagateFlag) == propagateFlag) return distances; 
/* 101 */       initial = false;
/*     */     } else {
/* 103 */       distances = new int[5832];
/* 104 */       Arrays.fill(distances, 2147483460);
/* 105 */       initial = true;
/*     */     } 
/*     */     
/* 108 */     for (int b = 0; b < 16; b++) {
/* 109 */       for (int c = 0; c < 16; c++) {
/* 110 */         distances[16 * aStep + b * bStep + c * cStep + 343] = p[0 * aStep + b * bStep + c * cStep + 343];
/* 111 */         distances[-1 * aStep + b * bStep + c * cStep + 343] = n[15 * aStep + b * bStep + c * cStep + 343];
/*     */       } 
/*     */     } 
/*     */     
/* 115 */     if (initial) {
/* 116 */       class_2841<class_2680> container = this.sectionProvider.get(cx, cy, cz);
/* 117 */       if (container != null) {
/* 118 */         propagateInitial(distances, container);
/*     */       } else {
/* 120 */         propagate(distances);
/*     */       } 
/* 122 */       this.map.put(key, distances);
/*     */     } else {
/* 124 */       propagate(distances);
/*     */     } 
/*     */     
/* 127 */     this.sectionFlags.put(key, (byte)(this.sectionFlags.get(key) | propagateFlag));
/* 128 */     return distances;
/*     */   }
/*     */   @FunctionalInterface
/*     */   public static interface SectionProvider {
/*     */     class_2841<class_2680> get(int param1Int1, int param1Int2, int param1Int3); }
/*     */   
/*     */   private int[] computeFace(int cx, int cy, int cz, int[] zp, int[] zn, int[] pz, int[] nz, class_2350.class_2351 axis) {
/*     */     int aStep, bStep, cStep, propagateFlag, distances[];
/*     */     boolean initial;
/* 137 */     switch (axis) {
/*     */       case field_11048:
/* 139 */         aStep = 1;
/* 140 */         bStep = 18;
/* 141 */         cStep = 324;
/* 142 */         propagateFlag = 14;
/*     */         break;
/*     */       case field_11052:
/* 145 */         aStep = 18;
/* 146 */         bStep = 1;
/* 147 */         cStep = 324;
/* 148 */         propagateFlag = 21;
/*     */         break;
/*     */       case field_11051:
/* 151 */         aStep = 324;
/* 152 */         bStep = 1;
/* 153 */         cStep = 18;
/* 154 */         propagateFlag = 35; break;
/*     */       default:
/* 156 */         throw new FaultyImplementationError();
/*     */     } 
/*     */     
/* 159 */     long key = class_2338.method_10064(cx, cy, cz);
/*     */ 
/*     */     
/* 162 */     if (this.map.containsKey(key)) {
/* 163 */       distances = (int[])this.map.get(key);
/* 164 */       if ((this.sectionFlags.get(key) & propagateFlag) == propagateFlag) return distances; 
/* 165 */       initial = false;
/*     */     } else {
/* 167 */       distances = new int[5832];
/* 168 */       Arrays.fill(distances, 2147483460);
/* 169 */       initial = true;
/*     */     } 
/*     */     
/* 172 */     for (int a = 0; a < 16; a++) {
/* 173 */       for (int c = 0; c < 16; c++) {
/* 174 */         distances[a * aStep + 16 * bStep + c * cStep + 343] = pz[a * aStep + 0 * bStep + c * cStep + 343];
/* 175 */         distances[a * aStep + -1 * bStep + c * cStep + 343] = nz[a * aStep + 15 * bStep + c * cStep + 343];
/* 176 */         distances[a * aStep + c * bStep + 16 * cStep + 343] = zp[a * aStep + c * bStep + 0 * cStep + 343];
/* 177 */         distances[a * aStep + c * bStep + -1 * cStep + 343] = zn[a * aStep + c * bStep + 15 * cStep + 343];
/*     */       } 
/*     */     } 
/*     */     
/* 181 */     if (initial) {
/* 182 */       class_2841<class_2680> container = this.sectionProvider.get(cx, cy, cz);
/* 183 */       if (container != null) {
/* 184 */         propagateInitial(distances, container);
/*     */       } else {
/* 186 */         propagate(distances);
/*     */       } 
/* 188 */       this.map.put(key, distances);
/*     */     } else {
/* 190 */       propagate(distances);
/*     */     } 
/*     */     
/* 193 */     this.sectionFlags.put(key, (byte)(this.sectionFlags.get(key) | propagateFlag));
/* 194 */     return distances;
/*     */   } private int[] computeFull(int cx, int cy, int cz) {
/*     */     int[] distances;
/*     */     boolean initial;
/* 198 */     int[] ppp = computeCorner(cx + 1, cy + 1, cz + 1);
/* 199 */     int[] npp = computeCorner(cx - 1, cy + 1, cz + 1);
/* 200 */     int[] pnp = computeCorner(cx + 1, cy - 1, cz + 1);
/* 201 */     int[] nnp = computeCorner(cx - 1, cy - 1, cz + 1);
/* 202 */     int[] ppn = computeCorner(cx + 1, cy + 1, cz - 1);
/* 203 */     int[] npn = computeCorner(cx - 1, cy + 1, cz - 1);
/* 204 */     int[] pnn = computeCorner(cx + 1, cy - 1, cz - 1);
/* 205 */     int[] nnn = computeCorner(cx - 1, cy - 1, cz - 1);
/*     */     
/* 207 */     int[] zpp = computeEdge(cx, cy + 1, cz + 1, ppp, npp, class_2350.class_2351.field_11048);
/* 208 */     int[] znp = computeEdge(cx, cy - 1, cz + 1, pnp, nnp, class_2350.class_2351.field_11048);
/* 209 */     int[] zpn = computeEdge(cx, cy + 1, cz - 1, ppn, npn, class_2350.class_2351.field_11048);
/* 210 */     int[] znn = computeEdge(cx, cy - 1, cz - 1, pnn, nnn, class_2350.class_2351.field_11048);
/*     */     
/* 212 */     int[] pzp = computeEdge(cx + 1, cy, cz + 1, ppp, pnp, class_2350.class_2351.field_11052);
/* 213 */     int[] nzp = computeEdge(cx - 1, cy, cz + 1, npp, nnp, class_2350.class_2351.field_11052);
/* 214 */     int[] pzn = computeEdge(cx + 1, cy, cz - 1, ppn, pnn, class_2350.class_2351.field_11052);
/* 215 */     int[] nzn = computeEdge(cx - 1, cy, cz - 1, npn, nnn, class_2350.class_2351.field_11052);
/*     */     
/* 217 */     int[] ppz = computeEdge(cx + 1, cy + 1, cz, ppp, ppn, class_2350.class_2351.field_11051);
/* 218 */     int[] npz = computeEdge(cx - 1, cy + 1, cz, npp, npn, class_2350.class_2351.field_11051);
/* 219 */     int[] pnz = computeEdge(cx + 1, cy - 1, cz, pnp, pnn, class_2350.class_2351.field_11051);
/* 220 */     int[] nnz = computeEdge(cx - 1, cy - 1, cz, nnp, nnn, class_2350.class_2351.field_11051);
/*     */     
/* 222 */     int[] pzz = computeFace(cx + 1, cy, cz, pzp, pzn, ppz, pnz, class_2350.class_2351.field_11048);
/* 223 */     int[] nzz = computeFace(cx - 1, cy, cz, nzp, nzn, npz, nnz, class_2350.class_2351.field_11048);
/* 224 */     int[] zpz = computeFace(cx, cy + 1, cz, zpp, zpn, ppz, npz, class_2350.class_2351.field_11052);
/* 225 */     int[] znz = computeFace(cx, cy - 1, cz, znp, znn, pnz, nnz, class_2350.class_2351.field_11052);
/* 226 */     int[] zzp = computeFace(cx, cy, cz + 1, zpp, znp, pzp, nzp, class_2350.class_2351.field_11051);
/* 227 */     int[] zzn = computeFace(cx, cy, cz - 1, zpn, znn, pzn, nzn, class_2350.class_2351.field_11051);
/*     */     
/* 229 */     long key = class_2338.method_10064(cx, cy, cz);
/*     */ 
/*     */     
/* 232 */     if (this.map.containsKey(key)) {
/* 233 */       distances = (int[])this.map.get(key);
/* 234 */       initial = false;
/*     */     } else {
/* 236 */       distances = new int[5832];
/* 237 */       Arrays.fill(distances, 2147483460);
/* 238 */       initial = true;
/*     */     } 
/*     */     
/* 241 */     int xStep = 1;
/* 242 */     int yStep = 18;
/* 243 */     int zStep = 324;
/*     */     
/* 245 */     for (int a = 0; a < 16; a++) {
/* 246 */       for (int b = 0; b < 16; b++) {
/* 247 */         distances[16 + a * 18 + b * 324 + 343] = pzz[0 + a * 18 + b * 324 + 343];
/* 248 */         distances[-1 + a * 18 + b * 324 + 343] = nzz[15 + a * 18 + b * 324 + 343];
/* 249 */         distances[a * 1 + 288 + b * 324 + 343] = zpz[a * 1 + 0 + b * 324 + 343];
/* 250 */         distances[a * 1 + -18 + b * 324 + 343] = znz[a * 1 + 270 + b * 324 + 343];
/* 251 */         distances[a * 1 + b * 18 + 5184 + 343] = zzp[a * 1 + b * 18 + 0 + 343];
/* 252 */         distances[a * 1 + b * 18 + -324 + 343] = zzn[a * 1 + b * 18 + 4860 + 343];
/*     */       } 
/*     */     } 
/*     */     
/* 256 */     if (initial) {
/* 257 */       class_2841<class_2680> container = this.sectionProvider.get(cx, cy, cz);
/* 258 */       if (container != null) {
/* 259 */         propagateInitial(distances, container);
/*     */       } else {
/* 261 */         propagate(distances);
/*     */       } 
/* 263 */       this.map.put(key, distances);
/*     */     } else {
/* 265 */       propagate(distances);
/*     */     } 
/*     */     
/* 268 */     this.sectionFlags.put(class_2338.method_10064(cx, cy, cz), 127);
/* 269 */     return distances;
/*     */   }
/*     */ 
/*     */   
/*     */   private void propagateInitial(int[] distances, class_2841<class_2680> container) {
/* 274 */     int xIndexOffset = 1;
/* 275 */     int yIndexOffset = 18;
/* 276 */     int zIndexOffset = 324;
/*     */     
/*     */     int x;
/* 279 */     for (x = 0; x < 16; x++) {
/* 280 */       for (int y = 0; y < 16; y++) {
/* 281 */         for (int z = 0; z < 16; z++) {
/* 282 */           int index = (x + 1) * 1 + (y + 1) * 18 + (z + 1) * 324;
/*     */           
/* 284 */           class_2680 blockState = (class_2680)container.method_12321(x, y, z);
/*     */           
/* 286 */           if (this.predicate.matches(blockState)) {
/* 287 */             distances[index] = 0;
/*     */           } else {
/* 289 */             int least = 2147483460;
/*     */             
/* 291 */             least = Math.min(least, distances[index - 1 - 18 - 324] + 187);
/* 292 */             least = Math.min(least, distances[index - 1 - 18] + 153);
/* 293 */             least = Math.min(least, distances[index - 1 - 18 + 324] + 187);
/*     */             
/* 295 */             least = Math.min(least, distances[index - 1 - 324] + 153);
/* 296 */             least = Math.min(least, distances[index - 1] + 108);
/* 297 */             least = Math.min(least, distances[index - 1 + 324] + 153);
/*     */             
/* 299 */             least = Math.min(least, distances[index - 1 + 18 - 324] + 187);
/* 300 */             least = Math.min(least, distances[index - 1 + 18] + 153);
/* 301 */             least = Math.min(least, distances[index - 1 + 18 + 324] + 187);
/*     */             
/* 303 */             least = Math.min(least, distances[index - 18 - 324] + 153);
/* 304 */             least = Math.min(least, distances[index - 18] + 108);
/* 305 */             least = Math.min(least, distances[index - 18 + 324] + 153);
/*     */             
/* 307 */             least = Math.min(least, distances[index - 324] + 108);
/*     */             
/* 309 */             distances[index] = least;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 316 */     for (x = 15; x >= 0; x--) {
/* 317 */       for (int y = 15; y >= 0; y--) {
/* 318 */         for (int z = 15; z >= 0; z--) {
/* 319 */           int index = (x + 1) * 1 + (y + 1) * 18 + (z + 1) * 324;
/* 320 */           int least = distances[index];
/*     */           
/* 322 */           least = Math.min(least, distances[index + 1 + 18 + 324] + 187);
/* 323 */           least = Math.min(least, distances[index + 1 + 18] + 153);
/* 324 */           least = Math.min(least, distances[index + 1 + 18 - 324] + 187);
/*     */           
/* 326 */           least = Math.min(least, distances[index + 1 + 324] + 153);
/* 327 */           least = Math.min(least, distances[index + 1] + 108);
/* 328 */           least = Math.min(least, distances[index + 1 - 324] + 153);
/*     */           
/* 330 */           least = Math.min(least, distances[index + 1 - 18 + 324] + 187);
/* 331 */           least = Math.min(least, distances[index + 1 - 18] + 153);
/* 332 */           least = Math.min(least, distances[index + 1 - 18 - 324] + 187);
/*     */           
/* 334 */           least = Math.min(least, distances[index + 18 + 324] + 153);
/* 335 */           least = Math.min(least, distances[index + 18] + 108);
/* 336 */           least = Math.min(least, distances[index + 18 - 324] + 153);
/*     */           
/* 338 */           least = Math.min(least, distances[index + 324] + 108);
/*     */           
/* 340 */           distances[index] = least;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void propagate(int[] distances) {
/* 347 */     int xIndexOffset = 1;
/* 348 */     int yIndexOffset = 18;
/* 349 */     int zIndexOffset = 324;
/*     */     
/*     */     int x;
/* 352 */     for (x = 0; x < 16; x++) {
/* 353 */       for (int y = 0; y < 16; y++) {
/* 354 */         for (int z = 0; z < 16; z++) {
/* 355 */           int index = (x + 1) * 1 + (y + 1) * 18 + (z + 1) * 324;
/* 356 */           int least = distances[index];
/*     */           
/* 358 */           least = Math.min(least, distances[index - 1 - 18 - 324] + 187);
/* 359 */           least = Math.min(least, distances[index - 1 - 18] + 153);
/* 360 */           least = Math.min(least, distances[index - 1 - 18 + 324] + 187);
/*     */           
/* 362 */           least = Math.min(least, distances[index - 1 - 324] + 153);
/* 363 */           least = Math.min(least, distances[index - 1] + 108);
/* 364 */           least = Math.min(least, distances[index - 1 + 324] + 153);
/*     */           
/* 366 */           least = Math.min(least, distances[index - 1 + 18 - 324] + 187);
/* 367 */           least = Math.min(least, distances[index - 1 + 18] + 153);
/* 368 */           least = Math.min(least, distances[index - 1 + 18 + 324] + 187);
/*     */           
/* 370 */           least = Math.min(least, distances[index - 18 - 324] + 153);
/* 371 */           least = Math.min(least, distances[index - 18] + 108);
/* 372 */           least = Math.min(least, distances[index - 18 + 324] + 153);
/*     */           
/* 374 */           least = Math.min(least, distances[index - 324] + 108);
/*     */           
/* 376 */           distances[index] = least;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 382 */     for (x = 15; x >= 0; x--) {
/* 383 */       for (int y = 15; y >= 0; y--) {
/* 384 */         for (int z = 15; z >= 0; z--) {
/* 385 */           int index = (x + 1) * 1 + (y + 1) * 18 + (z + 1) * 324;
/* 386 */           int least = distances[index];
/*     */           
/* 388 */           least = Math.min(least, distances[index + 1 + 18 + 324] + 187);
/* 389 */           least = Math.min(least, distances[index + 1 + 18] + 153);
/* 390 */           least = Math.min(least, distances[index + 1 + 18 - 324] + 187);
/*     */           
/* 392 */           least = Math.min(least, distances[index + 1 + 324] + 153);
/* 393 */           least = Math.min(least, distances[index + 1] + 108);
/* 394 */           least = Math.min(least, distances[index + 1 - 324] + 153);
/*     */           
/* 396 */           least = Math.min(least, distances[index + 1 - 18 + 324] + 187);
/* 397 */           least = Math.min(least, distances[index + 1 - 18] + 153);
/* 398 */           least = Math.min(least, distances[index + 1 - 18 - 324] + 187);
/*     */           
/* 400 */           least = Math.min(least, distances[index + 18 + 324] + 153);
/* 401 */           least = Math.min(least, distances[index + 18] + 108);
/* 402 */           least = Math.min(least, distances[index + 18 - 324] + 153);
/*     */           
/* 404 */           least = Math.min(least, distances[index + 324] + 108);
/*     */           
/* 406 */           distances[index] = least;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void reset() {
/* 413 */     this.sectionFlags.clear();
/* 414 */     this.map.clear();
/* 415 */     this.lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/* 416 */     this.lastChunk = null;
/*     */   }
/*     */   
/*     */   public int getDistance(int x, int y, int z) {
/* 420 */     int xC = x >> 4;
/* 421 */     int yC = y >> 4;
/* 422 */     int zC = z >> 4;
/*     */     
/* 424 */     int[] array = getOrCreateChunk(xC, yC, zC);
/* 425 */     return array[(x & 0xF) + (y & 0xF) * 18 + (z & 0xF) * 18 * 18 + 343];
/*     */   }
/*     */   
/*     */   public int[] getOrCreateChunk(int cx, int cy, int cz) {
/* 429 */     long pos = class_2338.method_10064(cx, cy, cz);
/*     */     
/* 431 */     if (this.lastChunk == null || this.lastChunkPos != pos) {
/*     */       int[] chunk;
/* 433 */       if (this.sectionFlags.get(pos) == Byte.MAX_VALUE) {
/* 434 */         chunk = (int[])this.map.get(pos);
/*     */       } else {
/* 436 */         chunk = computeFull(cx, cy, cz);
/*     */       } 
/*     */       
/* 439 */       this.lastChunkPos = pos;
/* 440 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 443 */     return this.lastChunk;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\ChunkedPredicateDistanceField.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */