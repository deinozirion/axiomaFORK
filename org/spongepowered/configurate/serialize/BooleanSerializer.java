/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import java.lang.reflect.Type;
/*    */ import java.util.Locale;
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
/*    */ final class BooleanSerializer
/*    */   extends ScalarSerializer<Boolean>
/*    */ {
/*    */   BooleanSerializer() {
/* 39 */     super(Boolean.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public Boolean deserialize(Type type, Object value) throws SerializationException {
/* 44 */     if (value instanceof Number) {
/* 45 */       return Boolean.valueOf(!value.equals(Integer.valueOf(0)));
/*    */     }
/*    */     
/* 48 */     String potential = value.toString().toLowerCase(Locale.ROOT);
/* 49 */     if (potential.equals("true") || potential
/* 50 */       .equals("t") || potential
/* 51 */       .equals("yes") || potential
/* 52 */       .equals("y") || potential
/* 53 */       .equals("1"))
/* 54 */       return Boolean.valueOf(true); 
/* 55 */     if (potential.equals("false") || potential
/* 56 */       .equals("f") || potential
/* 57 */       .equals("no") || potential
/* 58 */       .equals("n") || potential
/* 59 */       .equals("0")) {
/* 60 */       return Boolean.valueOf(false);
/*    */     }
/*    */     
/* 63 */     throw new CoercionFailedException(type, value, "boolean");
/*    */   }
/*    */ 
/*    */   
/*    */   public Object serialize(Boolean item, Predicate<Class<?>> typeSupported) {
/* 68 */     if (typeSupported.test(Integer.class)) {
/* 69 */       return Integer.valueOf(item.booleanValue() ? 1 : 0);
/*    */     }
/* 71 */     return item.toString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\BooleanSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */