/*    */ package org.apache.bcel.verifier.structurals;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.HashSet;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import org.apache.bcel.generic.CodeExceptionGen;
/*    */ import org.apache.bcel.generic.InstructionHandle;
/*    */ import org.apache.bcel.generic.MethodGen;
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
/*    */ public class ExceptionHandlers
/*    */ {
/* 36 */   private static final ExceptionHandler[] EMPTY_ARRAY = new ExceptionHandler[0];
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
/* 47 */   private final Map<InstructionHandle, Set<ExceptionHandler>> exceptionHandlers = new HashMap<>(); public ExceptionHandlers(MethodGen mg) {
/* 48 */     CodeExceptionGen[] cegs = mg.getExceptionHandlers();
/* 49 */     for (CodeExceptionGen ceg : cegs) {
/* 50 */       ExceptionHandler eh = new ExceptionHandler(ceg.getCatchType(), ceg.getHandlerPC());
/* 51 */       for (InstructionHandle ih = ceg.getStartPC(); ih != ceg.getEndPC().getNext(); ih = ih.getNext()) {
/* 52 */         ((Set<ExceptionHandler>)this.exceptionHandlers.computeIfAbsent(ih, k -> new HashSet())).add(eh);
/* 53 */         ((Set<ExceptionHandler>)this.exceptionHandlers.computeIfAbsent(ih, k -> new HashSet())).add(eh);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ExceptionHandler[] getExceptionHandlers(InstructionHandle ih) {
/* 62 */     Set<ExceptionHandler> hsSet = this.exceptionHandlers.get(ih);
/* 63 */     if (hsSet == null) {
/* 64 */       return EMPTY_ARRAY;
/*    */     }
/* 66 */     return hsSet.<ExceptionHandler>toArray(ExceptionHandler.EMPTY_ARRAY);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\structurals\ExceptionHandlers.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */