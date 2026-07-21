/*   */ package com.moulberry.axiom.utils;public final class Box extends Record { private final class_2338 pos1;
/*   */   @Nullable
/*   */   private final class_2338 pos2;
/*   */   
/*   */   @Nullable
/* 6 */   public class_2338 pos2() { return this.pos2; } public class_2338 pos1() { return this.pos1; } public final boolean equals(Object o) { // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/utils/Box;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Line number table:
/*   */     //   Java source line number -> byte code offset
/*   */     //   #6	-> 0
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lcom/moulberry/axiom/utils/Box;
/* 6 */     //   0	8	1	o	Ljava/lang/Object; } public Box(class_2338 pos1, @Nullable class_2338 pos2) { this.pos1 = pos1; this.pos2 = pos2; }
/*   */   public final int hashCode() { // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/utils/Box;)I
/*   */     //   6: ireturn
/*   */     // Line number table:
/*   */     //   Java source line number -> byte code offset
/*   */     //   #6	-> 0
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lcom/moulberry/axiom/utils/Box; }
/*   */   public final String toString() { // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/utils/Box;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Line number table:
/*   */     //   Java source line number -> byte code offset
/*   */     //   #6	-> 0
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lcom/moulberry/axiom/utils/Box; } public Box(int x1, int y1, int z1, int x2, int y2, int z2) {
/* 9 */     this(new class_2338(x1, y1, z1), new class_2338(x2, y2, z2));
/*   */   } }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\Box.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */