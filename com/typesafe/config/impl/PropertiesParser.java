/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import java.io.IOException;
/*     */ import java.io.Reader;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Properties;
/*     */ import java.util.Set;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class PropertiesParser
/*     */ {
/*     */   static AbstractConfigObject parse(Reader reader, ConfigOrigin origin) throws IOException {
/*  24 */     Properties props = new Properties();
/*  25 */     props.load(reader);
/*  26 */     return fromProperties(origin, props);
/*     */   }
/*     */   
/*     */   static String lastElement(String path) {
/*  30 */     int i = path.lastIndexOf('.');
/*  31 */     if (i < 0) {
/*  32 */       return path;
/*     */     }
/*  34 */     return path.substring(i + 1);
/*     */   }
/*     */   
/*     */   static String exceptLastElement(String path) {
/*  38 */     int i = path.lastIndexOf('.');
/*  39 */     if (i < 0) {
/*  40 */       return null;
/*     */     }
/*  42 */     return path.substring(0, i);
/*     */   }
/*     */   
/*     */   static Path pathFromPropertyKey(String key) {
/*  46 */     String last = lastElement(key);
/*  47 */     String exceptLast = exceptLastElement(key);
/*  48 */     Path path = new Path(last, null);
/*  49 */     while (exceptLast != null) {
/*  50 */       last = lastElement(exceptLast);
/*  51 */       exceptLast = exceptLastElement(exceptLast);
/*  52 */       path = new Path(last, path);
/*     */     } 
/*  54 */     return path;
/*     */   }
/*     */ 
/*     */   
/*     */   static AbstractConfigObject fromProperties(ConfigOrigin origin, Properties props) {
/*  59 */     return fromEntrySet(origin, props.entrySet());
/*     */   }
/*     */   
/*     */   private static <K, V> AbstractConfigObject fromEntrySet(ConfigOrigin origin, Set<Map.Entry<K, V>> entries) {
/*  63 */     Map<Path, Object> pathMap = getPathMap(entries);
/*  64 */     return fromPathMap(origin, pathMap, true);
/*     */   }
/*     */   
/*     */   private static <K, V> Map<Path, Object> getPathMap(Set<Map.Entry<K, V>> entries) {
/*  68 */     Map<Path, Object> pathMap = new HashMap<>();
/*  69 */     for (Map.Entry<K, V> entry : entries) {
/*  70 */       Object key = entry.getKey();
/*  71 */       if (key instanceof String) {
/*  72 */         Path path = pathFromPropertyKey((String)key);
/*  73 */         pathMap.put(path, entry.getValue());
/*     */       } 
/*     */     } 
/*  76 */     return pathMap;
/*     */   }
/*     */   
/*     */   static AbstractConfigObject fromStringMap(ConfigOrigin origin, Map<String, String> stringMap) {
/*  80 */     return fromEntrySet(origin, stringMap.entrySet());
/*     */   }
/*     */ 
/*     */   
/*     */   static AbstractConfigObject fromPathMap(ConfigOrigin origin, Map<?, ?> pathExpressionMap) {
/*  85 */     Map<Path, Object> pathMap = new HashMap<>();
/*  86 */     for (Map.Entry<?, ?> entry : pathExpressionMap.entrySet()) {
/*  87 */       Object keyObj = entry.getKey();
/*  88 */       if (!(keyObj instanceof String)) {
/*  89 */         throw new ConfigException.BugOrBroken("Map has a non-string as a key, expecting a path expression as a String");
/*     */       }
/*     */       
/*  92 */       Path path = Path.newPath((String)keyObj);
/*  93 */       pathMap.put(path, entry.getValue());
/*     */     } 
/*  95 */     return fromPathMap(origin, pathMap, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static AbstractConfigObject fromPathMap(ConfigOrigin origin, Map<Path, Object> pathMap, boolean convertedFromProperties) {
/* 104 */     Set<Path> scopePaths = new HashSet<>();
/* 105 */     Set<Path> valuePaths = new HashSet<>();
/* 106 */     for (Path path : pathMap.keySet()) {
/*     */       
/* 108 */       valuePaths.add(path);
/*     */ 
/*     */       
/* 111 */       Path next = path.parent();
/* 112 */       while (next != null) {
/* 113 */         scopePaths.add(next);
/* 114 */         next = next.parent();
/*     */       } 
/*     */     } 
/*     */     
/* 118 */     if (convertedFromProperties) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 123 */       valuePaths.removeAll(scopePaths);
/*     */     } else {
/*     */       
/* 126 */       for (Path path : valuePaths) {
/* 127 */         if (scopePaths.contains(path)) {
/* 128 */           throw new ConfigException.BugOrBroken("In the map, path '" + path
/*     */               
/* 130 */               .render() + "' occurs as both the parent object of a value and as a value. Because Map has no defined ordering, this is a broken situation.");
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 140 */     Map<String, AbstractConfigValue> root = new HashMap<>();
/* 141 */     Map<Path, Map<String, AbstractConfigValue>> scopes = new HashMap<>();
/*     */     
/* 143 */     for (Path path : scopePaths) {
/* 144 */       Map<String, AbstractConfigValue> scope = new HashMap<>();
/* 145 */       scopes.put(path, scope);
/*     */     } 
/*     */ 
/*     */     
/* 149 */     for (Path path : valuePaths) {
/* 150 */       AbstractConfigValue value; Path parentPath = path.parent();
/*     */       
/* 152 */       Map<String, AbstractConfigValue> parent = (parentPath != null) ? scopes.get(parentPath) : root;
/*     */       
/* 154 */       String last = path.last();
/* 155 */       Object rawValue = pathMap.get(path);
/*     */       
/* 157 */       if (convertedFromProperties) {
/* 158 */         if (rawValue instanceof String) {
/* 159 */           value = new ConfigString.Quoted(origin, (String)rawValue);
/*     */         } else {
/*     */           
/* 162 */           value = null;
/*     */         } 
/*     */       } else {
/* 165 */         value = ConfigImpl.fromAnyRef(pathMap.get(path), origin, FromMapMode.KEYS_ARE_PATHS);
/*     */       } 
/*     */       
/* 168 */       if (value != null) {
/* 169 */         parent.put(last, value);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 176 */     List<Path> sortedScopePaths = new ArrayList<>();
/* 177 */     sortedScopePaths.addAll(scopePaths);
/*     */     
/* 179 */     Collections.sort(sortedScopePaths, new Comparator<Path>()
/*     */         {
/*     */ 
/*     */           
/*     */           public int compare(Path a, Path b)
/*     */           {
/* 185 */             return b.length() - a.length();
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 194 */     for (Path scopePath : sortedScopePaths) {
/* 195 */       Map<String, AbstractConfigValue> scope = scopes.get(scopePath);
/*     */       
/* 197 */       Path parentPath = scopePath.parent();
/*     */       
/* 199 */       Map<String, AbstractConfigValue> parent = (parentPath != null) ? scopes.get(parentPath) : root;
/*     */       
/* 201 */       AbstractConfigObject o = new SimpleConfigObject(origin, scope, ResolveStatus.RESOLVED, false);
/*     */       
/* 203 */       parent.put(scopePath.last(), o);
/*     */     } 
/*     */ 
/*     */     
/* 207 */     return new SimpleConfigObject(origin, root, ResolveStatus.RESOLVED, false);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\PropertiesParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */