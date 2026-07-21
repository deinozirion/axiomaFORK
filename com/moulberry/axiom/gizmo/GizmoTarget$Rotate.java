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
/*    */ public class Rotate
/*    */   implements GizmoTarget
/*    */ {
/*    */   public boolean firstTime = true;
/*    */   public float startAngle;
/*    */   public class_2350.class_2351 axis;
/*    */   
/*    */   public Rotate(float startAngle, class_2350.class_2351 axis) {
/* 51 */     this.startAngle = startAngle;
/* 52 */     this.axis = axis;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\gizmo\GizmoTarget$Rotate.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */