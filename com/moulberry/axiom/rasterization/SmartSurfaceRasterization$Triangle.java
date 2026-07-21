/*    */ package com.moulberry.axiom.rasterization;
/*    */ final class Triangle extends Record {
/*    */   private final int v1;
/*    */   private final int v2;
/*    */   private final int v3;
/*    */   private final double heuristic;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/rasterization/SmartSurfaceRasterization$Triangle;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #20	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/rasterization/SmartSurfaceRasterization$Triangle;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/rasterization/SmartSurfaceRasterization$Triangle;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #20	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/rasterization/SmartSurfaceRasterization$Triangle;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/rasterization/SmartSurfaceRasterization$Triangle;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #20	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/rasterization/SmartSurfaceRasterization$Triangle;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/* 20 */   Triangle(int v1, int v2, int v3, double heuristic) { this.v1 = v1; this.v2 = v2; this.v3 = v3; this.heuristic = heuristic; } public int v1() { return this.v1; } public int v2() { return this.v2; } public int v3() { return this.v3; } public double heuristic() { return this.heuristic; }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\SmartSurfaceRasterization$Triangle.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */