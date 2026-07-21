/*    */ package org.spongepowered.configurate.objectmapping;
/*    */ 
/*    */ import com.google.auto.value.AutoValue;
/*    */ import java.lang.annotation.Annotation;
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
/*    */ @AutoValue
/*    */ abstract class Definition<A extends Annotation, T, F>
/*    */ {
/*    */   static <A extends Annotation, T, F> Definition<A, T, F> of(Class<A> annotation, Class<T> type, F factory) {
/* 35 */     return new AutoValue_Definition<>(annotation, type, factory);
/*    */   }
/*    */   
/*    */   abstract Class<A> annotation();
/*    */   
/*    */   abstract Class<T> type();
/*    */   
/*    */   abstract F factory();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\objectmapping\Definition.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */