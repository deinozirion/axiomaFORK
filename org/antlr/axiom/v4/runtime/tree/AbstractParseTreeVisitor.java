/*     */ package org.antlr.axiom.v4.runtime.tree;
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
/*     */ public abstract class AbstractParseTreeVisitor<T>
/*     */   implements ParseTreeVisitor<T>
/*     */ {
/*     */   public T visit(ParseTree tree) {
/*  18 */     return tree.accept(this);
/*     */   }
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
/*     */   public T visitChildren(RuleNode node) {
/*  38 */     T result = defaultResult();
/*  39 */     int n = node.getChildCount();
/*  40 */     for (int i = 0; i < n && 
/*  41 */       shouldVisitNextChild(node, result); i++) {
/*     */ 
/*     */ 
/*     */       
/*  45 */       ParseTree c = node.getChild(i);
/*  46 */       T childResult = c.accept(this);
/*  47 */       result = aggregateResult(result, childResult);
/*     */     } 
/*     */     
/*  50 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitTerminal(TerminalNode node) {
/*  61 */     return defaultResult();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitErrorNode(ErrorNode node) {
/*  72 */     return defaultResult();
/*     */   }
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
/*     */   protected T defaultResult() {
/*  87 */     return null;
/*     */   }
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
/*     */   protected T aggregateResult(T aggregate, T nextResult) {
/* 110 */     return nextResult;
/*     */   }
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
/*     */   protected boolean shouldVisitNextChild(RuleNode node, T currentResult) {
/* 138 */     return true;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\tree\AbstractParseTreeVisitor.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */