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
/*    */ public final class ConstantMethodref
/*    */   extends ConstantCP
/*    */ {
/*    */   public ConstantMethodref(ConstantMethodref c) {
/* 33 */     super((byte)10, c.getClassIndex(), c.getNameAndTypeIndex());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   ConstantMethodref(DataInput input) throws IOException {
/* 43 */     super((byte)10, input);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ConstantMethodref(int classIndex, int nameAndTypeIndex) {
/* 51 */     super((byte)10, classIndex, nameAndTypeIndex);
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
/* 62 */     v.visitConstantMethodref(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ConstantMethodref.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */