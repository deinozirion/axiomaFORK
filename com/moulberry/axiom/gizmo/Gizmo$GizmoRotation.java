/*    */ package com.moulberry.axiom.gizmo;
/*    */ 
/*    */ import net.minecraft.class_2350;
/*    */ import org.joml.Quaternionf;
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
/*    */ public final class GizmoRotation
/*    */   extends Record
/*    */ {
/*    */   private final class_2350.class_2351 axis;
/*    */   private final float radians;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #70	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #70	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #70	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/gizmo/Gizmo$GizmoRotation;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public GizmoRotation(class_2350.class_2351 axis, float radians) {
/* 70 */     this.axis = axis; this.radians = radians; } public class_2350.class_2351 axis() { return this.axis; } public float radians() { return this.radians; }
/*    */    public Quaternionf toQuaternion() {
/* 72 */     switch (Gizmo.null.$SwitchMap$net$minecraft$core$Direction$Axis[this.axis.ordinal()]) { default: throw new IncompatibleClassChangeError();case 1: case 2: case 3: break; }  return (
/*    */ 
/*    */       
/* 75 */       new Quaternionf()).rotateZ(this.radians);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\gizmo\Gizmo$GizmoRotation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */