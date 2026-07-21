/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Supplier;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ConfigurateException
/*     */   extends IOException
/*     */ {
/*     */   private static final long serialVersionUID = 1635526451813128733L;
/*     */   private Supplier<NodePath> path;
/*     */   
/*     */   public static ConfigurateException wrap(ConfigurationNode source, IOException ex) {
/*  51 */     if (ex instanceof ConfigurateException) {
/*  52 */       return (ConfigurateException)ex;
/*     */     }
/*  54 */     return new ConfigurateException(source, ex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigurateException() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigurateException(String message) {
/*  74 */     super(message);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigurateException(Throwable cause) {
/*  84 */     super(cause);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigurateException(String message, Throwable cause) {
/*  95 */     super(message, cause);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigurateException(ConfigurationNode pos, String message) {
/* 106 */     super(message);
/* 107 */     Objects.requireNonNull(pos); this.path = pos::path;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigurateException(ConfigurationNode pos, Throwable cause) {
/* 118 */     super(cause);
/* 119 */     Objects.requireNonNull(pos); this.path = pos::path;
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
/*     */   public ConfigurateException(ConfigurationNode pos, String message, Throwable cause) {
/* 131 */     super(message, cause);
/* 132 */     Objects.requireNonNull(pos); this.path = pos::path;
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
/*     */   public ConfigurateException(NodePath path, String message, Throwable cause) {
/* 144 */     super(message, cause);
/* 145 */     this.path = (() -> path);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NodePath path() {
/* 155 */     Supplier<NodePath> path = this.path;
/* 156 */     return (path == null) ? NodePath.path() : path.get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initPath(Supplier<NodePath> path) {
/* 166 */     if (this.path == null) {
/* 167 */       this.path = path;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String rawMessage() {
/* 178 */     return super.getMessage();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMessage() {
/* 189 */     return path().toString() + ": " + super.getMessage();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\ConfigurateException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */