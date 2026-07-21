/*     */ package org.spongepowered.configurate.transformation;
/*     */ 
/*     */ import io.leangen.geantyref.TypeToken;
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
/*     */ @FunctionalInterface
/*     */ public interface TransformAction
/*     */ {
/*     */   static TransformAction remove() {
/*  43 */     return (path, value) -> {
/*     */         value.raw(null);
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
/*     */ 
/*     */   
/*     */   static TransformAction rename(Object newKey) {
/*  59 */     return (path, value) -> {
/*     */         Object[] arr = path.array();
/*     */         if (arr.length == 0) {
/*     */           throw new ConfigurateException(value, "The root node cannot be renamed!");
/*     */         }
/*     */         arr[arr.length - 1] = newKey;
/*     */         return arr;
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
/*     */ 
/*     */ 
/*     */   
/*     */   static <V> TransformAction set(TypeToken<V> type, V value) {
/*  80 */     return (path, node) -> {
/*     */         node.set(type, value);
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
/*     */ 
/*     */ 
/*     */   
/*     */   static <V> TransformAction set(TypeToken<V> type, Supplier<V> valueSupplier) {
/*  97 */     return (path, value) -> {
/*     */         value.set(type, valueSupplier.get());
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
/*     */ 
/*     */ 
/*     */   
/*     */   static <V> TransformAction set(Class<V> type, Supplier<V> valueSupplier) {
/* 114 */     return (path, value) -> {
/*     */         value.set(type, valueSupplier.get());
/*     */         return null;
/*     */       };
/*     */   }
/*     */   
/*     */   Object[] visitPath(NodePath paramNodePath, ConfigurationNode paramConfigurationNode) throws ConfigurateException;
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\transformation\TransformAction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */