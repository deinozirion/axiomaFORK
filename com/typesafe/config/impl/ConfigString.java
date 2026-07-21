/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import com.typesafe.config.ConfigOrigin;
/*    */ import com.typesafe.config.ConfigRenderOptions;
/*    */ import com.typesafe.config.ConfigValueType;
/*    */ import java.io.ObjectStreamException;
/*    */ import java.io.Serializable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ abstract class ConfigString
/*    */   extends AbstractConfigValue
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 2L;
/*    */   protected final String value;
/*    */   
/*    */   protected ConfigString(ConfigOrigin origin, String value) {
/* 20 */     super(origin);
/* 21 */     this.value = value;
/*    */   }
/*    */   
/*    */   static final class Quoted
/*    */     extends ConfigString {
/*    */     Quoted(ConfigOrigin origin, String value) {
/* 27 */       super(origin, value);
/*    */     }
/*    */     
/*    */     protected Quoted newCopy(ConfigOrigin origin) {
/* 31 */       return new Quoted(origin, this.value);
/*    */     }
/*    */     
/*    */     private Object writeReplace() throws ObjectStreamException {
/* 35 */       return new SerializedConfigValue(this);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static final class Unquoted
/*    */     extends ConfigString
/*    */   {
/*    */     Unquoted(ConfigOrigin origin, String value) {
/* 50 */       super(origin, value);
/*    */     }
/*    */     
/*    */     protected Unquoted newCopy(ConfigOrigin origin) {
/* 54 */       return new Unquoted(origin, this.value);
/*    */     }
/*    */     
/*    */     private Object writeReplace() throws ObjectStreamException {
/* 58 */       return new SerializedConfigValue(this);
/*    */     }
/*    */   }
/*    */   
/*    */   boolean wasQuoted() {
/* 63 */     return this instanceof Quoted;
/*    */   }
/*    */ 
/*    */   
/*    */   public ConfigValueType valueType() {
/* 68 */     return ConfigValueType.STRING;
/*    */   }
/*    */ 
/*    */   
/*    */   public String unwrapped() {
/* 73 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   String transformToString() {
/* 78 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void render(StringBuilder sb, int indent, boolean atRoot, ConfigRenderOptions options) {
/*    */     String rendered;
/* 84 */     if (options.getJson()) {
/* 85 */       rendered = ConfigImplUtil.renderJsonString(this.value);
/*    */     } else {
/* 87 */       rendered = ConfigImplUtil.renderStringUnquotedIfPossible(this.value);
/* 88 */     }  sb.append(rendered);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigString.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */