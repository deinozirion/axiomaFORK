package com.moulberry.axiom.mask.antlr;

import org.antlr.axiom.v4.runtime.ParserRuleContext;
import org.antlr.axiom.v4.runtime.tree.ErrorNode;
import org.antlr.axiom.v4.runtime.tree.TerminalNode;

public class MaskBaseListener implements MaskListener {
  public void enterMask(MaskParser.MaskContext ctx) {}
  
  public void exitMask(MaskParser.MaskContext ctx) {}
  
  public void enterMaskElementCmpBlock(MaskParser.MaskElementCmpBlockContext ctx) {}
  
  public void exitMaskElementCmpBlock(MaskParser.MaskElementCmpBlockContext ctx) {}
  
  public void enterMaskElementOr(MaskParser.MaskElementOrContext ctx) {}
  
  public void exitMaskElementOr(MaskParser.MaskElementOrContext ctx) {}
  
  public void enterMaskElementParen(MaskParser.MaskElementParenContext ctx) {}
  
  public void exitMaskElementParen(MaskParser.MaskElementParenContext ctx) {}
  
  public void enterMaskElementSingle(MaskParser.MaskElementSingleContext ctx) {}
  
  public void exitMaskElementSingle(MaskParser.MaskElementSingleContext ctx) {}
  
  public void enterMaskElementAnd(MaskParser.MaskElementAndContext ctx) {}
  
  public void exitMaskElementAnd(MaskParser.MaskElementAndContext ctx) {}
  
  public void enterMaskElementCmpNumeric(MaskParser.MaskElementCmpNumericContext ctx) {}
  
  public void exitMaskElementCmpNumeric(MaskParser.MaskElementCmpNumericContext ctx) {}
  
  public void enterMaskElementOffset(MaskParser.MaskElementOffsetContext ctx) {}
  
  public void exitMaskElementOffset(MaskParser.MaskElementOffsetContext ctx) {}
  
  public void enterMaskElementCmpBiome(MaskParser.MaskElementCmpBiomeContext ctx) {}
  
  public void exitMaskElementCmpBiome(MaskParser.MaskElementCmpBiomeContext ctx) {}
  
  public void enterMaskElementNot(MaskParser.MaskElementNotContext ctx) {}
  
  public void exitMaskElementNot(MaskParser.MaskElementNotContext ctx) {}
  
  public void enterMultiBiomeMatch(MaskParser.MultiBiomeMatchContext ctx) {}
  
  public void exitMultiBiomeMatch(MaskParser.MultiBiomeMatchContext ctx) {}
  
  public void enterMultiBlockMatch(MaskParser.MultiBlockMatchContext ctx) {}
  
  public void exitMultiBlockMatch(MaskParser.MultiBlockMatchContext ctx) {}
  
  public void enterBlockMatch(MaskParser.BlockMatchContext ctx) {}
  
  public void exitBlockMatch(MaskParser.BlockMatchContext ctx) {}
  
  public void enterProperty(MaskParser.PropertyContext ctx) {}
  
  public void exitProperty(MaskParser.PropertyContext ctx) {}
  
  public void enterNear(MaskParser.NearContext ctx) {}
  
  public void exitNear(MaskParser.NearContext ctx) {}
  
  public void enterSingle(MaskParser.SingleContext ctx) {}
  
  public void exitSingle(MaskParser.SingleContext ctx) {}
  
  public void enterCmpBlock(MaskParser.CmpBlockContext ctx) {}
  
  public void exitCmpBlock(MaskParser.CmpBlockContext ctx) {}
  
  public void enterCmpBiome(MaskParser.CmpBiomeContext ctx) {}
  
  public void exitCmpBiome(MaskParser.CmpBiomeContext ctx) {}
  
  public void enterCmpNumeric(MaskParser.CmpNumericContext ctx) {}
  
  public void exitCmpNumeric(MaskParser.CmpNumericContext ctx) {}
  
  public void enterNumericPow(MaskParser.NumericPowContext ctx) {}
  
  public void exitNumericPow(MaskParser.NumericPowContext ctx) {}
  
  public void enterNumericMultOrDiv(MaskParser.NumericMultOrDivContext ctx) {}
  
  public void exitNumericMultOrDiv(MaskParser.NumericMultOrDivContext ctx) {}
  
  public void enterNumericParen(MaskParser.NumericParenContext ctx) {}
  
  public void exitNumericParen(MaskParser.NumericParenContext ctx) {}
  
  public void enterNumericAddOrSubtract(MaskParser.NumericAddOrSubtractContext ctx) {}
  
  public void exitNumericAddOrSubtract(MaskParser.NumericAddOrSubtractContext ctx) {}
  
  public void enterNumericLiteral(MaskParser.NumericLiteralContext ctx) {}
  
  public void exitNumericLiteral(MaskParser.NumericLiteralContext ctx) {}
  
  public void enterIdentifier(MaskParser.IdentifierContext ctx) {}
  
  public void exitIdentifier(MaskParser.IdentifierContext ctx) {}
  
  public void enterEveryRule(ParserRuleContext ctx) {}
  
  public void exitEveryRule(ParserRuleContext ctx) {}
  
  public void visitTerminal(TerminalNode node) {}
  
  public void visitErrorNode(ErrorNode node) {}
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\antlr\MaskBaseListener.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */