/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import io.leangen.geantyref.GenericTypeReflector;
/*    */ import java.lang.reflect.ParameterizedType;
/*    */ import java.lang.reflect.Type;
/*    */ import java.util.EnumSet;
/*    */ import java.util.LinkedHashSet;
/*    */ import java.util.Set;
/*    */ import org.spongepowered.configurate.util.CheckedConsumer;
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
/*    */ final class SetSerializer
/*    */   extends AbstractListChildSerializer<Set<?>>
/*    */ {
/*    */   static boolean accepts(Type type) {
/* 33 */     Class<?> erased = GenericTypeReflector.erase(type);
/* 34 */     return (Set.class.isAssignableFrom(erased) && (erased.isAssignableFrom(EnumSet.class) || erased.isAssignableFrom(LinkedHashSet.class)));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected Type elementType(Type containerType) throws SerializationException {
/* 42 */     if (!(containerType instanceof ParameterizedType)) {
/* 43 */       throw new SerializationException("Raw types are not supported for collections");
/*    */     }
/* 45 */     return ((ParameterizedType)containerType).getActualTypeArguments()[0];
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected Set<?> createNew(int length, Type elementType) {
/* 51 */     Class<?> erased = GenericTypeReflector.erase(elementType);
/* 52 */     if (erased.isEnum()) {
/* 53 */       return EnumSet.noneOf(erased.asSubclass(Enum.class));
/*    */     }
/* 55 */     return new LinkedHashSet(length);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void forEachElement(Set<?> collection, CheckedConsumer<Object, SerializationException> action) throws SerializationException {
/* 61 */     for (Object el : collection) {
/* 62 */       action.accept(el);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void deserializeSingle(int index, Set<?> collection, Object deserialized) {
/* 69 */     collection.add(deserialized);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\SetSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */