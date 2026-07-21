package com.ezylang.axiom.evalex.functions;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Target({ElementType.TYPE})
@Repeatable(FunctionParameters.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface FunctionParameter {
  String name();
  
  boolean isLazy() default false;
  
  boolean isVarArg() default false;
  
  boolean nonZero() default false;
  
  boolean nonNegative() default false;
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\functions\FunctionParameter.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */