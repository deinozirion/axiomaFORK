/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import org.apache.bcel.Const;
/*    */ import org.apache.bcel.classfile.ConstantPool;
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
/*    */ 
/*    */ 
/*    */ public abstract class FieldInstruction
/*    */   extends FieldOrMethod
/*    */ {
/*    */   FieldInstruction() {}
/*    */   
/*    */   protected FieldInstruction(short opcode, int index) {
/* 36 */     super(opcode, index);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getFieldName(ConstantPoolGen cpg) {
/* 43 */     return getName(cpg);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected int getFieldSize(ConstantPoolGen cpg) {
/* 50 */     return Type.size(Type.getTypeSize(getSignature(cpg)));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getFieldType(ConstantPoolGen cpg) {
/* 57 */     return Type.getType(getSignature(cpg));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getType(ConstantPoolGen cpg) {
/* 65 */     return getFieldType(cpg);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString(ConstantPool cp) {
/* 73 */     return Const.getOpcodeName(getOpcode()) + " " + cp.constantToString(getIndex(), (byte)9);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\FieldInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */