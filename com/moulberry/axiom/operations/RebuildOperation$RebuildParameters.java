/*     */ package com.moulberry.axiom.operations;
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
/*     */ 
/*     */ 
/*     */ public final class RebuildParameters
/*     */   extends Record
/*     */ {
/*     */   private final float startDelay;
/*     */   private final float maxDelay;
/*     */   private final float airDelay;
/*     */   private final float sameBlockDelay;
/*     */   private final float differentBlockDelay;
/*     */   private final float randomExtraDelay;
/*     */   private final float horizontalDelayMultiplier;
/*     */   private final float verticalDelayMultiplier;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/operations/RebuildOperation$RebuildParameters;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #101	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/operations/RebuildOperation$RebuildParameters;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/operations/RebuildOperation$RebuildParameters;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #101	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/operations/RebuildOperation$RebuildParameters;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/operations/RebuildOperation$RebuildParameters;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #101	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/operations/RebuildOperation$RebuildParameters;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public RebuildParameters(float startDelay, float maxDelay, float airDelay, float sameBlockDelay, float differentBlockDelay, float randomExtraDelay, float horizontalDelayMultiplier, float verticalDelayMultiplier) {
/* 101 */     this.startDelay = startDelay; this.maxDelay = maxDelay; this.airDelay = airDelay; this.sameBlockDelay = sameBlockDelay; this.differentBlockDelay = differentBlockDelay; this.randomExtraDelay = randomExtraDelay; this.horizontalDelayMultiplier = horizontalDelayMultiplier; this.verticalDelayMultiplier = verticalDelayMultiplier; } public float startDelay() { return this.startDelay; } public float maxDelay() { return this.maxDelay; } public float airDelay() { return this.airDelay; } public float sameBlockDelay() { return this.sameBlockDelay; } public float differentBlockDelay() { return this.differentBlockDelay; } public float randomExtraDelay() { return this.randomExtraDelay; } public float horizontalDelayMultiplier() { return this.horizontalDelayMultiplier; } public float verticalDelayMultiplier() { return this.verticalDelayMultiplier; }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\RebuildOperation$RebuildParameters.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */