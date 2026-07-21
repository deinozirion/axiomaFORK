package org.apache.bcel.util;

import org.apache.bcel.classfile.JavaClass;

public interface Repository {
  void clear();
  
  JavaClass findClass(String paramString);
  
  ClassPath getClassPath();
  
  JavaClass loadClass(Class<?> paramClass) throws ClassNotFoundException;
  
  JavaClass loadClass(String paramString) throws ClassNotFoundException;
  
  void removeClass(JavaClass paramJavaClass);
  
  void storeClass(JavaClass paramJavaClass);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\Repository.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */