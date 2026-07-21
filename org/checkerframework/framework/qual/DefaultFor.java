package org.checkerframework.framework.qual;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.ANNOTATION_TYPE})
public @interface DefaultFor {
  TypeUseLocation[] value() default {};
  
  TypeKind[] typeKinds() default {};
  
  Class<?>[] types() default {};
  
  String[] names() default {};
  
  String[] namesExceptions() default {};
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\checkerframework\framework\qual\DefaultFor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */