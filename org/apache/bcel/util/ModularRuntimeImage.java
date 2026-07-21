/*     */ package org.apache.bcel.util;
/*     */ 
/*     */ import java.io.Closeable;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.net.URI;
/*     */ import java.net.URL;
/*     */ import java.net.URLClassLoader;
/*     */ import java.nio.file.DirectoryStream;
/*     */ import java.nio.file.FileSystem;
/*     */ import java.nio.file.FileSystems;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Map;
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
/*     */ public class ModularRuntimeImage
/*     */   implements Closeable
/*     */ {
/*  43 */   static final String MODULES_PATH = File.separator + "modules";
/*  44 */   static final String PACKAGES_PATH = File.separator + "packages";
/*     */ 
/*     */   
/*     */   private final URLClassLoader classLoader;
/*     */ 
/*     */   
/*     */   private final FileSystem fileSystem;
/*     */ 
/*     */   
/*     */   public ModularRuntimeImage() {
/*  54 */     this(null, FileSystems.getFileSystem(URI.create("jrt:/")));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModularRuntimeImage(String javaHome) throws IOException {
/*  65 */     Map<String, ?> emptyMap = Collections.emptyMap();
/*  66 */     Path jrePath = Paths.get(javaHome, new String[0]);
/*  67 */     Path jrtFsPath = jrePath.resolve("lib").resolve("jrt-fs.jar");
/*  68 */     this.classLoader = URLClassLoader.newInstance(new URL[] { jrtFsPath.toUri().toURL() });
/*  69 */     this.fileSystem = FileSystems.newFileSystem(URI.create("jrt:/"), emptyMap, this.classLoader);
/*     */   }
/*     */   
/*     */   private ModularRuntimeImage(URLClassLoader cl, FileSystem fs) {
/*  73 */     this.classLoader = cl;
/*  74 */     this.fileSystem = fs;
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() throws IOException {
/*  79 */     if (this.classLoader != null) {
/*  80 */       this.classLoader.close();
/*     */     }
/*  82 */     if (this.fileSystem != null) {
/*  83 */       this.fileSystem.close();
/*     */     }
/*     */   }
/*     */   
/*     */   public FileSystem getFileSystem() {
/*  88 */     return this.fileSystem;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Path> list(Path dirPath) throws IOException {
/*  99 */     List<Path> list = new ArrayList<>();
/* 100 */     try (DirectoryStream<Path> ds = Files.newDirectoryStream(dirPath)) {
/* 101 */       ds.forEach(list::add);
/*     */     } 
/* 103 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Path> list(String dirName) throws IOException {
/* 114 */     return list(this.fileSystem.getPath(dirName, new String[0]));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Path> modules() throws IOException {
/* 124 */     return list(MODULES_PATH);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Path> packages() throws IOException {
/* 134 */     return list(PACKAGES_PATH);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\ModularRuntimeImage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */