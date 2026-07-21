package com.github.benmanes.caffeine.cache;

import java.lang.ref.ReferenceQueue;

final class FSAMW<K, V> extends FSA<K, V> {
  int queueType;
  
  int weight;
  
  int policyWeight;
  
  FSAMW() {}
  
  FSAMW(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    super(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
    this.weight = paramInt;
  }
  
  FSAMW(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    super(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
    this.weight = paramInt;
  }
  
  public int getQueueType() {
    return this.queueType;
  }
  
  public void setQueueType(int paramInt) {
    this.queueType = paramInt;
  }
  
  public int getWeight() {
    return this.weight;
  }
  
  public void setWeight(int paramInt) {
    this.weight = paramInt;
  }
  
  public int getPolicyWeight() {
    return this.policyWeight;
  }
  
  public void setPolicyWeight(int paramInt) {
    this.policyWeight = paramInt;
  }
  
  public Node<K, V> newNode(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    return new FSAMW(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  public Node<K, V> newNode(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    return new FSAMW(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\FSAMW.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */