package com.typesafe.config;

import java.util.List;

public interface ConfigList extends List<ConfigValue>, ConfigValue {
  List<Object> unwrapped();
  
  ConfigList withOrigin(ConfigOrigin paramConfigOrigin);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\ConfigList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */