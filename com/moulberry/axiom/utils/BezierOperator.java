/*    */ package com.moulberry.axiom.utils;
/*    */ public final class BezierOperator extends Record implements DoubleUnaryOperator { private final long constant;
/*    */   private final int index;
/*    */   private final int count;
/*    */   
/*  6 */   public BezierOperator(long constant, int index, int count) { this.constant = constant; this.index = index; this.count = count; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/utils/BezierOperator;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #6	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*  6 */     //   0	7	0	this	Lcom/moulberry/axiom/utils/BezierOperator; } public long constant() { return this.constant; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/utils/BezierOperator;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #6	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/utils/BezierOperator; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/utils/BezierOperator;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #6	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/utils/BezierOperator;
/*  6 */     //   0	8	1	o	Ljava/lang/Object; } public int index() { return this.index; } public int count() { return this.count; }
/*    */    public static BigInteger factorial(int number) {
/*  8 */     BigInteger result = BigInteger.ONE;
/*  9 */     for (int factor = 2; factor <= number; factor++) {
/* 10 */       result = result.multiply(BigInteger.valueOf(factor));
/*    */     }
/* 12 */     return result;
/*    */   }
/*    */   
/*    */   private static long calculateConstant(int index, int count) {
/* 16 */     BigInteger a = factorial(count - 1);
/* 17 */     BigInteger b = factorial(index);
/* 18 */     BigInteger c = factorial(count - 1 - index);
/*    */     
/* 20 */     return a.divide(b.multiply(c)).longValueExact();
/*    */   }
/*    */   
/*    */   public BezierOperator(int index, int count) {
/* 24 */     this(calculateConstant(index, count), index, count);
/*    */   }
/*    */ 
/*    */   
/*    */   public double applyAsDouble(double operand) {
/* 29 */     return this.constant * Math.pow(1.0D - operand, (this.count - 1 - this.index)) * Math.pow(operand, this.index);
/*    */   } }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\BezierOperator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */