package com.github.benmanes.caffeine.cache;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.lang.ref.ReferenceQueue;
import java.util.Objects;

class PS<K, V> extends Node<K, V> implements NodeFactory<K, V> {
  protected static final VarHandle KEY;
  
  protected static final VarHandle VALUE;
  
  volatile K key;
  
  volatile V value;
  
  PS() {}
  
  PS(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong) {
    this(paramK, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  PS(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    KEY.set(this, paramObject);
    VALUE.set(this, paramV);
  }
  
  public final K getKey() {
    return (K)KEY.get(this);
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
    return new PS(paramK, paramReferenceQueue, paramV, paramReferenceQueue1, paramInt, paramLong);
  }
  
  public Node<K, V> newNode(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong) {
    return new PS(paramObject, paramV, paramReferenceQueue, paramInt, paramLong);
  }
  
  public final boolean isAlive() {
    Object object = getKeyReference();
    return (object != RETIRED_STRONG_KEY && object != DEAD_STRONG_KEY);
  }
  
  public final boolean isRetired() {
    return (getKeyReference() == RETIRED_STRONG_KEY);
  }
  
  public final void retire() {
    KEY.set(this, RETIRED_STRONG_KEY);
  }
  
  public final boolean isDead() {
    return (getKeyReference() == DEAD_STRONG_KEY);
  }
  
  public final void die() {
    VALUE.set(this, null);
    KEY.set(this, DEAD_STRONG_KEY);
  }
  
  static {
    MethodHandles.Lookup lookup = MethodHandles.lookup();
    try {
      KEY = lookup.findVarHandle(PS.class, "key", Object.class);
      VALUE = lookup.findVarHandle(PS.class, "value", Object.class);
    } catch (ReflectiveOperationException reflectiveOperationException) {
      throw new ExceptionInInitializerError(reflectiveOperationException);
    } 
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\PS.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */