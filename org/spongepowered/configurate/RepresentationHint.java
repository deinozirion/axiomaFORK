/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import com.google.auto.value.AutoValue;
/*     */ import io.leangen.geantyref.TypeToken;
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
/*     */ @AutoValue
/*     */ public abstract class RepresentationHint<V>
/*     */ {
/*     */   public static <V> RepresentationHint<V> of(String identifier, Class<V> valueType) {
/*  49 */     return builder().identifier(identifier).valueType(valueType).build();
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
/*     */   public static <V> RepresentationHint<V> of(String identifier, TypeToken<V> valueType) {
/*  65 */     return builder().identifier(identifier).valueType(valueType).build();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <V> Builder<V> builder() {
/*  76 */     return new AutoValue_RepresentationHint.Builder<>();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract String identifier();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract TypeToken<V> valueType();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract V defaultValue();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract boolean inheritable();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @com.google.auto.value.AutoValue.Builder
/*     */   public static abstract class Builder<V>
/*     */   {
/*     */     Builder() {
/* 124 */       inheritable(true);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public abstract Builder<V> identifier(String param1String);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public final Builder<V> valueType(Class<V> valueType) {
/* 146 */       return valueType(TypeToken.get(valueType));
/*     */     }
/*     */     
/*     */     public abstract Builder<V> valueType(TypeToken<V> param1TypeToken);
/*     */     
/*     */     public abstract Builder<V> defaultValue(V param1V);
/*     */     
/*     */     public abstract Builder<V> inheritable(boolean param1Boolean);
/*     */     
/*     */     public abstract RepresentationHint<V> build();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\RepresentationHint.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */