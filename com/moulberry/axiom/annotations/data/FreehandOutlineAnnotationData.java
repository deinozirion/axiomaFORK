/*    */ package com.moulberry.axiom.annotations.data;
/*    */ 
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2540;
/*    */ 
/*    */ public final class FreehandOutlineAnnotationData extends Record implements OutlineAnnotationData {
/*    */   private final class_2338 start;
/*    */   private final byte[] offsets;
/*    */   private final int offsetCount;
/*    */   
/* 11 */   public class_2338 start() { return this.start; } private final int colour; public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/data/FreehandOutlineAnnotationData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/data/FreehandOutlineAnnotationData; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/data/FreehandOutlineAnnotationData;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/data/FreehandOutlineAnnotationData; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/data/FreehandOutlineAnnotationData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/annotations/data/FreehandOutlineAnnotationData;
/* 11 */     //   0	8	1	o	Ljava/lang/Object; } public byte[] offsets() { return this.offsets; } public int offsetCount() { return this.offsetCount; } public int colour() { return this.colour; }
/*    */   
/*    */   public FreehandOutlineAnnotationData(class_2338 start, byte[] offsets, int offsetCount, int colour) {
/* 14 */     colour = 0xFF000000 | colour;
/*    */     this.start = start;
/*    */     this.offsets = offsets;
/*    */     this.offsetCount = offsetCount;
/*    */     this.colour = colour;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setPosition(Vector3f position) {}
/*    */   
/*    */   public void setRotation(Quaternionf rotation) {}
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 27 */     friendlyByteBuf.method_52997(3);
/* 28 */     friendlyByteBuf.method_10804(this.start.method_10263());
/* 29 */     friendlyByteBuf.method_10804(this.start.method_10264());
/* 30 */     friendlyByteBuf.method_10804(this.start.method_10260());
/* 31 */     friendlyByteBuf.method_10804(this.offsetCount);
/* 32 */     friendlyByteBuf.method_53002(this.colour);
/* 33 */     friendlyByteBuf.method_10813(this.offsets);
/*    */   }
/*    */   
/*    */   public static FreehandOutlineAnnotationData read(class_2540 friendlyByteBuf) {
/* 37 */     int x = friendlyByteBuf.method_10816();
/* 38 */     int y = friendlyByteBuf.method_10816();
/* 39 */     int z = friendlyByteBuf.method_10816();
/* 40 */     int offsetCount = friendlyByteBuf.method_10816();
/* 41 */     int colour = friendlyByteBuf.readInt();
/* 42 */     byte[] offsets = friendlyByteBuf.method_10795();
/* 43 */     return new FreehandOutlineAnnotationData(new class_2338(x, y, z), offsets, offsetCount, colour);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getColour() {
/* 48 */     return this.colour;
/*    */   }
/*    */   
/*    */   public void iteratePositions(TriIntConsumer consumer) {
/* 52 */     class_2338.class_2339 position = new class_2338.class_2339(this.start.method_10263(), this.start.method_10264(), this.start.method_10260());
/* 53 */     PositionSet visited = new PositionSet();
/*    */     
/* 55 */     if (visited.add(position.method_10263(), position.method_10264(), position.method_10260())) {
/* 56 */       consumer.accept(position.method_10263(), position.method_10264(), position.method_10260());
/*    */     }
/*    */     
/* 59 */     for (int i = 0; i < this.offsetCount; i += 3) {
/* 60 */       int offset = this.offsets[i / 3] & 0xFF;
/*    */       
/* 62 */       position.method_10098(class_2350.method_10143(offset % 6));
/*    */       
/* 64 */       if (visited.add(position.method_10263(), position.method_10264(), position.method_10260())) {
/* 65 */         consumer.accept(position.method_10263(), position.method_10264(), position.method_10260());
/*    */       }
/*    */       
/* 68 */       if (i + 1 < this.offsetCount) {
/* 69 */         position.method_10098(class_2350.method_10143(offset / 6 % 6));
/*    */         
/* 71 */         if (visited.add(position.method_10263(), position.method_10264(), position.method_10260())) {
/* 72 */           consumer.accept(position.method_10263(), position.method_10264(), position.method_10260());
/*    */         }
/*    */       } 
/* 75 */       if (i + 2 < this.offsetCount) {
/* 76 */         position.method_10098(class_2350.method_10143(offset / 36 % 6));
/*    */         
/* 78 */         if (visited.add(position.method_10263(), position.method_10264(), position.method_10260()))
/* 79 */           consumer.accept(position.method_10263(), position.method_10264(), position.method_10260()); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\annotations\data\FreehandOutlineAnnotationData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */