/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.Constants;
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
/*     */ public final class CodeException
/*     */   implements Cloneable, Node, Constants
/*     */ {
/*  37 */   static final CodeException[] EMPTY_CODE_EXCEPTION_ARRAY = new CodeException[0];
/*     */ 
/*     */   
/*     */   private int startPc;
/*     */ 
/*     */   
/*     */   private int endPc;
/*     */ 
/*     */   
/*     */   private int handlerPc;
/*     */   
/*     */   private int catchType;
/*     */ 
/*     */   
/*     */   public CodeException(CodeException c) {
/*  52 */     this(c.getStartPC(), c.getEndPC(), c.getHandlerPC(), c.getCatchType());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   CodeException(DataInput file) throws IOException {
/*  62 */     this(file.readUnsignedShort(), file.readUnsignedShort(), file.readUnsignedShort(), file.readUnsignedShort());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CodeException(int startPc, int endPc, int handlerPc, int catchType) {
/*  73 */     this.startPc = startPc;
/*  74 */     this.endPc = endPc;
/*  75 */     this.handlerPc = handlerPc;
/*  76 */     this.catchType = catchType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(Visitor v) {
/*  87 */     v.visitCodeException(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CodeException copy() {
/*     */     try {
/*  95 */       return (CodeException)clone();
/*  96 */     } catch (CloneNotSupportedException cloneNotSupportedException) {
/*     */ 
/*     */       
/*  99 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream file) throws IOException {
/* 109 */     file.writeShort(this.startPc);
/* 110 */     file.writeShort(this.endPc);
/* 111 */     file.writeShort(this.handlerPc);
/* 112 */     file.writeShort(this.catchType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getCatchType() {
/* 119 */     return this.catchType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getEndPC() {
/* 126 */     return this.endPc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getHandlerPC() {
/* 133 */     return this.handlerPc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getStartPC() {
/* 140 */     return this.startPc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCatchType(int catchType) {
/* 147 */     this.catchType = catchType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEndPC(int endPc) {
/* 154 */     this.endPc = endPc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHandlerPC(int handlerPc) {
/* 161 */     this.handlerPc = handlerPc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStartPC(int startPc) {
/* 168 */     this.startPc = startPc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 176 */     return "CodeException(startPc = " + this.startPc + ", endPc = " + this.endPc + ", handlerPc = " + this.handlerPc + ", catchType = " + this.catchType + ")";
/*     */   }
/*     */   
/*     */   public String toString(ConstantPool cp) {
/* 180 */     return toString(cp, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(ConstantPool cp, boolean verbose) {
/*     */     String str;
/* 188 */     if (this.catchType == 0) {
/* 189 */       str = "<Any exception>(0)";
/*     */     } else {
/* 191 */       str = Utility.compactClassName(cp.getConstantString(this.catchType, (byte)7), false) + (verbose ? ("(" + this.catchType + ")") : "");
/*     */     } 
/* 193 */     return this.startPc + "\t" + this.endPc + "\t" + this.handlerPc + "\t" + str;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\CodeException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */