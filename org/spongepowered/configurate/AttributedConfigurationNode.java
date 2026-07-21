/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import java.util.Map;
/*     */ import org.spongepowered.configurate.util.CheckedConsumer;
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
/*     */ public interface AttributedConfigurationNode
/*     */   extends CommentedConfigurationNodeIntermediary<AttributedConfigurationNode>
/*     */ {
/*     */   public static final String TAG_ROOT = "root";
/*     */   
/*     */   static ConfigurationNodeFactory<AttributedConfigurationNode> factory() {
/*  46 */     return options -> root("root", options);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static AttributedConfigurationNode root() {
/*  56 */     return root("root", ConfigurationOptions.defaults());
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
/*     */   
/*     */   static <E extends Exception> AttributedConfigurationNode root(CheckedConsumer<? super AttributedConfigurationNode, E> action) throws E {
/*  72 */     return root().act(action);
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
/*     */   static AttributedConfigurationNode root(String tagName) {
/*  86 */     return root(tagName, ConfigurationOptions.defaults());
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <E extends Exception> AttributedConfigurationNode root(String tagName, CheckedConsumer<? super AttributedConfigurationNode, E> action) throws E {
/* 106 */     return root(tagName).act(action);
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
/*     */   static AttributedConfigurationNode root(String tagName, ConfigurationOptions options) {
/* 121 */     return new AttributedConfigurationNodeImpl(tagName, null, null, options);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <E extends Exception> AttributedConfigurationNode root(String tagName, ConfigurationOptions options, CheckedConsumer<? super AttributedConfigurationNode, E> action) throws E {
/* 141 */     return root(tagName, options).act(action);
/*     */   }
/*     */   
/*     */   String tagName();
/*     */   
/*     */   AttributedConfigurationNode tagName(String paramString);
/*     */   
/*     */   AttributedConfigurationNode addAttribute(String paramString1, String paramString2);
/*     */   
/*     */   AttributedConfigurationNode removeAttribute(String paramString);
/*     */   
/*     */   AttributedConfigurationNode attributes(Map<String, String> paramMap);
/*     */   
/*     */   Map<String, String> attributes();
/*     */   
/*     */   boolean hasAttributes();
/*     */   
/*     */   String attribute(String paramString);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\AttributedConfigurationNode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */