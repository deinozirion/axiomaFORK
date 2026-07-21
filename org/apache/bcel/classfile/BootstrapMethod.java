/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.Arrays;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BootstrapMethod
/*     */   implements Cloneable
/*     */ {
/*     */   private int bootstrapMethodRef;
/*     */   private int[] bootstrapArguments;
/*     */   
/*     */   public BootstrapMethod(BootstrapMethod c) {
/*  47 */     this(c.getBootstrapMethodRef(), c.getBootstrapArguments());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   BootstrapMethod(DataInput input) throws IOException {
/*  57 */     this(input.readUnsignedShort(), input.readUnsignedShort());
/*     */     
/*  59 */     for (int i = 0; i < this.bootstrapArguments.length; i++) {
/*  60 */       this.bootstrapArguments[i] = input.readUnsignedShort();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private BootstrapMethod(int bootstrapMethodRef, int numBootstrapArguments) {
/*  66 */     this(bootstrapMethodRef, new int[numBootstrapArguments]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BootstrapMethod(int bootstrapMethodRef, int[] bootstrapArguments) {
/*  74 */     this.bootstrapMethodRef = bootstrapMethodRef;
/*  75 */     this.bootstrapArguments = bootstrapArguments;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BootstrapMethod copy() {
/*     */     try {
/*  83 */       return (BootstrapMethod)clone();
/*  84 */     } catch (CloneNotSupportedException cloneNotSupportedException) {
/*     */ 
/*     */       
/*  87 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void dump(DataOutputStream file) throws IOException {
/*  97 */     file.writeShort(this.bootstrapMethodRef);
/*  98 */     file.writeShort(this.bootstrapArguments.length);
/*  99 */     for (int bootstrapArgument : this.bootstrapArguments) {
/* 100 */       file.writeShort(bootstrapArgument);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int[] getBootstrapArguments() {
/* 108 */     return this.bootstrapArguments;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBootstrapMethodRef() {
/* 115 */     return this.bootstrapMethodRef;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumBootstrapArguments() {
/* 122 */     return this.bootstrapArguments.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBootstrapArguments(int[] bootstrapArguments) {
/* 129 */     this.bootstrapArguments = bootstrapArguments;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBootstrapMethodRef(int bootstrapMethodRef) {
/* 136 */     this.bootstrapMethodRef = bootstrapMethodRef;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String toString() {
/* 144 */     return "BootstrapMethod(" + this.bootstrapMethodRef + ", " + this.bootstrapArguments.length + ", " + Arrays.toString(this.bootstrapArguments) + ")";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String toString(ConstantPool constantPool) {
/* 151 */     StringBuilder buf = new StringBuilder();
/* 152 */     String bootstrapMethodName = constantPool.constantToString(this.bootstrapMethodRef, (byte)15);
/* 153 */     buf.append(Utility.compactClassName(bootstrapMethodName, false));
/* 154 */     int bootstrapArgumentsLen = this.bootstrapArguments.length;
/* 155 */     if (bootstrapArgumentsLen > 0) {
/* 156 */       buf.append("\nMethod Arguments:");
/* 157 */       for (int i = 0; i < bootstrapArgumentsLen; i++) {
/* 158 */         buf.append("\n  ").append(i).append(": ");
/* 159 */         buf.append(constantPool.constantToString(constantPool.getConstant(this.bootstrapArguments[i])));
/*     */       } 
/*     */     } 
/* 162 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\BootstrapMethod.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */