package org.antlr.axiom.v4.runtime.misc;

import java.util.List;

public interface IntSet {
  void add(int paramInt);
  
  IntSet addAll(IntSet paramIntSet);
  
  IntSet and(IntSet paramIntSet);
  
  IntSet complement(IntSet paramIntSet);
  
  IntSet or(IntSet paramIntSet);
  
  IntSet subtract(IntSet paramIntSet);
  
  int size();
  
  boolean isNil();
  
  boolean equals(Object paramObject);
  
  boolean contains(int paramInt);
  
  void remove(int paramInt);
  
  List<Integer> toList();
  
  String toString();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\misc\IntSet.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */