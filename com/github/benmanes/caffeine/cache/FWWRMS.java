package com.github.benmanes.caffeine.cache;

import java.lang.ref.ReferenceQueue;

final class FWWRMS<K, V> extends FWWR<K, V> {
  int queueType;
  
  Node<K, V> previousInAccessOrder;
  
  Node<K, V> nextInAccessOrder;
  
  FWWRMS() {}
  
  FWWRMS(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    super(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  FWWRMS(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    super(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
  
  public int getQueueType() {
    return this.queueType;
  }
  
  public void setQueueType(int paramInt) {
    this.queueType = paramInt;
  }
  
  public Node<K, V> getPreviousInAccessOrder() {
    return this.previousInAccessOrder;
  }
  
  public void setPreviousInAccessOrder(Node<K, V> paramNode) {
    this.previousInAccessOrder = paramNode;
  }
  
  public Node<K, V> getNextInAccessOrder() {
    return this.nextInAccessOrder;
  }
  
  public void setNextInAccessOrder(Node<K, V> paramNode) {
    this.nextInAccessOrder = paramNode;
  }
  
  public Node<K, V> newNode(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    return new FWWRMS(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  public Node<K, V> newNode(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    return new FWWRMS(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\FWWRMS.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */