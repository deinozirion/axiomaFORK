/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import java.lang.reflect.Type;
/*    */ import java.net.URI;
/*    */ import java.net.URISyntaxException;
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
/*    */ final class UriSerializer
/*    */   extends ScalarSerializer<URI>
/*    */ {
/*    */   UriSerializer() {
/* 27 */     super(URI.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public URI deserialize(Type type, Object obj) throws SerializationException {
/* 32 */     String plainUri = obj.toString();
/*    */     try {
/* 34 */       return new URI(plainUri);
/* 35 */     } catch (URISyntaxException e) {
/* 36 */       throw new CoercionFailedException(obj, "URI");
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Object serialize(URI item, Predicate<Class<?>> typeSupported) {
/* 42 */     return item.toString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\UriSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */