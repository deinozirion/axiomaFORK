/*    */ package org.spongepowered.configurate.objectmapping.meta;
/*    */ 
/*    */ import java.lang.reflect.Type;
/*    */ import java.util.ResourceBundle;
/*    */ import org.spongepowered.configurate.CommentedConfigurationNodeIntermediary;
/*    */ import org.spongepowered.configurate.ConfigurationNode;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface Processor<V>
/*    */ {
/*    */   static Factory<Comment, Object> comments() {
/* 73 */     return (data, fieldType) -> ();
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
/*    */   static Factory<Comment, Object> localizedComments(ResourceBundle source) {
/* 97 */     return (data, fieldType) -> {
/*    */         String translated = Localization.key(source, data.value());
/*    */         return ();
/*    */       };
/*    */   }
/*    */   
/*    */   void process(V paramV, ConfigurationNode paramConfigurationNode);
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface Factory<A extends java.lang.annotation.Annotation, T> {
/*    */     Processor<T> make(A param1A, Type param1Type);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\objectmapping\meta\Processor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */