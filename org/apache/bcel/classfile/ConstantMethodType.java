/*    */ package org.apache.bcel.classfile;
/*    */ 
/*    */ import java.io.DataInput;
/*    */ import java.io.DataOutputStream;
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
/*    */ public final class ConstantMethodType
/*    */   extends Constant
/*    */ {
/*    */   private int descriptorIndex;
/*    */   
/*    */   public ConstantMethodType(ConstantMethodType c) {
/* 39 */     this(c.getDescriptorIndex());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   ConstantMethodType(DataInput file) throws IOException {
/* 49 */     this(file.readUnsignedShort());
/*    */   }
/*    */   
/*    */   public ConstantMethodType(int descriptorIndex) {
/* 53 */     super((byte)16);
/* 54 */     this.descriptorIndex = descriptorIndex;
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
/* 65 */     v.visitConstantMethodType(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream file) throws IOException {
/* 76 */     file.writeByte(getTag());
/* 77 */     file.writeShort(this.descriptorIndex);
/*    */   }
/*    */   
/*    */   public int getDescriptorIndex() {
/* 81 */     return this.descriptorIndex;
/*    */   }
/*    */   
/*    */   public void setDescriptorIndex(int descriptorIndex) {
/* 85 */     this.descriptorIndex = descriptorIndex;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 93 */     return super.toString() + "(descriptorIndex = " + this.descriptorIndex + ")";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ConstantMethodType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */