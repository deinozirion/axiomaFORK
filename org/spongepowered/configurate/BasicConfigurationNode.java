/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import org.spongepowered.configurate.util.CheckedConsumer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface BasicConfigurationNode
/*     */   extends ScopedConfigurationNode<BasicConfigurationNode>
/*     */ {
/*     */   static ConfigurationNodeFactory<BasicConfigurationNode> factory() {
/*  37 */     return BasicConfigurationNode::root;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static BasicConfigurationNode root() {
/*  52 */     return root(ConfigurationOptions.defaults());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <E extends Exception> BasicConfigurationNode root(CheckedConsumer<? super BasicConfigurationNode, E> maker) throws E {
/*  70 */     return root().act(maker);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static BasicConfigurationNode root(ConfigurationOptions options) {
/*  84 */     return new BasicConfigurationNodeImpl(null, null, options);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <E extends Exception> BasicConfigurationNode root(ConfigurationOptions options, CheckedConsumer<? super BasicConfigurationNode, E> maker) throws E {
/* 102 */     return root(options).act(maker);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\BasicConfigurationNode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */