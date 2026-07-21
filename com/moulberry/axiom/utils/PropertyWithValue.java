/*   */ package com.moulberry.axiom.utils;
/*   */ public final class PropertyWithValue<T extends Comparable<T>> extends Record { private final class_2769<T> property;
/*   */   private final T value;
/*   */   
/* 5 */   public PropertyWithValue(class_2769<T> property, T value) { this.property = property; this.value = value; } public final String toString() { // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/utils/PropertyWithValue;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Line number table:
/*   */     //   Java source line number -> byte code offset
/*   */     //   #5	-> 0
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lcom/moulberry/axiom/utils/PropertyWithValue;
/*   */     // Local variable type table:
/*   */     //   start	length	slot	name	signature
/* 5 */     //   0	7	0	this	Lcom/moulberry/axiom/utils/PropertyWithValue<TT;>; } public class_2769<T> property() { return this.property; } public final int hashCode() { // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/utils/PropertyWithValue;)I
/*   */     //   6: ireturn
/*   */     // Line number table:
/*   */     //   Java source line number -> byte code offset
/*   */     //   #5	-> 0
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lcom/moulberry/axiom/utils/PropertyWithValue;
/*   */     // Local variable type table:
/*   */     //   start	length	slot	name	signature
/*   */     //   0	7	0	this	Lcom/moulberry/axiom/utils/PropertyWithValue<TT;>; } public final boolean equals(Object o) { // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/utils/PropertyWithValue;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Line number table:
/*   */     //   Java source line number -> byte code offset
/*   */     //   #5	-> 0
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lcom/moulberry/axiom/utils/PropertyWithValue;
/*   */     //   0	8	1	o	Ljava/lang/Object;
/*   */     // Local variable type table:
/*   */     //   start	length	slot	name	signature
/* 5 */     //   0	8	0	this	Lcom/moulberry/axiom/utils/PropertyWithValue<TT;>; } public T value() { return this.value; }
/*   */   
/*   */   public static <T extends Comparable<T>> PropertyWithValue<T> create(class_2769<T> property, Object value) {
/* 8 */     return new PropertyWithValue<>(property, (T)value);
/*   */   } }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\PropertyWithValue.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */