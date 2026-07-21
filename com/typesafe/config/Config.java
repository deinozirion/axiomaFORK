package com.typesafe.config;

import java.time.Duration;
import java.time.Period;
import java.time.temporal.TemporalAmount;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public interface Config extends ConfigMergeable {
  ConfigObject root();
  
  ConfigOrigin origin();
  
  Config withFallback(ConfigMergeable paramConfigMergeable);
  
  Config resolve();
  
  Config resolve(ConfigResolveOptions paramConfigResolveOptions);
  
  boolean isResolved();
  
  Config resolveWith(Config paramConfig);
  
  Config resolveWith(Config paramConfig, ConfigResolveOptions paramConfigResolveOptions);
  
  void checkValid(Config paramConfig, String... paramVarArgs);
  
  boolean hasPath(String paramString);
  
  boolean hasPathOrNull(String paramString);
  
  boolean isEmpty();
  
  Set<Map.Entry<String, ConfigValue>> entrySet();
  
  boolean getIsNull(String paramString);
  
  boolean getBoolean(String paramString);
  
  Number getNumber(String paramString);
  
  int getInt(String paramString);
  
  long getLong(String paramString);
  
  double getDouble(String paramString);
  
  String getString(String paramString);
  
  <T extends Enum<T>> T getEnum(Class<T> paramClass, String paramString);
  
  ConfigObject getObject(String paramString);
  
  Config getConfig(String paramString);
  
  Object getAnyRef(String paramString);
  
  ConfigValue getValue(String paramString);
  
  Long getBytes(String paramString);
  
  ConfigMemorySize getMemorySize(String paramString);
  
  @Deprecated
  Long getMilliseconds(String paramString);
  
  @Deprecated
  Long getNanoseconds(String paramString);
  
  long getDuration(String paramString, TimeUnit paramTimeUnit);
  
  Duration getDuration(String paramString);
  
  Period getPeriod(String paramString);
  
  TemporalAmount getTemporal(String paramString);
  
  ConfigList getList(String paramString);
  
  List<Boolean> getBooleanList(String paramString);
  
  List<Number> getNumberList(String paramString);
  
  List<Integer> getIntList(String paramString);
  
  List<Long> getLongList(String paramString);
  
  List<Double> getDoubleList(String paramString);
  
  List<String> getStringList(String paramString);
  
  <T extends Enum<T>> List<T> getEnumList(Class<T> paramClass, String paramString);
  
  List<? extends ConfigObject> getObjectList(String paramString);
  
  List<? extends Config> getConfigList(String paramString);
  
  List<? extends Object> getAnyRefList(String paramString);
  
  List<Long> getBytesList(String paramString);
  
  List<ConfigMemorySize> getMemorySizeList(String paramString);
  
  @Deprecated
  List<Long> getMillisecondsList(String paramString);
  
  @Deprecated
  List<Long> getNanosecondsList(String paramString);
  
  List<Long> getDurationList(String paramString, TimeUnit paramTimeUnit);
  
  List<Duration> getDurationList(String paramString);
  
  Config withOnlyPath(String paramString);
  
  Config withoutPath(String paramString);
  
  Config atPath(String paramString);
  
  Config atKey(String paramString);
  
  Config withValue(String paramString, ConfigValue paramConfigValue);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\Config.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */