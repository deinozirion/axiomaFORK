package com.github.benmanes.caffeine.cache;

import java.lang.ref.ReferenceQueue;

class WI<K, V> extends BoundedLocalCache<K, V> {
  final ReferenceQueue<K> keyReferenceQueue = new ReferenceQueue<>();
  
  final ReferenceQueue<V> valueReferenceQueue = new ReferenceQueue<>();
  
  WI(Caffeine<K, V> paramCaffeine, AsyncCacheLoader<? super K, V> paramAsyncCacheLoader, boolean paramBoolean) {
    super(paramCaffeine, (AsyncCacheLoader)paramAsyncCacheLoader, paramBoolean);
  }
  
  protected final ReferenceQueue<K> keyReferenceQueue() {
    return this.keyReferenceQueue;
  }
  
  protected final boolean collectKeys() {
    return true;
  }
  
  protected final ReferenceQueue<V> valueReferenceQueue() {
    return this.valueReferenceQueue;
  }
  
  protected final boolean collectValues() {
    return true;
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\WI.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */