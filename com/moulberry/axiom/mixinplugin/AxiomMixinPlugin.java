/*    */ package com.moulberry.axiom.mixinplugin;
/*    */ 
/*    */ import com.llamalad7.mixinextras.MixinExtrasBootstrap;
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiοm.utils.Authorization;
/*    */ import com.moulberry.mixinconstraints.MixinConstraints;
/*    */ import com.moulberry.mixinconstraints.mixin.MixinConstraintsBootstrap;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import org.objectweb.asm.tree.ClassNode;
/*    */ import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
/*    */ import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
/*    */ 
/*    */ 
/*    */ public class AxiomMixinPlugin
/*    */   implements IMixinConfigPlugin
/*    */ {
/*    */   private String mixinPackage;
/*    */   
/*    */   public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
/* 21 */     if (this.mixinPackage != null && !mixinClassName.startsWith(this.mixinPackage)) {
/* 22 */       return true;
/*    */     }
/*    */     
/* 25 */     return MixinConstraints.shouldApplyMixin(mixinClassName);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onLoad(String mixinPackage) {
/* 30 */     this.mixinPackage = mixinPackage;
/* 31 */     MixinExtrasBootstrap.init();
/* 32 */     MixinConstraintsBootstrap.init(mixinPackage);
/* 33 */     Axiom.LOGGER.info("Loading Mixin Plugin for " + Authorization.getUserAgent());
/*    */   }
/*    */ 
/*    */   
/*    */   public String getRefMapperConfig() {
/* 38 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public List<String> getMixins() {
/* 48 */     return null;
/*    */   }
/*    */   
/*    */   public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
/*    */   
/*    */   public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixinplugin\AxiomMixinPlugin.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */