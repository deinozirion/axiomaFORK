/*    */ package com.fasterxml.jackson.axiom.databind.ext;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.databind.JsonDeserializer;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonSerializer;
/*    */ import java.nio.file.Path;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Java7HandlersImpl
/*    */   extends Java7Handlers
/*    */ {
/* 18 */   private final Class<?> _pathClass = Path.class;
/*    */ 
/*    */ 
/*    */   
/*    */   public Class<?> getClassJavaNioFilePath() {
/* 23 */     return this._pathClass;
/*    */   }
/*    */ 
/*    */   
/*    */   public JsonDeserializer<?> getDeserializerForJavaNioFilePath(Class<?> rawType) {
/* 28 */     if (rawType == this._pathClass) {
/* 29 */       return (JsonDeserializer<?>)new NioPathDeserializer();
/*    */     }
/* 31 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public JsonSerializer<?> getSerializerForJavaNioFilePath(Class<?> rawType) {
/* 36 */     if (this._pathClass.isAssignableFrom(rawType)) {
/* 37 */       return (JsonSerializer<?>)new NioPathSerializer();
/*    */     }
/* 39 */     return null;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\ext\Java7HandlersImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */