/*     */ package org.spongepowered.configurate.objectmapping.meta;
/*     */ 
/*     */ import java.lang.annotation.Annotation;
/*     */ import java.lang.reflect.Type;
/*     */ import java.text.MessageFormat;
/*     */ import java.util.Locale;
/*     */ import java.util.ResourceBundle;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import org.spongepowered.configurate.serialize.SerializationException;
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
/*     */ public interface Constraint<V>
/*     */ {
/*     */   static <T extends Annotation> Factory<T, Object> required() {
/*  76 */     return (data, type) -> ();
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
/*     */   static Factory<Matches, String> pattern() {
/*  92 */     return (data, type) -> {
/*     */         Pattern test = Pattern.compile(data.value(), data.flags());
/*     */         MessageFormat format = new MessageFormat(data.failureMessage(), Locale.getDefault());
/*     */         return ();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Factory<Matches, String> localizedPattern(ResourceBundle bundle) {
/* 117 */     return (data, type) -> {
/*     */         Pattern test = Pattern.compile(data.value(), data.flags());
/*     */         MessageFormat format = new MessageFormat(Localization.key(bundle, data.failureMessage()), bundle.getLocale());
/*     */         return ();
/*     */       };
/*     */   }
/*     */   
/*     */   void validate(V paramV) throws SerializationException;
/*     */   
/*     */   public static interface Factory<A extends Annotation, V> {
/*     */     Constraint<V> make(A param1A, Type param1Type);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\objectmapping\meta\Constraint.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */