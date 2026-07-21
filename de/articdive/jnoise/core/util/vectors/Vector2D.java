/*    */ package de.articdive.jnoise.core.util.vectors;
/*    */ 
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ public final class Vector2D extends Record implements Vector {
/*    */   private final double x;
/*    */   private final double y;
/*    */   
/*    */   public Vector2D(double x, double y) {
/* 10 */     this.x = x; this.y = y; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lde/articdive/jnoise/core/util/vectors/Vector2D;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lde/articdive/jnoise/core/util/vectors/Vector2D; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lde/articdive/jnoise/core/util/vectors/Vector2D;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lde/articdive/jnoise/core/util/vectors/Vector2D; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lde/articdive/jnoise/core/util/vectors/Vector2D;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lde/articdive/jnoise/core/util/vectors/Vector2D;
/* 10 */     //   0	8	1	o	Ljava/lang/Object; } public double x() { return this.x; } public double y() { return this.y; }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public double dot(@NotNull Vector2D vector2D) {
/* 19 */     return this.x * vector2D.x + this.y * vector2D.y;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\cor\\util\vectors\Vector2D.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */