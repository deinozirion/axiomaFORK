/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import io.leangen.geantyref.GenericTypeReflector;
/*    */ import io.leangen.geantyref.TypeToken;
/*    */ import java.lang.reflect.Type;
/*    */ import java.util.function.Predicate;
/*    */ import org.spongepowered.configurate.util.EnumLookup;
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
/*    */ final class EnumValueSerializer
/*    */   extends ScalarSerializer<Enum<?>>
/*    */ {
/*    */   EnumValueSerializer() {
/* 31 */     super(new TypeToken<Enum<?>>() {  }
/*    */       );
/*    */   }
/*    */   
/*    */   public Enum<?> deserialize(Type type, Object obj) throws SerializationException {
/* 36 */     String enumConstant = obj.toString();
/*    */     
/* 38 */     Enum<?> ret = EnumLookup.lookupEnum(GenericTypeReflector.erase(type).asSubclass(Enum.class), enumConstant);
/* 39 */     if (ret == null) {
/* 40 */       throw new SerializationException(type, "Invalid enum constant provided, expected a value of enum, got " + enumConstant);
/*    */     }
/* 42 */     return ret;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object serialize(Enum<?> item, Predicate<Class<?>> typeSupported) {
/* 47 */     return item.name();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\EnumValueSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */