package com.github.benmanes.caffeine.cache;

class SSLSA<K, V> extends SSLS<K, V> {
  final Ticker ticker;
  
  final AccessOrderDeque<Node<K, V>> accessOrderWindowDeque;
  
  final Expiry<K, V> expiry;
  
  final TimerWheel<K, V> timerWheel;
  
  volatile long expiresAfterAccessNanos;
  
  final Pacer pacer;
  
  SSLSA(Caffeine<K, V> paramCaffeine, AsyncCacheLoader<? super K, V> paramAsyncCacheLoader, boolean paramBoolean) {
    super(paramCaffeine, paramAsyncCacheLoader, paramBoolean);
    this.ticker = paramCaffeine.getTicker();
    this.accessOrderWindowDeque = (paramCaffeine.evicts() || paramCaffeine.expiresAfterAccess()) ? new AccessOrderDeque<>() : null;
    this.expiry = paramCaffeine.getExpiry(this.isAsync);
    this.timerWheel = paramCaffeine.expiresVariable() ? new TimerWheel<>() : null;
    this.expiresAfterAccessNanos = paramCaffeine.getExpiresAfterAccessNanos();
    this.pacer = (paramCaffeine.getScheduler() == Scheduler.disabledScheduler()) ? null : new Pacer(paramCaffeine.getScheduler());
  }
  
  public final Ticker expirationTicker() {
    return this.ticker;
  }
  
  protected final AccessOrderDeque<Node<K, V>> accessOrderWindowDeque() {
    return this.accessOrderWindowDeque;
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


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\SSLSA.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */