package com.typesafe.config;

public interface ConfigIncludeContext {
  ConfigParseable relativeTo(String paramString);
  
  ConfigParseOptions parseOptions();
  
  ConfigIncludeContext setParseOptions(ConfigParseOptions paramConfigParseOptions);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\ConfigIncludeContext.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */