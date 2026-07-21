/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.Config;
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigIncluder;
/*     */ import com.typesafe.config.ConfigMemorySize;
/*     */ import com.typesafe.config.ConfigMergeable;
/*     */ import com.typesafe.config.ConfigObject;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigParseOptions;
/*     */ import com.typesafe.config.ConfigParseable;
/*     */ import com.typesafe.config.ConfigValue;
/*     */ import java.io.File;
/*     */ import java.lang.ref.WeakReference;
/*     */ import java.net.URL;
/*     */ import java.time.Duration;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Properties;
/*     */ import java.util.concurrent.Callable;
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
/*     */ public class ConfigImpl
/*     */ {
/*     */   private static final String ENV_VAR_OVERRIDE_PREFIX = "CONFIG_FORCE_";
/*     */   
/*     */   private static class LoaderCache
/*     */   {
/*  43 */     private Config currentSystemProperties = null;
/*  44 */     private WeakReference<ClassLoader> currentLoader = new WeakReference<>(null);
/*  45 */     private Map<String, Config> cache = new HashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     synchronized Config getOrElseUpdate(ClassLoader loader, String key, Callable<Config> updater) {
/*  51 */       if (loader != this.currentLoader.get()) {
/*     */         
/*  53 */         this.cache.clear();
/*  54 */         this.currentLoader = new WeakReference<>(loader);
/*     */       } 
/*     */       
/*  57 */       Config systemProperties = ConfigImpl.systemPropertiesAsConfig();
/*  58 */       if (systemProperties != this.currentSystemProperties) {
/*  59 */         this.cache.clear();
/*  60 */         this.currentSystemProperties = systemProperties;
/*     */       } 
/*     */       
/*  63 */       Config config = this.cache.get(key);
/*  64 */       if (config == null) {
/*     */         try {
/*  66 */           config = updater.call();
/*  67 */         } catch (RuntimeException e) {
/*  68 */           throw e;
/*  69 */         } catch (Exception e) {
/*  70 */           throw new ConfigException.Generic(e.getMessage(), e);
/*     */         } 
/*  72 */         if (config == null)
/*  73 */           throw new ConfigException.BugOrBroken("null config from cache updater"); 
/*  74 */         this.cache.put(key, config);
/*     */       } 
/*     */       
/*  77 */       return config;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class LoaderCacheHolder {
/*  82 */     static final ConfigImpl.LoaderCache cache = new ConfigImpl.LoaderCache();
/*     */   }
/*     */ 
/*     */   
/*     */   public static Config computeCachedConfig(ClassLoader loader, String key, Callable<Config> updater) {
/*     */     LoaderCache cache;
/*     */     try {
/*  89 */       cache = LoaderCacheHolder.cache;
/*  90 */     } catch (ExceptionInInitializerError e) {
/*  91 */       throw ConfigImplUtil.extractInitializerError(e);
/*     */     } 
/*  93 */     return cache.getOrElseUpdate(loader, key, updater);
/*     */   }
/*     */   
/*     */   static class FileNameSource
/*     */     implements SimpleIncluder.NameSource
/*     */   {
/*     */     public ConfigParseable nameToParseable(String name, ConfigParseOptions parseOptions) {
/* 100 */       return Parseable.newFile(new File(name), parseOptions);
/*     */     }
/*     */   }
/*     */   
/*     */   static class ClasspathNameSource
/*     */     implements SimpleIncluder.NameSource {
/*     */     public ConfigParseable nameToParseable(String name, ConfigParseOptions parseOptions) {
/* 107 */       return Parseable.newResources(name, parseOptions);
/*     */     }
/*     */   }
/*     */   
/*     */   static class ClasspathNameSourceWithClass implements SimpleIncluder.NameSource {
/*     */     private final Class<?> klass;
/*     */     
/*     */     public ClasspathNameSourceWithClass(Class<?> klass) {
/* 115 */       this.klass = klass;
/*     */     }
/*     */ 
/*     */     
/*     */     public ConfigParseable nameToParseable(String name, ConfigParseOptions parseOptions) {
/* 120 */       return Parseable.newResources(this.klass, name, parseOptions);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static ConfigObject parseResourcesAnySyntax(Class<?> klass, String resourceBasename, ConfigParseOptions baseOptions) {
/* 126 */     SimpleIncluder.NameSource source = new ClasspathNameSourceWithClass(klass);
/* 127 */     return SimpleIncluder.fromBasename(source, resourceBasename, baseOptions);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ConfigObject parseResourcesAnySyntax(String resourceBasename, ConfigParseOptions baseOptions) {
/* 132 */     SimpleIncluder.NameSource source = new ClasspathNameSource();
/* 133 */     return SimpleIncluder.fromBasename(source, resourceBasename, baseOptions);
/*     */   }
/*     */   
/*     */   public static ConfigObject parseFileAnySyntax(File basename, ConfigParseOptions baseOptions) {
/* 137 */     SimpleIncluder.NameSource source = new FileNameSource();
/* 138 */     return SimpleIncluder.fromBasename(source, basename.getPath(), baseOptions);
/*     */   }
/*     */ 
/*     */   
/*     */   static AbstractConfigObject emptyObject(String originDescription) {
/* 143 */     ConfigOrigin origin = (originDescription != null) ? SimpleConfigOrigin.newSimple(originDescription) : null;
/* 144 */     return emptyObject(origin);
/*     */   }
/*     */   
/*     */   public static Config emptyConfig(String originDescription) {
/* 148 */     return emptyObject(originDescription).toConfig();
/*     */   }
/*     */   
/*     */   static AbstractConfigObject empty(ConfigOrigin origin) {
/* 152 */     return emptyObject(origin);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 157 */   private static final ConfigOrigin defaultValueOrigin = SimpleConfigOrigin.newSimple("hardcoded value");
/* 158 */   private static final ConfigBoolean defaultTrueValue = new ConfigBoolean(defaultValueOrigin, true);
/*     */   
/* 160 */   private static final ConfigBoolean defaultFalseValue = new ConfigBoolean(defaultValueOrigin, false);
/*     */   
/* 162 */   private static final ConfigNull defaultNullValue = new ConfigNull(defaultValueOrigin);
/*     */   
/* 164 */   private static final SimpleConfigList defaultEmptyList = new SimpleConfigList(defaultValueOrigin, 
/* 165 */       Collections.emptyList());
/*     */   
/* 167 */   private static final SimpleConfigObject defaultEmptyObject = SimpleConfigObject.empty(defaultValueOrigin);
/*     */   
/*     */   private static SimpleConfigList emptyList(ConfigOrigin origin) {
/* 170 */     if (origin == null || origin == defaultValueOrigin) {
/* 171 */       return defaultEmptyList;
/*     */     }
/* 173 */     return new SimpleConfigList(origin, 
/* 174 */         Collections.emptyList());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static AbstractConfigObject emptyObject(ConfigOrigin origin) {
/* 180 */     if (origin == defaultValueOrigin) {
/* 181 */       return defaultEmptyObject;
/*     */     }
/* 183 */     return SimpleConfigObject.empty(origin);
/*     */   }
/*     */   
/*     */   private static ConfigOrigin valueOrigin(String originDescription) {
/* 187 */     if (originDescription == null) {
/* 188 */       return defaultValueOrigin;
/*     */     }
/* 190 */     return SimpleConfigOrigin.newSimple(originDescription);
/*     */   }
/*     */   
/*     */   public static ConfigValue fromAnyRef(Object object, String originDescription) {
/* 194 */     ConfigOrigin origin = valueOrigin(originDescription);
/* 195 */     return fromAnyRef(object, origin, FromMapMode.KEYS_ARE_KEYS);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ConfigObject fromPathMap(Map<String, ? extends Object> pathMap, String originDescription) {
/* 200 */     ConfigOrigin origin = valueOrigin(originDescription);
/* 201 */     return (ConfigObject)fromAnyRef(pathMap, origin, FromMapMode.KEYS_ARE_PATHS);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static AbstractConfigValue fromAnyRef(Object object, ConfigOrigin origin, FromMapMode mapMode) {
/* 207 */     if (origin == null) {
/* 208 */       throw new ConfigException.BugOrBroken("origin not supposed to be null");
/*     */     }
/*     */     
/* 211 */     if (object == null) {
/* 212 */       if (origin != defaultValueOrigin) {
/* 213 */         return new ConfigNull(origin);
/*     */       }
/* 215 */       return defaultNullValue;
/* 216 */     }  if (object instanceof AbstractConfigValue)
/* 217 */       return (AbstractConfigValue)object; 
/* 218 */     if (object instanceof Boolean) {
/* 219 */       if (origin != defaultValueOrigin)
/* 220 */         return new ConfigBoolean(origin, ((Boolean)object).booleanValue()); 
/* 221 */       if (((Boolean)object).booleanValue()) {
/* 222 */         return defaultTrueValue;
/*     */       }
/* 224 */       return defaultFalseValue;
/*     */     } 
/* 226 */     if (object instanceof String)
/* 227 */       return new ConfigString.Quoted(origin, (String)object); 
/* 228 */     if (object instanceof Number) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 234 */       if (object instanceof Double)
/* 235 */         return new ConfigDouble(origin, ((Double)object).doubleValue(), null); 
/* 236 */       if (object instanceof Integer)
/* 237 */         return new ConfigInt(origin, ((Integer)object).intValue(), null); 
/* 238 */       if (object instanceof Long) {
/* 239 */         return new ConfigLong(origin, ((Long)object).longValue(), null);
/*     */       }
/* 241 */       return ConfigNumber.newNumber(origin, ((Number)object)
/* 242 */           .doubleValue(), (String)null);
/*     */     } 
/* 244 */     if (object instanceof Duration)
/* 245 */       return new ConfigLong(origin, ((Duration)object).toMillis(), null); 
/* 246 */     if (object instanceof Map) {
/* 247 */       if (((Map)object).isEmpty()) {
/* 248 */         return emptyObject(origin);
/*     */       }
/* 250 */       if (mapMode == FromMapMode.KEYS_ARE_KEYS) {
/* 251 */         Map<String, AbstractConfigValue> values = new HashMap<>();
/* 252 */         for (Map.Entry<?, ?> entry : (Iterable<Map.Entry<?, ?>>)((Map)object).entrySet()) {
/* 253 */           Object key = entry.getKey();
/* 254 */           if (!(key instanceof String)) {
/* 255 */             throw new ConfigException.BugOrBroken("bug in method caller: not valid to create ConfigObject from map with non-String key: " + key);
/*     */           }
/*     */           
/* 258 */           AbstractConfigValue value = fromAnyRef(entry.getValue(), origin, mapMode);
/*     */           
/* 260 */           values.put((String)key, value);
/*     */         } 
/*     */         
/* 263 */         return new SimpleConfigObject(origin, values);
/*     */       } 
/* 265 */       return PropertiesParser.fromPathMap(origin, (Map<?, ?>)object);
/*     */     } 
/* 267 */     if (object instanceof Iterable) {
/* 268 */       Iterator<?> i = ((Iterable)object).iterator();
/* 269 */       if (!i.hasNext()) {
/* 270 */         return emptyList(origin);
/*     */       }
/* 272 */       List<AbstractConfigValue> values = new ArrayList<>();
/* 273 */       while (i.hasNext()) {
/* 274 */         AbstractConfigValue v = fromAnyRef(i.next(), origin, mapMode);
/* 275 */         values.add(v);
/*     */       } 
/*     */       
/* 278 */       return new SimpleConfigList(origin, values);
/* 279 */     }  if (object instanceof ConfigMemorySize) {
/* 280 */       return new ConfigLong(origin, ((ConfigMemorySize)object).toBytes(), null);
/*     */     }
/* 282 */     throw new ConfigException.BugOrBroken("bug in method caller: not valid to create ConfigValue from: " + object);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static class DefaultIncluderHolder
/*     */   {
/* 289 */     static final ConfigIncluder defaultIncluder = new SimpleIncluder(null);
/*     */   }
/*     */   
/*     */   static ConfigIncluder defaultIncluder() {
/*     */     try {
/* 294 */       return DefaultIncluderHolder.defaultIncluder;
/* 295 */     } catch (ExceptionInInitializerError e) {
/* 296 */       throw ConfigImplUtil.extractInitializerError(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static Properties getSystemProperties() {
/* 302 */     Properties systemProperties = System.getProperties();
/* 303 */     Properties systemPropertiesCopy = new Properties();
/* 304 */     synchronized (systemProperties) {
/* 305 */       for (Map.Entry<Object, Object> entry : systemProperties.entrySet()) {
/*     */ 
/*     */         
/* 308 */         if (!entry.getKey().toString().startsWith("java.version.")) {
/* 309 */           systemPropertiesCopy.put(entry.getKey(), entry.getValue());
/*     */         }
/*     */       } 
/*     */     } 
/* 313 */     return systemPropertiesCopy;
/*     */   }
/*     */   
/*     */   private static AbstractConfigObject loadSystemProperties() {
/* 317 */     return (AbstractConfigObject)Parseable.newProperties(getSystemProperties(), 
/* 318 */         ConfigParseOptions.defaults().setOriginDescription("system properties")).parse();
/*     */   }
/*     */   
/*     */   private static class SystemPropertiesHolder
/*     */   {
/* 323 */     static volatile AbstractConfigObject systemProperties = ConfigImpl.loadSystemProperties();
/*     */   }
/*     */   
/*     */   static AbstractConfigObject systemPropertiesAsConfigObject() {
/*     */     try {
/* 328 */       return SystemPropertiesHolder.systemProperties;
/* 329 */     } catch (ExceptionInInitializerError e) {
/* 330 */       throw ConfigImplUtil.extractInitializerError(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static Config systemPropertiesAsConfig() {
/* 335 */     return systemPropertiesAsConfigObject().toConfig();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void reloadSystemPropertiesConfig() {
/* 341 */     SystemPropertiesHolder.systemProperties = loadSystemProperties();
/*     */   }
/*     */   
/*     */   private static AbstractConfigObject loadEnvVariables() {
/* 345 */     return PropertiesParser.fromStringMap(newSimpleOrigin("env variables"), System.getenv());
/*     */   }
/*     */   
/*     */   private static class EnvVariablesHolder {
/* 349 */     static volatile AbstractConfigObject envVariables = ConfigImpl.loadEnvVariables();
/*     */   }
/*     */   
/*     */   static AbstractConfigObject envVariablesAsConfigObject() {
/*     */     try {
/* 354 */       return EnvVariablesHolder.envVariables;
/* 355 */     } catch (ExceptionInInitializerError e) {
/* 356 */       throw ConfigImplUtil.extractInitializerError(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static Config envVariablesAsConfig() {
/* 361 */     return envVariablesAsConfigObject().toConfig();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void reloadEnvVariablesConfig() {
/* 367 */     EnvVariablesHolder.envVariables = loadEnvVariables();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static AbstractConfigObject loadEnvVariablesOverrides() {
/* 373 */     Map<String, String> env = new HashMap<>(System.getenv());
/* 374 */     Map<String, String> result = new HashMap<>();
/*     */     
/* 376 */     for (String key : env.keySet()) {
/* 377 */       if (key.startsWith("CONFIG_FORCE_")) {
/* 378 */         result.put(ConfigImplUtil.envVariableAsProperty(key, "CONFIG_FORCE_"), env.get(key));
/*     */       }
/*     */     } 
/*     */     
/* 382 */     return PropertiesParser.fromStringMap(newSimpleOrigin("env variables overrides"), result);
/*     */   }
/*     */   
/*     */   private static class EnvVariablesOverridesHolder {
/* 386 */     static volatile AbstractConfigObject envVariables = ConfigImpl.loadEnvVariablesOverrides();
/*     */   }
/*     */   
/*     */   static AbstractConfigObject envVariablesOverridesAsConfigObject() {
/*     */     try {
/* 391 */       return EnvVariablesOverridesHolder.envVariables;
/* 392 */     } catch (ExceptionInInitializerError e) {
/* 393 */       throw ConfigImplUtil.extractInitializerError(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static Config envVariablesOverridesAsConfig() {
/* 398 */     return envVariablesOverridesAsConfigObject().toConfig();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void reloadEnvVariablesOverridesConfig() {
/* 404 */     EnvVariablesOverridesHolder.envVariables = loadEnvVariablesOverrides();
/*     */   }
/*     */   
/*     */   public static Config defaultReference(final ClassLoader loader) {
/* 408 */     return computeCachedConfig(loader, "defaultReference", new Callable<Config>()
/*     */         {
/*     */           public Config call() {
/* 411 */             Config unresolvedResources = ConfigImpl.unresolvedReference(loader);
/* 412 */             return ConfigImpl.systemPropertiesAsConfig().withFallback((ConfigMergeable)unresolvedResources).resolve();
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   private static Config unresolvedReference(final ClassLoader loader) {
/* 418 */     return computeCachedConfig(loader, "unresolvedReference", new Callable<Config>()
/*     */         {
/*     */           public Config call() {
/* 421 */             return Parseable.newResources("reference.conf", 
/* 422 */                 ConfigParseOptions.defaults().setClassLoader(loader))
/* 423 */               .parse().toConfig();
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Config defaultReferenceUnresolved(ClassLoader loader) {
/*     */     try {
/* 437 */       defaultReference(loader);
/* 438 */     } catch (com.typesafe.config.ConfigException.UnresolvedSubstitution e) {
/* 439 */       throw e.addExtraDetail("Could not resolve substitution in reference.conf to a value: %s. All reference.conf files are required to be fully, independently resolvable, and should not require the presence of values for substitutions from further up the hierarchy.");
/*     */     } 
/*     */     
/* 442 */     return unresolvedReference(loader);
/*     */   }
/*     */   
/*     */   private static class DebugHolder
/*     */   {
/* 447 */     private static String LOADS = "loads";
/* 448 */     private static String SUBSTITUTIONS = "substitutions";
/*     */     
/*     */     private static Map<String, Boolean> loadDiagnostics() {
/* 451 */       Map<String, Boolean> result = new HashMap<>();
/* 452 */       result.put(LOADS, Boolean.valueOf(false));
/* 453 */       result.put(SUBSTITUTIONS, Boolean.valueOf(false));
/*     */ 
/*     */       
/* 456 */       String s = System.getProperty("config.trace");
/* 457 */       if (s == null) {
/* 458 */         return result;
/*     */       }
/* 460 */       String[] keys = s.split(",");
/* 461 */       for (String k : keys) {
/* 462 */         if (k.equals(LOADS)) {
/* 463 */           result.put(LOADS, Boolean.valueOf(true));
/* 464 */         } else if (k.equals(SUBSTITUTIONS)) {
/* 465 */           result.put(SUBSTITUTIONS, Boolean.valueOf(true));
/*     */         } else {
/* 467 */           System.err.println("config.trace property contains unknown trace topic '" + k + "'");
/*     */         } 
/*     */       } 
/*     */       
/* 471 */       return result;
/*     */     }
/*     */ 
/*     */     
/* 475 */     private static final Map<String, Boolean> diagnostics = loadDiagnostics();
/*     */     
/* 477 */     private static final boolean traceLoadsEnabled = ((Boolean)diagnostics.get(LOADS)).booleanValue();
/* 478 */     private static final boolean traceSubstitutionsEnabled = ((Boolean)diagnostics.get(SUBSTITUTIONS)).booleanValue();
/*     */     
/*     */     static boolean traceLoadsEnabled() {
/* 481 */       return traceLoadsEnabled;
/*     */     }
/*     */     
/*     */     static boolean traceSubstitutionsEnabled() {
/* 485 */       return traceSubstitutionsEnabled;
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean traceLoadsEnabled() {
/*     */     try {
/* 491 */       return DebugHolder.traceLoadsEnabled();
/* 492 */     } catch (ExceptionInInitializerError e) {
/* 493 */       throw ConfigImplUtil.extractInitializerError(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean traceSubstitutionsEnabled() {
/*     */     try {
/* 499 */       return DebugHolder.traceSubstitutionsEnabled();
/* 500 */     } catch (ExceptionInInitializerError e) {
/* 501 */       throw ConfigImplUtil.extractInitializerError(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void trace(String message) {
/* 506 */     System.err.println(message);
/*     */   }
/*     */   
/*     */   public static void trace(int indentLevel, String message) {
/* 510 */     while (indentLevel > 0) {
/* 511 */       System.err.print("  ");
/* 512 */       indentLevel--;
/*     */     } 
/* 514 */     System.err.println(message);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static ConfigException.NotResolved improveNotResolved(Path what, ConfigException.NotResolved original) {
/* 523 */     String newMessage = what.render() + " has not been resolved, you need to call Config#resolve(), see API docs for Config#resolve()";
/*     */ 
/*     */     
/* 526 */     if (newMessage.equals(original.getMessage())) {
/* 527 */       return original;
/*     */     }
/* 529 */     return new ConfigException.NotResolved(newMessage, (Throwable)original);
/*     */   }
/*     */   
/*     */   public static ConfigOrigin newSimpleOrigin(String description) {
/* 533 */     if (description == null) {
/* 534 */       return defaultValueOrigin;
/*     */     }
/* 536 */     return SimpleConfigOrigin.newSimple(description);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ConfigOrigin newFileOrigin(String filename) {
/* 541 */     return SimpleConfigOrigin.newFile(filename);
/*     */   }
/*     */   
/*     */   public static ConfigOrigin newURLOrigin(URL url) {
/* 545 */     return SimpleConfigOrigin.newURL(url);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */