/*    */ package org.apache.bcel.classfile;
/*    */ 
/*    */ import java.io.DataInput;
/*    */ import java.io.IOException;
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
/*    */ public final class ConstantInterfaceMethodref
/*    */   extends ConstantCP
/*    */ {
/*    */   public ConstantInterfaceMethodref(ConstantInterfaceMethodref c) {
/* 33 */     super((byte)11, c.getClassIndex(), c.getNameAndTypeIndex());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   ConstantInterfaceMethodref(DataInput input) throws IOException {
/* 43 */     super((byte)11, input);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ConstantInterfaceMethodref(int classIndex, int nameAndTypeIndex) {
/* 51 */     super((byte)11, classIndex, nameAndTypeIndex);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void accept(Visitor v) {
/* 62 */     v.visitConstantInterfaceMethodref(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ConstantInterfaceMethodref.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */