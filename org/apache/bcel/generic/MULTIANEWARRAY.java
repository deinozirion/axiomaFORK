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
/*     */ public class MULTIANEWARRAY
/*     */   extends CPInstruction
/*     */   implements LoadClass, AllocationInstruction, ExceptionThrower
/*     */ {
/*     */   private short dimensions;
/*     */   
/*     */   MULTIANEWARRAY() {}
/*     */   
/*     */   public MULTIANEWARRAY(int index, short dimensions) {
/*  44 */     super((short)197, index);
/*  45 */     if (dimensions < 1) {
/*  46 */       throw new ClassGenException("Invalid dimensions value: " + dimensions);
/*     */     }
/*  48 */     this.dimensions = dimensions;
/*  49 */     setLength(4);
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
/*  60 */     v.visitLoadClass(this);
/*  61 */     v.visitAllocationInstruction(this);
/*  62 */     v.visitExceptionThrower(this);
/*  63 */     v.visitTypedInstruction(this);
/*  64 */     v.visitCPInstruction(this);
/*  65 */     v.visitMULTIANEWARRAY(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int consumeStack(ConstantPoolGen cpg) {
/*  75 */     return this.dimensions;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream out) throws IOException {
/*  85 */     out.writeByte(getOpcode());
/*  86 */     out.writeShort(getIndex());
/*  87 */     out.writeByte(this.dimensions);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final short getDimensions() {
/*  94 */     return this.dimensions;
/*     */   }
/*     */ 
/*     */   
/*     */   public Class<?>[] getExceptions() {
/*  99 */     return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_CLASS_AND_INTERFACE_RESOLUTION, new Class[] { ExceptionConst.ILLEGAL_ACCESS_ERROR, ExceptionConst.NEGATIVE_ARRAY_SIZE_EXCEPTION });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectType getLoadClassType(ConstantPoolGen cpg) {
/* 105 */     Type t = getType(cpg);
/* 106 */     if (t instanceof ArrayType) {
/* 107 */       t = ((ArrayType)t).getBasicType();
/*     */     }
/* 109 */     return (t instanceof ObjectType) ? (ObjectType)t : null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 117 */     super.initFromFile(bytes, wide);
/* 118 */     this.dimensions = (short)bytes.readByte();
/* 119 */     setLength(4);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(boolean verbose) {
/* 127 */     return super.toString(verbose) + " " + getIndex() + " " + this.dimensions;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(ConstantPool cp) {
/* 135 */     return super.toString(cp) + " " + this.dimensions;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\MULTIANEWARRAY.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */