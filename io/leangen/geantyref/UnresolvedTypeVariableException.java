/*    */ package io.leangen.geantyref;
/*    */ 
/*    */ import java.lang.reflect.TypeVariable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class UnresolvedTypeVariableException
/*    */   extends RuntimeException
/*    */ {
/*    */   private static final long serialVersionUID = -1337450928967900324L;
/*    */   private final TypeVariable<?> tv;
/*    */   
/*    */   UnresolvedTypeVariableException(TypeVariable<?> tv) {
/* 15 */     super("An exact type is requested, but the type contains a type variable that cannot be resolved.\n   Variable: " + tv
/* 16 */         .getName() + " from " + tv.getGenericDeclaration() + "\n   Hint: This is usually caused by trying to get an exact type when a generic method with no given type parameters is involved.");
/*    */     
/* 18 */     this.tv = tv;
/*    */   }
/*    */   
/*    */   TypeVariable<?> getTypeVariable() {
/* 22 */     return this.tv;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\UnresolvedTypeVariableException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */