package com.github.benmanes.caffeine.cache;

public interface Expiry<K, V> {
  long expireAfterCreate(K paramK, V paramV, long paramLong);
  
  long expireAfterUpdate(K paramK, V paramV, long paramLong1, long paramLong2);
  
  long expireAfterRead(K paramK, V paramV, long paramLong1, long paramLong2);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\Expiry.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */