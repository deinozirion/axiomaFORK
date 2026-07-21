package com.github.benmanes.caffeine.cache;

import java.lang.ref.ReferenceQueue;

class PWAWR<K, V> extends PWAW<K, V> {
  PWAWR() {}
  
  PWAWR(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    super(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  PWAWR(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    super(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
  
  public Node<K, V> getPreviousInVariableOrder() {
    return this.previousInWriteOrder;
  }
  
  public void setPreviousInVariableOrder(Node<K, V> paramNode) {
    this.previousInWriteOrder = paramNode;
  }
  
  public Node<K, V> getNextInVariableOrder() {
    return this.nextInWriteOrder;
  }
  
  public void setNextInVariableOrder(Node<K, V> paramNode) {
    this.nextInWriteOrder = paramNode;
  }
  
  public long getVariableTime() {
    return ACCESS_TIME.getOpaque(this);
  }
  
  public void setVariableTime(long paramLong) {
    ACCESS_TIME.setOpaque(this, paramLong);
  }
  
  public boolean casVariableTime(long paramLong1, long paramLong2) {
    return (this.accessTime == paramLong1 && ACCESS_TIME.compareAndSet(this, paramLong1, paramLong2));
  }
  
  public final boolean casWriteTime(long paramLong1, long paramLong2) {
    return (this.writeTime == paramLong1 && WRITE_TIME.compareAndSet(this, paramLong1, paramLong2));
  }
  
  public Node<K, V> newNode(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    return new PWAWR(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  public Node<K, V> newNode(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    return new PWAWR(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\PWAWR.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */