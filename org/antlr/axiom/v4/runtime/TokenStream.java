package org.antlr.axiom.v4.runtime;

import org.antlr.axiom.v4.runtime.misc.Interval;

public interface TokenStream extends IntStream {
  Token LT(int paramInt);
  
  Token get(int paramInt);
  
  TokenSource getTokenSource();
  
  String getText(Interval paramInterval);
  
  String getText();
  
  String getText(RuleContext paramRuleContext);
  
  String getText(Token paramToken1, Token paramToken2);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\TokenStream.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */