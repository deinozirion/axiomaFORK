package com.moulberry.axiom.mask.antlr;

import org.antlr.axiom.v4.runtime.tree.ParseTreeListener;

public interface MaskListener extends ParseTreeListener {
  void enterMask(MaskParser.MaskContext paramMaskContext);
  
  void exitMask(MaskParser.MaskContext paramMaskContext);
  
  void enterMaskElementCmpBlock(MaskParser.MaskElementCmpBlockContext paramMaskElementCmpBlockContext);
  
  void exitMaskElementCmpBlock(MaskParser.MaskElementCmpBlockContext paramMaskElementCmpBlockContext);
  
  void enterMaskElementOr(MaskParser.MaskElementOrContext paramMaskElementOrContext);
  
  void exitMaskElementOr(MaskParser.MaskElementOrContext paramMaskElementOrContext);
  
  void enterMaskElementParen(MaskParser.MaskElementParenContext paramMaskElementParenContext);
  
  void exitMaskElementParen(MaskParser.MaskElementParenContext paramMaskElementParenContext);
  
  void enterMaskElementSingle(MaskParser.MaskElementSingleContext paramMaskElementSingleContext);
  
  void exitMaskElementSingle(MaskParser.MaskElementSingleContext paramMaskElementSingleContext);
  
  void enterMaskElementAnd(MaskParser.MaskElementAndContext paramMaskElementAndContext);
  
  void exitMaskElementAnd(MaskParser.MaskElementAndContext paramMaskElementAndContext);
  
  void enterMaskElementCmpNumeric(MaskParser.MaskElementCmpNumericContext paramMaskElementCmpNumericContext);
  
  void exitMaskElementCmpNumeric(MaskParser.MaskElementCmpNumericContext paramMaskElementCmpNumericContext);
  
  void enterMaskElementOffset(MaskParser.MaskElementOffsetContext paramMaskElementOffsetContext);
  
  void exitMaskElementOffset(MaskParser.MaskElementOffsetContext paramMaskElementOffsetContext);
  
  void enterMaskElementCmpBiome(MaskParser.MaskElementCmpBiomeContext paramMaskElementCmpBiomeContext);
  
  void exitMaskElementCmpBiome(MaskParser.MaskElementCmpBiomeContext paramMaskElementCmpBiomeContext);
  
  void enterMaskElementNot(MaskParser.MaskElementNotContext paramMaskElementNotContext);
  
  void exitMaskElementNot(MaskParser.MaskElementNotContext paramMaskElementNotContext);
  
  void enterMultiBiomeMatch(MaskParser.MultiBiomeMatchContext paramMultiBiomeMatchContext);
  
  void exitMultiBiomeMatch(MaskParser.MultiBiomeMatchContext paramMultiBiomeMatchContext);
  
  void enterMultiBlockMatch(MaskParser.MultiBlockMatchContext paramMultiBlockMatchContext);
  
  void exitMultiBlockMatch(MaskParser.MultiBlockMatchContext paramMultiBlockMatchContext);
  
  void enterBlockMatch(MaskParser.BlockMatchContext paramBlockMatchContext);
  
  void exitBlockMatch(MaskParser.BlockMatchContext paramBlockMatchContext);
  
  void enterProperty(MaskParser.PropertyContext paramPropertyContext);
  
  void exitProperty(MaskParser.PropertyContext paramPropertyContext);
  
  void enterNear(MaskParser.NearContext paramNearContext);
  
  void exitNear(MaskParser.NearContext paramNearContext);
  
  void enterSingle(MaskParser.SingleContext paramSingleContext);
  
  void exitSingle(MaskParser.SingleContext paramSingleContext);
  
  void enterCmpBlock(MaskParser.CmpBlockContext paramCmpBlockContext);
  
  void exitCmpBlock(MaskParser.CmpBlockContext paramCmpBlockContext);
  
  void enterCmpBiome(MaskParser.CmpBiomeContext paramCmpBiomeContext);
  
  void exitCmpBiome(MaskParser.CmpBiomeContext paramCmpBiomeContext);
  
  void enterCmpNumeric(MaskParser.CmpNumericContext paramCmpNumericContext);
  
  void exitCmpNumeric(MaskParser.CmpNumericContext paramCmpNumericContext);
  
  void enterNumericPow(MaskParser.NumericPowContext paramNumericPowContext);
  
  void exitNumericPow(MaskParser.NumericPowContext paramNumericPowContext);
  
  void enterNumericMultOrDiv(MaskParser.NumericMultOrDivContext paramNumericMultOrDivContext);
  
  void exitNumericMultOrDiv(MaskParser.NumericMultOrDivContext paramNumericMultOrDivContext);
  
  void enterNumericParen(MaskParser.NumericParenContext paramNumericParenContext);
  
  void exitNumericParen(MaskParser.NumericParenContext paramNumericParenContext);
  
  void enterNumericAddOrSubtract(MaskParser.NumericAddOrSubtractContext paramNumericAddOrSubtractContext);
  
  void exitNumericAddOrSubtract(MaskParser.NumericAddOrSubtractContext paramNumericAddOrSubtractContext);
  
  void enterNumericLiteral(MaskParser.NumericLiteralContext paramNumericLiteralContext);
  
  void exitNumericLiteral(MaskParser.NumericLiteralContext paramNumericLiteralContext);
  
  void enterIdentifier(MaskParser.IdentifierContext paramIdentifierContext);
  
  void exitIdentifier(MaskParser.IdentifierContext paramIdentifierContext);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\antlr\MaskListener.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */