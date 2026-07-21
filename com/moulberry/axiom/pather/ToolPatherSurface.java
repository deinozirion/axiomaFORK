/*     */ package com.moulberry.axiom.pather;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.collections.Position2dToIntMap;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.BooleanWrapper;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import com.moulberry.axiomclientapi.pathers.BallShape;
/*     */ import com.moulberry.axiomclientapi.pathers.ToolPatherUnique;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import it.unimi.dsi.fastutil.ints.IntList;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2335;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_746;
/*     */ 
/*     */ public class ToolPatherSurface
/*     */   implements ToolPatherUnique {
/*     */   private final int[] sphere;
/*     */   private final int[][] cardinal;
/*  30 */   private final Position2dToIntMap heightMap = new Position2dToIntMap(-2147483648);
/*  31 */   private final PositionSet checked = new PositionSet();
/*  32 */   private MaskContext maskContext = null;
/*     */   
/*  34 */   private class_2338.class_2339 lastBlockPosition = null;
/*  35 */   private class_243 lastPosition = null;
/*  36 */   private class_243 lastLookDirection = null;
/*     */   private final MaskElement maskElement;
/*     */   private final int surfaceDirection;
/*     */   private final class_2335 axisCycle;
/*     */   private final class_2335 axisCycleInverse;
/*     */   
/*     */   public ToolPatherSurface(int radius, BallShape ballShape, MaskElement mask, class_2350 direction) {
/*  43 */     radius = Math.max(0, radius);
/*  44 */     this.maskElement = mask;
/*  45 */     this.surfaceDirection = (direction.method_10171() == class_2350.class_2352.field_11060) ? -1 : 1;
/*  46 */     this.axisCycle = class_2335.method_10057(direction.method_10166(), class_2350.class_2351.field_11052);
/*  47 */     this.axisCycleInverse = this.axisCycle.method_10055();
/*     */     
/*  49 */     IntArrayList intArrayList = new IntArrayList();
/*  50 */     List<IntList> cardinal = List.of(new IntArrayList(), new IntArrayList(), new IntArrayList(), new IntArrayList());
/*     */     
/*  52 */     float radiusSq = (radius + 0.5F) * (radius + 0.5F);
/*  53 */     for (int x = -radius; x <= radius; x++) {
/*  54 */       for (int z = -radius; z <= radius; z++) {
/*  55 */         for (int y = radius; y >= 0; y--) {
/*  56 */           float distanceSq = ballShape.distanceSq(x, y, z);
/*  57 */           if (distanceSq <= radiusSq) {
/*  58 */             intArrayList.add(x);
/*  59 */             intArrayList.add(y);
/*  60 */             intArrayList.add(z);
/*     */             
/*  62 */             if (x <= 0) {
/*  63 */               IntList list = cardinal.get(0);
/*  64 */               list.add(x);
/*  65 */               list.add(y);
/*  66 */               list.add(z);
/*     */             } 
/*  68 */             if (z <= 0) {
/*  69 */               IntList list = cardinal.get(1);
/*  70 */               list.add(x);
/*  71 */               list.add(y);
/*  72 */               list.add(z);
/*     */             } 
/*  74 */             if (x >= 0) {
/*  75 */               IntList list = cardinal.get(2);
/*  76 */               list.add(x);
/*  77 */               list.add(y);
/*  78 */               list.add(z);
/*     */             } 
/*  80 */             if (z >= 0) {
/*  81 */               IntList list = cardinal.get(3);
/*  82 */               list.add(x);
/*  83 */               list.add(y);
/*  84 */               list.add(z);
/*     */             } 
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  93 */     this.sphere = intArrayList.toIntArray();
/*  94 */     this.cardinal = new int[4][];
/*  95 */     for (int i = 0; i < 4; i++) {
/*  96 */       this.cardinal[i] = ((IntList)cardinal.get(i)).toIntArray();
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean update(TriIntConsumer consumer) {
/* 101 */     class_746 class_746 = (class_310.method_1551()).field_1724;
/* 102 */     if (class_746 == null || class_746 != class_310.method_1551().method_1560()) return false;
/*     */     
/* 104 */     class_243 lookDirection = null;
/* 105 */     if (EditorUI.isActive()) {
/* 106 */       if (EditorUI.isMovingCamera()) return false; 
/* 107 */       lookDirection = EditorUI.getMouseLookVector();
/* 108 */     } else if (class_310.method_1551().method_1560() != null) {
/* 109 */       lookDirection = class_310.method_1551().method_1560().method_5720();
/*     */     } 
/* 111 */     if (lookDirection == null) return false;
/*     */     
/* 113 */     class_243 start = class_746.method_33571();
/* 114 */     boolean includeFluids = Tool.defaultIncludeFluids();
/*     */     
/* 116 */     class_1937 level = class_746.method_37908();
/* 117 */     if (this.maskContext == null) this.maskContext = new MaskContext(level);
/*     */     
/* 119 */     int xo = this.axisCycleInverse.method_10056(0, this.surfaceDirection, 0, class_2350.class_2351.field_11048);
/* 120 */     int yo = this.axisCycleInverse.method_10056(0, this.surfaceDirection, 0, class_2350.class_2351.field_11052);
/* 121 */     int zo = this.axisCycleInverse.method_10056(0, this.surfaceDirection, 0, class_2350.class_2351.field_11051);
/*     */     
/* 123 */     if (this.lastLookDirection == null || this.lastBlockPosition == null) {
/* 124 */       RayCaster.RaycastResult raycastResult = RayCaster.raycast(level, start, lookDirection, false, includeFluids, false);
/*     */       
/* 126 */       if (raycastResult != null) {
/* 127 */         this.lastLookDirection = lookDirection;
/* 128 */         this.lastBlockPosition = raycastResult.getBlockPos().method_25503();
/* 129 */         this.lastPosition = raycastResult.getPositionWithinBlock();
/*     */         
/* 131 */         int x = this.lastBlockPosition.method_10263();
/* 132 */         int y = this.lastBlockPosition.method_10264();
/* 133 */         int z = this.lastBlockPosition.method_10260();
/*     */         
/* 135 */         for (int j = 0; j < this.sphere.length; j += 3) {
/* 136 */           int a = this.sphere[j] + this.axisCycle.method_10056(x, y, z, class_2350.class_2351.field_11048);
/* 137 */           int height = this.sphere[j + 1];
/* 138 */           int c = this.sphere[j + 2] + this.axisCycle.method_10056(x, y, z, class_2350.class_2351.field_11051);
/*     */           
/* 140 */           int lastB = this.axisCycle.method_10056(x, y, z, class_2350.class_2351.field_11052) * this.surfaceDirection;
/* 141 */           int fromB = lastB - height;
/* 142 */           int toB = lastB + height;
/*     */           
/* 144 */           int oldB = this.heightMap.get(a, c);
/*     */           
/* 146 */           if (fromB < oldB) fromB = oldB; 
/* 147 */           if (oldB <= toB)
/*     */           {
/*     */ 
/*     */             
/* 151 */             for (int b = toB; b >= fromB; b--) {
/* 152 */               int x1 = this.axisCycleInverse.method_10056(a, b * this.surfaceDirection, c, class_2350.class_2351.field_11048);
/* 153 */               int y1 = this.axisCycleInverse.method_10056(a, b * this.surfaceDirection, c, class_2350.class_2351.field_11052);
/* 154 */               int z1 = this.axisCycleInverse.method_10056(a, b * this.surfaceDirection, c, class_2350.class_2351.field_11051);
/*     */               
/* 156 */               if (this.checked.add(x1, y1, z1)) {
/*     */                 
/* 158 */                 this.maskContext.reset();
/* 159 */                 if (this.maskContext.getBlockState(x1, y1, z1).method_51366() && 
/* 160 */                   !this.maskContext.getBlockState(x1, y1, z1, xo, yo, zo).method_51366() && (
/* 161 */                   this.maskElement == null || this.maskElement.test(this.maskContext, x1, y1, z1))) {
/*     */                   
/* 163 */                   this.heightMap.put(a, c, b);
/* 164 */                   consumer.accept(x1, y1, z1); break;
/*     */                 } 
/*     */               } 
/*     */             }  } 
/*     */         } 
/*     */       } 
/* 170 */       return true;
/*     */     } 
/* 172 */     BooleanWrapper changed = new BooleanWrapper(false);
/*     */     
/* 174 */     double dot = this.lastLookDirection.method_1026(lookDirection);
/* 175 */     double angleChange = Math.toDegrees(Math.acos(dot));
/*     */     
/* 177 */     int steps = 1;
/* 178 */     if (angleChange > 1.0D) steps = (int)Math.ceil(angleChange);
/*     */     
/* 180 */     for (int i = 1; i <= steps; i++) {
/* 181 */       float f = i / steps;
/* 182 */       class_243 look = this.lastLookDirection.method_35590(lookDirection, f);
/*     */       
/* 184 */       RayCaster.RaycastResult raycastResult = RayCaster.raycast(level, start, look, false, includeFluids, false);
/*     */       
/* 186 */       if (raycastResult != null) {
/* 187 */         class_243 withinBlock = raycastResult.getPositionWithinBlock();
/*     */         
/* 189 */         if (raycastResult.getBlockPos().equals(this.lastBlockPosition)) {
/* 190 */           this.lastPosition = withinBlock;
/*     */         }
/*     */         else {
/*     */           
/* 194 */           ToolPatherPoint.smartDDASkipFrom(level, this.lastPosition, withinBlock, false, (x, y, z) -> {
/*     */                 int[] offsets;
/*     */                 
/*     */                 int rawDx = x - this.lastBlockPosition.method_10263();
/*     */                 
/*     */                 int rawDy = y - this.lastBlockPosition.method_10264();
/*     */                 
/*     */                 int rawDz = z - this.lastBlockPosition.method_10260();
/*     */                 
/*     */                 int dx = this.axisCycleInverse.method_10056(rawDx, rawDy, rawDz, class_2350.class_2351.field_11048);
/*     */                 
/*     */                 int dy = this.axisCycleInverse.method_10056(rawDx, rawDy, rawDz, class_2350.class_2351.field_11052);
/*     */                 
/*     */                 int dz = this.axisCycleInverse.method_10056(rawDx, rawDy, rawDz, class_2350.class_2351.field_11051);
/*     */                 
/*     */                 if (dy != 0) {
/*     */                   offsets = this.sphere;
/*     */                 } else if (dx == 0) {
/*     */                   if (dz == 0) {
/*     */                     return;
/*     */                   }
/*     */                   
/*     */                   if (dz == 1) {
/*     */                     offsets = this.cardinal[3];
/*     */                   } else if (dz == -1) {
/*     */                     offsets = this.cardinal[1];
/*     */                   } else {
/*     */                     throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */                   } 
/*     */                 } else if (dz == 0) {
/*     */                   if (dx == 1) {
/*     */                     offsets = this.cardinal[2];
/*     */                   } else if (dx == -1) {
/*     */                     offsets = this.cardinal[0];
/*     */                   } else {
/*     */                     throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */                   } 
/*     */                 } else {
/*     */                   throw new FaultyImplementationError("Not a direction: dx=" + dx + " dy=" + dy + " dz=" + dz);
/*     */                 } 
/*     */                 
/*     */                 for (int j = 0; j < offsets.length; j += 3) {
/*     */                   int a = offsets[j] + this.axisCycle.method_10056(x, y, z, class_2350.class_2351.field_11048);
/*     */                   
/*     */                   int height = offsets[j + 1];
/*     */                   int c = offsets[j + 2] + this.axisCycle.method_10056(x, y, z, class_2350.class_2351.field_11051);
/*     */                   int lastB = this.axisCycle.method_10056(x, y, z, class_2350.class_2351.field_11052) * this.surfaceDirection;
/*     */                   int fromB = lastB - height;
/*     */                   int toB = lastB + height;
/*     */                   int oldB = this.heightMap.get(a, c);
/*     */                   if (fromB < oldB) {
/*     */                     fromB = oldB;
/*     */                   }
/*     */                   if (oldB <= toB) {
/*     */                     for (int b = toB; b >= fromB; b--) {
/*     */                       int x1 = this.axisCycleInverse.method_10056(a, b * this.surfaceDirection, c, class_2350.class_2351.field_11048);
/*     */                       int y1 = this.axisCycleInverse.method_10056(a, b * this.surfaceDirection, c, class_2350.class_2351.field_11052);
/*     */                       int z1 = this.axisCycleInverse.method_10056(a, b * this.surfaceDirection, c, class_2350.class_2351.field_11051);
/*     */                       if (this.checked.add(x1, y1, z1)) {
/*     */                         this.maskContext.reset();
/*     */                         if (this.maskContext.getBlockState(x1, y1, z1).method_51366() && !this.maskContext.getBlockState(x1, y1, z1, xo, yo, zo).method_51366() && (this.maskElement == null || this.maskElement.test(this.maskContext, x1, y1, z1))) {
/*     */                           this.heightMap.put(a, c, b);
/*     */                           changed.value = true;
/*     */                           consumer.accept(x1, y1, z1);
/*     */                           break;
/*     */                         } 
/*     */                       } 
/*     */                     } 
/*     */                   }
/*     */                 } 
/*     */                 this.lastBlockPosition.method_10103(x, y, z);
/*     */               });
/* 266 */           this.lastPosition = withinBlock;
/*     */         } 
/*     */       } 
/*     */     } 
/* 270 */     this.lastLookDirection = lookDirection;
/*     */     
/* 272 */     return changed.value;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\pather\ToolPatherSurface.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */