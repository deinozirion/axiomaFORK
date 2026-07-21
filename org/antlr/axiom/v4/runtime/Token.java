package org.antlr.axiom.v4.runtime;

public interface Token {
  public static final int INVALID_TYPE = 0;
  
  public static final int EPSILON = -2;
  
  public static final int MIN_USER_TOKEN_TYPE = 1;
  
  public static final int EOF = -1;
  
  public static final int DEFAULT_CHANNEL = 0;
  
  public static final int HIDDEN_CHANNEL = 1;
  
  public static final int MIN_USER_CHANNEL_VALUE = 2;
  
  String getText();
  
  int getType();
  
  int getLine();
  
  int getCharPositionInLine();
  
  int getChannel();
  
  int getTokenIndex();
  
  int getStartIndex();
  
  int getStopIndex();
  
  TokenSource getTokenSource();
  
  CharStream getInputStream();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\Token.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */