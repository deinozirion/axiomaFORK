/*    */ package com.fasterxml.jackson.axiom.databind.ext;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.JsonGenerator;
/*    */ import com.fasterxml.jackson.axiom.core.JsonToken;
/*    */ import com.fasterxml.jackson.axiom.core.type.WritableTypeId;
/*    */ import com.fasterxml.jackson.axiom.databind.SerializerProvider;
/*    */ import com.fasterxml.jackson.axiom.databind.jsontype.TypeSerializer;
/*    */ import com.fasterxml.jackson.axiom.databind.ser.std.StdScalarSerializer;
/*    */ import java.io.IOException;
/*    */ import java.nio.file.Path;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NioPathSerializer
/*    */   extends StdScalarSerializer<Path>
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   
/*    */   public NioPathSerializer() {
/* 22 */     super(Path.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public void serialize(Path value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
/* 27 */     gen.writeString(value.toUri().toString());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void serializeWithType(Path value, JsonGenerator g, SerializerProvider provider, TypeSerializer typeSer) throws IOException {
/* 37 */     WritableTypeId typeIdDef = typeSer.writeTypePrefix(g, typeSer
/* 38 */         .typeId(value, Path.class, JsonToken.VALUE_STRING));
/* 39 */     serialize(value, g, provider);
/* 40 */     typeSer.writeTypeSuffix(g, typeIdDef);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\ext\NioPathSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */