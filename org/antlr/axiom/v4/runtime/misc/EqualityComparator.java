package org.antlr.axiom.v4.runtime.misc;

public interface EqualityComparator<T> {
  int hashCode(T paramT);
  
  boolean equals(T paramT1, T paramT2);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\misc\EqualityComparator.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */