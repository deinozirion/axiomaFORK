/*    */ package org.spongepowered.configurate.transformation;
/*    */ 
/*    */ import java.util.Map;
/*    */ import java.util.NavigableMap;
/*    */ import org.spongepowered.configurate.ConfigurateException;
/*    */ import org.spongepowered.configurate.ConfigurationNode;
/*    */ import org.spongepowered.configurate.NodePath;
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
/*    */ class VersionedTransformation
/*    */   implements ConfigurationTransformation.Versioned
/*    */ {
/*    */   private final NodePath versionPath;
/*    */   private final NavigableMap<Integer, ConfigurationTransformation> versionTransformations;
/*    */   
/*    */   VersionedTransformation(NodePath versionPath, NavigableMap<Integer, ConfigurationTransformation> versionTransformations) {
/* 37 */     this.versionPath = versionPath;
/* 38 */     this.versionTransformations = versionTransformations;
/*    */   }
/*    */ 
/*    */   
/*    */   public void apply(ConfigurationNode node) throws ConfigurateException {
/* 43 */     ConfigurateException thrown = null;
/* 44 */     ConfigurationNode versionNode = node.node((Iterable)this.versionPath);
/* 45 */     int currentVersion = versionNode.getInt(-1);
/* 46 */     for (Map.Entry<Integer, ConfigurationTransformation> entry : this.versionTransformations.entrySet()) {
/* 47 */       if (((Integer)entry.getKey()).intValue() <= currentVersion) {
/*    */         continue;
/*    */       }
/*    */       try {
/* 51 */         ((ConfigurationTransformation)entry.getValue()).apply(node);
/* 52 */       } catch (ConfigurateException ex) {
/* 53 */         if (thrown == null) {
/* 54 */           thrown = ex;
/*    */         } else {
/* 56 */           thrown.addSuppressed((Throwable)ex);
/*    */         } 
/*    */       } 
/* 59 */       currentVersion = ((Integer)entry.getKey()).intValue();
/*    */     } 
/*    */     
/* 62 */     if (thrown != null) {
/* 63 */       throw thrown;
/*    */     }
/*    */     
/* 66 */     versionNode.set(Integer.valueOf(currentVersion));
/*    */   }
/*    */ 
/*    */   
/*    */   public NodePath versionKey() {
/* 71 */     return this.versionPath;
/*    */   }
/*    */ 
/*    */   
/*    */   public int latestVersion() {
/* 76 */     return ((Integer)this.versionTransformations.lastKey()).intValue();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\transformation\VersionedTransformation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */