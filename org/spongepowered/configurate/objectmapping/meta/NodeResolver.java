/*     */ package org.spongepowered.configurate.objectmapping.meta;
/*     */ 
/*     */ import java.lang.annotation.Annotation;
/*     */ import java.lang.reflect.AnnotatedElement;
/*     */ import org.spongepowered.configurate.BasicConfigurationNode;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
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
/*     */ public interface NodeResolver
/*     */ {
/*     */   public static final NodeResolver SKIP_FIELD = parent -> null;
/*     */   
/*     */   static Factory nodeKey() {
/*  83 */     return (name, element) -> element.isAnnotationPresent((Class)NodeKey.class) ? (()) : null;
/*     */   }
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
/*     */   static Factory keyFromSetting() {
/*  98 */     return (name, element) -> {
/*     */         if (element.isAnnotationPresent((Class)Setting.class)) {
/*     */           String key = ((Setting)element.<Setting>getAnnotation(Setting.class)).value();
/*     */           if (!key.isEmpty()) {
/*     */             return ();
/*     */           }
/*     */         } 
/*     */         return null;
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Factory onlyWithAnnotation(Class<? extends Annotation> annotation) {
/* 117 */     return (name, element) -> !element.isAnnotationPresent(annotation) ? SKIP_FIELD : null;
/*     */   }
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
/*     */   static Factory onlyWithSetting() {
/* 132 */     return onlyWithAnnotation((Class)Setting.class);
/*     */   }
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
/*     */   static Factory nodeFromParent() {
/* 145 */     return (name, element) -> {
/*     */         Setting setting = element.<Setting>getAnnotation(Setting.class);
/* 147 */         return (setting != null && setting.nodeFromParent()) ? (()) : null;
/*     */       };
/*     */   }
/*     */   
/*     */   ConfigurationNode resolve(ConfigurationNode paramConfigurationNode);
/*     */   
/*     */   public static interface Factory {
/*     */     NodeResolver make(String param1String, AnnotatedElement param1AnnotatedElement);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\objectmapping\meta\NodeResolver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */