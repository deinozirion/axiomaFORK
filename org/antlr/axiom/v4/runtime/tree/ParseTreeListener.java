package org.antlr.axiom.v4.runtime.tree;

import org.antlr.axiom.v4.runtime.ParserRuleContext;

public interface ParseTreeListener {
  void visitTerminal(TerminalNode paramTerminalNode);
  
  void visitErrorNode(ErrorNode paramErrorNode);
  
  void enterEveryRule(ParserRuleContext paramParserRuleContext);
  
  void exitEveryRule(ParserRuleContext paramParserRuleContext);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\tree\ParseTreeListener.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */