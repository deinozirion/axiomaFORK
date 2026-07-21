/*    */ package com.moulberry.axiom;
/*    */ 
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2741;
/*    */ import net.minecraft.class_2769;
/*    */ 
/*    */ public class DefaultBlocks {
/*    */   public static class_2680 forBlock(class_2248 block) {
/* 10 */     return applyDefaultProperties(block.method_9564());
/*    */   }
/*    */   
/*    */   public static class_2680 applyDefaultProperties(class_2680 blockState) {
/* 14 */     if (blockState.method_28498((class_2769)class_2741.field_12514)) {
/* 15 */       blockState = (class_2680)blockState.method_11657((class_2769)class_2741.field_12514, Boolean.valueOf(true));
/*    */     }
/* 17 */     return blockState;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\DefaultBlocks.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */