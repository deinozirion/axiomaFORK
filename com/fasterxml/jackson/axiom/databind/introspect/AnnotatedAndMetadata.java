/*    */ package com.fasterxml.jackson.axiom.databind.introspect;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AnnotatedAndMetadata<A extends Annotated, M>
/*    */ {
/*    */   public final A annotated;
/*    */   public final M metadata;
/*    */   
/*    */   public AnnotatedAndMetadata(A ann, M md) {
/* 15 */     this.annotated = ann;
/* 16 */     this.metadata = md;
/*    */   }
/*    */   
/*    */   public static <A extends Annotated, M> AnnotatedAndMetadata<A, M> of(A ann, M md) {
/* 20 */     return new AnnotatedAndMetadata<>(ann, md);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\introspect\AnnotatedAndMetadata.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */