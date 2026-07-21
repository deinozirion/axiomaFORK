/*    */ package com.moulberry.axiom.annotations;
/*    */ 
/*    */ import com.moulberry.axiom.annotations.data.AnnotationData;
/*    */ import com.moulberry.axiom.render.annotations.Annotations;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.class_2540;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class CreateAnnotation
/*    */   extends Record
/*    */   implements AnnotationUpdateAction
/*    */ {
/*    */   private final UUID uuid;
/*    */   private final AnnotationData annotationData;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$CreateAnnotation;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #48	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$CreateAnnotation;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$CreateAnnotation;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #48	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$CreateAnnotation;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$CreateAnnotation;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #48	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$CreateAnnotation;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public CreateAnnotation(UUID uuid, AnnotationData annotationData) {
/* 48 */     this.uuid = uuid; this.annotationData = annotationData; } public UUID uuid() { return this.uuid; } public AnnotationData annotationData() { return this.annotationData; }
/*    */   
/*    */   public void apply() {
/* 51 */     Annotations.add(this.uuid, this.annotationData);
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 56 */     friendlyByteBuf.method_52997(0);
/* 57 */     friendlyByteBuf.method_10797(this.uuid);
/* 58 */     this.annotationData.write(friendlyByteBuf);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\annotations\AnnotationUpdateAction$CreateAnnotation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */