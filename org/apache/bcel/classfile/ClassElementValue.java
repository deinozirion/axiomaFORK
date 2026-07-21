/*    */ package org.apache.bcel.classfile;
/*    */ 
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
/*    */ public class ClassElementValue
/*    */   extends ElementValue
/*    */ {
/*    */   private final int idx;
/*    */   
/*    */   public ClassElementValue(int type, int idx, ConstantPool cpool) {
/* 32 */     super(type, cpool);
/* 33 */     this.idx = idx;
/*    */   }
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream dos) throws IOException {
/* 38 */     dos.writeByte(getType());
/* 39 */     dos.writeShort(this.idx);
/*    */   }
/*    */   
/*    */   public String getClassString() {
/* 43 */     return getConstantPool().getConstantUtf8(this.idx).getBytes();
/*    */   }
/*    */   
/*    */   public int getIndex() {
/* 47 */     return this.idx;
/*    */   }
/*    */ 
/*    */   
/*    */   public String stringifyValue() {
/* 52 */     return getConstantPool().getConstantUtf8(this.idx).getBytes();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ClassElementValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */