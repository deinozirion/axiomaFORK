package com.github.benmanes.caffeine.cache;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.lang.ref.ReferenceQueue;

class FDAW<K, V> extends FDA<K, V> {
  protected static final VarHandle WRITE_TIME;
  
  volatile long writeTime;
  
  Node<K, V> previousInWriteOrder;
  
  Node<K, V> nextInWriteOrder;
  
  FDAW() {}
  
  FDAW(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    super(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
    WRITE_TIME.set(this, paramLong & 0xFFFFFFFFFFFFFFFEL);
  }
  
  FDAW(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    super(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
    WRITE_TIME.set(this, paramLong & 0xFFFFFFFFFFFFFFFEL);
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
    return WRITE_TIME.getOpaque(this);
  }
  
  public void setVariableTime(long paramLong) {
    WRITE_TIME.setOpaque(this, paramLong);
  }
  
  public boolean casVariableTime(long paramLong1, long paramLong2) {
    return (this.writeTime == paramLong1 && WRITE_TIME.compareAndSet(this, paramLong1, paramLong2));
  }
  
  public final long getWriteTime() {
    return WRITE_TIME.getOpaque(this);
  }
  
  public final void setWriteTime(long paramLong) {
    WRITE_TIME.set(this, paramLong);
  }
  
  public final Node<K, V> getPreviousInWriteOrder() {
    return this.previousInWriteOrder;
  }
  
  public final void setPreviousInWriteOrder(Node<K, V> paramNode) {
    this.previousInWriteOrder = paramNode;
  }
  
  public final Node<K, V> getNextInWriteOrder() {
    return this.nextInWriteOrder;
  }
  
  public final void setNextInWriteOrder(Node<K, V> paramNode) {
    this.nextInWriteOrder = paramNode;
  }
  
  public Node<K, V> newNode(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    return new FDAW(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  public Node<K, V> newNode(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    return new FDAW(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
  
  static {
    MethodHandles.Lookup lookup = MethodHandles.lookup();
    try {
      WRITE_TIME = lookup.findVarHandle(FDAW.class, "writeTime", long.class);
    } catch (ReflectiveOperationException reflectiveOperationException) {
      throw new ExceptionInInitializerError(reflectiveOperationException);
    } 
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\FDAW.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */