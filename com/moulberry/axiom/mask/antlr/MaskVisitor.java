package com.moulberry.axiom.mask.antlr;

import org.antlr.axiom.v4.runtime.tree.ParseTreeVisitor;

public interface MaskVisitor<T> extends ParseTreeVisitor<T> {
  T visitMask(MaskParser.MaskContext paramMaskContext);
  
  T visitMaskElementCmpBlock(MaskParser.MaskElementCmpBlockContext paramMaskElementCmpBlockContext);
  
  T visitMaskElementOr(MaskParser.MaskElementOrContext paramMaskElementOrContext);
  
  T visitMaskElementParen(MaskParser.MaskElementParenContext paramMaskElementParenContext);
  
  T visitMaskElementSingle(MaskParser.MaskElementSingleContext paramMaskElementSingleContext);
  
  T visitMaskElementAnd(MaskParser.MaskElementAndContext paramMaskElementAndContext);
  
  T visitMaskElementCmpNumeric(MaskParser.MaskElementCmpNumericContext paramMaskElementCmpNumericContext);
  
  T visitMaskElementOffset(MaskParser.MaskElementOffsetContext paramMaskElementOffsetContext);
  
  T visitMaskElementCmpBiome(MaskParser.MaskElementCmpBiomeContext paramMaskElementCmpBiomeContext);
  
  T visitMaskElementNot(MaskParser.MaskElementNotContext paramMaskElementNotContext);
  
  T visitMultiBiomeMatch(MaskParser.MultiBiomeMatchContext paramMultiBiomeMatchContext);
  
  T visitMultiBlockMatch(MaskParser.MultiBlockMatchContext paramMultiBlockMatchContext);
  
  T visitBlockMatch(MaskParser.BlockMatchContext paramBlockMatchContext);
  
  T visitProperty(MaskParser.PropertyContext paramPropertyContext);
  
  T visitNear(MaskParser.NearContext paramNearContext);
  
  T visitSingle(MaskParser.SingleContext paramSingleContext);
  
  T visitCmpBlock(MaskParser.CmpBlockContext paramCmpBlockContext);
  
  T visitCmpBiome(MaskParser.CmpBiomeContext paramCmpBiomeContext);
  
  T visitCmpNumeric(MaskParser.CmpNumericContext paramCmpNumericContext);
  
  T visitNumericPow(MaskParser.NumericPowContext paramNumericPowContext);
  
  T visitNumericMultOrDiv(MaskParser.NumericMultOrDivContext paramNumericMultOrDivContext);
  
  T visitNumericParen(MaskParser.NumericParenContext paramNumericParenContext);
  
  T visitNumericAddOrSubtract(MaskParser.NumericAddOrSubtractContext paramNumericAddOrSubtractContext);
  
  T visitNumericLiteral(MaskParser.NumericLiteralContext paramNumericLiteralContext);
  
  T visitIdentifier(MaskParser.IdentifierContext paramIdentifierContext);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\antlr\MaskVisitor.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */