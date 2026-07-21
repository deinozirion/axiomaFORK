/*     */ package com.moulberry.axiom.annotations;
/*     */ 
/*     */ import com.moulberry.axiom.annotations.data.AnnotationData;
/*     */ import com.moulberry.axiom.render.annotations.Annotations;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_2540;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ 
/*     */ public interface AnnotationUpdateAction
/*     */ {
/*     */   void apply();
/*     */   
/*     */   void write(class_2540 paramclass_2540);
/*     */   
/*     */   static AnnotationUpdateAction read(class_2540 friendlyByteBuf) {
/*  18 */     byte type = friendlyByteBuf.readByte();
/*  19 */     if (type == 0) {
/*  20 */       UUID uuid = friendlyByteBuf.method_10790();
/*  21 */       AnnotationData annotationData = AnnotationData.read(friendlyByteBuf);
/*  22 */       if (annotationData == null) {
/*  23 */         return null;
/*     */       }
/*  25 */       return new CreateAnnotation(uuid, annotationData);
/*  26 */     }  if (type == 1)
/*  27 */       return new DeleteAnnotation(friendlyByteBuf.method_10790()); 
/*  28 */     if (type == 2) {
/*  29 */       return new MoveAnnotation(friendlyByteBuf.method_10790(), new Vector3f(friendlyByteBuf
/*  30 */             .readFloat(), friendlyByteBuf
/*  31 */             .readFloat(), friendlyByteBuf
/*  32 */             .readFloat()));
/*     */     }
/*  34 */     if (type == 3)
/*  35 */       return new ClearAllAnnotations(); 
/*  36 */     if (type == 4) {
/*  37 */       return new RotateAnnotation(friendlyByteBuf.method_10790(), new Quaternionf(friendlyByteBuf
/*  38 */             .readFloat(), friendlyByteBuf
/*  39 */             .readFloat(), friendlyByteBuf
/*  40 */             .readFloat(), friendlyByteBuf
/*  41 */             .readFloat()));
/*     */     }
/*     */     
/*  44 */     return null;
/*     */   }
/*     */   public static final class CreateAnnotation extends Record implements AnnotationUpdateAction { private final UUID uuid; private final AnnotationData annotationData;
/*     */     
/*  48 */     public CreateAnnotation(UUID uuid, AnnotationData annotationData) { this.uuid = uuid; this.annotationData = annotationData; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$CreateAnnotation;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #48	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  48 */       //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$CreateAnnotation; } public UUID uuid() { return this.uuid; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$CreateAnnotation;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #48	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$CreateAnnotation; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$CreateAnnotation;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #48	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$CreateAnnotation;
/*  48 */       //   0	8	1	o	Ljava/lang/Object; } public AnnotationData annotationData() { return this.annotationData; }
/*     */     
/*     */     public void apply() {
/*  51 */       Annotations.add(this.uuid, this.annotationData);
/*     */     }
/*     */ 
/*     */     
/*     */     public void write(class_2540 friendlyByteBuf) {
/*  56 */       friendlyByteBuf.method_52997(0);
/*  57 */       friendlyByteBuf.method_10797(this.uuid);
/*  58 */       this.annotationData.write(friendlyByteBuf);
/*     */     } }
/*     */   public static final class DeleteAnnotation extends Record implements AnnotationUpdateAction { private final UUID uuid;
/*     */     
/*  62 */     public DeleteAnnotation(UUID uuid) { this.uuid = uuid; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$DeleteAnnotation;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #62	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$DeleteAnnotation; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$DeleteAnnotation;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #62	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$DeleteAnnotation; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$DeleteAnnotation;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #62	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$DeleteAnnotation;
/*  62 */       //   0	8	1	o	Ljava/lang/Object; } public UUID uuid() { return this.uuid; }
/*     */     
/*     */     public void apply() {
/*  65 */       Annotations.remove(this.uuid);
/*     */     }
/*     */ 
/*     */     
/*     */     public void write(class_2540 friendlyByteBuf) {
/*  70 */       friendlyByteBuf.method_52997(1);
/*  71 */       friendlyByteBuf.method_10797(this.uuid);
/*     */     } }
/*     */   public static final class MoveAnnotation extends Record implements AnnotationUpdateAction { private final UUID uuid; private final Vector3f to;
/*     */     
/*  75 */     public MoveAnnotation(UUID uuid, Vector3f to) { this.uuid = uuid; this.to = to; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$MoveAnnotation;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #75	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$MoveAnnotation; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$MoveAnnotation;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #75	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$MoveAnnotation; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$MoveAnnotation;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #75	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$MoveAnnotation;
/*  75 */       //   0	8	1	o	Ljava/lang/Object; } public UUID uuid() { return this.uuid; } public Vector3f to() { return this.to; }
/*     */     
/*     */     public void apply() {
/*  78 */       Annotations.move(this.uuid, this.to);
/*     */     }
/*     */     
/*     */     public void write(class_2540 friendlyByteBuf)
/*     */     {
/*  83 */       friendlyByteBuf.method_52997(2);
/*  84 */       friendlyByteBuf.method_10797(this.uuid);
/*  85 */       friendlyByteBuf.method_52941(this.to.x);
/*  86 */       friendlyByteBuf.method_52941(this.to.y);
/*  87 */       friendlyByteBuf.method_52941(this.to.z); } } public static final class ClearAllAnnotations extends Record implements AnnotationUpdateAction { public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$ClearAllAnnotations;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #91	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$ClearAllAnnotations;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$ClearAllAnnotations;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #91	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$ClearAllAnnotations;
/*     */     } public final boolean equals(Object o) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$ClearAllAnnotations;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #91	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$ClearAllAnnotations;
/*     */       //   0	8	1	o	Ljava/lang/Object;
/*     */     } public void apply() {
/*  94 */       Annotations.clear();
/*     */     }
/*     */ 
/*     */     
/*     */     public void write(class_2540 friendlyByteBuf) {
/*  99 */       friendlyByteBuf.method_52997(3);
/*     */     } }
/*     */   public static final class RotateAnnotation extends Record implements AnnotationUpdateAction { private final UUID uuid;
/*     */     private final Quaternionf to;
/*     */     
/* 104 */     public RotateAnnotation(UUID uuid, Quaternionf to) { this.uuid = uuid; this.to = to; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$RotateAnnotation;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #104	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$RotateAnnotation; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$RotateAnnotation;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #104	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$RotateAnnotation; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$RotateAnnotation;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #104	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$RotateAnnotation;
/* 104 */       //   0	8	1	o	Ljava/lang/Object; } public UUID uuid() { return this.uuid; } public Quaternionf to() { return this.to; }
/*     */     
/*     */     public void apply() {
/* 107 */       Annotations.rotate(this.uuid, this.to);
/*     */     }
/*     */ 
/*     */     
/*     */     public void write(class_2540 friendlyByteBuf) {
/* 112 */       friendlyByteBuf.method_52997(4);
/* 113 */       friendlyByteBuf.method_10797(this.uuid);
/* 114 */       friendlyByteBuf.method_52941(this.to.x);
/* 115 */       friendlyByteBuf.method_52941(this.to.y);
/* 116 */       friendlyByteBuf.method_52941(this.to.z);
/* 117 */       friendlyByteBuf.method_52941(this.to.w);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\annotations\AnnotationUpdateAction.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */