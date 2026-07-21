/*    */ package com.ezylang.axiom.evalex.functions;
/*    */ 
/*    */ import lombok.Generated;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class FunctionParameterDefinition
/*    */ {
/*    */   private final String name;
/*    */   private final boolean isVarArg;
/*    */   private final boolean isLazy;
/*    */   private final boolean nonZero;
/*    */   private final boolean nonNegative;
/*    */   
/*    */   @Generated
/*    */   public boolean equals(Object o) {
/* 22 */     if (o == this) return true;  if (!(o instanceof FunctionParameterDefinition)) return false;  FunctionParameterDefinition other = (FunctionParameterDefinition)o; if (isVarArg() != other.isVarArg()) return false;  if (isLazy() != other.isLazy()) return false;  if (isNonZero() != other.isNonZero()) return false;  if (isNonNegative() != other.isNonNegative()) return false;  Object this$name = getName(), other$name = other.getName(); return !((this$name == null) ? (other$name != null) : !this$name.equals(other$name)); } @Generated public int hashCode() { int PRIME = 59; result = 1; result = result * 59 + (isVarArg() ? 79 : 97); result = result * 59 + (isLazy() ? 79 : 97); result = result * 59 + (isNonZero() ? 79 : 97); result = result * 59 + (isNonNegative() ? 79 : 97); Object $name = getName(); return result * 59 + (($name == null) ? 43 : $name.hashCode()); } @Generated public String toString() { return "FunctionParameterDefinition(name=" + getName() + ", isVarArg=" + isVarArg() + ", isLazy=" + isLazy() + ", nonZero=" + isNonZero() + ", nonNegative=" + isNonNegative() + ")"; } @Generated
/* 23 */   FunctionParameterDefinition(String name, boolean isVarArg, boolean isLazy, boolean nonZero, boolean nonNegative) { this.name = name; this.isVarArg = isVarArg; this.isLazy = isLazy; this.nonZero = nonZero; this.nonNegative = nonNegative; } @Generated public static FunctionParameterDefinitionBuilder builder() { return new FunctionParameterDefinitionBuilder(); } @Generated public static class FunctionParameterDefinitionBuilder { @Generated private String name; @Generated private boolean isVarArg; @Generated public FunctionParameterDefinitionBuilder name(String name) { this.name = name; return this; } @Generated private boolean isLazy; @Generated private boolean nonZero; @Generated private boolean nonNegative; @Generated public FunctionParameterDefinitionBuilder isVarArg(boolean isVarArg) { this.isVarArg = isVarArg; return this; } @Generated public FunctionParameterDefinitionBuilder isLazy(boolean isLazy) { this.isLazy = isLazy; return this; } @Generated public FunctionParameterDefinitionBuilder nonZero(boolean nonZero) { this.nonZero = nonZero; return this; } @Generated public FunctionParameterDefinitionBuilder nonNegative(boolean nonNegative) { this.nonNegative = nonNegative; return this; } @Generated public FunctionParameterDefinition build() { return new FunctionParameterDefinition(this.name, this.isVarArg, this.isLazy, this.nonZero, this.nonNegative); } @Generated public String toString() { return "FunctionParameterDefinition.FunctionParameterDefinitionBuilder(name=" + this.name + ", isVarArg=" + this.isVarArg + ", isLazy=" + this.isLazy + ", nonZero=" + this.nonZero + ", nonNegative=" + this.nonNegative + ")"; }
/*    */      }
/*    */   @Generated
/*    */   public String getName() {
/* 27 */     return this.name;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Generated
/*    */   public boolean isVarArg() {
/* 34 */     return this.isVarArg;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Generated
/*    */   public boolean isLazy() {
/* 42 */     return this.isLazy;
/*    */   } @Generated
/*    */   public boolean isNonZero() {
/* 45 */     return this.nonZero;
/*    */   } @Generated
/*    */   public boolean isNonNegative() {
/* 48 */     return this.nonNegative;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\functions\FunctionParameterDefinition.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */