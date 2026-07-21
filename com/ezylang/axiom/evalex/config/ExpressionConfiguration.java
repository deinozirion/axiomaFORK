/*     */ package com.ezylang.axiom.evalex.config;
/*     */ 
/*     */ import com.ezylang.axiom.evalex.data.DataAccessorIfc;
/*     */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*     */ import com.ezylang.axiom.evalex.functions.FunctionIfc;
/*     */ import com.ezylang.axiom.evalex.functions.basic.AbsFunction;
/*     */ import com.ezylang.axiom.evalex.functions.basic.CeilingFunction;
/*     */ import com.ezylang.axiom.evalex.functions.basic.FactFunction;
/*     */ import com.ezylang.axiom.evalex.functions.basic.FloorFunction;
/*     */ import com.ezylang.axiom.evalex.functions.basic.IfFunction;
/*     */ import com.ezylang.axiom.evalex.functions.basic.Log10Function;
/*     */ import com.ezylang.axiom.evalex.functions.basic.LogFunction;
/*     */ import com.ezylang.axiom.evalex.functions.basic.MaxFunction;
/*     */ import com.ezylang.axiom.evalex.functions.basic.MinFunction;
/*     */ import com.ezylang.axiom.evalex.functions.basic.NotFunction;
/*     */ import com.ezylang.axiom.evalex.functions.basic.RandomFunction;
/*     */ import com.ezylang.axiom.evalex.functions.basic.RoundFunction;
/*     */ import com.ezylang.axiom.evalex.functions.basic.SqrtFunction;
/*     */ import com.ezylang.axiom.evalex.functions.basic.SumFunction;
/*     */ import com.ezylang.axiom.evalex.functions.string.StringContains;
/*     */ import com.ezylang.axiom.evalex.functions.string.StringLowerFunction;
/*     */ import com.ezylang.axiom.evalex.functions.string.StringUpperFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.AcosFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.AcosHFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.AcosRFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.AcotFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.AcotHFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.AcotRFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.AsinFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.AsinHFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.AsinRFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.Atan2Function;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.Atan2RFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.AtanFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.AtanHFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.AtanRFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.CosFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.CosHFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.CosRFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.CotFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.CotHFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.CotRFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.CscFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.CscHFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.CscRFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.DegFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.RadFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.SecFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.SecHFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.SecRFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.SinFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.SinHFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.SinRFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.TanFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.TanHFunction;
/*     */ import com.ezylang.axiom.evalex.functions.trigonometric.TanRFunction;
/*     */ import com.ezylang.axiom.evalex.operators.OperatorIfc;
/*     */ import com.ezylang.axiom.evalex.operators.arithmetic.InfixDivisionOperator;
/*     */ import com.ezylang.axiom.evalex.operators.arithmetic.InfixMinusOperator;
/*     */ import com.ezylang.axiom.evalex.operators.arithmetic.InfixModuloOperator;
/*     */ import com.ezylang.axiom.evalex.operators.arithmetic.InfixMultiplicationOperator;
/*     */ import com.ezylang.axiom.evalex.operators.arithmetic.InfixPlusOperator;
/*     */ import com.ezylang.axiom.evalex.operators.arithmetic.InfixPowerOfOperator;
/*     */ import com.ezylang.axiom.evalex.operators.arithmetic.PrefixMinusOperator;
/*     */ import com.ezylang.axiom.evalex.operators.arithmetic.PrefixPlusOperator;
/*     */ import com.ezylang.axiom.evalex.operators.booleans.InfixAndOperator;
/*     */ import com.ezylang.axiom.evalex.operators.booleans.InfixEqualsOperator;
/*     */ import com.ezylang.axiom.evalex.operators.booleans.InfixGreaterEqualsOperator;
/*     */ import com.ezylang.axiom.evalex.operators.booleans.InfixGreaterOperator;
/*     */ import com.ezylang.axiom.evalex.operators.booleans.InfixLessEqualsOperator;
/*     */ import com.ezylang.axiom.evalex.operators.booleans.InfixLessOperator;
/*     */ import com.ezylang.axiom.evalex.operators.booleans.InfixNotEqualsOperator;
/*     */ import com.ezylang.axiom.evalex.operators.booleans.InfixOrOperator;
/*     */ import com.ezylang.axiom.evalex.operators.booleans.PrefixNotOperator;
/*     */ import java.math.BigDecimal;
/*     */ import java.math.MathContext;
/*     */ import java.math.RoundingMode;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collections;
/*     */ import java.util.Map;
/*     */ import java.util.TreeMap;
/*     */ import java.util.function.Supplier;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ExpressionConfiguration
/*     */ {
/*     */   @Generated
/*     */   private static OperatorDictionaryIfc $default$operatorDictionary() {
/* 123 */     return 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 142 */       MapBasedOperatorDictionary.ofOperators((Map.Entry<String, OperatorIfc>[])new Map.Entry[] {
/*     */           
/* 144 */           Map.entry("+", new PrefixPlusOperator()), 
/* 145 */           Map.entry("-", new PrefixMinusOperator()), 
/* 146 */           Map.entry("+", new InfixPlusOperator()), 
/* 147 */           Map.entry("-", new InfixMinusOperator()), 
/* 148 */           Map.entry("*", new InfixMultiplicationOperator()), 
/* 149 */           Map.entry("/", new InfixDivisionOperator()), 
/* 150 */           Map.entry("^", new InfixPowerOfOperator()), 
/* 151 */           Map.entry("%", new InfixModuloOperator()), 
/*     */           
/* 153 */           Map.entry("=", new InfixEqualsOperator()), 
/* 154 */           Map.entry("==", new InfixEqualsOperator()), 
/* 155 */           Map.entry("!=", new InfixNotEqualsOperator()), 
/* 156 */           Map.entry("<>", new InfixNotEqualsOperator()), 
/* 157 */           Map.entry(">", new InfixGreaterOperator()), 
/* 158 */           Map.entry(">=", new InfixGreaterEqualsOperator()), 
/* 159 */           Map.entry("<", new InfixLessOperator()), 
/* 160 */           Map.entry("<=", new InfixLessEqualsOperator()), 
/* 161 */           Map.entry("&&", new InfixAndOperator()), 
/* 162 */           Map.entry("||", new InfixOrOperator()), 
/* 163 */           Map.entry("!", new PrefixNotOperator()) });
/*     */   } @Generated private static MathContext $default$mathContext() { return DEFAULT_MATH_CONTEXT; } @Generated private static Supplier<DataAccessorIfc> $default$dataAccessorSupplier() { return com.ezylang.axiom.evalex.data.MapBasedDataAccessor::new; }
/*     */   @Generated private static boolean $default$arraysAllowed() { return true; }
/*     */   @Generated private static boolean $default$structuresAllowed() { return true; }
/*     */   @Generated private static boolean $default$implicitMultiplicationAllowed() { return true; }
/*     */   @Generated private static int $default$powerOfPrecedence() { return 40; }
/*     */   @Generated private static int $default$decimalPlacesRounding() { return -1; }
/* 170 */   @Generated private static FunctionDictionaryIfc $default$functionDictionary() { return MapBasedFunctionDictionary.ofFunctions((Map.Entry<String, FunctionIfc>[])new Map.Entry[] {
/*     */           
/* 172 */           Map.entry("ABS", new AbsFunction()), 
/* 173 */           Map.entry("CEILING", new CeilingFunction()), 
/* 174 */           Map.entry("FACT", new FactFunction()), 
/* 175 */           Map.entry("FLOOR", new FloorFunction()), 
/* 176 */           Map.entry("IF", new IfFunction()), 
/* 177 */           Map.entry("LOG", new LogFunction()), 
/* 178 */           Map.entry("LOG10", new Log10Function()), 
/* 179 */           Map.entry("MAX", new MaxFunction()), 
/* 180 */           Map.entry("MIN", new MinFunction()), 
/* 181 */           Map.entry("NOT", new NotFunction()), 
/* 182 */           Map.entry("RANDOM", new RandomFunction()), 
/* 183 */           Map.entry("ROUND", new RoundFunction()), 
/* 184 */           Map.entry("SUM", new SumFunction()), 
/* 185 */           Map.entry("SQRT", new SqrtFunction()), 
/*     */           
/* 187 */           Map.entry("ACOS", new AcosFunction()), 
/* 188 */           Map.entry("ACOSH", new AcosHFunction()), 
/* 189 */           Map.entry("ACOSR", new AcosRFunction()), 
/* 190 */           Map.entry("ACOT", new AcotFunction()), 
/* 191 */           Map.entry("ACOTH", new AcotHFunction()), 
/* 192 */           Map.entry("ACOTR", new AcotRFunction()), 
/* 193 */           Map.entry("ASIN", new AsinFunction()), 
/* 194 */           Map.entry("ASINH", new AsinHFunction()), 
/* 195 */           Map.entry("ASINR", new AsinRFunction()), 
/* 196 */           Map.entry("ATAN", new AtanFunction()), 
/* 197 */           Map.entry("ATAN2", new Atan2Function()), 
/* 198 */           Map.entry("ATAN2R", new Atan2RFunction()), 
/* 199 */           Map.entry("ATANH", new AtanHFunction()), 
/* 200 */           Map.entry("ATANR", new AtanRFunction()), 
/* 201 */           Map.entry("COS", new CosFunction()), 
/* 202 */           Map.entry("COSH", new CosHFunction()), 
/* 203 */           Map.entry("COSR", new CosRFunction()), 
/* 204 */           Map.entry("COT", new CotFunction()), 
/* 205 */           Map.entry("COTH", new CotHFunction()), 
/* 206 */           Map.entry("COTR", new CotRFunction()), 
/* 207 */           Map.entry("CSC", new CscFunction()), 
/* 208 */           Map.entry("CSCH", new CscHFunction()), 
/* 209 */           Map.entry("CSCR", new CscRFunction()), 
/* 210 */           Map.entry("DEG", new DegFunction()), 
/* 211 */           Map.entry("RAD", new RadFunction()), 
/* 212 */           Map.entry("SIN", new SinFunction()), 
/* 213 */           Map.entry("SINH", new SinHFunction()), 
/* 214 */           Map.entry("SINR", new SinRFunction()), 
/* 215 */           Map.entry("SEC", new SecFunction()), 
/* 216 */           Map.entry("SECH", new SecHFunction()), 
/* 217 */           Map.entry("SECR", new SecRFunction()), 
/* 218 */           Map.entry("TAN", new TanFunction()), 
/* 219 */           Map.entry("TANH", new TanHFunction()), 
/* 220 */           Map.entry("TANR", new TanRFunction()), 
/*     */           
/* 222 */           Map.entry("STR_CONTAINS", new StringContains()), 
/* 223 */           Map.entry("STR_LOWER", new StringLowerFunction()), 
/* 224 */           Map.entry("STR_UPPER", new StringUpperFunction()) }); } @Generated private static boolean $default$stripTrailingZeros() { return true; }
/*     */   @Generated private static boolean $default$allowOverwriteConstants() { return true; }
/*     */   @Generated ExpressionConfiguration(OperatorDictionaryIfc operatorDictionary, FunctionDictionaryIfc functionDictionary, MathContext mathContext, Supplier<DataAccessorIfc> dataAccessorSupplier, Map<String, EvaluationValue> defaultConstants, boolean arraysAllowed, boolean structuresAllowed, boolean implicitMultiplicationAllowed, int powerOfPrecedence, int decimalPlacesRounding, boolean stripTrailingZeros, boolean allowOverwriteConstants) { this.operatorDictionary = operatorDictionary; this.functionDictionary = functionDictionary; this.mathContext = mathContext; this.dataAccessorSupplier = dataAccessorSupplier; this.defaultConstants = defaultConstants; this.arraysAllowed = arraysAllowed; this.structuresAllowed = structuresAllowed; this.implicitMultiplicationAllowed = implicitMultiplicationAllowed; this.powerOfPrecedence = powerOfPrecedence; this.decimalPlacesRounding = decimalPlacesRounding; this.stripTrailingZeros = stripTrailingZeros; this.allowOverwriteConstants = allowOverwriteConstants; }
/* 227 */   @Generated public MathContext getMathContext() { return this.mathContext; }
/*     */   @Generated public static ExpressionConfigurationBuilder builder() { return new ExpressionConfigurationBuilder(); }
/*     */   @Generated public static class ExpressionConfigurationBuilder {
/*     */     @Generated private boolean operatorDictionary$set;
/*     */     @Generated private OperatorDictionaryIfc operatorDictionary$value;
/*     */     @Generated private boolean functionDictionary$set;
/*     */     @Generated private FunctionDictionaryIfc functionDictionary$value;
/*     */     @Generated private boolean mathContext$set;
/* 235 */     @Generated private MathContext mathContext$value; @Generated private boolean dataAccessorSupplier$set; @Generated private Supplier<DataAccessorIfc> dataAccessorSupplier$value; @Generated private boolean defaultConstants$set; @Generated private Map<String, EvaluationValue> defaultConstants$value; @Generated private boolean arraysAllowed$set; @Generated private boolean arraysAllowed$value; @Generated private boolean structuresAllowed$set; @Generated private boolean structuresAllowed$value; @Generated private boolean implicitMultiplicationAllowed$set; @Generated private boolean implicitMultiplicationAllowed$value; @Generated private boolean powerOfPrecedence$set; @Generated private int powerOfPrecedence$value; @Generated private boolean decimalPlacesRounding$set; @Generated private int decimalPlacesRounding$value; @Generated private boolean stripTrailingZeros$set; @Generated private boolean stripTrailingZeros$value; @Generated private boolean allowOverwriteConstants$set; @Generated private boolean allowOverwriteConstants$value; @Generated public ExpressionConfigurationBuilder operatorDictionary(OperatorDictionaryIfc operatorDictionary) { this.operatorDictionary$value = operatorDictionary; this.operatorDictionary$set = true; return this; } @Generated public ExpressionConfigurationBuilder functionDictionary(FunctionDictionaryIfc functionDictionary) { this.functionDictionary$value = functionDictionary; this.functionDictionary$set = true; return this; } @Generated public ExpressionConfigurationBuilder mathContext(MathContext mathContext) { this.mathContext$value = mathContext; this.mathContext$set = true; return this; } @Generated public ExpressionConfigurationBuilder dataAccessorSupplier(Supplier<DataAccessorIfc> dataAccessorSupplier) { this.dataAccessorSupplier$value = dataAccessorSupplier; this.dataAccessorSupplier$set = true; return this; } @Generated public ExpressionConfigurationBuilder defaultConstants(Map<String, EvaluationValue> defaultConstants) { this.defaultConstants$value = defaultConstants; this.defaultConstants$set = true; return this; } @Generated public ExpressionConfigurationBuilder arraysAllowed(boolean arraysAllowed) { this.arraysAllowed$value = arraysAllowed; this.arraysAllowed$set = true; return this; } @Generated public ExpressionConfigurationBuilder structuresAllowed(boolean structuresAllowed) { this.structuresAllowed$value = structuresAllowed; this.structuresAllowed$set = true; return this; } @Generated public ExpressionConfigurationBuilder implicitMultiplicationAllowed(boolean implicitMultiplicationAllowed) { this.implicitMultiplicationAllowed$value = implicitMultiplicationAllowed; this.implicitMultiplicationAllowed$set = true; return this; } @Generated public ExpressionConfigurationBuilder powerOfPrecedence(int powerOfPrecedence) { this.powerOfPrecedence$value = powerOfPrecedence; this.powerOfPrecedence$set = true; return this; } @Generated public ExpressionConfigurationBuilder decimalPlacesRounding(int decimalPlacesRounding) { this.decimalPlacesRounding$value = decimalPlacesRounding; this.decimalPlacesRounding$set = true; return this; } @Generated public ExpressionConfigurationBuilder stripTrailingZeros(boolean stripTrailingZeros) { this.stripTrailingZeros$value = stripTrailingZeros; this.stripTrailingZeros$set = true; return this; } @Generated public ExpressionConfigurationBuilder allowOverwriteConstants(boolean allowOverwriteConstants) { this.allowOverwriteConstants$value = allowOverwriteConstants; this.allowOverwriteConstants$set = true; return this; } @Generated public ExpressionConfiguration build() { OperatorDictionaryIfc operatorDictionary$value = this.operatorDictionary$value; if (!this.operatorDictionary$set) operatorDictionary$value = ExpressionConfiguration.$default$operatorDictionary();  FunctionDictionaryIfc functionDictionary$value = this.functionDictionary$value; if (!this.functionDictionary$set) functionDictionary$value = ExpressionConfiguration.$default$functionDictionary();  MathContext mathContext$value = this.mathContext$value; if (!this.mathContext$set) mathContext$value = ExpressionConfiguration.$default$mathContext();  Supplier<DataAccessorIfc> dataAccessorSupplier$value = this.dataAccessorSupplier$value; if (!this.dataAccessorSupplier$set) dataAccessorSupplier$value = ExpressionConfiguration.$default$dataAccessorSupplier();  Map<String, EvaluationValue> defaultConstants$value = this.defaultConstants$value; if (!this.defaultConstants$set) defaultConstants$value = ExpressionConfiguration.$default$defaultConstants();  boolean arraysAllowed$value = this.arraysAllowed$value; if (!this.arraysAllowed$set) arraysAllowed$value = ExpressionConfiguration.$default$arraysAllowed();  boolean structuresAllowed$value = this.structuresAllowed$value; if (!this.structuresAllowed$set) structuresAllowed$value = ExpressionConfiguration.$default$structuresAllowed();  boolean implicitMultiplicationAllowed$value = this.implicitMultiplicationAllowed$value; if (!this.implicitMultiplicationAllowed$set) implicitMultiplicationAllowed$value = ExpressionConfiguration.$default$implicitMultiplicationAllowed();  int powerOfPrecedence$value = this.powerOfPrecedence$value; if (!this.powerOfPrecedence$set) powerOfPrecedence$value = ExpressionConfiguration.$default$powerOfPrecedence();  int decimalPlacesRounding$value = this.decimalPlacesRounding$value; if (!this.decimalPlacesRounding$set) decimalPlacesRounding$value = ExpressionConfiguration.$default$decimalPlacesRounding();  boolean stripTrailingZeros$value = this.stripTrailingZeros$value; if (!this.stripTrailingZeros$set) stripTrailingZeros$value = ExpressionConfiguration.$default$stripTrailingZeros();  boolean allowOverwriteConstants$value = this.allowOverwriteConstants$value; if (!this.allowOverwriteConstants$set) allowOverwriteConstants$value = ExpressionConfiguration.$default$allowOverwriteConstants();  return new ExpressionConfiguration(operatorDictionary$value, functionDictionary$value, mathContext$value, dataAccessorSupplier$value, defaultConstants$value, arraysAllowed$value, structuresAllowed$value, implicitMultiplicationAllowed$value, powerOfPrecedence$value, decimalPlacesRounding$value, stripTrailingZeros$value, allowOverwriteConstants$value); } @Generated public String toString() { return "ExpressionConfiguration.ExpressionConfigurationBuilder(operatorDictionary$value=" + this.operatorDictionary$value + ", functionDictionary$value=" + this.functionDictionary$value + ", mathContext$value=" + this.mathContext$value + ", dataAccessorSupplier$value=" + this.dataAccessorSupplier$value + ", defaultConstants$value=" + this.defaultConstants$value + ", arraysAllowed$value=" + this.arraysAllowed$value + ", structuresAllowed$value=" + this.structuresAllowed$value + ", implicitMultiplicationAllowed$value=" + this.implicitMultiplicationAllowed$value + ", powerOfPrecedence$value=" + this.powerOfPrecedence$value + ", decimalPlacesRounding$value=" + this.decimalPlacesRounding$value + ", stripTrailingZeros$value=" + this.stripTrailingZeros$value + ", allowOverwriteConstants$value=" + this.allowOverwriteConstants$value + ")"; } } public static final Map<String, EvaluationValue> StandardConstants = Collections.unmodifiableMap(getStandardConstants()); public static final int DECIMAL_PLACES_ROUNDING_UNLIMITED = -1; @Generated public Supplier<DataAccessorIfc> getDataAccessorSupplier() { return this.dataAccessorSupplier; }
/*     */   public static final MathContext DEFAULT_MATH_CONTEXT = new MathContext(68, RoundingMode.HALF_EVEN); private final OperatorDictionaryIfc operatorDictionary; private final FunctionDictionaryIfc functionDictionary; private final MathContext mathContext; private final Supplier<DataAccessorIfc> dataAccessorSupplier; private final Map<String, EvaluationValue> defaultConstants; private final boolean arraysAllowed; private final boolean structuresAllowed; private final boolean implicitMultiplicationAllowed; private final int powerOfPrecedence; private final int decimalPlacesRounding; private final boolean stripTrailingZeros; private final boolean allowOverwriteConstants; @Generated
/*     */   public OperatorDictionaryIfc getOperatorDictionary() { return this.operatorDictionary; } @Generated
/*     */   public FunctionDictionaryIfc getFunctionDictionary() {
/*     */     return this.functionDictionary;
/*     */   } @Generated
/*     */   public Map<String, EvaluationValue> getDefaultConstants() {
/* 242 */     return this.defaultConstants; } @Generated
/* 243 */   private static Map<String, EvaluationValue> $default$defaultConstants() { return getStandardConstants(); }
/*     */    @Generated
/*     */   public boolean isArraysAllowed() {
/* 246 */     return this.arraysAllowed;
/*     */   } @Generated
/*     */   public boolean isStructuresAllowed() {
/* 249 */     return this.structuresAllowed;
/*     */   } @Generated
/*     */   public boolean isImplicitMultiplicationAllowed() {
/* 252 */     return this.implicitMultiplicationAllowed;
/*     */   }
/*     */ 
/*     */   
/*     */   @Generated
/*     */   public int getPowerOfPrecedence() {
/* 258 */     return this.powerOfPrecedence;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Generated
/*     */   public int getDecimalPlacesRounding() {
/* 265 */     return this.decimalPlacesRounding;
/*     */   }
/*     */ 
/*     */   
/*     */   @Generated
/*     */   public boolean isStripTrailingZeros() {
/* 271 */     return this.stripTrailingZeros;
/*     */   }
/*     */ 
/*     */   
/*     */   @Generated
/*     */   public boolean isAllowOverwriteConstants() {
/* 277 */     return this.allowOverwriteConstants;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ExpressionConfiguration defaultConfiguration() {
/* 285 */     return builder().build();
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
/*     */   @SafeVarargs
/*     */   public final ExpressionConfiguration withAdditionalOperators(Map.Entry<String, OperatorIfc>... operators) {
/* 306 */     Arrays.<Map.Entry<String, OperatorIfc>>stream(operators)
/* 307 */       .forEach(entry -> this.operatorDictionary.addOperator((String)entry.getKey(), (OperatorIfc)entry.getValue()));
/* 308 */     return this;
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
/*     */   @SafeVarargs
/*     */   public final ExpressionConfiguration withAdditionalFunctions(Map.Entry<String, FunctionIfc>... functions) {
/* 329 */     Arrays.<Map.Entry<String, FunctionIfc>>stream(functions)
/* 330 */       .forEach(entry -> this.functionDictionary.addFunction((String)entry.getKey(), (FunctionIfc)entry.getValue()));
/* 331 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   private static Map<String, EvaluationValue> getStandardConstants() {
/* 336 */     Map<String, EvaluationValue> constants = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
/*     */     
/* 338 */     constants.put("TRUE", new EvaluationValue(Boolean.valueOf(true)));
/* 339 */     constants.put("FALSE", new EvaluationValue(Boolean.valueOf(false)));
/* 340 */     constants.put("PI", new EvaluationValue(new BigDecimal("3.1415926535897932384626433832795028841971693993751058209749445923078164062862089986280348253421170679")));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 345 */     constants.put("E", new EvaluationValue(new BigDecimal("2.71828182845904523536028747135266249775724709369995957496696762772407663")));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 351 */     return constants;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\config\ExpressionConfiguration.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */