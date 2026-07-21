/*      */ package com.typesafe.config;
/*      */ 
/*      */ import com.typesafe.config.impl.ConfigImpl;
/*      */ import com.typesafe.config.impl.Parseable;
/*      */ import java.io.File;
/*      */ import java.io.Reader;
/*      */ import java.net.MalformedURLException;
/*      */ import java.net.URL;
/*      */ import java.util.Map;
/*      */ import java.util.Optional;
/*      */ import java.util.Properties;
/*      */ import java.util.concurrent.Callable;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class ConfigFactory
/*      */ {
/*      */   private static final String STRATEGY_PROPERTY_NAME = "config.strategy";
/*      */   private static final String OVERRIDE_WITH_ENV_PROPERTY_NAME = "config.override_with_env_vars";
/*      */   
/*      */   public static Config load(String resourceBasename) {
/*   78 */     return load(resourceBasename, ConfigParseOptions.defaults(), 
/*   79 */         ConfigResolveOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load(ClassLoader loader, String resourceBasename) {
/*   98 */     return load(resourceBasename, ConfigParseOptions.defaults().setClassLoader(loader), 
/*   99 */         ConfigResolveOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load(String resourceBasename, ConfigParseOptions parseOptions, ConfigResolveOptions resolveOptions) {
/*  116 */     ConfigParseOptions withLoader = ensureClassLoader(parseOptions, "load");
/*  117 */     Config appConfig = parseResourcesAnySyntax(resourceBasename, withLoader);
/*  118 */     return load(withLoader.getClassLoader(), appConfig, resolveOptions);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load(ClassLoader loader, String resourceBasename, ConfigParseOptions parseOptions, ConfigResolveOptions resolveOptions) {
/*  140 */     return load(resourceBasename, parseOptions.setClassLoader(loader), resolveOptions);
/*      */   }
/*      */   
/*      */   private static ClassLoader checkedContextClassLoader(String methodName) {
/*  144 */     ClassLoader loader = Thread.currentThread().getContextClassLoader();
/*  145 */     if (loader == null) {
/*  146 */       throw new ConfigException.BugOrBroken("Context class loader is not set for the current thread; if Thread.currentThread().getContextClassLoader() returns null, you must pass a ClassLoader explicitly to ConfigFactory." + methodName);
/*      */     }
/*      */ 
/*      */     
/*  150 */     return loader;
/*      */   }
/*      */   
/*      */   private static ConfigParseOptions ensureClassLoader(ConfigParseOptions options, String methodName) {
/*  154 */     if (options.getClassLoader() == null) {
/*  155 */       return options.setClassLoader(checkedContextClassLoader(methodName));
/*      */     }
/*  157 */     return options;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load(Config config) {
/*  171 */     return load(checkedContextClassLoader("load"), config);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load(ClassLoader loader, Config config) {
/*  185 */     return load(loader, config, ConfigResolveOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load(Config config, ConfigResolveOptions resolveOptions) {
/*  199 */     return load(checkedContextClassLoader("load"), config, resolveOptions);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load(ClassLoader loader, Config config, ConfigResolveOptions resolveOptions) {
/*  216 */     return defaultOverrides(loader).withFallback(config)
/*  217 */       .withFallback(ConfigImpl.defaultReferenceUnresolved(loader))
/*  218 */       .resolve(resolveOptions);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load() {
/*  235 */     ClassLoader loader = checkedContextClassLoader("load");
/*  236 */     return load(loader);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load(ConfigParseOptions parseOptions) {
/*  247 */     return load(parseOptions, ConfigResolveOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load(final ClassLoader loader) {
/*  259 */     final ConfigParseOptions withLoader = ConfigParseOptions.defaults().setClassLoader(loader);
/*  260 */     return ConfigImpl.computeCachedConfig(loader, "load", new Callable<Config>()
/*      */         {
/*      */           public Config call() {
/*  263 */             return ConfigFactory.load(loader, ConfigFactory.defaultApplication(withLoader));
/*      */           }
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load(ClassLoader loader, ConfigParseOptions parseOptions) {
/*  279 */     return load(parseOptions.setClassLoader(loader));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load(ClassLoader loader, ConfigResolveOptions resolveOptions) {
/*  293 */     return load(loader, ConfigParseOptions.defaults(), resolveOptions);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load(ClassLoader loader, ConfigParseOptions parseOptions, ConfigResolveOptions resolveOptions) {
/*  310 */     ConfigParseOptions withLoader = ensureClassLoader(parseOptions, "load");
/*  311 */     return load(loader, defaultApplication(withLoader), resolveOptions);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config load(ConfigParseOptions parseOptions, ConfigResolveOptions resolveOptions) {
/*  327 */     ConfigParseOptions withLoader = ensureClassLoader(parseOptions, "load");
/*  328 */     return load(defaultApplication(withLoader), resolveOptions);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config defaultReference() {
/*  360 */     return defaultReference(checkedContextClassLoader("defaultReference"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config defaultReference(ClassLoader loader) {
/*  371 */     return ConfigImpl.defaultReference(loader);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config defaultReferenceUnresolved() {
/*  410 */     return defaultReferenceUnresolved(checkedContextClassLoader("defaultReferenceUnresolved"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config defaultReferenceUnresolved(ClassLoader loader) {
/*  421 */     return ConfigImpl.defaultReferenceUnresolved(loader);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config defaultOverrides() {
/*  440 */     if (getOverrideWithEnv().booleanValue()) {
/*  441 */       return systemEnvironmentOverrides().withFallback(systemProperties());
/*      */     }
/*  443 */     return systemProperties();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config defaultOverrides(ClassLoader loader) {
/*  455 */     return defaultOverrides();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config defaultApplication() {
/*  506 */     return defaultApplication(ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config defaultApplication(ClassLoader loader) {
/*  519 */     return defaultApplication(ConfigParseOptions.defaults().setClassLoader(loader));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config defaultApplication(ConfigParseOptions options) {
/*  531 */     return getConfigLoadingStrategy().parseApplicationConfig(ensureClassLoader(options, "defaultApplication"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void invalidateCaches() {
/*  556 */     ConfigImpl.reloadSystemPropertiesConfig();
/*  557 */     ConfigImpl.reloadEnvVariablesConfig();
/*  558 */     ConfigImpl.reloadEnvVariablesOverridesConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config empty() {
/*  569 */     return empty(null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config empty(String originDescription) {
/*  585 */     return ConfigImpl.emptyConfig(originDescription);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config systemProperties() {
/*  608 */     return ConfigImpl.systemPropertiesAsConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config systemEnvironmentOverrides() {
/*  652 */     return ConfigImpl.envVariablesOverridesAsConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config systemEnvironment() {
/*  670 */     return ConfigImpl.envVariablesAsConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseProperties(Properties properties, ConfigParseOptions options) {
/*  696 */     return Parseable.newProperties(properties, options).parse().toConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseProperties(Properties properties) {
/*  707 */     return parseProperties(properties, ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseReader(Reader reader, ConfigParseOptions options) {
/*  726 */     return Parseable.newReader(reader, options).parse().toConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseReader(Reader reader) {
/*  740 */     return parseReader(reader, ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseURL(URL url, ConfigParseOptions options) {
/*  759 */     return Parseable.newURL(url, options).parse().toConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseURL(URL url) {
/*  773 */     return parseURL(url, ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseFile(File file, ConfigParseOptions options) {
/*  792 */     return Parseable.newFile(file, options).parse().toConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseFile(File file) {
/*  806 */     return parseFile(file, ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseFileAnySyntax(File fileBasename, ConfigParseOptions options) {
/*  844 */     return ConfigImpl.parseFileAnySyntax(fileBasename, options).toConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseFileAnySyntax(File fileBasename) {
/*  856 */     return parseFileAnySyntax(fileBasename, ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseResources(Class<?> klass, String resource, ConfigParseOptions options) {
/*  890 */     return Parseable.newResources(klass, resource, options).parse()
/*  891 */       .toConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseResources(Class<?> klass, String resource) {
/*  908 */     return parseResources(klass, resource, ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseResourcesAnySyntax(Class<?> klass, String resourceBasename, ConfigParseOptions options) {
/*  943 */     return ConfigImpl.parseResourcesAnySyntax(klass, resourceBasename, options)
/*  944 */       .toConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseResourcesAnySyntax(Class<?> klass, String resourceBasename) {
/*  961 */     return parseResourcesAnySyntax(klass, resourceBasename, ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseResources(ClassLoader loader, String resource, ConfigParseOptions options) {
/*  988 */     return parseResources(resource, options.setClassLoader(loader));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseResources(ClassLoader loader, String resource) {
/* 1002 */     return parseResources(loader, resource, ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseResourcesAnySyntax(ClassLoader loader, String resourceBasename, ConfigParseOptions options) {
/* 1030 */     return ConfigImpl.parseResourcesAnySyntax(resourceBasename, options.setClassLoader(loader))
/* 1031 */       .toConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseResourcesAnySyntax(ClassLoader loader, String resourceBasename) {
/* 1047 */     return parseResourcesAnySyntax(loader, resourceBasename, ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseResources(String resource, ConfigParseOptions options) {
/* 1059 */     ConfigParseOptions withLoader = ensureClassLoader(options, "parseResources");
/* 1060 */     return Parseable.newResources(resource, withLoader).parse().toConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseResources(String resource) {
/* 1070 */     return parseResources(resource, ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseResourcesAnySyntax(String resourceBasename, ConfigParseOptions options) {
/* 1082 */     return ConfigImpl.parseResourcesAnySyntax(resourceBasename, options).toConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseResourcesAnySyntax(String resourceBasename) {
/* 1092 */     return parseResourcesAnySyntax(resourceBasename, ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Optional<Config> parseApplicationReplacement() {
/* 1105 */     return parseApplicationReplacement(ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Optional<Config> parseApplicationReplacement(ClassLoader loader) {
/* 1119 */     return parseApplicationReplacement(ConfigParseOptions.defaults().setClassLoader(loader));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Optional<Config> parseApplicationReplacement(ConfigParseOptions parseOptions) {
/* 1132 */     ConfigParseOptions withLoader = ensureClassLoader(parseOptions, "parseApplicationReplacement");
/* 1133 */     ClassLoader loader = withLoader.getClassLoader();
/*      */     
/* 1135 */     int specified = 0;
/*      */ 
/*      */ 
/*      */     
/* 1139 */     String resource = System.getProperty("config.resource");
/* 1140 */     if (resource != null)
/* 1141 */       specified++; 
/* 1142 */     String file = System.getProperty("config.file");
/* 1143 */     if (file != null)
/* 1144 */       specified++; 
/* 1145 */     String url = System.getProperty("config.url");
/* 1146 */     if (url != null) {
/* 1147 */       specified++;
/*      */     }
/* 1149 */     if (specified == 0)
/* 1150 */       return Optional.empty(); 
/* 1151 */     if (specified > 1) {
/* 1152 */       throw new ConfigException.Generic("You set more than one of config.file='" + file + "', config.url='" + url + "', config.resource='" + resource + "'; don't know which one to use!");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1157 */     ConfigParseOptions overrideOptions = parseOptions.setAllowMissing(false);
/* 1158 */     if (resource != null) {
/* 1159 */       if (resource.startsWith("/")) {
/* 1160 */         resource = resource.substring(1);
/*      */       }
/*      */       
/* 1163 */       return Optional.of(parseResources(loader, resource, overrideOptions));
/* 1164 */     }  if (file != null) {
/* 1165 */       return Optional.of(parseFile(new File(file), overrideOptions));
/*      */     }
/*      */     try {
/* 1168 */       return Optional.of(parseURL(new URL(url), overrideOptions));
/* 1169 */     } catch (MalformedURLException e) {
/* 1170 */       throw new ConfigException.Generic("Bad URL in config.url system property: '" + url + "': " + e
/* 1171 */           .getMessage(), e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseString(String s, ConfigParseOptions options) {
/* 1187 */     return Parseable.newString(s, options).parse().toConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseString(String s) {
/* 1197 */     return parseString(s, ConfigParseOptions.defaults());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseMap(Map<String, ? extends Object> values, String originDescription) {
/* 1225 */     return ConfigImpl.fromPathMap(values, originDescription).toConfig();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Config parseMap(Map<String, ? extends Object> values) {
/* 1236 */     return parseMap(values, null);
/*      */   }
/*      */   
/*      */   private static ConfigLoadingStrategy getConfigLoadingStrategy() {
/* 1240 */     String className = System.getProperties().getProperty("config.strategy");
/*      */     
/* 1242 */     if (className != null) {
/*      */       try {
/* 1244 */         return ConfigLoadingStrategy.class.cast(Class.forName(className).newInstance());
/* 1245 */       } catch (Throwable e) {
/* 1246 */         throw new ConfigException.BugOrBroken("Failed to load strategy: " + className, e);
/*      */       } 
/*      */     }
/* 1249 */     return new DefaultConfigLoadingStrategy();
/*      */   }
/*      */ 
/*      */   
/*      */   private static Boolean getOverrideWithEnv() {
/* 1254 */     String overrideWithEnv = System.getProperties().getProperty("config.override_with_env_vars");
/*      */     
/* 1256 */     return Boolean.valueOf(Boolean.parseBoolean(overrideWithEnv));
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\ConfigFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */