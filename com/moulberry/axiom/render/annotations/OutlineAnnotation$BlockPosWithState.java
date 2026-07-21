/*     */ package com.moulberry.axiom.render.annotations;
/*     */ 
/*     */ import com.moulberry.axiom.VersionUtils;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_259;
/*     */ import net.minecraft.class_265;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_638;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class BlockPosWithState
/*     */   extends Record
/*     */ {
/*     */   private final int x;
/*     */   private final int y;
/*     */   private final int z;
/*     */   private final class_2680 blockState;
/*     */   private final class_265 shape;
/*     */   private final boolean isEmptyVoxelShape;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/render/annotations/OutlineAnnotation$BlockPosWithState;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #270	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/render/annotations/OutlineAnnotation$BlockPosWithState;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/render/annotations/OutlineAnnotation$BlockPosWithState;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #270	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/render/annotations/OutlineAnnotation$BlockPosWithState;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/render/annotations/OutlineAnnotation$BlockPosWithState;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #270	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/render/annotations/OutlineAnnotation$BlockPosWithState;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   private BlockPosWithState(int x, int y, int z, class_2680 blockState, class_265 shape, boolean isEmptyVoxelShape) {
/* 270 */     this.x = x; this.y = y; this.z = z; this.blockState = blockState; this.shape = shape; this.isEmptyVoxelShape = isEmptyVoxelShape; } public int x() { return this.x; } public int y() { return this.y; } public int z() { return this.z; } public class_2680 blockState() { return this.blockState; } public class_265 shape() { return this.shape; } public boolean isEmptyVoxelShape() { return this.isEmptyVoxelShape; }
/*     */   
/*     */   private void renderBlockFace(class_638 level, class_2338.class_2339 position, class_2338.class_2339 neighborPosition, OutlineAnnotation.BoxConsumer boxConsumer, class_2350 lastDirection, class_2350 nextDirection) {
/* 273 */     if (this.isEmptyVoxelShape) {
/* 274 */       boxConsumer.allowedDirections = 63;
/*     */       
/* 276 */       if (lastDirection != null) {
/* 277 */         boxConsumer.allowedDirections &= 1 << lastDirection.method_10146() ^ 0xFFFFFFFF;
/*     */       }
/* 279 */       if (nextDirection != null) {
/* 280 */         boxConsumer.allowedDirections &= 1 << nextDirection.method_10146() ^ 0xFFFFFFFF;
/*     */       }
/*     */       
/* 283 */       boxConsumer.x = this.x;
/* 284 */       boxConsumer.y = this.y;
/* 285 */       boxConsumer.z = this.z;
/* 286 */       class_259.method_1077().method_1089(boxConsumer);
/*     */     } else {
/* 288 */       boxConsumer.allowedDirections = 0;
/*     */       
/* 290 */       position.method_10103(this.x, this.y, this.z);
/* 291 */       for (class_2350 direction : OutlineAnnotation.DIRECTIONS) {
/* 292 */         neighborPosition.method_25505((class_2382)position, direction);
/*     */         
/* 294 */         if (direction != lastDirection && direction != nextDirection)
/*     */         {
/*     */ 
/*     */           
/* 298 */           if (VersionUtils.shouldRenderFace(this.blockState, (class_1922)level, (class_2338)position, direction, (class_2338)neighborPosition)) {
/* 299 */             boxConsumer.allowedDirections |= 1 << direction.method_10146();
/*     */           }
/*     */         }
/*     */       } 
/* 303 */       if (boxConsumer.allowedDirections != 0) {
/* 304 */         boxConsumer.x = this.x;
/* 305 */         boxConsumer.y = this.y;
/* 306 */         boxConsumer.z = this.z;
/* 307 */         this.shape.method_1089(boxConsumer);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\annotations\OutlineAnnotation$BlockPosWithState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */