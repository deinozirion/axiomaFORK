package com.fasterxml.jackson.axiom.databind.util;

public interface LookupCache<K, V> {
  int size();
  
  V get(Object paramObject);
  
  V put(K paramK, V paramV);
  
  V putIfAbsent(K paramK, V paramV);
  
  void clear();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databin\\util\LookupCache.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */