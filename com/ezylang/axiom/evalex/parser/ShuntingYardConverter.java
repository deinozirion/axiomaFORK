/*     */ package com.ezylang.axiom.evalex.parser;
/*     */ 
/*     */ import com.ezylang.axiom.evalex.config.ExpressionConfiguration;
/*     */ import com.ezylang.axiom.evalex.functions.FunctionIfc;
/*     */ import com.ezylang.axiom.evalex.operators.OperatorIfc;
/*     */ import java.util.ArrayDeque;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Deque;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ShuntingYardConverter
/*     */ {
/*     */   private final List<Token> expressionTokens;
/*     */   private final String originalExpression;
/*     */   private final ExpressionConfiguration configuration;
/*  51 */   private final Deque<Token> operatorStack = new ArrayDeque<>();
/*  52 */   private final Deque<ASTNode> operandStack = new ArrayDeque<>();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ShuntingYardConverter(String originalExpression, List<Token> expressionTokens, ExpressionConfiguration configuration) {
/*  58 */     this.originalExpression = originalExpression;
/*  59 */     this.expressionTokens = expressionTokens;
/*  60 */     this.configuration = configuration;
/*     */   }
/*     */ 
/*     */   
/*     */   public ASTNode toAbstractSyntaxTree() throws ParseException {
/*  65 */     Token previousToken = null;
/*  66 */     for (Token currentToken : this.expressionTokens) {
/*  67 */       switch (currentToken.getType()) {
/*     */         case VARIABLE_OR_CONSTANT:
/*     */         case NUMBER_LITERAL:
/*     */         case STRING_LITERAL:
/*  71 */           this.operandStack.push(new ASTNode(currentToken, new ASTNode[0]));
/*     */           break;
/*     */         case FUNCTION:
/*  74 */           this.operatorStack.push(currentToken);
/*     */           break;
/*     */         case COMMA:
/*  77 */           processOperatorsFromStackUntilTokenType(Token.TokenType.BRACE_OPEN);
/*     */           break;
/*     */         case INFIX_OPERATOR:
/*     */         case PREFIX_OPERATOR:
/*     */         case POSTFIX_OPERATOR:
/*  82 */           processOperator(currentToken);
/*     */           break;
/*     */         case BRACE_OPEN:
/*  85 */           processBraceOpen(previousToken, currentToken);
/*     */           break;
/*     */         case BRACE_CLOSE:
/*  88 */           processBraceClose();
/*     */           break;
/*     */         case ARRAY_OPEN:
/*  91 */           processArrayOpen(currentToken);
/*     */           break;
/*     */         case ARRAY_CLOSE:
/*  94 */           processArrayClose();
/*     */           break;
/*     */         case STRUCTURE_SEPARATOR:
/*  97 */           processStructureSeparator(currentToken);
/*     */           break;
/*     */         default:
/* 100 */           throw new ParseException(currentToken, "Unexpected token of type '" + currentToken
/* 101 */               .getType() + "'");
/*     */       } 
/* 103 */       previousToken = currentToken;
/*     */     } 
/*     */     
/* 106 */     while (!this.operatorStack.isEmpty()) {
/* 107 */       Token token = this.operatorStack.pop();
/* 108 */       createOperatorNode(token);
/*     */     } 
/*     */     
/* 111 */     if (this.operandStack.isEmpty()) {
/* 112 */       throw new ParseException(this.originalExpression, "Empty expression");
/*     */     }
/*     */     
/* 115 */     if (this.operandStack.size() > 1) {
/* 116 */       throw new ParseException(this.originalExpression, "Too many operands");
/*     */     }
/*     */     
/* 119 */     return this.operandStack.pop();
/*     */   }
/*     */   
/*     */   private void processStructureSeparator(Token currentToken) throws ParseException {
/* 123 */     Token nextToken = this.operatorStack.isEmpty() ? null : this.operatorStack.peek();
/* 124 */     while (nextToken != null && nextToken.getType() == Token.TokenType.STRUCTURE_SEPARATOR) {
/* 125 */       Token token = this.operatorStack.pop();
/* 126 */       createOperatorNode(token);
/* 127 */       nextToken = this.operatorStack.peek();
/*     */     } 
/* 129 */     this.operatorStack.push(currentToken);
/*     */   }
/*     */   
/*     */   private void processBraceOpen(Token previousToken, Token currentToken) {
/* 133 */     if (previousToken != null && previousToken.getType() == Token.TokenType.FUNCTION) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 138 */       Token paramStart = new Token(currentToken.getStartPosition(), currentToken.getValue(), Token.TokenType.FUNCTION_PARAM_START);
/*     */       
/* 140 */       this.operandStack.push(new ASTNode(paramStart, new ASTNode[0]));
/*     */     } 
/* 142 */     this.operatorStack.push(currentToken);
/*     */   }
/*     */   
/*     */   private void processBraceClose() throws ParseException {
/* 146 */     processOperatorsFromStackUntilTokenType(Token.TokenType.BRACE_OPEN);
/* 147 */     this.operatorStack.pop();
/* 148 */     if (!this.operatorStack.isEmpty() && ((Token)this.operatorStack.peek()).getType() == Token.TokenType.FUNCTION) {
/* 149 */       Token functionToken = this.operatorStack.pop();
/* 150 */       ArrayList<ASTNode> parameters = new ArrayList<>();
/*     */       
/*     */       while (true) {
/* 153 */         ASTNode node = this.operandStack.pop();
/* 154 */         if (node.getToken().getType() == Token.TokenType.FUNCTION_PARAM_START) {
/*     */           break;
/*     */         }
/* 157 */         parameters.add(0, node);
/*     */       } 
/* 159 */       validateFunctionParameters(functionToken, parameters);
/* 160 */       this.operandStack.push(new ASTNode(functionToken, parameters.<ASTNode>toArray(new ASTNode[0])));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void validateFunctionParameters(Token functionToken, ArrayList<ASTNode> parameters) throws ParseException {
/* 166 */     FunctionIfc function = functionToken.getFunctionDefinition();
/* 167 */     if (parameters.size() < function.getFunctionParameterDefinitions().size()) {
/* 168 */       throw new ParseException(functionToken, "Not enough parameters for function");
/*     */     }
/* 170 */     if (!function.hasVarArgs() && parameters
/* 171 */       .size() > function.getFunctionParameterDefinitions().size()) {
/* 172 */       throw new ParseException(functionToken, "Too many parameters for function");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void processArrayOpen(Token currentToken) throws ParseException {
/* 183 */     Token nextToken = this.operatorStack.isEmpty() ? null : this.operatorStack.peek();
/* 184 */     while (nextToken != null && nextToken.getType() == Token.TokenType.STRUCTURE_SEPARATOR) {
/* 185 */       Token token = this.operatorStack.pop();
/* 186 */       createOperatorNode(token);
/* 187 */       nextToken = this.operatorStack.isEmpty() ? null : this.operatorStack.peek();
/*     */     } 
/*     */ 
/*     */     
/* 191 */     Token arrayIndex = new Token(currentToken.getStartPosition(), currentToken.getValue(), Token.TokenType.ARRAY_INDEX);
/* 192 */     this.operatorStack.push(arrayIndex);
/*     */ 
/*     */     
/* 195 */     this.operatorStack.push(currentToken);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void processArrayClose() throws ParseException {
/* 204 */     processOperatorsFromStackUntilTokenType(Token.TokenType.ARRAY_OPEN);
/* 205 */     this.operatorStack.pop();
/* 206 */     Token arrayToken = this.operatorStack.pop();
/* 207 */     ArrayList<ASTNode> operands = new ArrayList<>();
/*     */ 
/*     */     
/* 210 */     ASTNode index = this.operandStack.pop();
/* 211 */     operands.add(0, index);
/*     */ 
/*     */ 
/*     */     
/* 215 */     ASTNode array = this.operandStack.pop();
/* 216 */     operands.add(0, array);
/*     */     
/* 218 */     this.operandStack.push(new ASTNode(arrayToken, operands.<ASTNode>toArray(new ASTNode[0])));
/*     */   }
/*     */ 
/*     */   
/*     */   private void processOperatorsFromStackUntilTokenType(Token.TokenType untilTokenType) throws ParseException {
/* 223 */     while (!this.operatorStack.isEmpty() && ((Token)this.operatorStack.peek()).getType() != untilTokenType) {
/* 224 */       Token token = this.operatorStack.pop();
/* 225 */       createOperatorNode(token);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void createOperatorNode(Token token) throws ParseException {
/* 230 */     if (this.operandStack.isEmpty()) {
/* 231 */       throw new ParseException(token, "Missing operand for operator");
/*     */     }
/*     */     
/* 234 */     ASTNode operand1 = this.operandStack.pop();
/*     */     
/* 236 */     if (token.getType() == Token.TokenType.PREFIX_OPERATOR || token
/* 237 */       .getType() == Token.TokenType.POSTFIX_OPERATOR) {
/* 238 */       this.operandStack.push(new ASTNode(token, new ASTNode[] { operand1 }));
/*     */     } else {
/* 240 */       if (this.operandStack.isEmpty()) {
/* 241 */         throw new ParseException(token, "Missing second operand for operator");
/*     */       }
/* 243 */       ASTNode operand2 = this.operandStack.pop();
/* 244 */       this.operandStack.push(new ASTNode(token, new ASTNode[] { operand2, operand1 }));
/*     */     } 
/*     */   }
/*     */   
/*     */   private void processOperator(Token currentToken) throws ParseException {
/* 249 */     Token nextToken = this.operatorStack.isEmpty() ? null : this.operatorStack.peek();
/* 250 */     while (isOperator(nextToken) && 
/* 251 */       isNextOperatorOfHigherPrecedence(currentToken
/* 252 */         .getOperatorDefinition(), nextToken.getOperatorDefinition())) {
/* 253 */       Token token = this.operatorStack.pop();
/* 254 */       createOperatorNode(token);
/* 255 */       nextToken = this.operatorStack.isEmpty() ? null : this.operatorStack.peek();
/*     */     } 
/* 257 */     this.operatorStack.push(currentToken);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isNextOperatorOfHigherPrecedence(OperatorIfc currentOperator, OperatorIfc nextOperator) {
/* 263 */     if (nextOperator == null) {
/* 264 */       return true;
/*     */     }
/*     */     
/* 267 */     if (currentOperator.isLeftAssociative()) {
/* 268 */       return 
/* 269 */         (currentOperator.getPrecedence(this.configuration) <= nextOperator.getPrecedence(this.configuration));
/*     */     }
/* 271 */     return 
/* 272 */       (currentOperator.getPrecedence(this.configuration) < nextOperator.getPrecedence(this.configuration));
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isOperator(Token token) {
/* 277 */     if (token == null) {
/* 278 */       return false;
/*     */     }
/* 280 */     Token.TokenType tokenType = token.getType();
/* 281 */     switch (tokenType) {
/*     */       case INFIX_OPERATOR:
/*     */       case PREFIX_OPERATOR:
/*     */       case POSTFIX_OPERATOR:
/*     */       case STRUCTURE_SEPARATOR:
/* 286 */         return true;
/*     */     } 
/* 288 */     return false;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\parser\ShuntingYardConverter.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */