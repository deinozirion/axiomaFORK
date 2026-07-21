/*    */ package com.moulberry.axiom.tools.stamp;public final class StampBlueprintConfig extends Record { private final boolean[] automaticOffset;
/*    */   private final int[] offset;
/*    */   private final float[] chance;
/*    */   
/*  5 */   public StampBlueprintConfig(boolean[] automaticOffset, int[] offset, float[] chance) { this.automaticOffset = automaticOffset; this.offset = offset; this.chance = chance; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/stamp/StampBlueprintConfig;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #5	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*  5 */     //   0	7	0	this	Lcom/moulberry/axiom/tools/stamp/StampBlueprintConfig; } public boolean[] automaticOffset() { return this.automaticOffset; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/stamp/StampBlueprintConfig;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #5	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/tools/stamp/StampBlueprintConfig; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/stamp/StampBlueprintConfig;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #5	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/tools/stamp/StampBlueprintConfig;
/*  5 */     //   0	8	1	o	Ljava/lang/Object; } public int[] offset() { return this.offset; } public float[] chance() { return this.chance; }
/*    */   
/*    */   public StampBlueprintConfig copy() {
/*  8 */     return new StampBlueprintConfig(
/*  9 */         Arrays.copyOf(this.automaticOffset, this.automaticOffset.length), 
/* 10 */         Arrays.copyOf(this.offset, this.offset.length), 
/* 11 */         Arrays.copyOf(this.chance, this.chance.length));
/*    */   } }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\stamp\StampBlueprintConfig.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */