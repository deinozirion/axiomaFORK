/*    */ package org.spongepowered.configurate.util;
/*    */ 
/*    */ import java.util.Collections;
/*    */ import java.util.HashMap;
/*    */ import java.util.Locale;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.WeakHashMap;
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
/*    */ public final class EnumLookup
/*    */ {
/* 53 */   private static final Map<Class<? extends Enum<?>>, Map<String, Enum<?>>> ENUM_FIELD_CACHE = new WeakHashMap<>();
/*    */ 
/*    */   
/*    */   private static String processKey(String key) {
/* 57 */     return "🌸" + key.toLowerCase(Locale.ROOT).replace("_", "");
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
/*    */   public static <T extends Enum<T>> T lookupEnum(Class<T> clazz, String key) {
/* 71 */     Map<String, Enum<?>> vals = ENUM_FIELD_CACHE.computeIfAbsent((Class<? extends Enum<?>>)Objects.requireNonNull(clazz), c2 -> {
/*    */           Map<String, Enum<?>> ret = new HashMap<>();
/*    */           
/*    */           for (Enum<?> field : (Enum[])c2.getEnumConstants()) {
/*    */             ret.put(field.name(), field);
/*    */             
/*    */             ret.putIfAbsent(processKey(field.name()), field);
/*    */           } 
/*    */           return Collections.unmodifiableMap(ret);
/*    */         });
/* 81 */     Enum<?> possibleRet = vals.get(Objects.requireNonNull(key, "key"));
/* 82 */     if (possibleRet != null) {
/* 83 */       return (T)possibleRet;
/*    */     }
/* 85 */     return (T)vals.get(processKey(key));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurat\\util\EnumLookup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */