/*    */ package org.checkerframework.dataflow.qual;
/*    */ 
/*    */ import java.lang.annotation.Documented;
/*    */ import java.lang.annotation.ElementType;
/*    */ import java.lang.annotation.Retention;
/*    */ import java.lang.annotation.RetentionPolicy;
/*    */ import java.lang.annotation.Target;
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
/*    */ @Documented
/*    */ @Retention(RetentionPolicy.RUNTIME)
/*    */ @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
/*    */ public @interface Pure
/*    */ {
/*    */   public enum Kind
/*    */   {
/* 32 */     SIDE_EFFECT_FREE,
/*    */ 
/*    */     
/* 35 */     DETERMINISTIC;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\checkerframework\dataflow\qual\Pure.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */