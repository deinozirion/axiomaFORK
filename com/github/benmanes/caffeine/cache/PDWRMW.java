package com.github.benmanes.caffeine.cache;

import java.lang.ref.ReferenceQueue;

final class PDWRMW<K, V> extends PDWR<K, V> {
  int queueType;
  
  int weight;
  
  int policyWeight;
  
  Node<K, V> previousInAccessOrder;
  
  Node<K, V> nextInAccessOrder;
  
  PDWRMW() {}
  
  PDWRMW(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    super(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
    this.weight = paramInt;
  }
  
  PDWRMW(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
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
    return new PDWRMW(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  public Node<K, V> newNode(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    return new PDWRMW(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\PDWRMW.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */