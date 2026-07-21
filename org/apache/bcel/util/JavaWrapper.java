/*     */ package org.apache.bcel.util;
/*     */ 
/*     */ import java.lang.reflect.Method;
/*     */ import java.lang.reflect.Modifier;
/*     */ import org.apache.commons.lang3.StringUtils;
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
/*     */ public class JavaWrapper
/*     */ {
/*     */   private final java.lang.ClassLoader loader;
/*     */   
/*     */   private static java.lang.ClassLoader getClassLoader() {
/*  47 */     String s = System.getProperty("bcel.classloader");
/*  48 */     if (StringUtils.isEmpty(s)) {
/*  49 */       throw new IllegalStateException("The property 'bcel.classloader' must be defined");
/*     */     }
/*     */     try {
/*  52 */       return (java.lang.ClassLoader)Class.forName(s).newInstance();
/*  53 */     } catch (Exception e) {
/*  54 */       throw new IllegalStateException(e.toString(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void main(String[] argv) throws Exception {
/*  65 */     if (argv.length == 0) {
/*  66 */       System.out.println("Missing class name.");
/*     */       return;
/*     */     } 
/*  69 */     String className = argv[0];
/*  70 */     String[] newArgv = new String[argv.length - 1];
/*  71 */     System.arraycopy(argv, 1, newArgv, 0, newArgv.length);
/*  72 */     (new JavaWrapper()).runMain(className, newArgv);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public JavaWrapper() {
/*  78 */     this(getClassLoader());
/*     */   }
/*     */   
/*     */   public JavaWrapper(java.lang.ClassLoader loader) {
/*  82 */     this.loader = loader;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void runMain(String className, String[] argv) throws ClassNotFoundException {
/*  92 */     Class<?> cl = this.loader.loadClass(className);
/*  93 */     Method method = null;
/*     */     try {
/*  95 */       method = cl.getMethod("main", new Class[] { argv.getClass() });
/*     */ 
/*     */ 
/*     */       
/*  99 */       int m = method.getModifiers();
/* 100 */       Class<?> r = method.getReturnType();
/* 101 */       if (!Modifier.isPublic(m) || !Modifier.isStatic(m) || Modifier.isAbstract(m) || r != void.class) {
/* 102 */         throw new NoSuchMethodException();
/*     */       }
/* 104 */     } catch (NoSuchMethodException no) {
/* 105 */       System.out.println("In class " + className + ": public static void main(String[] argv) is not defined");
/*     */       return;
/*     */     } 
/*     */     try {
/* 109 */       method.invoke(null, (Object[])argv);
/* 110 */     } catch (Exception ex) {
/* 111 */       ex.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\JavaWrapper.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */