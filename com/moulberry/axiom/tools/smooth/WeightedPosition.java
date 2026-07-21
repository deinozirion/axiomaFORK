/*    */ package com.moulberry.axiom.tools.smooth;
/*    */ 
/*    */ import com.moulberry.axiom.collections.list.IntrusiveLinkedElement;
/*    */ 
/*    */ public class WeightedPosition
/*    */   extends IntrusiveLinkedElement<WeightedPosition> {
/*    */   public int x;
/*    */   public int y;
/*    */   public int z;
/*    */   public boolean renderOverrideWithAir = false;
/*    */   public boolean solid = false;
/*    */   public float weight;
/*    */   
/*    */   public WeightedPosition(int x, int y, int z, float weight) {
/* 15 */     this.x = x;
/* 16 */     this.y = y;
/* 17 */     this.z = z;
/* 18 */     this.weight = weight;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\smooth\WeightedPosition.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */