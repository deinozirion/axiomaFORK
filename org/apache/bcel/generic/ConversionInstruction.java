/*    */ package org.apache.bcel.generic;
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
/*    */ public abstract class ConversionInstruction
/*    */   extends Instruction
/*    */   implements TypedInstruction, StackProducer, StackConsumer
/*    */ {
/*    */   ConversionInstruction() {}
/*    */   
/*    */   protected ConversionInstruction(short opcode) {
/* 36 */     super(opcode, (short)1);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getType(ConstantPoolGen cp) {
/* 44 */     short opcode = getOpcode();
/* 45 */     switch (opcode) {
/*    */       case 136:
/*    */       case 139:
/*    */       case 142:
/* 49 */         return Type.INT;
/*    */       case 134:
/*    */       case 137:
/*    */       case 144:
/* 53 */         return Type.FLOAT;
/*    */       case 133:
/*    */       case 140:
/*    */       case 143:
/* 57 */         return Type.LONG;
/*    */       case 135:
/*    */       case 138:
/*    */       case 141:
/* 61 */         return Type.DOUBLE;
/*    */       case 145:
/* 63 */         return Type.BYTE;
/*    */       case 146:
/* 65 */         return Type.CHAR;
/*    */       case 147:
/* 67 */         return Type.SHORT;
/*    */     } 
/* 69 */     throw new ClassGenException("Unknown type " + opcode);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ConversionInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */