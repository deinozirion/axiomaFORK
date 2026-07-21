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
/*    */ 
/*    */ 
/*    */ 
/*    */ class CommentedConfigurationNodeImpl
/*    */   extends AbstractCommentedConfigurationNode<CommentedConfigurationNode, CommentedConfigurationNodeImpl>
/*    */   implements CommentedConfigurationNode
/*    */ {
/*    */   protected CommentedConfigurationNodeImpl(Object path, CommentedConfigurationNodeImpl parent, ConfigurationOptions options) {
/* 29 */     super(path, parent, options);
/*    */   }
/*    */ 
/*    */   
/*    */   protected CommentedConfigurationNodeImpl(CommentedConfigurationNodeImpl parent, CommentedConfigurationNodeImpl copyOf) {
/* 34 */     super(parent, copyOf);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected CommentedConfigurationNodeImpl createNode(Object path) {
/* 41 */     return new CommentedConfigurationNodeImpl(path, this, options());
/*    */   }
/*    */ 
/*    */   
/*    */   protected CommentedConfigurationNodeImpl copy(CommentedConfigurationNodeImpl parent) {
/* 46 */     CommentedConfigurationNodeImpl copy = new CommentedConfigurationNodeImpl(parent, this);
/* 47 */     COMMENT_UPDATER.set(copy, this.comment);
/* 48 */     return copy;
/*    */   }
/*    */ 
/*    */   
/*    */   public CommentedConfigurationNodeImpl self() {
/* 53 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   protected CommentedConfigurationNodeImpl implSelf() {
/* 58 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 63 */     return "CommentedConfigurationNodeImpl{super=" + super
/* 64 */       .toString() + ", comment=" + this.comment + '}';
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\CommentedConfigurationNodeImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */