/*     */ package com.moulberry.axiom.tools.lasso_select;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_746;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Vector2d;
/*     */ import org.joml.Vector3d;
/*     */ import org.joml.Vector4f;
/*     */ 
/*     */ public final class PendingLassoSelect extends Record {
/*     */   private final byte[] data;
/*     */   private final int width;
/*     */   private final int height;
/*     */   private final int depth;
/*     */   private final boolean includeNonSolid;
/*     */   private final int mode;
/*     */   
/*  24 */   public PendingLassoSelect(byte[] data, int width, int height, int depth, boolean includeNonSolid, int mode) { this.data = data; this.width = width; this.height = height; this.depth = depth; this.includeNonSolid = includeNonSolid; this.mode = mode; } public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/lasso_select/PendingLassoSelect;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #24	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*  24 */     //   0	7	0	this	Lcom/moulberry/axiom/tools/lasso_select/PendingLassoSelect; } public byte[] data() { return this.data; } public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/lasso_select/PendingLassoSelect;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #24	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/tools/lasso_select/PendingLassoSelect; } public final boolean equals(Object o) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/lasso_select/PendingLassoSelect;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #24	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/tools/lasso_select/PendingLassoSelect;
/*  24 */     //   0	8	1	o	Ljava/lang/Object; } public int width() { return this.width; } public int height() { return this.height; } public int depth() { return this.depth; } public boolean includeNonSolid() { return this.includeNonSolid; } public int mode() { return this.mode; }
/*     */   
/*     */   public void handle(float[] depth, Matrix4f projection) {
/*  27 */     class_746 class_746 = (class_310.method_1551()).field_1724;
/*  28 */     if (class_746 == null)
/*     */       return; 
/*  30 */     class_243 start = class_746.method_33571();
/*     */     
/*  32 */     PositionSet blockPositions = new PositionSet();
/*     */     
/*  34 */     float[] offsetDistances = new float[this.width * this.height];
/*  35 */     class_2338[] raycasts = new class_2338[this.width * this.height];
/*     */     
/*  37 */     Matrix4f inverseProjection = new Matrix4f((Matrix4fc)projection);
/*  38 */     inverseProjection.invert();
/*     */     
/*  40 */     class_1937 level = class_746.method_37908();
/*     */     
/*  42 */     MaskElement maskElement = MaskManager.getSelectionMask();
/*     */     
/*  44 */     MaskContext maskContext = new MaskContext(level);
/*  45 */     TriIntConsumer consumer = (x, y, z) -> {
/*     */         if (maskElement.test(maskContext.reset(), x, y, z))
/*     */           blockPositions.add(x, y, z); 
/*     */       };
/*  49 */     if (maskElement instanceof ConstantMaskElement) { ConstantMaskElement constantMaskElement = (ConstantMaskElement)maskElement;
/*  50 */       if (constantMaskElement.getConstant()) {
/*  51 */         Objects.requireNonNull(blockPositions); consumer = blockPositions::add;
/*     */       } else {
/*     */         return;
/*     */       }  }
/*     */ 
/*     */     
/*  57 */     for (int y = 0; y < this.height; y++) {
/*  58 */       boolean inside = false;
/*  59 */       int countUp = 0;
/*  60 */       int countDown = 0;
/*  61 */       for (int x = 0; x < this.width; x++) {
/*  62 */         byte value = this.data[x + y * this.width];
/*     */         
/*  64 */         if (value != -1) {
/*  65 */           countDown += value & 0xF;
/*  66 */           countUp += value >> 4 & 0xF;
/*     */           
/*  68 */           if (countUp > 0 && countDown > 0) {
/*  69 */             int min = Math.min(countUp, countDown);
/*  70 */             if ((min & 0x1) != 0) {
/*  71 */               inside = !inside;
/*     */             }
/*  73 */             countUp -= min;
/*  74 */             countDown -= min;
/*     */           } 
/*     */         } 
/*     */         
/*  78 */         if (inside || value != 0) {
/*  79 */           float normX = x / (this.width - 1) * 2.0F - 1.0F;
/*  80 */           float normY = y / (this.height - 1) * 2.0F - 1.0F;
/*     */           
/*  82 */           class_243 forwards = EditorUI.getForwardsVectorRaw(normX, normY);
/*  83 */           class_243 lookDirection = EditorUI.getMouseLookVectorFromForwards(forwards);
/*  84 */           if (lookDirection != null) {
/*     */             
/*  86 */             float pixelDepth = depth[x + (this.height - y - 1) * this.width];
/*     */             
/*  88 */             Vector4f depthForwards = new Vector4f(normX, normY, pixelDepth * 2.0F - 1.0F, 1.0F);
/*  89 */             depthForwards.mul((Matrix4fc)inverseProjection);
/*     */             
/*  91 */             float a = depthForwards.x / depthForwards.w;
/*  92 */             float b = depthForwards.y / depthForwards.w;
/*  93 */             float c = depthForwards.z / depthForwards.w;
/*     */             
/*  95 */             float depthDistance = (float)Math.sqrt((a * a + b * b + c * c));
/*     */             
/*  97 */             float depthFar = (class_310.method_1551()).field_1773.method_32796();
/*  98 */             if (depthDistance <= depthFar / 2.0F) {
/*     */ 
/*     */ 
/*     */               
/* 102 */               float offsetDistance = Math.max(0.0F, depthDistance - 3.0F);
/*     */               
/* 104 */               Vector3d raycastStart = new Vector3d(start.field_1352 + lookDirection.field_1352 * offsetDistance, start.field_1351 + lookDirection.field_1351 * offsetDistance, start.field_1350 + lookDirection.field_1350 * offsetDistance);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 110 */               RayCaster.RaycastResult raycastResult = RayCaster.raycast(level, raycastStart, new Vector3d(lookDirection.field_1352, lookDirection.field_1351, lookDirection.field_1350), false, 
/*     */                   
/* 112 */                   Tool.defaultIncludeFluids(), this.includeNonSolid);
/* 113 */               if (raycastResult != null) {
/*     */                 
/* 115 */                 class_2338 blockPos = raycastResult.blockPos();
/*     */                 
/* 117 */                 handleHit(class_746.method_37908(), lookDirection, raycastResult, consumer);
/*     */                 
/* 119 */                 offsetDistances[x + y * this.width] = offsetDistance;
/* 120 */                 raycasts[x + y * this.width] = blockPos;
/*     */                 
/* 122 */                 if (y > 0) {
/* 123 */                   float upOffsetDistance = offsetDistances[x + (y - 1) * this.width];
/*     */                   
/* 125 */                   float normYUp = (y - 1) / (this.height - 1) * 2.0F - 1.0F;
/* 126 */                   subdivide(class_746.method_37908(), consumer, start, blockPos, raycasts[x + (y - 1) * this.width], normX, normY, normX, normYUp, 
/*     */                       
/* 128 */                       Math.min(offsetDistance, upOffsetDistance));
/*     */                 } 
/* 130 */                 if (x > 0)
/* 131 */                 { float leftOffsetDistance = offsetDistances[x - 1 + y * this.width];
/*     */                   
/* 133 */                   float normXLeft = (x - 1) / (this.width - 1) * 2.0F - 1.0F;
/* 134 */                   subdivide(class_746.method_37908(), consumer, start, blockPos, raycasts[x - 1 + y * this.width], normX, normY, normXLeft, normY, 
/*     */                       
/* 136 */                       Math.min(offsetDistance, leftOffsetDistance)); } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 142 */     }  switch (this.mode) { default:
/* 143 */         throw new FaultyImplementationError();
/*     */       case 0:
/* 145 */         Selection.clearSelection();
/* 146 */         Selection.addSet(blockPositions); return;
/*     */       case 1:
/* 148 */         Selection.addSet(blockPositions); return;
/* 149 */       case 2: Selection.subtractSet(blockPositions); return;
/* 150 */       case 3: break; }  Selection.intersectSet(blockPositions);
/*     */   }
/*     */ 
/*     */   
/*     */   private void handleHit(class_1937 level, class_243 lookDirection, RayCaster.RaycastResult raycastResult, TriIntConsumer consumer) {
/* 155 */     if (this.depth == 1) {
/* 156 */       class_2338 pos = raycastResult.getBlockPos();
/* 157 */       consumer.accept(pos.method_10263(), pos.method_10264(), pos.method_10260());
/*     */     } else {
/* 159 */       double x, y, z; class_243 worldPos = raycastResult.worldPos();
/* 160 */       Vector3d from = new Vector3d(worldPos.field_1352 - lookDirection.field_1352, worldPos.field_1351 - lookDirection.field_1351, worldPos.field_1350 - lookDirection.field_1350);
/* 161 */       Vector3d to = new Vector3d(worldPos.field_1352 + lookDirection.field_1352, worldPos.field_1351 + lookDirection.field_1351, worldPos.field_1350 + lookDirection.field_1350);
/*     */       
/* 163 */       class_2338 blockPos = raycastResult.blockPos();
/* 164 */       Vector3d min = new Vector3d(blockPos.method_10263(), blockPos.method_10264(), blockPos.method_10260());
/* 165 */       Vector3d max = new Vector3d(blockPos.method_10263() + 1.0D, blockPos.method_10264() + 1.0D, blockPos.method_10260() + 1.0D);
/*     */ 
/*     */ 
/*     */       
/* 169 */       Vector2d result = new Vector2d();
/* 170 */       if (Intersectiond.intersectLineSegmentAab((Vector3dc)from, (Vector3dc)to, (Vector3dc)min, (Vector3dc)max, result) != -1) {
/* 171 */         x = from.x + result.x * (to.x - from.x);
/* 172 */         y = from.y + result.x * (to.y - from.y);
/* 173 */         z = from.z + result.x * (to.z - from.z);
/*     */       } else {
/* 175 */         x = worldPos.field_1352;
/* 176 */         y = worldPos.field_1351;
/* 177 */         z = worldPos.field_1350;
/*     */       } 
/*     */       
/* 180 */       if (this.depth > 0) {
/* 181 */         Vector3d fromVec = new Vector3d(x + lookDirection.field_1352 * 0.01D, y + lookDirection.field_1351 * 0.01D, z + lookDirection.field_1350 * 0.01D);
/*     */         
/* 183 */         Vector3d toVec = new Vector3d(x + lookDirection.field_1352 * this.depth, y + lookDirection.field_1351 * this.depth, z + lookDirection.field_1350 * this.depth);
/*     */         
/* 185 */         if (this.includeNonSolid) {
/* 186 */           Rasterization3D.dda(fromVec, toVec, consumer);
/*     */         } else {
/* 188 */           RayCaster.ddaSkip(fromVec, toVec, level, true, consumer);
/*     */         } 
/* 190 */       } else if (this.depth < 0) {
/* 191 */         Vector3d fromVec = new Vector3d(x - lookDirection.field_1352 * 0.01D, y - lookDirection.field_1351 * 0.01D, z - lookDirection.field_1350 * 0.01D);
/*     */         
/* 193 */         Vector3d toVec = new Vector3d(x + lookDirection.field_1352 * this.depth, y + lookDirection.field_1351 * this.depth, z + lookDirection.field_1350 * this.depth);
/*     */ 
/*     */         
/* 196 */         RayCaster.ddaSkip(fromVec, toVec, level, false, consumer);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void subdivide(class_1937 level, TriIntConsumer consumer, class_243 start, class_2338 aPos, class_2338 bPos, float aX, float aY, float bX, float bY, float offsetDistance) {
/* 203 */     if (aPos == null || bPos == null || aPos.equals(bPos)) {
/*     */       return;
/*     */     }
/* 206 */     if (aX == bX && aY == bY) {
/*     */       return;
/*     */     }
/*     */     
/* 210 */     float newX = (aX + bX) / 2.0F;
/* 211 */     float newY = (aY + bY) / 2.0F;
/*     */     
/* 213 */     if ((newX == aX && newY == aY) || (newX == bX && newY == bY)) {
/*     */       return;
/*     */     }
/*     */     
/* 217 */     class_243 forwards = EditorUI.getForwardsVectorRaw(newX, newY);
/* 218 */     class_243 lookDirection = EditorUI.getMouseLookVectorFromForwards(forwards);
/* 219 */     if (lookDirection == null)
/*     */       return; 
/* 221 */     Vector3d raycastStart = new Vector3d(start.field_1352 + lookDirection.field_1352 * offsetDistance, start.field_1351 + lookDirection.field_1351 * offsetDistance, start.field_1350 + lookDirection.field_1350 * offsetDistance);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 227 */     RayCaster.RaycastResult raycastResult = RayCaster.raycast(level, raycastStart, new Vector3d(lookDirection.field_1352, lookDirection.field_1351, lookDirection.field_1350), false, 
/*     */         
/* 229 */         Tool.defaultIncludeFluids(), this.includeNonSolid);
/* 230 */     if (raycastResult == null)
/*     */       return; 
/* 232 */     class_2338 blockPos = raycastResult.blockPos();
/* 233 */     handleHit(level, lookDirection, raycastResult, consumer);
/*     */     
/* 235 */     if (blockPos.equals(aPos) || blockPos.equals(bPos))
/*     */       return; 
/* 237 */     subdivide(level, consumer, start, aPos, blockPos, aX, aY, newX, newY, offsetDistance);
/* 238 */     subdivide(level, consumer, start, blockPos, bPos, newX, newY, bX, bY, offsetDistance);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\lasso_select\PendingLassoSelect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */