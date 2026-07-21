/*    */ package org.spongepowered.configurate.transformation;
/*    */ 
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
/*    */ public enum MoveStrategy
/*    */ {
/* 33 */   MERGE
/*    */   {
/*    */     public <T extends ConfigurationNode> void move(T source, T target) {
/* 36 */       target.mergeFrom((ConfigurationNode)source);
/*    */     }
/*    */   },
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 45 */   OVERWRITE
/*    */   {
/*    */     public <T extends ConfigurationNode> void move(T source, T target) {
/* 48 */       target.from((ConfigurationNode)source);
/*    */     }
/*    */   };
/*    */   
/*    */   public abstract <T extends ConfigurationNode> void move(T paramT1, T paramT2);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\transformation\MoveStrategy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */