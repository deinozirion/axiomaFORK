/*    */ package org.apache.bcel.classfile;
/*    */ 
/*    */ import java.io.DataInput;
/*    */ import java.io.DataOutputStream;
/*    */ import java.io.IOException;
/*    */ import java.util.Arrays;
/*    */ import java.util.Iterator;
/*    */ import java.util.stream.Stream;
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
/*    */ public class MethodParameters
/*    */   extends Attribute
/*    */   implements Iterable<MethodParameter>
/*    */ {
/* 41 */   private static final MethodParameter[] EMPTY_METHOD_PARAMETER_ARRAY = new MethodParameter[0];
/*    */   
/* 43 */   private MethodParameter[] parameters = EMPTY_METHOD_PARAMETER_ARRAY;
/*    */   
/*    */   MethodParameters(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/* 46 */     super((byte)21, nameIndex, length, constantPool);
/*    */     
/* 48 */     int parameterCount = input.readUnsignedByte();
/* 49 */     this.parameters = new MethodParameter[parameterCount];
/* 50 */     for (int i = 0; i < parameterCount; i++) {
/* 51 */       this.parameters[i] = new MethodParameter(input);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void accept(Visitor v) {
/* 57 */     v.visitMethodParameters(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public Attribute copy(ConstantPool constantPool) {
/* 62 */     MethodParameters c = (MethodParameters)clone();
/* 63 */     c.parameters = new MethodParameter[this.parameters.length];
/*    */     
/* 65 */     Arrays.setAll(c.parameters, i -> this.parameters[i].copy());
/* 66 */     c.setConstantPool(constantPool);
/* 67 */     return c;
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
/* 78 */     super.dump(file);
/* 79 */     file.writeByte(this.parameters.length);
/* 80 */     for (MethodParameter parameter : this.parameters) {
/* 81 */       parameter.dump(file);
/*    */     }
/*    */   }
/*    */   
/*    */   public MethodParameter[] getParameters() {
/* 86 */     return this.parameters;
/*    */   }
/*    */ 
/*    */   
/*    */   public Iterator<MethodParameter> iterator() {
/* 91 */     return Stream.<MethodParameter>of(this.parameters).iterator();
/*    */   }
/*    */   
/*    */   public void setParameters(MethodParameter[] parameters) {
/* 95 */     this.parameters = parameters;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\MethodParameters.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */