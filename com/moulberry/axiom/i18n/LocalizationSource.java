/*    */ package com.moulberry.axiom.i18n;
/*    */ 
/*    */ import com.moulberry.axiom.utils.ResourcePackUtils;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_3262;
/*    */ import net.minecraft.class_3285;
/*    */ import net.minecraft.class_3288;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LocalizationSource
/*    */   implements class_3285
/*    */ {
/* 19 */   public static LocalizationSource INSTANCE = new LocalizationSource();
/*    */   
/*    */   private boolean attemptedLoadImmediate = false;
/* 22 */   private class_3262 packResources = null;
/*    */   
/*    */   public void setResources(class_3262 packResources) {
/* 25 */     this.packResources = packResources;
/*    */   }
/*    */ 
/*    */   
/*    */   public void method_14453(Consumer<class_3288> consumer) {
/* 30 */     if (this.packResources != null) {
/* 31 */       class_3288 pack = ResourcePackUtils.createBuiltIn("axiom_translations", (class_2561)class_2561.method_43470("Axiom Translations"), this.packResources);
/* 32 */       consumer.accept(pack);
/* 33 */     } else if (!this.attemptedLoadImmediate) {
/* 34 */       this.attemptedLoadImmediate = true;
/* 35 */       LocalizationLoader.applyCachedTranslations();
/* 36 */       if (this.packResources != null) {
/* 37 */         class_3288 pack = ResourcePackUtils.createBuiltIn("axiom_translations", (class_2561)class_2561.method_43470("Axiom Translations"), this.packResources);
/* 38 */         consumer.accept(pack);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\i18n\LocalizationSource.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */