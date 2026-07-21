/*      */ package org.spongepowered.configurate;
/*      */ 
/*      */ import io.leangen.geantyref.TypeFactory;
/*      */ import io.leangen.geantyref.TypeToken;
/*      */ import java.lang.reflect.Type;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.NoSuchElementException;
/*      */ import java.util.Objects;
/*      */ import java.util.function.Supplier;
/*      */ import java.util.stream.Collector;
/*      */ import org.spongepowered.configurate.serialize.Scalars;
/*      */ import org.spongepowered.configurate.serialize.SerializationException;
/*      */ import org.spongepowered.configurate.util.Types;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public interface ConfigurationNode
/*      */ {
/*      */   public static final int NUMBER_DEF = 0;
/*      */   
/*      */   default <V> Collector<Map.Entry<?, V>, ? extends ConfigurationNode, ? extends ConfigurationNode> toMapCollector(TypeToken<V> valueType) {
/*  290 */     return Collector.of(() -> this, (node, entry) -> {
/*      */           try {
/*      */             node.node(new Object[] { entry.getKey() }, ).set(valueType, entry.getValue());
/*  293 */           } catch (SerializationException e) {
/*      */             throw new IllegalArgumentException(e);
/*      */           } 
/*      */         }ConfigurationNode::mergeFrom, new Collector.Characteristics[0]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> Collector<Map.Entry<?, V>, ? extends ConfigurationNode, ? extends ConfigurationNode> toMapCollector(Class<V> valueType) {
/*  310 */     return Collector.of(() -> this, (node, entry) -> {
/*      */           try {
/*      */             node.node(new Object[] { entry.getKey() }, ).set(valueType, entry.getValue());
/*  313 */           } catch (SerializationException e) {
/*      */             throw new IllegalArgumentException(e);
/*      */           } 
/*      */         }ConfigurationNode::mergeFrom, new Collector.Characteristics[0]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> Collector<V, ? extends ConfigurationNode, ? extends ConfigurationNode> toListCollector(TypeToken<V> valueType) {
/*  330 */     return Collector.of(() -> this, (node, value) -> {
/*      */           try {
/*      */             node.appendListNode().set(valueType, value);
/*  333 */           } catch (SerializationException e) {
/*      */             throw new IllegalArgumentException(e);
/*      */           } 
/*      */         }ConfigurationNode::mergeFrom, new Collector.Characteristics[0]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> Collector<V, ? extends ConfigurationNode, ? extends ConfigurationNode> toListCollector(Class<V> valueType) {
/*  350 */     return Collector.of(() -> this, (node, value) -> {
/*      */           try {
/*      */             node.appendListNode().set(valueType, value);
/*  353 */           } catch (SerializationException e) {
/*      */             throw new IllegalArgumentException(e);
/*      */           } 
/*      */         }ConfigurationNode::mergeFrom, new Collector.Characteristics[0]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> V require(TypeToken<V> type) throws SerializationException {
/*  379 */     V ret = get(type);
/*  380 */     if (ret == null) {
/*  381 */       throw new NoSuchElementException("Node value was null when a non-null node was require()d");
/*      */     }
/*      */     
/*  384 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> V require(Class<V> type) throws SerializationException {
/*  407 */     V ret = get(type);
/*  408 */     if (ret == null) {
/*  409 */       throw new NoSuchElementException("Node value was null when a non-null node was require()d");
/*      */     }
/*      */     
/*  412 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default Object require(Type type) throws SerializationException {
/*  434 */     Object ret = get(type);
/*  435 */     if (ret == null) {
/*  436 */       throw new NoSuchElementException("Node value was null when a non-null node was require()d");
/*      */     }
/*      */     
/*  439 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> V get(TypeToken<V> type) throws SerializationException {
/*  458 */     return (V)get(type.getType());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> V get(TypeToken<V> type, V def) throws SerializationException {
/*  479 */     return (V)get(type.getType(), def);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> V get(TypeToken<V> type, Supplier<V> defSupplier) throws SerializationException {
/*  501 */     return (V)get(type.getType(), defSupplier);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> V get(Class<V> type) throws SerializationException {
/*  520 */     return (V)get(type);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> V get(Class<V> type, V def) throws SerializationException {
/*  541 */     return (V)get(type, def);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> V get(Class<V> type, Supplier<V> defSupplier) throws SerializationException {
/*  563 */     return (V)get(type, defSupplier);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default Object get(Type type, Object def) throws SerializationException {
/*  597 */     Object value = get(type);
/*  598 */     return (value == null) ? AbstractConfigurationNode.<Object>storeDefault(this, type, def) : value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default Object get(Type type, Supplier<?> defSupplier) throws SerializationException {
/*  618 */     Object value = get(type);
/*  619 */     return (value == null) ? AbstractConfigurationNode.storeDefault(this, type, defSupplier.get()) : value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> List<V> getList(TypeToken<V> type) throws SerializationException {
/*  637 */     return get(Types.makeListType(type));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> List<V> getList(TypeToken<V> elementType, List<V> def) throws SerializationException {
/*  658 */     TypeToken<List<V>> type = Types.makeListType(elementType);
/*  659 */     List<V> ret = get(type, def);
/*  660 */     return (ret == null || ret.isEmpty()) ? AbstractConfigurationNode.<List<V>>storeDefault(this, type.getType(), def) : ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> List<V> getList(TypeToken<V> elementType, Supplier<List<V>> defSupplier) throws SerializationException {
/*  684 */     TypeToken<List<V>> type = Types.makeListType(elementType);
/*  685 */     List<V> ret = get(type, defSupplier);
/*  686 */     return ret.isEmpty() ? AbstractConfigurationNode.<List<V>>storeDefault(this, type.getType(), defSupplier.get()) : ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> List<V> getList(Class<V> type) throws SerializationException {
/*  705 */     return (List<V>)get(TypeFactory.parameterizedClass(List.class, new Type[] { type }));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> List<V> getList(Class<V> elementType, List<V> def) throws SerializationException {
/*  727 */     Type type = TypeFactory.parameterizedClass(List.class, new Type[] { elementType });
/*  728 */     List<V> ret = (List<V>)get(type, def);
/*  729 */     return (ret == null || ret.isEmpty()) ? AbstractConfigurationNode.<List<V>>storeDefault(this, type, def) : ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> List<V> getList(Class<V> elementType, Supplier<List<V>> defSupplier) throws SerializationException {
/*  753 */     Type type = TypeFactory.parameterizedClass(List.class, new Type[] { elementType });
/*  754 */     List<V> ret = (List<V>)get(type, defSupplier);
/*  755 */     return ret.isEmpty() ? AbstractConfigurationNode.<List<V>>storeDefault(this, type, defSupplier.get()) : ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default String getString() {
/*  766 */     return (String)Scalars.STRING.tryDeserialize(rawScalar());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default String getString(String def) {
/*  778 */     Objects.requireNonNull(def, "def");
/*  779 */     String value = getString();
/*  780 */     if (value != null) {
/*  781 */       return value;
/*      */     }
/*  783 */     if (options().shouldCopyDefaults()) {
/*  784 */       Scalars.STRING.serialize(float.class, def, this);
/*      */     }
/*  786 */     return def;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default float getFloat() {
/*  797 */     return getFloat(0.0F);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default float getFloat(float def) {
/*  809 */     Float val = (Float)Scalars.FLOAT.tryDeserialize(rawScalar());
/*  810 */     if (val != null) {
/*  811 */       return val.floatValue();
/*      */     }
/*  813 */     if (options().shouldCopyDefaults() && def != 0.0F) {
/*  814 */       Scalars.FLOAT.serialize(float.class, Float.valueOf(def), this);
/*      */     }
/*  816 */     return def;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default double getDouble() {
/*  828 */     return getDouble(0.0D);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default double getDouble(double def) {
/*  840 */     Double val = (Double)Scalars.DOUBLE.tryDeserialize(rawScalar());
/*  841 */     if (val != null) {
/*  842 */       return val.doubleValue();
/*      */     }
/*  844 */     if (options().shouldCopyDefaults() && def != 0.0D) {
/*  845 */       Scalars.DOUBLE.serialize(double.class, Double.valueOf(def), this);
/*      */     }
/*  847 */     return def;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default int getInt() {
/*  858 */     return getInt(0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default int getInt(int def) {
/*  870 */     Integer val = (Integer)Scalars.INTEGER.tryDeserialize(rawScalar());
/*  871 */     if (val != null) {
/*  872 */       return val.intValue();
/*      */     }
/*  874 */     if (options().shouldCopyDefaults() && def != 0) {
/*  875 */       Scalars.INTEGER.serialize(int.class, Integer.valueOf(def), this);
/*      */     }
/*  877 */     return def;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default long getLong() {
/*  888 */     return getLong(0L);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default long getLong(long def) {
/*  900 */     Long val = (Long)Scalars.LONG.tryDeserialize(rawScalar());
/*  901 */     if (val != null) {
/*  902 */       return val.longValue();
/*      */     }
/*  904 */     if (options().shouldCopyDefaults() && def != 0L) {
/*  905 */       Scalars.LONG.serialize(long.class, Long.valueOf(def), this);
/*      */     }
/*  907 */     return def;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default boolean getBoolean() {
/*  918 */     return getBoolean(false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default boolean getBoolean(boolean def) {
/*  930 */     Boolean val = (Boolean)Scalars.BOOLEAN.tryDeserialize(rawScalar());
/*  931 */     if (val != null) {
/*  932 */       return val.booleanValue();
/*      */     }
/*  934 */     if (options().shouldCopyDefaults()) {
/*  935 */       Scalars.BOOLEAN.serialize(boolean.class, Boolean.valueOf(def), this);
/*      */     }
/*  937 */     return def;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> ConfigurationNode setList(Class<V> elementType, List<V> items) throws SerializationException {
/* 1048 */     return set(TypeFactory.parameterizedClass(List.class, new Type[] { elementType }), items);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <V> ConfigurationNode setList(TypeToken<V> elementType, List<V> items) throws SerializationException {
/* 1069 */     return set(TypeFactory.parameterizedClass(List.class, new Type[] { elementType.getType() }), items);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <S, T, E extends Exception> T visit(ConfigurationVisitor<S, T, E> visitor) throws E {
/* 1186 */     return visit(visitor, visitor.newState());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default <S, T> T visit(ConfigurationVisitor.Safe<S, T> visitor) {
/* 1216 */     return visit(visitor, visitor.newState());
/*      */   }
/*      */   
/*      */   Object key();
/*      */   
/*      */   NodePath path();
/*      */   
/*      */   ConfigurationNode parent();
/*      */   
/*      */   ConfigurationNode node(Object... paramVarArgs);
/*      */   
/*      */   ConfigurationNode node(Iterable<?> paramIterable);
/*      */   
/*      */   boolean hasChild(Object... paramVarArgs);
/*      */   
/*      */   boolean hasChild(Iterable<?> paramIterable);
/*      */   
/*      */   boolean virtual();
/*      */   
/*      */   ConfigurationOptions options();
/*      */   
/*      */   boolean isNull();
/*      */   
/*      */   boolean isList();
/*      */   
/*      */   boolean isMap();
/*      */   
/*      */   boolean empty();
/*      */   
/*      */   List<? extends ConfigurationNode> childrenList();
/*      */   
/*      */   Map<Object, ? extends ConfigurationNode> childrenMap();
/*      */   
/*      */   Object get(Type paramType) throws SerializationException;
/*      */   
/*      */   ConfigurationNode set(Object paramObject) throws SerializationException;
/*      */   
/*      */   <V> ConfigurationNode set(TypeToken<V> paramTypeToken, V paramV) throws SerializationException;
/*      */   
/*      */   <V> ConfigurationNode set(Class<V> paramClass, V paramV) throws SerializationException;
/*      */   
/*      */   ConfigurationNode set(Type paramType, Object paramObject) throws SerializationException;
/*      */   
/*      */   Object raw();
/*      */   
/*      */   ConfigurationNode raw(Object paramObject);
/*      */   
/*      */   Object rawScalar();
/*      */   
/*      */   ConfigurationNode from(ConfigurationNode paramConfigurationNode);
/*      */   
/*      */   ConfigurationNode mergeFrom(ConfigurationNode paramConfigurationNode);
/*      */   
/*      */   boolean removeChild(Object paramObject);
/*      */   
/*      */   ConfigurationNode appendListNode();
/*      */   
/*      */   ConfigurationNode copy();
/*      */   
/*      */   <S, T, E extends Exception> T visit(ConfigurationVisitor<S, T, E> paramConfigurationVisitor, S paramS) throws E;
/*      */   
/*      */   <S, T> T visit(ConfigurationVisitor.Safe<S, T> paramSafe, S paramS);
/*      */   
/*      */   <V> ConfigurationNode hint(RepresentationHint<V> paramRepresentationHint, V paramV);
/*      */   
/*      */   <V> V hint(RepresentationHint<V> paramRepresentationHint);
/*      */   
/*      */   <V> V ownHint(RepresentationHint<V> paramRepresentationHint);
/*      */   
/*      */   Map<RepresentationHint<?>, ?> ownHints();
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\ConfigurationNode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */