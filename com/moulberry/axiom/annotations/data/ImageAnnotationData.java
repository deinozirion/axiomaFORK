/*    */ package com.moulberry.axiom.annotations.data;public final class ImageAnnotationData extends Record implements AnnotationData { private final String imageUrl; private final Vector3f position;
/*    */   private final Quaternionf rotation;
/*    */   private final class_2350 direction;
/*    */   private final float fallbackYaw;
/*    */   private final float width;
/*    */   private final float opacity;
/*    */   private final int billboardMode;
/*    */   
/*  9 */   public ImageAnnotationData(String imageUrl, Vector3f position, Quaternionf rotation, class_2350 direction, float fallbackYaw, float width, float opacity, int billboardMode) { this.imageUrl = imageUrl; this.position = position; this.rotation = rotation; this.direction = direction; this.fallbackYaw = fallbackYaw; this.width = width; this.opacity = opacity; this.billboardMode = billboardMode; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/data/ImageAnnotationData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #9	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*  9 */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/data/ImageAnnotationData; } public String imageUrl() { return this.imageUrl; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/data/ImageAnnotationData;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #9	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/data/ImageAnnotationData; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/data/ImageAnnotationData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #9	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/annotations/data/ImageAnnotationData;
/*  9 */     //   0	8	1	o	Ljava/lang/Object; } public Vector3f position() { return this.position; } public Quaternionf rotation() { return this.rotation; } public class_2350 direction() { return this.direction; } public float fallbackYaw() { return this.fallbackYaw; } public float width() { return this.width; } public float opacity() { return this.opacity; } public int billboardMode() { return this.billboardMode; }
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
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 23 */     friendlyByteBuf.method_52997(2);
/* 24 */     friendlyByteBuf.method_10814(this.imageUrl);
/* 25 */     friendlyByteBuf.method_52941(this.position.x);
/* 26 */     friendlyByteBuf.method_52941(this.position.y);
/* 27 */     friendlyByteBuf.method_52941(this.position.z);
/* 28 */     friendlyByteBuf.method_52941(this.rotation.x);
/* 29 */     friendlyByteBuf.method_52941(this.rotation.y);
/* 30 */     friendlyByteBuf.method_52941(this.rotation.z);
/* 31 */     friendlyByteBuf.method_52941(this.rotation.w);
/* 32 */     friendlyByteBuf.method_52997(this.direction.method_10146());
/* 33 */     friendlyByteBuf.method_52941(this.fallbackYaw);
/* 34 */     friendlyByteBuf.method_52941(this.width);
/* 35 */     friendlyByteBuf.method_52941(this.opacity);
/* 36 */     friendlyByteBuf.method_52997(this.billboardMode);
/*    */   }
/*    */   
/*    */   public static ImageAnnotationData read(class_2540 friendlyByteBuf) {
/* 40 */     String imageUrl = friendlyByteBuf.method_19772();
/* 41 */     float x = friendlyByteBuf.readFloat();
/* 42 */     float y = friendlyByteBuf.readFloat();
/* 43 */     float z = friendlyByteBuf.readFloat();
/* 44 */     float rotX = friendlyByteBuf.readFloat();
/* 45 */     float rotY = friendlyByteBuf.readFloat();
/* 46 */     float rotZ = friendlyByteBuf.readFloat();
/* 47 */     float rotW = friendlyByteBuf.readFloat();
/* 48 */     class_2350 direction = class_2350.method_10143(friendlyByteBuf.readByte());
/* 49 */     float fallbackYaw = friendlyByteBuf.readFloat();
/* 50 */     float width = friendlyByteBuf.readFloat();
/* 51 */     float opacity = friendlyByteBuf.readFloat();
/* 52 */     int billboardMode = friendlyByteBuf.readByte();
/* 53 */     return new ImageAnnotationData(imageUrl, new Vector3f(x, y, z), new Quaternionf(rotX, rotY, rotZ, rotW), direction, fallbackYaw, width, opacity, billboardMode);
/*    */   } }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\annotations\data\ImageAnnotationData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */