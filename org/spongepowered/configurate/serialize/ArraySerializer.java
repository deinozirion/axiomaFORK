/*     */ package org.spongepowered.configurate.serialize;
/*     */ 
/*     */ import io.leangen.geantyref.GenericTypeReflector;
/*     */ import java.lang.reflect.Array;
/*     */ import java.lang.reflect.Type;
/*     */ import org.spongepowered.configurate.util.CheckedConsumer;
/*     */ import org.spongepowered.configurate.util.Types;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ abstract class ArraySerializer<T>
/*     */   extends AbstractListChildSerializer<T>
/*     */ {
/*     */   protected Type elementType(Type containerType) throws SerializationException {
/*  40 */     Type componentType = GenericTypeReflector.getArrayComponentType(containerType);
/*  41 */     if (componentType == null) {
/*  42 */       throw new SerializationException(containerType, "Must be array type");
/*     */     }
/*  44 */     return componentType;
/*     */   }
/*     */   
/*     */   static final class Objects
/*     */     extends ArraySerializer<Object[]> {
/*     */     public static boolean accepts(Type token) {
/*  50 */       if (!Types.isArray(token)) {
/*  51 */         return false;
/*     */       }
/*     */       
/*  54 */       Type componentType = GenericTypeReflector.getArrayComponentType(token);
/*     */ 
/*     */       
/*  57 */       return componentType.equals(GenericTypeReflector.box(componentType));
/*     */     }
/*     */ 
/*     */     
/*     */     protected Object[] createNew(int length, Type elementType) {
/*  62 */       return (Object[])Array.newInstance(GenericTypeReflector.erase(elementType), length);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void forEachElement(Object[] collection, CheckedConsumer<Object, SerializationException> action) throws SerializationException {
/*  68 */       for (Object o : collection) {
/*  69 */         action.accept(o);
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     protected void deserializeSingle(int index, Object[] collection, Object deserialized) {
/*  75 */       collection[index] = deserialized;
/*     */     }
/*     */   }
/*     */   
/*     */   static final class Booleans
/*     */     extends ArraySerializer<boolean[]>
/*     */   {
/*  82 */     static final Class<boolean[]> TYPE = boolean[].class;
/*     */ 
/*     */     
/*     */     protected boolean[] createNew(int length, Type elementType) {
/*  86 */       return new boolean[length];
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void forEachElement(boolean[] collection, CheckedConsumer<Object, SerializationException> action) throws SerializationException {
/*  92 */       for (boolean b : collection) {
/*  93 */         action.accept(Boolean.valueOf(b));
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void deserializeSingle(int index, boolean[] collection, Object deserialized) throws SerializationException {
/* 100 */       collection[index] = (deserialized == null) ? false : ((Boolean)Scalars.BOOLEAN.deserialize(deserialized)).booleanValue();
/*     */     }
/*     */   }
/*     */   
/*     */   static final class Bytes
/*     */     extends ArraySerializer<byte[]>
/*     */   {
/* 107 */     static final Class<byte[]> TYPE = byte[].class;
/*     */ 
/*     */     
/*     */     protected byte[] createNew(int length, Type elementType) {
/* 111 */       return new byte[length];
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void forEachElement(byte[] collection, CheckedConsumer<Object, SerializationException> action) throws SerializationException {
/* 117 */       for (byte b : collection) {
/* 118 */         action.accept(Byte.valueOf(b));
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void deserializeSingle(int index, byte[] collection, Object deserialized) throws SerializationException {
/* 125 */       collection[index] = (deserialized == null) ? 0 : ((Integer)Scalars.INTEGER.deserialize(deserialized)).byteValue();
/*     */     }
/*     */   }
/*     */   
/*     */   static final class Chars
/*     */     extends ArraySerializer<char[]>
/*     */   {
/* 132 */     static final Class<char[]> TYPE = char[].class;
/*     */ 
/*     */     
/*     */     protected char[] createNew(int length, Type elementType) {
/* 136 */       return new char[length];
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void forEachElement(char[] collection, CheckedConsumer<Object, SerializationException> action) throws SerializationException {
/* 142 */       for (char b : collection) {
/* 143 */         action.accept(Character.valueOf(b));
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void deserializeSingle(int index, char[] collection, Object deserialized) throws SerializationException {
/* 150 */       collection[index] = (deserialized == null) ? Character.MIN_VALUE : ((Character)Scalars.CHAR.deserialize(deserialized)).charValue();
/*     */     }
/*     */   }
/*     */   
/*     */   static final class Shorts
/*     */     extends ArraySerializer<short[]>
/*     */   {
/* 157 */     static final Class<short[]> TYPE = short[].class;
/*     */ 
/*     */     
/*     */     protected short[] createNew(int length, Type elementType) {
/* 161 */       return new short[length];
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void forEachElement(short[] collection, CheckedConsumer<Object, SerializationException> action) throws SerializationException {
/* 167 */       for (short b : collection) {
/* 168 */         action.accept(Short.valueOf(b));
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void deserializeSingle(int index, short[] collection, Object deserialized) throws SerializationException {
/* 175 */       collection[index] = (deserialized == null) ? 0 : ((Integer)Scalars.INTEGER.deserialize(deserialized)).shortValue();
/*     */     }
/*     */   }
/*     */   
/*     */   static final class Ints
/*     */     extends ArraySerializer<int[]>
/*     */   {
/* 182 */     static final Class<int[]> TYPE = int[].class;
/*     */ 
/*     */     
/*     */     protected int[] createNew(int length, Type elementType) {
/* 186 */       return new int[length];
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void forEachElement(int[] collection, CheckedConsumer<Object, SerializationException> action) throws SerializationException {
/* 192 */       for (int b : collection) {
/* 193 */         action.accept(Integer.valueOf(b));
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void deserializeSingle(int index, int[] collection, Object deserialized) throws SerializationException {
/* 200 */       collection[index] = (deserialized == null) ? 0 : ((Integer)Scalars.INTEGER.deserialize(deserialized)).intValue();
/*     */     }
/*     */   }
/*     */   
/*     */   static final class Longs
/*     */     extends ArraySerializer<long[]>
/*     */   {
/* 207 */     static final Class<long[]> TYPE = long[].class;
/*     */ 
/*     */     
/*     */     protected long[] createNew(int length, Type elementType) {
/* 211 */       return new long[length];
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void forEachElement(long[] collection, CheckedConsumer<Object, SerializationException> action) throws SerializationException {
/* 217 */       for (long b : collection) {
/* 218 */         action.accept(Long.valueOf(b));
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void deserializeSingle(int index, long[] collection, Object deserialized) throws SerializationException {
/* 225 */       collection[index] = (deserialized == null) ? 0L : ((Long)Scalars.LONG.deserialize(deserialized)).longValue();
/*     */     }
/*     */   }
/*     */   
/*     */   static final class Floats
/*     */     extends ArraySerializer<float[]>
/*     */   {
/* 232 */     static final Class<float[]> TYPE = float[].class;
/*     */ 
/*     */     
/*     */     protected float[] createNew(int length, Type elementType) {
/* 236 */       return new float[length];
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void forEachElement(float[] collection, CheckedConsumer<Object, SerializationException> action) throws SerializationException {
/* 242 */       for (float b : collection) {
/* 243 */         action.accept(Float.valueOf(b));
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void deserializeSingle(int index, float[] collection, Object deserialized) throws SerializationException {
/* 250 */       collection[index] = (deserialized == null) ? 0.0F : ((Float)Scalars.FLOAT.deserialize(deserialized)).floatValue();
/*     */     }
/*     */   }
/*     */   
/*     */   static final class Doubles
/*     */     extends ArraySerializer<double[]>
/*     */   {
/* 257 */     static final Class<double[]> TYPE = double[].class;
/*     */ 
/*     */     
/*     */     protected double[] createNew(int length, Type elementType) {
/* 261 */       return new double[length];
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void forEachElement(double[] collection, CheckedConsumer<Object, SerializationException> action) throws SerializationException {
/* 267 */       for (double b : collection) {
/* 268 */         action.accept(Double.valueOf(b));
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void deserializeSingle(int index, double[] collection, Object deserialized) throws SerializationException {
/* 275 */       collection[index] = (deserialized == null) ? 0.0D : ((Double)Scalars.DOUBLE.deserialize(deserialized)).doubleValue();
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\ArraySerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */