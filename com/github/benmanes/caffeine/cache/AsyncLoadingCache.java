package com.github.benmanes.caffeine.cache;

import com.google.errorprone.annotations.CheckReturnValue;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public interface AsyncLoadingCache<K, V> extends AsyncCache<K, V> {
  CompletableFuture<V> get(K paramK);
  
  CompletableFuture<Map<K, V>> getAll(Iterable<? extends K> paramIterable);
  
  @CheckReturnValue
  LoadingCache<K, V> synchronous();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\AsyncLoadingCache.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */