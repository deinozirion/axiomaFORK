/*     */ package com.moulberry.axiom.render;
/*     */ 
/*     */ import net.minecraft.class_6367;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class RenderSlot
/*     */ {
/*     */   private RenderSlot previous;
/*     */   private RenderSlot next;
/*     */   private final BlockRenderCache.SizedBlock key;
/*     */   private final class_6367 textureId;
/*     */   private long lastRequestedTick;
/*     */   
/*     */   public RenderSlot(BlockRenderCache.SizedBlock key, class_6367 textureId, long lastRequestedTick) {
/*  85 */     this.key = key;
/*  86 */     this.textureId = textureId;
/*  87 */     this.lastRequestedTick = lastRequestedTick;
/*     */   }
/*     */   
/*     */   private void unlink() {
/*  91 */     if (this == BlockRenderCache.head && this == BlockRenderCache.tail) {
/*  92 */       BlockRenderCache.head = null;
/*  93 */       BlockRenderCache.tail = null;
/*  94 */     } else if (this == BlockRenderCache.head) {
/*  95 */       this.next.previous = null;
/*  96 */       BlockRenderCache.head = this.next;
/*  97 */     } else if (this == BlockRenderCache.tail) {
/*  98 */       this.previous.next = null;
/*  99 */       BlockRenderCache.tail = this.previous;
/*     */     } else {
/* 101 */       this.next.previous = this.previous;
/* 102 */       this.previous.next = this.next;
/*     */     } 
/*     */     
/* 105 */     this.previous = null;
/* 106 */     this.next = null;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\BlockRenderCache$RenderSlot.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */