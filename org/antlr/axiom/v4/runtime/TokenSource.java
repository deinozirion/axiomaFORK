package org.antlr.axiom.v4.runtime;

public interface TokenSource {
  Token nextToken();
  
  int getLine();
  
  int getCharPositionInLine();
  
  CharStream getInputStream();
  
  String getSourceName();
  
  void setTokenFactory(TokenFactory<?> paramTokenFactory);
  
  TokenFactory<?> getTokenFactory();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\TokenSource.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */