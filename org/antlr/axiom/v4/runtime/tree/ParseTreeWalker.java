/*    */ package org.antlr.axiom.v4.runtime.tree;
/*    */ 
/*    */ import org.antlr.axiom.v4.runtime.ParserRuleContext;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ParseTreeWalker
/*    */ {
/* 13 */   public static final ParseTreeWalker DEFAULT = new ParseTreeWalker();
/*    */   
/*    */   public void walk(ParseTreeListener listener, ParseTree t) {
/* 16 */     if (t instanceof ErrorNode) {
/* 17 */       listener.visitErrorNode((ErrorNode)t);
/*    */       return;
/*    */     } 
/* 20 */     if (t instanceof TerminalNode) {
/* 21 */       listener.visitTerminal((TerminalNode)t);
/*    */       return;
/*    */     } 
/* 24 */     RuleNode r = (RuleNode)t;
/* 25 */     enterRule(listener, r);
/* 26 */     int n = r.getChildCount();
/* 27 */     for (int i = 0; i < n; i++) {
/* 28 */       walk(listener, r.getChild(i));
/*    */     }
/* 30 */     exitRule(listener, r);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void enterRule(ParseTreeListener listener, RuleNode r) {
/* 40 */     ParserRuleContext ctx = (ParserRuleContext)r.getRuleContext();
/* 41 */     listener.enterEveryRule(ctx);
/* 42 */     ctx.enterRule(listener);
/*    */   }
/*    */   
/*    */   protected void exitRule(ParseTreeListener listener, RuleNode r) {
/* 46 */     ParserRuleContext ctx = (ParserRuleContext)r.getRuleContext();
/* 47 */     ctx.exitRule(listener);
/* 48 */     listener.exitEveryRule(ctx);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\tree\ParseTreeWalker.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */