/*    */ package org.spongepowered.configurate.transformation;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import org.spongepowered.configurate.ConfigurateException;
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
/*    */ class ChainedConfigurationTransformation
/*    */   implements ConfigurationTransformation
/*    */ {
/*    */   private final ConfigurationTransformation[] transformations;
/*    */   
/*    */   ChainedConfigurationTransformation(ConfigurationTransformation[] transformations) {
/* 33 */     this.transformations = Arrays.<ConfigurationTransformation>copyOf(transformations, transformations.length);
/*    */   }
/*    */ 
/*    */   
/*    */   public void apply(ConfigurationNode node) throws ConfigurateException {
/* 38 */     ConfigurateException thrown = null;
/* 39 */     for (ConfigurationTransformation transformation : this.transformations) {
/*    */       try {
/* 41 */         transformation.apply(node);
/* 42 */       } catch (ConfigurateException ex) {
/* 43 */         if (thrown == null) {
/* 44 */           thrown = ex;
/*    */         } else {
/* 46 */           thrown.addSuppressed((Throwable)ex);
/*    */         } 
/*    */       } 
/*    */     } 
/* 50 */     if (thrown != null)
/* 51 */       throw thrown; 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\transformation\ChainedConfigurationTransformation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */