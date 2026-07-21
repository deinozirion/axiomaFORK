package com.fasterxml.jackson.axiom.databind.util.internal;

interface Linked<T extends Linked<T>> {
  T getPrevious();
  
  void setPrevious(T paramT);
  
  T getNext();
  
  void setNext(T paramT);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databin\\util\internal\Linked.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */