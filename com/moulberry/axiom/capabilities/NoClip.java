/*    */ package com.moulberry.axiom.capabilities;
/*    */ 
/*    */ import com.moulberry.axiom.AxiomClient;
/*    */ import net.minecraft.class_746;
/*    */ 
/*    */ public class NoClip
/*    */ {
/*    */   public static boolean canNoClip(class_746 player) {
/*  9 */     if (player == null || !AxiomClient.isAxiomActive()) return false; 
/* 10 */     if (!Capability.NO_CLIP.isEnabled()) return false;
/*    */     
/* 12 */     return ((player.method_31549()).field_7479 && !player.method_5765() && !player.method_6128() && !player.method_6113() && !player.method_5681());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\capabilities\NoClip.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */