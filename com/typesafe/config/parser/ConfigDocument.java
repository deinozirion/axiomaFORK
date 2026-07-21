package com.typesafe.config.parser;

import com.typesafe.config.ConfigValue;

public interface ConfigDocument {
  ConfigDocument withValueText(String paramString1, String paramString2);
  
  ConfigDocument withValue(String paramString, ConfigValue paramConfigValue);
  
  ConfigDocument withoutPath(String paramString);
  
  boolean hasPath(String paramString);
  
  String render();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\parser\ConfigDocument.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */