/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.ExceptionConst;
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
/*     */ 
/*     */ 
/*     */ public final class INVOKEINTERFACE
/*     */   extends InvokeInstruction
/*     */ {
/*     */   private int nargs;
/*     */   
/*     */   INVOKEINTERFACE() {}
/*     */   
/*     */   public INVOKEINTERFACE(int index, int nargs) {
/*  48 */     super((short)185, index);
/*  49 */     setLength(5);
/*  50 */     if (nargs < 1) {
/*  51 */       throw new ClassGenException("Number of arguments must be > 0 " + nargs);
/*     */     }
/*  53 */     this.nargs = nargs;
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
/*  64 */     v.visitExceptionThrower(this);
/*  65 */     v.visitTypedInstruction(this);
/*  66 */     v.visitStackConsumer(this);
/*  67 */     v.visitStackProducer(this);
/*  68 */     v.visitLoadClass(this);
/*  69 */     v.visitCPInstruction(this);
/*  70 */     v.visitFieldOrMethod(this);
/*  71 */     v.visitInvokeInstruction(this);
/*  72 */     v.visitINVOKEINTERFACE(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public int consumeStack(ConstantPoolGen cpg) {
/*  77 */     return this.nargs;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream out) throws IOException {
/*  87 */     out.writeByte(getOpcode());
/*  88 */     out.writeShort(getIndex());
/*  89 */     out.writeByte(this.nargs);
/*  90 */     out.writeByte(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getCount() {
/*  97 */     return this.nargs;
/*     */   }
/*     */ 
/*     */   
/*     */   public Class<?>[] getExceptions() {
/* 102 */     return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_INTERFACE_METHOD_RESOLUTION, new Class[] { ExceptionConst.UNSATISFIED_LINK_ERROR, ExceptionConst.ABSTRACT_METHOD_ERROR, ExceptionConst.ILLEGAL_ACCESS_ERROR, ExceptionConst.INCOMPATIBLE_CLASS_CHANGE_ERROR });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 111 */     super.initFromFile(bytes, wide);
/* 112 */     setLength(5);
/* 113 */     this.nargs = bytes.readUnsignedByte();
/* 114 */     bytes.readByte();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(ConstantPool cp) {
/* 122 */     return super.toString(cp) + " " + this.nargs;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\INVOKEINTERFACE.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */