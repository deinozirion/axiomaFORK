/*    */ package org.spongepowered.configurate.serialize;
/*    */ 
/*    */ import java.lang.reflect.Type;
/*    */ import org.spongepowered.configurate.BasicConfigurationNode;
/*    */ import org.spongepowered.configurate.ConfigurationNode;
/*    */ import org.spongepowered.configurate.ConfigurationOptions;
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
/*    */ class ConfigurationNodeSerializer
/*    */   implements TypeSerializer<ConfigurationNode>
/*    */ {
/* 35 */   static final Class<ConfigurationNode> TYPE = ConfigurationNode.class;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ConfigurationNode deserialize(Type type, ConfigurationNode node) {
/* 42 */     return node.copy();
/*    */   }
/*    */ 
/*    */   
/*    */   public void serialize(Type type, ConfigurationNode obj, ConfigurationNode node) throws SerializationException {
/* 47 */     node.set(obj);
/*    */   }
/*    */ 
/*    */   
/*    */   public ConfigurationNode emptyValue(Type specificType, ConfigurationOptions options) {
/* 52 */     return (ConfigurationNode)BasicConfigurationNode.root(options);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\ConfigurationNodeSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */