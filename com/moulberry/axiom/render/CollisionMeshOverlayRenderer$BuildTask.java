/*    */ package com.moulberry.axiom.render;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2841;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class BuildTask
/*    */   extends Record
/*    */ {
/*    */   private final List<class_2841<class_2680>> sections;
/*    */   private final int chunkX;
/*    */   private final int chunkZ;
/*    */   private final int minY;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/render/CollisionMeshOverlayRenderer$BuildTask;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #50	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/render/CollisionMeshOverlayRenderer$BuildTask;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/render/CollisionMeshOverlayRenderer$BuildTask;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #50	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/render/CollisionMeshOverlayRenderer$BuildTask;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/render/CollisionMeshOverlayRenderer$BuildTask;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #50	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/render/CollisionMeshOverlayRenderer$BuildTask;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   private BuildTask(List<class_2841<class_2680>> sections, int chunkX, int chunkZ, int minY) {
/* 50 */     this.sections = sections; this.chunkX = chunkX; this.chunkZ = chunkZ; this.minY = minY; } public List<class_2841<class_2680>> sections() { return this.sections; } public int chunkX() { return this.chunkX; } public int chunkZ() { return this.chunkZ; } public int minY() { return this.minY; }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\CollisionMeshOverlayRenderer$BuildTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */