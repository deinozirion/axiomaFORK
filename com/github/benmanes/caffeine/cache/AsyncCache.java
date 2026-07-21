package com.github.benmanes.caffeine.cache;

import com.google.errorprone.annotations.CheckReturnValue;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;
import java.util.function.BiFunction;
import java.util.function.Function;

public interface AsyncCache<K, V> {
  CompletableFuture<V> getIfPresent(K paramK);
  
  CompletableFuture<V> get(K paramK, Function<? super K, ? extends V> paramFunction);
  
  CompletableFuture<V> get(K paramK, BiFunction<? super K, ? super Executor, ? extends CompletableFuture<? extends V>> paramBiFunction);
  
  CompletableFuture<Map<K, V>> getAll(Iterable<? extends K> paramIterable, Function<? super Set<? extends K>, ? extends Map<? extends K, ? extends V>> paramFunction);
  
  CompletableFuture<Map<K, V>> getAll(Iterable<? extends K> paramIterable, BiFunction<? super Set<? extends K>, ? super Executor, ? extends CompletableFuture<? extends Map<? extends K, ? extends V>>> paramBiFunction);
  
  void put(K paramK, CompletableFuture<? extends V> paramCompletableFuture);
  
  @CheckReturnValue
  ConcurrentMap<K, CompletableFuture<V>> asMap();
  
  @CheckReturnValue
  Cache<K, V> synchronous();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\AsyncCache.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */