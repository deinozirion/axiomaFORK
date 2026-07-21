/*     */ package com.moulberry.axiom.render;
/*     */ 
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_289;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_9801;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SharedVertexConsumerProvider
/*     */   implements VertexConsumerProvider
/*     */ {
/*     */   private class_287 bufferBuilder;
/*     */   
/*     */   public class_287 begin(class_293.class_5596 mode, class_293 vertexFormat) {
/*  83 */     this.bufferBuilder = class_289.method_1348().method_60827(mode, vertexFormat);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     return this.bufferBuilder;
/*     */   }
/*     */ 
/*     */   
/*     */   public class_9801 build() {
/*  93 */     return this.bufferBuilder.method_60794();
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/*  98 */     clear();
/*  99 */     this.bufferBuilder = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 105 */     class_289.method_1348().method_60828();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\VertexConsumerProvider$SharedVertexConsumerProvider.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */