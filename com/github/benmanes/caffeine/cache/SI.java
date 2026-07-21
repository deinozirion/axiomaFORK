package com.github.benmanes.caffeine.cache;

import java.lang.ref.ReferenceQueue;

class SI<K, V> extends BoundedLocalCache<K, V> {
  final ReferenceQueue<V> valueReferenceQueue = new ReferenceQueue<>();
  
  SI(Caffeine<K, V> paramCaffeine, AsyncCacheLoader<? super K, V> paramAsyncCacheLoader, boolean paramBoolean) {
    super(paramCaffeine, (AsyncCacheLoader)paramAsyncCacheLoader, paramBoolean);
  }
  
  protected final ReferenceQueue<V> valueReferenceQueue() {
    return this.valueReferenceQueue;
  }
  
  protected final boolean collectValues() {
    return true;
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\SI.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */