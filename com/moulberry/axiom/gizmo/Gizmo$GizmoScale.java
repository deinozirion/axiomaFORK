/*    */ package com.moulberry.axiom.gizmo;
/*    */ 
/*    */ import net.minecraft.class_2350;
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
/*    */ public final class GizmoScale
/*    */   extends Record
/*    */ {
/*    */   private final class_2350.class_2351 axis;
/*    */   private final boolean scaleAll;
/*    */   private final float scale;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #82	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #82	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #82	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/gizmo/Gizmo$GizmoScale;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public GizmoScale(class_2350.class_2351 axis, boolean scaleAll, float scale) {
/* 82 */     this.axis = axis; this.scaleAll = scaleAll; this.scale = scale; } public class_2350.class_2351 axis() { return this.axis; } public boolean scaleAll() { return this.scaleAll; } public float scale() { return this.scale; }
/*    */    public float getScaleX() {
/* 84 */     return (this.scaleAll || this.axis == class_2350.class_2351.field_11048) ? this.scale : 1.0F;
/*    */   }
/*    */   public float getScaleY() {
/* 87 */     return (this.scaleAll || this.axis == class_2350.class_2351.field_11052) ? this.scale : 1.0F;
/*    */   }
/*    */   public float getScaleZ() {
/* 90 */     return (this.scaleAll || this.axis == class_2350.class_2351.field_11051) ? this.scale : 1.0F;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\gizmo\Gizmo$GizmoScale.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */