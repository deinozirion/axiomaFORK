/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import java.lang.reflect.Type;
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
/*    */ public class CoercionFailedException
/*    */   extends SerializationException
/*    */ {
/*    */   private static final long serialVersionUID = 5800074754243723221L;
/*    */   
/*    */   public CoercionFailedException(Object inputValue, String typeDescription) {
/* 38 */     super("Failed to coerce input value of type " + inputValue.getClass() + " to " + typeDescription);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CoercionFailedException(Type target, Object inputValue, String typeDescription) {
/* 50 */     super(target, "Failed to coerce input value of type " + inputValue.getClass() + " to " + typeDescription);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\CoercionFailedException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */