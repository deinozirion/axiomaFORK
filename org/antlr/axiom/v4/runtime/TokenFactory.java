package org.antlr.axiom.v4.runtime;

import org.antlr.axiom.v4.runtime.misc.Pair;

public interface TokenFactory<Symbol extends Token> {
  Symbol create(Pair<TokenSource, CharStream> paramPair, int paramInt1, String paramString, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6);
  
  Symbol create(int paramInt, String paramString);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\TokenFactory.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */