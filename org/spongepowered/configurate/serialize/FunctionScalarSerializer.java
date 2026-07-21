/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import java.lang.reflect.Type;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Predicate;
/*    */ import org.spongepowered.configurate.util.CheckedFunction;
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
/*    */ final class FunctionScalarSerializer<T>
/*    */   extends ScalarSerializer<T>
/*    */ {
/*    */   private final CheckedFunction<Object, T, SerializationException> deserializer;
/*    */   private final BiFunction<T, Predicate<Class<?>>, Object> serializer;
/*    */   
/*    */   FunctionScalarSerializer(Type type, CheckedFunction<Object, T, SerializationException> deserializer, BiFunction<T, Predicate<Class<?>>, Object> serializer) {
/* 32 */     super(type);
/* 33 */     this.deserializer = deserializer;
/* 34 */     this.serializer = serializer;
/*    */   }
/*    */ 
/*    */   
/*    */   public T deserialize(Type type, Object obj) throws SerializationException {
/*    */     try {
/* 40 */       return (T)this.deserializer.apply(obj);
/* 41 */     } catch (SerializationException ex) {
/* 42 */       ex.initType(type);
/* 43 */       throw ex;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Object serialize(T item, Predicate<Class<?>> typeSupported) {
/* 49 */     return this.serializer.apply(item, typeSupported);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\FunctionScalarSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */