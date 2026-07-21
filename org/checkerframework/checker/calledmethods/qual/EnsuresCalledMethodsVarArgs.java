package org.checkerframework.checker.calledmethods.qual;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
public @interface EnsuresCalledMethodsVarArgs {
  String[] value();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\checkerframework\checker\calledmethods\qual\EnsuresCalledMethodsVarArgs.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */