package com.fasterxml.jackson.axiom.core.util;

public interface JacksonFeature {
  boolean enabledByDefault();
  
  int getMask();
  
  boolean enabledIn(int paramInt);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\cor\\util\JacksonFeature.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */