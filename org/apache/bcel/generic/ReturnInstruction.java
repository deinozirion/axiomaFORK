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
/*    */ 
/*    */ public abstract class ReturnInstruction
/*    */   extends Instruction
/*    */   implements ExceptionThrower, TypedInstruction, StackConsumer
/*    */ {
/*    */   ReturnInstruction() {}
/*    */   
/*    */   protected ReturnInstruction(short opcode) {
/* 37 */     super(opcode, (short)1);
/*    */   }
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 42 */     return new Class[] { ExceptionConst.ILLEGAL_MONITOR_STATE };
/*    */   }
/*    */   
/*    */   public Type getType() {
/* 46 */     short opcode = getOpcode();
/* 47 */     switch (opcode) {
/*    */       case 172:
/* 49 */         return Type.INT;
/*    */       case 173:
/* 51 */         return Type.LONG;
/*    */       case 174:
/* 53 */         return Type.FLOAT;
/*    */       case 175:
/* 55 */         return Type.DOUBLE;
/*    */       case 176:
/* 57 */         return Type.OBJECT;
/*    */       case 177:
/* 59 */         return Type.VOID;
/*    */     } 
/* 61 */     throw new ClassGenException("Unknown type " + opcode);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getType(ConstantPoolGen cp) {
/* 70 */     return getType();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ReturnInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */