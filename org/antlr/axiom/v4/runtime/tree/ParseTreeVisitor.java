package org.antlr.axiom.v4.runtime.tree;

public interface ParseTreeVisitor<T> {
  T visit(ParseTree paramParseTree);
  
  T visitChildren(RuleNode paramRuleNode);
  
  T visitTerminal(TerminalNode paramTerminalNode);
  
  T visitErrorNode(ErrorNode paramErrorNode);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\tree\ParseTreeVisitor.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */