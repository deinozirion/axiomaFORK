package com.github.benmanes.caffeine.cache;

final class SSLSMSR<K, V> extends SSLSMS<K, V> {
  final Ticker ticker;
  
  volatile long refreshAfterWriteNanos;
  
  SSLSMSR(Caffeine<K, V> paramCaffeine, AsyncCacheLoader<? super K, V> paramAsyncCacheLoader, boolean paramBoolean) {
    super(paramCaffeine, paramAsyncCacheLoader, paramBoolean);
    this.ticker = paramCaffeine.getTicker();
    this.refreshAfterWriteNanos = paramCaffeine.getRefreshAfterWriteNanos();
  }
  
  public Ticker expirationTicker() {
    return this.ticker;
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


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\SSLSMSR.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */