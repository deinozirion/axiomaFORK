package com.typesafe.config;

import java.util.Map;

public interface ConfigObject extends ConfigValue, Map<String, ConfigValue> {
  Config toConfig();
  
  Map<String, Object> unwrapped();
  
  ConfigObject withFallback(ConfigMergeable paramConfigMergeable);
  
  ConfigValue get(Object paramObject);
  
  ConfigObject withOnlyKey(String paramString);
  
  ConfigObject withoutKey(String paramString);
  
  ConfigObject withValue(String paramString, ConfigValue paramConfigValue);
  
  ConfigObject withOrigin(ConfigOrigin paramConfigOrigin);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\ConfigObject.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */