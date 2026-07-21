/*     */ package com.moulberry.axiom.mask.antlr;
/*     */ 
/*     */ import org.antlr.axiom.v4.runtime.tree.AbstractParseTreeVisitor;
/*     */ import org.antlr.axiom.v4.runtime.tree.RuleNode;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MaskBaseVisitor<T>
/*     */   extends AbstractParseTreeVisitor<T>
/*     */   implements MaskVisitor<T>
/*     */ {
/*     */   public T visitMask(MaskParser.MaskContext ctx) {
/*  22 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitMaskElementCmpBlock(MaskParser.MaskElementCmpBlockContext ctx) {
/*  29 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitMaskElementOr(MaskParser.MaskElementOrContext ctx) {
/*  36 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitMaskElementParen(MaskParser.MaskElementParenContext ctx) {
/*  43 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitMaskElementSingle(MaskParser.MaskElementSingleContext ctx) {
/*  50 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitMaskElementAnd(MaskParser.MaskElementAndContext ctx) {
/*  57 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitMaskElementCmpNumeric(MaskParser.MaskElementCmpNumericContext ctx) {
/*  64 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitMaskElementOffset(MaskParser.MaskElementOffsetContext ctx) {
/*  71 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitMaskElementCmpBiome(MaskParser.MaskElementCmpBiomeContext ctx) {
/*  78 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitMaskElementNot(MaskParser.MaskElementNotContext ctx) {
/*  85 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitMultiBiomeMatch(MaskParser.MultiBiomeMatchContext ctx) {
/*  92 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitMultiBlockMatch(MaskParser.MultiBlockMatchContext ctx) {
/*  99 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitBlockMatch(MaskParser.BlockMatchContext ctx) {
/* 106 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitProperty(MaskParser.PropertyContext ctx) {
/* 113 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitNear(MaskParser.NearContext ctx) {
/* 120 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitSingle(MaskParser.SingleContext ctx) {
/* 127 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitCmpBlock(MaskParser.CmpBlockContext ctx) {
/* 134 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitCmpBiome(MaskParser.CmpBiomeContext ctx) {
/* 141 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitCmpNumeric(MaskParser.CmpNumericContext ctx) {
/* 148 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitNumericPow(MaskParser.NumericPowContext ctx) {
/* 155 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitNumericMultOrDiv(MaskParser.NumericMultOrDivContext ctx) {
/* 162 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitNumericParen(MaskParser.NumericParenContext ctx) {
/* 169 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitNumericAddOrSubtract(MaskParser.NumericAddOrSubtractContext ctx) {
/* 176 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitNumericLiteral(MaskParser.NumericLiteralContext ctx) {
/* 183 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T visitIdentifier(MaskParser.IdentifierContext ctx) {
/* 190 */     return (T)visitChildren((RuleNode)ctx);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\antlr\MaskBaseVisitor.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */