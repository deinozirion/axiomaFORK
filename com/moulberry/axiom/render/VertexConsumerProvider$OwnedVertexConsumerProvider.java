/*    */ package com.moulberry.axiom.render;
/*    */ 
/*    */ import net.minecraft.class_287;
/*    */ import net.minecraft.class_293;
/*    */ import net.minecraft.class_9799;
/*    */ import net.minecraft.class_9801;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OwnedVertexConsumerProvider
/*    */   implements VertexConsumerProvider
/*    */ {
/*    */   private final class_9799 byteBufferBuilder;
/*    */   private class_287 bufferBuilder;
/*    */   
/*    */   public OwnedVertexConsumerProvider(int capacity) {
/* 32 */     this.byteBufferBuilder = new class_9799(capacity);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public class_287 begin(class_293.class_5596 mode, class_293 vertexFormat) {
/* 41 */     this.bufferBuilder = new class_287(this.byteBufferBuilder, mode, vertexFormat);
/*    */ 
/*    */ 
/*    */     
/* 45 */     return this.bufferBuilder;
/*    */   }
/*    */ 
/*    */   
/*    */   public class_9801 build() {
/* 50 */     return this.bufferBuilder.method_60794();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void close() {
/* 56 */     this.byteBufferBuilder.close();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 63 */     this.bufferBuilder = null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void clear() {
/* 69 */     this.byteBufferBuilder.method_60811();
/* 70 */     this.bufferBuilder = null;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\VertexConsumerProvider$OwnedVertexConsumerProvider.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */