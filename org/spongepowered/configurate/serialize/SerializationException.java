/*     */ package org.spongepowered.configurate.serialize;
/*     */ 
/*     */ import java.lang.reflect.Type;
/*     */ import org.spongepowered.configurate.ConfigurateException;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.NodePath;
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
/*     */ 
/*     */ 
/*     */ public class SerializationException
/*     */   extends ConfigurateException
/*     */ {
/*     */   public static final long serialVersionUID = -910568375387191784L;
/*     */   private transient Type expectedType;
/*     */   
/*     */   public SerializationException() {}
/*     */   
/*     */   public SerializationException(String message) {
/*  51 */     super(message);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SerializationException(Throwable cause) {
/*  61 */     super(cause);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SerializationException(Type expectedType, String message) {
/*  72 */     super(message);
/*  73 */     this.expectedType = expectedType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SerializationException(Type expectedType, Throwable cause) {
/*  84 */     super(cause);
/*  85 */     this.expectedType = expectedType;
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
/*     */   public SerializationException(Type expectedType, String message, Throwable cause) {
/*  97 */     super(message, cause);
/*  98 */     this.expectedType = expectedType;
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
/*     */   public SerializationException(ConfigurationNode node, Type expectedType, String message) {
/* 110 */     this(node, expectedType, message, (Throwable)null);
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
/*     */   public SerializationException(ConfigurationNode node, Type expectedType, Throwable cause) {
/* 122 */     this(node, expectedType, (String)null, cause);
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
/*     */   public SerializationException(ConfigurationNode node, Type expectedType, String message, Throwable cause) {
/* 136 */     super(node, message, cause);
/* 137 */     this.expectedType = expectedType;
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
/*     */   public SerializationException(NodePath path, Type expectedType, String message) {
/* 149 */     super(path, message, null);
/*     */     
/* 151 */     this.expectedType = expectedType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type expectedType() {
/* 161 */     return this.expectedType;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMessage() {
/* 166 */     if (this.expectedType == null) {
/* 167 */       return super.getMessage();
/*     */     }
/* 169 */     return path() + " of type " + this.expectedType.getTypeName() + ": " + rawMessage();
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
/*     */   public void initType(Type type) {
/* 182 */     if (this.expectedType == null)
/* 183 */       this.expectedType = type; 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\SerializationException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */