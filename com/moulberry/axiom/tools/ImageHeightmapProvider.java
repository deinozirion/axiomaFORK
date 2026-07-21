/*     */ package com.moulberry.axiom.tools;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.utils.AsyncFileDialogs;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.file.FileAlreadyExistsException;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import javax.imageio.ImageIO;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ImageHeightmapProvider
/*     */ {
/*     */   public static Path getHeightmapDirectory() {
/*  19 */     return Axiom.getInstance().getConfigDirectory().resolve("heightmaps");
/*     */   }
/*     */   
/*     */   private static void loadDefaultFolder() {
/*  23 */     Path directory = getHeightmapDirectory();
/*  24 */     Path defaultMarker = directory.resolve(".created_default_heightmaps");
/*     */     
/*     */     try {
/*  27 */       Files.deleteIfExists(directory.resolve(".loaded_defaults"));
/*  28 */       Files.deleteIfExists(directory.resolve(".loaded_default_heightmaps"));
/*  29 */     } catch (IOException iOException) {}
/*     */     
/*  31 */     boolean loadDefault = (!Files.exists(directory, new java.nio.file.LinkOption[0]) || !Files.exists(defaultMarker, new java.nio.file.LinkOption[0]));
/*     */     
/*  33 */     if (loadDefault) {
/*     */       try {
/*  35 */         Files.createDirectories(directory, (FileAttribute<?>[])new FileAttribute[0]);
/*     */         
/*     */         try {
/*  38 */           Files.createFile(defaultMarker, (FileAttribute<?>[])new FileAttribute[0]);
/*  39 */         } catch (FileAlreadyExistsException fileAlreadyExistsException) {}
/*     */         
/*  41 */         Path dunes = directory.resolve("dunes");
/*  42 */         Path geometric = directory.resolve("geometric");
/*  43 */         Path procedural = directory.resolve("procedural");
/*  44 */         Path realworld = directory.resolve("realworld");
/*     */         
/*  46 */         Files.createDirectories(dunes, (FileAttribute<?>[])new FileAttribute[0]);
/*  47 */         Files.createDirectories(geometric, (FileAttribute<?>[])new FileAttribute[0]);
/*  48 */         Files.createDirectories(procedural, (FileAttribute<?>[])new FileAttribute[0]);
/*  49 */         Files.createDirectories(realworld, (FileAttribute<?>[])new FileAttribute[0]);
/*     */         
/*  51 */         putDefaultFile(dunes.resolve("cross.png"), "/default_heightmaps/dunes/cross.png");
/*  52 */         putDefaultFile(dunes.resolve("simple_25.png"), "/default_heightmaps/dunes/simple_25.png");
/*  53 */         putDefaultFile(dunes.resolve("simple_50.png"), "/default_heightmaps/dunes/simple_50.png");
/*  54 */         putDefaultFile(dunes.resolve("simple_100.png"), "/default_heightmaps/dunes/simple_100.png");
/*     */         
/*  56 */         putDefaultFile(geometric.resolve("clover.png"), "/default_heightmaps/geometric/clover.png");
/*  57 */         putDefaultFile(geometric.resolve("semicircle.png"), "/default_heightmaps/geometric/semicircle.png");
/*  58 */         putDefaultFile(geometric.resolve("square.png"), "/default_heightmaps/geometric/square.png");
/*  59 */         putDefaultFile(geometric.resolve("triangle.png"), "/default_heightmaps/geometric/triangle.png");
/*     */         
/*  61 */         putDefaultFile(procedural.resolve("cells.png"), "/default_heightmaps/procedural/cells.png");
/*  62 */         putDefaultFile(procedural.resolve("cloudy.png"), "/default_heightmaps/procedural/cloudy.png");
/*  63 */         putDefaultFile(procedural.resolve("cubism.png"), "/default_heightmaps/procedural/cubism.png");
/*  64 */         putDefaultFile(procedural.resolve("rocky.png"), "/default_heightmaps/procedural/rocky.png");
/*  65 */         putDefaultFile(procedural.resolve("smoke.png"), "/default_heightmaps/procedural/smoke.png");
/*  66 */         putDefaultFile(procedural.resolve("swirl.png"), "/default_heightmaps/procedural/swirl.png");
/*     */         
/*  68 */         putDefaultFile(realworld.resolve("california_gulf.png"), "/default_heightmaps/realworld/california_gulf.png");
/*  69 */         putDefaultFile(realworld.resolve("cerro_nevado.png"), "/default_heightmaps/realworld/cerro_nevado.png");
/*  70 */         putDefaultFile(realworld.resolve("gunung_agung.png"), "/default_heightmaps/realworld/gunung_agung.png");
/*  71 */         putDefaultFile(realworld.resolve("hawassa.png"), "/default_heightmaps/realworld/hawassa.png");
/*  72 */         putDefaultFile(realworld.resolve("matterhorn.png"), "/default_heightmaps/realworld/matterhorn.png");
/*  73 */         putDefaultFile(realworld.resolve("pico_de_tancitaro.png"), "/default_heightmaps/realworld/pico_de_tancitaro.png");
/*  74 */       } catch (Exception e) {
/*  75 */         e.printStackTrace();
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static void putDefaultFile(Path target, String resource) {
/*     */     try {
/*  82 */       InputStream png = ImageHeightmapProvider.class.getResourceAsStream(resource);
/*  83 */       if (png != null) {
/*  84 */         Files.write(target, png.readAllBytes(), new java.nio.file.OpenOption[0]);
/*     */       }
/*  86 */     } catch (Exception e) {
/*  87 */       e.printStackTrace();
/*     */     } 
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
/*     */   @Nullable
/*     */   public static CompletableFuture<BufferedImage> chooseHeightmap() {
/* 160 */     loadDefaultFolder();
/*     */     
/* 162 */     Path directory = getHeightmapDirectory();
/* 163 */     if (!Files.exists(directory, new java.nio.file.LinkOption[0]) || !Files.isDirectory(directory, new java.nio.file.LinkOption[0])) return null;
/*     */     
/* 165 */     String defaultPath = directory.toString();
/* 166 */     String separator = directory.getFileSystem().getSeparator();
/* 167 */     if (!defaultPath.endsWith(separator)) defaultPath = defaultPath + defaultPath; 
/* 168 */     CompletableFuture<String> fileFuture = AsyncFileDialogs.openFileDialog(defaultPath, "Image", new String[] { "png" });
/*     */     
/* 170 */     return fileFuture.thenApply(pathStr -> {
/*     */           if (pathStr == null)
/*     */             return null; 
/*     */           Path path = Path.of(pathStr, new String[0]);
/*     */           try {
/*     */             return ImageIO.read(path.toFile());
/* 176 */           } catch (Throwable t) {
/*     */             return null;
/*     */           } 
/*     */         });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\ImageHeightmapProvider.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */