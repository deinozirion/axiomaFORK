/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import me.cortex.nvidium.api0.NvidiumAPI;
/*    */ import net.fabricmc.loader.api.FabricLoader;
/*    */ 
/*    */ public class NvidiumApiWrapper {
/*  7 */   private static Object nvidiumApi = null;
/*    */   
/*    */   public static void setupIfNvidiumInstalled() {
/* 10 */     if (FabricLoader.getInstance().isModLoaded("nvidium")) {
/* 11 */       nvidiumApi = new NvidiumAPI("axiom");
/*    */     } else {
/* 13 */       nvidiumApi = null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static boolean isNvidiumAvailable() {
/* 18 */     return (nvidiumApi != null);
/*    */   }
/*    */   
/*    */   public static void hideSection(int x, int y, int z) {
/* 22 */     if (nvidiumApi == null) {
/*    */       return;
/*    */     }
/* 25 */     ((NvidiumAPI)nvidiumApi).hideSection(x, y, z);
/*    */   }
/*    */   
/*    */   public static void showSection(int x, int y, int z) {
/* 29 */     if (nvidiumApi == null) {
/*    */       return;
/*    */     }
/* 32 */     ((NvidiumAPI)nvidiumApi).showSection(x, y, z);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\NvidiumApiWrapper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */