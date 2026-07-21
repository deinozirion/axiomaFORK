/*      */ package com.typesafe.config.impl;
/*      */ 
/*      */ import com.typesafe.config.Config;
/*      */ import com.typesafe.config.ConfigException;
/*      */ import com.typesafe.config.ConfigList;
/*      */ import com.typesafe.config.ConfigMemorySize;
/*      */ import com.typesafe.config.ConfigMergeable;
/*      */ import com.typesafe.config.ConfigObject;
/*      */ import com.typesafe.config.ConfigOrigin;
/*      */ import com.typesafe.config.ConfigResolveOptions;
/*      */ import com.typesafe.config.ConfigValue;
/*      */ import com.typesafe.config.ConfigValueType;
/*      */ import java.io.ObjectStreamException;
/*      */ import java.io.Serializable;
/*      */ import java.math.BigDecimal;
/*      */ import java.math.BigInteger;
/*      */ import java.time.DateTimeException;
/*      */ import java.time.Duration;
/*      */ import java.time.Period;
/*      */ import java.time.temporal.ChronoUnit;
/*      */ import java.time.temporal.TemporalAmount;
/*      */ import java.util.AbstractMap;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.HashSet;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Set;
/*      */ import java.util.concurrent.TimeUnit;
/*      */ import java.util.stream.Collectors;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ final class SimpleConfig
/*      */   implements Config, MergeableValue, Serializable
/*      */ {
/*      */   private static final long serialVersionUID = 1L;
/*      */   private final AbstractConfigObject object;
/*      */   
/*      */   SimpleConfig(AbstractConfigObject object) {
/*   49 */     this.object = object;
/*      */   }
/*      */ 
/*      */   
/*      */   public AbstractConfigObject root() {
/*   54 */     return this.object;
/*      */   }
/*      */ 
/*      */   
/*      */   public ConfigOrigin origin() {
/*   59 */     return this.object.origin();
/*      */   }
/*      */ 
/*      */   
/*      */   public SimpleConfig resolve() {
/*   64 */     return resolve(ConfigResolveOptions.defaults());
/*      */   }
/*      */ 
/*      */   
/*      */   public SimpleConfig resolve(ConfigResolveOptions options) {
/*   69 */     return resolveWith(this, options);
/*      */   }
/*      */ 
/*      */   
/*      */   public SimpleConfig resolveWith(Config source) {
/*   74 */     return resolveWith(source, ConfigResolveOptions.defaults());
/*      */   }
/*      */ 
/*      */   
/*      */   public SimpleConfig resolveWith(Config source, ConfigResolveOptions options) {
/*   79 */     AbstractConfigValue resolved = ResolveContext.resolve(this.object, ((SimpleConfig)source).object, options);
/*      */     
/*   81 */     if (resolved == this.object) {
/*   82 */       return this;
/*      */     }
/*   84 */     return new SimpleConfig((AbstractConfigObject)resolved);
/*      */   }
/*      */   private ConfigValue hasPathPeek(String pathExpression) {
/*      */     ConfigValue peeked;
/*   88 */     Path path = Path.newPath(pathExpression);
/*      */     
/*      */     try {
/*   91 */       peeked = this.object.peekPath(path);
/*   92 */     } catch (com.typesafe.config.ConfigException.NotResolved e) {
/*   93 */       throw ConfigImpl.improveNotResolved(path, e);
/*      */     } 
/*   95 */     return peeked;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasPath(String pathExpression) {
/*  100 */     ConfigValue peeked = hasPathPeek(pathExpression);
/*  101 */     return (peeked != null && peeked.valueType() != ConfigValueType.NULL);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasPathOrNull(String path) {
/*  106 */     ConfigValue peeked = hasPathPeek(path);
/*  107 */     return (peeked != null);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isEmpty() {
/*  112 */     return this.object.isEmpty();
/*      */   }
/*      */ 
/*      */   
/*      */   private static void findPaths(Set<Map.Entry<String, ConfigValue>> entries, Path parent, AbstractConfigObject obj) {
/*  117 */     for (Map.Entry<String, ConfigValue> entry : (Iterable<Map.Entry<String, ConfigValue>>)obj.entrySet()) {
/*  118 */       String elem = entry.getKey();
/*  119 */       ConfigValue v = entry.getValue();
/*  120 */       Path path = Path.newKey(elem);
/*  121 */       if (parent != null)
/*  122 */         path = path.prepend(parent); 
/*  123 */       if (v instanceof AbstractConfigObject) {
/*  124 */         findPaths(entries, path, (AbstractConfigObject)v); continue;
/*  125 */       }  if (v instanceof ConfigNull) {
/*      */         continue;
/*      */       }
/*  128 */       entries.add(new AbstractMap.SimpleImmutableEntry<>(path.render(), v));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Set<Map.Entry<String, ConfigValue>> entrySet() {
/*  135 */     Set<Map.Entry<String, ConfigValue>> entries = new HashSet<>();
/*  136 */     findPaths(entries, null, this.object);
/*  137 */     return entries;
/*      */   }
/*      */   
/*      */   private static AbstractConfigValue throwIfNull(AbstractConfigValue v, ConfigValueType expected, Path originalPath) {
/*  141 */     if (v.valueType() == ConfigValueType.NULL) {
/*  142 */       throw new ConfigException.Null(v.origin(), originalPath.render(), (expected != null) ? expected
/*  143 */           .name() : null);
/*      */     }
/*  145 */     return v;
/*      */   }
/*      */ 
/*      */   
/*      */   private static AbstractConfigValue findKey(AbstractConfigObject self, String key, ConfigValueType expected, Path originalPath) {
/*  150 */     return throwIfNull(findKeyOrNull(self, key, expected, originalPath), expected, originalPath);
/*      */   }
/*      */ 
/*      */   
/*      */   private static AbstractConfigValue findKeyOrNull(AbstractConfigObject self, String key, ConfigValueType expected, Path originalPath) {
/*  155 */     AbstractConfigValue v = self.peekAssumingResolved(key, originalPath);
/*  156 */     if (v == null) {
/*  157 */       throw new ConfigException.Missing(self.origin(), originalPath.render());
/*      */     }
/*  159 */     if (expected != null) {
/*  160 */       v = DefaultTransformer.transform(v, expected);
/*      */     }
/*  162 */     if (expected != null && v.valueType() != expected && v.valueType() != ConfigValueType.NULL) {
/*  163 */       throw new ConfigException.WrongType(v.origin(), originalPath.render(), expected.name(), v
/*  164 */           .valueType().name());
/*      */     }
/*  166 */     return v;
/*      */   }
/*      */ 
/*      */   
/*      */   private static AbstractConfigValue findOrNull(AbstractConfigObject self, Path path, ConfigValueType expected, Path originalPath) {
/*      */     try {
/*  172 */       String key = path.first();
/*  173 */       Path next = path.remainder();
/*  174 */       if (next == null) {
/*  175 */         return findKeyOrNull(self, key, expected, originalPath);
/*      */       }
/*  177 */       AbstractConfigObject o = (AbstractConfigObject)findKey(self, key, ConfigValueType.OBJECT, originalPath
/*      */           
/*  179 */           .subPath(0, originalPath.length() - next.length()));
/*  180 */       assert o != null;
/*  181 */       return findOrNull(o, next, expected, originalPath);
/*      */     }
/*  183 */     catch (com.typesafe.config.ConfigException.NotResolved e) {
/*  184 */       throw ConfigImpl.improveNotResolved(path, e);
/*      */     } 
/*      */   }
/*      */   
/*      */   AbstractConfigValue find(Path pathExpression, ConfigValueType expected, Path originalPath) {
/*  189 */     return throwIfNull(findOrNull(this.object, pathExpression, expected, originalPath), expected, originalPath);
/*      */   }
/*      */   
/*      */   AbstractConfigValue find(String pathExpression, ConfigValueType expected) {
/*  193 */     Path path = Path.newPath(pathExpression);
/*  194 */     return find(path, expected, path);
/*      */   }
/*      */   
/*      */   private AbstractConfigValue findOrNull(Path pathExpression, ConfigValueType expected, Path originalPath) {
/*  198 */     return findOrNull(this.object, pathExpression, expected, originalPath);
/*      */   }
/*      */   
/*      */   private AbstractConfigValue findOrNull(String pathExpression, ConfigValueType expected) {
/*  202 */     Path path = Path.newPath(pathExpression);
/*  203 */     return findOrNull(path, expected, path);
/*      */   }
/*      */ 
/*      */   
/*      */   public AbstractConfigValue getValue(String path) {
/*  208 */     return find(path, null);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getIsNull(String path) {
/*  213 */     AbstractConfigValue v = findOrNull(path, null);
/*  214 */     return (v.valueType() == ConfigValueType.NULL);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getBoolean(String path) {
/*  219 */     ConfigValue v = find(path, ConfigValueType.BOOLEAN);
/*  220 */     return ((Boolean)v.unwrapped()).booleanValue();
/*      */   }
/*      */   
/*      */   private ConfigNumber getConfigNumber(String path) {
/*  224 */     ConfigValue v = find(path, ConfigValueType.NUMBER);
/*  225 */     return (ConfigNumber)v;
/*      */   }
/*      */ 
/*      */   
/*      */   public Number getNumber(String path) {
/*  230 */     return getConfigNumber(path).unwrapped();
/*      */   }
/*      */ 
/*      */   
/*      */   public int getInt(String path) {
/*  235 */     ConfigNumber n = getConfigNumber(path);
/*  236 */     return n.intValueRangeChecked(path);
/*      */   }
/*      */ 
/*      */   
/*      */   public long getLong(String path) {
/*  241 */     return getNumber(path).longValue();
/*      */   }
/*      */ 
/*      */   
/*      */   public double getDouble(String path) {
/*  246 */     return getNumber(path).doubleValue();
/*      */   }
/*      */ 
/*      */   
/*      */   public String getString(String path) {
/*  251 */     ConfigValue v = find(path, ConfigValueType.STRING);
/*  252 */     return (String)v.unwrapped();
/*      */   }
/*      */ 
/*      */   
/*      */   public <T extends Enum<T>> T getEnum(Class<T> enumClass, String path) {
/*  257 */     ConfigValue v = find(path, ConfigValueType.STRING);
/*  258 */     return getEnumValue(path, enumClass, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public ConfigList getList(String path) {
/*  263 */     AbstractConfigValue v = find(path, ConfigValueType.LIST);
/*  264 */     return (ConfigList)v;
/*      */   }
/*      */ 
/*      */   
/*      */   public AbstractConfigObject getObject(String path) {
/*  269 */     AbstractConfigObject obj = (AbstractConfigObject)find(path, ConfigValueType.OBJECT);
/*  270 */     return obj;
/*      */   }
/*      */ 
/*      */   
/*      */   public SimpleConfig getConfig(String path) {
/*  275 */     return getObject(path).toConfig();
/*      */   }
/*      */ 
/*      */   
/*      */   public Object getAnyRef(String path) {
/*  280 */     ConfigValue v = find(path, null);
/*  281 */     return v.unwrapped();
/*      */   }
/*      */ 
/*      */   
/*      */   public Long getBytes(String path) {
/*  286 */     BigInteger bytes = getBytesBigInteger(path);
/*  287 */     ConfigValue v = find(path, ConfigValueType.STRING);
/*  288 */     return toLong(bytes, v.origin(), path);
/*      */   }
/*      */   
/*      */   private BigInteger getBytesBigInteger(String path) {
/*      */     BigInteger bytes;
/*  293 */     ConfigValue v = find(path, ConfigValueType.STRING);
/*      */     try {
/*  295 */       bytes = BigInteger.valueOf(getLong(path));
/*  296 */     } catch (com.typesafe.config.ConfigException.WrongType e) {
/*  297 */       bytes = parseBytes((String)v.unwrapped(), v
/*  298 */           .origin(), path);
/*      */     } 
/*  300 */     if (bytes.signum() < 0) {
/*  301 */       throw new ConfigException.BadValue(v.origin(), path, "Attempt to construct memory size with negative number: " + bytes);
/*      */     }
/*  303 */     return bytes;
/*      */   }
/*      */   
/*      */   private List<BigInteger> getBytesListBigInteger(String path) {
/*  307 */     List<BigInteger> result = new ArrayList<>();
/*  308 */     ConfigList configList = getList(path);
/*      */     
/*  310 */     for (ConfigValue v : configList) {
/*      */       BigInteger bytes;
/*  312 */       if (v.valueType() == ConfigValueType.NUMBER) {
/*  313 */         bytes = BigInteger.valueOf(((Number)v.unwrapped()).longValue());
/*  314 */       } else if (v.valueType() == ConfigValueType.STRING) {
/*  315 */         String s = (String)v.unwrapped();
/*  316 */         bytes = parseBytes(s, v.origin(), path);
/*      */       } else {
/*  318 */         throw new ConfigException.WrongType(v.origin(), path, "memory size string or number of bytes", v
/*  319 */             .valueType()
/*  320 */             .name());
/*      */       } 
/*  322 */       if (bytes.signum() < 0) {
/*  323 */         throw new ConfigException.BadValue(v.origin(), path, "Attempt to construct ConfigMemorySize with negative number: " + bytes);
/*      */       }
/*      */       
/*  326 */       result.add(bytes);
/*      */     } 
/*  328 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public ConfigMemorySize getMemorySize(String path) {
/*  333 */     return ConfigMemorySize.ofBytes(getBytesBigInteger(path));
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public Long getMilliseconds(String path) {
/*  339 */     return Long.valueOf(getDuration(path, TimeUnit.MILLISECONDS));
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public Long getNanoseconds(String path) {
/*  345 */     return Long.valueOf(getDuration(path, TimeUnit.NANOSECONDS));
/*      */   }
/*      */ 
/*      */   
/*      */   public long getDuration(String path, TimeUnit unit) {
/*  350 */     ConfigValue v = find(path, ConfigValueType.STRING);
/*  351 */     long result = unit.convert(
/*  352 */         parseDuration((String)v.unwrapped(), v.origin(), path), TimeUnit.NANOSECONDS);
/*      */     
/*  354 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public Duration getDuration(String path) {
/*  359 */     ConfigValue v = find(path, ConfigValueType.STRING);
/*  360 */     long nanos = parseDuration((String)v.unwrapped(), v.origin(), path);
/*  361 */     return Duration.ofNanos(nanos);
/*      */   }
/*      */ 
/*      */   
/*      */   public Period getPeriod(String path) {
/*  366 */     ConfigValue v = find(path, ConfigValueType.STRING);
/*  367 */     return parsePeriod((String)v.unwrapped(), v.origin(), path);
/*      */   }
/*      */ 
/*      */   
/*      */   public TemporalAmount getTemporal(String path) {
/*      */     try {
/*  373 */       return getDuration(path);
/*  374 */     } catch (com.typesafe.config.ConfigException.BadValue e) {
/*  375 */       return getPeriod(path);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private <T> List<T> getHomogeneousUnwrappedList(String path, ConfigValueType expected) {
/*  382 */     List<T> l = new ArrayList<>();
/*  383 */     ConfigList configList = getList(path);
/*  384 */     for (ConfigValue cv : configList) {
/*      */       
/*  386 */       AbstractConfigValue v = (AbstractConfigValue)cv;
/*  387 */       if (expected != null) {
/*  388 */         v = DefaultTransformer.transform(v, expected);
/*      */       }
/*  390 */       if (v.valueType() != expected)
/*  391 */         throw new ConfigException.WrongType(v.origin(), path, "list of " + expected
/*  392 */             .name(), "list of " + v
/*  393 */             .valueType().name()); 
/*  394 */       l.add((T)v.unwrapped());
/*      */     } 
/*  396 */     return l;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Boolean> getBooleanList(String path) {
/*  401 */     return getHomogeneousUnwrappedList(path, ConfigValueType.BOOLEAN);
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Number> getNumberList(String path) {
/*  406 */     return getHomogeneousUnwrappedList(path, ConfigValueType.NUMBER);
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Integer> getIntList(String path) {
/*  411 */     List<Integer> l = new ArrayList<>();
/*  412 */     List<AbstractConfigValue> numbers = getHomogeneousWrappedList(path, ConfigValueType.NUMBER);
/*  413 */     for (AbstractConfigValue v : numbers) {
/*  414 */       l.add(Integer.valueOf(((ConfigNumber)v).intValueRangeChecked(path)));
/*      */     }
/*  416 */     return l;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Long> getLongList(String path) {
/*  421 */     List<Long> l = new ArrayList<>();
/*  422 */     List<Number> numbers = getNumberList(path);
/*  423 */     for (Number n : numbers) {
/*  424 */       l.add(Long.valueOf(n.longValue()));
/*      */     }
/*  426 */     return l;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Double> getDoubleList(String path) {
/*  431 */     List<Double> l = new ArrayList<>();
/*  432 */     List<Number> numbers = getNumberList(path);
/*  433 */     for (Number n : numbers) {
/*  434 */       l.add(Double.valueOf(n.doubleValue()));
/*      */     }
/*  436 */     return l;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<String> getStringList(String path) {
/*  441 */     return getHomogeneousUnwrappedList(path, ConfigValueType.STRING);
/*      */   }
/*      */ 
/*      */   
/*      */   public <T extends Enum<T>> List<T> getEnumList(Class<T> enumClass, String path) {
/*  446 */     List<ConfigString> enumNames = getHomogeneousWrappedList(path, ConfigValueType.STRING);
/*  447 */     List<T> enumList = new ArrayList<>();
/*  448 */     for (ConfigString enumName : enumNames) {
/*  449 */       enumList.add(getEnumValue(path, enumClass, enumName));
/*      */     }
/*  451 */     return enumList;
/*      */   }
/*      */   
/*      */   private <T extends Enum<T>> T getEnumValue(String path, Class<T> enumClass, ConfigValue enumConfigValue) {
/*  455 */     String enumName = (String)enumConfigValue.unwrapped();
/*      */     try {
/*  457 */       return Enum.valueOf(enumClass, enumName);
/*  458 */     } catch (IllegalArgumentException e) {
/*  459 */       List<String> enumNames = new ArrayList<>();
/*  460 */       Enum[] enumConstants = (Enum[])enumClass.getEnumConstants();
/*  461 */       if (enumConstants != null) {
/*  462 */         for (Enum enumConstant : enumConstants) {
/*  463 */           enumNames.add(enumConstant.name());
/*      */         }
/*      */       }
/*  466 */       throw new ConfigException.BadValue(enumConfigValue
/*  467 */           .origin(), path, 
/*  468 */           String.format("The enum class %s has no constant of the name '%s' (should be one of %s.)", new Object[] {
/*  469 */               enumClass.getSimpleName(), enumName, enumNames
/*      */             }));
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private <T extends ConfigValue> List<T> getHomogeneousWrappedList(String path, ConfigValueType expected) {
/*  476 */     List<T> l = new ArrayList<>();
/*  477 */     ConfigList configList = getList(path);
/*  478 */     for (ConfigValue cv : configList) {
/*      */       
/*  480 */       AbstractConfigValue v = (AbstractConfigValue)cv;
/*  481 */       if (expected != null) {
/*  482 */         v = DefaultTransformer.transform(v, expected);
/*      */       }
/*  484 */       if (v.valueType() != expected)
/*  485 */         throw new ConfigException.WrongType(v.origin(), path, "list of " + expected
/*  486 */             .name(), "list of " + v
/*  487 */             .valueType().name()); 
/*  488 */       l.add((T)v);
/*      */     } 
/*  490 */     return l;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<ConfigObject> getObjectList(String path) {
/*  495 */     return getHomogeneousWrappedList(path, ConfigValueType.OBJECT);
/*      */   }
/*      */ 
/*      */   
/*      */   public List<? extends Config> getConfigList(String path) {
/*  500 */     List<ConfigObject> objects = getObjectList(path);
/*  501 */     List<Config> l = new ArrayList<>();
/*  502 */     for (ConfigObject o : objects) {
/*  503 */       l.add(o.toConfig());
/*      */     }
/*  505 */     return l;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<? extends Object> getAnyRefList(String path) {
/*  510 */     List<Object> l = new ArrayList();
/*  511 */     ConfigList configList = getList(path);
/*  512 */     for (ConfigValue v : configList) {
/*  513 */       l.add(v.unwrapped());
/*      */     }
/*  515 */     return l;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Long> getBytesList(String path) {
/*  520 */     ConfigValue v = find(path, ConfigValueType.LIST);
/*  521 */     return (List<Long>)getBytesListBigInteger(path).stream()
/*  522 */       .map(bytes -> toLong(bytes, v.origin(), path))
/*  523 */       .collect(Collectors.toList());
/*      */   }
/*      */ 
/*      */   
/*      */   private Long toLong(BigInteger value, ConfigOrigin originForException, String pathForException) {
/*  528 */     if (value.bitLength() < 64) {
/*  529 */       return Long.valueOf(value.longValue());
/*      */     }
/*  531 */     throw new ConfigException.BadValue(originForException, pathForException, "size-in-bytes value is out of range for a 64-bit long: '" + value + "'");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<ConfigMemorySize> getMemorySizeList(String path) {
/*  538 */     return (List<ConfigMemorySize>)getBytesListBigInteger(path).stream()
/*  539 */       .map(ConfigMemorySize::ofBytes)
/*  540 */       .collect(Collectors.toList());
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Long> getDurationList(String path, TimeUnit unit) {
/*  545 */     List<Long> l = new ArrayList<>();
/*  546 */     ConfigList configList = getList(path);
/*  547 */     for (ConfigValue v : configList) {
/*  548 */       if (v.valueType() == ConfigValueType.NUMBER) {
/*  549 */         Long n = Long.valueOf(unit.convert(((Number)v
/*  550 */               .unwrapped()).longValue(), TimeUnit.MILLISECONDS));
/*      */         
/*  552 */         l.add(n); continue;
/*  553 */       }  if (v.valueType() == ConfigValueType.STRING) {
/*  554 */         String s = (String)v.unwrapped();
/*  555 */         Long n = Long.valueOf(unit.convert(
/*  556 */               parseDuration(s, v.origin(), path), TimeUnit.NANOSECONDS));
/*      */         
/*  558 */         l.add(n); continue;
/*      */       } 
/*  560 */       throw new ConfigException.WrongType(v.origin(), path, "duration string or number of milliseconds", v
/*      */           
/*  562 */           .valueType().name());
/*      */     } 
/*      */     
/*  565 */     return l;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Duration> getDurationList(String path) {
/*  570 */     List<Long> l = getDurationList(path, TimeUnit.NANOSECONDS);
/*  571 */     List<Duration> builder = new ArrayList<>(l.size());
/*  572 */     for (Long value : l) {
/*  573 */       builder.add(Duration.ofNanos(value.longValue()));
/*      */     }
/*  575 */     return builder;
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public List<Long> getMillisecondsList(String path) {
/*  581 */     return getDurationList(path, TimeUnit.MILLISECONDS);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public List<Long> getNanosecondsList(String path) {
/*  587 */     return getDurationList(path, TimeUnit.NANOSECONDS);
/*      */   }
/*      */ 
/*      */   
/*      */   public AbstractConfigObject toFallbackValue() {
/*  592 */     return this.object;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SimpleConfig withFallback(ConfigMergeable other) {
/*  599 */     return this.object.withFallback(other).toConfig();
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean equals(Object other) {
/*  604 */     if (other instanceof SimpleConfig) {
/*  605 */       return this.object.equals(((SimpleConfig)other).object);
/*      */     }
/*  607 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final int hashCode() {
/*  616 */     return 41 * this.object.hashCode();
/*      */   }
/*      */ 
/*      */   
/*      */   public String toString() {
/*  621 */     return "Config(" + this.object.toString() + ")";
/*      */   }
/*      */   
/*      */   private static String getUnits(String s) {
/*  625 */     int i = s.length() - 1;
/*  626 */     while (i >= 0) {
/*  627 */       char c = s.charAt(i);
/*  628 */       if (!Character.isLetter(c))
/*      */         break; 
/*  630 */       i--;
/*      */     } 
/*  632 */     return s.substring(i + 1);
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
/*      */   public static Period parsePeriod(String input, ConfigOrigin originForException, String pathForException) {
/*      */     ChronoUnit units;
/*  653 */     String s = ConfigImplUtil.unicodeTrim(input);
/*  654 */     String originalUnitString = getUnits(s);
/*  655 */     String unitString = originalUnitString;
/*  656 */     String numberString = ConfigImplUtil.unicodeTrim(s.substring(0, s.length() - unitString
/*  657 */           .length()));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  662 */     if (numberString.length() == 0) {
/*  663 */       throw new ConfigException.BadValue(originForException, pathForException, "No number in period value '" + input + "'");
/*      */     }
/*      */ 
/*      */     
/*  667 */     if (unitString.length() > 2 && !unitString.endsWith("s")) {
/*  668 */       unitString = unitString + "s";
/*      */     }
/*      */     
/*  671 */     if (unitString.equals("") || unitString.equals("d") || unitString.equals("days")) {
/*  672 */       units = ChronoUnit.DAYS;
/*      */     }
/*  674 */     else if (unitString.equals("w") || unitString.equals("weeks")) {
/*  675 */       units = ChronoUnit.WEEKS;
/*      */     }
/*  677 */     else if (unitString.equals("m") || unitString.equals("mo") || unitString.equals("months")) {
/*  678 */       units = ChronoUnit.MONTHS;
/*      */     }
/*  680 */     else if (unitString.equals("y") || unitString.equals("years")) {
/*  681 */       units = ChronoUnit.YEARS;
/*      */     } else {
/*      */       
/*  684 */       throw new ConfigException.BadValue(originForException, pathForException, "Could not parse time unit '" + originalUnitString + "' (try d, w, mo, y)");
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  691 */       return periodOf(Integer.parseInt(numberString), units);
/*  692 */     } catch (NumberFormatException e) {
/*  693 */       throw new ConfigException.BadValue(originForException, pathForException, "Could not parse duration number '" + numberString + "'");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static Period periodOf(int n, ChronoUnit unit) {
/*  701 */     if (unit.isTimeBased()) {
/*  702 */       throw new DateTimeException(unit + " cannot be converted to a java.time.Period");
/*      */     }
/*      */     
/*  705 */     switch (unit) {
/*      */       case DAYS:
/*  707 */         return Period.ofDays(n);
/*      */       case WEEKS:
/*  709 */         return Period.ofWeeks(n);
/*      */       case MONTHS:
/*  711 */         return Period.ofMonths(n);
/*      */       case YEARS:
/*  713 */         return Period.ofYears(n);
/*      */     } 
/*  715 */     throw new DateTimeException(unit + " cannot be converted to a java.time.Period");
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
/*      */   public static long parseDuration(String input, ConfigOrigin originForException, String pathForException) {
/*  737 */     String s = ConfigImplUtil.unicodeTrim(input);
/*  738 */     String originalUnitString = getUnits(s);
/*  739 */     String unitString = originalUnitString;
/*  740 */     String numberString = ConfigImplUtil.unicodeTrim(s.substring(0, s.length() - unitString
/*  741 */           .length()));
/*  742 */     TimeUnit units = null;
/*      */ 
/*      */ 
/*      */     
/*  746 */     if (numberString.length() == 0) {
/*  747 */       throw new ConfigException.BadValue(originForException, pathForException, "No number in duration value '" + input + "'");
/*      */     }
/*      */ 
/*      */     
/*  751 */     if (unitString.length() > 2 && !unitString.endsWith("s")) {
/*  752 */       unitString = unitString + "s";
/*      */     }
/*      */     
/*  755 */     if (unitString.equals("") || unitString.equals("ms") || unitString.equals("millis") || unitString
/*  756 */       .equals("milliseconds")) {
/*  757 */       units = TimeUnit.MILLISECONDS;
/*  758 */     } else if (unitString.equals("us") || unitString.equals("micros") || unitString.equals("microseconds")) {
/*  759 */       units = TimeUnit.MICROSECONDS;
/*  760 */     } else if (unitString.equals("ns") || unitString.equals("nanos") || unitString.equals("nanoseconds")) {
/*  761 */       units = TimeUnit.NANOSECONDS;
/*  762 */     } else if (unitString.equals("d") || unitString.equals("days")) {
/*  763 */       units = TimeUnit.DAYS;
/*  764 */     } else if (unitString.equals("h") || unitString.equals("hours")) {
/*  765 */       units = TimeUnit.HOURS;
/*  766 */     } else if (unitString.equals("s") || unitString.equals("seconds")) {
/*  767 */       units = TimeUnit.SECONDS;
/*  768 */     } else if (unitString.equals("m") || unitString.equals("minutes")) {
/*  769 */       units = TimeUnit.MINUTES;
/*      */     } else {
/*  771 */       throw new ConfigException.BadValue(originForException, pathForException, "Could not parse time unit '" + originalUnitString + "' (try ns, us, ms, s, m, h, d)");
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  781 */       if (numberString.matches("[+-]?[0-9]+")) {
/*  782 */         return units.toNanos(Long.parseLong(numberString));
/*      */       }
/*  784 */       long nanosInUnit = units.toNanos(1L);
/*  785 */       return (long)(Double.parseDouble(numberString) * nanosInUnit);
/*      */     }
/*  787 */     catch (NumberFormatException e) {
/*  788 */       throw new ConfigException.BadValue(originForException, pathForException, "Could not parse duration number '" + numberString + "'");
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private enum MemoryUnit
/*      */   {
/*  795 */     BYTES("", 1024, 0),
/*      */     
/*  797 */     KILOBYTES("kilo", 1000, 1),
/*  798 */     MEGABYTES("mega", 1000, 2),
/*  799 */     GIGABYTES("giga", 1000, 3),
/*  800 */     TERABYTES("tera", 1000, 4),
/*  801 */     PETABYTES("peta", 1000, 5),
/*  802 */     EXABYTES("exa", 1000, 6),
/*  803 */     ZETTABYTES("zetta", 1000, 7),
/*  804 */     YOTTABYTES("yotta", 1000, 8),
/*      */     
/*  806 */     KIBIBYTES("kibi", 1024, 1),
/*  807 */     MEBIBYTES("mebi", 1024, 2),
/*  808 */     GIBIBYTES("gibi", 1024, 3),
/*  809 */     TEBIBYTES("tebi", 1024, 4),
/*  810 */     PEBIBYTES("pebi", 1024, 5),
/*  811 */     EXBIBYTES("exbi", 1024, 6),
/*  812 */     ZEBIBYTES("zebi", 1024, 7),
/*  813 */     YOBIBYTES("yobi", 1024, 8);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     final String prefix;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     final int powerOf;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     final int power;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     final BigInteger bytes;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  858 */     private static Map<String, MemoryUnit> unitsMap = makeUnitsMap();
/*      */     MemoryUnit(String prefix, int powerOf, int power) { this.prefix = prefix; this.powerOf = powerOf; this.power = power; this.bytes = BigInteger.valueOf(powerOf).pow(power); }
/*      */     private static Map<String, MemoryUnit> makeUnitsMap() { Map<String, MemoryUnit> map = new HashMap<>(); for (MemoryUnit unit : values()) { map.put(unit.prefix + "byte", unit); map.put(unit.prefix + "bytes", unit); if (unit.prefix.length() == 0) { map.put("b", unit); map.put("B", unit); map.put("", unit); } else { String first = unit.prefix.substring(0, 1); String firstUpper = first.toUpperCase(); if (unit.powerOf == 1024) { map.put(first, unit); map.put(firstUpper, unit); map.put(firstUpper + "i", unit); map.put(firstUpper + "iB", unit); } else if (unit.powerOf == 1000) { if (unit.power == 1) { map.put(first + "B", unit); } else { map.put(firstUpper + "B", unit); }  } else { throw new RuntimeException("broken MemoryUnit enum"); }  }  }
/*  861 */        return map; } static MemoryUnit parseUnit(String unit) { return unitsMap.get(unit); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     static {
/*      */     
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static BigInteger parseBytes(String input, ConfigOrigin originForException, String pathForException) {
/*  883 */     String s = ConfigImplUtil.unicodeTrim(input);
/*  884 */     String unitString = getUnits(s);
/*  885 */     String numberString = ConfigImplUtil.unicodeTrim(s.substring(0, s
/*  886 */           .length() - unitString.length()));
/*      */ 
/*      */ 
/*      */     
/*  890 */     if (numberString.length() == 0) {
/*  891 */       throw new ConfigException.BadValue(originForException, pathForException, "No number in size-in-bytes value '" + input + "'");
/*      */     }
/*      */ 
/*      */     
/*  895 */     MemoryUnit units = MemoryUnit.parseUnit(unitString);
/*      */     
/*  897 */     if (units == null) {
/*  898 */       throw new ConfigException.BadValue(originForException, pathForException, "Could not parse size-in-bytes unit '" + unitString + "' (try k, K, kB, KiB, kilobytes, kibibytes)");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*      */       BigInteger result;
/*      */ 
/*      */       
/*  907 */       if (numberString.matches("[0-9]+")) {
/*  908 */         result = units.bytes.multiply(new BigInteger(numberString));
/*      */       } else {
/*  910 */         BigDecimal resultDecimal = (new BigDecimal(units.bytes)).multiply(new BigDecimal(numberString));
/*  911 */         result = resultDecimal.toBigInteger();
/*      */       } 
/*  913 */       return result;
/*  914 */     } catch (NumberFormatException e) {
/*  915 */       throw new ConfigException.BadValue(originForException, pathForException, "Could not parse size-in-bytes number '" + numberString + "'");
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private AbstractConfigValue peekPath(Path path) {
/*  921 */     return root().peekPath(path);
/*      */   }
/*      */ 
/*      */   
/*      */   private static void addProblem(List<ConfigException.ValidationProblem> accumulator, Path path, ConfigOrigin origin, String problem) {
/*  926 */     accumulator.add(new ConfigException.ValidationProblem(path.render(), origin, problem));
/*      */   }
/*      */   
/*      */   private static String getDesc(ConfigValueType type) {
/*  930 */     return type.name().toLowerCase();
/*      */   }
/*      */   
/*      */   private static String getDesc(ConfigValue refValue) {
/*  934 */     if (refValue instanceof AbstractConfigObject) {
/*  935 */       AbstractConfigObject obj = (AbstractConfigObject)refValue;
/*  936 */       if (!obj.isEmpty()) {
/*  937 */         return "object with keys " + obj.keySet();
/*      */       }
/*  939 */       return getDesc(refValue.valueType());
/*      */     } 
/*  941 */     return getDesc(refValue.valueType());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static void addMissing(List<ConfigException.ValidationProblem> accumulator, String refDesc, Path path, ConfigOrigin origin) {
/*  947 */     addProblem(accumulator, path, origin, "No setting at '" + path.render() + "', expecting: " + refDesc);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static void addMissing(List<ConfigException.ValidationProblem> accumulator, ConfigValue refValue, Path path, ConfigOrigin origin) {
/*  953 */     addMissing(accumulator, getDesc(refValue), path, origin);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   static void addMissing(List<ConfigException.ValidationProblem> accumulator, ConfigValueType refType, Path path, ConfigOrigin origin) {
/*  959 */     addMissing(accumulator, getDesc(refType), path, origin);
/*      */   }
/*      */ 
/*      */   
/*      */   private static void addWrongType(List<ConfigException.ValidationProblem> accumulator, String refDesc, AbstractConfigValue actual, Path path) {
/*  964 */     addProblem(accumulator, path, actual.origin(), "Wrong value type at '" + path.render() + "', expecting: " + refDesc + " but got: " + 
/*      */         
/*  966 */         getDesc(actual));
/*      */   }
/*      */ 
/*      */   
/*      */   private static void addWrongType(List<ConfigException.ValidationProblem> accumulator, ConfigValue refValue, AbstractConfigValue actual, Path path) {
/*  971 */     addWrongType(accumulator, getDesc(refValue), actual, path);
/*      */   }
/*      */ 
/*      */   
/*      */   private static void addWrongType(List<ConfigException.ValidationProblem> accumulator, ConfigValueType refType, AbstractConfigValue actual, Path path) {
/*  976 */     addWrongType(accumulator, getDesc(refType), actual, path);
/*      */   }
/*      */   
/*      */   private static boolean couldBeNull(AbstractConfigValue v) {
/*  980 */     return 
/*  981 */       (DefaultTransformer.transform(v, ConfigValueType.NULL).valueType() == ConfigValueType.NULL);
/*      */   }
/*      */   
/*      */   private static boolean haveCompatibleTypes(ConfigValue reference, AbstractConfigValue value) {
/*  985 */     if (couldBeNull((AbstractConfigValue)reference))
/*      */     {
/*  987 */       return true;
/*      */     }
/*  989 */     return haveCompatibleTypes(reference.valueType(), value);
/*      */   }
/*      */ 
/*      */   
/*      */   private static boolean haveCompatibleTypes(ConfigValueType referenceType, AbstractConfigValue value) {
/*  994 */     if (referenceType == ConfigValueType.NULL || couldBeNull(value))
/*      */     {
/*  996 */       return true; } 
/*  997 */     if (referenceType == ConfigValueType.OBJECT) {
/*  998 */       if (value instanceof AbstractConfigObject) {
/*  999 */         return true;
/*      */       }
/* 1001 */       return false;
/*      */     } 
/* 1003 */     if (referenceType == ConfigValueType.LIST) {
/*      */       
/* 1005 */       if (value instanceof SimpleConfigList || value instanceof SimpleConfigObject) {
/* 1006 */         return true;
/*      */       }
/* 1008 */       return false;
/*      */     } 
/* 1010 */     if (referenceType == ConfigValueType.STRING)
/*      */     {
/*      */ 
/*      */       
/* 1014 */       return true; } 
/* 1015 */     if (value instanceof ConfigString)
/*      */     {
/* 1017 */       return true;
/*      */     }
/* 1019 */     if (referenceType == value.valueType()) {
/* 1020 */       return true;
/*      */     }
/* 1022 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void checkValidObject(Path path, AbstractConfigObject reference, AbstractConfigObject value, List<ConfigException.ValidationProblem> accumulator) {
/* 1031 */     for (Map.Entry<String, ConfigValue> entry : (Iterable<Map.Entry<String, ConfigValue>>)reference.entrySet()) {
/* 1032 */       Path childPath; String key = entry.getKey();
/*      */ 
/*      */       
/* 1035 */       if (path != null) {
/* 1036 */         childPath = Path.newKey(key).prepend(path);
/*      */       } else {
/* 1038 */         childPath = Path.newKey(key);
/*      */       } 
/* 1040 */       AbstractConfigValue v = value.get(key);
/* 1041 */       if (v == null) {
/* 1042 */         addMissing(accumulator, entry.getValue(), childPath, value.origin()); continue;
/*      */       } 
/* 1044 */       checkValid(childPath, entry.getValue(), v, accumulator);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static void checkListCompatibility(Path path, SimpleConfigList listRef, SimpleConfigList listValue, List<ConfigException.ValidationProblem> accumulator) {
/* 1051 */     if (!listRef.isEmpty() && !listValue.isEmpty()) {
/*      */ 
/*      */       
/* 1054 */       AbstractConfigValue refElement = listRef.get(0);
/* 1055 */       for (ConfigValue elem : listValue) {
/* 1056 */         AbstractConfigValue e = (AbstractConfigValue)elem;
/* 1057 */         if (!haveCompatibleTypes(refElement, e)) {
/* 1058 */           addProblem(accumulator, path, e.origin(), "List at '" + path.render() + "' contains wrong value type, expecting list of " + 
/*      */               
/* 1060 */               getDesc(refElement) + " but got element of type " + getDesc(e));
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static void checkValid(Path path, ConfigValueType referenceType, AbstractConfigValue value, List<ConfigException.ValidationProblem> accumulator) {
/* 1071 */     if (haveCompatibleTypes(referenceType, value)) {
/* 1072 */       if (referenceType == ConfigValueType.LIST && value instanceof SimpleConfigObject) {
/*      */         
/* 1074 */         AbstractConfigValue listValue = DefaultTransformer.transform(value, ConfigValueType.LIST);
/*      */         
/* 1076 */         if (!(listValue instanceof SimpleConfigList))
/* 1077 */           addWrongType(accumulator, referenceType, value, path); 
/*      */       } 
/*      */     } else {
/* 1080 */       addWrongType(accumulator, referenceType, value, path);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void checkValid(Path path, ConfigValue reference, AbstractConfigValue value, List<ConfigException.ValidationProblem> accumulator) {
/* 1089 */     if (haveCompatibleTypes(reference, value))
/* 1090 */     { if (reference instanceof AbstractConfigObject && value instanceof AbstractConfigObject) {
/* 1091 */         checkValidObject(path, (AbstractConfigObject)reference, (AbstractConfigObject)value, accumulator);
/*      */       }
/* 1093 */       else if (reference instanceof SimpleConfigList && value instanceof SimpleConfigList) {
/* 1094 */         SimpleConfigList listRef = (SimpleConfigList)reference;
/* 1095 */         SimpleConfigList listValue = (SimpleConfigList)value;
/* 1096 */         checkListCompatibility(path, listRef, listValue, accumulator);
/* 1097 */       } else if (reference instanceof SimpleConfigList && value instanceof SimpleConfigObject) {
/*      */         
/* 1099 */         SimpleConfigList listRef = (SimpleConfigList)reference;
/* 1100 */         AbstractConfigValue listValue = DefaultTransformer.transform(value, ConfigValueType.LIST);
/*      */         
/* 1102 */         if (listValue instanceof SimpleConfigList) {
/* 1103 */           checkListCompatibility(path, listRef, (SimpleConfigList)listValue, accumulator);
/*      */         } else {
/* 1105 */           addWrongType(accumulator, reference, value, path);
/*      */         } 
/*      */       }  }
/* 1108 */     else { addWrongType(accumulator, reference, value, path); }
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isResolved() {
/* 1114 */     return (root().resolveStatus() == ResolveStatus.RESOLVED);
/*      */   }
/*      */ 
/*      */   
/*      */   public void checkValid(Config reference, String... restrictToPaths) {
/* 1119 */     SimpleConfig ref = (SimpleConfig)reference;
/*      */ 
/*      */     
/* 1122 */     if (ref.root().resolveStatus() != ResolveStatus.RESOLVED) {
/* 1123 */       throw new ConfigException.BugOrBroken("do not call checkValid() with an unresolved reference config, call Config#resolve(), see Config#resolve() API docs");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1128 */     if (root().resolveStatus() != ResolveStatus.RESOLVED) {
/* 1129 */       throw new ConfigException.NotResolved("need to Config#resolve() each config before using it, see the API docs for Config#resolve()");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1134 */     List<ConfigException.ValidationProblem> problems = new ArrayList<>();
/*      */     
/* 1136 */     if (restrictToPaths.length == 0) {
/* 1137 */       checkValidObject(null, ref.root(), root(), problems);
/*      */     } else {
/* 1139 */       for (String p : restrictToPaths) {
/* 1140 */         Path path = Path.newPath(p);
/* 1141 */         AbstractConfigValue refValue = ref.peekPath(path);
/* 1142 */         if (refValue != null) {
/* 1143 */           AbstractConfigValue child = peekPath(path);
/* 1144 */           if (child != null) {
/* 1145 */             checkValid(path, refValue, child, problems);
/*      */           } else {
/* 1147 */             addMissing(problems, refValue, path, origin());
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1153 */     if (!problems.isEmpty()) {
/* 1154 */       throw new ConfigException.ValidationFailed(problems);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public SimpleConfig withOnlyPath(String pathExpression) {
/* 1160 */     Path path = Path.newPath(pathExpression);
/* 1161 */     return new SimpleConfig(root().withOnlyPath(path));
/*      */   }
/*      */ 
/*      */   
/*      */   public SimpleConfig withoutPath(String pathExpression) {
/* 1166 */     Path path = Path.newPath(pathExpression);
/* 1167 */     return new SimpleConfig(root().withoutPath(path));
/*      */   }
/*      */ 
/*      */   
/*      */   public SimpleConfig withValue(String pathExpression, ConfigValue v) {
/* 1172 */     Path path = Path.newPath(pathExpression);
/* 1173 */     return new SimpleConfig(root().withValue(path, v));
/*      */   }
/*      */   
/*      */   SimpleConfig atKey(ConfigOrigin origin, String key) {
/* 1177 */     return root().atKey(origin, key);
/*      */   }
/*      */ 
/*      */   
/*      */   public SimpleConfig atKey(String key) {
/* 1182 */     return root().atKey(key);
/*      */   }
/*      */ 
/*      */   
/*      */   public Config atPath(String path) {
/* 1187 */     return root().atPath(path);
/*      */   }
/*      */ 
/*      */   
/*      */   private Object writeReplace() throws ObjectStreamException {
/* 1192 */     return new SerializedConfigValue(this);
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\SimpleConfig.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */