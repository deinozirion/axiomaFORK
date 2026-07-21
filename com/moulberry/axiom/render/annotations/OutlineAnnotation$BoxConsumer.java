/*     */ package com.moulberry.axiom.render.annotations;
/*     */ 
/*     */ import net.minecraft.class_259;
/*     */ import net.minecraft.class_287;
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
/*     */ class BoxConsumer
/*     */   implements class_259.class_260
/*     */ {
/*     */   public class_287 bufferBuilder;
/*     */   public int x;
/*     */   public int y;
/*     */   public int z;
/*     */   public int offsetX;
/*     */   public int offsetY;
/*     */   public int offsetZ;
/* 195 */   public int allowedDirections = 0;
/*     */ 
/*     */   
/*     */   public void consume(double x1, double y1, double z1, double x2, double y2, double z2) {
/* 199 */     if (x1 != 0.0D) this.allowedDirections |= OutlineAnnotation.DIRECTION_MINUS_X; 
/* 200 */     if (x2 != 1.0D) this.allowedDirections |= OutlineAnnotation.DIRECTION_PLUS_X; 
/* 201 */     if (y1 != 0.0D) this.allowedDirections |= OutlineAnnotation.DIRECTION_MINUS_Y; 
/* 202 */     if (y2 != 1.0D) this.allowedDirections |= OutlineAnnotation.DIRECTION_PLUS_Y; 
/* 203 */     if (z1 != 0.0D) this.allowedDirections |= OutlineAnnotation.DIRECTION_MINUS_Z; 
/* 204 */     if (z2 != 1.0D) this.allowedDirections |= OutlineAnnotation.DIRECTION_PLUS_Z;
/*     */     
/* 206 */     int x = this.x + this.offsetX;
/* 207 */     int y = this.y + this.offsetY;
/* 208 */     int z = this.z + this.offsetZ;
/* 209 */     OutlineAnnotation.buildBox(this.bufferBuilder, this.allowedDirections, x + (float)x1, y + (float)y1, z + (float)z1, x + (float)x2, y + (float)y2, z + (float)z2);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\annotations\OutlineAnnotation$BoxConsumer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */