/*     */ package com.moulberry.axiom.mask.antlr;
/*     */ 
/*     */ import org.antlr.axiom.v4.runtime.ParserRuleContext;
/*     */ import org.antlr.axiom.v4.runtime.tree.ParseTreeListener;
/*     */ import org.antlr.axiom.v4.runtime.tree.ParseTreeVisitor;
/*     */ import org.antlr.axiom.v4.runtime.tree.RuleNode;
/*     */ import org.antlr.axiom.v4.runtime.tree.TerminalNode;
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
/*     */ public class MaskContext
/*     */   extends ParserRuleContext
/*     */ {
/*     */   public MaskParser.MaskElementContext maskElement() {
/* 118 */     return (MaskParser.MaskElementContext)getRuleContext(MaskParser.MaskElementContext.class, 0);
/*     */   } public TerminalNode EOF() {
/* 120 */     return getToken(-1, 0);
/*     */   } public MaskContext(ParserRuleContext parent, int invokingState) {
/* 122 */     super(parent, invokingState);
/*     */   } public int getRuleIndex() {
/* 124 */     return 0;
/*     */   }
/*     */   public void enterRule(ParseTreeListener listener) {
/* 127 */     if (listener instanceof MaskListener) ((MaskListener)listener).enterMask(this); 
/*     */   }
/*     */   
/*     */   public void exitRule(ParseTreeListener listener) {
/* 131 */     if (listener instanceof MaskListener) ((MaskListener)listener).exitMask(this); 
/*     */   }
/*     */   
/*     */   public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 135 */     if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMask(this); 
/* 136 */     return (T)visitor.visitChildren((RuleNode)this);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\antlr\MaskParser$MaskContext.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */