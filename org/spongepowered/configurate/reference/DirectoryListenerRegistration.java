/*     */ package org.spongepowered.configurate.reference;
/*     */ 
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.WatchEvent;
/*     */ import java.nio.file.WatchKey;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.atomic.AtomicBoolean;
/*     */ import java.util.concurrent.locks.Lock;
/*     */ import java.util.concurrent.locks.ReentrantLock;
/*     */ import org.spongepowered.configurate.reactive.Disposable;
/*     */ import org.spongepowered.configurate.reactive.Processor;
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
/*     */ class DirectoryListenerRegistration
/*     */   implements Subscriber<WatchEvent<?>>
/*     */ {
/*  41 */   private final Lock lock = new ReentrantLock();
/*  42 */   private final AtomicBoolean acceptingRegistrations = new AtomicBoolean(true);
/*     */   private final WatchKey key;
/*  44 */   private final ConcurrentHashMap<Path, Processor<WatchEvent<?>, WatchEvent<?>>> fileListeners = new ConcurrentHashMap<>();
/*     */   
/*     */   private final Executor executor;
/*     */   private final Processor<WatchEvent<?>, WatchEvent<?>> dirListeners;
/*     */   
/*     */   DirectoryListenerRegistration(WatchKey key, Executor executor) {
/*  50 */     this.key = Objects.<WatchKey>requireNonNull(key, "key");
/*  51 */     this.executor = Objects.<Executor>requireNonNull(executor, "executor");
/*  52 */     this.dirListeners = (Processor<WatchEvent<?>, WatchEvent<?>>)Processor.create(executor);
/*     */   }
/*     */   
/*     */   public WatchKey key() {
/*  56 */     return this.key;
/*     */   }
/*     */ 
/*     */   
/*     */   public void submit(WatchEvent<?> item) {
/*  61 */     if (!this.acceptingRegistrations.get()) {
/*     */       return;
/*     */     }
/*     */     
/*  65 */     Path file = (Path)item.context();
/*     */     
/*  67 */     Processor<WatchEvent<?>, WatchEvent<?>> fileListeners = this.fileListeners.computeIfPresent(file, (key, old) -> old.closeIfUnsubscribed() ? null : old);
/*  68 */     this.dirListeners.submit(item);
/*  69 */     if (fileListeners != null) {
/*  70 */       fileListeners.submit(item);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClose() {
/*  76 */     this.lock.lock();
/*     */     try {
/*     */       try {
/*  79 */         this.dirListeners.onClose();
/*  80 */       } catch (Exception t) {
/*  81 */         this.dirListeners.onError(t);
/*     */       } 
/*     */       
/*  84 */       this.fileListeners.forEach((k, v) -> {
/*     */             try {
/*     */               v.onClose();
/*  87 */             } catch (Exception t) {
/*     */               v.onError(t);
/*     */             } 
/*     */           });
/*     */       
/*  92 */       this.fileListeners.clear();
/*  93 */       this.key.cancel();
/*     */     } finally {
/*  95 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   public Disposable subscribe(Subscriber<WatchEvent<?>> subscriber) {
/* 100 */     if (!this.acceptingRegistrations.get())
/* 101 */       return () -> {
/*     */         
/*     */         }; 
/* 104 */     this.lock.lock();
/*     */     try {
/* 106 */       return this.dirListeners.subscribe(subscriber);
/*     */     } finally {
/* 108 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   public Disposable subscribe(Path file, Subscriber<WatchEvent<?>> subscriber) {
/* 113 */     if (!this.acceptingRegistrations.get())
/* 114 */       return () -> {
/*     */         
/*     */         }; 
/* 117 */     this.lock.lock();
/*     */     try {
/* 119 */       return ((Processor)this.fileListeners.computeIfAbsent(file, f -> Processor.create(this.executor))).subscribe(subscriber);
/*     */     } finally {
/* 121 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean hasSubscribers() {
/* 126 */     this.lock.lock();
/*     */     try {
/* 128 */       return (this.dirListeners.hasSubscribers() || !this.fileListeners.isEmpty());
/*     */     } finally {
/* 130 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 136 */     if (this == o) {
/* 137 */       return true;
/*     */     }
/*     */     
/* 140 */     if (!(o instanceof DirectoryListenerRegistration)) {
/* 141 */       return false;
/*     */     }
/*     */     
/* 144 */     DirectoryListenerRegistration that = (DirectoryListenerRegistration)o;
/* 145 */     return (key().equals(that.key()) && this.fileListeners
/* 146 */       .equals(that.fileListeners) && this.dirListeners
/* 147 */       .equals(that.dirListeners));
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 152 */     return Objects.hash(new Object[] { key(), this.fileListeners, this.dirListeners });
/*     */   }
/*     */   
/*     */   public boolean closeIfEmpty() {
/* 156 */     this.lock.lock();
/*     */     try {
/* 158 */       if (!hasSubscribers()) {
/* 159 */         onClose();
/* 160 */         return true;
/*     */       } 
/*     */     } finally {
/* 163 */       this.lock.unlock();
/*     */     } 
/* 165 */     return false;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reference\DirectoryListenerRegistration.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */