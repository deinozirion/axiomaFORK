/*     */ package com.moulberry.axiom.tools.path;
/*     */ 
/*     */ import com.moulberry.axiom.collections.Position2FloatMap;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.noise.WhiteNoise;
/*     */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_2680;
/*     */ import org.joml.Vector3d;
/*     */ import org.joml.Vector3dc;
/*     */ import org.joml.Vector4d;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Spike
/*     */   implements PathRasterizer
/*     */ {
/*     */   private final FloatUnaryOperator[] easings;
/*     */   private final float startRadius;
/*     */   private final float endRadius;
/*     */   private final class_2680[] blocks;
/*     */   private final WhiteNoise whiteNoise;
/*     */   private final Position2FloatMap closestMap;
/* 354 */   private final List<Vector4d> positions = new ArrayList<>();
/* 355 */   private Vector4d lastPosition = new Vector4d();
/*     */   
/*     */   public Spike(FloatUnaryOperator[] easings, float startRadius, float endRadius, class_2680[] blocks, WhiteNoise whiteNoise, Position2FloatMap closestMap) {
/* 358 */     this.easings = easings;
/* 359 */     this.startRadius = startRadius;
/* 360 */     this.endRadius = endRadius;
/* 361 */     this.blocks = blocks;
/* 362 */     this.whiteNoise = whiteNoise;
/* 363 */     this.closestMap = closestMap;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 369 */     this.positions.add(new Vector4d(from.x, from.y, from.z, (index + minPartial)));
/* 370 */     this.lastPosition.set(to.x, to.y, to.z, (index + minPartial + partialLength));
/*     */   }
/*     */ 
/*     */   
/*     */   public void finish(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext) {
/* 375 */     this.positions.add(this.lastPosition);
/* 376 */     this.lastPosition = null;
/*     */     
/* 378 */     Vector3d from = new Vector3d();
/* 379 */     Vector3d to = new Vector3d();
/*     */     
/* 381 */     double totalDistance = 0.0D;
/* 382 */     Vector4d last = null;
/* 383 */     for (Vector4d position : this.positions) {
/* 384 */       if (last == null) {
/* 385 */         last = position;
/*     */         
/*     */         continue;
/*     */       } 
/* 389 */       from.set(last.x, last.y, last.z);
/* 390 */       to.set(position.x, position.y, position.z);
/*     */       
/* 392 */       totalDistance += from.distance((Vector3dc)to);
/* 393 */       last = position;
/*     */     } 
/*     */     
/* 396 */     double currentDistance = 0.0D;
/*     */     
/* 398 */     last = null;
/* 399 */     for (Iterator<Vector4d> iterator = this.positions.iterator(); iterator.hasNext(); ) { Vector4d position = iterator.next();
/* 400 */       if (last == null) {
/* 401 */         last = position;
/*     */         
/*     */         continue;
/*     */       } 
/* 405 */       from.set(last.x, last.y, last.z);
/* 406 */       to.set(position.x, position.y, position.z);
/*     */       
/* 408 */       if (from.equals(to)) {
/* 409 */         last = position;
/*     */         
/*     */         continue;
/*     */       } 
/* 413 */       int index = (int)Math.floor(last.w);
/* 414 */       double minPartial = last.w - index;
/* 415 */       double partialLength = last.w - position.w;
/*     */       
/* 417 */       float fromRadius = this.startRadius + (this.endRadius - this.startRadius) * (float)(currentDistance / totalDistance);
/* 418 */       currentDistance += from.distance((Vector3dc)to);
/* 419 */       float toRadius = this.startRadius + (this.endRadius - this.startRadius) * (float)(currentDistance / totalDistance);
/*     */       
/* 421 */       Rasterization3D.ddaPartial(from, to, (x, y, z, f) -> {
/*     */             float partial = (float)(minPartial + partialLength * f);
/*     */             
/*     */             partial = this.easings[index].apply(partial);
/*     */             
/*     */             class_2680 fromState = this.blocks[index];
/*     */             
/*     */             class_2680 toState = this.blocks[index + 1];
/*     */             
/*     */             float realRadius = fromRadius + (toRadius - fromRadius) * f;
/*     */             
/*     */             float realRadiusSquared = realRadius * realRadius + realRadius;
/*     */             
/*     */             int bigRadius = (int)realRadius + 1;
/*     */             
/*     */             int bigRadiusSquared = bigRadius * bigRadius + bigRadius;
/*     */             
/*     */             double targetX = from.x * (1.0F - f) + to.x * f;
/*     */             
/*     */             double targetY = from.y * (1.0F - f) + to.y * f;
/*     */             double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */             for (int xo = -bigRadius; xo <= bigRadius; xo++) {
/*     */               for (int yo = -bigRadius; yo <= bigRadius; yo++) {
/*     */                 for (int zo = -bigRadius; zo <= bigRadius; zo++) {
/*     */                   if (xo == 0 && yo == 0 && zo == 0) {
/*     */                     if (destinationMask.test(maskContext.reset(), x, y, z)) {
/*     */                       if (this.whiteNoise.evaluate(x, y, z) > partial) {
/*     */                         chunkedBlockRegion.addBlockWithoutDirty(x, y, z, fromState);
/*     */                       } else {
/*     */                         chunkedBlockRegion.addBlockWithoutDirty(x, y, z, toState);
/*     */                       } 
/*     */                     }
/*     */                   } else if (xo * xo + yo * yo + zo * zo <= bigRadiusSquared) {
/*     */                     double dx = ((x + xo) + 0.5F) - targetX;
/*     */                     double dy = ((y + yo) + 0.5F) - targetY;
/*     */                     double dz = ((z + zo) + 0.5F) - targetZ;
/*     */                     double realDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */                     if (realDistanceSq <= realRadiusSquared && destinationMask.test(maskContext.reset(), x + xo, y + yo, z + zo) && this.closestMap.min(x + xo, y + yo, z + zo, (float)realDistanceSq)) {
/*     */                       if (this.whiteNoise.evaluate((x + xo), (y + yo), (z + zo)) > partial) {
/*     */                         chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, fromState);
/*     */                       } else {
/*     */                         chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, toState);
/*     */                       } 
/*     */                     }
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           });
/* 470 */       last = position; }
/*     */   
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\path\PathRasterizer$Spike.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */