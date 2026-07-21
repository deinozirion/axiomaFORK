/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.Const;
/*     */ import org.apache.bcel.ExceptionConst;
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
/*     */ public class NEWARRAY
/*     */   extends Instruction
/*     */   implements AllocationInstruction, ExceptionThrower, StackProducer
/*     */ {
/*     */   private byte type;
/*     */   
/*     */   NEWARRAY() {}
/*     */   
/*     */   public NEWARRAY(BasicType type) {
/*  45 */     this(type.getType());
/*     */   }
/*     */   
/*     */   public NEWARRAY(byte type) {
/*  49 */     super((short)188, (short)2);
/*  50 */     this.type = type;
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
/*  61 */     v.visitAllocationInstruction(this);
/*  62 */     v.visitExceptionThrower(this);
/*  63 */     v.visitStackProducer(this);
/*  64 */     v.visitNEWARRAY(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream out) throws IOException {
/*  74 */     out.writeByte(getOpcode());
/*  75 */     out.writeByte(this.type);
/*     */   }
/*     */ 
/*     */   
/*     */   public Class<?>[] getExceptions() {
/*  80 */     return new Class[] { ExceptionConst.NEGATIVE_ARRAY_SIZE_EXCEPTION };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Type getType() {
/*  87 */     return new ArrayType(BasicType.getType(this.type), 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final byte getTypecode() {
/*  94 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 102 */     this.type = bytes.readByte();
/* 103 */     setLength(2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(boolean verbose) {
/* 111 */     return super.toString(verbose) + " " + Const.getTypeName(this.type);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\NEWARRAY.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */