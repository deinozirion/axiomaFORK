/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import org.apache.bcel.ExceptionConst;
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
/*    */ public abstract class ArrayInstruction
/*    */   extends Instruction
/*    */   implements ExceptionThrower, TypedInstruction
/*    */ {
/*    */   ArrayInstruction() {}
/*    */   
/*    */   protected ArrayInstruction(short opcode) {
/* 36 */     super(opcode, (short)1);
/*    */   }
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 41 */     return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_ARRAY_EXCEPTION, new Class[0]);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getType(ConstantPoolGen cp) {
/* 49 */     short opcode = getOpcode();
/* 50 */     switch (opcode) {
/*    */       case 46:
/*    */       case 79:
/* 53 */         return Type.INT;
/*    */       case 52:
/*    */       case 85:
/* 56 */         return Type.CHAR;
/*    */       case 51:
/*    */       case 84:
/* 59 */         return Type.BYTE;
/*    */       case 53:
/*    */       case 86:
/* 62 */         return Type.SHORT;
/*    */       case 47:
/*    */       case 80:
/* 65 */         return Type.LONG;
/*    */       case 49:
/*    */       case 82:
/* 68 */         return Type.DOUBLE;
/*    */       case 48:
/*    */       case 81:
/* 71 */         return Type.FLOAT;
/*    */       case 50:
/*    */       case 83:
/* 74 */         return Type.OBJECT;
/*    */     } 
/* 76 */     throw new ClassGenException("Unknown case in switch" + opcode);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ArrayInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */