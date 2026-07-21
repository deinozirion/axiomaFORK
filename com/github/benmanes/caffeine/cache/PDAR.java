package com.github.benmanes.caffeine.cache;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.lang.ref.ReferenceQueue;

class PDAR<K, V> extends PDA<K, V> {
  protected static final VarHandle WRITE_TIME;
  
  volatile long writeTime;
  
  PDAR() {}
  
  PDAR(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    super(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
    WRITE_TIME.set(this, paramLong & 0xFFFFFFFFFFFFFFFEL);
  }
  
  PDAR(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    super(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
    WRITE_TIME.set(this, paramLong & 0xFFFFFFFFFFFFFFFEL);
  }
  
  public final long getWriteTime() {
    return WRITE_TIME.getOpaque(this);
  }
  
  public final void setWriteTime(long paramLong) {
    WRITE_TIME.set(this, paramLong);
  }
  
  public final boolean casWriteTime(long paramLong1, long paramLong2) {
    return (this.writeTime == paramLong1 && WRITE_TIME.compareAndSet(this, paramLong1, paramLong2));
  }
  
  public Node<K, V> newNode(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    return new PDAR(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  public Node<K, V> newNode(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    return new PDAR(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
  
  static {
    MethodHandles.Lookup lookup = MethodHandles.lookup();
    try {
      WRITE_TIME = lookup.findVarHandle(PDAR.class, "writeTime", long.class);
    } catch (ReflectiveOperationException reflectiveOperationException) {
      throw new ExceptionInInitializerError(reflectiveOperationException);
    } 
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\PDAR.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */