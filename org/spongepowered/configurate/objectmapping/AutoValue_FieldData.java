/*     */ package org.spongepowered.configurate.objectmapping;
/*     */ 
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.util.List;
/*     */ import org.spongepowered.configurate.objectmapping.meta.Constraint;
/*     */ import org.spongepowered.configurate.objectmapping.meta.NodeResolver;
/*     */ import org.spongepowered.configurate.objectmapping.meta.Processor;
/*     */ import org.spongepowered.configurate.util.CheckedFunction;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class AutoValue_FieldData<I, O>
/*     */   extends FieldData<I, O>
/*     */ {
/*     */   private final String name;
/*     */   private final AnnotatedType resolvedType;
/*     */   private final List<Constraint<?>> constraints;
/*     */   private final List<Processor<?>> processors;
/*     */   private final FieldData.Deserializer<I> deserializer;
/*     */   private final CheckedFunction<O, Object, Exception> serializer;
/*     */   private final NodeResolver nodeResolver;
/*     */   
/*     */   AutoValue_FieldData(String name, AnnotatedType resolvedType, List<Constraint<?>> constraints, List<Processor<?>> processors, FieldData.Deserializer<I> deserializer, CheckedFunction<O, Object, Exception> serializer, NodeResolver nodeResolver) {
/*  37 */     if (name == null) {
/*  38 */       throw new NullPointerException("Null name");
/*     */     }
/*  40 */     this.name = name;
/*  41 */     if (resolvedType == null) {
/*  42 */       throw new NullPointerException("Null resolvedType");
/*     */     }
/*  44 */     this.resolvedType = resolvedType;
/*  45 */     if (constraints == null) {
/*  46 */       throw new NullPointerException("Null constraints");
/*     */     }
/*  48 */     this.constraints = constraints;
/*  49 */     if (processors == null) {
/*  50 */       throw new NullPointerException("Null processors");
/*     */     }
/*  52 */     this.processors = processors;
/*  53 */     if (deserializer == null) {
/*  54 */       throw new NullPointerException("Null deserializer");
/*     */     }
/*  56 */     this.deserializer = deserializer;
/*  57 */     if (serializer == null) {
/*  58 */       throw new NullPointerException("Null serializer");
/*     */     }
/*  60 */     this.serializer = serializer;
/*  61 */     if (nodeResolver == null) {
/*  62 */       throw new NullPointerException("Null nodeResolver");
/*     */     }
/*  64 */     this.nodeResolver = nodeResolver;
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/*  69 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public AnnotatedType resolvedType() {
/*  74 */     return this.resolvedType;
/*     */   }
/*     */ 
/*     */   
/*     */   List<Constraint<?>> constraints() {
/*  79 */     return this.constraints;
/*     */   }
/*     */ 
/*     */   
/*     */   List<Processor<?>> processors() {
/*  84 */     return this.processors;
/*     */   }
/*     */ 
/*     */   
/*     */   FieldData.Deserializer<I> deserializer() {
/*  89 */     return this.deserializer;
/*     */   }
/*     */ 
/*     */   
/*     */   CheckedFunction<O, Object, Exception> serializer() {
/*  94 */     return this.serializer;
/*     */   }
/*     */ 
/*     */   
/*     */   NodeResolver nodeResolver() {
/*  99 */     return this.nodeResolver;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 104 */     return "FieldData{name=" + this.name + ", resolvedType=" + this.resolvedType + ", constraints=" + this.constraints + ", processors=" + this.processors + ", deserializer=" + this.deserializer + ", serializer=" + this.serializer + ", nodeResolver=" + this.nodeResolver + "}";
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
/*     */   public boolean equals(Object o) {
/* 117 */     if (o == this) {
/* 118 */       return true;
/*     */     }
/* 120 */     if (o instanceof FieldData) {
/* 121 */       FieldData<?, ?> that = (FieldData<?, ?>)o;
/* 122 */       return (this.name.equals(that.name()) && this.resolvedType
/* 123 */         .equals(that.resolvedType()) && this.constraints
/* 124 */         .equals(that.constraints()) && this.processors
/* 125 */         .equals(that.processors()) && this.deserializer
/* 126 */         .equals(that.deserializer()) && this.serializer
/* 127 */         .equals(that.serializer()) && this.nodeResolver
/* 128 */         .equals(that.nodeResolver()));
/*     */     } 
/* 130 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 135 */     int h$ = 1;
/* 136 */     h$ *= 1000003;
/* 137 */     h$ ^= this.name.hashCode();
/* 138 */     h$ *= 1000003;
/* 139 */     h$ ^= this.resolvedType.hashCode();
/* 140 */     h$ *= 1000003;
/* 141 */     h$ ^= this.constraints.hashCode();
/* 142 */     h$ *= 1000003;
/* 143 */     h$ ^= this.processors.hashCode();
/* 144 */     h$ *= 1000003;
/* 145 */     h$ ^= this.deserializer.hashCode();
/* 146 */     h$ *= 1000003;
/* 147 */     h$ ^= this.serializer.hashCode();
/* 148 */     h$ *= 1000003;
/* 149 */     h$ ^= this.nodeResolver.hashCode();
/* 150 */     return h$;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\objectmapping\AutoValue_FieldData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */