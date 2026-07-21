/*    */ package com.moulberry.axiom.render.regions;
/*    */ 
/*    */ import net.minecraft.class_8251;
/*    */ import org.joml.Vector3f;
/*    */ import org.joml.Vector3fc;
/*    */ 
/*    */ public class InvertedVertexSorting {
/*    */   public static class_8251 byDistance(float f, float g, float h) {
/*  9 */     return byDistance(new Vector3f(f, g, h));
/*    */   }
/*    */   
/*    */   public static class_8251 byDistance(Vector3f vector3f) {
/* 13 */     return class_8251.method_49907(other -> -vector3f.distanceSquared((Vector3fc)other));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\regions\InvertedVertexSorting.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */