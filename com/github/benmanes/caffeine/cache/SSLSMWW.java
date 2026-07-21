package com.github.benmanes.caffeine.cache;

class SSLSMWW<K, V> extends SSLSMW<K, V> {
  final Ticker ticker;
  
  final WriteOrderDeque<Node<K, V>> writeOrderDeque;
  
  volatile long expiresAfterWriteNanos;
  
  final Pacer pacer;
  
  SSLSMWW(Caffeine<K, V> paramCaffeine, AsyncCacheLoader<? super K, V> paramAsyncCacheLoader, boolean paramBoolean) {
    super(paramCaffeine, paramAsyncCacheLoader, paramBoolean);
    this.ticker = paramCaffeine.getTicker();
    this.writeOrderDeque = new WriteOrderDeque<>();
    this.expiresAfterWriteNanos = paramCaffeine.getExpiresAfterWriteNanos();
    this.pacer = (paramCaffeine.getScheduler() == Scheduler.disabledScheduler()) ? null : new Pacer(paramCaffeine.getScheduler());
  }
  
  public final Ticker expirationTicker() {
    return this.ticker;
  }
  
  protected final WriteOrderDeque<Node<K, V>> writeOrderDeque() {
    return this.writeOrderDeque;
  }
  
  protected final boolean expiresAfterWrite() {
    return true;
  }
  
  protected final long expiresAfterWriteNanos() {
    return this.expiresAfterWriteNanos;
  }
  
  protected final void setExpiresAfterWriteNanos(long paramLong) {
    this.expiresAfterWriteNanos = paramLong;
  }
  
  public final Pacer pacer() {
    return this.pacer;
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\SSLSMWW.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */