/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.Const;
/*     */ import org.apache.bcel.classfile.Constant;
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
/*     */ 
/*     */ public abstract class CPInstruction
/*     */   extends Instruction
/*     */   implements TypedInstruction, IndexedInstruction
/*     */ {
/*     */   @Deprecated
/*     */   protected int index;
/*     */   
/*     */   CPInstruction() {}
/*     */   
/*     */   protected CPInstruction(short opcode, int index) {
/*  52 */     super(opcode, (short)3);
/*  53 */     setIndex(index);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream out) throws IOException {
/*  63 */     out.writeByte(getOpcode());
/*  64 */     out.writeShort(this.index);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getIndex() {
/*  72 */     return this.index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type getType(ConstantPoolGen cpg) {
/*  80 */     ConstantPool cp = cpg.getConstantPool();
/*  81 */     String name = cp.getConstantString(this.index, (byte)7);
/*  82 */     if (!name.startsWith("[")) {
/*  83 */       name = "L" + name + ";";
/*     */     }
/*  85 */     return Type.getType(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/*  96 */     setIndex(bytes.readUnsignedShort());
/*  97 */     setLength(3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIndex(int index) {
/* 107 */     if (index < 0) {
/* 108 */       throw new ClassGenException("Negative index value: " + index);
/*     */     }
/* 110 */     this.index = index;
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
/*     */   public String toString(boolean verbose) {
/* 124 */     return super.toString(verbose) + " " + this.index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(ConstantPool cp) {
/* 132 */     Constant c = cp.getConstant(this.index);
/* 133 */     String str = cp.constantToString(c);
/* 134 */     if (c instanceof org.apache.bcel.classfile.ConstantClass) {
/* 135 */       str = str.replace('.', '/');
/*     */     }
/* 137 */     return Const.getOpcodeName(getOpcode()) + " " + str;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\CPInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */