/*    */ package com.moulberry.axiom.annotations.data;
/*    */ 
/*    */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*    */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2540;
/*    */ import org.joml.Quaternionf;
/*    */ 
/*    */ public final class LinesOutlineAnnotationData extends Record implements OutlineAnnotationData {
/*    */   private final long[] positions;
/*    */   private final int colour;
/*    */   
/* 13 */   public long[] positions() { return this.positions; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/data/LinesOutlineAnnotationData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #13	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/data/LinesOutlineAnnotationData; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/data/LinesOutlineAnnotationData;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #13	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/data/LinesOutlineAnnotationData; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/data/LinesOutlineAnnotationData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #13	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/annotations/data/LinesOutlineAnnotationData;
/* 13 */     //   0	8	1	o	Ljava/lang/Object; } public int colour() { return this.colour; }
/*    */   
/*    */   public LinesOutlineAnnotationData(long[] positions, int colour) {
/* 16 */     colour = 0xFF000000 | colour;
/*    */     this.positions = positions;
/*    */     this.colour = colour;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setPosition(Vector3f position) {}
/*    */ 
/*    */   
/*    */   public void setRotation(Quaternionf rotation) {}
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 29 */     friendlyByteBuf.method_52997(4);
/* 30 */     friendlyByteBuf.method_10804(this.positions.length);
/* 31 */     for (long position : this.positions) {
/* 32 */       friendlyByteBuf.method_52974(position);
/*    */     }
/* 34 */     friendlyByteBuf.method_53002(this.colour);
/*    */   }
/*    */   
/*    */   public static LinesOutlineAnnotationData read(class_2540 friendlyByteBuf) {
/* 38 */     int positionCount = friendlyByteBuf.method_10816();
/* 39 */     long[] positions = new long[positionCount];
/* 40 */     for (int i = 0; i < positionCount; i++) {
/* 41 */       positions[i] = friendlyByteBuf.readLong();
/*    */     }
/* 43 */     int colour = friendlyByteBuf.readInt();
/* 44 */     return new LinesOutlineAnnotationData(positions, colour);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getColour() {
/* 49 */     return this.colour;
/*    */   }
/*    */   
/*    */   public void iteratePositions(TriIntConsumer consumer) {
/* 53 */     class_2338.class_2339 from = new class_2338.class_2339();
/* 54 */     class_2338.class_2339 to = null;
/*    */     
/* 56 */     for (long pos : this.positions) {
/* 57 */       int x = class_2338.method_10061(pos);
/* 58 */       int y = class_2338.method_10071(pos);
/* 59 */       int z = class_2338.method_10083(pos);
/*    */       
/* 61 */       if (to == null) {
/* 62 */         to = new class_2338.class_2339(x, y, z);
/* 63 */         consumer.accept(x, y, z);
/*    */       } else {
/* 65 */         from.method_10101((class_2382)to);
/* 66 */         to.method_10103(x, y, z);
/*    */         
/* 68 */         Rasterization3D.ddaSkipFrom((class_2338)from, (class_2338)to, consumer);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\annotations\data\LinesOutlineAnnotationData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */