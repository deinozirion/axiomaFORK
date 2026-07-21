/*     */ package com.moulberry.axiom.pather;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import com.moulberry.axiomclientapi.pathers.BallShape;
/*     */ import com.moulberry.axiomclientapi.pathers.ToolPatherUnique;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import it.unimi.dsi.fastutil.ints.IntList;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_746;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class ToolPatherUnique
/*     */   implements ToolPatherUnique
/*     */ {
/*     */   private boolean realtimeUpdates;
/*     */   private final int[] sphere;
/*     */   private final int[][] cardinal;
/*     */   @Nullable
/*     */   private final PositionSet positions;
/*     */   @Nullable
/*     */   private final ChunkedBooleanRegion preview;
/*  36 */   private class_2338.class_2339 lastBlockPosition = null;
/*  37 */   private class_243 lastPosition = null;
/*  38 */   private class_243 lastLookDirection = null;
/*     */   private boolean includeNonSolid = true;
/*     */   
/*     */   public ToolPatherUnique(int radius, BallShape ballShape) {
/*  42 */     this(radius, true, ballShape);
/*     */   }
/*     */   
/*     */   public ToolPatherUnique(int radius, boolean realtimeUpdates, BallShape ballShape) {
/*  46 */     this.realtimeUpdates = realtimeUpdates;
/*  47 */     if (realtimeUpdates) {
/*  48 */       this.positions = new PositionSet();
/*  49 */       this.preview = null;
/*     */     } else {
/*  51 */       this.positions = null;
/*  52 */       this.preview = new ChunkedBooleanRegion();
/*     */     } 
/*     */     
/*  55 */     radius = Math.max(0, radius);
/*     */     
/*  57 */     IntArrayList intArrayList = new IntArrayList();
/*  58 */     List<IntList> cardinal = List.of(new IntArrayList(), new IntArrayList(), new IntArrayList(), new IntArrayList(), new IntArrayList(), new IntArrayList());
/*     */ 
/*     */     
/*  61 */     float radiusSq = (radius + 0.5F) * (radius + 0.5F);
/*  62 */     for (int x = -radius - 1; x <= radius + 1; x++) {
/*  63 */       for (int y = -radius - 1; y <= radius + 1; y++) {
/*  64 */         for (int z = -radius - 1; z <= radius + 1; z++) {
/*  65 */           float distanceSq = ballShape.distanceSq(x, y, z);
/*  66 */           if (distanceSq <= radiusSq) {
/*  67 */             intArrayList.add(x);
/*  68 */             intArrayList.add(y);
/*  69 */             intArrayList.add(z);
/*     */           } else {
/*  71 */             for (class_2350 direction : class_2350.values()) {
/*  72 */               int x2 = x - direction.method_10148();
/*  73 */               int y2 = y - direction.method_10164();
/*  74 */               int z2 = z - direction.method_10165();
/*     */               
/*  76 */               float distanceSq2 = ballShape.distanceSq(x2, y2, z2);
/*     */               
/*  78 */               if (distanceSq2 <= radiusSq) {
/*  79 */                 IntList list = cardinal.get(direction.method_10146());
/*  80 */                 list.add(x2);
/*  81 */                 list.add(y2);
/*  82 */                 list.add(z2);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  90 */     this.sphere = intArrayList.toIntArray();
/*  91 */     this.cardinal = new int[6][];
/*  92 */     for (int i = 0; i < 6; i++) {
/*  93 */       this.cardinal[i] = ((IntList)cardinal.get(i)).toIntArray();
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean update(TriIntConsumer consumer) {
/*  98 */     class_746 class_746 = (class_310.method_1551()).field_1724;
/*  99 */     if (class_746 == null || class_746 != class_310.method_1551().method_1560()) return false;
/*     */     
/* 101 */     if (!EditorUI.isActive()) return false; 
/* 102 */     if (EditorUI.isMovingCamera()) return false; 
/* 103 */     class_243 currentLookDirection = EditorUI.getMouseLookVector();
/* 104 */     if (currentLookDirection == null) return false;
/*     */     
/* 106 */     class_243 start = class_746.method_33571();
/* 107 */     boolean includeFluids = Tool.defaultIncludeFluids();
/*     */     
/* 109 */     if (this.lastLookDirection == null || this.lastBlockPosition == null) {
/* 110 */       if (!this.positions.isEmpty()) throw new FaultyImplementationError();
/*     */       
/* 112 */       RayCaster.RaycastResult raycastResult = RayCaster.raycast(class_746.method_37908(), start, currentLookDirection, false, includeFluids, this.includeNonSolid);
/*     */       
/* 114 */       if (raycastResult != null) {
/* 115 */         this.lastLookDirection = currentLookDirection;
/* 116 */         this.lastBlockPosition = raycastResult.getBlockPos().method_25503();
/* 117 */         this.lastPosition = raycastResult.getPositionWithinBlock();
/*     */         
/* 119 */         if (this.realtimeUpdates) {
/* 120 */           if (this.positions == null) throw new FaultyImplementationError();
/*     */           
/* 122 */           for (int i = 0; i < this.sphere.length; i += 3) {
/* 123 */             int x = this.sphere[i] + this.lastBlockPosition.method_10263();
/* 124 */             int y = this.sphere[i + 1] + this.lastBlockPosition.method_10264();
/* 125 */             int z = this.sphere[i + 2] + this.lastBlockPosition.method_10260();
/* 126 */             if (this.positions.add(x, y, z)) {
/* 127 */               consumer.accept(x, y, z);
/*     */             }
/*     */           } 
/*     */         } else {
/* 131 */           if (this.preview == null) throw new FaultyImplementationError();
/*     */           
/* 133 */           for (int i = 0; i < this.sphere.length; i += 3) {
/* 134 */             int x = this.sphere[i] + this.lastBlockPosition.method_10263();
/* 135 */             int y = this.sphere[i + 1] + this.lastBlockPosition.method_10264();
/* 136 */             int z = this.sphere[i + 2] + this.lastBlockPosition.method_10260();
/* 137 */             this.preview.add(x, y, z);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 142 */       return true;
/*     */     } 
/* 144 */     int oldCount = (this.preview != null) ? this.preview.count() : this.positions.count();
/*     */     
/* 146 */     List<class_241> mousePositions = EditorUI.imguiGlfw.getCapturedInterframeMousePositions();
/*     */     
/* 148 */     for (int mouseI = 0; mouseI < mousePositions.size(); mouseI++) {
/* 149 */       class_241 mousePosition = mousePositions.get(mouseI);
/* 150 */       class_243 lookDirection = EditorUI.getMouseLookVector(mousePosition.field_1343, mousePosition.field_1342);
/* 151 */       if (lookDirection != null) {
/*     */         
/* 153 */         double dot = this.lastLookDirection.method_1026(lookDirection);
/* 154 */         double angleChange = Math.toDegrees(Math.acos(dot));
/*     */         
/* 156 */         int steps = 1;
/* 157 */         if (angleChange > 1.0D) steps = (int)Math.ceil(angleChange);
/*     */         
/* 159 */         for (int i = 1; i <= steps; i++) {
/* 160 */           float f = i / steps;
/* 161 */           class_243 look = this.lastLookDirection.method_35590(lookDirection, f);
/*     */           
/* 163 */           RayCaster.RaycastResult raycastResult = RayCaster.raycast(class_746.method_37908(), start, look, false, includeFluids, true);
/*     */           
/* 165 */           if (raycastResult != null) {
/* 166 */             class_243 withinBlock = raycastResult.getPositionWithinBlock();
/*     */             
/* 168 */             if (raycastResult.getBlockPos().equals(this.lastBlockPosition)) {
/* 169 */               this.lastPosition = withinBlock;
/*     */             }
/*     */             else {
/*     */               
/* 173 */               ToolPatherPoint.smartDDASkipFrom(class_746.method_37908(), this.lastPosition, withinBlock, this.includeNonSolid, (x, y, z) -> {
/*     */                     int[] offsets;
/*     */                     int dx = x - this.lastBlockPosition.method_10263();
/*     */                     int dy = y - this.lastBlockPosition.method_10264();
/*     */                     int dz = z - this.lastBlockPosition.method_10260();
/*     */                     if (dx == 0) {
/*     */                       if (dy == 0) {
/*     */                         if (dz == 0) {
/*     */                           return;
/*     */                         }
/*     */                         if (dz == 1) {
/*     */                           offsets = this.cardinal[3];
/*     */                         } else if (dz == -1) {
/*     */                           offsets = this.cardinal[2];
/*     */                         } else {
/*     */                           throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */                         } 
/*     */                       } else if (dz == 0) {
/*     */                         if (dy == 1) {
/*     */                           offsets = this.cardinal[1];
/*     */                         } else if (dy == -1) {
/*     */                           offsets = this.cardinal[0];
/*     */                         } else {
/*     */                           throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */                         } 
/*     */                       } else {
/*     */                         throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */                       } 
/*     */                     } else if (dy == 0 && dz == 0) {
/*     */                       if (dx == 1) {
/*     */                         offsets = this.cardinal[5];
/*     */                       } else if (dx == -1) {
/*     */                         offsets = this.cardinal[4];
/*     */                       } else {
/*     */                         throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */                       } 
/*     */                     } else {
/*     */                       throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */                     } 
/*     */                     if (this.realtimeUpdates) {
/*     */                       if (this.positions == null) {
/*     */                         throw new FaultyImplementationError();
/*     */                       }
/*     */                       for (int j = 0; j < offsets.length; j += 3) {
/*     */                         int offsetX = offsets[j] + x;
/*     */                         int offsetY = offsets[j + 1] + y;
/*     */                         int offsetZ = offsets[j + 2] + z;
/*     */                         if (this.positions.add(offsetX, offsetY, offsetZ)) {
/*     */                           consumer.accept(offsetX, offsetY, offsetZ);
/*     */                         }
/*     */                       } 
/*     */                     } else {
/*     */                       if (this.preview == null) {
/*     */                         throw new FaultyImplementationError();
/*     */                       }
/*     */                       for (int j = 0; j < offsets.length; j += 3) {
/*     */                         int offsetX = offsets[j] + x;
/*     */                         int offsetY = offsets[j + 1] + y;
/*     */                         int offsetZ = offsets[j + 2] + z;
/*     */                         this.preview.add(offsetX, offsetY, offsetZ);
/*     */                       } 
/*     */                     } 
/*     */                     this.lastBlockPosition.method_10103(x, y, z);
/*     */                   });
/* 237 */               this.lastPosition = withinBlock;
/*     */             } 
/*     */           } 
/*     */         } 
/* 241 */         this.lastLookDirection = lookDirection;
/*     */       } 
/*     */     } 
/* 244 */     int newCount = (this.preview != null) ? this.preview.count() : this.positions.count();
/*     */     
/* 246 */     return (newCount != oldCount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void finish(TriIntConsumer consumer) {
/* 251 */     if (this.realtimeUpdates) {
/*     */       return;
/*     */     }
/*     */     
/* 255 */     this.realtimeUpdates = true;
/*     */     
/* 257 */     if (this.preview == null) throw new FaultyImplementationError(); 
/* 258 */     this.preview.forEach(consumer);
/*     */   }
/*     */   
/*     */   public void renderPreview(class_4184 camera, long time, class_4587 matrices, Matrix4f projection, int effects) {
/* 262 */     if (this.preview != null) {
/* 263 */       this.preview.render(camera, class_243.field_1353, matrices, projection, time, effects);
/*     */     }
/*     */   }
/*     */   
/*     */   public void close() {
/* 268 */     if (this.preview != null) this.preview.close(); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\pather\ToolPatherUnique.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */