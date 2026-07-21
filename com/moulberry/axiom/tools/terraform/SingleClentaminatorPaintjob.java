/*    */ package com.moulberry.axiom.tools.terraform;
/*    */ 
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2680;
/*    */ 
/*    */ public class SingleClentaminatorPaintjob
/*    */   implements ClentaminatorPaintjob {
/*    */   private final class_2680 blockState;
/*    */   
/*    */   public SingleClentaminatorPaintjob(class_2680 blockState) {
/* 11 */     this.blockState = blockState;
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2680 paint(class_1922 blockGetter, class_2680 current, int x, int y, int z) {
/* 16 */     return this.blockState;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\SingleClentaminatorPaintjob.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */