/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import java.lang.reflect.Type;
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
/*    */ 
/*    */ 
/*    */ final class CharSerializer
/*    */   extends ScalarSerializer<Character>
/*    */ {
/*    */   CharSerializer() {
/* 27 */     super(Character.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public Character deserialize(Type type, Object val) throws SerializationException {
/* 32 */     if (val instanceof String) {
/* 33 */       String strVal = (String)val;
/* 34 */       if (strVal.length() == 1) {
/* 35 */         return Character.valueOf(strVal.charAt(0));
/*    */       }
/* 37 */       throw new SerializationException(type, "Only single character expected, but received " + strVal);
/* 38 */     }  if (val instanceof Number) {
/* 39 */       return Character.valueOf((char)((Number)val).shortValue());
/*    */     }
/* 41 */     throw new CoercionFailedException(type, val, "char");
/*    */   }
/*    */ 
/*    */   
/*    */   public Object serialize(Character item, Predicate<Class<?>> typeSupported) {
/* 46 */     if (typeSupported.test(char.class)) {
/* 47 */       return item;
/*    */     }
/* 49 */     return item.toString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\CharSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */