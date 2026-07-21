/*     */ package com.ezylang.axiom.evalex;
/*     */ 
/*     */ import com.ezylang.axiom.evalex.config.ExpressionConfiguration;
/*     */ import com.ezylang.axiom.evalex.data.DataAccessorIfc;
/*     */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*     */ import com.ezylang.axiom.evalex.functions.FunctionIfc;
/*     */ import com.ezylang.axiom.evalex.parser.ASTNode;
/*     */ import com.ezylang.axiom.evalex.parser.ParseException;
/*     */ import com.ezylang.axiom.evalex.parser.ShuntingYardConverter;
/*     */ import com.ezylang.axiom.evalex.parser.Token;
/*     */ import com.ezylang.axiom.evalex.parser.Tokenizer;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.TreeMap;
/*     */ import java.util.TreeSet;
/*     */ import lombok.Generated;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Expression
/*     */ {
/*     */   private final ExpressionConfiguration configuration;
/*     */   private final String expressionString;
/*     */   private final DataAccessorIfc dataAccessor;
/*     */   
/*     */   @Generated
/*     */   public ExpressionConfiguration getConfiguration() {
/*  42 */     return this.configuration;
/*     */   } @Generated
/*  44 */   public String getExpressionString() { return this.expressionString; } @Generated
/*     */   public DataAccessorIfc getDataAccessor() {
/*  46 */     return this.dataAccessor;
/*     */   }
/*  48 */   private final Map<String, EvaluationValue> constants = new TreeMap<>(String.CASE_INSENSITIVE_ORDER); @Generated public Map<String, EvaluationValue> getConstants() { return this.constants; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private ASTNode abstractSyntaxTree;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Expression(String expressionString) {
/*  61 */     this(expressionString, ExpressionConfiguration.defaultConfiguration());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Expression(String expressionString, ExpressionConfiguration configuration) {
/*  71 */     this.expressionString = expressionString;
/*  72 */     this.configuration = configuration;
/*  73 */     this.dataAccessor = configuration.getDataAccessorSupplier().get();
/*  74 */     this.constants.putAll(configuration.getDefaultConstants());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EvaluationValue evaluate() throws EvaluationException, ParseException {
/*  85 */     return evaluateSubtree(getAbstractSyntaxTree());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EvaluationValue evaluateSubtree(ASTNode startNode) throws EvaluationException {
/*     */     EvaluationValue result;
/*  96 */     Token token = startNode.getToken();
/*     */     
/*  98 */     switch (token.getType()) {
/*     */       case NUMBER_LITERAL:
/* 100 */         result = EvaluationValue.numberOfString(token.getValue(), this.configuration.getMathContext());
/*     */         break;
/*     */       case STRING_LITERAL:
/* 103 */         result = new EvaluationValue(token.getValue());
/*     */         break;
/*     */       case VARIABLE_OR_CONSTANT:
/* 106 */         result = getVariableOrConstant(token);
/* 107 */         if (result.isExpressionNode()) {
/* 108 */           result = evaluateSubtree(result.getExpressionNode());
/*     */         }
/*     */         break;
/*     */ 
/*     */ 
/*     */       
/*     */       case PREFIX_OPERATOR:
/*     */       case POSTFIX_OPERATOR:
/* 116 */         result = token.getOperatorDefinition().evaluate(this, token, new EvaluationValue[] { evaluateSubtree(startNode.getParameters().get(0)) });
/*     */         break;
/*     */ 
/*     */ 
/*     */       
/*     */       case INFIX_OPERATOR:
/* 122 */         result = token.getOperatorDefinition().evaluate(this, token, new EvaluationValue[] {
/*     */ 
/*     */               
/* 125 */               evaluateSubtree(startNode.getParameters().get(0)), 
/* 126 */               evaluateSubtree(startNode.getParameters().get(1)) });
/*     */         break;
/*     */       case ARRAY_INDEX:
/* 129 */         result = evaluateArrayIndex(startNode);
/*     */         break;
/*     */       case STRUCTURE_SEPARATOR:
/* 132 */         result = evaluateStructureSeparator(startNode);
/*     */         break;
/*     */       case FUNCTION:
/* 135 */         result = evaluateFunction(startNode, token);
/*     */         break;
/*     */       default:
/* 138 */         throw new EvaluationException(token, "Unexpected evaluation token: " + token);
/*     */     } 
/*     */     
/* 141 */     return result.isNumberValue() ? roundAndStripZerosIfNeeded(result) : result;
/*     */   }
/*     */   
/*     */   private EvaluationValue getVariableOrConstant(Token token) throws EvaluationException {
/* 145 */     EvaluationValue result = this.constants.get(token.getValue());
/* 146 */     if (result == null) {
/* 147 */       result = getDataAccessor().getData(token.getValue());
/*     */     }
/* 149 */     if (result == null) {
/* 150 */       throw new EvaluationException(token, 
/* 151 */           String.format("Variable or constant value for '%s' not found", new Object[] { token.getValue() }));
/*     */     }
/* 153 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   private EvaluationValue evaluateFunction(ASTNode startNode, Token token) throws EvaluationException {
/* 158 */     List<EvaluationValue> parameterResults = new ArrayList<>();
/* 159 */     for (int i = 0; i < startNode.getParameters().size(); i++) {
/* 160 */       if (token.getFunctionDefinition().isParameterLazy(i)) {
/* 161 */         parameterResults.add(new EvaluationValue(startNode.getParameters().get(i)));
/*     */       } else {
/* 163 */         parameterResults.add(evaluateSubtree(startNode.getParameters().get(i)));
/*     */       } 
/*     */     } 
/*     */     
/* 167 */     EvaluationValue[] parameters = parameterResults.<EvaluationValue>toArray(new EvaluationValue[0]);
/*     */     
/* 169 */     FunctionIfc function = token.getFunctionDefinition();
/*     */     
/* 171 */     function.validatePreEvaluation(token, parameters);
/*     */     
/* 173 */     return function.evaluate(this, token, parameters);
/*     */   }
/*     */   
/*     */   private EvaluationValue evaluateArrayIndex(ASTNode startNode) throws EvaluationException {
/* 177 */     EvaluationValue array = evaluateSubtree(startNode.getParameters().get(0));
/* 178 */     EvaluationValue index = evaluateSubtree(startNode.getParameters().get(1));
/*     */     
/* 180 */     if (array.isArrayValue() && index.isNumberValue()) {
/* 181 */       return array.getArrayValue().get(index.getNumberValue().intValue());
/*     */     }
/* 183 */     throw EvaluationException.ofUnsupportedDataTypeInOperation(startNode.getToken());
/*     */   }
/*     */ 
/*     */   
/*     */   private EvaluationValue evaluateStructureSeparator(ASTNode startNode) throws EvaluationException {
/* 188 */     EvaluationValue structure = evaluateSubtree(startNode.getParameters().get(0));
/* 189 */     Token nameToken = ((ASTNode)startNode.getParameters().get(1)).getToken();
/* 190 */     String name = nameToken.getValue();
/*     */     
/* 192 */     if (structure.isStructureValue()) {
/* 193 */       if (!structure.getStructureValue().containsKey(name)) {
/* 194 */         throw new EvaluationException(nameToken, 
/* 195 */             String.format("Field '%s' not found in structure", new Object[] { name }));
/*     */       }
/* 197 */       return (EvaluationValue)structure.getStructureValue().get(name);
/*     */     } 
/* 199 */     throw EvaluationException.ofUnsupportedDataTypeInOperation(startNode.getToken());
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
/*     */   private EvaluationValue roundAndStripZerosIfNeeded(EvaluationValue value) {
/* 211 */     BigDecimal bigDecimal = value.getNumberValue();
/* 212 */     if (this.configuration.getDecimalPlacesRounding() != -1)
/*     */     {
/*     */       
/* 215 */       bigDecimal = bigDecimal.setScale(this.configuration
/* 216 */           .getDecimalPlacesRounding(), this.configuration
/* 217 */           .getMathContext().getRoundingMode());
/*     */     }
/* 219 */     if (this.configuration.isStripTrailingZeros()) {
/* 220 */       bigDecimal = bigDecimal.stripTrailingZeros();
/*     */     }
/* 222 */     return new EvaluationValue(bigDecimal);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ASTNode getAbstractSyntaxTree() throws ParseException {
/* 232 */     if (this.abstractSyntaxTree == null) {
/* 233 */       Tokenizer tokenizer = new Tokenizer(this.expressionString, this.configuration);
/*     */       
/* 235 */       ShuntingYardConverter converter = new ShuntingYardConverter(this.expressionString, tokenizer.parse(), this.configuration);
/* 236 */       this.abstractSyntaxTree = converter.toAbstractSyntaxTree();
/*     */     } 
/*     */     
/* 239 */     return this.abstractSyntaxTree;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void validate() throws ParseException {
/* 248 */     getAbstractSyntaxTree();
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
/*     */   public Expression with(String variable, Object value) {
/* 261 */     if (this.constants.containsKey(variable)) {
/* 262 */       if (this.configuration.isAllowOverwriteConstants()) {
/* 263 */         this.constants.remove(variable);
/*     */       } else {
/* 265 */         throw new UnsupportedOperationException(
/* 266 */             String.format("Can't set value for constant '%s'", new Object[] { variable }));
/*     */       } 
/*     */     }
/* 269 */     getDataAccessor().setData(variable, new EvaluationValue(value));
/* 270 */     return this;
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
/*     */   public Expression and(String variable, Object value) {
/* 283 */     return with(variable, value);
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
/*     */   public Expression withValues(Map<String, ?> values) {
/* 296 */     for (Map.Entry<String, ?> entry : values.entrySet()) {
/* 297 */       with(entry.getKey(), entry.getValue());
/*     */     }
/* 299 */     return this;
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
/*     */   public ASTNode createExpressionNode(String expression) throws ParseException {
/* 311 */     Tokenizer tokenizer = new Tokenizer(expression, this.configuration);
/*     */     
/* 313 */     ShuntingYardConverter converter = new ShuntingYardConverter(expression, tokenizer.parse(), this.configuration);
/* 314 */     return converter.toAbstractSyntaxTree();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EvaluationValue convertDoubleValue(double value) {
/* 325 */     return new EvaluationValue(value, this.configuration.getMathContext());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ASTNode> getAllASTNodes() throws ParseException {
/* 335 */     return getAllASTNodesForNode(getAbstractSyntaxTree());
/*     */   }
/*     */   
/*     */   private List<ASTNode> getAllASTNodesForNode(ASTNode node) {
/* 339 */     List<ASTNode> nodes = new ArrayList<>();
/* 340 */     nodes.add(node);
/* 341 */     for (ASTNode child : node.getParameters()) {
/* 342 */       nodes.addAll(getAllASTNodesForNode(child));
/*     */     }
/* 344 */     return nodes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<String> getUsedVariables() throws ParseException {
/* 355 */     Set<String> variables = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
/*     */     
/* 357 */     for (ASTNode node : getAllASTNodes()) {
/* 358 */       if (node.getToken().getType() == Token.TokenType.VARIABLE_OR_CONSTANT && 
/* 359 */         !this.constants.containsKey(node.getToken().getValue())) {
/* 360 */         variables.add(node.getToken().getValue());
/*     */       }
/*     */     } 
/*     */     
/* 364 */     return variables;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<String> getUndefinedVariables() throws ParseException {
/* 374 */     Set<String> variables = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
/* 375 */     for (String variable : getUsedVariables()) {
/* 376 */       if (getDataAccessor().getData(variable) == null) {
/* 377 */         variables.add(variable);
/*     */       }
/*     */     } 
/* 380 */     return variables;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\Expression.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */