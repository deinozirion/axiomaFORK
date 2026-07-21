/*    */ package org.spongepowered.configurate;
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
/*    */ class BasicConfigurationNodeImpl
/*    */   extends AbstractConfigurationNode<BasicConfigurationNode, BasicConfigurationNodeImpl>
/*    */   implements BasicConfigurationNode
/*    */ {
/*    */   protected BasicConfigurationNodeImpl(Object key, BasicConfigurationNodeImpl parent, ConfigurationOptions options) {
/* 26 */     super(key, parent, options);
/*    */   }
/*    */   
/*    */   protected BasicConfigurationNodeImpl(BasicConfigurationNodeImpl parent, BasicConfigurationNodeImpl copyOf) {
/* 30 */     super(parent, copyOf);
/*    */   }
/*    */ 
/*    */   
/*    */   protected BasicConfigurationNodeImpl copy(BasicConfigurationNodeImpl parent) {
/* 35 */     return new BasicConfigurationNodeImpl(parent, this);
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicConfigurationNodeImpl self() {
/* 40 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BasicConfigurationNodeImpl implSelf() {
/* 45 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BasicConfigurationNodeImpl createNode(Object path) {
/* 50 */     return new BasicConfigurationNodeImpl(path, this, options());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\BasicConfigurationNodeImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */