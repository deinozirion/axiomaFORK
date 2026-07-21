package org.antlr.axiom.v4.runtime.tree;

import org.antlr.axiom.v4.runtime.Parser;
import org.antlr.axiom.v4.runtime.RuleContext;

public interface ParseTree extends SyntaxTree {
  ParseTree getParent();
  
  ParseTree getChild(int paramInt);
  
  void setParent(RuleContext paramRuleContext);
  
  <T> T accept(ParseTreeVisitor<? extends T> paramParseTreeVisitor);
  
  String getText();
  
  String toStringTree(Parser paramParser);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\tree\ParseTree.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */