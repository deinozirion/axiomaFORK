package org.antlr.axiom.v4.runtime;

public interface WritableToken extends Token {
  void setText(String paramString);
  
  void setType(int paramInt);
  
  void setLine(int paramInt);
  
  void setCharPositionInLine(int paramInt);
  
  void setChannel(int paramInt);
  
  void setTokenIndex(int paramInt);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\WritableToken.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */