/*    */ package com.typesafe.config;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DefaultConfigLoadingStrategy
/*    */   implements ConfigLoadingStrategy
/*    */ {
/*    */   public Config parseApplicationConfig(ConfigParseOptions parseOptions) {
/* 11 */     return ConfigFactory.parseApplicationReplacement(parseOptions)
/* 12 */       .orElseGet(() -> ConfigFactory.parseResourcesAnySyntax("application", parseOptions));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\DefaultConfigLoadingStrategy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */