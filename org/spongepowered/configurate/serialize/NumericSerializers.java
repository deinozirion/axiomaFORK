/*     */ package org.spongepowered.configurate.serialize;
/*     */ 
/*     */ import java.util.Locale;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Predicate;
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
/*     */ final class NumericSerializers
/*     */ {
/*     */   private static final float EPSILON = 1.17549435E-38F;
/*     */   static final ScalarSerializer<Float> FLOAT;
/*     */   static final ScalarSerializer<Double> DOUBLE;
/*     */   static final ScalarSerializer<Byte> BYTE;
/*     */   static final ScalarSerializer<Short> SHORT;
/*     */   static final ScalarSerializer<Integer> INTEGER;
/*     */   static final ScalarSerializer<Long> LONG;
/*     */   
/*     */   private static boolean canRepresentDoubleAsFloat(double test) {
/*  94 */     if (test == 0.0D || test == -0.0D || !Double.isFinite(test)) {
/*  95 */       return true;
/*     */     }
/*     */ 
/*     */     
/*  99 */     int exponent = Math.getExponent(test);
/* 100 */     return (exponent >= -126 && exponent <= 127);
/*     */   }
/*     */   static {
/* 103 */     FLOAT = TypeSerializer.of(Float.class, (v, pass) -> pass.test(Double.class) ? Double.valueOf(v.doubleValue()) : v.toString(), v -> {
/*     */           if (v instanceof Number) {
/*     */             double d = ((Number)v).doubleValue();
/*     */             
/*     */             if (!canRepresentDoubleAsFloat(d)) {
/*     */               throw new SerializationException("Value " + d + " cannot be represented as a float without significant loss of precision");
/*     */             }
/*     */             
/*     */             return Float.valueOf((float)d);
/*     */           } 
/*     */           
/*     */           if (v instanceof CharSequence) {
/*     */             String value = v.toString();
/*     */             
/*     */             if (value.endsWith("f") || value.endsWith("F")) {
/*     */               value = value.substring(0, value.length() - 1);
/*     */             }
/*     */             
/*     */             try {
/*     */               return Float.valueOf(Float.parseFloat(value));
/* 123 */             } catch (NumberFormatException ex) {
/*     */               throw new SerializationException(ex);
/*     */             } 
/*     */           } 
/*     */           
/*     */           throw new CoercionFailedException(v, "float");
/*     */         });
/*     */     
/* 131 */     DOUBLE = TypeSerializer.of(Double.class, (v, pass) -> v.toString(), v -> {
/*     */           if (v instanceof Number) {
/*     */             return Double.valueOf(((Number)v).doubleValue());
/*     */           }
/*     */           
/*     */           if (v instanceof CharSequence) {
/*     */             String value = v.toString();
/*     */             if (value.endsWith("d") || value.endsWith("D")) {
/*     */               value = value.substring(0, value.length() - 1);
/*     */             }
/*     */             try {
/*     */               return Double.valueOf(Double.parseDouble(value));
/* 143 */             } catch (NumberFormatException ex) {
/*     */               throw new SerializationException(ex);
/*     */             } 
/*     */           } 
/*     */           
/*     */           throw new CoercionFailedException(v, "double");
/*     */         });
/*     */     
/* 151 */     BYTE = TypeSerializer.of(Byte.class, (v, pass) -> pass.test(Short.class) ? Short.valueOf(v.shortValue()) : (pass.test(Integer.class) ? Integer.valueOf(v.intValue()) : (pass.test(Double.class) ? Double.valueOf(v.doubleValue()) : (pass.test(Long.class) ? Long.valueOf(v.longValue()) : v.toString()))), value -> {
/*     */           if (value instanceof Float || value instanceof Double) {
/*     */             double absVal = Math.abs(((Number)value).doubleValue());
/*     */ 
/*     */ 
/*     */             
/*     */             if (absVal - Math.floor(absVal) < 1.1754943508222875E-38D && absVal <= 127.0D) {
/*     */               return Byte.valueOf((byte)(int)absVal);
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             throw new CoercionFailedException(value, "byte");
/*     */           } 
/*     */ 
/*     */           
/*     */           if (value instanceof Number) {
/*     */             long full = ((Number)value).longValue();
/*     */ 
/*     */             
/*     */             if (full > 127L || full < -128L) {
/*     */               throw new SerializationException("Value " + full + " is out of range for a byte ([" + -128 + "," + '' + "])");
/*     */             }
/*     */ 
/*     */             
/*     */             return Byte.valueOf((byte)(int)full);
/*     */           } 
/*     */ 
/*     */           
/*     */           if (value instanceof CharSequence) {
/*     */             return parseNumber(value.toString(), Byte::parseByte, Byte::parseByte, "b");
/*     */           }
/*     */ 
/*     */           
/*     */           throw new CoercionFailedException(value, "byte");
/*     */         });
/*     */ 
/*     */     
/* 189 */     SHORT = TypeSerializer.of(Short.class, (v, pass) -> pass.test(Integer.class) ? Integer.valueOf(v.intValue()) : (pass.test(Long.class) ? Long.valueOf(v.longValue()) : (pass.test(Double.class) ? Double.valueOf(v.doubleValue()) : v.toString())), value -> {
/*     */           if (value instanceof Float || value instanceof Double) {
/*     */             double absVal = Math.abs(((Number)value).doubleValue());
/*     */ 
/*     */             
/*     */             if (absVal - Math.floor(absVal) < 1.1754943508222875E-38D && absVal <= 32767.0D) {
/*     */               return Short.valueOf((short)(int)absVal);
/*     */             }
/*     */ 
/*     */             
/*     */             throw new CoercionFailedException(value, "short");
/*     */           } 
/*     */ 
/*     */           
/*     */           if (value instanceof Number) {
/*     */             long full = ((Number)value).longValue();
/*     */ 
/*     */             
/*     */             if (full > 32767L || full < -32768L) {
/*     */               throw new SerializationException("Value " + full + " is out of range for a short ([" + -32768 + "," + '翿' + "])");
/*     */             }
/*     */ 
/*     */             
/*     */             return Short.valueOf((short)(int)full);
/*     */           } 
/*     */ 
/*     */           
/*     */           if (value instanceof CharSequence) {
/*     */             return parseNumber(value.toString(), Short::parseShort, Short::parseShort, "s");
/*     */           }
/*     */ 
/*     */           
/*     */           throw new CoercionFailedException(value, "short");
/*     */         });
/*     */ 
/*     */     
/* 225 */     INTEGER = TypeSerializer.of(Integer.class, (v, pass) -> pass.test(Double.class) ? Double.valueOf(v.doubleValue()) : (pass.test(Long.class) ? Long.valueOf(v.longValue()) : v.toString()), value -> {
/*     */           if (value instanceof Float || value instanceof Double) {
/*     */             double absVal = Math.abs(((Number)value).doubleValue());
/*     */ 
/*     */             
/*     */             if (absVal - Math.floor(absVal) < 1.1754943508222875E-38D && absVal <= 2.147483647E9D) {
/*     */               return Integer.valueOf((int)absVal);
/*     */             }
/*     */ 
/*     */             
/*     */             throw new CoercionFailedException(value, "int");
/*     */           } 
/*     */ 
/*     */           
/*     */           if (value instanceof Number) {
/*     */             long full = ((Number)value).longValue();
/*     */ 
/*     */             
/*     */             if (full > 2147483647L || full < -2147483648L) {
/*     */               throw new SerializationException("Value " + full + " is out of range for an integer ([" + -2147483648 + "," + 2147483647 + "])");
/*     */             }
/*     */ 
/*     */             
/*     */             return Integer.valueOf((int)full);
/*     */           } 
/*     */ 
/*     */           
/*     */           if (value instanceof CharSequence) {
/*     */             return parseNumber(value.toString(), Integer::parseInt, Integer::parseUnsignedInt, "i");
/*     */           }
/*     */           
/*     */           throw new CoercionFailedException(value, "int");
/*     */         });
/*     */     
/* 259 */     LONG = TypeSerializer.of(Long.class, (v, pass) -> v.toString(), value -> {
/*     */           if (value instanceof Float || value instanceof Double) {
/*     */             double absVal = Math.abs(((Number)value).doubleValue());
/*     */             if (absVal - Math.floor(absVal) < 1.1754943508222875E-38D && absVal <= 9.223372036854776E18D) {
/*     */               return Long.valueOf((long)absVal);
/*     */             }
/*     */             throw new CoercionFailedException(value, "long");
/*     */           } 
/*     */           if (value instanceof Number) {
/*     */             return Long.valueOf(((Number)value).longValue());
/*     */           }
/*     */           if (value instanceof CharSequence) {
/*     */             return parseNumber(value.toString(), Long::parseLong, Long::parseUnsignedLong, "l");
/*     */           }
/*     */           throw new CoercionFailedException(value, "long");
/*     */         });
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
/*     */   static <T extends Number> T parseNumber(String input, BiFunction<String, Integer, T> parseFunc, BiFunction<String, Integer, T> unsignedParseFunc, String suffix) throws SerializationException {
/* 298 */     boolean unsigned = false;
/* 299 */     boolean negative = false;
/*     */     
/* 301 */     int startIdx = 0;
/* 302 */     int endIdx = input.length();
/*     */ 
/*     */     
/* 305 */     if (input.endsWith(suffix) || input.endsWith(suffix.toUpperCase(Locale.ROOT))) {
/* 306 */       endIdx--;
/*     */     }
/*     */ 
/*     */     
/* 310 */     if (endIdx > 0 && input.charAt(endIdx - 1) == 'u') {
/* 311 */       unsigned = true;
/* 312 */       endIdx--;
/*     */     } 
/*     */     
/* 315 */     if (endIdx > startIdx && input.charAt(startIdx) == '-') {
/* 316 */       if (unsigned) {
/* 317 */         throw new SerializationException("Negative numbers cannot be unsigned! (both - prefix and u suffix were used)");
/*     */       }
/* 319 */       negative = true;
/* 320 */       startIdx++;
/* 321 */     } else if (endIdx > startIdx && input.charAt(startIdx) == '+') {
/* 322 */       startIdx++;
/*     */     } 
/*     */ 
/*     */     
/* 326 */     int radix = 10;
/* 327 */     if (input.startsWith("0x", startIdx)) {
/* 328 */       radix = 16;
/* 329 */       startIdx += 2;
/* 330 */     } else if (input.length() > startIdx && input.charAt(startIdx) == '#') {
/* 331 */       radix = 16;
/* 332 */       startIdx++;
/* 333 */     } else if (input.startsWith("0b", startIdx)) {
/* 334 */       radix = 2;
/* 335 */       startIdx += 2;
/*     */     } 
/*     */     
/* 338 */     input = input.substring(startIdx, endIdx);
/*     */     
/* 340 */     if (negative) {
/* 341 */       input = "-" + input;
/*     */     }
/*     */     try {
/* 344 */       return (unsigned ? unsignedParseFunc : parseFunc).apply(input, Integer.valueOf(radix));
/* 345 */     } catch (IllegalArgumentException ex) {
/* 346 */       throw new SerializationException(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\NumericSerializers.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */