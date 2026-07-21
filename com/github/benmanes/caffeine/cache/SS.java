package com.github.benmanes.caffeine.cache;

class SS<K, V> extends BoundedLocalCache<K, V> {
  SS(Caffeine<K, V> paramCaffeine, AsyncCacheLoader<? super K, V> paramAsyncCacheLoader, boolean paramBoolean) {
    super(paramCaffeine, (AsyncCacheLoader)paramAsyncCacheLoader, paramBoolean);
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\SS.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */