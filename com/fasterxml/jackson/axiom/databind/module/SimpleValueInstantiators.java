/*    */ package com.fasterxml.jackson.axiom.databind.module;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.databind.BeanDescription;
/*    */ import com.fasterxml.jackson.axiom.databind.DeserializationConfig;
/*    */ import com.fasterxml.jackson.axiom.databind.deser.ValueInstantiator;
/*    */ import com.fasterxml.jackson.axiom.databind.deser.ValueInstantiators;
/*    */ import com.fasterxml.jackson.axiom.databind.type.ClassKey;
/*    */ import java.io.Serializable;
/*    */ import java.util.HashMap;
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
/*    */ public class SimpleValueInstantiators
/*    */   extends ValueInstantiators.Base
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = -8929386427526115130L;
/* 31 */   protected HashMap<ClassKey, ValueInstantiator> _classMappings = new HashMap<>();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public SimpleValueInstantiators addValueInstantiator(Class<?> forType, ValueInstantiator inst) {
/* 37 */     this._classMappings.put(new ClassKey(forType), inst);
/* 38 */     return this;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ValueInstantiator findValueInstantiator(DeserializationConfig config, BeanDescription beanDesc, ValueInstantiator defaultInstantiator) {
/* 45 */     ValueInstantiator inst = this._classMappings.get(new ClassKey(beanDesc.getBeanClass()));
/* 46 */     return (inst == null) ? defaultInstantiator : inst;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\module\SimpleValueInstantiators.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */