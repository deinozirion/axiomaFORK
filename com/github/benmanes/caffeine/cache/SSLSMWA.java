package com.github.benmanes.caffeine.cache;

class SSLSMWA<K, V> extends SSLSMW<K, V> {
  final Ticker ticker;
  
  final Expiry<K, V> expiry;
  
  final TimerWheel<K, V> timerWheel;
  
  volatile long expiresAfterAccessNanos;
  
  final Pacer pacer;
  
  SSLSMWA(Caffeine<K, V> paramCaffeine, AsyncCacheLoader<? super K, V> paramAsyncCacheLoader, boolean paramBoolean) {
    super(paramCaffeine, paramAsyncCacheLoader, paramBoolean);
    this.ticker = paramCaffeine.getTicker();
    this.expiry = paramCaffeine.getExpiry(this.isAsync);
    this.timerWheel = paramCaffeine.expiresVariable() ? new TimerWheel<>() : null;
    this.expiresAfterAccessNanos = paramCaffeine.getExpiresAfterAccessNanos();
    this.pacer = (paramCaffeine.getScheduler() == Scheduler.disabledScheduler()) ? null : new Pacer(paramCaffeine.getScheduler());
  }
  
  public final Ticker expirationTicker() {
    return this.ticker;
  }
  
  protected boolean fastpath() {
    return false;
  }
  
  protected final boolean expiresVariable() {
    return (this.timerWheel != null);
  }
  
  public final Expiry<K, V> expiry() {
    return this.expiry;
  }
  
  protected final TimerWheel<K, V> timerWheel() {
    return this.timerWheel;
  }
  
  protected final boolean expiresAfterAccess() {
    return (this.timerWheel == null);
  }
  
  protected final long expiresAfterAccessNanos() {
    return this.expiresAfterAccessNanos;
  }
  
  protected final void setExpiresAfterAccessNanos(long paramLong) {
    this.expiresAfterAccessNanos = paramLong;
  }
  
  public final Pacer pacer() {
    return this.pacer;
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\SSLSMWA.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */