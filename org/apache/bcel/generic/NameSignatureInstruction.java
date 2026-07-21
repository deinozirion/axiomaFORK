/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import org.apache.bcel.classfile.ConstantCP;
/*    */ import org.apache.bcel.classfile.ConstantNameAndType;
/*    */ import org.apache.bcel.classfile.ConstantPool;
/*    */ import org.apache.bcel.classfile.ConstantUtf8;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class NameSignatureInstruction
/*    */   extends CPInstruction
/*    */ {
/*    */   public NameSignatureInstruction() {}
/*    */   
/*    */   public NameSignatureInstruction(short opcode, int index) {
/* 36 */     super(opcode, index);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getName(ConstantPoolGen cpg) {
/* 43 */     ConstantPool cp = cpg.getConstantPool();
/* 44 */     ConstantNameAndType cnat = getNameAndType(cpg);
/* 45 */     return ((ConstantUtf8)cp.getConstant(cnat.getNameIndex())).getBytes();
/*    */   }
/*    */   
/*    */   public ConstantNameAndType getNameAndType(ConstantPoolGen cpg) {
/* 49 */     ConstantPool cp = cpg.getConstantPool();
/* 50 */     ConstantCP cmr = (ConstantCP)cp.getConstant(getIndex());
/* 51 */     return (ConstantNameAndType)cp.getConstant(cmr.getNameAndTypeIndex());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getSignature(ConstantPoolGen cpg) {
/* 58 */     ConstantPool cp = cpg.getConstantPool();
/* 59 */     ConstantNameAndType cnat = getNameAndType(cpg);
/* 60 */     return ((ConstantUtf8)cp.getConstant(cnat.getSignatureIndex())).getBytes();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\NameSignatureInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */