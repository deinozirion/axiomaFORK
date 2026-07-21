/*    */ package com.moulberry.axiom.tools.annotation;public final class AnnotationByteOffset extends Record { private final int dx; private final int dy;
/*    */   private final int dz;
/*    */   private final class_2350.class_2351 axis;
/*    */   
/*  5 */   public AnnotationByteOffset(int dx, int dy, int dz, class_2350.class_2351 axis) { this.dx = dx; this.dy = dy; this.dz = dz; this.axis = axis; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/annotation/AnnotationByteOffset;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #5	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*  5 */     //   0	7	0	this	Lcom/moulberry/axiom/tools/annotation/AnnotationByteOffset; } public int dx() { return this.dx; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/annotation/AnnotationByteOffset;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #5	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/tools/annotation/AnnotationByteOffset; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/annotation/AnnotationByteOffset;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #5	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/tools/annotation/AnnotationByteOffset;
/*  5 */     //   0	8	1	o	Ljava/lang/Object; } public int dy() { return this.dy; } public int dz() { return this.dz; } public class_2350.class_2351 axis() { return this.axis; }
/*    */ 
/*    */   
/*    */   public static int offsetToId(int dx, int dy, int dz, class_2350.class_2351 axis) {
/*  9 */     if (Math.abs(dx) > 4 || Math.abs(dy) > 4 || Math.abs(dz) > 4) {
/* 10 */       return -1;
/*    */     }
/*    */     
/* 13 */     if (dx == 0 && axis == class_2350.class_2351.field_11048)
/* 14 */       return dy + 4 + (dz + 4) * 9; 
/* 15 */     if (dy == 0 && axis == class_2350.class_2351.field_11052)
/* 16 */       return dx + 4 + (dz + 4) * 9 + 81; 
/* 17 */     if (dz == 0 && axis == class_2350.class_2351.field_11051) {
/* 18 */       return dx + 4 + (dy + 4) * 9 + 162;
/*    */     }
/* 20 */     return -1;
/*    */   }
/*    */ 
/*    */   
/*    */   public static AnnotationByteOffset idToOffset(int id) {
/* 25 */     return offsetLookup[id & 0xFF];
/*    */   }
/*    */   
/* 28 */   private static final AnnotationByteOffset[] offsetLookup = new AnnotationByteOffset[243];
/*    */   static {
/* 30 */     for (class_2350.class_2351 axis : class_2350.class_2351.values()) {
/* 31 */       for (int x = -4; x <= 4; x++) {
/* 32 */         for (int y = -4; y <= 4; y++) {
/* 33 */           for (int z = -4; z <= 4; z++) {
/* 34 */             int offsetId = offsetToId(x, y, z, axis);
/* 35 */             if (offsetId >= 0)
/* 36 */               offsetLookup[offsetId] = new AnnotationByteOffset(x, y, z, axis); 
/*    */           } 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   } }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\annotation\AnnotationByteOffset.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */