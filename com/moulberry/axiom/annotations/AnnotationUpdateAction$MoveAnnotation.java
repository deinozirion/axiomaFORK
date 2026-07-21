/*    */ package com.moulberry.axiom.annotations;
/*    */ 
/*    */ import com.moulberry.axiom.render.annotations.Annotations;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.class_2540;
/*    */ import org.joml.Vector3f;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class MoveAnnotation
/*    */   extends Record
/*    */   implements AnnotationUpdateAction
/*    */ {
/*    */   private final UUID uuid;
/*    */   private final Vector3f to;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$MoveAnnotation;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #75	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$MoveAnnotation;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$MoveAnnotation;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #75	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$MoveAnnotation;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$MoveAnnotation;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #75	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/annotations/AnnotationUpdateAction$MoveAnnotation;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public MoveAnnotation(UUID uuid, Vector3f to) {
/* 75 */     this.uuid = uuid; this.to = to; } public UUID uuid() { return this.uuid; } public Vector3f to() { return this.to; }
/*    */   
/*    */   public void apply() {
/* 78 */     Annotations.move(this.uuid, this.to);
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 83 */     friendlyByteBuf.method_52997(2);
/* 84 */     friendlyByteBuf.method_10797(this.uuid);
/* 85 */     friendlyByteBuf.method_52941(this.to.x);
/* 86 */     friendlyByteBuf.method_52941(this.to.y);
/* 87 */     friendlyByteBuf.method_52941(this.to.z);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\annotations\AnnotationUpdateAction$MoveAnnotation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */