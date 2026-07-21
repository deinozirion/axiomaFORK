/*    */ package com.moulberry.axiom.render;
/*    */ 
/*    */ import com.moulberry.axiom.core_rendering.AxiomDrawBuffer;
/*    */ import com.moulberry.axiom.hooks.BufferBuilderExt;
/*    */ import net.minecraft.class_287;
/*    */ import net.minecraft.class_8251;
/*    */ import net.minecraft.class_9799;
/*    */ import net.minecraft.class_9801;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class MeshDataHelper
/*    */ {
/*    */   public static void discard(@Nullable class_9801 meshData) {
/* 14 */     if (meshData != null)
/* 15 */       meshData.close(); 
/*    */   }
/*    */   public static final class MeshDataAndSortState extends Record { private final class_9801 meshData; private final SortStateWrapper sortStateWrapper;
/*    */     
/* 19 */     public MeshDataAndSortState(class_9801 meshData, SortStateWrapper sortStateWrapper) { this.meshData = meshData; this.sortStateWrapper = sortStateWrapper; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/render/MeshDataHelper$MeshDataAndSortState;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #19	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/* 19 */       //   0	7	0	this	Lcom/moulberry/axiom/render/MeshDataHelper$MeshDataAndSortState; } public class_9801 meshData() { return this.meshData; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/render/MeshDataHelper$MeshDataAndSortState;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #19	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/* 19 */       //   0	7	0	this	Lcom/moulberry/axiom/render/MeshDataHelper$MeshDataAndSortState; } public SortStateWrapper sortStateWrapper() { return this.sortStateWrapper; } public final boolean equals(Object o) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/render/MeshDataHelper$MeshDataAndSortState;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #19	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lcom/moulberry/axiom/render/MeshDataHelper$MeshDataAndSortState;
/*    */       //   0	8	1	o	Ljava/lang/Object; } }
/*    */    @Nullable
/*    */   public static MeshDataAndSortState buildAndSort(class_287 bufferBuilder, class_8251 vertexSorting) {
/* 22 */     class_9801 meshData = bufferBuilder.method_60794();
/* 23 */     if (meshData == null) {
/* 24 */       return null;
/*    */     }
/* 26 */     class_9801.class_9802 sortState = meshData.method_60819(((BufferBuilderExt)bufferBuilder).axiom$getByteBufferBuilder(), vertexSorting);
/* 27 */     return new MeshDataAndSortState(meshData, new SortStateWrapper(sortState));
/*    */   }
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
/*    */   public static SortStateWrapper resort(class_287 bufferBuilder, SortStateWrapper sortState, AxiomDrawBuffer drawBuffer, class_8251 vertexSorting) {
/* 41 */     if (sortState == null) {
/* 42 */       return null;
/*    */     }
/*    */ 
/*    */     
/* 46 */     class_9799.class_9800 result = sortState.inner().method_60824(((BufferBuilderExt)bufferBuilder).axiom$getByteBufferBuilder(), vertexSorting);
/* 47 */     if (result != null) {
/* 48 */       drawBuffer.setIndexBuffer(result);
/*    */     }
/* 50 */     return sortState;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\MeshDataHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */