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
/*    */ final class StringSerializer
/*    */   extends ScalarSerializer<String>
/*    */ {
/*    */   StringSerializer() {
/* 25 */     super(String.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public String deserialize(Type type, Object obj) {
/* 30 */     return obj.toString();
/*    */   }
/*    */ 
/*    */   
/*    */   public Object serialize(String item, Predicate<Class<?>> typeSupported) {
/* 35 */     return item;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\StringSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */