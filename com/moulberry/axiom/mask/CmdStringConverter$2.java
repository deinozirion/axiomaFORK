/*     */ package com.moulberry.axiom.mask;
/*     */ 
/*     */ import org.antlr.axiom.v4.runtime.DefaultErrorStrategy;
/*     */ import org.antlr.axiom.v4.runtime.InputMismatchException;
/*     */ import org.antlr.axiom.v4.runtime.Parser;
/*     */ import org.antlr.axiom.v4.runtime.ParserRuleContext;
/*     */ import org.antlr.axiom.v4.runtime.RecognitionException;
/*     */ import org.antlr.axiom.v4.runtime.misc.IntervalSet;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   extends DefaultErrorStrategy
/*     */ {
/*     */   protected void reportInputMismatch(Parser recognizer, InputMismatchException e) {
/*     */     String msg;
/* 216 */     ParserRuleContext context = recognizer.getRuleContext();
/*     */     
/* 218 */     if (context.getChildCount() == 0) {
/* 219 */       switch (context.getRuleIndex()) { case 0: case 1: 
/*     */         case 3: 
/*     */         case 2: 
/*     */         case 11: 
/*     */         default:
/* 224 */           break; }  String friendlyName = null;
/*     */ 
/*     */       
/* 227 */       if (friendlyName != null) {
/* 228 */         msg = "expected " + friendlyName;
/* 229 */         if (e.getOffendingToken().getType() != -1) {
/* 230 */           msg = msg + ", got " + msg;
/*     */         }
/* 232 */         recognizer.notifyErrorListeners(e.getOffendingToken(), msg, (RecognitionException)e);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 237 */     IntervalSet expectedTokens = e.getExpectedTokens();
/* 238 */     if (e.getOffendingToken().getType() == -1) {
/* 239 */       msg = "expected " + expectedTokens.toString(recognizer.getVocabulary()).replace("EQUALS", "'='");
/*     */     } else {
/*     */       
/* 242 */       msg = "mismatched input " + getTokenErrorDisplay(e.getOffendingToken()) + " expected " + expectedTokens.toString(recognizer.getVocabulary()).replace("EQUALS", "'='");
/*     */     } 
/*     */     
/* 245 */     recognizer.notifyErrorListeners(e.getOffendingToken(), msg, (RecognitionException)e);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\CmdStringConverter$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */