package com.github.benmanes.caffeine.cache;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.lang.ref.ReferenceQueue;

class FWA<K, V> extends FW<K, V> {
  protected static final VarHandle ACCESS_TIME;
  
  volatile long accessTime;
  
  Node<K, V> previousInAccessOrder;
  
  Node<K, V> nextInAccessOrder;
  
  FWA() {}
  
  FWA(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    super(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
    ACCESS_TIME.set(this, paramLong);
  }
  
  FWA(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    super(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
    ACCESS_TIME.set(this, paramLong);
  }
  
  public Node<K, V> getPreviousInVariableOrder() {
    return this.previousInAccessOrder;
  }
  
  public void setPreviousInVariableOrder(Node<K, V> paramNode) {
    this.previousInAccessOrder = paramNode;
  }
  
  public Node<K, V> getNextInVariableOrder() {
    return this.nextInAccessOrder;
  }
  
  public void setNextInVariableOrder(Node<K, V> paramNode) {
    this.nextInAccessOrder = paramNode;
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
  
  public final long getAccessTime() {
    return ACCESS_TIME.getOpaque(this);
  }
  
  public final void setAccessTime(long paramLong) {
    ACCESS_TIME.setOpaque(this, paramLong);
  }
  
  public final Node<K, V> getPreviousInAccessOrder() {
    return this.previousInAccessOrder;
  }
  
  public final void setPreviousInAccessOrder(Node<K, V> paramNode) {
    this.previousInAccessOrder = paramNode;
  }
  
  public final Node<K, V> getNextInAccessOrder() {
    return this.nextInAccessOrder;
  }
  
  public final void setNextInAccessOrder(Node<K, V> paramNode) {
    this.nextInAccessOrder = paramNode;
  }
  
  public Node<K, V> newNode(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    return new FWA(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  public Node<K, V> newNode(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    return new FWA(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
  
  static {
    MethodHandles.Lookup lookup = MethodHandles.lookup();
    try {
      ACCESS_TIME = lookup.findVarHandle(FWA.class, "accessTime", long.class);
    } catch (ReflectiveOperationException reflectiveOperationException) {
      throw new ExceptionInInitializerError(reflectiveOperationException);
    } 
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\FWA.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */