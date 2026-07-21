/*    */ package org.spongepowered.configurate.reference;
/*    */ 
/*    */ import java.nio.file.StandardWatchEventKinds;
/*    */ import java.nio.file.WatchEvent;
/*    */ import java.util.concurrent.Executor;
/*    */ import org.spongepowered.configurate.ConfigurateException;
/*    */ import org.spongepowered.configurate.ConfigurationNode;
/*    */ import org.spongepowered.configurate.ScopedConfigurationNode;
/*    */ import org.spongepowered.configurate.loader.ConfigurationLoader;
/*    */ import org.spongepowered.configurate.reactive.Disposable;
/*    */ import org.spongepowered.configurate.reactive.Subscriber;
/*    */ import org.spongepowered.configurate.util.UnmodifiableCollections;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class WatchingConfigurationReference<N extends ScopedConfigurationNode<N>>
/*    */   extends ManualConfigurationReference<N>
/*    */   implements Subscriber<WatchEvent<?>>
/*    */ {
/*    */   private volatile boolean saveSuppressed;
/*    */   private Disposable disposable;
/*    */   
/*    */   WatchingConfigurationReference(ConfigurationLoader<? extends N> loader, Executor taskExecutor) {
/* 42 */     super(loader, taskExecutor);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(ConfigurationNode newNode) throws ConfigurateException {
/* 47 */     synchronized (loader()) {
/*    */       try {
/* 49 */         this.saveSuppressed = true;
/* 50 */         super.save(newNode);
/*    */       } finally {
/* 52 */         this.saveSuppressed = false;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void close() {
/* 59 */     super.close();
/* 60 */     if (this.disposable != null) {
/* 61 */       this.disposable.dispose();
/* 62 */       this.disposable = null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void submit(WatchEvent<?> item) {
/* 68 */     if (!this.saveSuppressed || item.kind() == StandardWatchEventKinds.ENTRY_MODIFY) {
/*    */       try {
/* 70 */         load();
/* 71 */       } catch (Exception e) {
/* 72 */         this.errorListener.submit(UnmodifiableCollections.immutableMapEntry(ConfigurationReference.ErrorPhase.LOADING, e));
/*    */       } 
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void onError(Throwable thrown) {
/* 79 */     this.errorListener.submit(UnmodifiableCollections.immutableMapEntry(ConfigurationReference.ErrorPhase.UNKNOWN, thrown));
/*    */   }
/*    */ 
/*    */   
/*    */   public void onClose() {
/* 84 */     close();
/*    */   }
/*    */   
/*    */   void disposable(Disposable disposable) {
/* 88 */     this.disposable = disposable;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reference\WatchingConfigurationReference.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */