/*     */ package org.spongepowered.configurate.transformation;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.function.Supplier;
/*     */ import org.spongepowered.configurate.ConfigurateException;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.NodePath;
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
/*     */ final class SingleConfigurationTransformation
/*     */   implements ConfigurationTransformation
/*     */ {
/*     */   private final MoveStrategy strategy;
/*     */   private final Map<NodePath, TransformAction> actions;
/*  46 */   private final ThreadLocal<MutableNodePath> sharedPath = ThreadLocal.withInitial(MutableNodePath::new);
/*     */   
/*     */   SingleConfigurationTransformation(Map<NodePath, TransformAction> actions, MoveStrategy strategy) {
/*  49 */     this.actions = actions;
/*  50 */     this.strategy = strategy;
/*     */   }
/*     */ 
/*     */   
/*     */   public void apply(ConfigurationNode node) throws ConfigurateException {
/*  55 */     ConfigurateException thrown = null;
/*  56 */     for (Map.Entry<NodePath, TransformAction> ent : this.actions.entrySet()) {
/*     */       try {
/*  58 */         applySingleAction(node, ((NodePath)ent.getKey()).array(), 0, node, ent.getValue());
/*  59 */       } catch (ConfigurateException ex) {
/*  60 */         if (thrown == null) {
/*  61 */           thrown = ex; continue;
/*     */         } 
/*  63 */         thrown.addSuppressed((Throwable)ex);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  68 */     if (thrown != null) {
/*  69 */       throw thrown;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void applySingleAction(ConfigurationNode start, Object[] path, int startIdx, ConfigurationNode node, TransformAction action) throws ConfigurateException {
/*  75 */     ConfigurateException thrown = null;
/*  76 */     for (int i = startIdx; i < path.length; i++) {
/*  77 */       if (path[i] == WILDCARD_OBJECT) {
/*  78 */         if (node.isList()) {
/*  79 */           List<? extends ConfigurationNode> children = node.childrenList();
/*  80 */           for (int di = 0; di < children.size(); di++) {
/*  81 */             path[i] = Integer.valueOf(di);
/*     */             try {
/*  83 */               applySingleAction(start, path, i + 1, children.get(di), action);
/*  84 */             } catch (ConfigurateException ex) {
/*  85 */               if (thrown == null) {
/*  86 */                 thrown = ex;
/*     */               } else {
/*  88 */                 thrown.addSuppressed((Throwable)ex);
/*     */               } 
/*     */             } 
/*     */           } 
/*  92 */           path[i] = WILDCARD_OBJECT;
/*  93 */         } else if (node.isMap()) {
/*  94 */           for (Map.Entry<Object, ? extends ConfigurationNode> ent : (Iterable<Map.Entry<Object, ? extends ConfigurationNode>>)node.childrenMap().entrySet()) {
/*  95 */             path[i] = ent.getKey();
/*     */             try {
/*  97 */               applySingleAction(start, path, i + 1, ent.getValue(), action);
/*  98 */             } catch (ConfigurateException ex) {
/*  99 */               if (thrown == null) {
/* 100 */                 thrown = ex; continue;
/*     */               } 
/* 102 */               thrown.addSuppressed((Throwable)ex);
/*     */             } 
/*     */           } 
/*     */           
/* 106 */           path[i] = WILDCARD_OBJECT;
/*     */         } else {
/*     */           return;
/*     */         } 
/*     */         
/*     */         return;
/*     */       } 
/* 113 */       node = node.node(new Object[] { path[i] });
/* 114 */       if (node.virtual()) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 121 */     MutableNodePath nodePath = this.sharedPath.get();
/* 122 */     nodePath.arr = path;
/*     */     
/* 124 */     Object[] transformedPath = action.visitPath(nodePath, node);
/* 125 */     if (transformedPath != null && !Arrays.equals(path, transformedPath)) {
/* 126 */       this.strategy.move(node, start.node(transformedPath));
/* 127 */       node.raw(null);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\transformation\SingleConfigurationTransformation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */