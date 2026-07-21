package com.github.benmanes.caffeine.cache;

@FunctionalInterface
public interface RemovalListener<K, V> {
  void onRemoval(K paramK, V paramV, RemovalCause paramRemovalCause);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\RemovalListener.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */