package com.github.benmanes.caffeine.cache;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.lang.ref.ReferenceQueue;
import java.util.Objects;

class FS<K, V> extends Node<K, V> implements NodeFactory<K, V> {
  protected static final VarHandle KEY;
  
  protected static final VarHandle VALUE;
  
  volatile References.WeakKeyReference<K> key;
  
  volatile V value;
  
  FS() {}
  
  FS(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    this(new References.WeakKeyReference<>(paramK, paramReferenceQueue), paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  FS(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    KEY.set(this, paramObject);
    VALUE.set(this, paramV);
  }
  
  public final K getKey() {
    return KEY.get(this).get();
  }
  
  public final Object getKeyReference() {
    return KEY.get(this);
  }
  
  public final V getValue() {
    return (V)VALUE.get(this);
  }
  
  public final Object getValueReference() {
    return VALUE.get(this);
  }
  
  public final void setValue(V paramV, ReferenceQueue<V> paramReferenceQueue) {
    VALUE.setRelease(this, paramV);
  }
  
  public final boolean containsValue(Object paramObject) {
    return Objects.equals(paramObject, getValue());
  }
  
  public Node<K, V> newNode(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    return new FS(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  public Node<K, V> newNode(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    return new FS(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
  
  public Object newLookupKey(Object paramObject) {
    return new References.LookupKeyReference(paramObject);
  }
  
  public Object newReferenceKey(K paramK, ReferenceQueue<K> paramReferenceQueue) {
    return new References.WeakKeyReference<>(paramK, paramReferenceQueue);
  }
  
  public final boolean isAlive() {
    Object object = getKeyReference();
    return (object != RETIRED_WEAK_KEY && object != DEAD_WEAK_KEY);
  }
  
  public final boolean isRetired() {
    return (getKeyReference() == RETIRED_WEAK_KEY);
  }
  
  public final void retire() {
    this.key.clear();
    KEY.set(this, RETIRED_WEAK_KEY);
  }
  
  public final boolean isDead() {
    return (getKeyReference() == DEAD_WEAK_KEY);
  }
  
  public final void die() {
    this.key.clear();
    VALUE.set(this, null);
    KEY.set(this, DEAD_WEAK_KEY);
  }
  
  static {
    MethodHandles.Lookup lookup = MethodHandles.lookup();
    try {
      KEY = lookup.findVarHandle(FS.class, "key", References.WeakKeyReference.class);
      VALUE = lookup.findVarHandle(FS.class, "value", Object.class);
    } catch (ReflectiveOperationException reflectiveOperationException) {
      throw new ExceptionInInitializerError(reflectiveOperationException);
    } 
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\FS.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */