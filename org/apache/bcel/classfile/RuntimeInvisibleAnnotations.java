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
/*    */ public class RuntimeInvisibleAnnotations
/*    */   extends Annotations
/*    */ {
/*    */   public RuntimeInvisibleAnnotations(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/* 38 */     super((byte)13, nameIndex, length, input, constantPool, false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Attribute copy(ConstantPool constantPool) {
/* 46 */     return (Attribute)clone();
/*    */   }
/*    */ 
/*    */   
/*    */   public final void dump(DataOutputStream dos) throws IOException {
/* 51 */     super.dump(dos);
/* 52 */     writeAnnotations(dos);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\RuntimeInvisibleAnnotations.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */