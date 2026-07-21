/*     */ package org.spongepowered.configurate.loader;
/*     */ 
/*     */ import java.io.BufferedWriter;
/*     */ import java.io.FilterWriter;
/*     */ import java.io.IOException;
/*     */ import java.io.Writer;
/*     */ import java.nio.charset.Charset;
/*     */ import java.nio.file.AccessDeniedException;
/*     */ import java.nio.file.CopyOption;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.StandardCopyOption;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.Callable;
/*     */ import java.util.concurrent.ThreadLocalRandom;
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
/*     */ public final class AtomicFiles
/*     */ {
/*     */   private static final int MAX_TRIES = 2;
/*     */   
/*     */   public static Callable<BufferedWriter> atomicWriterFactory(Path path, Charset charset) {
/*  57 */     Objects.requireNonNull(path, "path");
/*  58 */     return () -> atomicBufferedWriter(path, charset);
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
/*     */   public static BufferedWriter atomicBufferedWriter(Path path, Charset charset) throws IOException {
/*  72 */     path = path.toAbsolutePath();
/*     */ 
/*     */     
/*     */     try {
/*  76 */       while (Files.isSymbolicLink(path)) {
/*  77 */         path = Files.readSymbolicLink(path);
/*     */       }
/*  79 */     } catch (UnsupportedOperationException|IOException unsupportedOperationException) {}
/*     */ 
/*     */ 
/*     */     
/*  83 */     Path writePath = temporaryPath(path.getParent(), path.getFileName().toString());
/*  84 */     if (Files.exists(path, new java.nio.file.LinkOption[0])) {
/*  85 */       Files.copy(path, writePath, new CopyOption[] { StandardCopyOption.COPY_ATTRIBUTES, StandardCopyOption.REPLACE_EXISTING });
/*     */     }
/*     */     
/*  88 */     createDirectoriesIfNecessary(writePath.getParent());
/*  89 */     BufferedWriter output = Files.newBufferedWriter(writePath, charset, new java.nio.file.OpenOption[0]);
/*  90 */     return new BufferedWriter(new AtomicFileWriter(writePath, path, output));
/*     */   }
/*     */ 
/*     */   
/*     */   private static void createDirectoriesIfNecessary(Path directory) throws IOException {
/*  95 */     if (!Files.isDirectory(directory, new java.nio.file.LinkOption[0])) {
/*  96 */       Files.createDirectories(directory, (FileAttribute<?>[])new FileAttribute[0]);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static Path temporaryPath(Path parent, String key) {
/* 102 */     String fileName = "." + System.nanoTime() + ThreadLocalRandom.current().nextInt() + ((String)Objects.<String>requireNonNull(key, "key")).replaceAll("[\\\\/:]", "-") + ".tmp";
/* 103 */     return parent.resolve(fileName);
/*     */   }
/*     */   
/*     */   private static class AtomicFileWriter
/*     */     extends FilterWriter {
/*     */     private final Path targetPath;
/*     */     private final Path writePath;
/*     */     
/*     */     protected AtomicFileWriter(Path writePath, Path targetPath, Writer wrapping) {
/* 112 */       super(wrapping);
/* 113 */       this.writePath = writePath;
/* 114 */       this.targetPath = targetPath;
/*     */     }
/*     */ 
/*     */     
/*     */     public void close() throws IOException {
/* 119 */       super.close();
/*     */       try {
/* 121 */         Files.move(this.writePath, this.targetPath, new CopyOption[] { StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING });
/* 122 */       } catch (AccessDeniedException ex) {
/*     */ 
/*     */         
/* 125 */         for (int tries = 0; tries < 2; tries++) {
/*     */           
/*     */           try {
/* 128 */             Thread.sleep((5 * tries));
/* 129 */             Files.move(this.writePath, this.targetPath, new CopyOption[] { StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING });
/* 130 */           } catch (AccessDeniedException ex2) {
/* 131 */             if (tries == 1) {
/* 132 */               throw ex;
/*     */             }
/* 134 */           } catch (InterruptedException exInterrupt) {
/* 135 */             Thread.currentThread().interrupt();
/* 136 */             throw ex;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\loader\AtomicFiles.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */