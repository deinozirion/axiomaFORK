/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.util.StringTokenizer;
/*     */ import org.apache.bcel.Const;
/*     */ import org.apache.bcel.classfile.Constant;
/*     */ import org.apache.bcel.classfile.ConstantCP;
/*     */ import org.apache.bcel.classfile.ConstantPool;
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
/*     */ public abstract class InvokeInstruction
/*     */   extends FieldOrMethod
/*     */   implements ExceptionThrower, StackConsumer, StackProducer
/*     */ {
/*     */   InvokeInstruction() {}
/*     */   
/*     */   protected InvokeInstruction(short opcode, int index) {
/*  42 */     super(opcode, index);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int consumeStack(ConstantPoolGen cpg) {
/*     */     int sum;
/*  53 */     if (getOpcode() == 184 || getOpcode() == 186) {
/*  54 */       sum = 0;
/*     */     } else {
/*  56 */       sum = 1;
/*     */     } 
/*     */     
/*  59 */     String signature = getSignature(cpg);
/*  60 */     sum += Type.getArgumentTypesSize(signature);
/*  61 */     return sum;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type[] getArgumentTypes(ConstantPoolGen cpg) {
/*  68 */     return Type.getArgumentTypes(getSignature(cpg));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getClassName(ConstantPoolGen cpg) {
/*  79 */     ConstantPool cp = cpg.getConstantPool();
/*  80 */     ConstantCP cmr = (ConstantCP)cp.getConstant(getIndex());
/*  81 */     String className = cp.getConstantString(cmr.getClassIndex(), (byte)7);
/*  82 */     return Utility.pathToPackage(className);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMethodName(ConstantPoolGen cpg) {
/*  89 */     return getName(cpg);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type getReturnType(ConstantPoolGen cpg) {
/*  96 */     return Type.getReturnType(getSignature(cpg));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type getType(ConstantPoolGen cpg) {
/* 104 */     return getReturnType(cpg);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int produceStack(ConstantPoolGen cpg) {
/* 114 */     String signature = getSignature(cpg);
/* 115 */     return Type.getReturnTypeSize(signature);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(ConstantPool cp) {
/* 123 */     Constant c = cp.getConstant(getIndex());
/* 124 */     StringTokenizer tok = new StringTokenizer(cp.constantToString(c));
/*     */     
/* 126 */     String opcodeName = Const.getOpcodeName(getOpcode());
/*     */     
/* 128 */     StringBuilder sb = new StringBuilder(opcodeName);
/* 129 */     if (tok.hasMoreTokens()) {
/* 130 */       sb.append(" ");
/* 131 */       sb.append(tok.nextToken().replace('.', '/'));
/* 132 */       if (tok.hasMoreTokens()) {
/* 133 */         sb.append(tok.nextToken());
/*     */       }
/*     */     } 
/*     */     
/* 137 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\InvokeInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */