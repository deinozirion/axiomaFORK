/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import net.fabricmc.loader.api.FabricLoader;
/*    */ import net.irisshaders.iris.api.v0.IrisApi;
/*    */ 
/*    */ public class IrisApiWrapper {
/*  7 */   private static Object irisApi = null;
/*    */   
/*    */   public static void setupIfIrisInstalled() {
/* 10 */     if (FabricLoader.getInstance().isModLoaded("iris")) {
/* 11 */       irisApi = IrisApi.getInstance();
/*    */     } else {
/* 13 */       irisApi = null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static boolean isUsingShaders() {
/* 18 */     if (irisApi == null) {
/* 19 */       return false;
/*    */     }
/* 21 */     return ((IrisApi)irisApi).isShaderPackInUse();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\IrisApiWrapper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */