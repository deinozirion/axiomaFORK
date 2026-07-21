package org.antlr.axiom.v4.runtime;

public interface ANTLRErrorStrategy {
  void reset(Parser paramParser);
  
  Token recoverInline(Parser paramParser) throws RecognitionException;
  
  void recover(Parser paramParser, RecognitionException paramRecognitionException) throws RecognitionException;
  
  void sync(Parser paramParser) throws RecognitionException;
  
  boolean inErrorRecoveryMode(Parser paramParser);
  
  void reportMatch(Parser paramParser);
  
  void reportError(Parser paramParser, RecognitionException paramRecognitionException);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\ANTLRErrorStrategy.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */