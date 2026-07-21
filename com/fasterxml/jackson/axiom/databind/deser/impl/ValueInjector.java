/*    */ package com.fasterxml.jackson.axiom.databind.deser.impl;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.databind.BeanProperty;
/*    */ import com.fasterxml.jackson.axiom.databind.DeserializationContext;
/*    */ import com.fasterxml.jackson.axiom.databind.JavaType;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonMappingException;
/*    */ import com.fasterxml.jackson.axiom.databind.PropertyMetadata;
/*    */ import com.fasterxml.jackson.axiom.databind.PropertyName;
/*    */ import com.fasterxml.jackson.axiom.databind.introspect.AnnotatedMember;
/*    */ import com.fasterxml.jackson.axiom.databind.util.Annotations;
/*    */ import java.io.IOException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ValueInjector
/*    */   extends BeanProperty.Std
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   protected final Object _valueId;
/*    */   
/*    */   public ValueInjector(PropertyName propName, JavaType type, AnnotatedMember mutator, Object valueId) {
/* 27 */     super(propName, type, null, mutator, PropertyMetadata.STD_OPTIONAL);
/* 28 */     this._valueId = valueId;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Deprecated
/*    */   public ValueInjector(PropertyName propName, JavaType type, Annotations contextAnnotations, AnnotatedMember mutator, Object valueId) {
/* 39 */     this(propName, type, mutator, valueId);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object findValue(DeserializationContext context, Object beanInstance) throws JsonMappingException {
/* 45 */     return context.findInjectableValue(this._valueId, (BeanProperty)this, beanInstance);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void inject(DeserializationContext context, Object beanInstance) throws IOException {
/* 51 */     this._member.setValue(beanInstance, findValue(context, beanInstance));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\deser\impl\ValueInjector.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */