/*    */ package com.moulberry.axiom.operations;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.Selection;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*    */ import com.moulberry.axiomclientapi.pathers.BallShape;
/*    */ 
/*    */ public class ExpandSelection {
/*    */   public static void expand(int amount) {
/*  9 */     if (amount == 0)
/* 10 */       return;  if (Selection.getSelectionBuffer().isEmpty())
/*    */       return; 
/* 12 */     if (amount < 0) {
/* 13 */       shrink(-amount);
/*    */       
/*    */       return;
/*    */     } 
/* 17 */     Selection.modify(region -> {
/*    */           region.expand(BallShape.SPHERE, amount);
/*    */           return region;
/*    */         });
/*    */   }
/*    */   
/*    */   public static void shrink(int amount) {
/* 24 */     if (amount == 0)
/* 25 */       return;  if (Selection.getSelectionBuffer().isEmpty())
/*    */       return; 
/* 27 */     if (amount < 0) {
/* 28 */       expand(-amount);
/*    */       
/*    */       return;
/*    */     } 
/* 32 */     Selection.modify(region -> {
/*    */           region.shrink(BallShape.SPHERE, amount);
/*    */           return region;
/*    */         });
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\ExpandSelection.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */