package org.spongepowered.configurate;

interface ConfigValue<N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>> {
  Object get();
  
  void set(Object paramObject);
  
  A putChild(Object paramObject, A paramA);
  
  A putChildIfAbsent(Object paramObject, A paramA);
  
  A child(Object paramObject);
  
  Iterable<A> iterateChildren();
  
  ConfigValue<N, A> copy(A paramA);
  
  boolean isEmpty();
  
  void clear();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\ConfigValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */