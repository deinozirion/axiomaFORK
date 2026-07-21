/*     */ package com.ezylang.axiom.evalex.data;
/*     */ 
/*     */ import com.ezylang.axiom.evalex.parser.ASTNode;
/*     */ import java.math.BigDecimal;
/*     */ import java.math.BigInteger;
/*     */ import java.math.MathContext;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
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
/*     */ public final class EvaluationValue
/*     */   implements Comparable<EvaluationValue>
/*     */ {
/*     */   private final Object value;
/*     */   private final DataType dataType;
/*     */   
/*     */   @Generated
/*     */   public boolean equals(Object o) {
/*  35 */     if (o == this) return true;  if (!(o instanceof EvaluationValue)) return false;  EvaluationValue other = (EvaluationValue)o; Object this$value = getValue(), other$value = other.getValue(); if ((this$value == null) ? (other$value != null) : !this$value.equals(other$value)) return false;  Object this$dataType = getDataType(), other$dataType = other.getDataType(); return !((this$dataType == null) ? (other$dataType != null) : !this$dataType.equals(other$dataType)); } @Generated public int hashCode() { int PRIME = 59; result = 1; Object $value = getValue(); result = result * 59 + (($value == null) ? 43 : $value.hashCode()); Object $dataType = getDataType(); return result * 59 + (($dataType == null) ? 43 : $dataType.hashCode()); } @Generated public String toString() { return "EvaluationValue(value=" + getValue() + ", dataType=" + getDataType() + ")"; }
/*     */ 
/*     */ 
/*     */   
/*     */   public enum DataType
/*     */   {
/*  41 */     STRING,
/*     */     
/*  43 */     NUMBER,
/*     */     
/*  45 */     BOOLEAN,
/*     */     
/*  47 */     ARRAY,
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  52 */     STRUCTURE,
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  57 */     EXPRESSION_NODE;
/*     */   }
/*     */   @Generated
/*  60 */   public Object getValue() { return this.value; } @Generated
/*     */   public DataType getDataType() {
/*  62 */     return this.dataType;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EvaluationValue(Object value) {
/*  93 */     BigDecimal number = convertToBigDecimal(value);
/*  94 */     if (number != null) {
/*  95 */       this.dataType = DataType.NUMBER;
/*  96 */       this.value = number;
/*  97 */     } else if (value instanceof CharSequence) {
/*  98 */       this.dataType = DataType.STRING;
/*  99 */       this.value = ((CharSequence)value).toString();
/* 100 */     } else if (value instanceof Character) {
/* 101 */       this.dataType = DataType.STRING;
/* 102 */       this.value = ((Character)value).toString();
/* 103 */     } else if (value instanceof Boolean) {
/* 104 */       this.dataType = DataType.BOOLEAN;
/* 105 */       this.value = value;
/* 106 */     } else if (value instanceof ASTNode) {
/* 107 */       this.dataType = DataType.EXPRESSION_NODE;
/* 108 */       this.value = value;
/* 109 */     } else if (value instanceof List) {
/* 110 */       this.dataType = DataType.ARRAY;
/* 111 */       this.value = convertToList((List)value);
/* 112 */     } else if (value instanceof Map) {
/* 113 */       this.dataType = DataType.STRUCTURE;
/* 114 */       this.value = convertMapStructure((Map<?, ?>)value);
/*     */     } else {
/* 116 */       throw new IllegalArgumentException("Unsupported data type '" + value
/* 117 */           .getClass().getName() + "'");
/*     */     } 
/*     */   }
/*     */   
/*     */   public EvaluationValue(double value, MathContext mathContext) {
/* 122 */     this.dataType = DataType.NUMBER;
/* 123 */     this.value = new BigDecimal(Double.toString(value), mathContext);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Map<String, EvaluationValue> convertMapStructure(Map<?, ?> value) {
/* 132 */     Map<String, EvaluationValue> structure = new HashMap<>();
/* 133 */     for (Map.Entry<?, ?> entry : value.entrySet()) {
/* 134 */       String name = entry.getKey().toString();
/* 135 */       structure.put(name, new EvaluationValue(entry.getValue()));
/*     */     } 
/* 137 */     return structure;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<EvaluationValue> convertToList(List<?> value) {
/* 146 */     List<EvaluationValue> array = new ArrayList<>();
/* 147 */     value.forEach(element -> array.add(new EvaluationValue(element)));
/* 148 */     return array;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private BigDecimal convertToBigDecimal(Object value) {
/* 158 */     if (value instanceof BigDecimal)
/* 159 */       return (BigDecimal)value; 
/* 160 */     if (value instanceof Double)
/* 161 */       return BigDecimal.valueOf(((Double)value).doubleValue()); 
/* 162 */     if (value instanceof Float)
/* 163 */       return BigDecimal.valueOf(((Float)value).floatValue()); 
/* 164 */     if (value instanceof Integer)
/* 165 */       return BigDecimal.valueOf(((Integer)value).intValue()); 
/* 166 */     if (value instanceof Long)
/* 167 */       return BigDecimal.valueOf(((Long)value).longValue()); 
/* 168 */     if (value instanceof Short)
/* 169 */       return BigDecimal.valueOf(((Short)value).shortValue()); 
/* 170 */     if (value instanceof Byte) {
/* 171 */       return BigDecimal.valueOf(((Byte)value).byteValue());
/*     */     }
/* 173 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isNumberValue() {
/* 183 */     return (getDataType() == DataType.NUMBER);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isStringValue() {
/* 192 */     return (getDataType() == DataType.STRING);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isBooleanValue() {
/* 201 */     return (getDataType() == DataType.BOOLEAN);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isArrayValue() {
/* 210 */     return (getDataType() == DataType.ARRAY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isStructureValue() {
/* 219 */     return (getDataType() == DataType.STRUCTURE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isExpressionNode() {
/* 228 */     return (getDataType() == DataType.EXPRESSION_NODE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static EvaluationValue numberOfString(String value, MathContext mathContext) {
/* 238 */     if (value.startsWith("0x") || value.startsWith("0X")) {
/* 239 */       BigInteger hexToInteger = new BigInteger(value.substring(2), 16);
/* 240 */       return new EvaluationValue(new BigDecimal(hexToInteger, mathContext));
/*     */     } 
/* 242 */     return new EvaluationValue(new BigDecimal(value, mathContext));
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
/*     */   public BigDecimal getNumberValue() {
/* 259 */     switch (getDataType()) {
/*     */       case NUMBER:
/* 261 */         return (BigDecimal)this.value;
/*     */       case BOOLEAN:
/* 263 */         return Boolean.TRUE.equals(this.value) ? BigDecimal.ONE : BigDecimal.ZERO;
/*     */       case STRING:
/* 265 */         return Boolean.parseBoolean((String)this.value) ? BigDecimal.ONE : BigDecimal.ZERO;
/*     */     } 
/* 267 */     return BigDecimal.ZERO;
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
/*     */   public String getStringValue() {
/* 283 */     if (getDataType() == DataType.NUMBER) {
/* 284 */       return ((BigDecimal)this.value).toPlainString();
/*     */     }
/* 286 */     return this.value.toString();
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
/*     */   public Boolean getBooleanValue() {
/* 301 */     switch (getDataType()) {
/*     */       case NUMBER:
/* 303 */         return Boolean.valueOf(!this.value.equals(BigDecimal.ZERO));
/*     */       case BOOLEAN:
/* 305 */         return (Boolean)this.value;
/*     */       case STRING:
/* 307 */         return Boolean.valueOf(Boolean.parseBoolean((String)this.value));
/*     */     } 
/* 309 */     return Boolean.valueOf(false);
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
/*     */   public List<EvaluationValue> getArrayValue() {
/* 321 */     if (isArrayValue()) {
/* 322 */       return (List<EvaluationValue>)this.value;
/*     */     }
/* 324 */     return Collections.emptyList();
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
/*     */   public Map<String, EvaluationValue> getStructureValue() {
/* 336 */     if (isStructureValue()) {
/* 337 */       return (Map<String, EvaluationValue>)this.value;
/*     */     }
/* 339 */     return Collections.emptyMap();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ASTNode getExpressionNode() {
/* 349 */     return isExpressionNode() ? (ASTNode)getValue() : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public int compareTo(EvaluationValue toCompare) {
/* 354 */     switch (getDataType()) {
/*     */       case NUMBER:
/* 356 */         return getNumberValue().compareTo(toCompare.getNumberValue());
/*     */       case BOOLEAN:
/* 358 */         return getBooleanValue().compareTo(toCompare.getBooleanValue());
/*     */     } 
/* 360 */     return getStringValue().compareTo(toCompare.getStringValue());
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\data\EvaluationValue.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */