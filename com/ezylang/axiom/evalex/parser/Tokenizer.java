/*     */ package com.ezylang.axiom.evalex.parser;
/*     */ 
/*     */ import com.ezylang.axiom.evalex.config.ExpressionConfiguration;
/*     */ import com.ezylang.axiom.evalex.config.FunctionDictionaryIfc;
/*     */ import com.ezylang.axiom.evalex.config.OperatorDictionaryIfc;
/*     */ import com.ezylang.axiom.evalex.functions.FunctionIfc;
/*     */ import com.ezylang.axiom.evalex.operators.OperatorIfc;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Tokenizer
/*     */ {
/*     */   private final String expressionString;
/*     */   private final OperatorDictionaryIfc operatorDictionary;
/*     */   private final FunctionDictionaryIfc functionDictionary;
/*     */   private final ExpressionConfiguration configuration;
/*  43 */   private final List<Token> tokens = new ArrayList<>();
/*     */   
/*  45 */   private int currentColumnIndex = 0;
/*     */   
/*  47 */   private int currentChar = -2;
/*     */   
/*     */   private int braceBalance;
/*     */   
/*     */   private int arrayBalance;
/*     */   
/*     */   public Tokenizer(String expressionString, ExpressionConfiguration configuration) {
/*  54 */     this.expressionString = expressionString;
/*  55 */     this.configuration = configuration;
/*  56 */     this.operatorDictionary = configuration.getOperatorDictionary();
/*  57 */     this.functionDictionary = configuration.getFunctionDictionary();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Token> parse() throws ParseException {
/*  67 */     Token currentToken = getNextToken();
/*  68 */     while (currentToken != null) {
/*  69 */       if (implicitMultiplicationPossible(currentToken)) {
/*  70 */         if (this.configuration.isImplicitMultiplicationAllowed()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  76 */           Token multiplication = new Token(currentToken.getStartPosition(), "*", Token.TokenType.INFIX_OPERATOR, this.operatorDictionary.getInfixOperator("*"));
/*  77 */           this.tokens.add(multiplication);
/*     */         } else {
/*  79 */           throw new ParseException(currentToken, "Missing operator");
/*     */         } 
/*     */       }
/*  82 */       validateToken(currentToken);
/*  83 */       this.tokens.add(currentToken);
/*  84 */       currentToken = getNextToken();
/*     */     } 
/*     */     
/*  87 */     if (this.braceBalance > 0) {
/*  88 */       throw new ParseException(this.expressionString, "Closing brace not found");
/*     */     }
/*     */     
/*  91 */     if (this.arrayBalance > 0) {
/*  92 */       throw new ParseException(this.expressionString, "Closing array not found");
/*     */     }
/*     */     
/*  95 */     return this.tokens;
/*     */   }
/*     */   
/*     */   private boolean implicitMultiplicationPossible(Token currentToken) {
/*  99 */     Token previousToken = getPreviousToken();
/*     */     
/* 101 */     if (previousToken == null) {
/* 102 */       return false;
/*     */     }
/*     */     
/* 105 */     return ((previousToken.getType() == Token.TokenType.BRACE_CLOSE && currentToken.getType() == Token.TokenType.BRACE_OPEN) || (previousToken
/* 106 */       .getType() == Token.TokenType.NUMBER_LITERAL && currentToken
/* 107 */       .getType() == Token.TokenType.VARIABLE_OR_CONSTANT) || (previousToken
/* 108 */       .getType() == Token.TokenType.NUMBER_LITERAL && currentToken.getType() == Token.TokenType.BRACE_OPEN));
/*     */   }
/*     */   
/*     */   private void validateToken(Token currentToken) throws ParseException {
/* 112 */     Token previousToken = getPreviousToken();
/* 113 */     if (previousToken != null && previousToken
/* 114 */       .getType() == Token.TokenType.INFIX_OPERATOR && 
/* 115 */       invalidTokenAfterInfixOperator(currentToken)) {
/* 116 */       throw new ParseException(currentToken, "Unexpected token after infix operator");
/*     */     }
/*     */   }
/*     */   
/*     */   private boolean invalidTokenAfterInfixOperator(Token token) {
/* 121 */     switch (token.getType()) {
/*     */       case INFIX_OPERATOR:
/*     */       case BRACE_CLOSE:
/*     */       case COMMA:
/* 125 */         return true;
/*     */     } 
/* 127 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Token getNextToken() throws ParseException {
/* 134 */     skipBlanks();
/*     */ 
/*     */     
/* 137 */     if (this.currentChar == -1) {
/* 138 */       return null;
/*     */     }
/*     */ 
/*     */     
/* 142 */     if (this.currentChar == 34)
/* 143 */       return parseStringLiteral(); 
/* 144 */     if (this.currentChar == 40)
/* 145 */       return parseBraceOpen(); 
/* 146 */     if (this.currentChar == 41)
/* 147 */       return parseBraceClose(); 
/* 148 */     if (this.currentChar == 91 && this.configuration.isArraysAllowed())
/* 149 */       return parseArrayOpen(); 
/* 150 */     if (this.currentChar == 93 && this.configuration.isArraysAllowed())
/* 151 */       return parseArrayClose(); 
/* 152 */     if (this.currentChar == 46 && 
/* 153 */       !isNextCharNumberChar() && this.configuration
/* 154 */       .isStructuresAllowed())
/* 155 */       return parseStructureSeparator(); 
/* 156 */     if (this.currentChar == 44) {
/* 157 */       Token token = new Token(this.currentColumnIndex, ",", Token.TokenType.COMMA);
/* 158 */       consumeChar();
/* 159 */       return token;
/* 160 */     }  if (isAtIdentifierStart())
/* 161 */       return parseIdentifier(); 
/* 162 */     if (isAtNumberStart()) {
/* 163 */       return parseNumberLiteral();
/*     */     }
/* 165 */     return parseOperator();
/*     */   }
/*     */ 
/*     */   
/*     */   private Token parseStructureSeparator() throws ParseException {
/* 170 */     Token token = new Token(this.currentColumnIndex, ".", Token.TokenType.STRUCTURE_SEPARATOR);
/* 171 */     if (arrayOpenOrStructureSeparatorNotAllowed()) {
/* 172 */       throw new ParseException(token, "Structure separator not allowed here");
/*     */     }
/* 174 */     consumeChar();
/* 175 */     return token;
/*     */   }
/*     */   
/*     */   private Token parseArrayClose() throws ParseException {
/* 179 */     Token token = new Token(this.currentColumnIndex, "]", Token.TokenType.ARRAY_CLOSE);
/* 180 */     if (!arrayCloseAllowed()) {
/* 181 */       throw new ParseException(token, "Array close not allowed here");
/*     */     }
/* 183 */     consumeChar();
/* 184 */     this.arrayBalance--;
/* 185 */     if (this.arrayBalance < 0) {
/* 186 */       throw new ParseException(token, "Unexpected closing array");
/*     */     }
/* 188 */     return token;
/*     */   }
/*     */   
/*     */   private Token parseArrayOpen() throws ParseException {
/* 192 */     Token token = new Token(this.currentColumnIndex, "[", Token.TokenType.ARRAY_OPEN);
/* 193 */     if (arrayOpenOrStructureSeparatorNotAllowed()) {
/* 194 */       throw new ParseException(token, "Array open not allowed here");
/*     */     }
/* 196 */     consumeChar();
/* 197 */     this.arrayBalance++;
/* 198 */     return token;
/*     */   }
/*     */   
/*     */   private Token parseBraceClose() throws ParseException {
/* 202 */     Token token = new Token(this.currentColumnIndex, ")", Token.TokenType.BRACE_CLOSE);
/* 203 */     consumeChar();
/* 204 */     this.braceBalance--;
/* 205 */     if (this.braceBalance < 0) {
/* 206 */       throw new ParseException(token, "Unexpected closing brace");
/*     */     }
/* 208 */     return token;
/*     */   }
/*     */   
/*     */   private Token parseBraceOpen() {
/* 212 */     Token token = new Token(this.currentColumnIndex, "(", Token.TokenType.BRACE_OPEN);
/* 213 */     consumeChar();
/* 214 */     this.braceBalance++;
/* 215 */     return token;
/*     */   }
/*     */   
/*     */   private Token getPreviousToken() {
/* 219 */     return this.tokens.isEmpty() ? null : this.tokens.get(this.tokens.size() - 1);
/*     */   }
/*     */   private Token parseOperator() throws ParseException {
/*     */     boolean possibleNextOperatorFound;
/* 223 */     int tokenStartIndex = this.currentColumnIndex;
/* 224 */     StringBuilder tokenValue = new StringBuilder();
/*     */     do {
/* 226 */       tokenValue.append((char)this.currentChar);
/* 227 */       String str1 = tokenValue.toString();
/* 228 */       String possibleNextOperator = str1 + str1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 234 */       possibleNextOperatorFound = ((prefixOperatorAllowed() && this.operatorDictionary.hasPrefixOperator(possibleNextOperator)) || (postfixOperatorAllowed() && this.operatorDictionary.hasPostfixOperator(possibleNextOperator)) || (infixOperatorAllowed() && this.operatorDictionary.hasInfixOperator(possibleNextOperator)));
/* 235 */       consumeChar();
/* 236 */     } while (possibleNextOperatorFound);
/*     */ 
/*     */ 
/*     */     
/* 240 */     String tokenString = tokenValue.toString();
/* 241 */     if (prefixOperatorAllowed() && this.operatorDictionary.hasPrefixOperator(tokenString)) {
/* 242 */       OperatorIfc operator = this.operatorDictionary.getPrefixOperator(tokenString);
/* 243 */       return new Token(tokenStartIndex, tokenString, Token.TokenType.PREFIX_OPERATOR, operator);
/* 244 */     }  if (postfixOperatorAllowed() && this.operatorDictionary.hasPostfixOperator(tokenString)) {
/* 245 */       OperatorIfc operator = this.operatorDictionary.getPostfixOperator(tokenString);
/* 246 */       return new Token(tokenStartIndex, tokenString, Token.TokenType.POSTFIX_OPERATOR, operator);
/* 247 */     }  if (this.operatorDictionary.hasInfixOperator(tokenString)) {
/* 248 */       OperatorIfc operator = this.operatorDictionary.getInfixOperator(tokenString);
/* 249 */       return new Token(tokenStartIndex, tokenString, Token.TokenType.INFIX_OPERATOR, operator);
/* 250 */     }  if (tokenString.equals(".") && this.configuration.isStructuresAllowed()) {
/* 251 */       return new Token(tokenStartIndex, tokenString, Token.TokenType.STRUCTURE_SEPARATOR);
/*     */     }
/* 253 */     throw new ParseException(tokenStartIndex, tokenStartIndex + tokenString
/*     */         
/* 255 */         .length() - 1, tokenString, "Undefined operator '" + tokenString + "'");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean arrayOpenOrStructureSeparatorNotAllowed() {
/* 261 */     Token previousToken = getPreviousToken();
/*     */     
/* 263 */     if (previousToken == null) {
/* 264 */       return true;
/*     */     }
/*     */     
/* 267 */     switch (previousToken.getType()) {
/*     */       case BRACE_CLOSE:
/*     */       case VARIABLE_OR_CONSTANT:
/*     */       case ARRAY_CLOSE:
/*     */       case STRING_LITERAL:
/* 272 */         return false;
/*     */     } 
/* 274 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean arrayCloseAllowed() {
/* 279 */     Token previousToken = getPreviousToken();
/*     */     
/* 281 */     if (previousToken == null) {
/* 282 */       return false;
/*     */     }
/*     */     
/* 285 */     switch (previousToken.getType()) {
/*     */       case INFIX_OPERATOR:
/*     */       case COMMA:
/*     */       case BRACE_OPEN:
/*     */       case PREFIX_OPERATOR:
/*     */       case FUNCTION:
/*     */       case ARRAY_OPEN:
/* 292 */         return false;
/*     */     } 
/* 294 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean prefixOperatorAllowed() {
/* 299 */     Token previousToken = getPreviousToken();
/*     */     
/* 301 */     if (previousToken == null) {
/* 302 */       return true;
/*     */     }
/*     */     
/* 305 */     switch (previousToken.getType()) {
/*     */       case INFIX_OPERATOR:
/*     */       case COMMA:
/*     */       case BRACE_OPEN:
/*     */       case PREFIX_OPERATOR:
/* 310 */         return true;
/*     */     } 
/* 312 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean postfixOperatorAllowed() {
/* 317 */     Token previousToken = getPreviousToken();
/*     */     
/* 319 */     if (previousToken == null) {
/* 320 */       return false;
/*     */     }
/*     */     
/* 323 */     switch (previousToken.getType()) {
/*     */       case BRACE_CLOSE:
/*     */       case VARIABLE_OR_CONSTANT:
/*     */       case STRING_LITERAL:
/*     */       case NUMBER_LITERAL:
/* 328 */         return true;
/*     */     } 
/* 330 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean infixOperatorAllowed() {
/* 335 */     Token previousToken = getPreviousToken();
/*     */     
/* 337 */     if (previousToken == null) {
/* 338 */       return false;
/*     */     }
/*     */     
/* 341 */     switch (previousToken.getType()) {
/*     */       case BRACE_CLOSE:
/*     */       case VARIABLE_OR_CONSTANT:
/*     */       case STRING_LITERAL:
/*     */       case NUMBER_LITERAL:
/*     */       case POSTFIX_OPERATOR:
/* 347 */         return true;
/*     */     } 
/* 349 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private Token parseNumberLiteral() throws ParseException {
/* 354 */     int nextChar = peekNextChar();
/* 355 */     if (this.currentChar == 48 && (nextChar == 120 || nextChar == 88)) {
/* 356 */       return parseHexNumberLiteral();
/*     */     }
/* 358 */     return parseDecimalNumberLiteral();
/*     */   }
/*     */ 
/*     */   
/*     */   private Token parseDecimalNumberLiteral() throws ParseException {
/* 363 */     int tokenStartIndex = this.currentColumnIndex;
/* 364 */     StringBuilder tokenValue = new StringBuilder();
/*     */     
/* 366 */     int lastChar = -1;
/* 367 */     boolean scientificNotation = false;
/* 368 */     while (this.currentChar != -1 && isAtNumberChar()) {
/* 369 */       if (this.currentChar == 101 || this.currentChar == 69) {
/* 370 */         scientificNotation = true;
/*     */       }
/* 372 */       tokenValue.append((char)this.currentChar);
/* 373 */       lastChar = this.currentChar;
/* 374 */       consumeChar();
/*     */     } 
/*     */     
/* 377 */     if (scientificNotation && (lastChar == 101 || lastChar == 69 || lastChar == 43 || lastChar == 45 || lastChar == 46))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 383 */       throw new ParseException(new Token(tokenStartIndex, tokenValue
/* 384 */             .toString(), Token.TokenType.NUMBER_LITERAL), "Illegal scientific format");
/*     */     }
/*     */     
/* 387 */     return new Token(tokenStartIndex, tokenValue.toString(), Token.TokenType.NUMBER_LITERAL);
/*     */   }
/*     */   
/*     */   private Token parseHexNumberLiteral() {
/* 391 */     int tokenStartIndex = this.currentColumnIndex;
/* 392 */     StringBuilder tokenValue = new StringBuilder();
/*     */ 
/*     */     
/* 395 */     tokenValue.append((char)this.currentChar);
/* 396 */     consumeChar();
/* 397 */     tokenValue.append((char)this.currentChar);
/* 398 */     consumeChar();
/* 399 */     while (this.currentChar != -1 && isAtHexChar()) {
/* 400 */       tokenValue.append((char)this.currentChar);
/* 401 */       consumeChar();
/*     */     } 
/* 403 */     return new Token(tokenStartIndex, tokenValue.toString(), Token.TokenType.NUMBER_LITERAL);
/*     */   }
/*     */   
/*     */   private Token parseIdentifier() throws ParseException {
/* 407 */     int tokenStartIndex = this.currentColumnIndex;
/* 408 */     StringBuilder tokenValue = new StringBuilder();
/* 409 */     while (this.currentChar != -1 && isAtIdentifierChar()) {
/* 410 */       tokenValue.append((char)this.currentChar);
/* 411 */       consumeChar();
/*     */     } 
/* 413 */     String tokenName = tokenValue.toString();
/*     */     
/* 415 */     if (prefixOperatorAllowed() && this.operatorDictionary.hasPrefixOperator(tokenName))
/* 416 */       return new Token(tokenStartIndex, tokenName, Token.TokenType.PREFIX_OPERATOR, this.operatorDictionary
/*     */ 
/*     */ 
/*     */           
/* 420 */           .getPrefixOperator(tokenName)); 
/* 421 */     if (postfixOperatorAllowed() && this.operatorDictionary.hasPostfixOperator(tokenName))
/* 422 */       return new Token(tokenStartIndex, tokenName, Token.TokenType.POSTFIX_OPERATOR, this.operatorDictionary
/*     */ 
/*     */ 
/*     */           
/* 426 */           .getPostfixOperator(tokenName)); 
/* 427 */     if (this.operatorDictionary.hasInfixOperator(tokenName)) {
/* 428 */       return new Token(tokenStartIndex, tokenName, Token.TokenType.INFIX_OPERATOR, this.operatorDictionary
/*     */ 
/*     */ 
/*     */           
/* 432 */           .getInfixOperator(tokenName));
/*     */     }
/*     */     
/* 435 */     skipBlanks();
/* 436 */     if (this.currentChar == 40) {
/* 437 */       if (!this.functionDictionary.hasFunction(tokenName)) {
/* 438 */         throw new ParseException(tokenStartIndex, this.currentColumnIndex, tokenName, "Undefined function '" + tokenName + "'");
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 444 */       FunctionIfc function = this.functionDictionary.getFunction(tokenName);
/* 445 */       return new Token(tokenStartIndex, tokenName, Token.TokenType.FUNCTION, function);
/*     */     } 
/* 447 */     return new Token(tokenStartIndex, tokenName, Token.TokenType.VARIABLE_OR_CONSTANT);
/*     */   }
/*     */ 
/*     */   
/*     */   Token parseStringLiteral() throws ParseException {
/* 452 */     int tokenStartIndex = this.currentColumnIndex;
/* 453 */     StringBuilder tokenValue = new StringBuilder();
/*     */     
/* 455 */     consumeChar();
/* 456 */     boolean inQuote = true;
/* 457 */     while (inQuote && this.currentChar != -1) {
/* 458 */       if (this.currentChar == 92) {
/* 459 */         consumeChar();
/* 460 */         tokenValue.append(escapeCharacter(this.currentChar));
/* 461 */       } else if (this.currentChar == 34) {
/* 462 */         inQuote = false;
/*     */       } else {
/* 464 */         tokenValue.append((char)this.currentChar);
/*     */       } 
/* 466 */       consumeChar();
/*     */     } 
/* 468 */     if (inQuote) {
/* 469 */       throw new ParseException(tokenStartIndex, this.currentColumnIndex, tokenValue
/* 470 */           .toString(), "Closing quote not found");
/*     */     }
/* 472 */     return new Token(tokenStartIndex, tokenValue.toString(), Token.TokenType.STRING_LITERAL);
/*     */   }
/*     */   
/*     */   private char escapeCharacter(int character) throws ParseException {
/* 476 */     switch (character) {
/*     */       case 39:
/* 478 */         return '\'';
/*     */       case 34:
/* 480 */         return '"';
/*     */       case 92:
/* 482 */         return '\\';
/*     */       case 110:
/* 484 */         return '\n';
/*     */       case 114:
/* 486 */         return '\r';
/*     */       case 116:
/* 488 */         return '\t';
/*     */       case 98:
/* 490 */         return '\b';
/*     */       case 102:
/* 492 */         return '\f';
/*     */     } 
/* 494 */     throw new ParseException(this.currentColumnIndex, 1, "\\" + (char)character, "Unknown escape character");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isAtNumberStart() {
/* 500 */     if (Character.isDigit(this.currentChar)) {
/* 501 */       return true;
/*     */     }
/* 503 */     return (this.currentChar == 46 && Character.isDigit(peekNextChar()));
/*     */   }
/*     */   
/*     */   private boolean isAtNumberChar() {
/* 507 */     int previousChar = peekPreviousChar();
/*     */     
/* 509 */     if ((previousChar == 101 || previousChar == 69) && this.currentChar != 46) {
/* 510 */       return (Character.isDigit(this.currentChar) || this.currentChar == 43 || this.currentChar == 45);
/*     */     }
/*     */     
/* 513 */     if (previousChar == 46) {
/* 514 */       return (Character.isDigit(this.currentChar) || this.currentChar == 101 || this.currentChar == 69);
/*     */     }
/*     */     
/* 517 */     return (Character.isDigit(this.currentChar) || this.currentChar == 46 || this.currentChar == 101 || this.currentChar == 69);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isNextCharNumberChar() {
/* 524 */     if (peekNextChar() == -1) {
/* 525 */       return false;
/*     */     }
/* 527 */     consumeChar();
/* 528 */     boolean isAtNumber = isAtNumberChar();
/* 529 */     this.currentColumnIndex--;
/* 530 */     this.currentChar = this.expressionString.charAt(this.currentColumnIndex - 1);
/* 531 */     return isAtNumber;
/*     */   }
/*     */   
/*     */   private boolean isAtHexChar() {
/* 535 */     switch (this.currentChar) {
/*     */       case 48:
/*     */       case 49:
/*     */       case 50:
/*     */       case 51:
/*     */       case 52:
/*     */       case 53:
/*     */       case 54:
/*     */       case 55:
/*     */       case 56:
/*     */       case 57:
/*     */       case 65:
/*     */       case 66:
/*     */       case 67:
/*     */       case 68:
/*     */       case 69:
/*     */       case 70:
/*     */       case 97:
/*     */       case 98:
/*     */       case 99:
/*     */       case 100:
/*     */       case 101:
/*     */       case 102:
/* 558 */         return true;
/*     */     } 
/* 560 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isAtIdentifierStart() {
/* 565 */     return (Character.isLetter(this.currentChar) || this.currentChar == 95);
/*     */   }
/*     */   
/*     */   private boolean isAtIdentifierChar() {
/* 569 */     return (Character.isLetter(this.currentChar) || Character.isDigit(this.currentChar) || this.currentChar == 95);
/*     */   }
/*     */   
/*     */   private void skipBlanks() {
/* 573 */     if (this.currentChar == -2)
/*     */     {
/* 575 */       consumeChar();
/*     */     }
/* 577 */     while (this.currentChar != -1 && Character.isWhitespace(this.currentChar)) {
/* 578 */       consumeChar();
/*     */     }
/*     */   }
/*     */   
/*     */   private int peekNextChar() {
/* 583 */     return (this.currentColumnIndex == this.expressionString.length()) ? 
/* 584 */       -1 : 
/* 585 */       this.expressionString.charAt(this.currentColumnIndex);
/*     */   }
/*     */   
/*     */   private int peekPreviousChar() {
/* 589 */     return (this.currentColumnIndex == 1) ? -1 : this.expressionString.charAt(this.currentColumnIndex - 2);
/*     */   }
/*     */   
/*     */   private void consumeChar() {
/* 593 */     if (this.currentColumnIndex == this.expressionString.length()) {
/* 594 */       this.currentChar = -1;
/*     */     } else {
/* 596 */       this.currentChar = this.expressionString.charAt(this.currentColumnIndex++);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\parser\Tokenizer.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */