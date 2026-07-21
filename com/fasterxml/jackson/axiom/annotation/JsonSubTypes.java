package com.fasterxml.jackson.axiom.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@JacksonAnnotation
public @interface JsonSubTypes {
  Type[] value();
  
  boolean failOnRepeatedNames() default false;
  
  public static @interface Type {
    Class<?> value();
    
    String name() default "";
    
    String[] names() default {};
  }
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\annotation\JsonSubTypes.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */