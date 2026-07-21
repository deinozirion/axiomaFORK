/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import com.google.auto.value.AutoValue;
/*     */ import com.google.errorprone.annotations.CheckReturnValue;
/*     */ import java.lang.reflect.Type;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.function.Consumer;
/*     */ import org.spongepowered.configurate.serialize.TypeSerializerCollection;
/*     */ import org.spongepowered.configurate.util.MapFactories;
/*     */ import org.spongepowered.configurate.util.MapFactory;
/*     */ import org.spongepowered.configurate.util.Types;
/*     */ import org.spongepowered.configurate.util.UnmodifiableCollections;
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
/*     */ @CheckReturnValue
/*     */ @AutoValue
/*     */ public abstract class ConfigurationOptions
/*     */ {
/*     */   static class Lazy
/*     */   {
/*  55 */     static final ConfigurationOptions DEFAULTS = new AutoValue_ConfigurationOptions(MapFactories.insertionOrdered(), null, 
/*  56 */         TypeSerializerCollection.defaults(), null, true, true);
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
/*     */   public static ConfigurationOptions defaults() {
/*  73 */     return Lazy.DEFAULTS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract MapFactory mapFactory();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigurationOptions mapFactory(MapFactory mapFactory) {
/*  93 */     Objects.requireNonNull(mapFactory, "mapFactory");
/*  94 */     if (mapFactory() == mapFactory) {
/*  95 */       return this;
/*     */     }
/*  97 */     return new AutoValue_ConfigurationOptions(mapFactory, header(), serializers(), nativeTypes(), 
/*  98 */         shouldCopyDefaults(), implicitInitialization());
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
/*     */   public abstract String header();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigurationOptions header(String header) {
/* 119 */     if (Objects.equals(header(), header)) {
/* 120 */       return this;
/*     */     }
/* 122 */     return new AutoValue_ConfigurationOptions(mapFactory(), header, serializers(), nativeTypes(), 
/* 123 */         shouldCopyDefaults(), implicitInitialization());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract TypeSerializerCollection serializers();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigurationOptions serializers(TypeSerializerCollection serializers) {
/* 143 */     Objects.requireNonNull(serializers, "serializers");
/* 144 */     if (serializers().equals(serializers)) {
/* 145 */       return this;
/*     */     }
/* 147 */     return new AutoValue_ConfigurationOptions(mapFactory(), header(), serializers, nativeTypes(), 
/* 148 */         shouldCopyDefaults(), implicitInitialization());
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
/*     */   public final ConfigurationOptions serializers(Consumer<TypeSerializerCollection.Builder> serializerBuilder) {
/* 163 */     Objects.requireNonNull(serializerBuilder, "serializerBuilder");
/* 164 */     TypeSerializerCollection.Builder builder = serializers().childBuilder();
/* 165 */     serializerBuilder.accept(builder);
/* 166 */     return serializers(builder.build());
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
/*     */   abstract Set<Class<?>> nativeTypes();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigurationOptions nativeTypes(Set<Class<?>> nativeTypes) {
/* 187 */     if (Objects.equals(nativeTypes(), nativeTypes)) {
/* 188 */       return this;
/*     */     }
/* 190 */     return new AutoValue_ConfigurationOptions(mapFactory(), header(), serializers(), 
/* 191 */         (nativeTypes == null) ? null : UnmodifiableCollections.copyOf(nativeTypes), shouldCopyDefaults(), implicitInitialization());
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
/*     */   public final boolean acceptsType(Class<?> type) {
/* 203 */     Objects.requireNonNull(type, "type");
/*     */     
/* 205 */     Set<Class<?>> nativeTypes = nativeTypes();
/*     */     
/* 207 */     if (nativeTypes == null) {
/* 208 */       return true;
/*     */     }
/*     */     
/* 211 */     if (nativeTypes.contains(type)) {
/* 212 */       return true;
/*     */     }
/*     */     
/* 215 */     if (type.isPrimitive() && nativeTypes.contains(Types.box(type))) {
/* 216 */       return true;
/*     */     }
/*     */     
/* 219 */     Type unboxed = Types.unbox(type);
/* 220 */     if (unboxed != type && nativeTypes.contains(unboxed)) {
/* 221 */       return true;
/*     */     }
/*     */     
/* 224 */     for (Class<?> clazz : nativeTypes) {
/* 225 */       if (clazz.isAssignableFrom(type)) {
/* 226 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 230 */     return false;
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
/*     */   public abstract boolean shouldCopyDefaults();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigurationOptions shouldCopyDefaults(boolean shouldCopyDefaults) {
/* 253 */     if (shouldCopyDefaults() == shouldCopyDefaults) {
/* 254 */       return this;
/*     */     }
/*     */     
/* 257 */     return new AutoValue_ConfigurationOptions(mapFactory(), header(), serializers(), nativeTypes(), shouldCopyDefaults, 
/* 258 */         implicitInitialization());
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
/*     */   public abstract boolean implicitInitialization();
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
/*     */   public ConfigurationOptions implicitInitialization(boolean implicitInitialization) {
/* 285 */     if (implicitInitialization() == implicitInitialization) {
/* 286 */       return this;
/*     */     }
/*     */     
/* 289 */     return new AutoValue_ConfigurationOptions(mapFactory(), header(), serializers(), nativeTypes(), 
/* 290 */         shouldCopyDefaults(), implicitInitialization);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\ConfigurationOptions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */