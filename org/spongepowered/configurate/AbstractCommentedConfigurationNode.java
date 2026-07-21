/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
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
/*     */ abstract class AbstractCommentedConfigurationNode<N extends CommentedConfigurationNodeIntermediary<N>, A extends AbstractCommentedConfigurationNode<N, A>>
/*     */   extends AbstractConfigurationNode<N, A>
/*     */   implements CommentedConfigurationNodeIntermediary<N>
/*     */ {
/*  30 */   protected static final AtomicReferenceFieldUpdater<AbstractCommentedConfigurationNode, String> COMMENT_UPDATER = AtomicReferenceFieldUpdater.newUpdater(AbstractCommentedConfigurationNode.class, String.class, "comment");
/*     */   
/*     */   protected volatile String comment;
/*     */   
/*     */   protected AbstractCommentedConfigurationNode(A parent, A copyOf) {
/*  35 */     super(parent, copyOf);
/*     */   }
/*     */   
/*     */   protected AbstractCommentedConfigurationNode(Object key, A parent, ConfigurationOptions options) {
/*  39 */     super(key, parent, options);
/*     */   }
/*     */ 
/*     */   
/*     */   public String comment() {
/*  44 */     return this.comment;
/*     */   }
/*     */ 
/*     */   
/*     */   public N comment(String comment) {
/*  49 */     if (!Objects.equals(COMMENT_UPDATER.getAndSet(this, comment), comment)) {
/*  50 */       attachIfNecessary();
/*     */     }
/*  52 */     return self();
/*     */   }
/*     */ 
/*     */   
/*     */   public N commentIfAbsent(String comment) {
/*  57 */     if (COMMENT_UPDATER.compareAndSet(this, null, comment)) {
/*  58 */       attachIfNecessary();
/*     */     }
/*  60 */     return self();
/*     */   }
/*     */ 
/*     */   
/*     */   public N from(ConfigurationNode that) {
/*  65 */     if (that instanceof CommentedConfigurationNodeIntermediary) {
/*  66 */       String otherComment = ((CommentedConfigurationNodeIntermediary)that).comment();
/*  67 */       if (otherComment != null) {
/*  68 */         comment(otherComment);
/*     */       }
/*     */     } 
/*  71 */     return super.from(that);
/*     */   }
/*     */ 
/*     */   
/*     */   public N mergeFrom(ConfigurationNode other) {
/*  76 */     if (other instanceof CommentedConfigurationNodeIntermediary) {
/*  77 */       String otherComment = ((CommentedConfigurationNodeIntermediary)other).comment();
/*  78 */       if (otherComment != null) {
/*  79 */         commentIfAbsent(otherComment);
/*     */       }
/*     */     } 
/*  82 */     return super.mergeFrom(other);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/*  87 */     if (this == o) {
/*  88 */       return true;
/*     */     }
/*     */     
/*  91 */     if (!(o instanceof AbstractCommentedConfigurationNode)) {
/*  92 */       return false;
/*     */     }
/*     */     
/*  95 */     if (!super.equals(o)) {
/*  96 */       return false;
/*     */     }
/*     */     
/*  99 */     AbstractCommentedConfigurationNode<?, ?> that = (AbstractCommentedConfigurationNode<?, ?>)o;
/* 100 */     return Objects.equals(this.comment, that.comment);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 105 */     int result = super.hashCode();
/* 106 */     result = 31 * result + Objects.hashCode(this.comment);
/* 107 */     return result;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\AbstractCommentedConfigurationNode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */