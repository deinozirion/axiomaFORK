package com.github.benmanes.caffeine.cache;

import com.github.benmanes.caffeine.cache.stats.StatsCounter;

class WILS<K, V> extends WIL<K, V> {
  final StatsCounter statsCounter;
  
  WILS(Caffeine<K, V> paramCaffeine, AsyncCacheLoader<? super K, V> paramAsyncCacheLoader, boolean paramBoolean) {
    super(paramCaffeine, paramAsyncCacheLoader, paramBoolean);
    this.statsCounter = paramCaffeine.getStatsCounterSupplier().get();
  }
  
  public final boolean isRecordingStats() {
    return true;
  }
  
  public final Ticker statsTicker() {
    return Ticker.systemTicker();
  }
  
  public final StatsCounter statsCounter() {
    return this.statsCounter;
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\WILS.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */