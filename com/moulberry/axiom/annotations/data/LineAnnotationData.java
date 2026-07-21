/*    */ package com.moulberry.axiom.annotations.data;
/*    */ 
/*    */ public final class LineAnnotationData extends Record implements AnnotationData {
/*    */   private final class_2382 startQuantized;
/*    */   private final byte[] offsets;
/*    */   private final float lineWidth;
/*    */   
/*  8 */   public class_2382 startQuantized() { return this.startQuantized; } private final int colour; public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/data/LineAnnotationData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #8	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/data/LineAnnotationData; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/data/LineAnnotationData;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #8	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/data/LineAnnotationData; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/data/LineAnnotationData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #8	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/annotations/data/LineAnnotationData;
/*  8 */     //   0	8	1	o	Ljava/lang/Object; } public byte[] offsets() { return this.offsets; } public float lineWidth() { return this.lineWidth; } public int colour() { return this.colour; }
/*    */   
/*    */   public LineAnnotationData(class_2382 startQuantized, byte[] offsets, float lineWidth, int colour) {
/* 11 */     colour = 0xFF000000 | colour;
/*    */     this.startQuantized = startQuantized;
/*    */     this.offsets = offsets;
/*    */     this.lineWidth = lineWidth;
/*    */     this.colour = colour;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setPosition(Vector3f position) {}
/*    */   
/*    */   public void setRotation(Quaternionf rotation) {}
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 24 */     friendlyByteBuf.method_52997(0);
/* 25 */     friendlyByteBuf.method_10804(this.startQuantized.method_10263());
/* 26 */     friendlyByteBuf.method_10804(this.startQuantized.method_10264());
/* 27 */     friendlyByteBuf.method_10804(this.startQuantized.method_10260());
/* 28 */     friendlyByteBuf.method_52941(this.lineWidth);
/* 29 */     friendlyByteBuf.method_53002(this.colour);
/* 30 */     friendlyByteBuf.method_10813(this.offsets);
/*    */   }
/*    */   
/*    */   public static LineAnnotationData read(class_2540 friendlyByteBuf) {
/* 34 */     int x = friendlyByteBuf.method_10816();
/* 35 */     int y = friendlyByteBuf.method_10816();
/* 36 */     int z = friendlyByteBuf.method_10816();
/* 37 */     float lineWidth = friendlyByteBuf.readFloat();
/* 38 */     int colour = friendlyByteBuf.readInt();
/* 39 */     byte[] offsets = friendlyByteBuf.method_10795();
/* 40 */     return new LineAnnotationData(new class_2382(x, y, z), offsets, lineWidth, colour);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\annotations\data\LineAnnotationData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */