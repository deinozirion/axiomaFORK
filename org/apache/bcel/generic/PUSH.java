/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.util.Objects;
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
/*     */ public final class PUSH
/*     */   implements CompoundInstruction, VariableLengthInstruction, InstructionConstants
/*     */ {
/*     */   private final Instruction instruction;
/*     */   
/*     */   public PUSH(ConstantPoolGen cp, boolean value) {
/*  35 */     Objects.requireNonNull(cp, "cp");
/*  36 */     this.instruction = InstructionConst.getInstruction(3 + (value ? 1 : 0));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PUSH(ConstantPoolGen cp, Boolean value) {
/*  44 */     this(cp, value.booleanValue());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PUSH(ConstantPoolGen cp, Character value) {
/*  55 */     this(cp, value.charValue());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PUSH(ConstantPoolGen cp, double value) {
/*  63 */     if (value == 0.0D) {
/*  64 */       this.instruction = InstructionConst.DCONST_0;
/*  65 */     } else if (value == 1.0D) {
/*  66 */       this.instruction = InstructionConst.DCONST_1;
/*     */     } else {
/*  68 */       this.instruction = new LDC2_W(cp.addDouble(value));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PUSH(ConstantPoolGen cp, float value) {
/*  77 */     if (value == 0.0D) {
/*  78 */       this.instruction = InstructionConst.FCONST_0;
/*  79 */     } else if (value == 1.0D) {
/*  80 */       this.instruction = InstructionConst.FCONST_1;
/*  81 */     } else if (value == 2.0D) {
/*  82 */       this.instruction = InstructionConst.FCONST_2;
/*     */     } else {
/*  84 */       this.instruction = new LDC(cp.addFloat(value));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PUSH(ConstantPoolGen cp, int value) {
/*  95 */     if (value >= -1 && value <= 5) {
/*  96 */       this.instruction = InstructionConst.getInstruction(3 + value);
/*  97 */     } else if (Instruction.isValidByte(value)) {
/*  98 */       this.instruction = new BIPUSH((byte)value);
/*  99 */     } else if (Instruction.isValidShort(value)) {
/* 100 */       this.instruction = new SIPUSH((short)value);
/*     */     } else {
/* 102 */       this.instruction = new LDC(cp.addInteger(value));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PUSH(ConstantPoolGen cp, long value) {
/* 111 */     if (value == 0L) {
/* 112 */       this.instruction = InstructionConst.LCONST_0;
/* 113 */     } else if (value == 1L) {
/* 114 */       this.instruction = InstructionConst.LCONST_1;
/*     */     } else {
/* 116 */       this.instruction = new LDC2_W(cp.addLong(value));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PUSH(ConstantPoolGen cp, Number value) {
/* 125 */     if (value instanceof Integer || value instanceof Short || value instanceof Byte) {
/* 126 */       this.instruction = (new PUSH(cp, value.intValue())).instruction;
/* 127 */     } else if (value instanceof Double) {
/* 128 */       this.instruction = (new PUSH(cp, value.doubleValue())).instruction;
/* 129 */     } else if (value instanceof Float) {
/* 130 */       this.instruction = (new PUSH(cp, value.floatValue())).instruction;
/* 131 */     } else if (value instanceof Long) {
/* 132 */       this.instruction = (new PUSH(cp, value.longValue())).instruction;
/*     */     } else {
/* 134 */       throw new ClassGenException("What's this: " + value);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PUSH(ConstantPoolGen cp, ObjectType value) {
/* 145 */     if (value == null) {
/* 146 */       this.instruction = InstructionConst.ACONST_NULL;
/*     */     } else {
/* 148 */       this.instruction = new LDC(cp.addClass(value));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PUSH(ConstantPoolGen cp, String value) {
/* 157 */     if (value == null) {
/* 158 */       this.instruction = InstructionConst.ACONST_NULL;
/*     */     } else {
/* 160 */       this.instruction = new LDC(cp.addString(value));
/*     */     } 
/*     */   }
/*     */   
/*     */   public Instruction getInstruction() {
/* 165 */     return this.instruction;
/*     */   }
/*     */ 
/*     */   
/*     */   public InstructionList getInstructionList() {
/* 170 */     return new InstructionList(this.instruction);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 178 */     return this.instruction + " (PUSH)";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\PUSH.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */