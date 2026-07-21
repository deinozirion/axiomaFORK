/*    */ package com.moulberry.axiom.gizmo;
/*    */ 
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_243;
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
/*    */ public class Scale1D
/*    */   implements GizmoTarget
/*    */ {
/*    */   public class_243 vector;
/*    */   public float clickedLength;
/*    */   public class_2350.class_2351 clickedAxis;
/*    */   
/*    */   public Scale1D(class_243 vector, float clickedLength, class_2350.class_2351 clickedAxis) {
/* 24 */     this.vector = vector;
/* 25 */     this.clickedLength = clickedLength;
/* 26 */     this.clickedAxis = clickedAxis;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\gizmo\GizmoTarget$Scale1D.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */