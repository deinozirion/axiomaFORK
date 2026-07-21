/*     */ package org.spongepowered.configurate;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface ConfigurationVisitor<S, T, E extends Exception>
/*     */ {
/*     */   S newState() throws E;
/*     */   
/*     */   void beginVisit(ConfigurationNode paramConfigurationNode, S paramS) throws E;
/*     */   
/*     */   void enterNode(ConfigurationNode paramConfigurationNode, S paramS) throws E;
/*     */   
/*     */   void enterMappingNode(ConfigurationNode paramConfigurationNode, S paramS) throws E;
/*     */   
/*     */   void enterListNode(ConfigurationNode paramConfigurationNode, S paramS) throws E;
/*     */   
/*     */   void enterScalarNode(ConfigurationNode paramConfigurationNode, S paramS) throws E;
/*     */   
/*     */   void exitMappingNode(ConfigurationNode paramConfigurationNode, S paramS) throws E;
/*     */   
/*     */   void exitListNode(ConfigurationNode paramConfigurationNode, S paramS) throws E;
/*     */   
/*     */   T endVisit(S paramS) throws E;
/*     */   
/*     */   public static interface Safe<S, T>
/*     */     extends ConfigurationVisitor<S, T, VisitorSafeNoopException>
/*     */   {
/*     */     S newState();
/*     */     
/*     */     void beginVisit(ConfigurationNode param1ConfigurationNode, S param1S);
/*     */     
/*     */     void enterNode(ConfigurationNode param1ConfigurationNode, S param1S);
/*     */     
/*     */     void enterMappingNode(ConfigurationNode param1ConfigurationNode, S param1S);
/*     */     
/*     */     void enterListNode(ConfigurationNode param1ConfigurationNode, S param1S);
/*     */     
/*     */     void enterScalarNode(ConfigurationNode param1ConfigurationNode, S param1S);
/*     */     
/*     */     void exitMappingNode(ConfigurationNode param1ConfigurationNode, S param1S);
/*     */     
/*     */     void exitListNode(ConfigurationNode param1ConfigurationNode, S param1S);
/*     */     
/*     */     T endVisit(S param1S);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface Stateless<E extends Exception>
/*     */     extends ConfigurationVisitor<Void, Void, E>
/*     */   {
/*     */     default Void newState() {
/* 173 */       return null;
/*     */     }
/*     */ 
/*     */     
/*     */     default void beginVisit(ConfigurationNode node, Void state) throws E {
/* 178 */       beginVisit(node);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default void beginVisit(ConfigurationNode node) throws E {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default void enterNode(ConfigurationNode node, Void state) throws E {
/* 192 */       enterNode(node);
/*     */     }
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
/*     */     default void enterMappingNode(ConfigurationNode node, Void state) throws E {
/* 206 */       enterMappingNode(node);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default void enterMappingNode(ConfigurationNode node) throws E {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default void enterListNode(ConfigurationNode node, Void state) throws E {
/* 221 */       enterListNode(node);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default void enterListNode(ConfigurationNode node) throws E {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default void enterScalarNode(ConfigurationNode node, Void state) throws E {
/* 237 */       enterScalarNode(node);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default void enterScalarNode(ConfigurationNode node) throws E {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default void exitMappingNode(ConfigurationNode node, Void state) throws E {
/* 253 */       exitMappingNode(node);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default void exitMappingNode(ConfigurationNode node) throws E {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default void exitListNode(ConfigurationNode node, Void state) throws E {
/* 268 */       exitListNode(node);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default void exitListNode(ConfigurationNode node) throws E {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default Void endVisit(Void state) throws E {
/* 283 */       endVisit();
/* 284 */       return null;
/*     */     }
/*     */     
/*     */     default void endVisit() throws E {}
/*     */     
/*     */     void enterNode(ConfigurationNode param1ConfigurationNode) throws E;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\ConfigurationVisitor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */