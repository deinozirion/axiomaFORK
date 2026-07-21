/*     */ package com.moulberry.axiom.tools.generator;
/*     */ 
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Random;
/*     */ import java.util.concurrent.ThreadLocalRandom;
/*     */ import java.util.concurrent.atomic.AtomicReference;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2374;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_5;
/*     */ import net.minecraft.class_9;
/*     */ 
/*     */ public class TreeGeneration {
/*     */   public static ChunkedBlockRegion generateCyprus(class_1937 level, class_2338 pos) {
/*  24 */     Random random = ThreadLocalRandom.current();
/*     */     
/*  26 */     int height = 10 + random.nextInt(9);
/*     */     
/*  28 */     ChunkedBlockRegion region = new ChunkedBlockRegion();
/*     */     
/*  30 */     for (int y = 0; y < height; y++) {
/*  31 */       region.addBlockWithoutDirty(pos.method_10263(), pos.method_10264() + y, pos.method_10260(), class_2246.field_10558.method_9564());
/*     */     }
/*  33 */     int leafHeight = 23 + random.nextInt(-1, 2);
/*  34 */     for (int i = height; i < leafHeight; i++) {
/*  35 */       region.addBlockWithoutDirty(pos.method_10263(), pos.method_10264() + i, pos.method_10260(), class_2246.field_28673.method_9564());
/*     */     }
/*     */     
/*  38 */     generateCyprusLeaves(pos.method_10069(0, 4, 0), height, region, class_2246.field_28673.method_9564());
/*  39 */     region.addBlockWithoutDirty(pos.method_10263() + 1, pos.method_10264() + 3, pos.method_10260(), class_2246.field_28673.method_9564());
/*  40 */     region.addBlockWithoutDirty(pos.method_10263() - 1, pos.method_10264() + 3, pos.method_10260(), class_2246.field_28673.method_9564());
/*  41 */     region.addBlockWithoutDirty(pos.method_10263(), pos.method_10264() + 3, pos.method_10260() + 1, class_2246.field_28673.method_9564());
/*  42 */     region.addBlockWithoutDirty(pos.method_10263(), pos.method_10264() + 3, pos.method_10260() - 1, class_2246.field_28673.method_9564());
/*     */     
/*  44 */     return region;
/*     */   }
/*     */   
/*     */   private static void generateCyprusLeaves(class_2338 pos, int height, ChunkedBlockRegion region, class_2680 blockState) {
/*  48 */     class_5 heap = new class_5();
/*     */     
/*  50 */     class_9 heapNode = new class_9(pos.method_10263(), pos.method_10264(), pos.method_10260());
/*  51 */     heap.method_2(heapNode);
/*     */     
/*  53 */     PositionSet visited = new PositionSet();
/*  54 */     visited.add(pos.method_10263(), pos.method_10264(), pos.method_10260());
/*     */     
/*  56 */     PositionSet reached = new PositionSet();
/*     */     
/*  58 */     int[] offsets = { 0, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, -1, 0, 0, 1, 0, 0, -1, -1, 0, 0, -1, 0, 1, -1, 0, -1 };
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
/*  69 */     Random random = ThreadLocalRandom.current();
/*     */     
/*  71 */     for (int i = 0; i < 14 * height && 
/*  72 */       !heap.method_8(); i++) {
/*     */ 
/*     */       
/*  75 */       heapNode = heap.method_6();
/*     */       
/*  77 */       reached.add(heapNode.field_40, heapNode.field_39, heapNode.field_38);
/*     */       
/*  79 */       for (int i1 = 0; i1 < offsets.length; i1 += 3) {
/*  80 */         int newX = heapNode.field_40 + offsets[i1];
/*  81 */         int newY = heapNode.field_39 + offsets[i1 + 1];
/*  82 */         int newZ = heapNode.field_38 + offsets[i1 + 2];
/*     */         
/*  84 */         if (!visited.contains(newX, newY, newZ)) {
/*  85 */           float dy; visited.add(newX, newY, newZ);
/*     */           
/*  87 */           class_9 newNode = new class_9(newX, newY, newZ);
/*     */           
/*  89 */           float dx = (pos.method_10263() - newX);
/*     */           
/*  91 */           if (newY > pos.method_10264() + 15) {
/*  92 */             dy = (4 + newY - pos.method_10264() + 15);
/*     */           } else {
/*  94 */             dy = (pos.method_10264() - newY) / 15.0F * 4.0F;
/*     */           } 
/*  96 */           float dz = (pos.method_10260() - newZ);
/*     */           
/*  98 */           if (offsets[i1 + 1] < 0) {
/*  99 */             newNode.field_47 += 4.0F;
/*     */           }
/*     */           
/* 102 */           newNode.field_47 = (float)(newNode.field_47 + Math.sqrt((dx * dx * 4.0F + dy * dy + dz * dz * 4.0F)));
/*     */ 
/*     */ 
/*     */           
/* 106 */           heap.method_2(newNode);
/*     */         } 
/*     */       } 
/*     */     } 
/* 110 */     reached.forEach((x, y, z) -> {
/*     */           if ((x == pos.method_10263() && z == pos.method_10260()) || y < pos.method_10264()) {
/*     */             region.addBlockIfNotPresent(x, y, z, blockState);
/*     */             return;
/*     */           } 
/*     */           if (y < pos.method_10264() + height && Math.abs(x - pos.method_10263()) + Math.abs(z - pos.method_10260()) <= 1) {
/*     */             region.addBlockIfNotPresent(x, y, z, blockState);
/*     */             if (random.nextFloat() < 0.5D)
/*     */               region.addBlockIfNotPresent(x, y + 1, z, blockState); 
/*     */             return;
/*     */           } 
/*     */           int neighbors = 0;
/*     */           if (reached.contains(x + 1, y, z))
/*     */             neighbors++; 
/*     */           if (reached.contains(x - 1, y, z))
/*     */             neighbors++; 
/*     */           if (reached.contains(x, y + 1, z))
/*     */             neighbors++; 
/*     */           if (reached.contains(x, y - 1, z))
/*     */             neighbors++; 
/*     */           if (reached.contains(x, y, z + 1))
/*     */             neighbors++; 
/*     */           if (reached.contains(x, y, z - 1))
/*     */             neighbors++; 
/*     */           if (random.nextFloat() <= 0.5D + 0.5D * neighbors * neighbors / 30.0D) {
/*     */             region.addBlockIfNotPresent(x, y, z, blockState);
/*     */             if (random.nextFloat() < 0.5D)
/*     */               region.addBlockIfNotPresent(x, y + 1, z, blockState); 
/*     */           } 
/*     */         });
/*     */   }
/*     */   
/*     */   public static ChunkedBlockRegion generateAsh(class_1937 level, class_2338 pos) {
/* 143 */     ChunkedBlockRegion region = new ChunkedBlockRegion();
/*     */     
/* 145 */     List<class_243> attractionPoints = new ArrayList<>();
/* 146 */     Random random = ThreadLocalRandom.current();
/*     */     
/* 148 */     int height = 10 + random.nextInt(17);
/*     */     
/* 150 */     for (int i = 0; i < 1000; i++) {
/* 151 */       float angle = random.nextFloat() * 2.0F * 3.1415927F;
/* 152 */       float angleX = (float)Math.sin(angle);
/* 153 */       float angleZ = (float)Math.cos(angle);
/*     */ 
/*     */       
/* 156 */       double y = (random.nextFloat() * (height - 5) + 5.0F);
/* 157 */       double spread = (height - y) / (height / 5.0F) + 3.0D;
/* 158 */       double randomSpread = random.nextFloat() * spread;
/*     */       
/* 160 */       attractionPoints.add(new class_243(pos
/* 161 */             .method_10263() + 0.5D + angleX * randomSpread, pos
/* 162 */             .method_10264() + 0.5D + y, pos
/* 163 */             .method_10260() + 0.5D + angleZ * randomSpread));
/*     */     } 
/*     */ 
/*     */     
/* 167 */     SpaceColonization.TreeNode root = new SpaceColonization.TreeNode(class_243.method_24953((class_2382)pos));
/*     */     
/* 169 */     AtomicReference<SpaceColonization.TreeNode> last = new AtomicReference<>(root);
/*     */     
/* 171 */     class_2338 end = pos.method_10069(random.nextInt(-1, 2), height, random.nextInt(-1, 2));
/*     */ 
/*     */     
/* 174 */     Rasterization3D.dda(pos, end, (x, y, z) -> {
/*     */           SpaceColonization.TreeNode newNode = new SpaceColonization.TreeNode(new class_243(x + 0.5D, y + 0.5D, z + 0.5D));
/*     */           
/*     */           ((SpaceColonization.TreeNode)last.get()).children.add(newNode);
/*     */           
/*     */           last.set(newNode);
/*     */         });
/* 181 */     SpaceColonization.colonize(root, attractionPoints, 3.0F, 6.0F);
/*     */     
/* 183 */     root.generate(region, class_2246.field_10178.method_9564());
/*     */     
/* 185 */     generateAshLeavesAtBranches(root, pos, height, region);
/* 186 */     generateAshLeaves(last.get(), pos, height, region);
/*     */     
/* 188 */     generateAshStump(level, pos, region, class_2246.field_10178.method_9564());
/*     */     
/* 190 */     return region;
/*     */   }
/*     */   
/*     */   private static boolean removeBranchesBelowLength(SpaceColonization.TreeNode node, int currentLength, int threshold) {
/* 194 */     if (node.children.isEmpty())
/* 195 */       return (currentLength < threshold); 
/* 196 */     if (node.children.size() == 1) {
/* 197 */       return removeBranchesBelowLength(node.children.get(0), currentLength + 1, threshold);
/*     */     }
/* 199 */     node.children.removeIf(child -> removeBranchesBelowLength(child, 0, threshold));
/*     */     
/* 201 */     return false;
/*     */   }
/*     */   
/*     */   private static void generateAshLeavesAtBranches(SpaceColonization.TreeNode node, class_2338 rootPosition, int height, ChunkedBlockRegion region) {
/* 205 */     if (node.children.isEmpty()) {
/* 206 */       generateAshLeaves(node, rootPosition, height, region);
/*     */     } else {
/* 208 */       for (SpaceColonization.TreeNode child : node.children) {
/* 209 */         generateAshLeavesAtBranches(child, rootPosition, height, region);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void generateAshStump(class_1937 level, class_2338 pos, ChunkedBlockRegion region, class_2680 blockState) {
/* 215 */     class_5 heap = new class_5();
/*     */     
/* 217 */     class_9 heapNode = new class_9(pos.method_10263(), pos.method_10264(), pos.method_10260());
/* 218 */     heap.method_2(heapNode);
/*     */     
/* 220 */     PositionSet visited = new PositionSet();
/* 221 */     visited.add(pos.method_10263(), pos.method_10264(), pos.method_10260());
/*     */     
/* 223 */     int[] offsets = { 0, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, -1, 0, 0, 1, 0, 0, -1, -1, 0, 0, -1, 0, 1, -1, 0, -1 };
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
/* 234 */     Random random = ThreadLocalRandom.current();
/*     */     
/* 236 */     for (int i = 0; i < 8 && 
/* 237 */       !heap.method_8(); i++) {
/*     */ 
/*     */       
/* 240 */       heapNode = heap.method_6();
/*     */       
/* 242 */       region.addBlockIfNotPresent(heapNode.field_40, heapNode.field_39, heapNode.field_38, blockState);
/*     */       
/* 244 */       for (int i1 = 0; i1 < offsets.length; i1 += 3) {
/* 245 */         int newX = heapNode.field_40 + offsets[i1];
/* 246 */         int newY = heapNode.field_39 + offsets[i1 + 1];
/* 247 */         int newZ = heapNode.field_38 + offsets[i1 + 2];
/*     */         
/* 249 */         if (offsets[i1 + 1] != 0 || 
/* 250 */           level.method_8320(new class_2338(newX, newY - 1, newZ)).method_51366())
/*     */         {
/*     */ 
/*     */ 
/*     */           
/* 255 */           if (!visited.contains(newX, newY, newZ)) {
/* 256 */             visited.add(newX, newY, newZ);
/*     */             
/* 258 */             class_9 newNode = new class_9(newX, newY, newZ);
/*     */             
/* 260 */             float dx = (pos.method_10263() - newX);
/* 261 */             float dy = (pos.method_10264() - newY);
/* 262 */             float dz = (pos.method_10260() - newZ);
/*     */             
/* 264 */             newNode.field_47 = (float)(newNode.field_47 + Math.sqrt((dx * dx * 4.0F + dy * dy + dz * dz * 4.0F)));
/* 265 */             newNode.field_47 = (float)(newNode.field_47 + random.nextGaussian());
/*     */             
/* 267 */             heap.method_2(newNode);
/*     */           }  } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   private static void generateAshLeaves(SpaceColonization.TreeNode node, class_2338 rootPosition, int height, ChunkedBlockRegion region) {
/* 273 */     class_5 heap = new class_5();
/* 274 */     class_2338 pos = class_2338.method_49638((class_2374)node.position);
/*     */     
/* 276 */     class_9 leafNode = new class_9(pos.method_10263(), pos.method_10264(), pos.method_10260());
/* 277 */     heap.method_2(leafNode);
/*     */     
/* 279 */     PositionSet visited = new PositionSet();
/* 280 */     visited.add(pos.method_10263(), pos.method_10264(), pos.method_10260());
/*     */     
/* 282 */     class_2350[] directions = class_2350.values();
/* 283 */     Random random = ThreadLocalRandom.current();
/*     */     
/* 285 */     int leaves = 32 + random.nextInt(32);
/* 286 */     leaves += 32 * (height - pos.method_10264() - rootPosition.method_10264()) / height;
/*     */     
/* 288 */     for (int i = 0; i < leaves && 
/* 289 */       !heap.method_8(); i++) {
/*     */ 
/*     */       
/* 292 */       leafNode = heap.method_6();
/*     */       
/* 294 */       region.addBlockIfNotPresent(leafNode.field_40, leafNode.field_39, leafNode.field_38, class_2246.field_10503.method_9564());
/*     */       
/* 296 */       for (class_2350 direction : directions) {
/* 297 */         int newX = leafNode.field_40 + direction.method_10148();
/* 298 */         int newY = leafNode.field_39 + direction.method_10164();
/* 299 */         int newZ = leafNode.field_38 + direction.method_10165();
/*     */         
/* 301 */         if (!visited.contains(newX, newY, newZ)) {
/* 302 */           visited.add(newX, newY, newZ);
/*     */           
/* 304 */           class_9 newNode = new class_9(newX, newY, newZ);
/*     */           
/* 306 */           float dx = (pos.method_10263() - newX);
/* 307 */           float dy = (pos.method_10264() - newY);
/* 308 */           float dz = (pos.method_10260() - newZ);
/*     */           
/* 310 */           newNode.field_47 = (float)(newNode.field_47 + Math.sqrt((dx * dx + dy * dy * 3.0F + dz * dz)));
/* 311 */           newNode.field_47 = (float)(newNode.field_47 + random.nextGaussian() * 0.75D);
/*     */           
/* 313 */           int y = leafNode.field_39 - rootPosition.method_10264();
/* 314 */           double spread = ((height - y) / height / 5.0F + 3.0F);
/*     */           
/* 316 */           double distanceToCenterX = (leafNode.field_40 - rootPosition.method_10263());
/* 317 */           double distanceToCenterZ = (leafNode.field_38 - rootPosition.method_10260());
/* 318 */           double distanceToCenter = Math.sqrt(distanceToCenterX * distanceToCenterX + distanceToCenterZ * distanceToCenterZ);
/*     */           
/* 320 */           newNode.field_47 = (float)(newNode.field_47 + Math.abs(distanceToCenter - spread) * (random.nextFloat() + 0.5D));
/*     */           
/* 322 */           heap.method_2(newNode);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\generator\TreeGeneration.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */