/*    */ package io.leangen.geantyref;
/*    */ 
/*    */ import java.lang.reflect.AnnotatedParameterizedType;
/*    */ import java.lang.reflect.AnnotatedType;
/*    */ import java.lang.reflect.ParameterizedType;
/*    */ import java.lang.reflect.Type;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class TypeToken<T>
/*    */ {
/*    */   private final AnnotatedType type;
/*    */   
/*    */   protected TypeToken() {
/* 33 */     this.type = extractType();
/*    */   }
/*    */   
/*    */   private TypeToken(AnnotatedType type) {
/* 37 */     this.type = type;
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
/*    */   public static <T> TypeToken<T> get(Class<T> type) {
/* 49 */     return new TypeToken<T>(GenericTypeReflector.annotate(type))
/*    */       {
/*    */       
/*    */       };
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static TypeToken<?> get(Type type) {
/* 60 */     return new TypeToken(GenericTypeReflector.annotate(type)) {  }
/*    */       ;
/*    */   }
/*    */   public Type getType() {
/* 64 */     return this.type.getType();
/*    */   }
/*    */   
/*    */   public AnnotatedType getAnnotatedType() {
/* 68 */     return this.type;
/*    */   }
/*    */   
/*    */   public AnnotatedType getCanonicalType() {
/* 72 */     return GenericTypeReflector.toCanonical(this.type);
/*    */   }
/*    */   
/*    */   private AnnotatedType extractType() {
/* 76 */     AnnotatedType t = getClass().getAnnotatedSuperclass();
/* 77 */     if (!(t instanceof AnnotatedParameterizedType)) {
/* 78 */       throw new RuntimeException("Invalid TypeToken; must specify type parameters");
/*    */     }
/* 80 */     AnnotatedParameterizedType pt = (AnnotatedParameterizedType)t;
/* 81 */     if (((ParameterizedType)pt.getType()).getRawType() != TypeToken.class) {
/* 82 */       throw new RuntimeException("Invalid TypeToken; must directly extend TypeToken");
/*    */     }
/* 84 */     return pt.getAnnotatedActualTypeArguments()[0];
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object obj) {
/* 89 */     return (obj instanceof TypeToken && GenericTypeReflector.equals(this.type, ((TypeToken)obj).type));
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 94 */     return this.type.hashCode();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\TypeToken.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */