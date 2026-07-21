/*    */ package com.moulberry.axiom.annotations.data;public final class TextAnnotationData extends Record implements AnnotationData { private final String text; private final Vector3f position; private final Quaternionf rotation; private final class_2350 direction;
/*    */   private final float fallbackYaw;
/*    */   private final float scale;
/*    */   private final int billboardMode;
/*    */   private final int colour;
/*    */   private final boolean shadow;
/*    */   
/*  8 */   public TextAnnotationData(String text, Vector3f position, Quaternionf rotation, class_2350 direction, float fallbackYaw, float scale, int billboardMode, int colour, boolean shadow) { this.text = text; this.position = position; this.rotation = rotation; this.direction = direction; this.fallbackYaw = fallbackYaw; this.scale = scale; this.billboardMode = billboardMode; this.colour = colour; this.shadow = shadow; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/data/TextAnnotationData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #8	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*  8 */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/data/TextAnnotationData; } public String text() { return this.text; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/data/TextAnnotationData;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #8	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/data/TextAnnotationData; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/data/TextAnnotationData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #8	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/annotations/data/TextAnnotationData;
/*  8 */     //   0	8	1	o	Ljava/lang/Object; } public Vector3f position() { return this.position; } public Quaternionf rotation() { return this.rotation; } public class_2350 direction() { return this.direction; } public float fallbackYaw() { return this.fallbackYaw; } public float scale() { return this.scale; } public int billboardMode() { return this.billboardMode; } public int colour() { return this.colour; } public boolean shadow() { return this.shadow; }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setPosition(Vector3f position) {
/* 13 */     this.position.set((Vector3fc)position);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setRotation(Quaternionf rotation) {
/* 18 */     this.rotation.set((Quaternionfc)rotation);
/*    */   }
/*    */   
/*    */   public TextAnnotationData withText(String text) {
/* 22 */     return new TextAnnotationData(text, new Vector3f((Vector3fc)this.position), new Quaternionf((Quaternionfc)this.rotation), this.direction, this.fallbackYaw, this.scale, this.billboardMode, this.colour, this.shadow);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 28 */     friendlyByteBuf.method_52997(1);
/* 29 */     friendlyByteBuf.method_10814(this.text);
/* 30 */     friendlyByteBuf.method_52941(this.position.x);
/* 31 */     friendlyByteBuf.method_52941(this.position.y);
/* 32 */     friendlyByteBuf.method_52941(this.position.z);
/* 33 */     friendlyByteBuf.method_52941(this.rotation.x);
/* 34 */     friendlyByteBuf.method_52941(this.rotation.y);
/* 35 */     friendlyByteBuf.method_52941(this.rotation.z);
/* 36 */     friendlyByteBuf.method_52941(this.rotation.w);
/* 37 */     friendlyByteBuf.method_52997(this.direction.method_10146());
/* 38 */     friendlyByteBuf.method_52941(this.fallbackYaw);
/* 39 */     friendlyByteBuf.method_52941(this.scale);
/* 40 */     friendlyByteBuf.method_52997(this.billboardMode);
/* 41 */     friendlyByteBuf.method_53002(this.colour);
/* 42 */     friendlyByteBuf.method_52964(this.shadow);
/*    */   }
/*    */   
/*    */   public static TextAnnotationData read(class_2540 friendlyByteBuf) {
/* 46 */     String text = friendlyByteBuf.method_19772();
/* 47 */     float x = friendlyByteBuf.readFloat();
/* 48 */     float y = friendlyByteBuf.readFloat();
/* 49 */     float z = friendlyByteBuf.readFloat();
/* 50 */     float rotX = friendlyByteBuf.readFloat();
/* 51 */     float rotY = friendlyByteBuf.readFloat();
/* 52 */     float rotZ = friendlyByteBuf.readFloat();
/* 53 */     float rotW = friendlyByteBuf.readFloat();
/* 54 */     class_2350 direction = class_2350.method_10143(friendlyByteBuf.readByte());
/* 55 */     float fallbackYaw = friendlyByteBuf.readFloat();
/* 56 */     float scale = friendlyByteBuf.readFloat();
/* 57 */     int billboardMode = friendlyByteBuf.readByte();
/* 58 */     int colour = friendlyByteBuf.readInt();
/* 59 */     boolean shadow = friendlyByteBuf.readBoolean();
/* 60 */     return new TextAnnotationData(text, new Vector3f(x, y, z), new Quaternionf(rotX, rotY, rotZ, rotW), direction, fallbackYaw, scale, billboardMode, colour, shadow);
/*    */   } }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\annotations\data\TextAnnotationData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */