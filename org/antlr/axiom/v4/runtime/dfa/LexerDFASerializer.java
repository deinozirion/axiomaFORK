/*    */ package org.antlr.axiom.v4.runtime.dfa;
/*    */ 
/*    */ import org.antlr.axiom.v4.runtime.Vocabulary;
/*    */ import org.antlr.axiom.v4.runtime.VocabularyImpl;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LexerDFASerializer
/*    */   extends DFASerializer
/*    */ {
/*    */   public LexerDFASerializer(DFA dfa) {
/* 13 */     super(dfa, (Vocabulary)VocabularyImpl.EMPTY_VOCABULARY);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected String getEdgeLabel(int i) {
/* 19 */     return (new StringBuilder("'"))
/* 20 */       .appendCodePoint(i)
/* 21 */       .append("'")
/* 22 */       .toString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\dfa\LexerDFASerializer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */