/*     */ package com.fasterxml.jackson.axiom.databind.ser;
/*     */ 
/*     */ import com.fasterxml.jackson.axiom.databind.BeanProperty;
/*     */ import com.fasterxml.jackson.axiom.databind.JavaType;
/*     */ import com.fasterxml.jackson.axiom.databind.JsonSerializer;
/*     */ import com.fasterxml.jackson.axiom.databind.SerializerProvider;
/*     */ import com.fasterxml.jackson.axiom.databind.jsontype.TypeSerializer;
/*     */ import com.fasterxml.jackson.axiom.databind.ser.std.StdSerializer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class ContainerSerializer<T>
/*     */   extends StdSerializer<T>
/*     */ {
/*     */   protected ContainerSerializer(Class<T> t) {
/*  25 */     super(t);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ContainerSerializer(JavaType fullType) {
/*  32 */     super(fullType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ContainerSerializer(Class<?> t, boolean dummy) {
/*  42 */     super(t, dummy);
/*     */   }
/*     */   
/*     */   protected ContainerSerializer(ContainerSerializer<?> src) {
/*  46 */     super(src._handledType, false);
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
/*     */   public ContainerSerializer<?> withValueTypeSerializer(TypeSerializer vts) {
/*  60 */     if (vts == null) return this; 
/*  61 */     return _withValueTypeSerializer(vts);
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
/*     */   public abstract JavaType getContentType();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract JsonSerializer<?> getContentSerializer();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract boolean hasSingleElement(T paramT);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract ContainerSerializer<?> _withValueTypeSerializer(TypeSerializer paramTypeSerializer);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   protected boolean hasContentTypeAnnotation(SerializerProvider provider, BeanProperty property) {
/* 150 */     return false;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\ser\ContainerSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */