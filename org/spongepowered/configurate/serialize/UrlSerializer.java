/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import java.lang.reflect.Type;
/*    */ import java.net.MalformedURLException;
/*    */ import java.net.URL;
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
/*    */ final class UrlSerializer
/*    */   extends ScalarSerializer<URL>
/*    */ {
/*    */   UrlSerializer() {
/* 27 */     super(URL.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public URL deserialize(Type type, Object obj) throws SerializationException {
/* 32 */     String plainUri = obj.toString();
/*    */     try {
/* 34 */       return new URL(plainUri);
/* 35 */     } catch (MalformedURLException e) {
/* 36 */       throw new CoercionFailedException(obj, "URL");
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Object serialize(URL item, Predicate<Class<?>> typeSupported) {
/* 42 */     return item.toString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\UrlSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */