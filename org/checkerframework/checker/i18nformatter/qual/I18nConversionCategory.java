/*     */ package org.checkerframework.checker.i18nformatter.qual;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import java.util.Date;
/*     */ import java.util.HashSet;
/*     */ import java.util.Set;
/*     */ import java.util.StringJoiner;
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
/*     */ public enum I18nConversionCategory
/*     */ {
/*  36 */   UNUSED(null, null),
/*     */ 
/*     */   
/*  39 */   GENERAL(null, null),
/*     */ 
/*     */   
/*  42 */   DATE(new Class[] { Date.class, Number.class }, new String[] { "date", "time"
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }),
/*  53 */   NUMBER(new Class[] { Number.class }, new String[] { "number", "choice" });
/*     */   
/*     */   public final Class<?>[] types;
/*     */   
/*     */   public final String[] strings;
/*     */   
/*     */   static I18nConversionCategory[] namedCategories;
/*     */   
/*     */   I18nConversionCategory(Class<?>[] types, String[] strings) {
/*  62 */     this.types = types;
/*  63 */     this.strings = strings;
/*     */   }
/*     */   
/*     */   static {
/*  67 */     namedCategories = new I18nConversionCategory[] { DATE, NUMBER };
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
/*     */   public static I18nConversionCategory stringToI18nConversionCategory(String string) {
/*  81 */     string = string.toLowerCase();
/*  82 */     for (I18nConversionCategory v : namedCategories) {
/*  83 */       for (String s : v.strings) {
/*  84 */         if (s.equals(string)) {
/*  85 */           return v;
/*     */         }
/*     */       } 
/*     */     } 
/*  89 */     throw new IllegalArgumentException("Invalid format type " + string);
/*     */   }
/*     */   
/*     */   private static <E> Set<E> arrayToSet(E[] a) {
/*  93 */     return new HashSet<>(Arrays.asList(a));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isSubsetOf(I18nConversionCategory a, I18nConversionCategory b) {
/* 102 */     return (intersect(a, b) == a);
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
/*     */   public static I18nConversionCategory intersect(I18nConversionCategory a, I18nConversionCategory b) {
/* 118 */     if (a == UNUSED) {
/* 119 */       return b;
/*     */     }
/* 121 */     if (b == UNUSED) {
/* 122 */       return a;
/*     */     }
/* 124 */     if (a == GENERAL) {
/* 125 */       return b;
/*     */     }
/* 127 */     if (b == GENERAL) {
/* 128 */       return a;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 133 */     Set<Class<?>> as = arrayToSet(a.types);
/*     */ 
/*     */     
/* 136 */     Set<Class<?>> bs = arrayToSet(b.types);
/* 137 */     as.retainAll(bs);
/* 138 */     for (I18nConversionCategory v : new I18nConversionCategory[] { DATE, NUMBER }) {
/*     */       
/* 140 */       Set<Class<?>> vs = arrayToSet(v.types);
/* 141 */       if (vs.equals(as)) {
/* 142 */         return v;
/*     */       }
/*     */     } 
/* 145 */     throw new RuntimeException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static I18nConversionCategory union(I18nConversionCategory a, I18nConversionCategory b) {
/* 156 */     if (a == UNUSED || b == UNUSED) {
/* 157 */       return UNUSED;
/*     */     }
/* 159 */     if (a == GENERAL || b == GENERAL) {
/* 160 */       return GENERAL;
/*     */     }
/* 162 */     if (a == DATE || b == DATE) {
/* 163 */       return DATE;
/*     */     }
/* 165 */     return NUMBER;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAssignableFrom(Class<?> argType) {
/* 175 */     if (this.types == null) {
/* 176 */       return true;
/*     */     }
/* 178 */     if (argType == void.class) {
/* 179 */       return true;
/*     */     }
/* 181 */     for (Class<?> c : this.types) {
/* 182 */       if (c.isAssignableFrom(argType)) {
/* 183 */         return true;
/*     */       }
/*     */     } 
/* 186 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 192 */     StringBuilder sb = new StringBuilder(name());
/* 193 */     if (this.types == null) {
/* 194 */       sb.append(" conversion category (all types)");
/*     */     } else {
/* 196 */       StringJoiner sj = new StringJoiner(", ", " conversion category (one of: ", ")");
/* 197 */       for (Class<?> cls : this.types) {
/* 198 */         sj.add(cls.getCanonicalName());
/*     */       }
/* 200 */       sb.append(sj);
/*     */     } 
/* 202 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\checkerframework\checker\i18nformatter\qual\I18nConversionCategory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */