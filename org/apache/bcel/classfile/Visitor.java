package org.apache.bcel.classfile;

public interface Visitor {
  void visitAnnotation(Annotations paramAnnotations);
  
  void visitAnnotationDefault(AnnotationDefault paramAnnotationDefault);
  
  void visitAnnotationEntry(AnnotationEntry paramAnnotationEntry);
  
  void visitBootstrapMethods(BootstrapMethods paramBootstrapMethods);
  
  void visitCode(Code paramCode);
  
  void visitCodeException(CodeException paramCodeException);
  
  void visitConstantClass(ConstantClass paramConstantClass);
  
  void visitConstantDouble(ConstantDouble paramConstantDouble);
  
  default void visitConstantDynamic(ConstantDynamic constantDynamic) {}
  
  void visitConstantFieldref(ConstantFieldref paramConstantFieldref);
  
  void visitConstantFloat(ConstantFloat paramConstantFloat);
  
  void visitConstantInteger(ConstantInteger paramConstantInteger);
  
  void visitConstantInterfaceMethodref(ConstantInterfaceMethodref paramConstantInterfaceMethodref);
  
  void visitConstantInvokeDynamic(ConstantInvokeDynamic paramConstantInvokeDynamic);
  
  void visitConstantLong(ConstantLong paramConstantLong);
  
  void visitConstantMethodHandle(ConstantMethodHandle paramConstantMethodHandle);
  
  void visitConstantMethodref(ConstantMethodref paramConstantMethodref);
  
  void visitConstantMethodType(ConstantMethodType paramConstantMethodType);
  
  void visitConstantModule(ConstantModule paramConstantModule);
  
  void visitConstantNameAndType(ConstantNameAndType paramConstantNameAndType);
  
  void visitConstantPackage(ConstantPackage paramConstantPackage);
  
  void visitConstantPool(ConstantPool paramConstantPool);
  
  void visitConstantString(ConstantString paramConstantString);
  
  void visitConstantUtf8(ConstantUtf8 paramConstantUtf8);
  
  void visitConstantValue(ConstantValue paramConstantValue);
  
  void visitDeprecated(Deprecated paramDeprecated);
  
  void visitEnclosingMethod(EnclosingMethod paramEnclosingMethod);
  
  void visitExceptionTable(ExceptionTable paramExceptionTable);
  
  void visitField(Field paramField);
  
  void visitInnerClass(InnerClass paramInnerClass);
  
  void visitInnerClasses(InnerClasses paramInnerClasses);
  
  void visitJavaClass(JavaClass paramJavaClass);
  
  void visitLineNumber(LineNumber paramLineNumber);
  
  void visitLineNumberTable(LineNumberTable paramLineNumberTable);
  
  void visitLocalVariable(LocalVariable paramLocalVariable);
  
  void visitLocalVariableTable(LocalVariableTable paramLocalVariableTable);
  
  void visitLocalVariableTypeTable(LocalVariableTypeTable paramLocalVariableTypeTable);
  
  void visitMethod(Method paramMethod);
  
  default void visitMethodParameter(MethodParameter obj) {}
  
  void visitMethodParameters(MethodParameters paramMethodParameters);
  
  default void visitModule(Module constantModule) {}
  
  default void visitModuleExports(ModuleExports constantModule) {}
  
  default void visitModuleMainClass(ModuleMainClass obj) {}
  
  default void visitModuleOpens(ModuleOpens constantModule) {}
  
  default void visitModulePackages(ModulePackages constantModule) {}
  
  default void visitModuleProvides(ModuleProvides constantModule) {}
  
  default void visitModuleRequires(ModuleRequires constantModule) {}
  
  default void visitNestHost(NestHost obj) {}
  
  default void visitNestMembers(NestMembers obj) {}
  
  void visitParameterAnnotation(ParameterAnnotations paramParameterAnnotations);
  
  void visitParameterAnnotationEntry(ParameterAnnotationEntry paramParameterAnnotationEntry);
  
  void visitSignature(Signature paramSignature);
  
  void visitSourceFile(SourceFile paramSourceFile);
  
  void visitStackMap(StackMap paramStackMap);
  
  void visitStackMapEntry(StackMapEntry paramStackMapEntry);
  
  void visitSynthetic(Synthetic paramSynthetic);
  
  void visitUnknown(Unknown paramUnknown);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\Visitor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */