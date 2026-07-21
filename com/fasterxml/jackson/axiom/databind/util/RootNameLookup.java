/*    */ package com.fasterxml.jackson.axiom.databind.util;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.databind.AnnotationIntrospector;
/*    */ import com.fasterxml.jackson.axiom.databind.BeanDescription;
/*    */ import com.fasterxml.jackson.axiom.databind.JavaType;
/*    */ import com.fasterxml.jackson.axiom.databind.PropertyName;
/*    */ import com.fasterxml.jackson.axiom.databind.cfg.MapperConfig;
/*    */ import com.fasterxml.jackson.axiom.databind.introspect.AnnotatedClass;
/*    */ import com.fasterxml.jackson.axiom.databind.type.ClassKey;
/*    */ import java.io.Serializable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RootNameLookup
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/* 22 */   protected transient LRUMap<ClassKey, PropertyName> _rootNames = new LRUMap<>(20, 200);
/*    */ 
/*    */   
/*    */   public PropertyName findRootName(JavaType rootType, MapperConfig<?> config) {
/* 26 */     return findRootName(rootType.getRawClass(), config);
/*    */   }
/*    */ 
/*    */   
/*    */   public PropertyName findRootName(Class<?> rootType, MapperConfig<?> config) {
/* 31 */     ClassKey key = new ClassKey(rootType);
/* 32 */     PropertyName name = this._rootNames.get(key);
/* 33 */     if (name != null) {
/* 34 */       return name;
/*    */     }
/* 36 */     BeanDescription beanDesc = config.introspectClassAnnotations(rootType);
/* 37 */     AnnotationIntrospector intr = config.getAnnotationIntrospector();
/* 38 */     AnnotatedClass ac = beanDesc.getClassInfo();
/* 39 */     name = intr.findRootName(ac);
/*    */     
/* 41 */     if (name == null || !name.hasSimpleName())
/*    */     {
/* 43 */       name = PropertyName.construct(rootType.getSimpleName());
/*    */     }
/* 45 */     this._rootNames.put(key, name);
/* 46 */     return name;
/*    */   }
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
/*    */   protected Object readResolve() {
/* 60 */     return new RootNameLookup();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databin\\util\RootNameLookup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */