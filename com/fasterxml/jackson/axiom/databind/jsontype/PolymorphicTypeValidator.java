/*     */ package com.fasterxml.jackson.axiom.databind.jsontype;
/*     */ 
/*     */ import com.fasterxml.jackson.axiom.databind.JavaType;
/*     */ import com.fasterxml.jackson.axiom.databind.JsonMappingException;
/*     */ import com.fasterxml.jackson.axiom.databind.cfg.MapperConfig;
/*     */ import java.io.Serializable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class PolymorphicTypeValidator
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   
/*     */   public abstract Validity validateBaseType(MapperConfig<?> paramMapperConfig, JavaType paramJavaType);
/*     */   
/*     */   public abstract Validity validateSubClassName(MapperConfig<?> paramMapperConfig, JavaType paramJavaType, String paramString) throws JsonMappingException;
/*     */   
/*     */   public abstract Validity validateSubType(MapperConfig<?> paramMapperConfig, JavaType paramJavaType1, JavaType paramJavaType2) throws JsonMappingException;
/*     */   
/*     */   public enum Validity
/*     */   {
/*  62 */     ALLOWED,
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  67 */     DENIED,
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  76 */     INDETERMINATE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static abstract class Base
/*     */     extends PolymorphicTypeValidator
/*     */     implements Serializable
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public PolymorphicTypeValidator.Validity validateBaseType(MapperConfig<?> config, JavaType baseType) {
/* 157 */       return PolymorphicTypeValidator.Validity.INDETERMINATE;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public PolymorphicTypeValidator.Validity validateSubClassName(MapperConfig<?> config, JavaType baseType, String subClassName) throws JsonMappingException {
/* 163 */       return PolymorphicTypeValidator.Validity.INDETERMINATE;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public PolymorphicTypeValidator.Validity validateSubType(MapperConfig<?> config, JavaType baseType, JavaType subType) throws JsonMappingException {
/* 169 */       return PolymorphicTypeValidator.Validity.INDETERMINATE;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\jsontype\PolymorphicTypeValidator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */