/*    */ package com.moulberry.axiom.annotations.data;
/*    */ 
/*    */ public final class BoxOutlineAnnotationData extends Record implements OutlineAnnotationData {
/*    */   private final int fromX;
/*    */   private final int fromY;
/*    */   private final int fromZ;
/*    */   private final int toX;
/*    */   private final int toY;
/*    */   
/* 10 */   public int fromX() { return this.fromX; } private final int toZ; private final int colour; public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/data/BoxOutlineAnnotationData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/data/BoxOutlineAnnotationData; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/data/BoxOutlineAnnotationData;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/data/BoxOutlineAnnotationData; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/data/BoxOutlineAnnotationData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/annotations/data/BoxOutlineAnnotationData;
/* 10 */     //   0	8	1	o	Ljava/lang/Object; } public int fromY() { return this.fromY; } public int fromZ() { return this.fromZ; } public int toX() { return this.toX; } public int toY() { return this.toY; } public int toZ() { return this.toZ; } public int colour() { return this.colour; }
/*    */   
/*    */   public BoxOutlineAnnotationData(int fromX, int fromY, int fromZ, int toX, int toY, int toZ, int colour) {
/* 13 */     colour = 0xFF000000 | colour;
/*    */     this.fromX = fromX;
/*    */     this.fromY = fromY;
/*    */     this.fromZ = fromZ;
/*    */     this.toX = toX;
/*    */     this.toY = toY;
/*    */     this.toZ = toZ;
/*    */     this.colour = colour;
/*    */   }
/*    */   public void setPosition(Vector3f position) {}
/*    */   public void setRotation(Quaternionf rotation) {}
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 26 */     friendlyByteBuf.method_52997(5);
/* 27 */     friendlyByteBuf.method_10804(this.fromX);
/* 28 */     friendlyByteBuf.method_10804(this.fromY);
/* 29 */     friendlyByteBuf.method_10804(this.fromZ);
/* 30 */     friendlyByteBuf.method_10804(this.toX);
/* 31 */     friendlyByteBuf.method_10804(this.toY);
/* 32 */     friendlyByteBuf.method_10804(this.toZ);
/* 33 */     friendlyByteBuf.method_53002(this.colour);
/*    */   }
/*    */   
/*    */   public static BoxOutlineAnnotationData read(class_2540 friendlyByteBuf) {
/* 37 */     int fromX = friendlyByteBuf.method_10816();
/* 38 */     int fromY = friendlyByteBuf.method_10816();
/* 39 */     int fromZ = friendlyByteBuf.method_10816();
/* 40 */     int toX = friendlyByteBuf.method_10816();
/* 41 */     int toY = friendlyByteBuf.method_10816();
/* 42 */     int toZ = friendlyByteBuf.method_10816();
/* 43 */     int colour = friendlyByteBuf.readInt();
/* 44 */     return new BoxOutlineAnnotationData(fromX, fromY, fromZ, toX, toY, toZ, colour);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getColour() {
/* 49 */     return this.colour;
/*    */   }
/*    */   
/*    */   public void iteratePositions(TriIntConsumer consumer) {
/* 53 */     for (int x = this.fromX; x <= this.toX; x++) {
/* 54 */       for (int y = this.fromY; y <= this.toY; y++) {
/* 55 */         for (int z = this.fromZ; z <= this.toZ; z++)
/* 56 */           consumer.accept(x, y, z); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\annotations\data\BoxOutlineAnnotationData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */