/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.ExceptionConst;
/*     */ import org.apache.bcel.classfile.ConstantInvokeDynamic;
/*     */ import org.apache.bcel.classfile.ConstantNameAndType;
/*     */ import org.apache.bcel.classfile.ConstantPool;
/*     */ import org.apache.bcel.util.ByteSequence;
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
/*     */ 
/*     */ public class INVOKEDYNAMIC
/*     */   extends InvokeInstruction
/*     */ {
/*     */   INVOKEDYNAMIC() {}
/*     */   
/*     */   public INVOKEDYNAMIC(int index) {
/*  46 */     super((short)186, index);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(Visitor v) {
/*  57 */     v.visitExceptionThrower(this);
/*  58 */     v.visitTypedInstruction(this);
/*  59 */     v.visitStackConsumer(this);
/*  60 */     v.visitStackProducer(this);
/*  61 */     v.visitLoadClass(this);
/*  62 */     v.visitCPInstruction(this);
/*  63 */     v.visitFieldOrMethod(this);
/*  64 */     v.visitInvokeInstruction(this);
/*  65 */     v.visitINVOKEDYNAMIC(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream out) throws IOException {
/*  75 */     out.writeByte(getOpcode());
/*  76 */     out.writeShort(getIndex());
/*  77 */     out.writeByte(0);
/*  78 */     out.writeByte(0);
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
/*  89 */     ConstantPool cp = cpg.getConstantPool();
/*  90 */     ConstantInvokeDynamic cid = (ConstantInvokeDynamic)cp.getConstant(getIndex(), (byte)18, ConstantInvokeDynamic.class);
/*  91 */     return ((ConstantNameAndType)cp.getConstant(cid.getNameAndTypeIndex(), ConstantNameAndType.class)).getName(cp);
/*     */   }
/*     */ 
/*     */   
/*     */   public Class<?>[] getExceptions() {
/*  96 */     return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_INTERFACE_METHOD_RESOLUTION, new Class[] { ExceptionConst.UNSATISFIED_LINK_ERROR, ExceptionConst.ABSTRACT_METHOD_ERROR, ExceptionConst.ILLEGAL_ACCESS_ERROR, ExceptionConst.INCOMPATIBLE_CLASS_CHANGE_ERROR });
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
/*     */   
/*     */   public ReferenceType getReferenceType(ConstantPoolGen cpg) {
/* 110 */     return new ObjectType(Object.class.getName());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 118 */     super.initFromFile(bytes, wide);
/* 119 */     setLength(5);
/* 120 */     bytes.readByte();
/* 121 */     bytes.readByte();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\INVOKEDYNAMIC.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */