/*     */ package com.typesafe.config;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ConfigResolveOptions
/*     */ {
/*     */   private final boolean useSystemEnvironment;
/*     */   private final boolean allowUnresolved;
/*     */   private final ConfigResolver resolver;
/*     */   
/*     */   private ConfigResolveOptions(boolean useSystemEnvironment, boolean allowUnresolved, ConfigResolver resolver) {
/*  36 */     this.useSystemEnvironment = useSystemEnvironment;
/*  37 */     this.allowUnresolved = allowUnresolved;
/*  38 */     this.resolver = resolver;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ConfigResolveOptions defaults() {
/*  48 */     return new ConfigResolveOptions(true, false, NULL_RESOLVER);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ConfigResolveOptions noSystem() {
/*  58 */     return defaults().setUseSystemEnvironment(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigResolveOptions setUseSystemEnvironment(boolean value) {
/*  70 */     return new ConfigResolveOptions(value, this.allowUnresolved, this.resolver);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getUseSystemEnvironment() {
/*  81 */     return this.useSystemEnvironment;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigResolveOptions setAllowUnresolved(boolean value) {
/*  97 */     return new ConfigResolveOptions(this.useSystemEnvironment, value, this.resolver);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigResolveOptions appendResolver(ConfigResolver value) {
/* 126 */     if (value == null)
/* 127 */       throw new ConfigException.BugOrBroken("null resolver passed to appendResolver"); 
/* 128 */     if (value == this.resolver) {
/* 129 */       return this;
/*     */     }
/* 131 */     return new ConfigResolveOptions(this.useSystemEnvironment, this.allowUnresolved, this.resolver
/* 132 */         .withFallback(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigResolver getResolver() {
/* 145 */     return this.resolver;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getAllowUnresolved() {
/* 156 */     return this.allowUnresolved;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 162 */   private static final ConfigResolver NULL_RESOLVER = new ConfigResolver()
/*     */     {
/*     */       public ConfigValue lookup(String path)
/*     */       {
/* 166 */         return null;
/*     */       }
/*     */ 
/*     */       
/*     */       public ConfigResolver withFallback(ConfigResolver fallback) {
/* 171 */         return fallback;
/*     */       }
/*     */     };
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\ConfigResolveOptions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */