/*    */ package org.spongepowered.configurate.objectmapping;
/*    */ 
/*    */ import java.lang.annotation.Annotation;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class AutoValue_Definition<A extends Annotation, T, F>
/*    */   extends Definition<A, T, F>
/*    */ {
/*    */   private final Class<A> annotation;
/*    */   private final Class<T> type;
/*    */   private final F factory;
/*    */   
/*    */   AutoValue_Definition(Class<A> annotation, Class<T> type, F factory) {
/* 19 */     if (annotation == null) {
/* 20 */       throw new NullPointerException("Null annotation");
/*    */     }
/* 22 */     this.annotation = annotation;
/* 23 */     if (type == null) {
/* 24 */       throw new NullPointerException("Null type");
/*    */     }
/* 26 */     this.type = type;
/* 27 */     if (factory == null) {
/* 28 */       throw new NullPointerException("Null factory");
/*    */     }
/* 30 */     this.factory = factory;
/*    */   }
/*    */ 
/*    */   
/*    */   Class<A> annotation() {
/* 35 */     return this.annotation;
/*    */   }
/*    */ 
/*    */   
/*    */   Class<T> type() {
/* 40 */     return this.type;
/*    */   }
/*    */ 
/*    */   
/*    */   F factory() {
/* 45 */     return this.factory;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 50 */     return "Definition{annotation=" + this.annotation + ", type=" + this.type + ", factory=" + this.factory + "}";
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 59 */     if (o == this) {
/* 60 */       return true;
/*    */     }
/* 62 */     if (o instanceof Definition) {
/* 63 */       Definition<?, ?, ?> that = (Definition<?, ?, ?>)o;
/* 64 */       return (this.annotation.equals(that.annotation()) && this.type
/* 65 */         .equals(that.type()) && this.factory
/* 66 */         .equals(that.factory()));
/*    */     } 
/* 68 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 73 */     int h$ = 1;
/* 74 */     h$ *= 1000003;
/* 75 */     h$ ^= this.annotation.hashCode();
/* 76 */     h$ *= 1000003;
/* 77 */     h$ ^= this.type.hashCode();
/* 78 */     h$ *= 1000003;
/* 79 */     h$ ^= this.factory.hashCode();
/* 80 */     return h$;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\objectmapping\AutoValue_Definition.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */