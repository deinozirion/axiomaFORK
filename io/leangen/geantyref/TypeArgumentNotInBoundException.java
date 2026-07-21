/*    */ package io.leangen.geantyref;
/*    */ 
/*    */ import java.lang.reflect.Type;
/*    */ import java.lang.reflect.TypeVariable;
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
/*    */ public class TypeArgumentNotInBoundException
/*    */   extends IllegalArgumentException
/*    */ {
/*    */   private final Type argument;
/*    */   private final TypeVariable<?> parameter;
/*    */   private final Type bound;
/*    */   
/*    */   TypeArgumentNotInBoundException(Type argument, TypeVariable<?> parameter, Type bound) {
/* 23 */     super("Given argument [" + argument + "] for type parameter [" + parameter
/* 24 */         .getName() + "] is not within the bound [" + bound + "]");
/* 25 */     this.argument = argument;
/* 26 */     this.parameter = parameter;
/* 27 */     this.bound = bound;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getArgument() {
/* 34 */     return this.argument;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TypeVariable<?> getParameter() {
/* 41 */     return this.parameter;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getBound() {
/* 49 */     return this.bound;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\TypeArgumentNotInBoundException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */