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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ConstantInvokeDynamic
/*    */   extends ConstantCP
/*    */ {
/*    */   public ConstantInvokeDynamic(ConstantInvokeDynamic c) {
/* 38 */     this(c.getBootstrapMethodAttrIndex(), c.getNameAndTypeIndex());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   ConstantInvokeDynamic(DataInput file) throws IOException {
/* 48 */     this(file.readShort(), file.readShort());
/*    */   }
/*    */   
/*    */   public ConstantInvokeDynamic(int bootstrapMethodAttrIndex, int nameAndTypeIndex) {
/* 52 */     super((byte)18, bootstrapMethodAttrIndex, nameAndTypeIndex);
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
/* 63 */     v.visitConstantInvokeDynamic(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getBootstrapMethodAttrIndex() {
/* 73 */     return getClassIndex();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 81 */     return super.toString().replace("class_index", "bootstrap_method_attr_index");
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ConstantInvokeDynamic.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */