/*    */ package com.moulberry.axiom.core_rendering;
/*    */ 
/*    */ import net.minecraft.class_291;
/*    */ import net.minecraft.class_9799;
/*    */ import net.minecraft.class_9801;
/*    */ 
/*    */ public class AxiomDrawBuffer
/*    */   implements AutoCloseable {
/*    */   AxiomBufferUsage bufferUsage;
/*    */   class_291 vertexBuffer;
/*    */   
/*    */   public AxiomDrawBuffer(AxiomBufferUsage bufferUsage) {
/* 13 */     this.bufferUsage = bufferUsage;
/* 14 */     this.vertexBuffer = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void close() {
/* 19 */     if (this.vertexBuffer != null) {
/* 20 */       this.vertexBuffer.close();
/* 21 */       this.vertexBuffer = null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public void upload(class_9801 meshData) {
/* 26 */     if (this.vertexBuffer == null) {
/* 27 */       this.vertexBuffer = new class_291(this.bufferUsage.bufferUsage());
/*    */     }
/* 29 */     this.vertexBuffer.method_1353();
/* 30 */     this.vertexBuffer.method_1352(meshData);
/* 31 */     class_291.method_1354();
/*    */   }
/*    */ 
/*    */   
/*    */   public void setIndexBuffer(class_9799.class_9800 result) {
/* 36 */     if (this.vertexBuffer == null) {
/* 37 */       this.vertexBuffer = new class_291(this.bufferUsage.bufferUsage());
/*    */     }
/* 39 */     this.vertexBuffer.method_1353();
/* 40 */     this.vertexBuffer.method_60829(result);
/* 41 */     class_291.method_1354();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_291 getInnerVertexBuffer() {
/* 46 */     return this.vertexBuffer;
/*    */   }
/*    */   
/*    */   public void draw() {
/* 50 */     this.vertexBuffer.method_1353();
/* 51 */     this.vertexBuffer.method_35665();
/* 52 */     class_291.method_1354();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\core_rendering\AxiomDrawBuffer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */