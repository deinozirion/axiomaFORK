/*     */ package com.moulberry.axiom.render;
/*     */ 
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_289;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_9799;
/*     */ import net.minecraft.class_9801;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public interface VertexConsumerProvider {
/*     */   class_287 begin(class_293.class_5596 paramclass_5596, class_293 paramclass_293);
/*     */   
/*     */   @Nullable
/*     */   class_9801 build();
/*     */   
/*     */   static VertexConsumerProvider owned(int capacity) {
/*  17 */     return new OwnedVertexConsumerProvider(capacity);
/*     */   } void close(); void clear();
/*     */   static VertexConsumerProvider shared() {
/*  20 */     return new SharedVertexConsumerProvider();
/*     */   }
/*     */ 
/*     */   
/*     */   public static class OwnedVertexConsumerProvider
/*     */     implements VertexConsumerProvider
/*     */   {
/*     */     private final class_9799 byteBufferBuilder;
/*     */     
/*     */     private class_287 bufferBuilder;
/*     */     
/*     */     public OwnedVertexConsumerProvider(int capacity) {
/*  32 */       this.byteBufferBuilder = new class_9799(capacity);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public class_287 begin(class_293.class_5596 mode, class_293 vertexFormat) {
/*  41 */       this.bufferBuilder = new class_287(this.byteBufferBuilder, mode, vertexFormat);
/*     */ 
/*     */ 
/*     */       
/*  45 */       return this.bufferBuilder;
/*     */     }
/*     */ 
/*     */     
/*     */     public class_9801 build() {
/*  50 */       return this.bufferBuilder.method_60794();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void close() {
/*  56 */       this.byteBufferBuilder.close();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  63 */       this.bufferBuilder = null;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void clear() {
/*  69 */       this.byteBufferBuilder.method_60811();
/*  70 */       this.bufferBuilder = null;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class SharedVertexConsumerProvider
/*     */     implements VertexConsumerProvider
/*     */   {
/*     */     private class_287 bufferBuilder;
/*     */ 
/*     */     
/*     */     public class_287 begin(class_293.class_5596 mode, class_293 vertexFormat) {
/*  83 */       this.bufferBuilder = class_289.method_1348().method_60827(mode, vertexFormat);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  88 */       return this.bufferBuilder;
/*     */     }
/*     */ 
/*     */     
/*     */     public class_9801 build() {
/*  93 */       return this.bufferBuilder.method_60794();
/*     */     }
/*     */ 
/*     */     
/*     */     public void close() {
/*  98 */       clear();
/*  99 */       this.bufferBuilder = null;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void clear() {
/* 105 */       class_289.method_1348().method_60828();
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\VertexConsumerProvider.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */