package com.github.benmanes.caffeine.cache;

import java.lang.ref.ReferenceQueue;

final class PDAWMS<K, V> extends PDAW<K, V> {
  int queueType;
  
  PDAWMS() {}
  
  PDAWMS(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    super(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  PDAWMS(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    super(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
  
  public int getQueueType() {
    return this.queueType;
  }
  
  public void setQueueType(int paramInt) {
    this.queueType = paramInt;
  }
  
  public Node<K, V> newNode(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    return new PDAWMS(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  public Node<K, V> newNode(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    return new PDAWMS(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\PDAWMS.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */