package org.antlr.axiom.v4.runtime;

public interface IntStream {
  public static final int EOF = -1;
  
  public static final String UNKNOWN_SOURCE_NAME = "<unknown>";
  
  void consume();
  
  int LA(int paramInt);
  
  int mark();
  
  void release(int paramInt);
  
  int index();
  
  void seek(int paramInt);
  
  int size();
  
  String getSourceName();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\IntStream.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */