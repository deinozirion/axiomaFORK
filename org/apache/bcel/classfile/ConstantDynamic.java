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
/*    */ 
/*    */ public final class ConstantDynamic
/*    */   extends ConstantCP
/*    */ {
/*    */   public ConstantDynamic(ConstantDynamic c) {
/* 39 */     this(c.getBootstrapMethodAttrIndex(), c.getNameAndTypeIndex());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   ConstantDynamic(DataInput file) throws IOException {
/* 49 */     this(file.readShort(), file.readShort());
/*    */   }
/*    */   
/*    */   public ConstantDynamic(int bootstrapMethodAttrIndex, int nameAndTypeIndex) {
/* 53 */     super((byte)17, bootstrapMethodAttrIndex, nameAndTypeIndex);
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
/* 64 */     v.visitConstantDynamic(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getBootstrapMethodAttrIndex() {
/* 74 */     return getClassIndex();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 82 */     return super.toString().replace("class_index", "bootstrap_method_attr_index");
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ConstantDynamic.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */