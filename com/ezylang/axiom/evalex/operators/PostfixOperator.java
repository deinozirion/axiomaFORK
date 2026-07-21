package com.ezylang.axiom.evalex.operators;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface PostfixOperator {
  int precedence() default 60;
  
  boolean leftAssociative() default true;
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\operators\PostfixOperator.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */