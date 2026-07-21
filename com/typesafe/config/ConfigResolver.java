package com.typesafe.config;

public interface ConfigResolver {
  ConfigValue lookup(String paramString);
  
  ConfigResolver withFallback(ConfigResolver paramConfigResolver);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\ConfigResolver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */