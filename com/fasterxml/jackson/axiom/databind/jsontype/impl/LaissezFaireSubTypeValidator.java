/*    */ package com.fasterxml.jackson.axiom.databind.jsontype.impl;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.databind.JavaType;
/*    */ import com.fasterxml.jackson.axiom.databind.cfg.MapperConfig;
/*    */ import com.fasterxml.jackson.axiom.databind.jsontype.PolymorphicTypeValidator;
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
/*    */ public final class LaissezFaireSubTypeValidator
/*    */   extends PolymorphicTypeValidator.Base
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/* 22 */   public static final LaissezFaireSubTypeValidator instance = new LaissezFaireSubTypeValidator();
/*    */ 
/*    */   
/*    */   public PolymorphicTypeValidator.Validity validateBaseType(MapperConfig<?> ctxt, JavaType baseType) {
/* 26 */     return PolymorphicTypeValidator.Validity.INDETERMINATE;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public PolymorphicTypeValidator.Validity validateSubClassName(MapperConfig<?> ctxt, JavaType baseType, String subClassName) {
/* 32 */     return PolymorphicTypeValidator.Validity.ALLOWED;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public PolymorphicTypeValidator.Validity validateSubType(MapperConfig<?> ctxt, JavaType baseType, JavaType subType) {
/* 38 */     return PolymorphicTypeValidator.Validity.ALLOWED;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\jsontype\impl\LaissezFaireSubTypeValidator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */