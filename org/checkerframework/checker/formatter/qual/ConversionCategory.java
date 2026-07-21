/*     */ package org.checkerframework.checker.formatter.qual;
/*     */ 
/*     */ import java.math.BigDecimal;
/*     */ import java.math.BigInteger;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Calendar;
/*     */ import java.util.Date;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.StringJoiner;
/*     */ import org.checkerframework.dataflow.qual.Pure;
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
/*     */ public enum ConversionCategory
/*     */ {
/*  40 */   GENERAL("bBhHsS", (Class[])null),
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  47 */   CHAR("cC", new Class[] { Character.class, Byte.class, Short.class, Integer.class
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }),
/*  53 */   INT("doxX", new Class[] { Byte.class, Short.class, Integer.class, Long.class, BigInteger.class
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }),
/*  59 */   FLOAT("eEfgGaA", new Class[] { Float.class, Double.class, BigDecimal.class
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }),
/*  65 */   TIME("tT", new Class[] { Long.class, Calendar.class, Date.class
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
/*     */     }),
/*  88 */   CHAR_AND_INT(null, new Class[] { Byte.class, Short.class, Integer.class
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }),
/*  95 */   INT_AND_TIME(null, new Class[] { Long.class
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
/*     */     }),
/* 107 */   NULL(null, new Class[0]),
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
/* 119 */   UNUSED(null, (Class[])null);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Class<?>[] types;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String chars;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ConversionCategory(String chars, Class<?>... types) {
/* 135 */     this.chars = chars;
/* 136 */     if (types == null) {
/* 137 */       this.types = types;
/*     */     } else {
/* 139 */       List<Class<?>> typesWithPrimitives = new ArrayList<>(types.length);
/* 140 */       for (Class<?> type : types) {
/* 141 */         typesWithPrimitives.add(type);
/* 142 */         Class<?> unwrapped = unwrapPrimitive(type);
/* 143 */         if (unwrapped != null) {
/* 144 */           typesWithPrimitives.add(unwrapped);
/*     */         }
/*     */       } 
/* 147 */       this.types = (Class[])typesWithPrimitives.<Class<?>[]>toArray((Class<?>[][])new Class[typesWithPrimitives.size()]);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Class<? extends Object> unwrapPrimitive(Class<?> c) {
/* 159 */     if (c == Byte.class) {
/* 160 */       return (Class)byte.class;
/*     */     }
/* 162 */     if (c == Character.class) {
/* 163 */       return (Class)char.class;
/*     */     }
/* 165 */     if (c == Short.class) {
/* 166 */       return (Class)short.class;
/*     */     }
/* 168 */     if (c == Integer.class) {
/* 169 */       return (Class)int.class;
/*     */     }
/* 171 */     if (c == Long.class) {
/* 172 */       return (Class)long.class;
/*     */     }
/* 174 */     if (c == Float.class) {
/* 175 */       return (Class)float.class;
/*     */     }
/* 177 */     if (c == Double.class) {
/* 178 */       return (Class)double.class;
/*     */     }
/* 180 */     if (c == Boolean.class) {
/* 181 */       return (Class)boolean.class;
/*     */     }
/* 183 */     return null;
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
/*     */   public static ConversionCategory fromConversionChar(char c) {
/* 198 */     for (ConversionCategory v : new ConversionCategory[] { GENERAL, CHAR, INT, FLOAT, TIME }) {
/* 199 */       if (v.chars.contains(String.valueOf(c))) {
/* 200 */         return v;
/*     */       }
/*     */     } 
/* 203 */     throw new IllegalArgumentException("Bad conversion character " + c);
/*     */   }
/*     */   
/*     */   private static <E> Set<E> arrayToSet(E[] a) {
/* 207 */     return new HashSet<>(Arrays.asList(a));
/*     */   }
/*     */   
/*     */   public static boolean isSubsetOf(ConversionCategory a, ConversionCategory b) {
/* 211 */     return (intersect(a, b) == a);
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
/*     */   public static ConversionCategory intersect(ConversionCategory a, ConversionCategory b) {
/* 230 */     if (a == UNUSED) {
/* 231 */       return b;
/*     */     }
/* 233 */     if (b == UNUSED) {
/* 234 */       return a;
/*     */     }
/* 236 */     if (a == GENERAL) {
/* 237 */       return b;
/*     */     }
/* 239 */     if (b == GENERAL) {
/* 240 */       return a;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 245 */     Set<Class<?>> as = arrayToSet(a.types);
/*     */ 
/*     */     
/* 248 */     Set<Class<?>> bs = arrayToSet(b.types);
/* 249 */     as.retainAll(bs);
/*     */     
/* 251 */     for (ConversionCategory v : new ConversionCategory[] { CHAR, INT, FLOAT, TIME, CHAR_AND_INT, INT_AND_TIME, NULL }) {
/*     */ 
/*     */       
/* 254 */       Set<Class<?>> vs = arrayToSet(v.types);
/* 255 */       if (vs.equals(as)) {
/* 256 */         return v;
/*     */       }
/*     */     } 
/* 259 */     throw new RuntimeException();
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
/*     */   public static ConversionCategory union(ConversionCategory a, ConversionCategory b) {
/* 278 */     if (a == UNUSED || b == UNUSED) {
/* 279 */       return UNUSED;
/*     */     }
/* 281 */     if (a == GENERAL || b == GENERAL) {
/* 282 */       return GENERAL;
/*     */     }
/* 284 */     if ((a == CHAR_AND_INT && b == INT_AND_TIME) || (a == INT_AND_TIME && b == CHAR_AND_INT))
/*     */     {
/*     */ 
/*     */       
/* 288 */       return INT;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 293 */     Set<Class<?>> as = arrayToSet(a.types);
/*     */ 
/*     */     
/* 296 */     Set<Class<?>> bs = arrayToSet(b.types);
/* 297 */     as.addAll(bs);
/*     */     
/* 299 */     for (ConversionCategory v : new ConversionCategory[] { NULL, CHAR_AND_INT, INT_AND_TIME, CHAR, INT, FLOAT, TIME }) {
/*     */ 
/*     */       
/* 302 */       Set<Class<?>> vs = arrayToSet(v.types);
/* 303 */       if (vs.equals(as)) {
/* 304 */         return v;
/*     */       }
/*     */     } 
/*     */     
/* 308 */     return GENERAL;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAssignableFrom(Class<?> argType) {
/* 318 */     if (this.types == null) {
/* 319 */       return true;
/*     */     }
/* 321 */     if (argType == void.class) {
/* 322 */       return true;
/*     */     }
/* 324 */     for (Class<?> c : this.types) {
/* 325 */       if (c.isAssignableFrom(argType)) {
/* 326 */         return true;
/*     */       }
/*     */     } 
/* 329 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Pure
/*     */   public String toString() {
/* 336 */     StringBuilder sb = new StringBuilder();
/* 337 */     sb.append(name());
/* 338 */     sb.append(" conversion category");
/*     */     
/* 340 */     if (this.types == null || this.types.length == 0) {
/* 341 */       return sb.toString();
/*     */     }
/*     */     
/* 344 */     StringJoiner sj = new StringJoiner(", ", "(one of: ", ")");
/* 345 */     for (Class<?> cls : this.types) {
/* 346 */       sj.add(cls.getSimpleName());
/*     */     }
/* 348 */     sb.append(" ");
/* 349 */     sb.append(sj);
/*     */     
/* 351 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\checkerframework\checker\formatter\qual\ConversionCategory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */