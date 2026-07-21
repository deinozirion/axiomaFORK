/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import java.lang.reflect.Type;
/*    */ import java.util.UUID;
/*    */ import java.util.function.Predicate;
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
/*    */ final class UuidSerializer
/*    */   extends ScalarSerializer<UUID>
/*    */ {
/*    */   private static final char DASH = '-';
/*    */   
/*    */   UuidSerializer() {
/* 28 */     super(UUID.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public UUID deserialize(Type type, Object obj) throws SerializationException {
/* 33 */     if (obj instanceof long[]) {
/* 34 */       long[] arr = (long[])obj;
/* 35 */       if (arr.length == 2) {
/* 36 */         return new UUID(arr[0], arr[1]);
/*    */       }
/*    */     } 
/* 39 */     String uuidStr = obj.toString();
/* 40 */     if (uuidStr.length() == 32)
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 47 */       uuidStr = (new StringBuilder(36)).append(uuidStr, 0, 8).append('-').append(uuidStr, 8, 12).append('-').append(uuidStr, 12, 16).append('-').append(uuidStr, 16, 20).append('-').append(uuidStr, 20, 32).toString();
/*    */     }
/*    */     try {
/* 50 */       return UUID.fromString(uuidStr);
/* 51 */     } catch (IllegalArgumentException ex) {
/* 52 */       throw new CoercionFailedException(obj, "UUID");
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Object serialize(UUID item, Predicate<Class<?>> typeSupported) {
/* 58 */     return item.toString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\UuidSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */