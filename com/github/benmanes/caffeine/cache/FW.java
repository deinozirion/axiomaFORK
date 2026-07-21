package com.github.benmanes.caffeine.cache;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;

class FW<K, V> extends Node<K, V> implements NodeFactory<K, V> {
  protected static final VarHandle VALUE;
  
  volatile References.WeakValueReference<V> value;
  
  FW() {}
  
  FW(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    this(new References.WeakKeyReference<>(paramK, paramReferenceQueue), paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  FW(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    VALUE.set(this, new References.WeakValueReference<>(paramObject, paramV, paramReferenceQueue));
  }
  
  public final Object getKeyReference() {
    References.WeakValueReference weakValueReference = VALUE.get(this);
    return weakValueReference.getKeyReference();
  }
  
  public final K getKey() {
    References.WeakValueReference weakValueReference = VALUE.get(this);
    Reference<K> reference = (Reference)weakValueReference.getKeyReference();
    return reference.get();
  }
  
  public final V getValue() {
    Reference<Object> reference;
    V v;
    do {
      reference = VALUE.getOpaque(this);
      v = (V)reference.get();
    } while (v == null && reference != VALUE.getAcquire(this));
    return v;
  }
  
  public final Object getValueReference() {
    return VALUE.get(this);
  }
  
  public final void setValue(V paramV, ReferenceQueue<V> paramReferenceQueue) {
    Reference reference = VALUE.get(this);
    VALUE.setRelease(this, new References.WeakValueReference<>(getKeyReference(), paramV, paramReferenceQueue));
    reference.clear();
  }
  
  public final boolean containsValue(Object paramObject) {
    return (getValue() == paramObject);
  }
  
  public Node<K, V> newNode(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    return new FW(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  public Node<K, V> newNode(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    return new FW(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
  
  public Object newLookupKey(Object paramObject) {
    return new References.LookupKeyReference(paramObject);
  }
  
  public Object newReferenceKey(K paramK, ReferenceQueue<K> paramReferenceQueue) {
    return new References.WeakKeyReference<>(paramK, paramReferenceQueue);
  }
  
  public boolean weakValues() {
    return true;
  }
  
  public final boolean isAlive() {
    Object object = getKeyReference();
    return (object != RETIRED_WEAK_KEY && object != DEAD_WEAK_KEY);
  }
  
  public final boolean isRetired() {
    return (getKeyReference() == RETIRED_WEAK_KEY);
  }
  
  public final void retire() {
    References.WeakValueReference weakValueReference = VALUE.get(this);
    Reference reference = (Reference)weakValueReference.getKeyReference();
    reference.clear();
    weakValueReference.setKeyReference(RETIRED_WEAK_KEY);
    weakValueReference.clear();
  }
  
  public final boolean isDead() {
    return (getKeyReference() == DEAD_WEAK_KEY);
  }
  
  public final void die() {
    References.WeakValueReference weakValueReference = VALUE.get(this);
    Reference reference = (Reference)weakValueReference.getKeyReference();
    reference.clear();
    weakValueReference.setKeyReference(DEAD_WEAK_KEY);
    weakValueReference.clear();
  }
  
  static {
    MethodHandles.Lookup lookup = MethodHandles.lookup();
    try {
      VALUE = lookup.findVarHandle(FW.class, "value", References.WeakValueReference.class);
    } catch (ReflectiveOperationException reflectiveOperationException) {
      throw new ExceptionInInitializerError(reflectiveOperationException);
    } 
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\FW.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */