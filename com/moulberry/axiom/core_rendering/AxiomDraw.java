/*   */ package com.moulberry.axiom.core_rendering;public final class AxiomDraw extends Record { private final AxiomDrawBuffer drawBuffer;
/*   */   @Nullable
/*   */   private final Matrix4f modelViewMatrix;
/*   */   @Nullable
/*   */   private final Vector3f modelOffset;
/*   */   
/* 7 */   public AxiomDraw(AxiomDrawBuffer drawBuffer, @Nullable Matrix4f modelViewMatrix, @Nullable Vector3f modelOffset) { this.drawBuffer = drawBuffer; this.modelViewMatrix = modelViewMatrix; this.modelOffset = modelOffset; } public final String toString() { // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/core_rendering/AxiomDraw;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Line number table:
/*   */     //   Java source line number -> byte code offset
/*   */     //   #7	-> 0
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/* 7 */     //   0	7	0	this	Lcom/moulberry/axiom/core_rendering/AxiomDraw; } public AxiomDrawBuffer drawBuffer() { return this.drawBuffer; } public final int hashCode() { // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/core_rendering/AxiomDraw;)I
/*   */     //   6: ireturn
/*   */     // Line number table:
/*   */     //   Java source line number -> byte code offset
/*   */     //   #7	-> 0
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lcom/moulberry/axiom/core_rendering/AxiomDraw; } public final boolean equals(Object o) { // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/core_rendering/AxiomDraw;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Line number table:
/*   */     //   Java source line number -> byte code offset
/*   */     //   #7	-> 0
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lcom/moulberry/axiom/core_rendering/AxiomDraw;
/* 7 */     //   0	8	1	o	Ljava/lang/Object; } @Nullable public Matrix4f modelViewMatrix() { return this.modelViewMatrix; } @Nullable public Vector3f modelOffset() { return this.modelOffset; }
/*   */    }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\core_rendering\AxiomDraw.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */