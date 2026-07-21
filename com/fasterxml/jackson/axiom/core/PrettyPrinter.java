/*    */ package com.fasterxml.jackson.axiom.core;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.io.SerializedString;
/*    */ import com.fasterxml.jackson.axiom.core.util.Separators;
/*    */ import java.io.IOException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface PrettyPrinter
/*    */ {
/* 31 */   public static final Separators DEFAULT_SEPARATORS = Separators.createDefaultInstance();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 38 */   public static final SerializedString DEFAULT_ROOT_VALUE_SEPARATOR = new SerializedString(" ");
/*    */   
/*    */   void writeRootValueSeparator(JsonGenerator paramJsonGenerator) throws IOException;
/*    */   
/*    */   void writeStartObject(JsonGenerator paramJsonGenerator) throws IOException;
/*    */   
/*    */   void writeEndObject(JsonGenerator paramJsonGenerator, int paramInt) throws IOException;
/*    */   
/*    */   void writeObjectEntrySeparator(JsonGenerator paramJsonGenerator) throws IOException;
/*    */   
/*    */   void writeObjectFieldValueSeparator(JsonGenerator paramJsonGenerator) throws IOException;
/*    */   
/*    */   void writeStartArray(JsonGenerator paramJsonGenerator) throws IOException;
/*    */   
/*    */   void writeEndArray(JsonGenerator paramJsonGenerator, int paramInt) throws IOException;
/*    */   
/*    */   void writeArrayValueSeparator(JsonGenerator paramJsonGenerator) throws IOException;
/*    */   
/*    */   void beforeArrayValues(JsonGenerator paramJsonGenerator) throws IOException;
/*    */   
/*    */   void beforeObjectEntries(JsonGenerator paramJsonGenerator) throws IOException;
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\core\PrettyPrinter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */