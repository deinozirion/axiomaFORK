package com.github.benmanes.caffeine.cache;

class WILSMWAW<K, V> extends WILSMWA<K, V> {
  final WriteOrderDeque<Node<K, V>> writeOrderDeque = new WriteOrderDeque<>();
  
  volatile long expiresAfterWriteNanos;
  
  WILSMWAW(Caffeine<K, V> paramCaffeine, AsyncCacheLoader<? super K, V> paramAsyncCacheLoader, boolean paramBoolean) {
    super(paramCaffeine, paramAsyncCacheLoader, paramBoolean);
    this.expiresAfterWriteNanos = paramCaffeine.getExpiresAfterWriteNanos();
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
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\WILSMWAW.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */