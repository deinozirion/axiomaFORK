/*     */ package com.moulberry.axiom.mask.antlr;
/*     */ 
/*     */ import org.antlr.axiom.v4.runtime.Token;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MaskElementCmpBlockContext
/*     */   extends MaskParser.MaskElementContext
/*     */ {
/*     */   public Token cmp;
/*     */   
/*     */   public MaskParser.CmpBlockContext cmpBlock() {
/* 177 */     return (MaskParser.CmpBlockContext)getRuleContext(MaskParser.CmpBlockContext.class, 0);
/*     */   }
/*     */   public MaskParser.MultiBlockMatchContext multiBlockMatch() {
/* 180 */     return (MaskParser.MultiBlockMatchContext)getRuleContext(MaskParser.MultiBlockMatchContext.class, 0);
/*     */   }
/* 182 */   public TerminalNode EQUALS() { return getToken(38, 0); }
/* 183 */   public TerminalNode NOT_EQUALS() { return getToken(43, 0); } public MaskElementCmpBlockContext(MaskParser.MaskElementContext ctx) {
/* 184 */     copyFrom(ctx);
/*     */   }
/*     */   public void enterRule(ParseTreeListener listener) {
/* 187 */     if (listener instanceof MaskListener) ((MaskListener)listener).enterMaskElementCmpBlock(this); 
/*     */   }
/*     */   
/*     */   public void exitRule(ParseTreeListener listener) {
/* 191 */     if (listener instanceof MaskListener) ((MaskListener)listener).exitMaskElementCmpBlock(this); 
/*     */   }
/*     */   
/*     */   public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 195 */     if (visitor instanceof MaskVisitor) return ((MaskVisitor)visitor).visitMaskElementCmpBlock(this); 
/* 196 */     return (T)visitor.visitChildren((RuleNode)this);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\antlr\MaskParser$MaskElementCmpBlockContext.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */