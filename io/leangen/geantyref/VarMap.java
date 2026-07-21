/*     */ package io.leangen.geantyref;
/*     */ 
/*     */ import java.lang.annotation.Annotation;
/*     */ import java.lang.reflect.AnnotatedArrayType;
/*     */ import java.lang.reflect.AnnotatedParameterizedType;
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.lang.reflect.AnnotatedTypeVariable;
/*     */ import java.lang.reflect.AnnotatedWildcardType;
/*     */ import java.lang.reflect.ParameterizedType;
/*     */ import java.lang.reflect.Type;
/*     */ import java.lang.reflect.TypeVariable;
/*     */ import java.lang.reflect.WildcardType;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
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
/*     */ class VarMap
/*     */ {
/*  33 */   private final Map<TypeVariable, AnnotatedType> map = new HashMap<>();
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
/*     */   VarMap(AnnotatedParameterizedType type) {
/*     */     do {
/*  48 */       Class<?> clazz = (Class)((ParameterizedType)type.getType()).getRawType();
/*  49 */       AnnotatedType[] arguments = type.getAnnotatedActualTypeArguments();
/*  50 */       TypeVariable[] typeParameters = (TypeVariable[])clazz.getTypeParameters();
/*     */ 
/*     */       
/*  53 */       if (arguments.length != typeParameters.length) {
/*  54 */         throw new IllegalStateException("The given type [" + type + "] is inconsistent: it has " + arguments.length + " arguments instead of " + typeParameters.length);
/*     */       }
/*     */ 
/*     */       
/*  58 */       for (int i = 0; i < arguments.length; i++) {
/*  59 */         add(typeParameters[i], arguments[i]);
/*     */       }
/*     */       
/*  62 */       Type owner = ((ParameterizedType)type.getType()).getOwnerType();
/*  63 */       type = (owner instanceof ParameterizedType) ? (AnnotatedParameterizedType)GenericTypeReflector.annotate(owner) : null;
/*  64 */     } while (type != null);
/*     */   }
/*     */   
/*     */   VarMap(ParameterizedType type) {
/*  68 */     this((AnnotatedParameterizedType)GenericTypeReflector.annotate(type));
/*     */   }
/*     */   
/*     */   VarMap(TypeVariable[] variables, AnnotatedType[] values) {
/*  72 */     addAll(variables, values);
/*     */   }
/*     */   
/*     */   void add(TypeVariable variable, AnnotatedType value) {
/*  76 */     this.map.put(variable, value);
/*     */   }
/*     */   
/*     */   void addAll(TypeVariable[] variables, AnnotatedType[] values) {
/*  80 */     assert variables.length == values.length;
/*  81 */     for (int i = 0; i < variables.length; i++) {
/*  82 */       this.map.put(variables[i], values[i]);
/*     */     }
/*     */   }
/*     */   
/*     */   AnnotatedType map(AnnotatedType type) {
/*  87 */     return map(type, MappingMode.EXACT);
/*     */   }
/*     */   
/*     */   AnnotatedType map(AnnotatedType type, MappingMode mappingMode) {
/*  91 */     if (type.getType() instanceof Class)
/*  92 */       return GenericTypeReflector.updateAnnotations(type, ((Class)type.getType()).getAnnotations()); 
/*  93 */     if (type instanceof AnnotatedTypeVariable) {
/*  94 */       TypeVariable<?> tv = (TypeVariable)type.getType();
/*  95 */       if (!this.map.containsKey(tv)) {
/*  96 */         if (mappingMode.equals(MappingMode.ALLOW_INCOMPLETE)) {
/*  97 */           AnnotatedTypeVariable variable = (AnnotatedTypeVariable)type;
/*  98 */           AnnotatedType[] bounds = map(variable.getAnnotatedBounds(), mappingMode);
/*  99 */           Annotation[] arrayOfAnnotation = GenericTypeReflector.merge(new Annotation[][] { variable.getAnnotations(), tv.getAnnotations() });
/* 100 */           TypeVariableImpl<?> v = new TypeVariableImpl(tv, arrayOfAnnotation, bounds);
/* 101 */           return new AnnotatedTypeVariableImpl(v, arrayOfAnnotation);
/*     */         } 
/* 103 */         throw new UnresolvedTypeVariableException(tv);
/*     */       } 
/*     */       
/* 106 */       TypeVariable varFromClass = this.map.keySet().stream().filter(key -> key.equals(tv)).findFirst().get();
/* 107 */       Annotation[] merged = GenericTypeReflector.merge(new Annotation[][] { type.getAnnotations(), tv.getAnnotations(), ((AnnotatedType)this.map.get(tv)).getAnnotations(), varFromClass.getAnnotations() });
/* 108 */       return GenericTypeReflector.updateAnnotations(this.map.get(tv), merged);
/* 109 */     }  if (type instanceof AnnotatedParameterizedType) {
/* 110 */       AnnotatedParameterizedType pType = (AnnotatedParameterizedType)type;
/* 111 */       ParameterizedType inner = (ParameterizedType)pType.getType();
/* 112 */       Class raw = (Class)inner.getRawType();
/* 113 */       AnnotatedType[] typeParameters = new AnnotatedType[(raw.getTypeParameters()).length];
/* 114 */       for (int i = 0; i < typeParameters.length; i++) {
/* 115 */         AnnotatedType typeParameter = map(pType.getAnnotatedActualTypeArguments()[i], mappingMode);
/* 116 */         typeParameters[i] = GenericTypeReflector.updateAnnotations(typeParameter, raw.getTypeParameters()[i].getAnnotations());
/*     */       } 
/* 118 */       Type[] rawArgs = (Type[])Arrays.<AnnotatedType>stream(typeParameters).map(AnnotatedType::getType).toArray(x$0 -> new Type[x$0]);
/* 119 */       Type innerOwnerType = (inner.getOwnerType() == null) ? null : map(GenericTypeReflector.annotate(inner.getOwnerType()), mappingMode).getType();
/* 120 */       ParameterizedType newInner = new ParameterizedTypeImpl((Class)inner.getRawType(), rawArgs, innerOwnerType);
/* 121 */       return new AnnotatedParameterizedTypeImpl(newInner, GenericTypeReflector.merge(new Annotation[][] { pType.getAnnotations(), raw.getAnnotations() }, ), typeParameters);
/* 122 */     }  if (type instanceof AnnotatedWildcardType) {
/* 123 */       Type[] upperBounds; AnnotatedWildcardType wType = (AnnotatedWildcardType)type;
/* 124 */       AnnotatedType[] up = map(wType.getAnnotatedUpperBounds(), mappingMode);
/* 125 */       AnnotatedType[] lw = map(wType.getAnnotatedLowerBounds(), mappingMode);
/*     */       
/* 127 */       if (up == null || up.length == 0) {
/* 128 */         upperBounds = ((WildcardType)wType.getType()).getUpperBounds();
/*     */       } else {
/* 130 */         upperBounds = (Type[])Arrays.<AnnotatedType>stream(up).map(AnnotatedType::getType).toArray(x$0 -> new Type[x$0]);
/*     */       } 
/* 132 */       WildcardType w = new WildcardTypeImpl(upperBounds, (Type[])Arrays.<AnnotatedType>stream(lw).map(AnnotatedType::getType).toArray(x$0 -> new Type[x$0]));
/* 133 */       return new AnnotatedWildcardTypeImpl(w, wType.getAnnotations(), lw, up);
/* 134 */     }  if (type instanceof AnnotatedArrayType) {
/* 135 */       return AnnotatedArrayTypeImpl.createArrayType(map(((AnnotatedArrayType)type).getAnnotatedGenericComponentType(), mappingMode), type.getAnnotations());
/*     */     }
/* 137 */     throw new RuntimeException("Not implemented: mapping " + type.getClass() + " (" + type + ")");
/*     */   }
/*     */ 
/*     */   
/*     */   AnnotatedType[] map(AnnotatedType[] types) {
/* 142 */     return map(types, MappingMode.EXACT);
/*     */   }
/*     */   
/*     */   AnnotatedType[] map(AnnotatedType[] types, MappingMode mappingMode) {
/* 146 */     AnnotatedType[] result = new AnnotatedType[types.length];
/* 147 */     for (int i = 0; i < types.length; i++) {
/* 148 */       result[i] = map(types[i], mappingMode);
/*     */     }
/* 150 */     return result;
/*     */   }
/*     */   
/*     */   Type[] map(Type[] types) {
/* 154 */     AnnotatedType[] result = map((AnnotatedType[])Arrays.<Type>stream(types).map(GenericTypeReflector::annotate).toArray(x$0 -> new AnnotatedType[x$0]));
/* 155 */     return (Type[])Arrays.<AnnotatedType>stream(result).map(AnnotatedType::getType).toArray(x$0 -> new Type[x$0]);
/*     */   }
/*     */   VarMap() {}
/*     */   Type map(Type type) {
/* 159 */     return map(GenericTypeReflector.annotate(type)).getType();
/*     */   }
/*     */   
/*     */   public enum MappingMode {
/* 163 */     EXACT, ALLOW_INCOMPLETE;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\VarMap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */