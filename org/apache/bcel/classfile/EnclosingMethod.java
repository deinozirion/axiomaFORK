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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EnclosingMethod
/*    */   extends Attribute
/*    */ {
/*    */   private int classIndex;
/*    */   private int methodIndex;
/*    */   
/*    */   EnclosingMethod(int nameIndex, int len, DataInput input, ConstantPool cpool) throws IOException {
/* 48 */     this(nameIndex, len, input.readUnsignedShort(), input.readUnsignedShort(), cpool);
/*    */   }
/*    */   
/*    */   private EnclosingMethod(int nameIndex, int len, int classIdx, int methodIdx, ConstantPool cpool) {
/* 52 */     super((byte)18, nameIndex, len, cpool);
/* 53 */     this.classIndex = classIdx;
/* 54 */     this.methodIndex = methodIdx;
/*    */   }
/*    */ 
/*    */   
/*    */   public void accept(Visitor v) {
/* 59 */     v.visitEnclosingMethod(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public Attribute copy(ConstantPool constantPool) {
/* 64 */     return (Attribute)clone();
/*    */   }
/*    */ 
/*    */   
/*    */   public final void dump(DataOutputStream file) throws IOException {
/* 69 */     super.dump(file);
/* 70 */     file.writeShort(this.classIndex);
/* 71 */     file.writeShort(this.methodIndex);
/*    */   }
/*    */   
/*    */   public final ConstantClass getEnclosingClass() {
/* 75 */     return getConstantPool().<ConstantClass>getConstant(this.classIndex, (byte)7, ConstantClass.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public final int getEnclosingClassIndex() {
/* 80 */     return this.classIndex;
/*    */   }
/*    */   
/*    */   public final ConstantNameAndType getEnclosingMethod() {
/* 84 */     if (this.methodIndex == 0) {
/* 85 */       return null;
/*    */     }
/* 87 */     return getConstantPool().<ConstantNameAndType>getConstant(this.methodIndex, (byte)12, ConstantNameAndType.class);
/*    */   }
/*    */   
/*    */   public final int getEnclosingMethodIndex() {
/* 91 */     return this.methodIndex;
/*    */   }
/*    */   
/*    */   public final void setEnclosingClassIndex(int idx) {
/* 95 */     this.classIndex = idx;
/*    */   }
/*    */   
/*    */   public final void setEnclosingMethodIndex(int idx) {
/* 99 */     this.methodIndex = idx;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\EnclosingMethod.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */