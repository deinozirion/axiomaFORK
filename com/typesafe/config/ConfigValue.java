package com.typesafe.config;

public interface ConfigValue extends ConfigMergeable {
  ConfigOrigin origin();
  
  ConfigValueType valueType();
  
  Object unwrapped();
  
  String render();
  
  String render(ConfigRenderOptions paramConfigRenderOptions);
  
  ConfigValue withFallback(ConfigMergeable paramConfigMergeable);
  
  Config atPath(String paramString);
  
  Config atKey(String paramString);
  
  ConfigValue withOrigin(ConfigOrigin paramConfigOrigin);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\ConfigValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */