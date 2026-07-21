/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import io.leangen.geantyref.TypeToken;
/*    */ import java.lang.reflect.ParameterizedType;
/*    */ import java.lang.reflect.Type;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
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
/*    */ final class ListSerializer
/*    */   extends AbstractListChildSerializer<List<?>>
/*    */ {
/* 30 */   static final TypeToken<List<?>> TYPE = new TypeToken<List<?>>()
/*    */     {
/*    */     
/*    */     };
/*    */ 
/*    */   
/*    */   protected Type elementType(Type containerType) throws SerializationException {
/* 37 */     if (!(containerType instanceof ParameterizedType)) {
/* 38 */       throw new SerializationException(containerType, "Raw types are not supported for collections");
/*    */     }
/* 40 */     return ((ParameterizedType)containerType).getActualTypeArguments()[0];
/*    */   }
/*    */ 
/*    */   
/*    */   protected List<?> createNew(int length, Type elementType) {
/* 45 */     return new ArrayList(length);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void forEachElement(List<?> collection, CheckedConsumer<Object, SerializationException> action) throws SerializationException {
/* 51 */     for (Object el : collection) {
/* 52 */       action.accept(el);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void deserializeSingle(int index, List<?> collection, Object deserialized) {
/* 59 */     collection.add(deserialized);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\ListSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */