/*     */ package com.github.luben.zstd.util;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.security.AccessController;
/*     */ import java.security.PrivilegedAction;
/*     */ 
/*     */ public enum Native {
/*     */   private static final String nativePathOverride = "ZstdNativePath";
/*     */   private static final String libnameShort = "zstd-jni-1.5.5-4";
/*     */   private static final String libname = "libzstd-jni-1.5.5-4";
/*     */   private static final String errorMsg;
/*     */   private static boolean loaded;
/*     */   
/*     */   static {
/*  18 */     errorMsg = "Unsupported OS/arch, cannot find " + resourceName() + " or load " + "zstd-jni-1.5.5-4" + " from system libraries. Please try building from source the jar or providing " + "libzstd-jni-1.5.5-4" + " in your system.";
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
/*  50 */     loaded = false;
/*     */   }
/*     */   private static String osName() { String str = System.getProperty("os.name").toLowerCase().replace(' ', '_');
/*     */     if (str.startsWith("win"))
/*     */       return "win"; 
/*     */     if (str.startsWith("mac"))
/*     */       return "darwin"; 
/*     */     return str; } private static String osArch() {
/*     */     return System.getProperty("os.arch");
/*  59 */   } public static synchronized void assumeLoaded() { loaded = true; }
/*     */   private static String libExtension() { if (osName().contains("os_x") || osName().contains("darwin"))
/*     */       return "dylib";  if (osName().contains("win"))
/*     */       return "dll";  return "so"; }
/*  63 */   private static String resourceName() { return "/" + osName() + "/" + osArch() + "/" + "libzstd-jni-1.5.5-4" + "." + libExtension(); } public static synchronized boolean isLoaded() { return loaded; }
/*     */ 
/*     */   
/*     */   private static void loadLibrary(final String libName) {
/*  67 */     AccessController.doPrivileged(new PrivilegedAction<Void>() {
/*     */           public Void run() {
/*  69 */             System.loadLibrary(libName);
/*  70 */             return null;
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   private static void loadLibraryFile(final String libFileName) {
/*  76 */     AccessController.doPrivileged(new PrivilegedAction<Void>() {
/*     */           public Void run() {
/*  78 */             System.load(libFileName);
/*  79 */             return null;
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public static synchronized void load() {
/*  85 */     load(null);
/*     */   }
/*     */   
/*     */   public static synchronized void load(File paramFile) {
/*  89 */     if (loaded) {
/*     */       return;
/*     */     }
/*  92 */     String str1 = resourceName();
/*     */     
/*  94 */     String str2 = System.getProperty("ZstdNativePath");
/*  95 */     if (str2 != null) {
/*     */       
/*  97 */       loadLibraryFile(str2);
/*  98 */       loaded = true;
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*     */     try {
/* 104 */       Class.forName("org.osgi.framework.BundleEvent");
/* 105 */       loadLibrary("libzstd-jni-1.5.5-4");
/* 106 */       loaded = true;
/*     */       return;
/* 108 */     } catch (Throwable throwable) {
/*     */ 
/*     */ 
/*     */       
/* 112 */       InputStream inputStream = Native.class.getResourceAsStream(str1);
/* 113 */       if (inputStream == null) {
/*     */         
/*     */         try {
/*     */           
/* 117 */           loadLibrary("zstd-jni-1.5.5-4");
/* 118 */           loaded = true;
/*     */           return;
/* 120 */         } catch (UnsatisfiedLinkError unsatisfiedLinkError1) {
/* 121 */           UnsatisfiedLinkError unsatisfiedLinkError2 = new UnsatisfiedLinkError(unsatisfiedLinkError1.getMessage() + "\n" + errorMsg);
/* 122 */           unsatisfiedLinkError2.setStackTrace(unsatisfiedLinkError1.getStackTrace());
/* 123 */           throw unsatisfiedLinkError2;
/*     */         } 
/*     */       }
/* 126 */       File file = null;
/* 127 */       FileOutputStream fileOutputStream = null;
/*     */       try {
/* 129 */         file = File.createTempFile("libzstd-jni-1.5.5-4", "." + libExtension(), paramFile);
/*     */         
/* 131 */         file.deleteOnExit();
/*     */         
/* 133 */         fileOutputStream = new FileOutputStream(file);
/* 134 */         byte[] arrayOfByte = new byte[4096];
/*     */         while (true) {
/* 136 */           int i = inputStream.read(arrayOfByte);
/* 137 */           if (i == -1) {
/*     */             break;
/*     */           }
/* 140 */           fileOutputStream.write(arrayOfByte, 0, i);
/*     */         } 
/*     */         try {
/* 143 */           fileOutputStream.flush();
/* 144 */           fileOutputStream.close();
/* 145 */           fileOutputStream = null;
/* 146 */         } catch (IOException iOException) {}
/*     */ 
/*     */         
/*     */         try {
/* 150 */           loadLibraryFile(file.getAbsolutePath());
/* 151 */         } catch (UnsatisfiedLinkError unsatisfiedLinkError) {
/*     */           
/*     */           try {
/* 154 */             loadLibrary("zstd-jni-1.5.5-4");
/* 155 */           } catch (UnsatisfiedLinkError unsatisfiedLinkError1) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 160 */             UnsatisfiedLinkError unsatisfiedLinkError2 = new UnsatisfiedLinkError(unsatisfiedLinkError.getMessage() + "\n" + unsatisfiedLinkError1.getMessage() + "\n" + errorMsg);
/*     */             
/* 162 */             unsatisfiedLinkError2.setStackTrace(unsatisfiedLinkError1.getStackTrace());
/* 163 */             throw unsatisfiedLinkError2;
/*     */           } 
/*     */         } 
/* 166 */         loaded = true;
/* 167 */       } catch (IOException iOException) {
/*     */ 
/*     */         
/* 170 */         ExceptionInInitializerError exceptionInInitializerError = new ExceptionInInitializerError("Cannot unpack libzstd-jni-1.5.5-4: " + iOException.getMessage());
/* 171 */         exceptionInInitializerError.setStackTrace(iOException.getStackTrace());
/* 172 */         throw exceptionInInitializerError;
/*     */       } finally {
/*     */         try {
/* 175 */           inputStream.close();
/* 176 */           if (fileOutputStream != null) {
/* 177 */             fileOutputStream.close();
/*     */           }
/* 179 */           if (file != null && file.exists()) {
/* 180 */             file.delete();
/*     */           }
/* 182 */         } catch (IOException iOException) {}
/*     */       } 
/*     */       return;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zst\\util\Native.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */