/*     */ package com.moulberry.axiom.pather.async;
/*     */ 
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.utils.Box;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import it.unimi.dsi.fastutil.ints.IntList;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.ArrayBlockingQueue;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ 
/*     */ public class AsyncToolPatherUnique
/*     */   implements AsyncToolPather
/*     */ {
/*     */   private final int[] sphere;
/*     */   private final int[][] cardinal;
/*     */   private final PositionSet positions;
/*     */   private final TriIntConsumer consumer;
/*  23 */   private final class_2338.class_2339 lastPosition = new class_2338.class_2339();
/*     */   
/*  25 */   protected final ArrayBlockingQueue<long[]> outputPositions = (ArrayBlockingQueue)new ArrayBlockingQueue<>(128);
/*     */   
/*     */   public AsyncToolPatherUnique(BrushShape brushShape, TriIntConsumer consumer) {
/*  28 */     this.positions = new PositionSet();
/*  29 */     this.consumer = consumer;
/*     */     
/*  31 */     IntArrayList intArrayList = new IntArrayList();
/*  32 */     List<IntList> cardinal = List.of(new IntArrayList(), new IntArrayList(), new IntArrayList(), new IntArrayList(), new IntArrayList(), new IntArrayList());
/*     */ 
/*     */     
/*  35 */     Box bounding = brushShape.boundingBox();
/*  36 */     int minX = bounding.pos1().method_10263() - 1;
/*  37 */     int minY = bounding.pos1().method_10264() - 1;
/*  38 */     int minZ = bounding.pos1().method_10260() - 1;
/*  39 */     int maxX = bounding.pos2().method_10263() + 1;
/*  40 */     int maxY = bounding.pos2().method_10264() + 1;
/*  41 */     int maxZ = bounding.pos2().method_10260() + 1;
/*  42 */     for (int x = minX; x <= maxX; x++) {
/*  43 */       for (int y = minY; y <= maxY; y++) {
/*  44 */         for (int z = minZ; z <= maxZ; z++) {
/*  45 */           if (brushShape.isInsideShape(x, y, z)) {
/*  46 */             intArrayList.add(x);
/*  47 */             intArrayList.add(y);
/*  48 */             intArrayList.add(z);
/*     */           } else {
/*  50 */             for (class_2350 direction : class_2350.values()) {
/*  51 */               int x2 = x - direction.method_10148();
/*  52 */               int y2 = y - direction.method_10164();
/*  53 */               int z2 = z - direction.method_10165();
/*     */               
/*  55 */               if (brushShape.isInsideShape(x2, y2, z2)) {
/*  56 */                 IntList list = cardinal.get(direction.method_10146());
/*  57 */                 list.add(x2);
/*  58 */                 list.add(y2);
/*  59 */                 list.add(z2);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  67 */     this.sphere = intArrayList.toIntArray();
/*  68 */     this.cardinal = new int[6][];
/*  69 */     for (int i = 0; i < 6; i++) {
/*  70 */       this.cardinal[i] = ((IntList)cardinal.get(i)).toIntArray();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void update() {
/*     */     while (true) {
/*  77 */       long[] positions = this.outputPositions.poll();
/*  78 */       if (positions == null)
/*     */         break; 
/*  80 */       for (long position : positions) {
/*  81 */         this.consumer.accept(class_2338.method_10061(position), class_2338.method_10071(position), class_2338.method_10083(position));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void acceptInitial(long position) {
/*  88 */     int x = class_2338.method_10061(position);
/*  89 */     int y = class_2338.method_10071(position);
/*  90 */     int z = class_2338.method_10083(position);
/*  91 */     this.lastPosition.method_10103(x, y, z);
/*     */     
/*  93 */     LongArrayList outputs = new LongArrayList();
/*     */     
/*  95 */     for (int i = 0; i < this.sphere.length; i += 3) {
/*  96 */       int xo = this.sphere[i] + x;
/*  97 */       int yo = this.sphere[i + 1] + y;
/*  98 */       int zo = this.sphere[i + 2] + z;
/*  99 */       if (this.positions.add(xo, yo, zo)) {
/* 100 */         outputs.add(class_2338.method_10064(xo, yo, zo));
/*     */       }
/*     */     } 
/*     */     
/* 104 */     if (!outputs.isEmpty()) {
/*     */       try {
/* 106 */         this.outputPositions.put(outputs.toLongArray());
/* 107 */       } catch (InterruptedException e) {
/* 108 */         throw new RuntimeException(e);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(long[] positions) {
/* 115 */     int lastX = this.lastPosition.method_10263();
/* 116 */     int lastY = this.lastPosition.method_10264();
/* 117 */     int lastZ = this.lastPosition.method_10260();
/*     */     
/* 119 */     LongArrayList outputs = new LongArrayList();
/*     */     
/* 121 */     for (long position : positions) {
/* 122 */       int offsets[], x = class_2338.method_10061(position);
/* 123 */       int y = class_2338.method_10071(position);
/* 124 */       int z = class_2338.method_10083(position);
/*     */       
/* 126 */       int dx = x - lastX;
/* 127 */       int dy = y - lastY;
/* 128 */       int dz = z - lastZ;
/*     */ 
/*     */       
/* 131 */       if (dx == 0) {
/* 132 */         if (dy == 0) {
/* 133 */           if (dz == 1) {
/* 134 */             offsets = this.cardinal[3];
/* 135 */           } else if (dz == -1) {
/* 136 */             offsets = this.cardinal[2];
/*     */           } else {
/* 138 */             throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */           } 
/* 140 */         } else if (dz == 0) {
/* 141 */           if (dy == 1) {
/* 142 */             offsets = this.cardinal[1];
/* 143 */           } else if (dy == -1) {
/* 144 */             offsets = this.cardinal[0];
/*     */           } else {
/* 146 */             throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */           } 
/*     */         } else {
/* 149 */           throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */         } 
/* 151 */       } else if (dy == 0 && dz == 0) {
/* 152 */         if (dx == 1) {
/* 153 */           offsets = this.cardinal[5];
/* 154 */         } else if (dx == -1) {
/* 155 */           offsets = this.cardinal[4];
/*     */         } else {
/* 157 */           throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */         } 
/*     */       } else {
/* 160 */         throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */       } 
/*     */       
/* 163 */       for (int j = 0; j < offsets.length; j += 3) {
/* 164 */         int offsetX = offsets[j] + x;
/* 165 */         int offsetY = offsets[j + 1] + y;
/* 166 */         int offsetZ = offsets[j + 2] + z;
/* 167 */         if (this.positions.add(offsetX, offsetY, offsetZ)) {
/* 168 */           outputs.add(class_2338.method_10064(offsetX, offsetY, offsetZ));
/*     */         }
/*     */       } 
/*     */       
/* 172 */       lastX = x;
/* 173 */       lastY = y;
/* 174 */       lastZ = z;
/*     */     } 
/*     */     
/* 177 */     if (!outputs.isEmpty()) {
/*     */       try {
/* 179 */         this.outputPositions.put(outputs.toLongArray());
/* 180 */       } catch (InterruptedException e) {
/* 181 */         throw new RuntimeException(e);
/*     */       } 
/*     */     }
/*     */     
/* 185 */     this.lastPosition.method_10103(lastX, lastY, lastZ);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\pather\async\AsyncToolPatherUnique.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */