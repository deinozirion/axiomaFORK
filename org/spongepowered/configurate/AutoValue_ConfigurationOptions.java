/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import java.util.Set;
/*     */ import org.spongepowered.configurate.serialize.TypeSerializerCollection;
/*     */ import org.spongepowered.configurate.util.MapFactory;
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
/*     */ final class AutoValue_ConfigurationOptions
/*     */   extends ConfigurationOptions
/*     */ {
/*     */   private final MapFactory mapFactory;
/*     */   private final String header;
/*     */   private final TypeSerializerCollection serializers;
/*     */   private final Set<Class<?>> nativeTypes;
/*     */   private final boolean shouldCopyDefaults;
/*     */   private final boolean implicitInitialization;
/*     */   
/*     */   AutoValue_ConfigurationOptions(MapFactory mapFactory, String header, TypeSerializerCollection serializers, Set<Class<?>> nativeTypes, boolean shouldCopyDefaults, boolean implicitInitialization) {
/*  31 */     if (mapFactory == null) {
/*  32 */       throw new NullPointerException("Null mapFactory");
/*     */     }
/*  34 */     this.mapFactory = mapFactory;
/*  35 */     this.header = header;
/*  36 */     if (serializers == null) {
/*  37 */       throw new NullPointerException("Null serializers");
/*     */     }
/*  39 */     this.serializers = serializers;
/*  40 */     this.nativeTypes = nativeTypes;
/*  41 */     this.shouldCopyDefaults = shouldCopyDefaults;
/*  42 */     this.implicitInitialization = implicitInitialization;
/*     */   }
/*     */ 
/*     */   
/*     */   public MapFactory mapFactory() {
/*  47 */     return this.mapFactory;
/*     */   }
/*     */ 
/*     */   
/*     */   public String header() {
/*  52 */     return this.header;
/*     */   }
/*     */ 
/*     */   
/*     */   public TypeSerializerCollection serializers() {
/*  57 */     return this.serializers;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   Set<Class<?>> nativeTypes() {
/*  63 */     return this.nativeTypes;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldCopyDefaults() {
/*  68 */     return this.shouldCopyDefaults;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean implicitInitialization() {
/*  73 */     return this.implicitInitialization;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  78 */     return "ConfigurationOptions{mapFactory=" + this.mapFactory + ", header=" + this.header + ", serializers=" + this.serializers + ", nativeTypes=" + this.nativeTypes + ", shouldCopyDefaults=" + this.shouldCopyDefaults + ", implicitInitialization=" + this.implicitInitialization + "}";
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
/*     */   public boolean equals(Object o) {
/*  90 */     if (o == this) {
/*  91 */       return true;
/*     */     }
/*  93 */     if (o instanceof ConfigurationOptions) {
/*  94 */       ConfigurationOptions that = (ConfigurationOptions)o;
/*  95 */       return (this.mapFactory.equals(that.mapFactory()) && ((this.header == null) ? (that
/*  96 */         .header() == null) : this.header.equals(that.header())) && this.serializers
/*  97 */         .equals(that.serializers()) && ((this.nativeTypes == null) ? (that
/*  98 */         .nativeTypes() == null) : this.nativeTypes.equals(that.nativeTypes())) && this.shouldCopyDefaults == that
/*  99 */         .shouldCopyDefaults() && this.implicitInitialization == that
/* 100 */         .implicitInitialization());
/*     */     } 
/* 102 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 107 */     int h$ = 1;
/* 108 */     h$ *= 1000003;
/* 109 */     h$ ^= this.mapFactory.hashCode();
/* 110 */     h$ *= 1000003;
/* 111 */     h$ ^= (this.header == null) ? 0 : this.header.hashCode();
/* 112 */     h$ *= 1000003;
/* 113 */     h$ ^= this.serializers.hashCode();
/* 114 */     h$ *= 1000003;
/* 115 */     h$ ^= (this.nativeTypes == null) ? 0 : this.nativeTypes.hashCode();
/* 116 */     h$ *= 1000003;
/* 117 */     h$ ^= this.shouldCopyDefaults ? 1231 : 1237;
/* 118 */     h$ *= 1000003;
/* 119 */     h$ ^= this.implicitInitialization ? 1231 : 1237;
/* 120 */     return h$;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\AutoValue_ConfigurationOptions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */