package com.github.benmanes.caffeine.cache;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public interface LoadingCache<K, V> extends Cache<K, V> {
  V get(K paramK);
  
  Map<K, V> getAll(Iterable<? extends K> paramIterable);
  
  CompletableFuture<V> refresh(K paramK);
  
  CompletableFuture<Map<K, V>> refreshAll(Iterable<? extends K> paramIterable);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\LoadingCache.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */