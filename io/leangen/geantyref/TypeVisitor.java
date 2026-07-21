/*     */ package io.leangen.geantyref;
/*     */ 
/*     */ import java.lang.reflect.AnnotatedArrayType;
/*     */ import java.lang.reflect.AnnotatedParameterizedType;
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.lang.reflect.AnnotatedTypeVariable;
/*     */ import java.lang.reflect.AnnotatedWildcardType;
/*     */ import java.lang.reflect.Type;
/*     */ import java.lang.reflect.TypeVariable;
/*     */ import java.lang.reflect.WildcardType;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.IdentityHashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class TypeVisitor
/*     */ {
/*  22 */   private final Map<TypeVariable, AnnotatedTypeVariable> varCache = new IdentityHashMap<>();
/*  23 */   private final Map<AnnotatedCaptureCacheKey, AnnotatedType> captureCache = new HashMap<>();
/*     */ 
/*     */ 
/*     */   
/*     */   protected AnnotatedType visitParameterizedType(AnnotatedParameterizedType type) {
/*  28 */     AnnotatedType[] params = (AnnotatedType[])Arrays.<AnnotatedType>stream(type.getAnnotatedActualTypeArguments()).map(param -> GenericTypeReflector.transform(param, this)).toArray(x$0 -> new AnnotatedType[x$0]);
/*     */     
/*  30 */     return GenericTypeReflector.replaceParameters(type, params);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected AnnotatedType visitWildcardType(AnnotatedWildcardType type) {
/*  36 */     AnnotatedType[] lowerBounds = (AnnotatedType[])Arrays.<AnnotatedType>stream(type.getAnnotatedLowerBounds()).map(bound -> GenericTypeReflector.transform(bound, this)).toArray(x$0 -> new AnnotatedType[x$0]);
/*     */ 
/*     */     
/*  39 */     AnnotatedType[] upperBounds = (AnnotatedType[])Arrays.<AnnotatedType>stream(type.getAnnotatedUpperBounds()).map(bound -> GenericTypeReflector.transform(bound, this)).toArray(x$0 -> new AnnotatedType[x$0]);
/*     */ 
/*     */     
/*  42 */     (new Type[1])[0] = Object.class;
/*     */     
/*  44 */     WildcardType inner = new WildcardTypeImpl((upperBounds.length > 0) ? (Type[])Arrays.<AnnotatedType>stream(upperBounds).map(AnnotatedType::getType).toArray(x$0 -> new Type[x$0]) : new Type[1], (Type[])Arrays.<AnnotatedType>stream(lowerBounds).map(AnnotatedType::getType).toArray(x$0 -> new Type[x$0]));
/*  45 */     return new AnnotatedWildcardTypeImpl(inner, type.getAnnotations(), lowerBounds, upperBounds);
/*     */   }
/*     */ 
/*     */   
/*     */   protected AnnotatedType visitVariable(AnnotatedTypeVariable type) {
/*  50 */     TypeVariable<?> var = (TypeVariable)type.getType();
/*  51 */     if (this.varCache.containsKey(var)) {
/*  52 */       return this.varCache.get(var);
/*     */     }
/*  54 */     AnnotatedTypeVariableImpl variable = new AnnotatedTypeVariableImpl(var, type.getAnnotations());
/*  55 */     this.varCache.put(var, variable);
/*     */ 
/*     */     
/*  58 */     AnnotatedType[] bounds = (AnnotatedType[])Arrays.<AnnotatedType>stream(type.getAnnotatedBounds()).map(bound -> GenericTypeReflector.transform(bound, this)).toArray(x$0 -> new AnnotatedType[x$0]);
/*  59 */     variable.init(bounds);
/*  60 */     return variable;
/*     */   }
/*     */   
/*     */   protected AnnotatedType visitArray(AnnotatedArrayType type) {
/*  64 */     AnnotatedType componentType = GenericTypeReflector.transform(type.getAnnotatedGenericComponentType(), this);
/*  65 */     return new AnnotatedArrayTypeImpl(GenericArrayTypeImpl.createArrayType(componentType.getType()), type.getAnnotations(), componentType);
/*     */   }
/*     */   
/*     */   protected AnnotatedType visitCaptureType(AnnotatedCaptureType type) {
/*  69 */     AnnotatedCaptureCacheKey key = new AnnotatedCaptureCacheKey(type);
/*  70 */     if (this.captureCache.containsKey(key)) {
/*  71 */       return this.captureCache.get(key);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  76 */     AnnotatedCaptureType annotatedCapture = new AnnotatedCaptureTypeImpl((CaptureType)type.getType(), (AnnotatedWildcardType)GenericTypeReflector.transform(type.getAnnotatedWildcardType(), this), (AnnotatedTypeVariable)GenericTypeReflector.transform(type.getAnnotatedTypeVariable(), this), null, type.getAnnotations());
/*  77 */     this.captureCache.put(key, annotatedCapture);
/*     */ 
/*     */     
/*  80 */     AnnotatedType[] upperBounds = (AnnotatedType[])Arrays.<AnnotatedType>stream(type.getAnnotatedUpperBounds()).map(bound -> GenericTypeReflector.transform(bound, this)).toArray(x$0 -> new AnnotatedType[x$0]);
/*  81 */     annotatedCapture.setAnnotatedUpperBounds(upperBounds);
/*  82 */     return annotatedCapture;
/*     */   }
/*     */   
/*     */   protected AnnotatedType visitClass(AnnotatedType type) {
/*  86 */     return type;
/*     */   }
/*     */   
/*     */   protected AnnotatedType visitUnmatched(AnnotatedType type) {
/*  90 */     return type;
/*     */   }
/*     */   
/*     */   private static class AnnotatedCaptureCacheKey {
/*     */     AnnotatedCaptureType capture;
/*     */     CaptureType raw;
/*     */     
/*     */     AnnotatedCaptureCacheKey(AnnotatedCaptureType capture) {
/*  98 */       this.capture = capture;
/*  99 */       this.raw = (CaptureType)capture.getType();
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 104 */       return 127 * this.raw.getWildcardType().hashCode() ^ this.raw.getTypeVariable().hashCode() ^ GenericTypeReflector.hashCode(Arrays.stream(this.capture.getAnnotations()));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object obj) {
/* 109 */       if (this == obj) return true; 
/* 110 */       if (!(obj instanceof AnnotatedCaptureCacheKey)) return false;
/*     */       
/* 112 */       AnnotatedCaptureCacheKey that = (AnnotatedCaptureCacheKey)obj;
/* 113 */       return (this.capture == that.capture || ((new GenericTypeReflector.CaptureCacheKey(this.raw))
/* 114 */         .equals(new GenericTypeReflector.CaptureCacheKey(that.raw)) && 
/* 115 */         Arrays.equals((Object[])this.capture.getAnnotations(), (Object[])that.capture.getAnnotations())));
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\TypeVisitor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */