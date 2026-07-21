/*     */ package com.moulberry.axiom;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2514;
/*     */ import net.minecraft.class_2520;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class VersionUtilsNbt
/*     */ {
/*     */   public static Optional<Byte> CompoundTag_getByte(class_2487 compoundTag, String key) {
/*  17 */     return helperCompoundTagGetByte(compoundTag, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Byte> helperCompoundTagGetByte(class_2487 compoundTag, String key) {
/*  25 */     if (compoundTag.method_10573(key, 99)) {
/*  26 */       return Optional.of(Byte.valueOf(compoundTag.method_10571(key)));
/*     */     }
/*  28 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte CompoundTag_getByteOr(class_2487 compoundTag, String key, byte defaultValue) {
/*  38 */     return helperCompoundTagGetByteOr(compoundTag, key, defaultValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte helperCompoundTagGetByteOr(class_2487 compoundTag, String key, byte defaultValue) {
/*  46 */     if (compoundTag.method_10573(key, 99)) {
/*  47 */       return compoundTag.method_10571(key);
/*     */     }
/*  49 */     return defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Short> CompoundTag_getShort(class_2487 compoundTag, String key) {
/*  59 */     return helperCompoundTagGetShort(compoundTag, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Short> helperCompoundTagGetShort(class_2487 compoundTag, String key) {
/*  67 */     if (compoundTag.method_10573(key, 99)) {
/*  68 */       return Optional.of(Short.valueOf(compoundTag.method_10568(key)));
/*     */     }
/*  70 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static short CompoundTag_getShortOr(class_2487 compoundTag, String key, short defaultValue) {
/*  80 */     return helperCompoundTagGetShortOr(compoundTag, key, defaultValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static short helperCompoundTagGetShortOr(class_2487 compoundTag, String key, short defaultValue) {
/*  88 */     if (compoundTag.method_10573(key, 99)) {
/*  89 */       return compoundTag.method_10568(key);
/*     */     }
/*  91 */     return defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Integer> CompoundTag_getInt(class_2487 compoundTag, String key) {
/* 101 */     return helperCompoundTagGetInt(compoundTag, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Integer> helperCompoundTagGetInt(class_2487 compoundTag, String key) {
/* 109 */     if (compoundTag.method_10573(key, 99)) {
/* 110 */       return Optional.of(Integer.valueOf(compoundTag.method_10550(key)));
/*     */     }
/* 112 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int CompoundTag_getIntOr(class_2487 compoundTag, String key, int defaultValue) {
/* 122 */     return helperCompoundTagGetIntOr(compoundTag, key, defaultValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int helperCompoundTagGetIntOr(class_2487 compoundTag, String key, int defaultValue) {
/* 130 */     if (compoundTag.method_10573(key, 99)) {
/* 131 */       return compoundTag.method_10550(key);
/*     */     }
/* 133 */     return defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ListTag_getIntOr(class_2499 listTag, int index, int defaultValue) {
/* 143 */     return helperListTagGetIntOr(listTag, index, defaultValue);
/*     */   }
/*     */ 
/*     */   
/*     */   public static int helperListTagGetIntOr(class_2499 listTag, int index, int defaultValue) {
/* 148 */     return ((Integer)helperTagAsInt(listTag.method_10534(index)).orElse(Integer.valueOf(defaultValue))).intValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Integer> Tag_asInt(class_2520 tag) {
/* 156 */     return helperTagAsInt(tag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Integer> helperTagAsInt(class_2520 tag) {
/* 164 */     if (tag instanceof class_2514) { class_2514 numericTag = (class_2514)tag;
/* 165 */       return Optional.of(Integer.valueOf(numericTag.method_10701())); }
/*     */     
/* 167 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Long> CompoundTag_getLong(class_2487 compoundTag, String key) {
/* 177 */     return helperCompoundTagGetLong(compoundTag, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Long> helperCompoundTagGetLong(class_2487 compoundTag, String key) {
/* 185 */     if (compoundTag.method_10573(key, 99)) {
/* 186 */       return Optional.of(Long.valueOf(compoundTag.method_10537(key)));
/*     */     }
/* 188 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long CompoundTag_getLongOr(class_2487 compoundTag, String key, long defaultValue) {
/* 198 */     return helperCompoundTagGetLongOr(compoundTag, key, defaultValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long helperCompoundTagGetLongOr(class_2487 compoundTag, String key, long defaultValue) {
/* 206 */     if (compoundTag.method_10573(key, 99)) {
/* 207 */       return compoundTag.method_10537(key);
/*     */     }
/* 209 */     return defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Float> CompoundTag_getFloat(class_2487 compoundTag, String key) {
/* 219 */     return helperCompoundTagGetFloat(compoundTag, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Float> helperCompoundTagGetFloat(class_2487 compoundTag, String key) {
/* 227 */     if (compoundTag.method_10573(key, 99)) {
/* 228 */       return Optional.of(Float.valueOf(compoundTag.method_10583(key)));
/*     */     }
/* 230 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float CompoundTag_getFloatOr(class_2487 compoundTag, String key, float defaultValue) {
/* 240 */     return helperCompoundTagGetFloatOr(compoundTag, key, defaultValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float helperCompoundTagGetFloatOr(class_2487 compoundTag, String key, float defaultValue) {
/* 248 */     if (compoundTag.method_10573(key, 99)) {
/* 249 */       return compoundTag.method_10583(key);
/*     */     }
/* 251 */     return defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float ListTag_getFloatOr(class_2499 listTag, int index, float defaultValue) {
/* 261 */     return helperListTagGetFloatOr(listTag, index, defaultValue);
/*     */   }
/*     */ 
/*     */   
/*     */   public static float helperListTagGetFloatOr(class_2499 listTag, int index, float defaultValue) {
/* 266 */     return ((Float)helperTagAsFloat(listTag.method_10534(index)).orElse(Float.valueOf(defaultValue))).floatValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Float> Tag_asFloat(class_2520 tag) {
/* 274 */     return helperTagAsFloat(tag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Float> helperTagAsFloat(class_2520 tag) {
/* 282 */     if (tag instanceof class_2514) { class_2514 numericTag = (class_2514)tag;
/* 283 */       return Optional.of(Float.valueOf(numericTag.method_10700())); }
/*     */     
/* 285 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Double> CompoundTag_getDouble(class_2487 compoundTag, String key) {
/* 295 */     return helperCompoundTagGetDouble(compoundTag, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Double> helperCompoundTagGetDouble(class_2487 compoundTag, String key) {
/* 303 */     if (compoundTag.method_10573(key, 99)) {
/* 304 */       return Optional.of(Double.valueOf(compoundTag.method_10574(key)));
/*     */     }
/* 306 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static double CompoundTag_getDoubleOr(class_2487 compoundTag, String key, double defaultValue) {
/* 316 */     return helperCompoundTagGetDoubleOr(compoundTag, key, defaultValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static double helperCompoundTagGetDoubleOr(class_2487 compoundTag, String key, double defaultValue) {
/* 324 */     if (compoundTag.method_10573(key, 99)) {
/* 325 */       return compoundTag.method_10574(key);
/*     */     }
/* 327 */     return defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static double ListTag_getDoubleOr(class_2499 listTag, int index, double defaultValue) {
/* 337 */     return helperListTagGetDoubleOr(listTag, index, defaultValue);
/*     */   }
/*     */ 
/*     */   
/*     */   public static double helperListTagGetDoubleOr(class_2499 listTag, int index, double defaultValue) {
/* 342 */     return ((Double)helperTagAsDouble(listTag.method_10534(index)).orElse(Double.valueOf(defaultValue))).doubleValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Double> Tag_asDouble(class_2520 tag) {
/* 350 */     return helperTagAsDouble(tag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Double> helperTagAsDouble(class_2520 tag) {
/* 358 */     if (tag instanceof class_2514) { class_2514 numericTag = (class_2514)tag;
/* 359 */       return Optional.of(Double.valueOf(numericTag.method_10697())); }
/*     */     
/* 361 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<String> CompoundTag_getString(class_2487 compoundTag, String key) {
/* 371 */     return helperCompoundTagGetString(compoundTag, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<String> helperCompoundTagGetString(class_2487 compoundTag, String key) {
/* 379 */     if (compoundTag.method_10573(key, 8)) {
/* 380 */       return Optional.of(compoundTag.method_10558(key));
/*     */     }
/* 382 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String CompoundTag_getStringOr(class_2487 compoundTag, String key, String defaultValue) {
/* 392 */     return helperCompoundTagGetStringOr(compoundTag, key, defaultValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String helperCompoundTagGetStringOr(class_2487 compoundTag, String key, String defaultValue) {
/* 400 */     if (compoundTag.method_10573(key, 8)) {
/* 401 */       return compoundTag.method_10558(key);
/*     */     }
/* 403 */     return defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String ListTag_getStringOr(class_2499 listTag, int index, String defaultValue) {
/* 413 */     return helperListTagGetStringOr(listTag, index, defaultValue);
/*     */   }
/*     */ 
/*     */   
/*     */   public static String helperListTagGetStringOr(class_2499 listTag, int index, String defaultValue) {
/* 418 */     return helperTagAsString(listTag.method_10534(index)).orElse(defaultValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<String> Tag_asString(class_2520 tag) {
/* 426 */     return helperTagAsString(tag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<String> helperTagAsString(class_2520 tag) {
/* 434 */     if (tag.method_10711() == 8) {
/* 435 */       return Optional.of(tag.method_10714());
/*     */     }
/* 437 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<byte[]> CompoundTag_getByteArray(class_2487 compoundTag, String key) {
/* 447 */     return helperCompoundTagGetByteArray(compoundTag, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<byte[]> helperCompoundTagGetByteArray(class_2487 compoundTag, String key) {
/* 455 */     if (compoundTag.method_10573(key, 7)) {
/* 456 */       return (Optional)Optional.of(compoundTag.method_10547(key));
/*     */     }
/* 458 */     return (Optional)Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<int[]> CompoundTag_getIntArray(class_2487 compoundTag, String key) {
/* 468 */     return helperCompoundTagGetIntArray(compoundTag, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<int[]> helperCompoundTagGetIntArray(class_2487 compoundTag, String key) {
/* 476 */     if (compoundTag.method_10573(key, 11)) {
/* 477 */       return (Optional)Optional.of(compoundTag.method_10561(key));
/*     */     }
/* 479 */     return (Optional)Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<long[]> CompoundTag_getLongArray(class_2487 compoundTag, String key) {
/* 489 */     return helperCompoundTagGetLongArray(compoundTag, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<long[]> helperCompoundTagGetLongArray(class_2487 compoundTag, String key) {
/* 497 */     if (compoundTag.method_10573(key, 12)) {
/* 498 */       return (Optional)Optional.of(compoundTag.method_10565(key));
/*     */     }
/* 500 */     return (Optional)Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<class_2487> CompoundTag_getCompound(class_2487 compoundTag, String key) {
/* 510 */     return helperCompoundTagGetCompound(compoundTag, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<class_2487> helperCompoundTagGetCompound(class_2487 compoundTag, String key) {
/* 518 */     if (compoundTag.method_10573(key, 10)) {
/* 519 */       return Optional.of(compoundTag.method_10562(key));
/*     */     }
/* 521 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_2487 CompoundTag_getCompoundOrEmpty(class_2487 compoundTag, String key) {
/* 531 */     return compoundTag.method_10562(key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_2487 ListTag_getCompoundOrEmpty(class_2499 listTag, int index) {
/* 541 */     return listTag.method_10602(index);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Boolean> CompoundTag_getBoolean(class_2487 compoundTag, String key) {
/* 550 */     return helperCompoundTagGetBoolean(compoundTag, key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<Boolean> helperCompoundTagGetBoolean(class_2487 compoundTag, String key) {
/* 558 */     if (compoundTag.method_10573(key, 99)) {
/* 559 */       return Optional.of(Boolean.valueOf(compoundTag.method_10577(key)));
/*     */     }
/* 561 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean CompoundTag_getBooleanOr(class_2487 compoundTag, String key, boolean defaultValue) {
/* 571 */     return helperCompoundTagGetBooleanOr(compoundTag, key, defaultValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean helperCompoundTagGetBooleanOr(class_2487 compoundTag, String key, boolean defaultValue) {
/* 579 */     if (compoundTag.method_10573(key, 99)) {
/* 580 */       return compoundTag.method_10577(key);
/*     */     }
/* 582 */     return defaultValue;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\VersionUtilsNbt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */