/*    */ package com.moulberry.axiom.gizmo;
/*    */ 
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_243;
/*    */ 
/*    */ public interface GizmoTarget {
/*    */   public static class Move1D implements GizmoTarget {
/*    */     public class_243 vector;
/*    */     public class_243 origin;
/*    */     public class_2350.class_2351 clickedAxis;
/*    */     
/*    */     public Move1D(class_243 vector, class_243 origin, class_2350.class_2351 clickedAxis) {
/* 13 */       this.vector = vector;
/* 14 */       this.origin = origin;
/* 15 */       this.clickedAxis = clickedAxis;
/*    */     }
/*    */   }
/*    */   
/*    */   public static class Scale1D
/*    */     implements GizmoTarget {
/*    */     public class_243 vector;
/*    */     
/*    */     public Scale1D(class_243 vector, float clickedLength, class_2350.class_2351 clickedAxis) {
/* 24 */       this.vector = vector;
/* 25 */       this.clickedLength = clickedLength;
/* 26 */       this.clickedAxis = clickedAxis;
/*    */     }
/*    */     public float clickedLength; public class_2350.class_2351 clickedAxis; }
/*    */   
/*    */   public static class Move2D implements GizmoTarget { public class_243 origin;
/*    */     public class_2350.class_2351 axis;
/*    */     
/*    */     public Move2D(class_243 origin, class_2350.class_2351 axis) {
/* 34 */       this.origin = origin;
/* 35 */       this.axis = axis;
/*    */     } }
/*    */ 
/*    */   
/*    */   public static class Move3D implements GizmoTarget { float distance;
/*    */     
/*    */     public Move3D(float distance) {
/* 42 */       this.distance = distance;
/*    */     } }
/*    */   
/*    */   public static class Rotate implements GizmoTarget {
/*    */     public boolean firstTime = true;
/*    */     public float startAngle;
/*    */     public class_2350.class_2351 axis;
/*    */     
/*    */     public Rotate(float startAngle, class_2350.class_2351 axis) {
/* 51 */       this.startAngle = startAngle;
/* 52 */       this.axis = axis;
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\gizmo\GizmoTarget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */