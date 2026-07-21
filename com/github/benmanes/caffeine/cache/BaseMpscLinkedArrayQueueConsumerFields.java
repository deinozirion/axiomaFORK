package com.github.benmanes.caffeine.cache;

abstract class BaseMpscLinkedArrayQueueConsumerFields<E> extends BaseMpscLinkedArrayQueuePad2<E> {
  protected long consumerMask;
  
  protected E[] consumerBuffer;
  
  protected long consumerIndex;
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\BaseMpscLinkedArrayQueueConsumerFields.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */