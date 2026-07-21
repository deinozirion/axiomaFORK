/*     */ package com.moulberry.axiom.pather.async;
/*     */ 
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.collections.Position2FloatMap;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.funcinterfaces.IntIntIntFloatConsumer;
/*     */ import com.moulberry.axiom.utils.Box;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import it.unimi.dsi.fastutil.ints.IntList;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.ArrayBlockingQueue;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ 
/*     */ public class AsyncToolPatherMinSDF
/*     */   implements AsyncToolPather
/*     */ {
/*     */   private final int[] sphere;
/*     */   private final int[][] cardinalHalfBalls;
/*     */   private final int[][][] bicardinalBallSlices;
/*  22 */   private final Position2FloatMap minDistances = new Position2FloatMap(Float.MAX_VALUE);
/*     */   private final IntIntIntFloatConsumer consumer;
/*  24 */   private final class_2338.class_2339 lastPosition = new class_2338.class_2339();
/*     */   
/*  26 */   protected final ArrayBlockingQueue<int[]> outputData = (ArrayBlockingQueue)new ArrayBlockingQueue<>(128);
/*     */   
/*     */   public AsyncToolPatherMinSDF(BrushShape brushShape, IntIntIntFloatConsumer consumer) {
/*  29 */     this.consumer = consumer;
/*     */     
/*  31 */     IntArrayList intArrayList = new IntArrayList();
/*  32 */     List<IntList> cardinalHalfSpheres = List.of(new IntArrayList(), new IntArrayList(), new IntArrayList(), new IntArrayList(), new IntArrayList(), new IntArrayList());
/*     */     
/*  34 */     List<List<IntArrayList>> bicardinalSphereSlices = new ArrayList<>();
/*  35 */     for (int i = 0; i < (class_2350.values()).length; i++) {
/*  36 */       List<IntArrayList> list = new ArrayList<>();
/*  37 */       for (int k = 0; k < (class_2350.values()).length; k++) {
/*  38 */         list.add(new IntArrayList());
/*     */       }
/*  40 */       bicardinalSphereSlices.add(list);
/*     */     } 
/*     */     
/*  43 */     Box bounding = brushShape.boundingBox();
/*  44 */     int minX = bounding.pos1().method_10263();
/*  45 */     int minY = bounding.pos1().method_10264();
/*  46 */     int minZ = bounding.pos1().method_10260();
/*  47 */     int maxX = bounding.pos2().method_10263();
/*  48 */     int maxY = bounding.pos2().method_10264();
/*  49 */     int maxZ = bounding.pos2().method_10260();
/*  50 */     for (int x = minX; x <= maxX; x++) {
/*  51 */       for (int y = minY; y <= maxY; y++) {
/*  52 */         for (int z = minZ; z <= maxZ; z++) {
/*  53 */           if (brushShape.isInsideShape(x, y, z)) {
/*  54 */             float sdf = brushShape.sdf(x, y, z);
/*  55 */             int encodedDistance = Float.floatToIntBits(sdf);
/*     */             
/*  57 */             intArrayList.add(x);
/*  58 */             intArrayList.add(y);
/*  59 */             intArrayList.add(z);
/*  60 */             intArrayList.add(encodedDistance);
/*     */             
/*  62 */             for (class_2350 direction : class_2350.values()) {
/*  63 */               int x2 = x + direction.method_10148();
/*  64 */               int y2 = y + direction.method_10164();
/*  65 */               int z2 = z + direction.method_10165();
/*     */               
/*  67 */               float sdf2 = brushShape.sdf(x2, y2, z2);
/*  68 */               if (!brushShape.isInsideShape(x2, y2, z2) || sdf2 >= sdf) {
/*  69 */                 IntList cardinalHalfSphere = cardinalHalfSpheres.get(direction.method_10146());
/*     */                 
/*  71 */                 cardinalHalfSphere.add(x);
/*  72 */                 cardinalHalfSphere.add(y);
/*  73 */                 cardinalHalfSphere.add(z);
/*  74 */                 cardinalHalfSphere.add(encodedDistance);
/*     */                 
/*  76 */                 List<IntArrayList> cardinalSphereSlices = bicardinalSphereSlices.get(direction.method_10146());
/*     */                 
/*  78 */                 for (class_2350 direction2 : class_2350.values()) {
/*  79 */                   int x3 = x - direction2.method_10148();
/*  80 */                   int y3 = y - direction2.method_10164();
/*  81 */                   int z3 = z - direction2.method_10165();
/*     */                   
/*  83 */                   float sdf3 = brushShape.sdf(x3, y3, z3);
/*  84 */                   if (!brushShape.isInsideShape(x3, y3, z3) || sdf3 >= sdf) {
/*  85 */                     IntList cardinalSphereSlice = (IntList)cardinalSphereSlices.get(direction2.method_10146());
/*  86 */                     cardinalSphereSlice.add(x);
/*  87 */                     cardinalSphereSlice.add(y);
/*  88 */                     cardinalSphereSlice.add(z);
/*  89 */                     cardinalSphereSlice.add(encodedDistance);
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  99 */     this.sphere = intArrayList.toIntArray();
/*     */     
/* 101 */     this.cardinalHalfBalls = new int[6][]; int j;
/* 102 */     for (j = 0; j < 6; j++) {
/* 103 */       this.cardinalHalfBalls[j] = ((IntList)cardinalHalfSpheres.get(j)).toIntArray();
/*     */     }
/*     */     
/* 106 */     this.bicardinalBallSlices = new int[6][6][];
/* 107 */     for (j = 0; j < 6; j++) {
/* 108 */       for (int k = 0; k < 6; k++) {
/* 109 */         this.bicardinalBallSlices[j][k] = ((IntArrayList)((List<IntArrayList>)bicardinalSphereSlices.get(j)).get(k)).toIntArray();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void update() {
/*     */     while (true) {
/* 117 */       int[] positions = this.outputData.poll();
/* 118 */       if (positions == null)
/*     */         break; 
/* 120 */       for (int i = 0; i < positions.length; i += 4) {
/* 121 */         this.consumer.accept(positions[i], positions[i + 1], positions[i + 2], Float.intBitsToFloat(positions[i + 3]));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void acceptInitial(long position) {
/* 128 */     int x = class_2338.method_10061(position);
/* 129 */     int y = class_2338.method_10071(position);
/* 130 */     int z = class_2338.method_10083(position);
/* 131 */     this.lastPosition.method_10103(x, y, z);
/*     */     
/* 133 */     IntArrayList outputs = new IntArrayList();
/*     */     
/* 135 */     for (int i = 0; i < this.sphere.length; i += 4) {
/* 136 */       int xo = this.sphere[i] + x;
/* 137 */       int yo = this.sphere[i + 1] + y;
/* 138 */       int zo = this.sphere[i + 2] + z;
/* 139 */       float distance = Float.intBitsToFloat(this.sphere[i + 3]);
/*     */       
/* 141 */       if (this.minDistances.min(xo, yo, zo, distance)) {
/* 142 */         outputs.add(xo);
/* 143 */         outputs.add(yo);
/* 144 */         outputs.add(zo);
/* 145 */         outputs.add(this.sphere[i + 3]);
/*     */       } 
/*     */     } 
/*     */     
/* 149 */     if (!outputs.isEmpty()) {
/*     */       try {
/* 151 */         this.outputData.put(outputs.toIntArray());
/* 152 */       } catch (InterruptedException e) {
/* 153 */         throw new RuntimeException(e);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(long[] positions) {
/* 160 */     if (positions.length == 0)
/*     */       return; 
/* 162 */     int lastX = this.lastPosition.method_10263();
/* 163 */     int lastY = this.lastPosition.method_10264();
/* 164 */     int lastZ = this.lastPosition.method_10260();
/*     */     
/* 166 */     int currX = class_2338.method_10061(positions[0]);
/* 167 */     int currY = class_2338.method_10071(positions[0]);
/* 168 */     int currZ = class_2338.method_10083(positions[0]);
/*     */     
/* 170 */     Position2FloatMap newMinimums = new Position2FloatMap(Float.MAX_VALUE);
/*     */     
/* 172 */     for (int posIndex = 1; posIndex < positions.length; posIndex++) {
/* 173 */       long position = positions[posIndex];
/*     */       
/* 175 */       int nextX = class_2338.method_10061(position);
/* 176 */       int nextY = class_2338.method_10071(position);
/* 177 */       int nextZ = class_2338.method_10083(position);
/*     */       
/* 179 */       int j = currX - lastX;
/* 180 */       int k = currY - lastY;
/* 181 */       int m = currZ - lastZ;
/* 182 */       int firstIndex = getDirectionFromDelta(j, k, m);
/*     */       
/* 184 */       j = nextX - currX;
/* 185 */       k = nextY - currY;
/* 186 */       m = nextZ - currZ;
/* 187 */       int secondIndex = getDirectionFromDelta(j, k, m);
/*     */       
/* 189 */       int[] arrayOfInt = this.bicardinalBallSlices[firstIndex][secondIndex];
/*     */       
/* 191 */       for (int n = 0; n < arrayOfInt.length; n += 4) {
/* 192 */         int xo = arrayOfInt[n] + currX;
/* 193 */         int yo = arrayOfInt[n + 1] + currY;
/* 194 */         int zo = arrayOfInt[n + 2] + currZ;
/* 195 */         float distance = Float.intBitsToFloat(arrayOfInt[n + 3]);
/*     */         
/* 197 */         if (this.minDistances.min(xo, yo, zo, distance)) {
/* 198 */           newMinimums.put(xo, yo, zo, distance);
/*     */         }
/*     */       } 
/*     */       
/* 202 */       lastX = currX;
/* 203 */       lastY = currY;
/* 204 */       lastZ = currZ;
/*     */       
/* 206 */       currX = nextX;
/* 207 */       currY = nextY;
/* 208 */       currZ = nextZ;
/*     */     } 
/*     */     
/* 211 */     int dx = currX - lastX;
/* 212 */     int dy = currY - lastY;
/* 213 */     int dz = currZ - lastZ;
/* 214 */     int directionIndex = getDirectionFromDelta(dx, dy, dz);
/*     */     
/* 216 */     int[] offsets = this.cardinalHalfBalls[directionIndex];
/* 217 */     for (int i = 0; i < offsets.length; i += 4) {
/* 218 */       int xo = offsets[i] + currX;
/* 219 */       int yo = offsets[i + 1] + currY;
/* 220 */       int zo = offsets[i + 2] + currZ;
/* 221 */       float distance = Float.intBitsToFloat(offsets[i + 3]);
/*     */       
/* 223 */       if (this.minDistances.min(xo, yo, zo, distance)) {
/* 224 */         newMinimums.put(xo, yo, zo, distance);
/*     */       }
/*     */     } 
/*     */     
/* 228 */     IntArrayList outputs = new IntArrayList();
/*     */     
/* 230 */     newMinimums.forEachEntry((x, y, z, distance) -> {
/*     */           outputs.add(x);
/*     */           
/*     */           outputs.add(y);
/*     */           outputs.add(z);
/*     */           outputs.add(Float.floatToIntBits(distance));
/*     */         });
/* 237 */     if (!outputs.isEmpty()) {
/*     */       try {
/* 239 */         this.outputData.put(outputs.toIntArray());
/* 240 */       } catch (InterruptedException e) {
/* 241 */         throw new RuntimeException(e);
/*     */       } 
/*     */     }
/*     */     
/* 245 */     this.lastPosition.method_10103(currX, currY, currZ);
/*     */   }
/*     */   
/*     */   private int getDirectionFromDelta(int dx, int dy, int dz) {
/* 249 */     if (dx == 0) {
/* 250 */       if (dy == 0) {
/* 251 */         if (dz == 1)
/* 252 */           return 3; 
/* 253 */         if (dz == -1) {
/* 254 */           return 2;
/*     */         }
/* 256 */         throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */       } 
/* 258 */       if (dz == 0) {
/* 259 */         if (dy == 1)
/* 260 */           return 1; 
/* 261 */         if (dy == -1) {
/* 262 */           return 0;
/*     */         }
/* 264 */         throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */       } 
/*     */       
/* 267 */       throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */     } 
/* 269 */     if (dy == 0 && dz == 0) {
/* 270 */       if (dx == 1)
/* 271 */         return 5; 
/* 272 */       if (dx == -1) {
/* 273 */         return 4;
/*     */       }
/* 275 */       throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */     } 
/*     */     
/* 278 */     throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\pather\async\AsyncToolPatherMinSDF.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */