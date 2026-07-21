package org.antlr.axiom.v4.runtime.atn;

import org.antlr.axiom.v4.runtime.Lexer;

public interface LexerAction {
  LexerActionType getActionType();
  
  boolean isPositionDependent();
  
  void execute(Lexer paramLexer);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\LexerAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */