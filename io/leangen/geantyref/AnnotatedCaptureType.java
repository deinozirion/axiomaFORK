package io.leangen.geantyref;

import java.lang.reflect.AnnotatedType;
import java.lang.reflect.AnnotatedTypeVariable;
import java.lang.reflect.AnnotatedWildcardType;

interface AnnotatedCaptureType extends AnnotatedType {
  AnnotatedType[] getAnnotatedUpperBounds();
  
  AnnotatedType[] getAnnotatedLowerBounds();
  
  AnnotatedTypeVariable getAnnotatedTypeVariable();
  
  AnnotatedWildcardType getAnnotatedWildcardType();
  
  void setAnnotatedUpperBounds(AnnotatedType[] paramArrayOfAnnotatedType);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\AnnotatedCaptureType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */