/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import org.apache.bcel.classfile.ConstantCP;
/*     */ import org.apache.bcel.classfile.ConstantNameAndType;
/*     */ import org.apache.bcel.classfile.ConstantPool;
/*     */ import org.apache.bcel.classfile.ConstantUtf8;
/*     */ import org.apache.bcel.classfile.Utility;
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
/*     */ public abstract class FieldOrMethod
/*     */   extends CPInstruction
/*     */   implements LoadClass
/*     */ {
/*     */   FieldOrMethod() {}
/*     */   
/*     */   protected FieldOrMethod(short opcode, int index) {
/*  42 */     super(opcode, index);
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
/*     */   @Deprecated
/*     */   public String getClassName(ConstantPoolGen cpg) {
/*  55 */     ConstantPool cp = cpg.getConstantPool();
/*  56 */     ConstantCP cmr = (ConstantCP)cp.getConstant(getIndex());
/*  57 */     String className = cp.getConstantString(cmr.getClassIndex(), (byte)7);
/*  58 */     if (className.startsWith("["))
/*     */     {
/*  60 */       return "java.lang.Object";
/*     */     }
/*  62 */     return Utility.pathToPackage(className);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public ObjectType getClassType(ConstantPoolGen cpg) {
/*  72 */     return ObjectType.getInstance(getClassName(cpg));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectType getLoadClassType(ConstantPoolGen cpg) {
/*  83 */     ReferenceType rt = getReferenceType(cpg);
/*  84 */     if (rt instanceof ObjectType) {
/*  85 */       return (ObjectType)rt;
/*     */     }
/*  87 */     throw new ClassGenException(rt.getClass().getCanonicalName() + " " + rt.getSignature() + " does not represent an ObjectType");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName(ConstantPoolGen cpg) {
/*  94 */     ConstantPool cp = cpg.getConstantPool();
/*  95 */     ConstantCP cmr = (ConstantCP)cp.getConstant(getIndex());
/*  96 */     ConstantNameAndType cnat = (ConstantNameAndType)cp.getConstant(cmr.getNameAndTypeIndex());
/*  97 */     return ((ConstantUtf8)cp.getConstant(cnat.getNameIndex())).getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ReferenceType getReferenceType(ConstantPoolGen cpg) {
/* 108 */     ConstantPool cp = cpg.getConstantPool();
/* 109 */     ConstantCP cmr = (ConstantCP)cp.getConstant(getIndex());
/* 110 */     String className = cp.getConstantString(cmr.getClassIndex(), (byte)7);
/* 111 */     if (className.startsWith("[")) {
/* 112 */       return (ArrayType)Type.getType(className);
/*     */     }
/* 114 */     className = Utility.pathToPackage(className);
/* 115 */     return ObjectType.getInstance(className);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSignature(ConstantPoolGen cpg) {
/* 122 */     ConstantPool cp = cpg.getConstantPool();
/* 123 */     ConstantCP cmr = (ConstantCP)cp.getConstant(getIndex());
/* 124 */     ConstantNameAndType cnat = (ConstantNameAndType)cp.getConstant(cmr.getNameAndTypeIndex());
/* 125 */     return ((ConstantUtf8)cp.getConstant(cnat.getSignatureIndex())).getBytes();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\FieldOrMethod.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */