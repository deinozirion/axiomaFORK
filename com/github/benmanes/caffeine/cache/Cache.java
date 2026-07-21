package com.github.benmanes.caffeine.cache;

import com.github.benmanes.caffeine.cache.stats.CacheStats;
import com.google.errorprone.annotations.CheckReturnValue;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;

public interface Cache<K, V> {
  V getIfPresent(K paramK);
  
  V get(K paramK, Function<? super K, ? extends V> paramFunction);
  
  Map<K, V> getAllPresent(Iterable<? extends K> paramIterable);
  
  Map<K, V> getAll(Iterable<? extends K> paramIterable, Function<? super Set<? extends K>, ? extends Map<? extends K, ? extends V>> paramFunction);
  
  void put(K paramK, V paramV);
  
  void putAll(Map<? extends K, ? extends V> paramMap);
  
  void invalidate(K paramK);
  
  void invalidateAll(Iterable<? extends K> paramIterable);
  
  void invalidateAll();
  
  @CheckReturnValue
  long estimatedSize();
  
  @CheckReturnValue
  CacheStats stats();
  
  @CheckReturnValue
  ConcurrentMap<K, V> asMap();
  
  void cleanUp();
  
  @CheckReturnValue
  Policy<K, V> policy();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\Cache.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */