/*    */ package com.moulberry.axiom.services;
/*    */ 
/*    */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*    */ import com.moulberry.axiomclientapi.regions.BlockRegion;
/*    */ import com.moulberry.axiomclientapi.regions.BooleanRegion;
/*    */ import com.moulberry.axiomclientapi.service.RegionProvider;
/*    */ 
/*    */ public class RegionProvider
/*    */   implements RegionProvider {
/*    */   public BlockRegion createBlock() {
/* 12 */     return (BlockRegion)new ChunkedBlockRegion();
/*    */   }
/*    */ 
/*    */   
/*    */   public BooleanRegion createBoolean() {
/* 17 */     return (BooleanRegion)new ChunkedBooleanRegion();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\services\RegionProvider.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */