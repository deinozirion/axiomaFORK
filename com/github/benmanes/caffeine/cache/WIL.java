package com.github.benmanes.caffeine.cache;

class WIL<K, V> extends WI<K, V> {
  final RemovalListener<K, V> removalListener;
  
  WIL(Caffeine<K, V> paramCaffeine, AsyncCacheLoader<? super K, V> paramAsyncCacheLoader, boolean paramBoolean) {
    super(paramCaffeine, paramAsyncCacheLoader, paramBoolean);
    this.removalListener = paramCaffeine.getRemovalListener(paramBoolean);
  }
  
  public final RemovalListener<K, V> removalListener() {
    return this.removalListener;
  }
  
  protected final boolean hasRemovalListener() {
    return true;
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\WIL.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */