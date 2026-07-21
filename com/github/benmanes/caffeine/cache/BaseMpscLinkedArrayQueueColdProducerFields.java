package com.github.benmanes.caffeine.cache;

abstract class BaseMpscLinkedArrayQueueColdProducerFields<E> extends BaseMpscLinkedArrayQueuePad3<E> {
  protected volatile long producerLimit;
  
  protected long producerMask;
  
  protected E[] producerBuffer;
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\BaseMpscLinkedArrayQueueColdProducerFields.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */