/*    */ package com.moulberry.axiom.services;
/*    */ import com.moulberry.axiom.pather.ToolPatherPoint;
/*    */ import com.moulberry.axiom.pather.ToolPatherUnique;
/*    */ import com.moulberry.axiomclientapi.pathers.BallShape;
/*    */ import com.moulberry.axiomclientapi.pathers.ToolPatherPoint;
/*    */ import com.moulberry.axiomclientapi.pathers.ToolPatherUnique;
/*    */ import com.moulberry.axiomclientapi.service.ToolPatherProvider;
/*    */ 
/*    */ public class ToolPatherProvider implements ToolPatherProvider {
/*    */   public ToolPatherPoint createPoint(boolean includeNonSolid) {
/* 11 */     return (ToolPatherPoint)new ToolPatherPoint(includeNonSolid);
/*    */   }
/*    */ 
/*    */   
/*    */   public ToolPatherUnique createUnique(int radius, BallShape ballShape) {
/* 16 */     return (ToolPatherUnique)new ToolPatherUnique(radius, ballShape);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\services\ToolPatherProvider.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */