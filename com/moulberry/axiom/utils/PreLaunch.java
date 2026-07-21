/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import com.moulberry.axiοm.utils.Authorization;
/*    */ import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
/*    */ import org.slf4j.Logger;
/*    */ import org.slf4j.LoggerFactory;
/*    */ 
/*    */ public class PreLaunch
/*    */   implements PreLaunchEntrypoint {
/* 10 */   public static final Logger LOGGER = LoggerFactory.getLogger("axiom_prelaunch");
/*    */ 
/*    */   
/*    */   public void onPreLaunch() {
/* 14 */     LOGGER.debug("Axiom PreLaunch {} at {}ms", Authorization.getUserAgent(), Long.valueOf(System.currentTimeMillis()));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\PreLaunch.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */