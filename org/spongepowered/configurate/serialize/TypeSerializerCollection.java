/*     */ package org.spongepowered.configurate.serialize;
/*     */ 
/*     */ import io.leangen.geantyref.GenericTypeReflector;
/*     */ import io.leangen.geantyref.TypeToken;
/*     */ import java.io.File;
/*     */ import java.lang.reflect.Type;
/*     */ import java.lang.reflect.WildcardType;
/*     */ import java.net.URI;
/*     */ import java.net.URL;
/*     */ import java.nio.file.Path;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.UUID;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.regex.Pattern;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.objectmapping.ConfigSerializable;
/*     */ import org.spongepowered.configurate.objectmapping.ObjectMapper;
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
/*     */ public final class TypeSerializerCollection
/*     */ {
/*  50 */   private static final TypeSerializerCollection DEFAULTS = builder()
/*  51 */     .<String>registerExact(Scalars.STRING)
/*  52 */     .<Boolean>registerExact(Scalars.BOOLEAN)
/*  53 */     .<Map<?, ?>>register(MapSerializer.TYPE, new MapSerializer())
/*  54 */     .<List<?>>register(ListSerializer.TYPE, new ListSerializer())
/*  55 */     .<Byte>registerExact(Scalars.BYTE)
/*  56 */     .<Short>registerExact(Scalars.SHORT)
/*  57 */     .<Integer>registerExact(Scalars.INTEGER)
/*  58 */     .<Long>registerExact(Scalars.LONG)
/*  59 */     .<Float>registerExact(Scalars.FLOAT)
/*  60 */     .<Double>registerExact(Scalars.DOUBLE)
/*  61 */     .registerAnnotatedObjects(ObjectMapper.factory())
/*  62 */     .<Enum<?>>register(Scalars.ENUM)
/*  63 */     .<Character>registerExact(Scalars.CHAR)
/*  64 */     .<URI>registerExact(Scalars.URI)
/*  65 */     .<URL>registerExact(Scalars.URL)
/*  66 */     .<UUID>registerExact(Scalars.UUID)
/*  67 */     .<Pattern>registerExact(Scalars.PATTERN)
/*  68 */     .register(ArraySerializer.Objects::accepts, new ArraySerializer.Objects())
/*  69 */     .<boolean[]>registerExact((Class)ArraySerializer.Booleans.TYPE, new ArraySerializer.Booleans())
/*  70 */     .<byte[]>registerExact((Class)ArraySerializer.Bytes.TYPE, new ArraySerializer.Bytes())
/*  71 */     .<char[]>registerExact((Class)ArraySerializer.Chars.TYPE, new ArraySerializer.Chars())
/*  72 */     .<short[]>registerExact((Class)ArraySerializer.Shorts.TYPE, new ArraySerializer.Shorts())
/*  73 */     .<int[]>registerExact((Class)ArraySerializer.Ints.TYPE, new ArraySerializer.Ints())
/*  74 */     .<long[]>registerExact((Class)ArraySerializer.Longs.TYPE, new ArraySerializer.Longs())
/*  75 */     .<float[]>registerExact((Class)ArraySerializer.Floats.TYPE, new ArraySerializer.Floats())
/*  76 */     .<double[]>registerExact((Class)ArraySerializer.Doubles.TYPE, new ArraySerializer.Doubles())
/*  77 */     .register(SetSerializer::accepts, new SetSerializer())
/*  78 */     .<ConfigurationNode>register(ConfigurationNodeSerializer.TYPE, new ConfigurationNodeSerializer())
/*  79 */     .<Path>register(PathSerializer.TYPE, PathSerializer.INSTANCE)
/*  80 */     .<File>registerExact(FileSerializer.TYPE, FileSerializer.INSTANCE)
/*  81 */     .build();
/*     */   
/*     */   private final TypeSerializerCollection parent;
/*     */   
/*     */   final List<RegisteredSerializer> serializers;
/*  86 */   private final Map<Type, TypeSerializer<?>> typeMatches = new ConcurrentHashMap<>();
/*     */   
/*     */   private TypeSerializerCollection(TypeSerializerCollection parent, List<RegisteredSerializer> serializers) {
/*  89 */     this.parent = parent;
/*  90 */     this.serializers = UnmodifiableCollections.copyOf(serializers);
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
/*     */   public <T> TypeSerializer<T> get(TypeToken<T> token) {
/* 108 */     Objects.requireNonNull(token, "type");
/* 109 */     return (TypeSerializer)get0(token.getType());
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
/*     */   public <T> TypeSerializer<T> get(Class<T> token) {
/* 129 */     Objects.requireNonNull(token, "type");
/* 130 */     Types.requireCompleteParameters(token);
/*     */     
/* 132 */     return (TypeSerializer)get(token);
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
/*     */   public TypeSerializer<?> get(Type type) {
/* 147 */     return get0(GenericTypeReflector.box(type));
/*     */   }
/*     */   
/*     */   private TypeSerializer<?> get0(Type canonical) {
/* 151 */     TypeSerializer<?> serial = this.typeMatches.computeIfAbsent(canonical, param -> {
/*     */           for (RegisteredSerializer ent : this.serializers) {
/*     */             if (ent.predicate.test(param)) {
/*     */               return ent.serializer;
/*     */             }
/*     */           } 
/*     */           
/*     */           return NoOp.INSTANCE;
/*     */         });
/* 160 */     if (serial == NoOp.INSTANCE) {
/* 161 */       serial = null;
/*     */     }
/*     */     
/* 164 */     if (serial == null && this.parent != null) {
/* 165 */       serial = this.parent.get0(canonical);
/*     */     }
/* 167 */     return serial;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Builder childBuilder() {
/* 178 */     return new Builder(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 183 */     return "TypeSerializerCollection{parent=" + this.parent + ", serializers=" + this.serializers + '}';
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 190 */     if (this == other) {
/* 191 */       return true;
/*     */     }
/* 193 */     if (!(other instanceof TypeSerializerCollection)) {
/* 194 */       return false;
/*     */     }
/* 196 */     TypeSerializerCollection that = (TypeSerializerCollection)other;
/* 197 */     return (Objects.equals(this.parent, that.parent) && this.serializers
/* 198 */       .equals(that.serializers));
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 203 */     return Objects.hash(new Object[] { this.parent, this.serializers });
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
/*     */   public static Builder builder() {
/* 218 */     return new Builder(null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static TypeSerializerCollection defaults() {
/* 229 */     return DEFAULTS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */   {
/*     */     private final TypeSerializerCollection parent;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 243 */     private final List<TypeSerializerCollection.RegisteredSerializer> serializers = new ArrayList<>();
/*     */     
/*     */     Builder(TypeSerializerCollection parent) {
/* 246 */       this.parent = parent;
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public <T> Builder register(TypeToken<T> type, TypeSerializer<? super T> serializer) {
/* 262 */       return register0(type.getType(), serializer);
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public <T> Builder register(Class<T> type, TypeSerializer<? super T> serializer) {
/* 278 */       return register0(type, serializer);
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
/*     */     
/*     */     public <T> Builder register(Predicate<Type> test, TypeSerializer<? super T> serializer) {
/* 291 */       Objects.requireNonNull(test, "test");
/* 292 */       Objects.requireNonNull(serializer, "serializer");
/* 293 */       this.serializers.add(new TypeSerializerCollection.RegisteredSerializer(test, serializer));
/* 294 */       return this;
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
/*     */ 
/*     */ 
/*     */     
/*     */     public <T> Builder register(ScalarSerializer<T> serializer) {
/* 309 */       Objects.requireNonNull(serializer, "serializer");
/* 310 */       return register(serializer.type(), serializer);
/*     */     }
/*     */     
/*     */     private Builder register0(Type type, TypeSerializer<?> serializer) {
/* 314 */       Objects.requireNonNull(type, "type");
/* 315 */       Objects.requireNonNull(serializer, "serializer");
/* 316 */       this.serializers.add(new TypeSerializerCollection.RegisteredSerializer(test -> { if (GenericTypeReflector.isSuperType(type, test)) return true;  if (test instanceof WildcardType) { Type[] upperBounds = ((WildcardType)test).getUpperBounds(); if (upperBounds.length == 1) return GenericTypeReflector.isSuperType(type, upperBounds[0]);  }  return false; }serializer));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 331 */       return this;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public <T> Builder registerExact(TypeToken<T> type, TypeSerializer<? super T> serializer) {
/* 348 */       return registerExact0(type.getType(), serializer);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public <T> Builder registerExact(Class<T> type, TypeSerializer<? super T> serializer) {
/* 365 */       return registerExact0(type, serializer);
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public <T> Builder registerExact(ScalarSerializer<T> serializer) {
/* 381 */       Objects.requireNonNull(serializer, "serializer");
/* 382 */       return registerExact(serializer.type(), serializer);
/*     */     }
/*     */     
/*     */     private Builder registerExact0(Type type, TypeSerializer<?> serializer) {
/* 386 */       Objects.requireNonNull(type, "type");
/* 387 */       Objects.requireNonNull(serializer, "serializer");
/* 388 */       this.serializers.add(new TypeSerializerCollection.RegisteredSerializer(test -> test.equals(type), serializer));
/* 389 */       return this;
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
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder registerAll(TypeSerializerCollection other) {
/* 404 */       this.serializers.addAll(((TypeSerializerCollection)Objects.requireNonNull((T)other, "other")).serializers);
/* 405 */       return this;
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
/*     */     public Builder registerAnnotatedObjects(ObjectMapper.Factory factory) {
/* 417 */       return register(Builder::isAnnotatedTarget, factory.asTypeSerializer());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     static boolean isAnnotatedTarget(Type type) {
/* 428 */       return GenericTypeReflector.annotate(type).isAnnotationPresent((Class)ConfigSerializable.class);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public TypeSerializerCollection build() {
/* 438 */       return new TypeSerializerCollection(this.parent, this.serializers);
/*     */     }
/*     */   }
/*     */   
/*     */   static final class RegisteredSerializer
/*     */   {
/*     */     final Predicate<Type> predicate;
/*     */     final TypeSerializer<?> serializer;
/*     */     
/*     */     private RegisteredSerializer(Predicate<Type> predicate, TypeSerializer<?> serializer) {
/* 448 */       this.predicate = predicate;
/* 449 */       this.serializer = serializer;
/*     */     }
/*     */   }
/*     */   
/*     */   static final class NoOp
/*     */     implements TypeSerializer<Void>
/*     */   {
/* 456 */     static final NoOp INSTANCE = new NoOp();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Void deserialize(Type type, ConfigurationNode node) throws SerializationException {
/* 463 */       throw new UnsupportedOperationException("this is a placeholder for null, should not be called directly");
/*     */     }
/*     */ 
/*     */     
/*     */     public void serialize(Type type, Void obj, ConfigurationNode node) throws SerializationException {
/* 468 */       throw new UnsupportedOperationException("this is a placeholder for null, should not be called directly");
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\TypeSerializerCollection.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */