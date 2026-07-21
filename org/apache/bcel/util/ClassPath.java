/*     */ package org.apache.bcel.util;
/*     */ 
/*     */ import java.io.Closeable;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FilenameFilter;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.MalformedURLException;
/*     */ import java.net.URL;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Enumeration;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ import java.util.StringTokenizer;
/*     */ import java.util.Vector;
/*     */ import java.util.function.Function;
/*     */ import java.util.zip.ZipEntry;
/*     */ import java.util.zip.ZipFile;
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
/*     */ public class ClassPath
/*     */   implements Closeable
/*     */ {
/*     */   private static final FilenameFilter ARCHIVE_FILTER;
/*     */   private static final FilenameFilter MODULES_FILTER;
/*     */   
/*     */   private static abstract class AbstractPathEntry
/*     */     implements Closeable
/*     */   {
/*     */     private AbstractPathEntry() {}
/*     */     
/*     */     abstract ClassPath.ClassFile getClassFile(String param1String1, String param1String2);
/*     */     
/*     */     abstract URL getResource(String param1String);
/*     */     
/*     */     abstract InputStream getResourceAsStream(String param1String);
/*     */   }
/*     */   
/*     */   private static abstract class AbstractZip
/*     */     extends AbstractPathEntry
/*     */   {
/*     */     private final ZipFile zipFile;
/*     */     
/*     */     AbstractZip(ZipFile zipFile) {
/*  61 */       this.zipFile = Objects.<ZipFile>requireNonNull(zipFile, "zipFile");
/*     */     }
/*     */ 
/*     */     
/*     */     public void close() throws IOException {
/*  66 */       if (this.zipFile != null) {
/*  67 */         this.zipFile.close();
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     ClassPath.ClassFile getClassFile(String name, String suffix) {
/*  74 */       final ZipEntry entry = this.zipFile.getEntry(toEntryName(name, suffix));
/*     */       
/*  76 */       if (entry == null) {
/*  77 */         return null;
/*     */       }
/*     */       
/*  80 */       return new ClassPath.ClassFile()
/*     */         {
/*     */           public String getBase()
/*     */           {
/*  84 */             return ClassPath.AbstractZip.this.zipFile.getName();
/*     */           }
/*     */ 
/*     */           
/*     */           public InputStream getInputStream() throws IOException {
/*  89 */             return ClassPath.AbstractZip.this.zipFile.getInputStream(entry);
/*     */           }
/*     */ 
/*     */           
/*     */           public String getPath() {
/*  94 */             return entry.toString();
/*     */           }
/*     */ 
/*     */           
/*     */           public long getSize() {
/*  99 */             return entry.getSize();
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 104 */             return entry.getTime();
/*     */           }
/*     */         };
/*     */     }
/*     */ 
/*     */     
/*     */     URL getResource(String name) {
/* 111 */       ZipEntry entry = this.zipFile.getEntry(name);
/*     */       try {
/* 113 */         return (entry != null) ? new URL("jar:file:" + this.zipFile.getName() + "!/" + name) : null;
/* 114 */       } catch (MalformedURLException e) {
/* 115 */         return null;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     InputStream getResourceAsStream(String name) {
/* 121 */       ZipEntry entry = this.zipFile.getEntry(name);
/*     */       try {
/* 123 */         return (entry != null) ? this.zipFile.getInputStream(entry) : null;
/* 124 */       } catch (IOException e) {
/* 125 */         return null;
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String toString() {
/* 133 */       return this.zipFile.getName();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected abstract String toEntryName(String param1String1, String param1String2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static interface ClassFile
/*     */   {
/*     */     String getBase();
/*     */ 
/*     */ 
/*     */     
/*     */     InputStream getInputStream() throws IOException;
/*     */ 
/*     */ 
/*     */     
/*     */     String getPath();
/*     */ 
/*     */ 
/*     */     
/*     */     long getSize();
/*     */ 
/*     */ 
/*     */     
/*     */     long getTime();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static class Dir
/*     */     extends AbstractPathEntry
/*     */   {
/*     */     private final String dir;
/*     */ 
/*     */ 
/*     */     
/*     */     Dir(String d) {
/* 176 */       this.dir = d;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void close() throws IOException {}
/*     */ 
/*     */ 
/*     */     
/*     */     ClassPath.ClassFile getClassFile(String name, String suffix) {
/* 187 */       final File file = new File(this.dir + File.separatorChar + name.replace('.', File.separatorChar) + suffix);
/* 188 */       return file.exists() ? new ClassPath.ClassFile()
/*     */         {
/*     */           public String getBase()
/*     */           {
/* 192 */             return ClassPath.Dir.this.dir;
/*     */           }
/*     */ 
/*     */           
/*     */           public InputStream getInputStream() throws IOException {
/* 197 */             return new FileInputStream(file);
/*     */           }
/*     */ 
/*     */           
/*     */           public String getPath() {
/*     */             try {
/* 203 */               return file.getCanonicalPath();
/* 204 */             } catch (IOException e) {
/* 205 */               return null;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public long getSize() {
/* 211 */             return file.length();
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 216 */             return file.lastModified();
/*     */           }
/*     */         } : null;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     URL getResource(String name) {
/* 224 */       File file = toFile(name);
/*     */       try {
/* 226 */         return file.exists() ? file.toURI().toURL() : null;
/* 227 */       } catch (MalformedURLException e) {
/* 228 */         return null;
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     InputStream getResourceAsStream(String name) {
/* 235 */       File file = toFile(name);
/*     */       try {
/* 237 */         return file.exists() ? new FileInputStream(file) : null;
/* 238 */       } catch (IOException e) {
/* 239 */         return null;
/*     */       } 
/*     */     }
/*     */     
/*     */     private File toFile(String name) {
/* 244 */       return new File(this.dir + File.separatorChar + name.replace('/', File.separatorChar));
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 249 */       return this.dir;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Jar
/*     */     extends AbstractZip {
/*     */     Jar(ZipFile zip) {
/* 256 */       super(zip);
/*     */     }
/*     */ 
/*     */     
/*     */     protected String toEntryName(String name, String suffix) {
/* 261 */       return ClassPath.packageToFolder(name) + suffix;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class JrtModule
/*     */     extends AbstractPathEntry
/*     */   {
/*     */     private final Path modulePath;
/*     */     
/*     */     public JrtModule(Path modulePath) {
/* 271 */       this.modulePath = Objects.<Path>requireNonNull(modulePath, "modulePath");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void close() throws IOException {}
/*     */ 
/*     */ 
/*     */     
/*     */     ClassPath.ClassFile getClassFile(String name, String suffix) {
/* 282 */       final Path resolved = this.modulePath.resolve(ClassPath.packageToFolder(name) + suffix);
/* 283 */       if (Files.exists(resolved, new java.nio.file.LinkOption[0])) {
/* 284 */         return new ClassPath.ClassFile()
/*     */           {
/*     */             public String getBase()
/*     */             {
/* 288 */               return Objects.toString(resolved.getFileName(), null);
/*     */             }
/*     */ 
/*     */             
/*     */             public InputStream getInputStream() throws IOException {
/* 293 */               return Files.newInputStream(resolved, new java.nio.file.OpenOption[0]);
/*     */             }
/*     */ 
/*     */             
/*     */             public String getPath() {
/* 298 */               return resolved.toString();
/*     */             }
/*     */ 
/*     */             
/*     */             public long getSize() {
/*     */               try {
/* 304 */                 return Files.size(resolved);
/* 305 */               } catch (IOException e) {
/* 306 */                 return 0L;
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public long getTime() {
/*     */               try {
/* 313 */                 return Files.getLastModifiedTime(resolved, new java.nio.file.LinkOption[0]).toMillis();
/* 314 */               } catch (IOException e) {
/* 315 */                 return 0L;
/*     */               } 
/*     */             }
/*     */           };
/*     */       }
/* 320 */       return null;
/*     */     }
/*     */ 
/*     */     
/*     */     URL getResource(String name) {
/* 325 */       Path resovled = this.modulePath.resolve(name);
/*     */       try {
/* 327 */         return Files.exists(resovled, new java.nio.file.LinkOption[0]) ? new URL("jrt:" + this.modulePath + "/" + name) : null;
/* 328 */       } catch (MalformedURLException e) {
/* 329 */         return null;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     InputStream getResourceAsStream(String name) {
/*     */       try {
/* 336 */         return Files.newInputStream(this.modulePath.resolve(name), new java.nio.file.OpenOption[0]);
/* 337 */       } catch (IOException e) {
/* 338 */         return null;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 344 */       return this.modulePath.toString();
/*     */     }
/*     */   }
/*     */   
/*     */   private static class JrtModules
/*     */     extends AbstractPathEntry
/*     */   {
/*     */     private final ModularRuntimeImage modularRuntimeImage;
/*     */     private final ClassPath.JrtModule[] modules;
/*     */     
/*     */     public JrtModules(String path) throws IOException {
/* 355 */       this.modularRuntimeImage = new ModularRuntimeImage();
/* 356 */       this.modules = (ClassPath.JrtModule[])this.modularRuntimeImage.list(path).stream().map(JrtModule::new).toArray(x$0 -> new ClassPath.JrtModule[x$0]);
/*     */     }
/*     */ 
/*     */     
/*     */     public void close() throws IOException {
/* 361 */       if (this.modules != null)
/*     */       {
/* 363 */         for (ClassPath.JrtModule module : this.modules) {
/* 364 */           module.close();
/*     */         }
/*     */       }
/* 367 */       if (this.modularRuntimeImage != null) {
/* 368 */         this.modularRuntimeImage.close();
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     ClassPath.ClassFile getClassFile(String name, String suffix) {
/* 375 */       for (ClassPath.JrtModule module : this.modules) {
/* 376 */         ClassPath.ClassFile classFile = module.getClassFile(name, suffix);
/* 377 */         if (classFile != null) {
/* 378 */           return classFile;
/*     */         }
/*     */       } 
/* 381 */       return null;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     URL getResource(String name) {
/* 387 */       for (ClassPath.JrtModule module : this.modules) {
/* 388 */         URL url = module.getResource(name);
/* 389 */         if (url != null) {
/* 390 */           return url;
/*     */         }
/*     */       } 
/* 393 */       return null;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     InputStream getResourceAsStream(String name) {
/* 399 */       for (ClassPath.JrtModule module : this.modules) {
/* 400 */         InputStream inputStream = module.getResourceAsStream(name);
/* 401 */         if (inputStream != null) {
/* 402 */           return inputStream;
/*     */         }
/*     */       } 
/* 405 */       return null;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 410 */       return Arrays.toString((Object[])this.modules);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Module
/*     */     extends AbstractZip
/*     */   {
/*     */     Module(ZipFile zip) {
/* 418 */       super(zip);
/*     */     }
/*     */ 
/*     */     
/*     */     protected String toEntryName(String name, String suffix) {
/* 423 */       return "classes/" + ClassPath.packageToFolder(name) + suffix;
/*     */     }
/*     */   }
/*     */   
/*     */   static {
/* 428 */     ARCHIVE_FILTER = ((dir, name) -> {
/*     */         name = name.toLowerCase(Locale.ENGLISH);
/* 430 */         return (name.endsWith(".zip") || name.endsWith(".jar"));
/*     */       });
/*     */     
/* 433 */     MODULES_FILTER = ((dir, name) -> {
/*     */         name = name.toLowerCase(Locale.ENGLISH);
/*     */         return name.endsWith(".jmod");
/*     */       });
/*     */   }
/* 438 */   public static final ClassPath SYSTEM_CLASS_PATH = new ClassPath(getClassPath()); private final String classPath;
/*     */   
/*     */   private static void addJdkModules(String javaHome, List<String> list) {
/* 441 */     String modulesPath = System.getProperty("java.modules.path");
/* 442 */     if (modulesPath == null || modulesPath.trim().isEmpty())
/*     */     {
/* 444 */       modulesPath = javaHome + File.separator + "jmods";
/*     */     }
/* 446 */     File modulesDir = new File(modulesPath);
/* 447 */     if (modulesDir.exists()) {
/* 448 */       String[] modules = modulesDir.list(MODULES_FILTER);
/* 449 */       if (modules != null) {
/* 450 */         for (String module : modules) {
/* 451 */           list.add(modulesDir.getPath() + File.separatorChar + module);
/*     */         }
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private ClassPath parent;
/*     */   
/*     */   private final AbstractPathEntry[] paths;
/*     */ 
/*     */   
/*     */   public static String getClassPath() {
/* 465 */     String classPathProp = System.getProperty("java.class.path");
/* 466 */     String bootClassPathProp = System.getProperty("sun.boot.class.path");
/* 467 */     String extDirs = System.getProperty("java.ext.dirs");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 472 */     String javaHome = System.getProperty("java.home");
/* 473 */     List<String> list = new ArrayList<>();
/*     */ 
/*     */     
/* 476 */     Path modulesPath = Paths.get(javaHome, new String[0]).resolve("lib/modules");
/* 477 */     if (Files.exists(modulesPath, new java.nio.file.LinkOption[0]) && Files.isRegularFile(modulesPath, new java.nio.file.LinkOption[0])) {
/* 478 */       list.add(modulesPath.toAbsolutePath().toString());
/*     */     }
/*     */     
/* 481 */     addJdkModules(javaHome, list);
/*     */     
/* 483 */     getPathComponents(classPathProp, list);
/* 484 */     getPathComponents(bootClassPathProp, list);
/* 485 */     List<String> dirs = new ArrayList<>();
/* 486 */     getPathComponents(extDirs, dirs);
/* 487 */     for (String d : dirs) {
/* 488 */       File extDir = new File(d);
/* 489 */       String[] extensions = extDir.list(ARCHIVE_FILTER);
/* 490 */       if (extensions != null) {
/* 491 */         for (String extension : extensions) {
/* 492 */           list.add(extDir.getPath() + File.separatorChar + extension);
/*     */         }
/*     */       }
/*     */     } 
/*     */     
/* 497 */     StringBuilder buf = new StringBuilder();
/* 498 */     String separator = "";
/* 499 */     for (String path : list) {
/* 500 */       buf.append(separator);
/* 501 */       separator = File.pathSeparator;
/* 502 */       buf.append(path);
/*     */     } 
/* 504 */     return buf.toString().intern();
/*     */   }
/*     */   
/*     */   private static void getPathComponents(String path, List<String> list) {
/* 508 */     if (path != null) {
/* 509 */       StringTokenizer tokenizer = new StringTokenizer(path, File.pathSeparator);
/* 510 */       while (tokenizer.hasMoreTokens()) {
/* 511 */         String name = tokenizer.nextToken();
/* 512 */         File file = new File(name);
/* 513 */         if (file.exists()) {
/* 514 */           list.add(name);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   static String packageToFolder(String name) {
/* 521 */     return name.replace('.', '/');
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
/*     */   
/*     */   @Deprecated
/*     */   public ClassPath() {
/* 537 */     this(getClassPath());
/*     */   }
/*     */   
/*     */   public ClassPath(ClassPath parent, String classPath) {
/* 541 */     this(classPath);
/* 542 */     this.parent = parent;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassPath(String classPath) {
/* 552 */     this.classPath = classPath;
/* 553 */     List<AbstractPathEntry> list = new ArrayList<>();
/* 554 */     for (StringTokenizer tokenizer = new StringTokenizer(classPath, File.pathSeparator); tokenizer.hasMoreTokens(); ) {
/* 555 */       String path = tokenizer.nextToken();
/* 556 */       if (!path.isEmpty()) {
/* 557 */         File file = new File(path);
/*     */         try {
/* 559 */           if (file.exists()) {
/* 560 */             if (file.isDirectory()) {
/* 561 */               list.add(new Dir(path)); continue;
/* 562 */             }  if (path.endsWith(".jmod")) {
/* 563 */               list.add(new Module(new ZipFile(file))); continue;
/* 564 */             }  if (path.endsWith(ModularRuntimeImage.MODULES_PATH)) {
/* 565 */               list.add(new JrtModules(ModularRuntimeImage.MODULES_PATH)); continue;
/*     */             } 
/* 567 */             list.add(new Jar(new ZipFile(file)));
/*     */           }
/*     */         
/* 570 */         } catch (IOException e) {
/* 571 */           if (path.endsWith(".zip") || path.endsWith(".jar")) {
/* 572 */             System.err.println("CLASSPATH component " + file + ": " + e);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/* 577 */     this.paths = new AbstractPathEntry[list.size()];
/* 578 */     list.toArray(this.paths);
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() throws IOException {
/* 583 */     if (this.paths != null) {
/* 584 */       for (AbstractPathEntry path : this.paths) {
/* 585 */         path.close();
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 593 */     if (o instanceof ClassPath) {
/* 594 */       ClassPath cp = (ClassPath)o;
/* 595 */       return this.classPath.equals(cp.toString());
/*     */     } 
/* 597 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] getBytes(String name) throws IOException {
/* 606 */     return getBytes(name, ".class");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] getBytes(String name, String suffix) throws IOException {
/* 616 */     DataInputStream dis = null;
/* 617 */     try (InputStream inputStream = getInputStream(name, suffix)) {
/* 618 */       if (inputStream == null) {
/* 619 */         throw new IOException("Couldn't find: " + name + suffix);
/*     */       }
/* 621 */       dis = new DataInputStream(inputStream);
/* 622 */       byte[] bytes = new byte[inputStream.available()];
/* 623 */       dis.readFully(bytes);
/* 624 */       return bytes;
/*     */     } finally {
/* 626 */       if (dis != null) {
/* 627 */         dis.close();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassFile getClassFile(String name) throws IOException {
/* 638 */     return getClassFile(name, ".class");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassFile getClassFile(String name, String suffix) throws IOException {
/* 648 */     ClassFile cf = null;
/*     */     
/* 650 */     if (this.parent != null) {
/* 651 */       cf = this.parent.getClassFileInternal(name, suffix);
/*     */     }
/*     */     
/* 654 */     if (cf == null) {
/* 655 */       cf = getClassFileInternal(name, suffix);
/*     */     }
/*     */     
/* 658 */     if (cf != null) {
/* 659 */       return cf;
/*     */     }
/*     */     
/* 662 */     throw new IOException("Couldn't find: " + name + suffix);
/*     */   }
/*     */   
/*     */   private ClassFile getClassFileInternal(String name, String suffix) {
/* 666 */     for (AbstractPathEntry path : this.paths) {
/* 667 */       ClassFile cf = path.getClassFile(name, suffix);
/* 668 */       if (cf != null) {
/* 669 */         return cf;
/*     */       }
/*     */     } 
/* 672 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream getInputStream(String name) throws IOException {
/* 681 */     return getInputStream(packageToFolder(name), ".class");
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
/*     */   public InputStream getInputStream(String name, String suffix) throws IOException {
/* 693 */     InputStream inputStream = null;
/*     */     try {
/* 695 */       inputStream = getClass().getClassLoader().getResourceAsStream(name + suffix);
/* 696 */     } catch (Exception exception) {}
/*     */ 
/*     */     
/* 699 */     if (inputStream != null) {
/* 700 */       return inputStream;
/*     */     }
/* 702 */     return getClassFile(name, suffix).getInputStream();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPath(String name) throws IOException {
/* 711 */     int index = name.lastIndexOf('.');
/* 712 */     String suffix = "";
/* 713 */     if (index > 0) {
/* 714 */       suffix = name.substring(index);
/* 715 */       name = name.substring(0, index);
/*     */     } 
/* 717 */     return getPath(name, suffix);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPath(String name, String suffix) throws IOException {
/* 727 */     return getClassFile(name, suffix).getPath();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URL getResource(String name) {
/* 736 */     for (AbstractPathEntry path : this.paths) {
/*     */       URL url;
/* 738 */       if ((url = path.getResource(name)) != null) {
/* 739 */         return url;
/*     */       }
/*     */     } 
/* 742 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream getResourceAsStream(String name) {
/* 751 */     for (AbstractPathEntry path : this.paths) {
/*     */       InputStream is;
/* 753 */       if ((is = path.getResourceAsStream(name)) != null) {
/* 754 */         return is;
/*     */       }
/*     */     } 
/* 757 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Enumeration<URL> getResources(String name) {
/* 766 */     Vector<URL> results = new Vector<>();
/* 767 */     for (AbstractPathEntry path : this.paths) {
/*     */       URL url;
/* 769 */       if ((url = path.getResource(name)) != null) {
/* 770 */         results.add(url);
/*     */       }
/*     */     } 
/* 773 */     return results.elements();
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 778 */     if (this.parent != null) {
/* 779 */       return this.classPath.hashCode() + this.parent.hashCode();
/*     */     }
/* 781 */     return this.classPath.hashCode();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 789 */     if (this.parent != null) {
/* 790 */       return this.parent + File.pathSeparator + this.classPath;
/*     */     }
/* 792 */     return this.classPath;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\ClassPath.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */