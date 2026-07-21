/*    */ package org.apache.bcel.verifier.structurals;
/*    */ 
/*    */ import org.apache.bcel.generic.InstructionHandle;
/*    */ import org.apache.bcel.generic.ObjectType;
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
/*    */ public class ExceptionHandler
/*    */ {
/* 28 */   static final ExceptionHandler[] EMPTY_ARRAY = new ExceptionHandler[0];
/*    */ 
/*    */   
/*    */   private final ObjectType catchType;
/*    */ 
/*    */   
/*    */   private final InstructionHandle handlerPc;
/*    */ 
/*    */   
/*    */   ExceptionHandler(ObjectType catchType, InstructionHandle handlerPc) {
/* 38 */     this.catchType = catchType;
/* 39 */     this.handlerPc = handlerPc;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ObjectType getExceptionType() {
/* 46 */     return this.catchType;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InstructionHandle getHandlerStart() {
/* 53 */     return this.handlerPc;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\structurals\ExceptionHandler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */