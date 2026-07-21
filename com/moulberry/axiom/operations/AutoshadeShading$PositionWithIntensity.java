/*    */ package com.moulberry.axiom.operations;
/*    */ 
/*    */ public final class PositionWithIntensity
/*    */   extends Record {
/*    */   private final float x;
/*    */   private final float y;
/*    */   private final float z;
/*    */   
/*    */   public PositionWithIntensity(float x, float y, float z, float intensity) {
/* 10 */     this.x = x; this.y = y; this.z = z; this.intensity = intensity; } private final float intensity; public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/operations/AutoshadeShading$PositionWithIntensity;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/operations/AutoshadeShading$PositionWithIntensity; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/operations/AutoshadeShading$PositionWithIntensity;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/operations/AutoshadeShading$PositionWithIntensity; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/operations/AutoshadeShading$PositionWithIntensity;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/operations/AutoshadeShading$PositionWithIntensity;
/* 10 */     //   0	8	1	o	Ljava/lang/Object; } public float x() { return this.x; } public float y() { return this.y; } public float z() { return this.z; } public float intensity() { return this.intensity; }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\AutoshadeShading$PositionWithIntensity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */