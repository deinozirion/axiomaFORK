/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import org.apache.bcel.classfile.CodeException;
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
/*     */ public final class CodeExceptionGen
/*     */   implements InstructionTargeter, Cloneable
/*     */ {
/*  34 */   static final CodeExceptionGen[] EMPTY_ARRAY = new CodeExceptionGen[0];
/*     */ 
/*     */   
/*     */   private InstructionHandle startPc;
/*     */ 
/*     */   
/*     */   private InstructionHandle endPc;
/*     */ 
/*     */   
/*     */   private InstructionHandle handlerPc;
/*     */ 
/*     */   
/*     */   private ObjectType catchType;
/*     */ 
/*     */ 
/*     */   
/*     */   public CodeExceptionGen(InstructionHandle startPc, InstructionHandle endPc, InstructionHandle handlerPc, ObjectType catchType) {
/*  51 */     setStartPC(startPc);
/*  52 */     setEndPC(endPc);
/*  53 */     setHandlerPC(handlerPc);
/*  54 */     this.catchType = catchType;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object clone() {
/*     */     try {
/*  60 */       return super.clone();
/*  61 */     } catch (CloneNotSupportedException e) {
/*  62 */       throw new Error("Clone Not Supported");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsTarget(InstructionHandle ih) {
/*  71 */     return (this.startPc == ih || this.endPc == ih || this.handlerPc == ih);
/*     */   }
/*     */ 
/*     */   
/*     */   public ObjectType getCatchType() {
/*  76 */     return this.catchType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CodeException getCodeException(ConstantPoolGen cp) {
/*  88 */     return new CodeException(this.startPc.getPosition(), this.endPc.getPosition() + this.endPc.getInstruction().getLength(), this.handlerPc.getPosition(), (this.catchType == null) ? 0 : cp
/*  89 */         .addClass(this.catchType));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InstructionHandle getEndPC() {
/*  96 */     return this.endPc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InstructionHandle getHandlerPC() {
/* 103 */     return this.handlerPc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InstructionHandle getStartPC() {
/* 110 */     return this.startPc;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCatchType(ObjectType catchType) {
/* 115 */     this.catchType = catchType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEndPC(InstructionHandle endPc) {
/* 124 */     BranchInstruction.notifyTarget(this.endPc, endPc, this);
/* 125 */     this.endPc = endPc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHandlerPC(InstructionHandle handlerPc) {
/* 134 */     BranchInstruction.notifyTarget(this.handlerPc, handlerPc, this);
/* 135 */     this.handlerPc = handlerPc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStartPC(InstructionHandle startPc) {
/* 144 */     BranchInstruction.notifyTarget(this.startPc, startPc, this);
/* 145 */     this.startPc = startPc;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 150 */     return "CodeExceptionGen(" + this.startPc + ", " + this.endPc + ", " + this.handlerPc + ")";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateTarget(InstructionHandle oldIh, InstructionHandle newIh) {
/* 159 */     boolean targeted = false;
/* 160 */     if (this.startPc == oldIh) {
/* 161 */       targeted = true;
/* 162 */       setStartPC(newIh);
/*     */     } 
/* 164 */     if (this.endPc == oldIh) {
/* 165 */       targeted = true;
/* 166 */       setEndPC(newIh);
/*     */     } 
/* 168 */     if (this.handlerPc == oldIh) {
/* 169 */       targeted = true;
/* 170 */       setHandlerPC(newIh);
/*     */     } 
/* 172 */     if (!targeted)
/* 173 */       throw new ClassGenException("Not targeting " + oldIh + ", but {" + this.startPc + ", " + this.endPc + ", " + this.handlerPc + "}"); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\CodeExceptionGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */