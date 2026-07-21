/*    */ package com.fasterxml.jackson.axiom.databind.ser.std;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.JsonGenerator;
/*    */ import com.fasterxml.jackson.axiom.core.JsonToken;
/*    */ import com.fasterxml.jackson.axiom.core.type.WritableTypeId;
/*    */ import com.fasterxml.jackson.axiom.databind.SerializerProvider;
/*    */ import com.fasterxml.jackson.axiom.databind.jsontype.TypeSerializer;
/*    */ import java.io.IOException;
/*    */ import java.util.TimeZone;
/*    */ 
/*    */ public class TimeZoneSerializer
/*    */   extends StdScalarSerializer<TimeZone> {
/*    */   public TimeZoneSerializer() {
/* 14 */     super(TimeZone.class);
/*    */   }
/*    */   
/*    */   public void serialize(TimeZone value, JsonGenerator g, SerializerProvider provider) throws IOException {
/* 18 */     g.writeString(value.getID());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void serializeWithType(TimeZone value, JsonGenerator g, SerializerProvider provider, TypeSerializer typeSer) throws IOException {
/* 26 */     WritableTypeId typeIdDef = typeSer.writeTypePrefix(g, typeSer
/* 27 */         .typeId(value, TimeZone.class, JsonToken.VALUE_STRING));
/* 28 */     serialize(value, g, provider);
/* 29 */     typeSer.writeTypeSuffix(g, typeIdDef);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\ser\std\TimeZoneSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */