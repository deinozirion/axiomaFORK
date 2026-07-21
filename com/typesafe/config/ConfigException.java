/*     */ package com.typesafe.config;
/*     */ 
/*     */ import com.typesafe.config.impl.ConfigImplUtil;
/*     */ import java.io.IOException;
/*     */ import java.io.ObjectInputStream;
/*     */ import java.io.ObjectOutputStream;
/*     */ import java.io.Serializable;
/*     */ import java.lang.reflect.Field;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class ConfigException
/*     */   extends RuntimeException
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private final transient ConfigOrigin origin;
/*     */   
/*     */   protected ConfigException(ConfigOrigin origin, String message, Throwable cause) {
/*  23 */     super(origin.description() + ": " + message, cause);
/*  24 */     this.origin = origin;
/*     */   }
/*     */   
/*     */   protected ConfigException(ConfigOrigin origin, String message) {
/*  28 */     this(origin.description() + ": " + message, (Throwable)null);
/*     */   }
/*     */   
/*     */   protected ConfigException(String message, Throwable cause) {
/*  32 */     super(message, cause);
/*  33 */     this.origin = null;
/*     */   }
/*     */   
/*     */   protected ConfigException(String message) {
/*  37 */     this(message, (Throwable)null);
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
/*     */   public ConfigOrigin origin() {
/*  50 */     return this.origin;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void writeObject(ObjectOutputStream out) throws IOException {
/*  57 */     out.defaultWriteObject();
/*  58 */     ConfigImplUtil.writeOrigin(out, this.origin);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> void setOriginField(T hasOriginField, Class<T> clazz, ConfigOrigin origin) throws IOException {
/*     */     Field f;
/*     */     try {
/*  67 */       f = clazz.getDeclaredField("origin");
/*  68 */     } catch (NoSuchFieldException e) {
/*  69 */       throw new IOException(clazz.getSimpleName() + " has no origin field?", e);
/*  70 */     } catch (SecurityException e) {
/*  71 */       throw new IOException("unable to fill out origin field in " + clazz
/*  72 */           .getSimpleName(), e);
/*     */     } 
/*  74 */     f.setAccessible(true);
/*     */     try {
/*  76 */       f.set(hasOriginField, origin);
/*  77 */     } catch (IllegalArgumentException e) {
/*  78 */       throw new IOException("unable to set origin field", e);
/*  79 */     } catch (IllegalAccessException e) {
/*  80 */       throw new IOException("unable to set origin field", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
/*  86 */     in.defaultReadObject();
/*  87 */     ConfigOrigin origin = ConfigImplUtil.readOrigin(in);
/*  88 */     setOriginField(this, ConfigException.class, origin);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class WrongType
/*     */     extends ConfigException
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */ 
/*     */     
/*     */     public WrongType(ConfigOrigin origin, String path, String expected, String actual, Throwable cause) {
/* 101 */       super(origin, path + " has type " + actual + " rather than " + expected, cause);
/*     */     }
/*     */     
/*     */     public WrongType(ConfigOrigin origin, String path, String expected, String actual) {
/* 105 */       this(origin, path, expected, actual, null);
/*     */     }
/*     */     
/*     */     public WrongType(ConfigOrigin origin, String message, Throwable cause) {
/* 109 */       super(origin, message, cause);
/*     */     }
/*     */     
/*     */     public WrongType(ConfigOrigin origin, String message) {
/* 113 */       super(origin, message, null);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Missing
/*     */     extends ConfigException
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */     
/*     */     public Missing(String path, Throwable cause) {
/* 125 */       super("No configuration setting found for key '" + path + "'", cause);
/*     */     }
/*     */ 
/*     */     
/*     */     public Missing(ConfigOrigin origin, String path) {
/* 130 */       this(origin, "No configuration setting found for key '" + path + "'", null);
/*     */     }
/*     */     
/*     */     public Missing(String path) {
/* 134 */       this(path, (Throwable)null);
/*     */     }
/*     */     
/*     */     protected Missing(ConfigOrigin origin, String message, Throwable cause) {
/* 138 */       super(origin, message, cause);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Null
/*     */     extends Missing
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */     
/*     */     private static String makeMessage(String path, String expected) {
/* 151 */       if (expected != null) {
/* 152 */         return "Configuration key '" + path + "' is set to null but expected " + expected;
/*     */       }
/*     */       
/* 155 */       return "Configuration key '" + path + "' is null";
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Null(ConfigOrigin origin, String path, String expected, Throwable cause) {
/* 161 */       super(origin, makeMessage(path, expected), cause);
/*     */     }
/*     */     
/*     */     public Null(ConfigOrigin origin, String path, String expected) {
/* 165 */       this(origin, path, expected, null);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class BadValue
/*     */     extends ConfigException
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */ 
/*     */     
/*     */     public BadValue(ConfigOrigin origin, String path, String message, Throwable cause) {
/* 180 */       super(origin, "Invalid value at '" + path + "': " + message, cause);
/*     */     }
/*     */     
/*     */     public BadValue(ConfigOrigin origin, String path, String message) {
/* 184 */       this(origin, path, message, null);
/*     */     }
/*     */     
/*     */     public BadValue(String path, String message, Throwable cause) {
/* 188 */       super("Invalid value at '" + path + "': " + message, cause);
/*     */     }
/*     */     
/*     */     public BadValue(String path, String message) {
/* 192 */       this(path, message, (Throwable)null);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class BadPath
/*     */     extends ConfigException
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */ 
/*     */     
/*     */     public BadPath(ConfigOrigin origin, String path, String message, Throwable cause) {
/* 206 */       super(origin, (path != null) ? ("Invalid path '" + path + "': " + message) : message, cause);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public BadPath(ConfigOrigin origin, String path, String message) {
/* 212 */       this(origin, path, message, null);
/*     */     }
/*     */     
/*     */     public BadPath(String path, String message, Throwable cause) {
/* 216 */       super((path != null) ? ("Invalid path '" + path + "': " + message) : message, cause);
/*     */     }
/*     */ 
/*     */     
/*     */     public BadPath(String path, String message) {
/* 221 */       this(path, message, (Throwable)null);
/*     */     }
/*     */     
/*     */     public BadPath(ConfigOrigin origin, String message) {
/* 225 */       this(origin, (String)null, message);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class BugOrBroken
/*     */     extends ConfigException
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */ 
/*     */     
/*     */     public BugOrBroken(String message, Throwable cause) {
/* 240 */       super(message, cause);
/*     */     }
/*     */     
/*     */     public BugOrBroken(String message) {
/* 244 */       this(message, null);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class IO
/*     */     extends ConfigException
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */     
/*     */     public IO(ConfigOrigin origin, String message, Throwable cause) {
/* 256 */       super(origin, message, cause);
/*     */     }
/*     */     
/*     */     public IO(ConfigOrigin origin, String message) {
/* 260 */       this(origin, message, null);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Parse
/*     */     extends ConfigException
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */     
/*     */     public Parse(ConfigOrigin origin, String message, Throwable cause) {
/* 272 */       super(origin, message, cause);
/*     */     }
/*     */     
/*     */     public Parse(ConfigOrigin origin, String message) {
/* 276 */       this(origin, message, null);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class UnresolvedSubstitution
/*     */     extends Parse
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */     
/*     */     private final String detail;
/*     */ 
/*     */     
/*     */     public UnresolvedSubstitution(ConfigOrigin origin, String detail, Throwable cause) {
/* 290 */       super(origin, "Could not resolve substitution to a value: " + detail, cause);
/* 291 */       this.detail = detail;
/*     */     }
/*     */     
/*     */     public UnresolvedSubstitution(ConfigOrigin origin, String detail) {
/* 295 */       this(origin, detail, (Throwable)null);
/*     */     }
/*     */     
/*     */     private UnresolvedSubstitution(UnresolvedSubstitution wrapped, ConfigOrigin origin, String message) {
/* 299 */       super(origin, message, wrapped);
/* 300 */       this.detail = wrapped.detail;
/*     */     }
/*     */     
/*     */     public UnresolvedSubstitution addExtraDetail(String extra) {
/* 304 */       return new UnresolvedSubstitution(this, origin(), String.format(extra, new Object[] { this.detail }));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class NotResolved
/*     */     extends BugOrBroken
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public NotResolved(String message, Throwable cause) {
/* 320 */       super(message, cause);
/*     */     }
/*     */     
/*     */     public NotResolved(String message) {
/* 324 */       this(message, null);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ValidationProblem
/*     */     implements Serializable
/*     */   {
/*     */     private final String path;
/*     */     
/*     */     private final transient ConfigOrigin origin;
/*     */     
/*     */     private final String problem;
/*     */ 
/*     */     
/*     */     public ValidationProblem(String path, ConfigOrigin origin, String problem) {
/* 340 */       this.path = path;
/* 341 */       this.origin = origin;
/* 342 */       this.problem = problem;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String path() {
/* 350 */       return this.path;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ConfigOrigin origin() {
/* 359 */       return this.origin;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String problem() {
/* 367 */       return this.problem;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private void writeObject(ObjectOutputStream out) throws IOException {
/* 373 */       out.defaultWriteObject();
/* 374 */       ConfigImplUtil.writeOrigin(out, this.origin);
/*     */     }
/*     */ 
/*     */     
/*     */     private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
/* 379 */       in.defaultReadObject();
/* 380 */       ConfigOrigin origin = ConfigImplUtil.readOrigin(in);
/* 381 */       ConfigException.setOriginField((T)this, (Class)ValidationProblem.class, origin);
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 386 */       return "ValidationProblem(" + this.path + "," + this.origin + "," + this.problem + ")";
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class ValidationFailed
/*     */     extends ConfigException
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */     
/*     */     private final Iterable<ConfigException.ValidationProblem> problems;
/*     */ 
/*     */     
/*     */     public ValidationFailed(Iterable<ConfigException.ValidationProblem> problems) {
/* 402 */       super(makeMessage(problems), (Throwable)null);
/* 403 */       this.problems = problems;
/*     */     }
/*     */     
/*     */     public Iterable<ConfigException.ValidationProblem> problems() {
/* 407 */       return this.problems;
/*     */     }
/*     */     
/*     */     private static String makeMessage(Iterable<ConfigException.ValidationProblem> problems) {
/* 411 */       StringBuilder sb = new StringBuilder();
/* 412 */       for (ConfigException.ValidationProblem p : problems) {
/* 413 */         sb.append(p.origin().description());
/* 414 */         sb.append(": ");
/* 415 */         sb.append(p.path());
/* 416 */         sb.append(": ");
/* 417 */         sb.append(p.problem());
/* 418 */         sb.append(", ");
/*     */       } 
/* 420 */       if (sb.length() == 0) {
/* 421 */         throw new ConfigException.BugOrBroken("ValidationFailed must have a non-empty list of problems");
/*     */       }
/* 423 */       sb.setLength(sb.length() - 2);
/*     */       
/* 425 */       return sb.toString();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class BadBean
/*     */     extends BugOrBroken
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */     
/*     */     public BadBean(String message, Throwable cause) {
/* 437 */       super(message, cause);
/*     */     }
/*     */     
/*     */     public BadBean(String message) {
/* 441 */       this(message, null);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Generic
/*     */     extends ConfigException
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */     
/*     */     public Generic(String message, Throwable cause) {
/* 452 */       super(message, cause);
/*     */     }
/*     */     
/*     */     public Generic(String message) {
/* 456 */       this(message, null);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\ConfigException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */