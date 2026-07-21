/*    */ package com.moulberry.axiom.configuration.legacy;
/*    */ 
/*    */ import com.moulberry.axiom.configuration.AxiomConfig;
/*    */ import org.spongepowered.configurate.CommentedConfigurationNode;
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class LegacyAbstractConfigurationCategory
/*    */ {
/*    */   protected final CommentedConfigurationNode node;
/*    */   
/*    */   public LegacyAbstractConfigurationCategory(CommentedConfigurationNode node) {
/* 13 */     this.node = node;
/*    */   }
/*    */   
/*    */   public <T> boolean has(Class<T> clazz, String key) {
/* 17 */     CommentedConfigurationNode node = (CommentedConfigurationNode)this.node.node(new Object[] { key });
/* 18 */     Object raw = node.raw();
/* 19 */     return (!node.virtual() && clazz.isInstance(raw));
/*    */   }
/*    */   
/*    */   public <T> T load(Class<T> clazz, String key, T defaultValue) {
/* 23 */     CommentedConfigurationNode node = (CommentedConfigurationNode)this.node.node(new Object[] { key });
/* 24 */     Object raw = node.raw();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 30 */     if (node.virtual() || !clazz.isInstance(raw)) {
/* 31 */       if (defaultValue != null) node.raw(defaultValue); 
/* 32 */       return defaultValue;
/*    */     } 
/* 34 */     return clazz.cast(raw);
/*    */   }
/*    */   
/*    */   public abstract void applyToNewConfiguration(AxiomConfig paramAxiomConfig);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\configuration\legacy\LegacyAbstractConfigurationCategory.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */