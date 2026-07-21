package com.github.benmanes.caffeine.cache;

final class WSLAWR<K, V> extends WSLAW<K, V> {
  volatile long refreshAfterWriteNanos;
  
  WSLAWR(Caffeine<K, V> paramCaffeine, AsyncCacheLoader<? super K, V> paramAsyncCacheLoader, boolean paramBoolean) {
    super(paramCaffeine, paramAsyncCacheLoader, paramBoolean);
    this.refreshAfterWriteNanos = paramCaffeine.getRefreshAfterWriteNanos();
  }
  
  protected boolean refreshAfterWrite() {
    return true;
  }
  
  protected long refreshAfterWriteNanos() {
    return this.refreshAfterWriteNanos;
  }
  
  protected void setRefreshAfterWriteNanos(long paramLong) {
    this.refreshAfterWriteNanos = paramLong;
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\WSLAWR.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */