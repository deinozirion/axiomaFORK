/*     */ package org.spongepowered.configurate.reference;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.nio.file.ClosedWatchServiceException;
/*     */ import java.nio.file.FileSystem;
/*     */ import java.nio.file.FileSystems;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.StandardWatchEventKinds;
/*     */ import java.nio.file.WatchEvent;
/*     */ import java.nio.file.WatchKey;
/*     */ import java.nio.file.WatchService;
/*     */ import java.util.HashSet;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.ForkJoinPool;
/*     */ import java.util.concurrent.ThreadFactory;
/*     */ import java.util.function.Function;
/*     */ import org.spongepowered.configurate.ConfigurateException;
/*     */ import org.spongepowered.configurate.loader.ConfigurationLoader;
/*     */ import org.spongepowered.configurate.reactive.Disposable;
/*     */ import org.spongepowered.configurate.reactive.Subscriber;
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
/*     */ public final class WatchServiceListener
/*     */   implements AutoCloseable
/*     */ {
/*  64 */   private static final WatchEvent.Kind<?>[] DEFAULT_WATCH_EVENTS = new WatchEvent.Kind[] { StandardWatchEventKinds.OVERFLOW, StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY };
/*     */   
/*     */   private static final int PARALLEL_THRESHOLD = 100;
/*  67 */   private static final ThreadFactory DEFAULT_THREAD_FACTORY = new PrefixedNameThreadFactory("Configurate-WatchService", true);
/*     */   
/*     */   private final WatchService watchService;
/*     */   private volatile boolean open = true;
/*     */   private final Thread executor;
/*     */   final Executor taskExecutor;
/*  73 */   private final ConcurrentHashMap<Path, DirectoryListenerRegistration> activeListeners = new ConcurrentHashMap<>();
/*  74 */   private static final ThreadLocal<IOException> exceptionHolder = new ThreadLocal<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Builder builder() {
/*  84 */     return new Builder();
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
/*     */   public static WatchServiceListener create() throws IOException {
/*  97 */     return new WatchServiceListener(DEFAULT_THREAD_FACTORY, FileSystems.getDefault(), ForkJoinPool.commonPool());
/*     */   }
/*     */   
/*     */   private WatchServiceListener(ThreadFactory factory, FileSystem fileSystem, Executor taskExecutor) throws IOException {
/* 101 */     this.watchService = fileSystem.newWatchService();
/* 102 */     this.executor = factory.newThread(() -> {
/*     */           while (this.open) {
/*     */             WatchKey key;
/*     */             try {
/*     */               key = this.watchService.take();
/* 107 */             } catch (InterruptedException e) {
/*     */               this.open = false;
/*     */               Thread.currentThread().interrupt();
/*     */               break;
/* 111 */             } catch (ClosedWatchServiceException e) {
/*     */               break;
/*     */             } 
/*     */             
/*     */             Path watched = (Path)key.watchable();
/*     */             
/*     */             DirectoryListenerRegistration registration = this.activeListeners.get(watched);
/*     */             
/*     */             if (registration != null) {
/*     */               Set<Object> seenContexts = new HashSet();
/*     */               
/*     */               for (WatchEvent<?> event : key.pollEvents()) {
/*     */                 if (!key.isValid()) {
/*     */                   break;
/*     */                 }
/*     */                 
/*     */                 if (!seenContexts.add(event.context())) {
/*     */                   continue;
/*     */                 }
/*     */                 registration.submit(event);
/*     */                 if (registration.closeIfEmpty()) {
/*     */                   key.cancel();
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */               if (!key.reset()) {
/*     */                 DirectoryListenerRegistration oldListeners = this.activeListeners.remove(watched);
/*     */                 oldListeners.onClose();
/*     */               } 
/*     */             } 
/*     */             try {
/*     */               Thread.sleep(20L);
/* 143 */             } catch (InterruptedException e) {
/*     */               Thread.currentThread().interrupt();
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         });
/* 149 */     this.taskExecutor = taskExecutor;
/* 150 */     this.executor.start();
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
/*     */   private DirectoryListenerRegistration registration(Path directory) throws ConfigurateException {
/* 163 */     DirectoryListenerRegistration reg = this.activeListeners.computeIfAbsent(directory, dir -> {
/*     */           try {
/*     */             return new DirectoryListenerRegistration(dir.register(this.watchService, DEFAULT_WATCH_EVENTS), this.taskExecutor);
/* 166 */           } catch (IOException ex) {
/*     */             exceptionHolder.set(ex);
/*     */             
/*     */             return null;
/*     */           } 
/*     */         });
/* 172 */     if (reg == null) {
/* 173 */       throw new ConfigurateException("While adding listener for " + directory, (Throwable)exceptionHolder.get());
/*     */     }
/* 175 */     return reg;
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
/*     */   public Disposable listenToFile(Path file, Subscriber<WatchEvent<?>> callback) throws ConfigurateException, IllegalArgumentException {
/* 189 */     file = file.toAbsolutePath();
/* 190 */     if (Files.isDirectory(file, new java.nio.file.LinkOption[0])) {
/* 191 */       throw new IllegalArgumentException("Path " + file + " must be a file");
/*     */     }
/*     */     
/* 194 */     Path fileName = file.getFileName();
/* 195 */     return registration(file.getParent()).subscribe(fileName, callback);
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
/*     */   public Disposable listenToDirectory(Path directory, Subscriber<WatchEvent<?>> callback) throws ConfigurateException, IllegalArgumentException {
/* 212 */     directory = directory.toAbsolutePath();
/* 213 */     if (!Files.isDirectory(directory, new java.nio.file.LinkOption[0]) && Files.exists(directory, new java.nio.file.LinkOption[0])) {
/* 214 */       throw new IllegalArgumentException("Path " + directory + " must be a directory");
/*     */     }
/*     */     
/* 217 */     return registration(directory).subscribe(callback);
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
/*     */   public <N extends org.spongepowered.configurate.ScopedConfigurationNode<N>> ConfigurationReference<N> listenToConfiguration(Function<Path, ConfigurationLoader<? extends N>> loaderFunc, Path path) throws ConfigurateException {
/* 233 */     return ConfigurationReference.watching(loaderFunc, path, this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() throws IOException {
/* 238 */     this.open = false;
/* 239 */     this.watchService.close();
/* 240 */     this.activeListeners.forEachValue(100L, DirectoryListenerRegistration::onClose);
/* 241 */     this.activeListeners.clear();
/*     */     try {
/* 243 */       this.executor.interrupt();
/* 244 */       this.executor.join();
/* 245 */     } catch (InterruptedException e) {
/* 246 */       throw new IOException("Failed to await termination of executor thread!");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Builder
/*     */   {
/*     */     private ThreadFactory threadFactory;
/*     */ 
/*     */ 
/*     */     
/*     */     private FileSystem fileSystem;
/*     */ 
/*     */ 
/*     */     
/*     */     private Executor taskExecutor;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private Builder() {}
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder threadFactory(ThreadFactory factory) {
/* 273 */       this.threadFactory = Objects.<ThreadFactory>requireNonNull(factory, "factory");
/* 274 */       return this;
/*     */     }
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
/*     */     public Builder taskExecutor(Executor executor) {
/* 287 */       this.taskExecutor = Objects.<Executor>requireNonNull(executor, "executor");
/* 288 */       return this;
/*     */     }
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
/*     */     public Builder fileSystem(FileSystem system) {
/* 301 */       this.fileSystem = system;
/* 302 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public WatchServiceListener build() throws IOException {
/* 313 */       if (this.threadFactory == null) {
/* 314 */         this.threadFactory = WatchServiceListener.DEFAULT_THREAD_FACTORY;
/*     */       }
/*     */       
/* 317 */       if (this.fileSystem == null) {
/* 318 */         this.fileSystem = FileSystems.getDefault();
/*     */       }
/*     */       
/* 321 */       if (this.taskExecutor == null) {
/* 322 */         this.taskExecutor = ForkJoinPool.commonPool();
/*     */       }
/*     */       
/* 325 */       return new WatchServiceListener(this.threadFactory, this.fileSystem, this.taskExecutor);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reference\WatchServiceListener.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */