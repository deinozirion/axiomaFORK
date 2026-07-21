package com.github.benmanes.caffeine.cache;

import java.lang.ref.ReferenceQueue;

class FWWR<K, V> extends FWW<K, V> {
  FWWR() {}
  
  FWWR(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    super(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  FWWR(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    super(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
  
  public final boolean casWriteTime(long paramLong1, long paramLong2) {
    return (this.writeTime == paramLong1 && WRITE_TIME.compareAndSet(this, paramLong1, paramLong2));
  }
  
  public Node<K, V> newNode(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    return new FWWR(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  public Node<K, V> newNode(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    return new FWWR(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\FWWR.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */