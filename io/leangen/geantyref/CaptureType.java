package io.leangen.geantyref;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

public interface CaptureType extends Type {
  Type[] getUpperBounds();
  
  void setUpperBounds(Type[] paramArrayOfType);
  
  Type[] getLowerBounds();
  
  TypeVariable<?> getTypeVariable();
  
  WildcardType getWildcardType();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\CaptureType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */