package com.typesafe.config.impl;

import com.typesafe.config.ConfigValue;

interface Container extends ConfigValue {
  AbstractConfigValue replaceChild(AbstractConfigValue paramAbstractConfigValue1, AbstractConfigValue paramAbstractConfigValue2);
  
  boolean hasDescendant(AbstractConfigValue paramAbstractConfigValue);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\Container.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */