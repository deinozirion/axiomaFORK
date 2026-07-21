/*     */ package org.spongepowered.configurate;
/*     */ 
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
/*     */ final class AutoValue_RepresentationHint<V>
/*     */   extends RepresentationHint<V>
/*     */ {
/*     */   private final String identifier;
/*     */   private final TypeToken<V> valueType;
/*     */   private final V defaultValue;
/*     */   private final boolean inheritable;
/*     */   
/*     */   private AutoValue_RepresentationHint(String identifier, TypeToken<V> valueType, V defaultValue, boolean inheritable) {
/*  23 */     this.identifier = identifier;
/*  24 */     this.valueType = valueType;
/*  25 */     this.defaultValue = defaultValue;
/*  26 */     this.inheritable = inheritable;
/*     */   }
/*     */ 
/*     */   
/*     */   public String identifier() {
/*  31 */     return this.identifier;
/*     */   }
/*     */ 
/*     */   
/*     */   public TypeToken<V> valueType() {
/*  36 */     return this.valueType;
/*     */   }
/*     */ 
/*     */   
/*     */   public V defaultValue() {
/*  41 */     return this.defaultValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean inheritable() {
/*  46 */     return this.inheritable;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  51 */     return "RepresentationHint{identifier=" + this.identifier + ", valueType=" + this.valueType + ", defaultValue=" + this.defaultValue + ", inheritable=" + this.inheritable + "}";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/*  61 */     if (o == this) {
/*  62 */       return true;
/*     */     }
/*  64 */     if (o instanceof RepresentationHint) {
/*  65 */       RepresentationHint<?> that = (RepresentationHint)o;
/*  66 */       return (this.identifier.equals(that.identifier()) && this.valueType
/*  67 */         .equals(that.valueType()) && ((this.defaultValue == null) ? (that
/*  68 */         .defaultValue() == null) : this.defaultValue.equals(that.defaultValue())) && this.inheritable == that
/*  69 */         .inheritable());
/*     */     } 
/*  71 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  76 */     int h$ = 1;
/*  77 */     h$ *= 1000003;
/*  78 */     h$ ^= this.identifier.hashCode();
/*  79 */     h$ *= 1000003;
/*  80 */     h$ ^= this.valueType.hashCode();
/*  81 */     h$ *= 1000003;
/*  82 */     h$ ^= (this.defaultValue == null) ? 0 : this.defaultValue.hashCode();
/*  83 */     h$ *= 1000003;
/*  84 */     h$ ^= this.inheritable ? 1231 : 1237;
/*  85 */     return h$;
/*     */   }
/*     */   
/*     */   static final class Builder<V>
/*     */     extends RepresentationHint.Builder<V>
/*     */   {
/*     */     private String identifier;
/*     */     private TypeToken<V> valueType;
/*     */     private V defaultValue;
/*     */     private Boolean inheritable;
/*     */     
/*     */     public RepresentationHint.Builder<V> identifier(String identifier) {
/*  97 */       if (identifier == null) {
/*  98 */         throw new NullPointerException("Null identifier");
/*     */       }
/* 100 */       this.identifier = identifier;
/* 101 */       return this;
/*     */     }
/*     */     
/*     */     public RepresentationHint.Builder<V> valueType(TypeToken<V> valueType) {
/* 105 */       if (valueType == null) {
/* 106 */         throw new NullPointerException("Null valueType");
/*     */       }
/* 108 */       this.valueType = valueType;
/* 109 */       return this;
/*     */     }
/*     */     
/*     */     public RepresentationHint.Builder<V> defaultValue(V defaultValue) {
/* 113 */       this.defaultValue = defaultValue;
/* 114 */       return this;
/*     */     }
/*     */     
/*     */     public RepresentationHint.Builder<V> inheritable(boolean inheritable) {
/* 118 */       this.inheritable = Boolean.valueOf(inheritable);
/* 119 */       return this;
/*     */     }
/*     */     
/*     */     public RepresentationHint<V> build() {
/* 123 */       String missing = "";
/* 124 */       if (this.identifier == null) {
/* 125 */         missing = missing + " identifier";
/*     */       }
/* 127 */       if (this.valueType == null) {
/* 128 */         missing = missing + " valueType";
/*     */       }
/* 130 */       if (this.inheritable == null) {
/* 131 */         missing = missing + " inheritable";
/*     */       }
/* 133 */       if (!missing.isEmpty()) {
/* 134 */         throw new IllegalStateException("Missing required properties:" + missing);
/*     */       }
/* 136 */       return new AutoValue_RepresentationHint<>(this.identifier, this.valueType, this.defaultValue, this.inheritable
/*     */ 
/*     */ 
/*     */           
/* 140 */           .booleanValue());
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\AutoValue_RepresentationHint.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */