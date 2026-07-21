/*     */ package com.typesafe.config;
/*     */ 
/*     */ import com.typesafe.config.impl.ConfigImplUtil;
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
/*     */ public final class ConfigParseOptions
/*     */ {
/*     */   final ConfigSyntax syntax;
/*     */   final String originDescription;
/*     */   final boolean allowMissing;
/*     */   final ConfigIncluder includer;
/*     */   final ClassLoader classLoader;
/*     */   
/*     */   private ConfigParseOptions(ConfigSyntax syntax, String originDescription, boolean allowMissing, ConfigIncluder includer, ClassLoader classLoader) {
/*  34 */     this.syntax = syntax;
/*  35 */     this.originDescription = originDescription;
/*  36 */     this.allowMissing = allowMissing;
/*  37 */     this.includer = includer;
/*  38 */     this.classLoader = classLoader;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ConfigParseOptions defaults() {
/*  48 */     return new ConfigParseOptions(null, null, true, null, null);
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
/*     */   public ConfigParseOptions setSyntax(ConfigSyntax syntax) {
/*  60 */     if (this.syntax == syntax) {
/*  61 */       return this;
/*     */     }
/*  63 */     return new ConfigParseOptions(syntax, this.originDescription, this.allowMissing, this.includer, this.classLoader);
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
/*     */   public ConfigParseOptions setSyntaxFromFilename(String filename) {
/*  75 */     ConfigSyntax syntax = ConfigImplUtil.syntaxFromExtension(filename);
/*  76 */     return setSyntax(syntax);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigSyntax getSyntax() {
/*  84 */     return this.syntax;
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
/*     */   public ConfigParseOptions setOriginDescription(String originDescription) {
/*  99 */     if (this.originDescription == originDescription)
/* 100 */       return this; 
/* 101 */     if (this.originDescription != null && originDescription != null && this.originDescription
/* 102 */       .equals(originDescription)) {
/* 103 */       return this;
/*     */     }
/* 105 */     return new ConfigParseOptions(this.syntax, originDescription, this.allowMissing, this.includer, this.classLoader);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOriginDescription() {
/* 114 */     return this.originDescription;
/*     */   }
/*     */ 
/*     */   
/*     */   ConfigParseOptions withFallbackOriginDescription(String originDescription) {
/* 119 */     if (this.originDescription == null) {
/* 120 */       return setOriginDescription(originDescription);
/*     */     }
/* 122 */     return this;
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
/*     */   public ConfigParseOptions setAllowMissing(boolean allowMissing) {
/* 135 */     if (this.allowMissing == allowMissing) {
/* 136 */       return this;
/*     */     }
/* 138 */     return new ConfigParseOptions(this.syntax, this.originDescription, allowMissing, this.includer, this.classLoader);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getAllowMissing() {
/* 147 */     return this.allowMissing;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigParseOptions setIncluder(ConfigIncluder includer) {
/* 158 */     if (this.includer == includer) {
/* 159 */       return this;
/*     */     }
/* 161 */     return new ConfigParseOptions(this.syntax, this.originDescription, this.allowMissing, includer, this.classLoader);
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
/*     */   public ConfigParseOptions prependIncluder(ConfigIncluder includer) {
/* 175 */     if (includer == null)
/* 176 */       throw new NullPointerException("null includer passed to prependIncluder"); 
/* 177 */     if (this.includer == includer)
/* 178 */       return this; 
/* 179 */     if (this.includer != null) {
/* 180 */       return setIncluder(includer.withFallback(this.includer));
/*     */     }
/* 182 */     return setIncluder(includer);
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
/*     */   public ConfigParseOptions appendIncluder(ConfigIncluder includer) {
/* 194 */     if (includer == null)
/* 195 */       throw new NullPointerException("null includer passed to appendIncluder"); 
/* 196 */     if (this.includer == includer)
/* 197 */       return this; 
/* 198 */     if (this.includer != null) {
/* 199 */       return setIncluder(this.includer.withFallback(includer));
/*     */     }
/* 201 */     return setIncluder(includer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigIncluder getIncluder() {
/* 209 */     return this.includer;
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
/*     */   public ConfigParseOptions setClassLoader(ClassLoader loader) {
/* 222 */     if (this.classLoader == loader) {
/* 223 */       return this;
/*     */     }
/* 225 */     return new ConfigParseOptions(this.syntax, this.originDescription, this.allowMissing, this.includer, loader);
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
/*     */   public ClassLoader getClassLoader() {
/* 237 */     if (this.classLoader == null) {
/* 238 */       return Thread.currentThread().getContextClassLoader();
/*     */     }
/* 240 */     return this.classLoader;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\ConfigParseOptions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */