/*    */ package com.typesafe.config;
/*    */ 
/*    */ import com.typesafe.config.impl.ConfigImpl;
/*    */ import java.net.URL;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ConfigOriginFactory
/*    */ {
/*    */   public static ConfigOrigin newSimple() {
/* 30 */     return newSimple(null);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ConfigOrigin newSimple(String description) {
/* 42 */     return ConfigImpl.newSimpleOrigin(description);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ConfigOrigin newFile(String filename) {
/* 54 */     return ConfigImpl.newFileOrigin(filename);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ConfigOrigin newURL(URL url) {
/* 66 */     return ConfigImpl.newURLOrigin(url);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\ConfigOriginFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */