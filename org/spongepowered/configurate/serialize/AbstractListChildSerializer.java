/*     */ package org.spongepowered.configurate.serialize;
/*     */ 
/*     */ import java.lang.reflect.Type;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.ConfigurationOptions;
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
/*     */ public abstract class AbstractListChildSerializer<T>
/*     */   implements TypeSerializer<T>
/*     */ {
/*     */   public final T deserialize(Type type, ConfigurationNode node) throws SerializationException {
/*  47 */     Type entryType = elementType(type);
/*  48 */     TypeSerializer<?> entrySerial = node.options().serializers().get(entryType);
/*  49 */     if (entrySerial == null) {
/*  50 */       throw new SerializationException(node, entryType, "No applicable type serializer for type");
/*     */     }
/*     */     
/*  53 */     if (node.isList()) {
/*  54 */       List<? extends ConfigurationNode> values = node.childrenList();
/*  55 */       T ret = createNew(values.size(), entryType);
/*  56 */       for (int i = 0; i < values.size(); i++) {
/*     */         try {
/*  58 */           deserializeSingle(i, ret, entrySerial.deserialize(entryType, values.get(i)));
/*  59 */         } catch (SerializationException ex) {
/*  60 */           Objects.requireNonNull(values.get(i)); ex.initPath((ConfigurationNode)values.get(i)::path);
/*  61 */           throw ex;
/*     */         } 
/*     */       } 
/*  64 */       return ret;
/*     */     } 
/*  66 */     Object unwrappedVal = node.raw();
/*  67 */     if (unwrappedVal != null) {
/*  68 */       T ret = createNew(1, entryType);
/*  69 */       deserializeSingle(0, ret, entrySerial.deserialize(entryType, node));
/*  70 */       return ret;
/*     */     } 
/*     */     
/*  73 */     return createNew(0, entryType);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void serialize(Type type, T obj, ConfigurationNode node) throws SerializationException {
/*  79 */     Type entryType = elementType(type);
/*  80 */     TypeSerializer<?> entrySerial = node.options().serializers().get(entryType);
/*  81 */     if (entrySerial == null) {
/*  82 */       throw new SerializationException(node, entryType, "No applicable type serializer for type");
/*     */     }
/*     */     
/*  85 */     node.raw(Collections.emptyList());
/*  86 */     if (obj != null) {
/*  87 */       forEachElement(obj, el -> {
/*     */             ConfigurationNode child = node.appendListNode();
/*     */             try {
/*     */               entrySerial.serialize(entryType, el, child);
/*  91 */             } catch (SerializationException ex) {
/*     */               Objects.requireNonNull(child);
/*     */               ex.initPath(child::path);
/*     */               throw ex;
/*     */             } 
/*     */           });
/*     */     }
/*     */   }
/*     */   
/*     */   public T emptyValue(Type specificType, ConfigurationOptions options) {
/*     */     try {
/* 102 */       return createNew(0, elementType(specificType));
/* 103 */     } catch (SerializationException ex) {
/* 104 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected abstract Type elementType(Type paramType) throws SerializationException;
/*     */   
/*     */   protected abstract T createNew(int paramInt, Type paramType) throws SerializationException;
/*     */   
/*     */   protected abstract void forEachElement(T paramT, CheckedConsumer<Object, SerializationException> paramCheckedConsumer) throws SerializationException;
/*     */   
/*     */   protected abstract void deserializeSingle(int paramInt, T paramT, Object paramObject) throws SerializationException;
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\AbstractListChildSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */