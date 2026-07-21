/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import java.lang.reflect.Type;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.regex.Pattern;
/*    */ import java.util.regex.PatternSyntaxException;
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
/*    */ final class PatternSerializer
/*    */   extends ScalarSerializer<Pattern>
/*    */ {
/*    */   PatternSerializer() {
/* 27 */     super(Pattern.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public Pattern deserialize(Type type, Object obj) throws SerializationException {
/*    */     try {
/* 33 */       return Pattern.compile(obj.toString());
/* 34 */     } catch (PatternSyntaxException ex) {
/* 35 */       throw new SerializationException(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Object serialize(Pattern item, Predicate<Class<?>> typeSupported) {
/* 41 */     return item.pattern();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\PatternSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */