/*     */ package org.apache.bcel.verifier.statics;
/*     */ 
/*     */ import org.apache.bcel.classfile.AnnotationDefault;
/*     */ import org.apache.bcel.classfile.AnnotationEntry;
/*     */ import org.apache.bcel.classfile.Annotations;
/*     */ import org.apache.bcel.classfile.BootstrapMethods;
/*     */ import org.apache.bcel.classfile.Code;
/*     */ import org.apache.bcel.classfile.CodeException;
/*     */ import org.apache.bcel.classfile.ConstantClass;
/*     */ import org.apache.bcel.classfile.ConstantDouble;
/*     */ import org.apache.bcel.classfile.ConstantDynamic;
/*     */ import org.apache.bcel.classfile.ConstantFieldref;
/*     */ import org.apache.bcel.classfile.ConstantFloat;
/*     */ import org.apache.bcel.classfile.ConstantInteger;
/*     */ import org.apache.bcel.classfile.ConstantInterfaceMethodref;
/*     */ import org.apache.bcel.classfile.ConstantInvokeDynamic;
/*     */ import org.apache.bcel.classfile.ConstantLong;
/*     */ import org.apache.bcel.classfile.ConstantMethodHandle;
/*     */ import org.apache.bcel.classfile.ConstantMethodType;
/*     */ import org.apache.bcel.classfile.ConstantMethodref;
/*     */ import org.apache.bcel.classfile.ConstantModule;
/*     */ import org.apache.bcel.classfile.ConstantNameAndType;
/*     */ import org.apache.bcel.classfile.ConstantPackage;
/*     */ import org.apache.bcel.classfile.ConstantPool;
/*     */ import org.apache.bcel.classfile.ConstantString;
/*     */ import org.apache.bcel.classfile.ConstantUtf8;
/*     */ import org.apache.bcel.classfile.ConstantValue;
/*     */ import org.apache.bcel.classfile.Deprecated;
/*     */ import org.apache.bcel.classfile.EmptyVisitor;
/*     */ import org.apache.bcel.classfile.EnclosingMethod;
/*     */ import org.apache.bcel.classfile.ExceptionTable;
/*     */ import org.apache.bcel.classfile.Field;
/*     */ import org.apache.bcel.classfile.InnerClass;
/*     */ import org.apache.bcel.classfile.InnerClasses;
/*     */ import org.apache.bcel.classfile.JavaClass;
/*     */ import org.apache.bcel.classfile.LineNumber;
/*     */ import org.apache.bcel.classfile.LineNumberTable;
/*     */ import org.apache.bcel.classfile.LocalVariable;
/*     */ import org.apache.bcel.classfile.LocalVariableTable;
/*     */ import org.apache.bcel.classfile.LocalVariableTypeTable;
/*     */ import org.apache.bcel.classfile.Method;
/*     */ import org.apache.bcel.classfile.MethodParameters;
/*     */ import org.apache.bcel.classfile.NestMembers;
/*     */ import org.apache.bcel.classfile.Node;
/*     */ import org.apache.bcel.classfile.ParameterAnnotationEntry;
/*     */ import org.apache.bcel.classfile.ParameterAnnotations;
/*     */ import org.apache.bcel.classfile.Signature;
/*     */ import org.apache.bcel.classfile.SourceFile;
/*     */ import org.apache.bcel.classfile.StackMap;
/*     */ import org.apache.bcel.classfile.StackMapEntry;
/*     */ import org.apache.bcel.classfile.Synthetic;
/*     */ import org.apache.bcel.classfile.Unknown;
/*     */ import org.apache.bcel.classfile.Visitor;
/*     */ import org.apache.bcel.verifier.exc.AssertionViolatedException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StringRepresentation
/*     */   extends EmptyVisitor
/*     */ {
/*     */   private String tostring;
/*     */   private final Node n;
/*     */   
/*     */   public StringRepresentation(Node n) {
/*  91 */     this.n = n;
/*  92 */     n.accept((Visitor)this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 105 */     if (this.tostring == null) {
/* 106 */       throw new AssertionViolatedException("Please adapt '" + getClass() + "' to deal with objects of class '" + this.n.getClass() + "'.");
/*     */     }
/* 108 */     return this.tostring;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String toString(Node obj) {
/*     */     String ret;
/*     */     try {
/* 118 */       ret = obj.toString();
/*     */     
/*     */     }
/* 121 */     catch (RuntimeException e) {
/*     */ 
/*     */       
/* 124 */       String s = obj.getClass().getName();
/* 125 */       s = s.substring(s.lastIndexOf(".") + 1);
/* 126 */       ret = "<<" + s + ">>";
/*     */     } 
/* 128 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitAnnotation(Annotations obj) {
/* 138 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitAnnotationDefault(AnnotationDefault obj) {
/* 146 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitAnnotationEntry(AnnotationEntry obj) {
/* 154 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitBootstrapMethods(BootstrapMethods obj) {
/* 162 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitCode(Code obj) {
/* 174 */     this.tostring = "<CODE>";
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitCodeException(CodeException obj) {
/* 179 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantClass(ConstantClass obj) {
/* 184 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantDouble(ConstantDouble obj) {
/* 189 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitConstantDynamic(ConstantDynamic obj) {
/* 197 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantFieldref(ConstantFieldref obj) {
/* 202 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantFloat(ConstantFloat obj) {
/* 207 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantInteger(ConstantInteger obj) {
/* 212 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantInterfaceMethodref(ConstantInterfaceMethodref obj) {
/* 217 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitConstantInvokeDynamic(ConstantInvokeDynamic obj) {
/* 225 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantLong(ConstantLong obj) {
/* 230 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitConstantMethodHandle(ConstantMethodHandle obj) {
/* 238 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantMethodref(ConstantMethodref obj) {
/* 243 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitConstantMethodType(ConstantMethodType obj) {
/* 251 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitConstantModule(ConstantModule obj) {
/* 259 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantNameAndType(ConstantNameAndType obj) {
/* 264 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitConstantPackage(ConstantPackage obj) {
/* 272 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantPool(ConstantPool obj) {
/* 277 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantString(ConstantString obj) {
/* 282 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantUtf8(ConstantUtf8 obj) {
/* 287 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantValue(ConstantValue obj) {
/* 292 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitDeprecated(Deprecated obj) {
/* 297 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitEnclosingMethod(EnclosingMethod obj) {
/* 305 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitExceptionTable(ExceptionTable obj) {
/* 310 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitField(Field obj) {
/* 315 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitInnerClass(InnerClass obj) {
/* 320 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitInnerClasses(InnerClasses obj) {
/* 325 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitJavaClass(JavaClass obj) {
/* 330 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLineNumber(LineNumber obj) {
/* 335 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLineNumberTable(LineNumberTable obj) {
/* 340 */     this.tostring = "<LineNumberTable: " + toString((Node)obj) + ">";
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLocalVariable(LocalVariable obj) {
/* 345 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLocalVariableTable(LocalVariableTable obj) {
/* 350 */     this.tostring = "<LocalVariableTable: " + toString((Node)obj) + ">";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitLocalVariableTypeTable(LocalVariableTypeTable obj) {
/* 360 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitMethod(Method obj) {
/* 365 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitMethodParameters(MethodParameters obj) {
/* 373 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitNestMembers(NestMembers obj) {
/* 381 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitParameterAnnotation(ParameterAnnotations obj) {
/* 389 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitParameterAnnotationEntry(ParameterAnnotationEntry obj) {
/* 397 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitSignature(Signature obj) {
/* 402 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitSourceFile(SourceFile obj) {
/* 407 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitStackMap(StackMap obj) {
/* 412 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitStackMapEntry(StackMapEntry obj) {
/* 420 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitSynthetic(Synthetic obj) {
/* 425 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitUnknown(Unknown obj) {
/* 430 */     this.tostring = toString((Node)obj);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\statics\StringRepresentation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */