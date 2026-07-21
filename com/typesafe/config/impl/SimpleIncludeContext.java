/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import com.typesafe.config.ConfigIncludeContext;
/*    */ import com.typesafe.config.ConfigParseOptions;
/*    */ import com.typesafe.config.ConfigParseable;
/*    */ 
/*    */ 
/*    */ 
/*    */ class SimpleIncludeContext
/*    */   implements ConfigIncludeContext
/*    */ {
/*    */   private final Parseable parseable;
/*    */   private final ConfigParseOptions options;
/*    */   
/*    */   SimpleIncludeContext(Parseable parseable) {
/* 16 */     this.parseable = parseable;
/* 17 */     this.options = SimpleIncluder.clearForInclude(parseable.options());
/*    */   }
/*    */   
/*    */   private SimpleIncludeContext(Parseable parseable, ConfigParseOptions options) {
/* 21 */     this.parseable = parseable;
/* 22 */     this.options = options;
/*    */   }
/*    */   
/*    */   SimpleIncludeContext withParseable(Parseable parseable) {
/* 26 */     if (parseable == this.parseable) {
/* 27 */       return this;
/*    */     }
/* 29 */     return new SimpleIncludeContext(parseable);
/*    */   }
/*    */ 
/*    */   
/*    */   public ConfigParseable relativeTo(String filename) {
/* 34 */     if (ConfigImpl.traceLoadsEnabled())
/* 35 */       ConfigImpl.trace("Looking for '" + filename + "' relative to " + this.parseable); 
/* 36 */     if (this.parseable != null) {
/* 37 */       return this.parseable.relativeTo(filename);
/*    */     }
/* 39 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public ConfigParseOptions parseOptions() {
/* 44 */     return this.options;
/*    */   }
/*    */ 
/*    */   
/*    */   public ConfigIncludeContext setParseOptions(ConfigParseOptions options) {
/* 49 */     return new SimpleIncludeContext(this.parseable, options.setSyntax(null).setOriginDescription(null));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\SimpleIncludeContext.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */