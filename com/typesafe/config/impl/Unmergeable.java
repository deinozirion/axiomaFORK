package com.typesafe.config.impl;

import java.util.Collection;

interface Unmergeable {
  Collection<? extends AbstractConfigValue> unmergedValues();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\Unmergeable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */