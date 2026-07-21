/*      */ package com.github.benmanes.caffeine.cache;
/*      */ 
/*      */ import com.github.benmanes.caffeine.cache.stats.StatsCounter;
/*      */ import com.google.errorprone.annotations.concurrent.GuardedBy;
/*      */ import java.io.InvalidObjectException;
/*      */ import java.io.ObjectInputStream;
/*      */ import java.io.Serializable;
/*      */ import java.lang.invoke.MethodHandles;
/*      */ import java.lang.invoke.VarHandle;
/*      */ import java.lang.ref.Reference;
/*      */ import java.lang.ref.ReferenceQueue;
/*      */ import java.lang.ref.WeakReference;
/*      */ import java.time.Duration;
/*      */ import java.util.AbstractCollection;
/*      */ import java.util.AbstractSet;
/*      */ import java.util.Collection;
/*      */ import java.util.Collections;
/*      */ import java.util.Comparator;
/*      */ import java.util.IdentityHashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.Map;
/*      */ import java.util.NoSuchElementException;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.OptionalInt;
/*      */ import java.util.OptionalLong;
/*      */ import java.util.Set;
/*      */ import java.util.Spliterator;
/*      */ import java.util.Spliterators;
/*      */ import java.util.concurrent.CompletableFuture;
/*      */ import java.util.concurrent.ConcurrentHashMap;
/*      */ import java.util.concurrent.ConcurrentMap;
/*      */ import java.util.concurrent.Executor;
/*      */ import java.util.concurrent.ForkJoinPool;
/*      */ import java.util.concurrent.ForkJoinTask;
/*      */ import java.util.concurrent.ThreadLocalRandom;
/*      */ import java.util.concurrent.TimeUnit;
/*      */ import java.util.concurrent.TimeoutException;
/*      */ import java.util.concurrent.locks.ReentrantLock;
/*      */ import java.util.function.BiConsumer;
/*      */ import java.util.function.BiFunction;
/*      */ import java.util.function.Consumer;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.Predicate;
/*      */ import java.util.stream.Stream;
/*      */ import java.util.stream.StreamSupport;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ abstract class BoundedLocalCache<K, V>
/*      */   extends BLCHeader.DrainStatusRef
/*      */   implements LocalCache<K, V>
/*      */ {
/*  196 */   static final System.Logger logger = System.getLogger(BoundedLocalCache.class.getName());
/*      */ 
/*      */   
/*  199 */   static final int NCPU = Runtime.getRuntime().availableProcessors();
/*      */   
/*      */   static final int WRITE_BUFFER_MIN = 4;
/*      */   
/*  203 */   static final int WRITE_BUFFER_MAX = 128 * Caffeine.ceilingPowerOfTwo(NCPU);
/*      */   
/*      */   static final int WRITE_BUFFER_RETRIES = 100;
/*      */   
/*      */   static final long MAXIMUM_CAPACITY = 9223372034707292160L;
/*      */   
/*      */   static final double PERCENT_MAIN = 0.99D;
/*      */   
/*      */   static final double PERCENT_MAIN_PROTECTED = 0.8D;
/*      */   
/*      */   static final double HILL_CLIMBER_RESTART_THRESHOLD = 0.05D;
/*      */   
/*      */   static final double HILL_CLIMBER_STEP_PERCENT = 0.0625D;
/*      */   
/*      */   static final double HILL_CLIMBER_STEP_DECAY_RATE = 0.98D;
/*      */   
/*      */   static final int ADMIT_HASHDOS_THRESHOLD = 6;
/*      */   
/*      */   static final int QUEUE_TRANSFER_THRESHOLD = 1000;
/*      */   
/*  223 */   static final long EXPIRE_WRITE_TOLERANCE = TimeUnit.SECONDS.toNanos(1L);
/*      */   
/*      */   static final long MAXIMUM_EXPIRY = 4611686018427387903L;
/*      */   
/*  227 */   static final long WARN_AFTER_LOCK_WAIT_NANOS = TimeUnit.SECONDS.toNanos(30L);
/*      */   
/*      */   static final int MAX_PUT_SPIN_WAIT_ATTEMPTS = 1023;
/*      */   
/*      */   static final VarHandle REFRESHES;
/*      */   
/*      */   final RemovalListener<K, V> evictionListener;
/*      */   
/*      */   final AsyncCacheLoader<K, V> cacheLoader;
/*      */   
/*      */   final MpscGrowableArrayQueue<Runnable> writeBuffer;
/*      */   
/*      */   final ConcurrentHashMap<Object, Node<K, V>> data;
/*      */   
/*      */   final PerformCleanupTask drainBuffersTask;
/*      */   
/*      */   final Consumer<Node<K, V>> accessPolicy;
/*      */   final Buffer<Node<K, V>> readBuffer;
/*      */   final NodeFactory<K, V> nodeFactory;
/*      */   final ReentrantLock evictionLock;
/*      */   final Weigher<K, V> weigher;
/*      */   final Executor executor;
/*      */   final boolean isWeighted;
/*      */   final boolean isAsync;
/*      */   Set<K> keySet;
/*      */   Collection<V> values;
/*      */   Set<Map.Entry<K, V>> entrySet;
/*      */   volatile ConcurrentMap<Object, CompletableFuture<?>> refreshes;
/*      */   
/*      */   protected BoundedLocalCache(Caffeine<K, V> builder, AsyncCacheLoader<K, V> cacheLoader, boolean isAsync) {
/*  257 */     this.isAsync = isAsync;
/*  258 */     this.cacheLoader = cacheLoader;
/*  259 */     this.executor = builder.getExecutor();
/*  260 */     this.isWeighted = builder.isWeighted();
/*  261 */     this.evictionLock = new ReentrantLock();
/*  262 */     this.weigher = builder.getWeigher(isAsync);
/*  263 */     this.drainBuffersTask = new PerformCleanupTask(this);
/*  264 */     this.nodeFactory = NodeFactory.newFactory(builder, isAsync);
/*  265 */     this.evictionListener = builder.getEvictionListener(isAsync);
/*  266 */     this.data = new ConcurrentHashMap<>(builder.getInitialCapacity());
/*  267 */     this
/*      */       
/*  269 */       .readBuffer = (evicts() || collectKeys() || collectValues() || expiresAfterAccess()) ? new BoundedBuffer<>() : Buffer.<Node<K, V>>disabled();
/*  270 */     this.accessPolicy = (evicts() || expiresAfterAccess()) ? this::onAccess : (e -> { 
/*  271 */       }); this.writeBuffer = new MpscGrowableArrayQueue<>(4, WRITE_BUFFER_MAX);
/*      */     
/*  273 */     if (evicts()) {
/*  274 */       setMaximumSize(builder.getMaximum());
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   static {
/*      */     try {
/*  281 */       REFRESHES = MethodHandles.lookup().findVarHandle(BoundedLocalCache.class, "refreshes", ConcurrentMap.class);
/*  282 */     } catch (ReflectiveOperationException e) {
/*  283 */       throw new ExceptionInInitializerError(e);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   static void requireIsAlive(Object key, Node<?, ?> node) {
/*  289 */     Caffeine.requireState(node.isAlive(), "An invalid state was detected that occurs if the key's equals or hashCode was modified while it resided in the cache. This violation of the Map contract can lead to non-deterministic behavior (key: %s).", new Object[] { key });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static void logIfAlive(Node<?, ?> node) {
/*  296 */     if (node.isAlive()) {
/*  297 */       logger.log(System.Logger.Level.ERROR, "An invalid state was detected that occurs if the key's equals or hashCode was modified while it resided in the cache. This violation of the Map contract can lead to non-deterministic behavior (key: {}).", new Object[] { node
/*      */             
/*  299 */             .getKeyReference() });
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isAsync() {
/*  307 */     return this.isAsync;
/*      */   }
/*      */ 
/*      */   
/*      */   final boolean isComputingAsync(Node<?, ?> node) {
/*  312 */     return (this.isAsync && !Async.isReady((CompletableFuture)node.getValue()));
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected AccessOrderDeque<Node<K, V>> accessOrderWindowDeque() {
/*  317 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected AccessOrderDeque<Node<K, V>> accessOrderProbationDeque() {
/*  322 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected AccessOrderDeque<Node<K, V>> accessOrderProtectedDeque() {
/*  327 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected WriteOrderDeque<Node<K, V>> writeOrderDeque() {
/*  332 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */   
/*      */   public final Executor executor() {
/*  337 */     return this.executor;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ConcurrentMap<Object, CompletableFuture<?>> refreshes() {
/*  343 */     ConcurrentMap<Object, CompletableFuture<?>> pending = this.refreshes;
/*  344 */     if (pending == null) {
/*  345 */       pending = new ConcurrentHashMap<>();
/*  346 */       if (!REFRESHES.compareAndSet(this, null, pending)) {
/*  347 */         pending = this.refreshes;
/*      */       }
/*      */     } 
/*  350 */     return pending;
/*      */   }
/*      */ 
/*      */   
/*      */   void discardRefresh(Object keyReference) {
/*  355 */     ConcurrentMap<Object, CompletableFuture<?>> pending = this.refreshes;
/*  356 */     if (pending != null && pending.containsKey(keyReference)) {
/*  357 */       pending.remove(keyReference);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public Object referenceKey(K key) {
/*  363 */     return this.nodeFactory.newLookupKey(key);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isRecordingStats() {
/*  370 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public StatsCounter statsCounter() {
/*  375 */     return StatsCounter.disabledStatsCounter();
/*      */   }
/*      */ 
/*      */   
/*      */   public Ticker statsTicker() {
/*  380 */     return Ticker.disabledTicker();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected RemovalListener<K, V> removalListener() {
/*  387 */     return null;
/*      */   }
/*      */   
/*      */   protected boolean hasRemovalListener() {
/*  391 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void notifyRemoval(K key, V value, RemovalCause cause) {
/*  396 */     if (!hasRemovalListener()) {
/*      */       return;
/*      */     }
/*  399 */     Runnable task = () -> {
/*      */         try {
/*      */           removalListener().onRemoval((K)key, (V)value, cause);
/*  402 */         } catch (Throwable t) {
/*      */           logger.log(System.Logger.Level.WARNING, "Exception thrown by removal listener", t);
/*      */         } 
/*      */       };
/*      */     try {
/*  407 */       this.executor.execute(task);
/*  408 */     } catch (Throwable t) {
/*  409 */       logger.log(System.Logger.Level.ERROR, "Exception thrown when submitting removal listener", t);
/*  410 */       task.run();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void notifyEviction(K key, V value, RemovalCause cause) {
/*  417 */     if (this.evictionListener == null) {
/*      */       return;
/*      */     }
/*      */     try {
/*  421 */       this.evictionListener.onRemoval(key, value, cause);
/*  422 */     } catch (Throwable t) {
/*  423 */       logger.log(System.Logger.Level.WARNING, "Exception thrown by eviction listener", t);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean collectKeys() {
/*  431 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean collectValues() {
/*  436 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected ReferenceQueue<K> keyReferenceQueue() {
/*  441 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   protected ReferenceQueue<V> valueReferenceQueue() {
/*  446 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected Pacer pacer() {
/*  453 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean expiresVariable() {
/*  458 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean expiresAfterAccess() {
/*  463 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected long expiresAfterAccessNanos() {
/*  468 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   protected void setExpiresAfterAccessNanos(long expireAfterAccessNanos) {
/*  472 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean expiresAfterWrite() {
/*  477 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected long expiresAfterWriteNanos() {
/*  482 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   protected void setExpiresAfterWriteNanos(long expireAfterWriteNanos) {
/*  486 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean refreshAfterWrite() {
/*  491 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected long refreshAfterWriteNanos() {
/*  496 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   protected void setRefreshAfterWriteNanos(long refreshAfterWriteNanos) {
/*  500 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Expiry<K, V> expiry() {
/*  506 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public Ticker expirationTicker() {
/*  511 */     return Ticker.disabledTicker();
/*      */   }
/*      */   
/*      */   protected TimerWheel<K, V> timerWheel() {
/*  515 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean evicts() {
/*  522 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean isWeighted() {
/*  527 */     return (this.weigher != Weigher.singletonWeigher());
/*      */   }
/*      */   
/*      */   protected FrequencySketch<K> frequencySketch() {
/*  531 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean fastpath() {
/*  536 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected long maximum() {
/*  541 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */   
/*      */   protected long windowMaximum() {
/*  546 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */   
/*      */   protected long mainProtectedMaximum() {
/*  551 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected void setMaximum(long maximum) {
/*  556 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected void setWindowMaximum(long maximum) {
/*  561 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected void setMainProtectedMaximum(long maximum) {
/*  566 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */   
/*      */   protected long weightedSize() {
/*  571 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */   
/*      */   protected long windowWeightedSize() {
/*  576 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */   
/*      */   protected long mainProtectedWeightedSize() {
/*  581 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected void setWeightedSize(long weightedSize) {
/*  586 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected void setWindowWeightedSize(long weightedSize) {
/*  591 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected void setMainProtectedWeightedSize(long weightedSize) {
/*  596 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   protected int hitsInSample() {
/*  600 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   protected int missesInSample() {
/*  604 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   protected int sampleCount() {
/*  608 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   protected double stepSize() {
/*  612 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   protected double previousSampleHitRate() {
/*  616 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   protected long adjustment() {
/*  620 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected void setHitsInSample(int hitCount) {
/*  625 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected void setMissesInSample(int missCount) {
/*  630 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected void setSampleCount(int sampleCount) {
/*  635 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected void setStepSize(double stepSize) {
/*  640 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected void setPreviousSampleHitRate(double hitRate) {
/*  645 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   protected void setAdjustment(long amount) {
/*  650 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void setMaximumSize(long maximum) {
/*  659 */     Caffeine.requireArgument((maximum >= 0L), "maximum must not be negative", new Object[0]);
/*  660 */     if (maximum == maximum()) {
/*      */       return;
/*      */     }
/*      */     
/*  664 */     long max = Math.min(maximum, 9223372034707292160L);
/*  665 */     long window = max - (long)(0.99D * max);
/*  666 */     long mainProtected = (long)(0.8D * (max - window));
/*      */     
/*  668 */     setMaximum(max);
/*  669 */     setWindowMaximum(window);
/*  670 */     setMainProtectedMaximum(mainProtected);
/*      */     
/*  672 */     setHitsInSample(0);
/*  673 */     setMissesInSample(0);
/*  674 */     setStepSize(-0.0625D * max);
/*      */     
/*  676 */     if (frequencySketch() != null && !isWeighted() && weightedSize() >= max >>> 1L)
/*      */     {
/*  678 */       frequencySketch().ensureCapacity(max);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void evictEntries() {
/*  685 */     if (!evicts()) {
/*      */       return;
/*      */     }
/*  688 */     Node<K, V> candidate = evictFromWindow();
/*  689 */     evictFromMain(candidate);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   Node<K, V> evictFromWindow() {
/*  700 */     Node<K, V> first = null;
/*  701 */     Node<K, V> node = accessOrderWindowDeque().peekFirst();
/*  702 */     while (windowWeightedSize() > windowMaximum()) {
/*      */       
/*  704 */       if (node == null) {
/*      */         break;
/*      */       }
/*      */       
/*  708 */       Node<K, V> next = node.getNextInAccessOrder();
/*  709 */       if (node.getPolicyWeight() != 0) {
/*  710 */         node.makeMainProbation();
/*  711 */         accessOrderWindowDeque().remove(node);
/*  712 */         accessOrderProbationDeque().offerLast(node);
/*  713 */         if (first == null) {
/*  714 */           first = node;
/*      */         }
/*      */         
/*  717 */         setWindowWeightedSize(windowWeightedSize() - node.getPolicyWeight());
/*      */       } 
/*  719 */       node = next;
/*      */     } 
/*      */     
/*  722 */     return first;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void evictFromMain(Node<K, V> candidate) {
/*  744 */     int victimQueue = 1;
/*  745 */     int candidateQueue = 1;
/*  746 */     Node<K, V> victim = accessOrderProbationDeque().peekFirst();
/*  747 */     while (weightedSize() > maximum()) {
/*      */       
/*  749 */       if (candidate == null && candidateQueue == 1) {
/*  750 */         candidate = accessOrderWindowDeque().peekFirst();
/*  751 */         candidateQueue = 0;
/*      */       } 
/*      */ 
/*      */       
/*  755 */       if (candidate == null && victim == null) {
/*  756 */         if (victimQueue == 1) {
/*  757 */           victim = accessOrderProtectedDeque().peekFirst();
/*  758 */           victimQueue = 2; continue;
/*      */         } 
/*  760 */         if (victimQueue == 2) {
/*  761 */           victim = accessOrderWindowDeque().peekFirst();
/*  762 */           victimQueue = 0;
/*      */ 
/*      */           
/*      */           continue;
/*      */         } 
/*      */         
/*      */         break;
/*      */       } 
/*      */       
/*  771 */       if (victim != null && victim.getPolicyWeight() == 0) {
/*  772 */         victim = victim.getNextInAccessOrder(); continue;
/*      */       } 
/*  774 */       if (candidate != null && candidate.getPolicyWeight() == 0) {
/*  775 */         candidate = candidate.getNextInAccessOrder();
/*      */         
/*      */         continue;
/*      */       } 
/*      */       
/*  780 */       if (victim == null) {
/*      */         
/*  782 */         Node<K, V> previous = candidate.getNextInAccessOrder();
/*  783 */         Node<K, V> node1 = candidate;
/*  784 */         candidate = previous;
/*  785 */         evictEntry(node1, RemovalCause.SIZE, 0L); continue;
/*      */       } 
/*  787 */       if (candidate == null) {
/*  788 */         Node<K, V> node = victim;
/*  789 */         victim = victim.getNextInAccessOrder();
/*  790 */         evictEntry(node, RemovalCause.SIZE, 0L);
/*      */         
/*      */         continue;
/*      */       } 
/*      */       
/*  795 */       if (candidate == victim) {
/*  796 */         victim = victim.getNextInAccessOrder();
/*  797 */         evictEntry(candidate, RemovalCause.SIZE, 0L);
/*  798 */         candidate = null;
/*      */         
/*      */         continue;
/*      */       } 
/*      */       
/*  803 */       K victimKey = victim.getKey();
/*  804 */       K candidateKey = candidate.getKey();
/*  805 */       if (victimKey == null) {
/*  806 */         Node<K, V> node = victim;
/*  807 */         victim = victim.getNextInAccessOrder();
/*  808 */         evictEntry(node, RemovalCause.COLLECTED, 0L); continue;
/*      */       } 
/*  810 */       if (candidateKey == null) {
/*  811 */         Node<K, V> node = candidate;
/*  812 */         candidate = candidate.getNextInAccessOrder();
/*  813 */         evictEntry(node, RemovalCause.COLLECTED, 0L);
/*      */         
/*      */         continue;
/*      */       } 
/*      */       
/*  818 */       if (!victim.isAlive()) {
/*  819 */         Node<K, V> node = victim;
/*  820 */         victim = victim.getNextInAccessOrder();
/*  821 */         evictEntry(node, RemovalCause.SIZE, 0L); continue;
/*      */       } 
/*  823 */       if (!candidate.isAlive()) {
/*  824 */         Node<K, V> node = candidate;
/*  825 */         candidate = candidate.getNextInAccessOrder();
/*  826 */         evictEntry(node, RemovalCause.SIZE, 0L);
/*      */         
/*      */         continue;
/*      */       } 
/*      */       
/*  831 */       if (candidate.getPolicyWeight() > maximum()) {
/*  832 */         Node<K, V> node = candidate;
/*  833 */         candidate = candidate.getNextInAccessOrder();
/*  834 */         evictEntry(node, RemovalCause.SIZE, 0L);
/*      */         
/*      */         continue;
/*      */       } 
/*      */       
/*  839 */       if (admit(candidateKey, victimKey)) {
/*  840 */         Node<K, V> node = victim;
/*  841 */         victim = victim.getNextInAccessOrder();
/*  842 */         evictEntry(node, RemovalCause.SIZE, 0L);
/*  843 */         candidate = candidate.getNextInAccessOrder(); continue;
/*      */       } 
/*  845 */       Node<K, V> evict = candidate;
/*  846 */       candidate = candidate.getNextInAccessOrder();
/*  847 */       evictEntry(evict, RemovalCause.SIZE, 0L);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   boolean admit(K candidateKey, K victimKey) {
/*  864 */     int victimFreq = frequencySketch().frequency(victimKey);
/*  865 */     int candidateFreq = frequencySketch().frequency(candidateKey);
/*  866 */     if (candidateFreq > victimFreq)
/*  867 */       return true; 
/*  868 */     if (candidateFreq >= 6) {
/*      */ 
/*      */ 
/*      */       
/*  872 */       int random = ThreadLocalRandom.current().nextInt();
/*  873 */       return ((random & 0x7F) == 0);
/*      */     } 
/*  875 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void expireEntries() {
/*  881 */     long now = expirationTicker().read();
/*  882 */     expireAfterAccessEntries(now);
/*  883 */     expireAfterWriteEntries(now);
/*  884 */     expireVariableEntries(now);
/*      */     
/*  886 */     Pacer pacer = pacer();
/*  887 */     if (pacer != null) {
/*  888 */       long delay = getExpirationDelay(now);
/*  889 */       if (delay == Long.MAX_VALUE) {
/*  890 */         pacer.cancel();
/*      */       } else {
/*  892 */         pacer.schedule(this.executor, this.drainBuffersTask, now, delay);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void expireAfterAccessEntries(long now) {
/*  900 */     if (!expiresAfterAccess()) {
/*      */       return;
/*      */     }
/*      */     
/*  904 */     expireAfterAccessEntries(accessOrderWindowDeque(), now);
/*  905 */     if (evicts()) {
/*  906 */       expireAfterAccessEntries(accessOrderProbationDeque(), now);
/*  907 */       expireAfterAccessEntries(accessOrderProtectedDeque(), now);
/*      */     } 
/*      */   }
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void expireAfterAccessEntries(AccessOrderDeque<Node<K, V>> accessOrderDeque, long now) {
/*      */     Node<K, V> node;
/*  914 */     long duration = expiresAfterAccessNanos();
/*      */     do {
/*  916 */       node = accessOrderDeque.peekFirst();
/*  917 */     } while (node != null && now - node.getAccessTime() >= duration && 
/*  918 */       evictEntry(node, RemovalCause.EXPIRED, now));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void expireAfterWriteEntries(long now) {
/*      */     Node<K, V> node;
/*  927 */     if (!expiresAfterWrite()) {
/*      */       return;
/*      */     }
/*  930 */     long duration = expiresAfterWriteNanos();
/*      */     do {
/*  932 */       node = writeOrderDeque().peekFirst();
/*  933 */     } while (node != null && now - node.getWriteTime() >= duration && 
/*  934 */       evictEntry(node, RemovalCause.EXPIRED, now));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void expireVariableEntries(long now) {
/*  943 */     if (expiresVariable()) {
/*  944 */       timerWheel().advance(this, now);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   long getExpirationDelay(long now) {
/*  951 */     long delay = Long.MAX_VALUE;
/*  952 */     if (expiresAfterAccess()) {
/*  953 */       Node<K, V> node = accessOrderWindowDeque().peekFirst();
/*  954 */       if (node != null) {
/*  955 */         delay = Math.min(delay, expiresAfterAccessNanos() - now - node.getAccessTime());
/*      */       }
/*  957 */       if (evicts()) {
/*  958 */         node = accessOrderProbationDeque().peekFirst();
/*  959 */         if (node != null) {
/*  960 */           delay = Math.min(delay, expiresAfterAccessNanos() - now - node.getAccessTime());
/*      */         }
/*  962 */         node = accessOrderProtectedDeque().peekFirst();
/*  963 */         if (node != null) {
/*  964 */           delay = Math.min(delay, expiresAfterAccessNanos() - now - node.getAccessTime());
/*      */         }
/*      */       } 
/*      */     } 
/*  968 */     if (expiresAfterWrite()) {
/*  969 */       Node<K, V> node = writeOrderDeque().peekFirst();
/*  970 */       if (node != null) {
/*  971 */         delay = Math.min(delay, expiresAfterWriteNanos() - now - node.getWriteTime());
/*      */       }
/*      */     } 
/*  974 */     if (expiresVariable()) {
/*  975 */       delay = Math.min(delay, timerWheel().getExpirationDelay());
/*      */     }
/*  977 */     return delay;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   boolean hasExpired(Node<K, V> node, long now) {
/*  983 */     if (isComputingAsync(node)) {
/*  984 */       return false;
/*      */     }
/*  986 */     return ((expiresAfterAccess() && now - node.getAccessTime() >= expiresAfterAccessNanos())) | ((
/*  987 */       expiresAfterWrite() && now - node.getWriteTime() >= expiresAfterWriteNanos())) | ((
/*  988 */       expiresVariable() && now - node.getVariableTime() >= 0L) ? 1 : 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   boolean evictEntry(Node<K, V> node, RemovalCause cause, long now) {
/* 1003 */     K key = node.getKey();
/*      */     
/* 1005 */     V[] value = (V[])new Object[1];
/* 1006 */     boolean[] removed = new boolean[1];
/* 1007 */     boolean[] resurrect = new boolean[1];
/* 1008 */     Object keyReference = node.getKeyReference();
/* 1009 */     RemovalCause[] actualCause = new RemovalCause[1];
/*      */     
/* 1011 */     this.data.computeIfPresent(keyReference, (k, n) -> {
/*      */           if (n != node) {
/*      */             return n;
/*      */           }
/*      */           
/*      */           synchronized (n) {
/*      */             value[0] = n.getValue();
/*      */             
/*      */             if (key == null || value[0] == null) {
/*      */               actualCause[0] = RemovalCause.COLLECTED;
/*      */             } else {
/*      */               if (cause == RemovalCause.COLLECTED) {
/*      */                 resurrect[0] = true;
/*      */                 
/*      */                 return n;
/*      */               } 
/*      */               actualCause[0] = cause;
/*      */             } 
/*      */             if (actualCause[0] == RemovalCause.EXPIRED) {
/*      */               int i;
/*      */               boolean expired = false;
/*      */               if (expiresAfterAccess()) {
/*      */                 i = expired | ((now - n.getAccessTime() >= expiresAfterAccessNanos()) ? 1 : 0);
/*      */               }
/*      */               if (expiresAfterWrite()) {
/*      */                 i |= (now - n.getWriteTime() >= expiresAfterWriteNanos()) ? 1 : 0;
/*      */               }
/*      */               if (expiresVariable()) {
/*      */                 i |= (n.getVariableTime() <= now) ? 1 : 0;
/*      */               }
/*      */               if (i == 0) {
/*      */                 resurrect[0] = true;
/*      */                 return n;
/*      */               } 
/*      */             } else if (actualCause[0] == RemovalCause.SIZE) {
/*      */               int weight = node.getWeight();
/*      */               if (weight == 0) {
/*      */                 resurrect[0] = true;
/*      */                 return n;
/*      */               } 
/*      */             } 
/*      */             notifyEviction((K)key, (V)value[0], actualCause[0]);
/*      */             discardRefresh(keyReference);
/*      */             removed[0] = true;
/*      */             node.retire();
/*      */           } 
/*      */           return null;
/*      */         });
/* 1059 */     if (resurrect[0]) {
/* 1060 */       return false;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1067 */     if (node.inWindow() && (evicts() || expiresAfterAccess())) {
/* 1068 */       accessOrderWindowDeque().remove(node);
/* 1069 */     } else if (evicts()) {
/* 1070 */       if (node.inMainProbation()) {
/* 1071 */         accessOrderProbationDeque().remove(node);
/*      */       } else {
/* 1073 */         accessOrderProtectedDeque().remove(node);
/*      */       } 
/*      */     } 
/* 1076 */     if (expiresAfterWrite()) {
/* 1077 */       writeOrderDeque().remove(node);
/* 1078 */     } else if (expiresVariable()) {
/* 1079 */       timerWheel().deschedule(node);
/*      */     } 
/*      */     
/* 1082 */     synchronized (node) {
/* 1083 */       logIfAlive(node);
/* 1084 */       makeDead(node);
/*      */     } 
/*      */     
/* 1087 */     if (removed[0]) {
/* 1088 */       statsCounter().recordEviction(node.getWeight(), actualCause[0]);
/* 1089 */       notifyRemoval(key, value[0], actualCause[0]);
/*      */     } 
/*      */     
/* 1092 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void climb() {
/* 1098 */     if (!evicts()) {
/*      */       return;
/*      */     }
/*      */     
/* 1102 */     determineAdjustment();
/* 1103 */     demoteFromMainProtected();
/* 1104 */     long amount = adjustment();
/* 1105 */     if (amount == 0L)
/*      */       return; 
/* 1107 */     if (amount > 0L) {
/* 1108 */       increaseWindow();
/*      */     } else {
/* 1110 */       decreaseWindow();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void determineAdjustment() {
/* 1117 */     if (frequencySketch().isNotInitialized()) {
/* 1118 */       setPreviousSampleHitRate(0.0D);
/* 1119 */       setMissesInSample(0);
/* 1120 */       setHitsInSample(0);
/*      */       
/*      */       return;
/*      */     } 
/* 1124 */     int requestCount = hitsInSample() + missesInSample();
/* 1125 */     if (requestCount < (frequencySketch()).sampleSize) {
/*      */       return;
/*      */     }
/*      */     
/* 1129 */     double hitRate = hitsInSample() / requestCount;
/* 1130 */     double hitRateChange = hitRate - previousSampleHitRate();
/* 1131 */     double amount = (hitRateChange >= 0.0D) ? stepSize() : -stepSize();
/*      */ 
/*      */     
/* 1134 */     double nextStepSize = (Math.abs(hitRateChange) >= 0.05D) ? (0.0625D * maximum() * ((amount >= 0.0D) ? true : -1)) : (0.98D * amount);
/* 1135 */     setPreviousSampleHitRate(hitRate);
/* 1136 */     setAdjustment((long)amount);
/* 1137 */     setStepSize(nextStepSize);
/* 1138 */     setMissesInSample(0);
/* 1139 */     setHitsInSample(0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void increaseWindow() {
/* 1151 */     if (mainProtectedMaximum() == 0L) {
/*      */       return;
/*      */     }
/*      */     
/* 1155 */     long quota = Math.min(adjustment(), mainProtectedMaximum());
/* 1156 */     setMainProtectedMaximum(mainProtectedMaximum() - quota);
/* 1157 */     setWindowMaximum(windowMaximum() + quota);
/* 1158 */     demoteFromMainProtected();
/*      */     
/* 1160 */     for (int i = 0; i < 1000; i++) {
/* 1161 */       Node<K, V> candidate = accessOrderProbationDeque().peekFirst();
/* 1162 */       boolean probation = true;
/* 1163 */       if (candidate == null || quota < candidate.getPolicyWeight()) {
/* 1164 */         candidate = accessOrderProtectedDeque().peekFirst();
/* 1165 */         probation = false;
/*      */       } 
/* 1167 */       if (candidate == null) {
/*      */         break;
/*      */       }
/*      */       
/* 1171 */       int weight = candidate.getPolicyWeight();
/* 1172 */       if (quota < weight) {
/*      */         break;
/*      */       }
/*      */       
/* 1176 */       quota -= weight;
/* 1177 */       if (probation) {
/* 1178 */         accessOrderProbationDeque().remove(candidate);
/*      */       } else {
/* 1180 */         setMainProtectedWeightedSize(mainProtectedWeightedSize() - weight);
/* 1181 */         accessOrderProtectedDeque().remove(candidate);
/*      */       } 
/* 1183 */       setWindowWeightedSize(windowWeightedSize() + weight);
/* 1184 */       accessOrderWindowDeque().offerLast(candidate);
/* 1185 */       candidate.makeWindow();
/*      */     } 
/*      */     
/* 1188 */     setMainProtectedMaximum(mainProtectedMaximum() + quota);
/* 1189 */     setWindowMaximum(windowMaximum() - quota);
/* 1190 */     setAdjustment(quota);
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void decreaseWindow() {
/* 1196 */     if (windowMaximum() <= 1L) {
/*      */       return;
/*      */     }
/*      */     
/* 1200 */     long quota = Math.min(-adjustment(), Math.max(0L, windowMaximum() - 1L));
/* 1201 */     setMainProtectedMaximum(mainProtectedMaximum() + quota);
/* 1202 */     setWindowMaximum(windowMaximum() - quota);
/*      */     
/* 1204 */     for (int i = 0; i < 1000; i++) {
/* 1205 */       Node<K, V> candidate = accessOrderWindowDeque().peekFirst();
/* 1206 */       if (candidate == null) {
/*      */         break;
/*      */       }
/*      */       
/* 1210 */       int weight = candidate.getPolicyWeight();
/* 1211 */       if (quota < weight) {
/*      */         break;
/*      */       }
/*      */       
/* 1215 */       quota -= weight;
/* 1216 */       setWindowWeightedSize(windowWeightedSize() - weight);
/* 1217 */       accessOrderWindowDeque().remove(candidate);
/* 1218 */       accessOrderProbationDeque().offerLast(candidate);
/* 1219 */       candidate.makeMainProbation();
/*      */     } 
/*      */     
/* 1222 */     setMainProtectedMaximum(mainProtectedMaximum() - quota);
/* 1223 */     setWindowMaximum(windowMaximum() + quota);
/* 1224 */     setAdjustment(-quota);
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void demoteFromMainProtected() {
/* 1230 */     long mainProtectedMaximum = mainProtectedMaximum();
/* 1231 */     long mainProtectedWeightedSize = mainProtectedWeightedSize();
/* 1232 */     if (mainProtectedWeightedSize <= mainProtectedMaximum) {
/*      */       return;
/*      */     }
/*      */     
/* 1236 */     for (int i = 0; i < 1000 && 
/* 1237 */       mainProtectedWeightedSize > mainProtectedMaximum; i++) {
/*      */ 
/*      */ 
/*      */       
/* 1241 */       Node<K, V> demoted = accessOrderProtectedDeque().poll();
/* 1242 */       if (demoted == null) {
/*      */         break;
/*      */       }
/* 1245 */       demoted.makeMainProbation();
/* 1246 */       accessOrderProbationDeque().offerLast(demoted);
/* 1247 */       mainProtectedWeightedSize -= demoted.getPolicyWeight();
/*      */     } 
/* 1249 */     setMainProtectedWeightedSize(mainProtectedWeightedSize);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   V afterRead(Node<K, V> node, long now, boolean recordHit) {
/* 1261 */     if (recordHit) {
/* 1262 */       statsCounter().recordHits(1);
/*      */     }
/*      */     
/* 1265 */     boolean delayable = (skipReadBuffer() || this.readBuffer.offer(node) != 1);
/* 1266 */     if (shouldDrainBuffers(delayable)) {
/* 1267 */       scheduleDrainBuffers();
/*      */     }
/* 1269 */     return refreshIfNeeded(node, now);
/*      */   }
/*      */ 
/*      */   
/*      */   boolean skipReadBuffer() {
/* 1274 */     return (fastpath() && frequencySketch().isNotInitialized());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   V refreshIfNeeded(Node<K, V> node, long now) {
/* 1286 */     if (!refreshAfterWrite()) {
/* 1287 */       return null;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1292 */     long writeTime = node.getWriteTime();
/* 1293 */     long refreshWriteTime = writeTime | 0x1L;
/* 1294 */     Object keyReference = node.getKeyReference(); K key; V oldValue;
/*      */     ConcurrentMap<Object, CompletableFuture<?>> refreshes;
/* 1296 */     if (now - writeTime > refreshAfterWriteNanos() && keyReference != null && (
/* 1297 */       key = node.getKey()) != null && (oldValue = node.getValue()) != null && (writeTime & 0x1L) == 0L && 
/* 1298 */       !(refreshes = refreshes()).containsKey(keyReference) && node
/* 1299 */       .isAlive() && node.casWriteTime(writeTime, refreshWriteTime)) {
/* 1300 */       long[] startTime = new long[1];
/*      */       
/* 1302 */       CompletableFuture[] arrayOfCompletableFuture = new CompletableFuture[1];
/*      */       try {
/* 1304 */         refreshes.computeIfAbsent(keyReference, k -> {
/*      */               try {
/*      */                 startTime[0] = statsTicker().read();
/*      */                 
/*      */                 if (this.isAsync) {
/*      */                   CompletableFuture<V> future = (CompletableFuture<V>)oldValue;
/*      */                   
/*      */                   if (Async.isReady(future)) {
/*      */                     CompletableFuture<? extends V> refresh = this.cacheLoader.asyncReload((K)key, future.join(), this.executor);
/*      */                     
/*      */                     refreshFuture[0] = Objects.<CompletableFuture>requireNonNull(refresh, "Null future");
/*      */                   } else {
/*      */                     return future;
/*      */                   } 
/*      */                 } else {
/*      */                   CompletableFuture<? extends V> refresh = this.cacheLoader.asyncReload((K)key, (V)oldValue, this.executor);
/*      */                   
/*      */                   refreshFuture[0] = Objects.<CompletableFuture>requireNonNull(refresh, "Null future");
/*      */                 } 
/*      */                 return refreshFuture[0];
/* 1324 */               } catch (InterruptedException e) {
/*      */                 Thread.currentThread().interrupt();
/*      */                 logger.log(System.Logger.Level.WARNING, "Exception thrown when submitting refresh task", e);
/*      */                 return null;
/* 1328 */               } catch (Throwable e) {
/*      */                 logger.log(System.Logger.Level.WARNING, "Exception thrown when submitting refresh task", e);
/*      */                 return null;
/*      */               } 
/*      */             });
/*      */       } finally {
/* 1334 */         node.casWriteTime(refreshWriteTime, writeTime);
/*      */       } 
/*      */       
/* 1337 */       if (arrayOfCompletableFuture[0] == null) {
/* 1338 */         return null;
/*      */       }
/*      */       
/* 1341 */       CompletableFuture<V> refreshed = arrayOfCompletableFuture[0].handle((newValue, error) -> {
/*      */             long loadTime = statsTicker().read() - startTime[0];
/*      */             
/*      */             if (error != null) {
/*      */               if (!(error instanceof java.util.concurrent.CancellationException) && !(error instanceof TimeoutException)) {
/*      */                 logger.log(System.Logger.Level.WARNING, "Exception thrown during refresh", error);
/*      */               }
/*      */               
/*      */               refreshes.remove(keyReference, refreshFuture[0]);
/*      */               statsCounter().recordLoadFailure(loadTime);
/*      */               return null;
/*      */             } 
/* 1353 */             V value = (this.isAsync && newValue != null) ? (V)refreshFuture[0] : (V)newValue;
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             boolean[] discard = new boolean[1];
/*      */ 
/*      */ 
/*      */             
/*      */             V result = compute((K)key, (), expiry(), false, true);
/*      */ 
/*      */ 
/*      */             
/*      */             if (discard[0]) {
/*      */               notifyRemoval((K)key, value, RemovalCause.REPLACED);
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             if (newValue == null) {
/*      */               statsCounter().recordLoadFailure(loadTime);
/*      */             } else {
/*      */               statsCounter().recordLoadSuccess(loadTime);
/*      */             } 
/*      */ 
/*      */ 
/*      */             
/*      */             refreshes.remove(keyReference, refreshFuture[0]);
/*      */ 
/*      */ 
/*      */             
/*      */             return (BiFunction)result;
/*      */           });
/*      */ 
/*      */ 
/*      */       
/* 1389 */       return Async.getIfReady(refreshed);
/*      */     } 
/*      */     
/* 1392 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   long expireAfterCreate(K key, V value, Expiry<? super K, ? super V> expiry, long now) {
/* 1406 */     if (expiresVariable() && key != null && value != null) {
/* 1407 */       long duration = expiry.expireAfterCreate(key, value, now);
/* 1408 */       return this.isAsync ? (now + duration) : (now + Math.min(duration, 4611686018427387903L));
/*      */     } 
/* 1410 */     return 0L;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   long expireAfterUpdate(Node<K, V> node, K key, V value, Expiry<? super K, ? super V> expiry, long now) {
/* 1425 */     if (expiresVariable() && key != null && value != null) {
/* 1426 */       long currentDuration = Math.max(1L, node.getVariableTime() - now);
/* 1427 */       long duration = expiry.expireAfterUpdate(key, value, now, currentDuration);
/* 1428 */       return this.isAsync ? (now + duration) : (now + Math.min(duration, 4611686018427387903L));
/*      */     } 
/* 1430 */     return 0L;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   long expireAfterRead(Node<K, V> node, K key, V value, Expiry<K, V> expiry, long now) {
/* 1445 */     if (expiresVariable() && key != null && value != null) {
/* 1446 */       long currentDuration = Math.max(1L, node.getVariableTime() - now);
/* 1447 */       long duration = expiry.expireAfterRead(key, value, now, currentDuration);
/* 1448 */       return this.isAsync ? (now + duration) : (now + Math.min(duration, 4611686018427387903L));
/*      */     } 
/* 1450 */     return 0L;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void tryExpireAfterRead(Node<K, V> node, K key, V value, Expiry<K, V> expiry, long now) {
/* 1464 */     if (!expiresVariable() || key == null || value == null) {
/*      */       return;
/*      */     }
/*      */     
/* 1468 */     long variableTime = node.getVariableTime();
/* 1469 */     long currentDuration = Math.max(1L, variableTime - now);
/* 1470 */     if (this.isAsync && currentDuration > 4611686018427387903L) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1475 */     long duration = expiry.expireAfterRead(key, value, now, currentDuration);
/* 1476 */     if (duration != currentDuration) {
/* 1477 */       long expirationTime = this.isAsync ? (now + duration) : (now + Math.min(duration, 4611686018427387903L));
/* 1478 */       node.casVariableTime(variableTime, expirationTime);
/*      */     } 
/*      */   }
/*      */   
/*      */   void setVariableTime(Node<K, V> node, long expirationTime) {
/* 1483 */     if (expiresVariable()) {
/* 1484 */       node.setVariableTime(expirationTime);
/*      */     }
/*      */   }
/*      */   
/*      */   void setWriteTime(Node<K, V> node, long now) {
/* 1489 */     if (expiresAfterWrite() || refreshAfterWrite()) {
/* 1490 */       node.setWriteTime(now & 0xFFFFFFFFFFFFFFFEL);
/*      */     }
/*      */   }
/*      */   
/*      */   void setAccessTime(Node<K, V> node, long now) {
/* 1495 */     if (expiresAfterAccess()) {
/* 1496 */       node.setAccessTime(now);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void afterWrite(Runnable task) {
/* 1506 */     for (int i = 0; i < 100; i++) {
/* 1507 */       if (this.writeBuffer.offer(task)) {
/* 1508 */         scheduleAfterWrite();
/*      */         return;
/*      */       } 
/* 1511 */       scheduleDrainBuffers();
/* 1512 */       Thread.onSpinWait();
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1524 */     lock();
/*      */     try {
/* 1526 */       maintenance(task);
/* 1527 */     } catch (RuntimeException e) {
/* 1528 */       logger.log(System.Logger.Level.ERROR, "Exception thrown when performing the maintenance task", e);
/*      */     } finally {
/* 1530 */       this.evictionLock.unlock();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void lock() {
/* 1536 */     long remainingNanos = WARN_AFTER_LOCK_WAIT_NANOS;
/* 1537 */     long end = System.nanoTime() + remainingNanos;
/* 1538 */     boolean interrupted = false;
/*      */     
/*      */     while (true) {
/*      */       try {
/* 1542 */         if (this.evictionLock.tryLock(remainingNanos, TimeUnit.NANOSECONDS)) {
/*      */           return;
/*      */         }
/* 1545 */         logger.log(System.Logger.Level.WARNING, "The cache is experiencing excessive wait times for acquiring the eviction lock. This may indicate that a long-running computation has halted eviction when trying to remove the victim entry. Consider using AsyncCache to decouple the computation from the map operation.", new TimeoutException());
/*      */ 
/*      */ 
/*      */         
/* 1549 */         this.evictionLock.lock();
/*      */         return;
/* 1551 */       } catch (InterruptedException e) {
/* 1552 */         remainingNanos = end - System.nanoTime();
/*      */       
/*      */       }
/*      */       finally {
/*      */         
/* 1557 */         if (interrupted) {
/* 1558 */           Thread.currentThread().interrupt();
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void scheduleAfterWrite() {
/* 1570 */     int drainStatus = drainStatusOpaque();
/*      */     while (true) {
/* 1572 */       switch (drainStatus) {
/*      */         case 0:
/* 1574 */           casDrainStatus(0, 1);
/* 1575 */           scheduleDrainBuffers();
/*      */           return;
/*      */         case 1:
/* 1578 */           scheduleDrainBuffers();
/*      */           return;
/*      */         case 2:
/* 1581 */           if (casDrainStatus(2, 3)) {
/*      */             return;
/*      */           }
/* 1584 */           drainStatus = drainStatusAcquire(); continue;
/*      */         case 3:
/*      */           return;
/*      */       }  break;
/*      */     } 
/* 1589 */     throw new IllegalStateException("Invalid drain status: " + drainStatus);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void scheduleDrainBuffers() {
/* 1599 */     if (drainStatusOpaque() >= 2) {
/*      */       return;
/*      */     }
/* 1602 */     if (this.evictionLock.tryLock()) {
/*      */       try {
/* 1604 */         int drainStatus = drainStatusOpaque();
/* 1605 */         if (drainStatus >= 2) {
/*      */           return;
/*      */         }
/* 1608 */         setDrainStatusRelease(2);
/* 1609 */         this.executor.execute(this.drainBuffersTask);
/* 1610 */       } catch (Throwable t) {
/* 1611 */         logger.log(System.Logger.Level.WARNING, "Exception thrown when submitting maintenance task", t);
/* 1612 */         maintenance((Runnable)null);
/*      */       } finally {
/* 1614 */         this.evictionLock.unlock();
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void cleanUp() {
/*      */     try {
/* 1622 */       performCleanUp((Runnable)null);
/* 1623 */     } catch (RuntimeException e) {
/* 1624 */       logger.log(System.Logger.Level.ERROR, "Exception thrown when performing the maintenance task", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void performCleanUp(Runnable task) {
/* 1634 */     this.evictionLock.lock();
/*      */     try {
/* 1636 */       maintenance(task);
/*      */     } finally {
/* 1638 */       this.evictionLock.unlock();
/*      */     } 
/* 1640 */     if (drainStatusOpaque() == 1 && this.executor == ForkJoinPool.commonPool()) {
/* 1641 */       scheduleDrainBuffers();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void maintenance(Runnable task) {
/* 1654 */     setDrainStatusRelease(2);
/*      */     
/*      */     try {
/* 1657 */       drainReadBuffer();
/*      */       
/* 1659 */       drainWriteBuffer();
/* 1660 */       if (task != null) {
/* 1661 */         task.run();
/*      */       }
/*      */       
/* 1664 */       drainKeyReferences();
/* 1665 */       drainValueReferences();
/*      */       
/* 1667 */       expireEntries();
/* 1668 */       evictEntries();
/*      */       
/* 1670 */       climb();
/*      */     } finally {
/* 1672 */       if (drainStatusOpaque() != 2 || !casDrainStatus(2, 0)) {
/* 1673 */         setDrainStatusOpaque(1);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void drainKeyReferences() {
/* 1681 */     if (!collectKeys()) {
/*      */       return;
/*      */     }
/*      */     Reference<? extends K> keyRef;
/* 1685 */     while ((keyRef = keyReferenceQueue().poll()) != null) {
/* 1686 */       Node<K, V> node = this.data.get(keyRef);
/* 1687 */       if (node != null) {
/* 1688 */         evictEntry(node, RemovalCause.COLLECTED, 0L);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void drainValueReferences() {
/* 1696 */     if (!collectValues()) {
/*      */       return;
/*      */     }
/*      */     Reference<? extends V> valueRef;
/* 1700 */     while ((valueRef = valueReferenceQueue().poll()) != null) {
/*      */       
/* 1702 */       References.InternalReference<V> ref = (References.InternalReference)valueRef;
/* 1703 */       Node<K, V> node = this.data.get(ref.getKeyReference());
/* 1704 */       if (node != null && valueRef == node.getValueReference()) {
/* 1705 */         evictEntry(node, RemovalCause.COLLECTED, 0L);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void drainReadBuffer() {
/* 1713 */     if (!skipReadBuffer()) {
/* 1714 */       this.readBuffer.drainTo(this.accessPolicy);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void onAccess(Node<K, V> node) {
/* 1721 */     if (evicts()) {
/* 1722 */       K key = node.getKey();
/* 1723 */       if (key == null) {
/*      */         return;
/*      */       }
/* 1726 */       frequencySketch().increment(key);
/* 1727 */       if (node.inWindow()) {
/* 1728 */         reorder(accessOrderWindowDeque(), node);
/* 1729 */       } else if (node.inMainProbation()) {
/* 1730 */         reorderProbation(node);
/*      */       } else {
/* 1732 */         reorder(accessOrderProtectedDeque(), node);
/*      */       } 
/* 1734 */       setHitsInSample(hitsInSample() + 1);
/* 1735 */     } else if (expiresAfterAccess()) {
/* 1736 */       reorder(accessOrderWindowDeque(), node);
/*      */     } 
/* 1738 */     if (expiresVariable()) {
/* 1739 */       timerWheel().reschedule(node);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void reorderProbation(Node<K, V> node) {
/* 1746 */     if (!accessOrderProbationDeque().contains(node)) {
/*      */       return;
/*      */     }
/* 1749 */     if (node.getPolicyWeight() > mainProtectedMaximum()) {
/* 1750 */       reorder(accessOrderProbationDeque(), node);
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1756 */     setMainProtectedWeightedSize(mainProtectedWeightedSize() + node.getPolicyWeight());
/* 1757 */     accessOrderProbationDeque().remove(node);
/* 1758 */     accessOrderProtectedDeque().offerLast(node);
/* 1759 */     node.makeMainProtected();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static <K, V> void reorder(LinkedDeque<Node<K, V>> deque, Node<K, V> node) {
/* 1767 */     if (deque.contains(node)) {
/* 1768 */       deque.moveToBack(node);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void drainWriteBuffer() {
/* 1775 */     for (int i = 0; i <= WRITE_BUFFER_MAX; i++) {
/* 1776 */       Runnable task = this.writeBuffer.poll();
/* 1777 */       if (task == null) {
/*      */         return;
/*      */       }
/* 1780 */       task.run();
/*      */     } 
/* 1782 */     setDrainStatusOpaque(3);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void makeDead(Node<K, V> node) {
/* 1793 */     synchronized (node) {
/* 1794 */       if (node.isDead()) {
/*      */         return;
/*      */       }
/* 1797 */       if (evicts()) {
/*      */ 
/*      */ 
/*      */         
/* 1801 */         if (node.inWindow()) {
/* 1802 */           setWindowWeightedSize(windowWeightedSize() - node.getWeight());
/* 1803 */         } else if (node.inMainProtected()) {
/* 1804 */           setMainProtectedWeightedSize(mainProtectedWeightedSize() - node.getWeight());
/*      */         } 
/* 1806 */         setWeightedSize(weightedSize() - node.getWeight());
/*      */       } 
/* 1808 */       node.die();
/*      */     } 
/*      */   }
/*      */   
/*      */   final class AddTask
/*      */     implements Runnable {
/*      */     final Node<K, V> node;
/*      */     final int weight;
/*      */     
/*      */     AddTask(Node<K, V> node, int weight) {
/* 1818 */       this.weight = weight;
/* 1819 */       this.node = node;
/*      */     }
/*      */ 
/*      */     
/*      */     @GuardedBy("evictionLock")
/*      */     public void run() {
/*      */       boolean isAlive;
/* 1826 */       if (BoundedLocalCache.this.evicts()) {
/* 1827 */         BoundedLocalCache.this.setWeightedSize(BoundedLocalCache.this.weightedSize() + this.weight);
/* 1828 */         BoundedLocalCache.this.setWindowWeightedSize(BoundedLocalCache.this.windowWeightedSize() + this.weight);
/* 1829 */         this.node.setPolicyWeight(this.node.getPolicyWeight() + this.weight);
/*      */         
/* 1831 */         long maximum = BoundedLocalCache.this.maximum();
/* 1832 */         if (BoundedLocalCache.this.weightedSize() >= maximum >>> 1L) {
/* 1833 */           if (BoundedLocalCache.this.weightedSize() > 9223372034707292160L) {
/* 1834 */             BoundedLocalCache.this.evictEntries();
/*      */           } else {
/*      */             
/* 1837 */             long capacity = BoundedLocalCache.this.isWeighted() ? BoundedLocalCache.this.data.mappingCount() : maximum;
/* 1838 */             BoundedLocalCache.this.frequencySketch().ensureCapacity(capacity);
/*      */           } 
/*      */         }
/*      */         
/* 1842 */         K key = this.node.getKey();
/* 1843 */         if (key != null) {
/* 1844 */           BoundedLocalCache.this.frequencySketch().increment(key);
/*      */         }
/*      */         
/* 1847 */         BoundedLocalCache.this.setMissesInSample(BoundedLocalCache.this.missesInSample() + 1);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1852 */       synchronized (this.node) {
/* 1853 */         isAlive = this.node.isAlive();
/*      */       } 
/* 1855 */       if (isAlive) {
/* 1856 */         if (BoundedLocalCache.this.expiresAfterWrite()) {
/* 1857 */           BoundedLocalCache.this.writeOrderDeque().offerLast(this.node);
/*      */         }
/* 1859 */         if (BoundedLocalCache.this.expiresVariable()) {
/* 1860 */           BoundedLocalCache.this.timerWheel().schedule(this.node);
/*      */         }
/* 1862 */         if (BoundedLocalCache.this.evicts()) {
/* 1863 */           if (this.weight > BoundedLocalCache.this.maximum()) {
/* 1864 */             BoundedLocalCache.this.evictEntry(this.node, RemovalCause.SIZE, BoundedLocalCache.this.expirationTicker().read());
/* 1865 */           } else if (this.weight > BoundedLocalCache.this.windowMaximum()) {
/* 1866 */             BoundedLocalCache.this.accessOrderWindowDeque().offerFirst(this.node);
/*      */           } else {
/* 1868 */             BoundedLocalCache.this.accessOrderWindowDeque().offerLast(this.node);
/*      */           } 
/* 1870 */         } else if (BoundedLocalCache.this.expiresAfterAccess()) {
/* 1871 */           BoundedLocalCache.this.accessOrderWindowDeque().offerLast(this.node);
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 1876 */       if (BoundedLocalCache.this.isComputingAsync(this.node))
/* 1877 */         synchronized (this.node) {
/* 1878 */           if (!Async.isReady((CompletableFuture)this.node.getValue())) {
/* 1879 */             long expirationTime = BoundedLocalCache.this.expirationTicker().read() + 6917529027641081854L;
/* 1880 */             BoundedLocalCache.this.setVariableTime(this.node, expirationTime);
/* 1881 */             BoundedLocalCache.this.setAccessTime(this.node, expirationTime);
/* 1882 */             BoundedLocalCache.this.setWriteTime(this.node, expirationTime);
/*      */           } 
/*      */         }  
/*      */     }
/*      */   }
/*      */   
/*      */   final class RemovalTask
/*      */     implements Runnable
/*      */   {
/*      */     final Node<K, V> node;
/*      */     
/*      */     RemovalTask(Node<K, V> node) {
/* 1894 */       this.node = node;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     @GuardedBy("evictionLock")
/*      */     public void run() {
/* 1901 */       if (this.node.inWindow() && (BoundedLocalCache.this.evicts() || BoundedLocalCache.this.expiresAfterAccess())) {
/* 1902 */         BoundedLocalCache.this.accessOrderWindowDeque().remove(this.node);
/* 1903 */       } else if (BoundedLocalCache.this.evicts()) {
/* 1904 */         if (this.node.inMainProbation()) {
/* 1905 */           BoundedLocalCache.this.accessOrderProbationDeque().remove(this.node);
/*      */         } else {
/* 1907 */           BoundedLocalCache.this.accessOrderProtectedDeque().remove(this.node);
/*      */         } 
/*      */       } 
/* 1910 */       if (BoundedLocalCache.this.expiresAfterWrite()) {
/* 1911 */         BoundedLocalCache.this.writeOrderDeque().remove(this.node);
/* 1912 */       } else if (BoundedLocalCache.this.expiresVariable()) {
/* 1913 */         BoundedLocalCache.this.timerWheel().deschedule(this.node);
/*      */       } 
/* 1915 */       BoundedLocalCache.this.makeDead(this.node);
/*      */     }
/*      */   }
/*      */   
/*      */   final class UpdateTask
/*      */     implements Runnable {
/*      */     final int weightDifference;
/*      */     final Node<K, V> node;
/*      */     
/*      */     public UpdateTask(Node<K, V> node, int weightDifference) {
/* 1925 */       this.weightDifference = weightDifference;
/* 1926 */       this.node = node;
/*      */     }
/*      */ 
/*      */     
/*      */     @GuardedBy("evictionLock")
/*      */     public void run() {
/* 1932 */       if (BoundedLocalCache.this.expiresAfterWrite()) {
/* 1933 */         BoundedLocalCache.reorder(BoundedLocalCache.this.writeOrderDeque(), this.node);
/* 1934 */       } else if (BoundedLocalCache.this.expiresVariable()) {
/* 1935 */         BoundedLocalCache.this.timerWheel().reschedule(this.node);
/*      */       } 
/* 1937 */       if (BoundedLocalCache.this.evicts()) {
/* 1938 */         int oldWeightedSize = this.node.getPolicyWeight();
/* 1939 */         this.node.setPolicyWeight(oldWeightedSize + this.weightDifference);
/* 1940 */         if (this.node.inWindow()) {
/* 1941 */           BoundedLocalCache.this.setWindowWeightedSize(BoundedLocalCache.this.windowWeightedSize() + this.weightDifference);
/* 1942 */           if (this.node.getPolicyWeight() > BoundedLocalCache.this.maximum()) {
/* 1943 */             BoundedLocalCache.this.evictEntry(this.node, RemovalCause.SIZE, BoundedLocalCache.this.expirationTicker().read());
/* 1944 */           } else if (this.node.getPolicyWeight() <= BoundedLocalCache.this.windowMaximum()) {
/* 1945 */             BoundedLocalCache.this.onAccess(this.node);
/* 1946 */           } else if (BoundedLocalCache.this.accessOrderWindowDeque().contains(this.node)) {
/* 1947 */             BoundedLocalCache.this.accessOrderWindowDeque().moveToFront(this.node);
/*      */           } 
/* 1949 */         } else if (this.node.inMainProbation()) {
/* 1950 */           if (this.node.getPolicyWeight() <= BoundedLocalCache.this.maximum()) {
/* 1951 */             BoundedLocalCache.this.onAccess(this.node);
/*      */           } else {
/* 1953 */             BoundedLocalCache.this.evictEntry(this.node, RemovalCause.SIZE, BoundedLocalCache.this.expirationTicker().read());
/*      */           } 
/* 1955 */         } else if (this.node.inMainProtected()) {
/* 1956 */           BoundedLocalCache.this.setMainProtectedWeightedSize(BoundedLocalCache.this.mainProtectedWeightedSize() + this.weightDifference);
/* 1957 */           if (this.node.getPolicyWeight() <= BoundedLocalCache.this.maximum()) {
/* 1958 */             BoundedLocalCache.this.onAccess(this.node);
/*      */           } else {
/* 1960 */             BoundedLocalCache.this.evictEntry(this.node, RemovalCause.SIZE, BoundedLocalCache.this.expirationTicker().read());
/*      */           } 
/*      */         } 
/*      */         
/* 1964 */         BoundedLocalCache.this.setWeightedSize(BoundedLocalCache.this.weightedSize() + this.weightDifference);
/* 1965 */         if (BoundedLocalCache.this.weightedSize() > 9223372034707292160L) {
/* 1966 */           BoundedLocalCache.this.evictEntries();
/*      */         }
/* 1968 */       } else if (BoundedLocalCache.this.expiresAfterAccess()) {
/* 1969 */         BoundedLocalCache.this.onAccess(this.node);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isEmpty() {
/* 1978 */     return this.data.isEmpty();
/*      */   }
/*      */ 
/*      */   
/*      */   public int size() {
/* 1983 */     return this.data.size();
/*      */   }
/*      */ 
/*      */   
/*      */   public long estimatedSize() {
/* 1988 */     return this.data.mappingCount();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void clear() {
/* 1994 */     this.evictionLock.lock();
/*      */     
/* 1996 */     try { long now = expirationTicker().read();
/*      */       
/*      */       Runnable task;
/*      */       
/* 2000 */       while ((task = this.writeBuffer.poll()) != null) {
/* 2001 */         task.run();
/*      */       }
/*      */ 
/*      */       
/* 2005 */       for (Map.Entry<Object, Node<K, V>> entry : this.data.entrySet()) {
/* 2006 */         removeNode(entry.getValue(), now);
/*      */       }
/*      */ 
/*      */       
/* 2010 */       Pacer pacer = pacer();
/* 2011 */       if (pacer != null) {
/* 2012 */         pacer.cancel();
/*      */       }
/*      */ 
/*      */       
/* 2016 */       this.readBuffer.drainTo(e -> { 
/*      */           }); }
/* 2018 */     finally { this.evictionLock.unlock(); }
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   @GuardedBy("evictionLock")
/*      */   void removeNode(Node<K, V> node, long now) {
/* 2025 */     K key = node.getKey();
/*      */     
/* 2027 */     V[] value = (V[])new Object[1];
/* 2028 */     RemovalCause[] cause = new RemovalCause[1];
/* 2029 */     Object keyReference = node.getKeyReference();
/*      */     
/* 2031 */     this.data.computeIfPresent(keyReference, (k, n) -> {
/*      */           if (n != node) {
/*      */             return n;
/*      */           }
/*      */           
/*      */           synchronized (n) {
/*      */             value[0] = n.getValue();
/*      */             
/*      */             if (key == null || value[0] == null) {
/*      */               cause[0] = RemovalCause.COLLECTED;
/*      */             } else if (hasExpired(n, now)) {
/*      */               cause[0] = RemovalCause.EXPIRED;
/*      */             } else {
/*      */               cause[0] = RemovalCause.EXPLICIT;
/*      */             } 
/*      */             
/*      */             if (cause[0].wasEvicted()) {
/*      */               notifyEviction((K)key, (V)value[0], cause[0]);
/*      */             }
/*      */             
/*      */             discardRefresh(node.getKeyReference());
/*      */             node.retire();
/*      */             return null;
/*      */           } 
/*      */         });
/* 2056 */     if (node.inWindow() && (evicts() || expiresAfterAccess())) {
/* 2057 */       accessOrderWindowDeque().remove(node);
/* 2058 */     } else if (evicts()) {
/* 2059 */       if (node.inMainProbation()) {
/* 2060 */         accessOrderProbationDeque().remove(node);
/*      */       } else {
/* 2062 */         accessOrderProtectedDeque().remove(node);
/*      */       } 
/*      */     } 
/* 2065 */     if (expiresAfterWrite()) {
/* 2066 */       writeOrderDeque().remove(node);
/* 2067 */     } else if (expiresVariable()) {
/* 2068 */       timerWheel().deschedule(node);
/*      */     } 
/*      */     
/* 2071 */     synchronized (node) {
/* 2072 */       logIfAlive(node);
/* 2073 */       makeDead(node);
/*      */     } 
/*      */     
/* 2076 */     if (cause[0] != null) {
/* 2077 */       notifyRemoval(key, value[0], cause[0]);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean containsKey(Object key) {
/* 2083 */     Node<K, V> node = this.data.get(this.nodeFactory.newLookupKey(key));
/* 2084 */     return (node != null && node.getValue() != null && 
/* 2085 */       !hasExpired(node, expirationTicker().read()));
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean containsValue(Object value) {
/* 2090 */     Objects.requireNonNull(value);
/*      */     
/* 2092 */     long now = expirationTicker().read();
/* 2093 */     for (Node<K, V> node : this.data.values()) {
/* 2094 */       if (node.containsValue(value) && !hasExpired(node, now) && node.getKey() != null) {
/* 2095 */         return true;
/*      */       }
/*      */     } 
/* 2098 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public V get(Object key) {
/* 2103 */     return getIfPresent(key, false);
/*      */   }
/*      */ 
/*      */   
/*      */   public V getIfPresent(Object key, boolean recordStats) {
/* 2108 */     Node<K, V> node = this.data.get(this.nodeFactory.newLookupKey(key));
/* 2109 */     if (node == null) {
/* 2110 */       if (recordStats) {
/* 2111 */         statsCounter().recordMisses(1);
/*      */       }
/* 2113 */       if (drainStatusOpaque() == 1) {
/* 2114 */         scheduleDrainBuffers();
/*      */       }
/* 2116 */       return null;
/*      */     } 
/*      */     
/* 2119 */     V value = node.getValue();
/* 2120 */     long now = expirationTicker().read();
/* 2121 */     if (hasExpired(node, now) || (collectValues() && value == null)) {
/* 2122 */       if (recordStats) {
/* 2123 */         statsCounter().recordMisses(1);
/*      */       }
/* 2125 */       scheduleDrainBuffers();
/* 2126 */       return null;
/*      */     } 
/*      */     
/* 2129 */     if (!isComputingAsync(node)) {
/*      */       
/* 2131 */       K castedKey = (K)key;
/* 2132 */       setAccessTime(node, now);
/* 2133 */       tryExpireAfterRead(node, castedKey, value, expiry(), now);
/*      */     } 
/* 2135 */     V refreshed = afterRead(node, now, recordStats);
/* 2136 */     return (refreshed == null) ? value : refreshed;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public V getIfPresentQuietly(Object key) {
/* 2142 */     Node<K, V> node = this.data.get(this.nodeFactory.newLookupKey(key)); V value;
/* 2143 */     if (node == null || (value = node.getValue()) == null || 
/* 2144 */       hasExpired(node, expirationTicker().read())) {
/* 2145 */       return null;
/*      */     }
/* 2147 */     return value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public K getKey(K key) {
/* 2159 */     Node<K, V> node = this.data.get(this.nodeFactory.newLookupKey(key));
/* 2160 */     if (node == null) {
/* 2161 */       if (drainStatusOpaque() == 1) {
/* 2162 */         scheduleDrainBuffers();
/*      */       }
/* 2164 */       return null;
/*      */     } 
/* 2166 */     afterRead(node, 0L, false);
/* 2167 */     return node.getKey();
/*      */   }
/*      */ 
/*      */   
/*      */   public Map<K, V> getAllPresent(Iterable<? extends K> keys) {
/* 2172 */     LinkedHashMap<Object, Object> result = new LinkedHashMap<>(Caffeine.calculateHashMapCapacity(keys));
/* 2173 */     for (K key : keys) {
/* 2174 */       result.put(key, null);
/*      */     }
/*      */     
/* 2177 */     int uniqueKeys = result.size();
/* 2178 */     long now = expirationTicker().read();
/* 2179 */     for (Iterator<Map.Entry<Object, Object>> iter = result.entrySet().iterator(); iter.hasNext(); ) {
/*      */       
/* 2181 */       Map.Entry<Object, Object> entry = iter.next();
/* 2182 */       Node<K, V> node = this.data.get(this.nodeFactory.newLookupKey(entry.getKey())); V value;
/* 2183 */       if (node == null || (value = node.getValue()) == null || hasExpired(node, now)) {
/* 2184 */         iter.remove(); continue;
/*      */       } 
/* 2186 */       if (!isComputingAsync(node)) {
/*      */         
/* 2188 */         K castedKey = (K)entry.getKey();
/* 2189 */         tryExpireAfterRead(node, castedKey, value, expiry(), now);
/* 2190 */         setAccessTime(node, now);
/*      */       } 
/* 2192 */       V refreshed = afterRead(node, now, false);
/* 2193 */       if (refreshed == null) {
/* 2194 */         entry.setValue(value); continue;
/*      */       } 
/* 2196 */       entry.setValue(refreshed);
/*      */     } 
/*      */ 
/*      */     
/* 2200 */     statsCounter().recordHits(result.size());
/* 2201 */     statsCounter().recordMisses(uniqueKeys - result.size());
/*      */ 
/*      */     
/* 2204 */     LinkedHashMap<Object, Object> linkedHashMap1 = result;
/* 2205 */     return Collections.unmodifiableMap((Map)linkedHashMap1);
/*      */   }
/*      */ 
/*      */   
/*      */   public void putAll(Map<? extends K, ? extends V> map) {
/* 2210 */     map.forEach(this::put);
/*      */   }
/*      */ 
/*      */   
/*      */   public V put(K key, V value) {
/* 2215 */     return put(key, value, expiry(), false);
/*      */   }
/*      */ 
/*      */   
/*      */   public V putIfAbsent(K key, V value) {
/* 2220 */     return put(key, value, expiry(), true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   V put(K key, V value, Expiry<K, V> expiry, boolean onlyIfAbsent) {
/* 2234 */     Objects.requireNonNull(key);
/* 2235 */     Objects.requireNonNull(value);
/*      */     
/* 2237 */     Node<K, V> node = null;
/* 2238 */     long now = expirationTicker().read();
/* 2239 */     int newWeight = this.weigher.weigh(key, value);
/* 2240 */     Object lookupKey = this.nodeFactory.newLookupKey(key);
/* 2241 */     for (int attempts = 1;; attempts++) {
/* 2242 */       Node<K, V> prior = this.data.get(lookupKey);
/* 2243 */       if (prior == null) {
/* 2244 */         if (node == null) {
/* 2245 */           node = this.nodeFactory.newNode(key, keyReferenceQueue(), value, 
/* 2246 */               valueReferenceQueue(), newWeight, now);
/* 2247 */           setVariableTime(node, expireAfterCreate(key, value, expiry, now));
/*      */         } 
/* 2249 */         prior = this.data.putIfAbsent(node.getKeyReference(), node);
/* 2250 */         if (prior == null) {
/* 2251 */           afterWrite(new AddTask(node, newWeight));
/* 2252 */           return null;
/* 2253 */         }  if (onlyIfAbsent) {
/*      */           
/* 2255 */           V currentValue = prior.getValue();
/* 2256 */           if (currentValue != null && !hasExpired(prior, now)) {
/* 2257 */             if (!isComputingAsync(prior)) {
/* 2258 */               tryExpireAfterRead(prior, key, currentValue, expiry(), now);
/* 2259 */               setAccessTime(prior, now);
/*      */             } 
/* 2261 */             afterRead(prior, now, false);
/* 2262 */             return currentValue;
/*      */           } 
/*      */         } 
/* 2265 */       } else if (onlyIfAbsent) {
/*      */         
/* 2267 */         V currentValue = prior.getValue();
/* 2268 */         if (currentValue != null && !hasExpired(prior, now)) {
/* 2269 */           if (!isComputingAsync(prior)) {
/* 2270 */             tryExpireAfterRead(prior, key, currentValue, expiry(), now);
/* 2271 */             setAccessTime(prior, now);
/*      */           } 
/* 2273 */           afterRead(prior, now, false);
/* 2274 */           return currentValue;
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2281 */       if (!prior.isAlive()) {
/*      */ 
/*      */         
/* 2284 */         if ((attempts & 0x3FF) != 0) {
/* 2285 */           Thread.onSpinWait();
/*      */ 
/*      */ 
/*      */         
/*      */         }
/*      */         else {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 2295 */           this.data.computeIfPresent(lookupKey, (k, n) -> {
/*      */                 requireIsAlive(key, n);
/*      */                 
/*      */                 return n;
/*      */               });
/*      */         } 
/*      */       } else {
/*      */         Node<K, V> node1;
/*      */         
/*      */         int weightedDifference;
/* 2305 */         boolean expired = false;
/* 2306 */         boolean mayUpdate = true;
/* 2307 */         boolean exceedsTolerance = false;
/* 2308 */         synchronized (prior) {
/* 2309 */           if (!prior.isAlive()) {
/*      */           
/*      */           } else {
/* 2312 */             long varTime; V oldValue = prior.getValue();
/* 2313 */             int oldWeight = prior.getWeight();
/* 2314 */             if (oldValue == null) {
/* 2315 */               varTime = expireAfterCreate(key, value, expiry, now);
/* 2316 */               notifyEviction(key, (V)null, RemovalCause.COLLECTED);
/* 2317 */             } else if (hasExpired(prior, now)) {
/* 2318 */               expired = true;
/* 2319 */               varTime = expireAfterCreate(key, value, expiry, now);
/* 2320 */               notifyEviction(key, oldValue, RemovalCause.EXPIRED);
/* 2321 */             } else if (onlyIfAbsent) {
/* 2322 */               mayUpdate = false;
/* 2323 */               varTime = expireAfterRead(prior, key, value, expiry, now);
/*      */             } else {
/* 2325 */               varTime = expireAfterUpdate(prior, key, value, expiry, now);
/*      */             } 
/*      */             
/* 2328 */             if (mayUpdate) {
/*      */ 
/*      */ 
/*      */               
/* 2332 */               exceedsTolerance = ((expiresAfterWrite() && now - prior.getWriteTime() > EXPIRE_WRITE_TOLERANCE) || (expiresVariable() && Math.abs(varTime - prior.getVariableTime()) > EXPIRE_WRITE_TOLERANCE));
/*      */               
/* 2334 */               prior.setValue(value, valueReferenceQueue());
/* 2335 */               prior.setWeight(newWeight);
/* 2336 */               setWriteTime(prior, now);
/*      */               
/* 2338 */               discardRefresh(prior.getKeyReference());
/*      */             } 
/*      */             
/* 2341 */             setVariableTime(prior, varTime);
/* 2342 */             setAccessTime(prior, now);
/*      */ 
/*      */             
/* 2345 */             if (expired) {
/* 2346 */               notifyRemoval(key, oldValue, RemovalCause.EXPIRED);
/* 2347 */             } else if (oldValue == null) {
/* 2348 */               notifyRemoval(key, (V)null, RemovalCause.COLLECTED);
/* 2349 */             } else if (mayUpdate) {
/* 2350 */               notifyOnReplace(key, oldValue, value);
/*      */             } 
/*      */             
/* 2353 */             weightedDifference = mayUpdate ? (newWeight - oldWeight) : 0;
/* 2354 */             if (oldValue == null || weightedDifference != 0 || expired) {
/* 2355 */               afterWrite(new UpdateTask(prior, weightedDifference));
/* 2356 */             } else if (!onlyIfAbsent && exceedsTolerance) {
/* 2357 */               afterWrite(new UpdateTask(prior, weightedDifference));
/*      */             } else {
/* 2359 */               if (mayUpdate) {
/* 2360 */                 setWriteTime(prior, now);
/*      */               }
/* 2362 */               afterRead(prior, now, false);
/*      */             } 
/*      */             
/* 2365 */             return expired ? null : oldValue;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   public V remove(Object key) {
/* 2372 */     K castKey = (K)key;
/*      */     
/* 2374 */     Node[] arrayOfNode = new Node[1];
/*      */     
/* 2376 */     V[] oldValue = (V[])new Object[1];
/* 2377 */     RemovalCause[] cause = new RemovalCause[1];
/* 2378 */     Object lookupKey = this.nodeFactory.newLookupKey(key);
/*      */     
/* 2380 */     this.data.computeIfPresent(lookupKey, (k, n) -> {
/*      */           synchronized (n) {
/*      */             requireIsAlive(key, n);
/*      */             
/*      */             oldValue[0] = n.getValue();
/*      */             if (oldValue[0] == null) {
/*      */               cause[0] = RemovalCause.COLLECTED;
/*      */             } else if (hasExpired((Node)n, expirationTicker().read())) {
/*      */               cause[0] = RemovalCause.EXPIRED;
/*      */             } else {
/*      */               cause[0] = RemovalCause.EXPLICIT;
/*      */             } 
/*      */             if (cause[0].wasEvicted()) {
/*      */               notifyEviction((K)castKey, (V)oldValue[0], cause[0]);
/*      */             }
/*      */             discardRefresh(lookupKey);
/*      */             node[0] = n;
/*      */             n.retire();
/*      */           } 
/*      */           return null;
/*      */         });
/* 2401 */     if (cause[0] != null) {
/* 2402 */       afterWrite(new RemovalTask(arrayOfNode[0]));
/* 2403 */       notifyRemoval(castKey, oldValue[0], cause[0]);
/*      */     } 
/* 2405 */     return (cause[0] == RemovalCause.EXPLICIT) ? oldValue[0] : null;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean remove(Object key, Object value) {
/* 2410 */     Objects.requireNonNull(key);
/* 2411 */     if (value == null) {
/* 2412 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 2416 */     Node[] arrayOfNode = new Node[1];
/*      */     
/* 2418 */     K[] oldKey = (K[])new Object[1];
/*      */     
/* 2420 */     V[] oldValue = (V[])new Object[1];
/* 2421 */     RemovalCause[] cause = new RemovalCause[1];
/* 2422 */     Object lookupKey = this.nodeFactory.newLookupKey(key);
/*      */     
/* 2424 */     this.data.computeIfPresent(lookupKey, (kR, node) -> {
/*      */           synchronized (node) {
/*      */             requireIsAlive(key, node);
/*      */             
/*      */             oldKey[0] = node.getKey();
/*      */             oldValue[0] = node.getValue();
/*      */             if (oldKey[0] == null || oldValue[0] == null) {
/*      */               cause[0] = RemovalCause.COLLECTED;
/*      */             } else if (hasExpired((Node)node, expirationTicker().read())) {
/*      */               cause[0] = RemovalCause.EXPIRED;
/*      */             } else if (node.containsValue(value)) {
/*      */               cause[0] = RemovalCause.EXPLICIT;
/*      */             } else {
/*      */               return node;
/*      */             } 
/*      */             if (cause[0].wasEvicted()) {
/*      */               notifyEviction((K)oldKey[0], (V)oldValue[0], cause[0]);
/*      */             }
/*      */             discardRefresh(lookupKey);
/*      */             removed[0] = node;
/*      */             node.retire();
/*      */             return null;
/*      */           } 
/*      */         });
/* 2448 */     if (arrayOfNode[0] == null) {
/* 2449 */       return false;
/*      */     }
/* 2451 */     afterWrite(new RemovalTask(arrayOfNode[0]));
/* 2452 */     notifyRemoval(oldKey[0], oldValue[0], cause[0]);
/*      */     
/* 2454 */     return (cause[0] == RemovalCause.EXPLICIT);
/*      */   }
/*      */ 
/*      */   
/*      */   public V replace(K key, V value) {
/* 2459 */     Objects.requireNonNull(key);
/* 2460 */     Objects.requireNonNull(value);
/*      */     
/* 2462 */     int[] oldWeight = new int[1];
/*      */     
/* 2464 */     K[] nodeKey = (K[])new Object[1];
/*      */     
/* 2466 */     V[] oldValue = (V[])new Object[1];
/* 2467 */     long[] now = new long[1];
/* 2468 */     int weight = this.weigher.weigh(key, value);
/* 2469 */     Node<K, V> node = this.data.computeIfPresent(this.nodeFactory.newLookupKey(key), (k, n) -> {
/*      */           synchronized (n) {
/*      */             requireIsAlive(key, n);
/*      */             
/*      */             nodeKey[0] = n.getKey();
/*      */             
/*      */             oldValue[0] = n.getValue();
/*      */             
/*      */             oldWeight[0] = n.getWeight();
/*      */             
/*      */             if (nodeKey[0] == null || oldValue[0] == null || hasExpired((Node)n, now[0] = expirationTicker().read())) {
/*      */               oldValue[0] = null;
/*      */               return n;
/*      */             } 
/*      */             long varTime = expireAfterUpdate((Node)n, (K)key, (V)value, expiry(), now[0]);
/*      */             n.setValue(value, valueReferenceQueue());
/*      */             n.setWeight(weight);
/*      */             setVariableTime((Node)n, varTime);
/*      */             setAccessTime((Node)n, now[0]);
/*      */             setWriteTime((Node)n, now[0]);
/*      */             discardRefresh(k);
/*      */             return n;
/*      */           } 
/*      */         });
/* 2493 */     if (oldValue[0] == null) {
/* 2494 */       return null;
/*      */     }
/*      */     
/* 2497 */     int weightedDifference = weight - oldWeight[0];
/* 2498 */     if (expiresAfterWrite() || weightedDifference != 0) {
/* 2499 */       afterWrite(new UpdateTask(node, weightedDifference));
/*      */     } else {
/* 2501 */       afterRead(node, now[0], false);
/*      */     } 
/*      */     
/* 2504 */     notifyOnReplace(nodeKey[0], oldValue[0], value);
/* 2505 */     return oldValue[0];
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean replace(K key, V oldValue, V newValue) {
/* 2510 */     return replace(key, oldValue, newValue, true);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean replace(K key, V oldValue, V newValue, boolean shouldDiscardRefresh) {
/* 2515 */     Objects.requireNonNull(key);
/* 2516 */     Objects.requireNonNull(oldValue);
/* 2517 */     Objects.requireNonNull(newValue);
/*      */     
/* 2519 */     int weight = this.weigher.weigh(key, newValue);
/* 2520 */     boolean[] replaced = new boolean[1];
/*      */     
/* 2522 */     K[] nodeKey = (K[])new Object[1];
/*      */     
/* 2524 */     V[] prevValue = (V[])new Object[1];
/* 2525 */     int[] oldWeight = new int[1];
/* 2526 */     long[] now = new long[1];
/* 2527 */     Node<K, V> node = this.data.computeIfPresent(this.nodeFactory.newLookupKey(key), (k, n) -> {
/*      */           synchronized (n) {
/*      */             requireIsAlive(key, n);
/*      */             
/*      */             nodeKey[0] = n.getKey();
/*      */             
/*      */             prevValue[0] = n.getValue();
/*      */             
/*      */             oldWeight[0] = n.getWeight();
/*      */             
/*      */             if (nodeKey[0] == null || prevValue[0] == null || !n.containsValue(oldValue) || hasExpired((Node)n, now[0] = expirationTicker().read())) {
/*      */               return n;
/*      */             }
/*      */             
/*      */             long varTime = expireAfterUpdate((Node)n, (K)key, (V)newValue, expiry(), now[0]);
/*      */             n.setValue(newValue, valueReferenceQueue());
/*      */             n.setWeight(weight);
/*      */             setVariableTime((Node)n, varTime);
/*      */             setAccessTime((Node)n, now[0]);
/*      */             setWriteTime((Node)n, now[0]);
/*      */             replaced[0] = true;
/*      */             if (shouldDiscardRefresh) {
/*      */               discardRefresh(k);
/*      */             }
/*      */           } 
/*      */           return n;
/*      */         });
/* 2554 */     if (!replaced[0]) {
/* 2555 */       return false;
/*      */     }
/*      */     
/* 2558 */     int weightedDifference = weight - oldWeight[0];
/* 2559 */     if (expiresAfterWrite() || weightedDifference != 0) {
/* 2560 */       afterWrite(new UpdateTask(node, weightedDifference));
/*      */     } else {
/* 2562 */       afterRead(node, now[0], false);
/*      */     } 
/*      */     
/* 2565 */     notifyOnReplace(nodeKey[0], prevValue[0], newValue);
/* 2566 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void replaceAll(BiFunction<? super K, ? super V, ? extends V> function) {
/* 2571 */     Objects.requireNonNull(function);
/*      */     
/* 2573 */     BiFunction<K, V, V> remappingFunction = (key, oldValue) -> Objects.requireNonNull(function.apply(key, oldValue));
/*      */     
/* 2575 */     for (K key : keySet()) {
/* 2576 */       long[] now = { expirationTicker().read() };
/* 2577 */       Object lookupKey = this.nodeFactory.newLookupKey(key);
/* 2578 */       remap(key, lookupKey, remappingFunction, expiry(), now, false);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction, boolean recordStats, boolean recordLoad) {
/* 2585 */     Objects.requireNonNull(key);
/* 2586 */     Objects.requireNonNull(mappingFunction);
/* 2587 */     long now = expirationTicker().read();
/*      */ 
/*      */     
/* 2590 */     Node<K, V> node = this.data.get(this.nodeFactory.newLookupKey(key));
/* 2591 */     if (node != null) {
/* 2592 */       V value = node.getValue();
/* 2593 */       if (value != null && !hasExpired(node, now)) {
/* 2594 */         if (!isComputingAsync(node)) {
/* 2595 */           tryExpireAfterRead(node, key, value, expiry(), now);
/* 2596 */           setAccessTime(node, now);
/*      */         } 
/* 2598 */         V refreshed = afterRead(node, now, recordStats);
/* 2599 */         return (refreshed == null) ? value : refreshed;
/*      */       } 
/*      */     } 
/* 2602 */     if (recordStats) {
/* 2603 */       mappingFunction = statsAware(mappingFunction, recordLoad);
/*      */     }
/* 2605 */     Object keyRef = this.nodeFactory.newReferenceKey(key, keyReferenceQueue());
/* 2606 */     return doComputeIfAbsent(key, keyRef, mappingFunction, new long[] { now }, recordStats);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   V doComputeIfAbsent(K key, Object keyRef, Function<? super K, ? extends V> mappingFunction, long[] now, boolean recordStats) {
/* 2613 */     V[] oldValue = (V[])new Object[1];
/*      */     
/* 2615 */     V[] newValue = (V[])new Object[1];
/*      */     
/* 2617 */     K[] nodeKey = (K[])new Object[1];
/*      */     
/* 2619 */     Node[] arrayOfNode = new Node[1];
/*      */     
/* 2621 */     int[] weight = new int[2];
/* 2622 */     RemovalCause[] cause = new RemovalCause[1];
/* 2623 */     Node<K, V> node = this.data.compute(keyRef, (k, n) -> {
/*      */           if (n == null) {
/*      */             newValue[0] = mappingFunction.apply(key);
/*      */             
/*      */             if (newValue[0] == null) {
/*      */               return null;
/*      */             }
/*      */             
/*      */             now[0] = expirationTicker().read();
/*      */             
/*      */             weight[1] = this.weigher.weigh((K)key, (V)newValue[0]);
/*      */             
/*      */             n = this.nodeFactory.newNode((K)key, keyReferenceQueue(), (V)newValue[0], valueReferenceQueue(), weight[1], now[0]);
/*      */             
/*      */             setVariableTime(n, expireAfterCreate((K)key, (V)newValue[0], expiry(), now[0]));
/*      */             
/*      */             return n;
/*      */           } 
/*      */           synchronized (n) {
/*      */             requireIsAlive(key, n);
/*      */             nodeKey[0] = n.getKey();
/*      */             weight[0] = n.getWeight();
/*      */             oldValue[0] = n.getValue();
/*      */             if (nodeKey[0] == null || oldValue[0] == null) {
/*      */               cause[0] = RemovalCause.COLLECTED;
/*      */             } else if (hasExpired(n, now[0])) {
/*      */               cause[0] = RemovalCause.EXPIRED;
/*      */             } else {
/*      */               return n;
/*      */             } 
/*      */             if (cause[0].wasEvicted()) {
/*      */               notifyEviction((K)nodeKey[0], (V)oldValue[0], cause[0]);
/*      */             }
/*      */             newValue[0] = mappingFunction.apply(key);
/*      */             if (newValue[0] == null) {
/*      */               removed[0] = n;
/*      */               n.retire();
/*      */               return null;
/*      */             } 
/*      */             now[0] = expirationTicker().read();
/*      */             weight[1] = this.weigher.weigh((K)key, (V)newValue[0]);
/*      */             long varTime = expireAfterCreate((K)key, (V)newValue[0], expiry(), now[0]);
/*      */             n.setValue((V)newValue[0], valueReferenceQueue());
/*      */             n.setWeight(weight[1]);
/*      */             setVariableTime(n, varTime);
/*      */             setAccessTime(n, now[0]);
/*      */             setWriteTime(n, now[0]);
/*      */             discardRefresh(k);
/*      */             return n;
/*      */           } 
/*      */         });
/* 2674 */     if (cause[0] != null) {
/* 2675 */       if (cause[0].wasEvicted()) {
/* 2676 */         statsCounter().recordEviction(weight[0], cause[0]);
/*      */       }
/* 2678 */       notifyRemoval(nodeKey[0], oldValue[0], cause[0]);
/*      */     } 
/* 2680 */     if (node == null) {
/* 2681 */       if (arrayOfNode[0] != null) {
/* 2682 */         afterWrite(new RemovalTask(arrayOfNode[0]));
/*      */       }
/* 2684 */       return null;
/*      */     } 
/* 2686 */     if (newValue[0] == null) {
/* 2687 */       if (!isComputingAsync(node)) {
/* 2688 */         tryExpireAfterRead(node, key, oldValue[0], expiry(), now[0]);
/* 2689 */         setAccessTime(node, now[0]);
/*      */       } 
/*      */       
/* 2692 */       afterRead(node, now[0], recordStats);
/* 2693 */       return oldValue[0];
/*      */     } 
/* 2695 */     if (oldValue[0] == null && cause[0] == null) {
/* 2696 */       afterWrite(new AddTask(node, weight[1]));
/*      */     } else {
/* 2698 */       int weightedDifference = weight[1] - weight[0];
/* 2699 */       afterWrite(new UpdateTask(node, weightedDifference));
/*      */     } 
/*      */     
/* 2702 */     return newValue[0];
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public V computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
/* 2708 */     Objects.requireNonNull(key);
/* 2709 */     Objects.requireNonNull(remappingFunction);
/*      */ 
/*      */     
/* 2712 */     Object lookupKey = this.nodeFactory.newLookupKey(key);
/* 2713 */     Node<K, V> node = this.data.get(lookupKey);
/*      */     
/* 2715 */     if (node == null)
/* 2716 */       return null;  long now;
/* 2717 */     if (node.getValue() == null || hasExpired(node, now = expirationTicker().read())) {
/* 2718 */       scheduleDrainBuffers();
/* 2719 */       return null;
/*      */     } 
/*      */ 
/*      */     
/* 2723 */     BiFunction<? super K, ? super V, ? extends V> statsAwareRemappingFunction = statsAware(remappingFunction, true, true);
/* 2724 */     return remap(key, lookupKey, statsAwareRemappingFunction, 
/* 2725 */         expiry(), new long[] { now }, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public V compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction, Expiry<? super K, ? super V> expiry, boolean recordLoad, boolean recordLoadFailure) {
/* 2733 */     Objects.requireNonNull(key);
/* 2734 */     Objects.requireNonNull(remappingFunction);
/*      */     
/* 2736 */     long[] now = { expirationTicker().read() };
/* 2737 */     Object keyRef = this.nodeFactory.newReferenceKey(key, keyReferenceQueue());
/*      */     
/* 2739 */     BiFunction<? super K, ? super V, ? extends V> statsAwareRemappingFunction = statsAware(remappingFunction, recordLoad, recordLoadFailure);
/* 2740 */     return remap(key, keyRef, statsAwareRemappingFunction, expiry, now, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public V merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
/* 2747 */     Objects.requireNonNull(key);
/* 2748 */     Objects.requireNonNull(value);
/* 2749 */     Objects.requireNonNull(remappingFunction);
/*      */     
/* 2751 */     long[] now = { expirationTicker().read() };
/* 2752 */     Object keyRef = this.nodeFactory.newReferenceKey(key, keyReferenceQueue());
/* 2753 */     BiFunction<? super K, ? super V, ? extends V> mergeFunction = (k, oldValue) -> (oldValue == null) ? value : statsAware(remappingFunction).apply(oldValue, value);
/*      */     
/* 2755 */     return remap(key, keyRef, mergeFunction, expiry(), now, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   V remap(K key, Object keyRef, BiFunction<? super K, ? super V, ? extends V> remappingFunction, Expiry<? super K, ? super V> expiry, long[] now, boolean computeIfAbsent) {
/* 2779 */     K[] nodeKey = (K[])new Object[1];
/*      */     
/* 2781 */     V[] oldValue = (V[])new Object[1];
/*      */     
/* 2783 */     V[] newValue = (V[])new Object[1];
/*      */     
/* 2785 */     Node[] arrayOfNode = new Node[1];
/*      */     
/* 2787 */     int[] weight = new int[2];
/* 2788 */     RemovalCause[] cause = new RemovalCause[1];
/*      */     
/* 2790 */     Node<K, V> node = this.data.compute(keyRef, (kr, n) -> {
/*      */           if (n == null) {
/*      */             if (!computeIfAbsent) {
/*      */               return null;
/*      */             }
/*      */             
/*      */             newValue[0] = remappingFunction.apply(key, null);
/*      */             
/*      */             if (newValue[0] == null) {
/*      */               return null;
/*      */             }
/*      */             
/*      */             now[0] = expirationTicker().read();
/*      */             
/*      */             weight[1] = this.weigher.weigh((K)key, (V)newValue[0]);
/*      */             
/*      */             long varTime = expireAfterCreate((K)key, (V)newValue[0], expiry, now[0]);
/*      */             
/*      */             n = this.nodeFactory.newNode(keyRef, (V)newValue[0], valueReferenceQueue(), weight[1], now[0]);
/*      */             
/*      */             setVariableTime(n, varTime);
/*      */             setAccessTime(n, now[0]);
/*      */             setWriteTime(n, now[0]);
/*      */             discardRefresh(key);
/*      */             return n;
/*      */           } 
/*      */           synchronized (n) {
/*      */             long varTime;
/*      */             requireIsAlive(key, n);
/*      */             nodeKey[0] = n.getKey();
/*      */             oldValue[0] = n.getValue();
/*      */             if (nodeKey[0] == null || oldValue[0] == null) {
/*      */               cause[0] = RemovalCause.COLLECTED;
/*      */             } else if (hasExpired(n, expirationTicker().read())) {
/*      */               cause[0] = RemovalCause.EXPIRED;
/*      */             } 
/*      */             if (cause[0] != null) {
/*      */               notifyEviction((K)nodeKey[0], (V)oldValue[0], cause[0]);
/*      */               if (!computeIfAbsent) {
/*      */                 removed[0] = n;
/*      */                 n.retire();
/*      */                 return null;
/*      */               } 
/*      */             } 
/*      */             newValue[0] = remappingFunction.apply(nodeKey[0], (cause[0] == null) ? oldValue[0] : null);
/*      */             if (newValue[0] == null) {
/*      */               if (cause[0] == null) {
/*      */                 cause[0] = RemovalCause.EXPLICIT;
/*      */                 discardRefresh(kr);
/*      */               } 
/*      */               removed[0] = n;
/*      */               n.retire();
/*      */               return null;
/*      */             } 
/*      */             weight[0] = n.getWeight();
/*      */             weight[1] = this.weigher.weigh((K)key, (V)newValue[0]);
/*      */             now[0] = expirationTicker().read();
/*      */             if (cause[0] == null) {
/*      */               if (newValue[0] != oldValue[0]) {
/*      */                 cause[0] = RemovalCause.REPLACED;
/*      */               }
/*      */               varTime = expireAfterUpdate(n, (K)key, (V)newValue[0], expiry, now[0]);
/*      */             } else {
/*      */               varTime = expireAfterCreate((K)key, (V)newValue[0], expiry, now[0]);
/*      */             } 
/*      */             n.setValue((V)newValue[0], valueReferenceQueue());
/*      */             n.setWeight(weight[1]);
/*      */             setVariableTime(n, varTime);
/*      */             setAccessTime(n, now[0]);
/*      */             setWriteTime(n, now[0]);
/*      */             discardRefresh(kr);
/*      */             return n;
/*      */           } 
/*      */         });
/* 2864 */     if (cause[0] != null) {
/* 2865 */       if (cause[0] == RemovalCause.REPLACED) {
/* 2866 */         notifyOnReplace(key, oldValue[0], newValue[0]);
/*      */       } else {
/* 2868 */         if (cause[0].wasEvicted()) {
/* 2869 */           statsCounter().recordEviction(weight[0], cause[0]);
/*      */         }
/* 2871 */         notifyRemoval(nodeKey[0], oldValue[0], cause[0]);
/*      */       } 
/*      */     }
/*      */     
/* 2875 */     if (arrayOfNode[0] != null) {
/* 2876 */       afterWrite(new RemovalTask(arrayOfNode[0]));
/* 2877 */     } else if (node != null) {
/*      */       
/* 2879 */       if (oldValue[0] == null && cause[0] == null) {
/* 2880 */         afterWrite(new AddTask(node, weight[1]));
/*      */       } else {
/* 2882 */         int weightedDifference = weight[1] - weight[0];
/* 2883 */         if (expiresAfterWrite() || weightedDifference != 0) {
/* 2884 */           afterWrite(new UpdateTask(node, weightedDifference));
/*      */         } else {
/* 2886 */           afterRead(node, now[0], false);
/* 2887 */           if (cause[0] != null && cause[0].wasEvicted()) {
/* 2888 */             scheduleDrainBuffers();
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/* 2893 */     return newValue[0];
/*      */   }
/*      */ 
/*      */   
/*      */   public void forEach(BiConsumer<? super K, ? super V> action) {
/* 2898 */     Objects.requireNonNull(action);
/*      */     
/* 2900 */     for (EntryIterator<K, V> iterator = new EntryIterator<>(this); iterator.hasNext(); ) {
/* 2901 */       action.accept(iterator.key, iterator.value);
/* 2902 */       iterator.advance();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public Set<K> keySet() {
/* 2908 */     Set<K> ks = this.keySet;
/* 2909 */     return (ks == null) ? (this.keySet = new KeySetView<>(this)) : ks;
/*      */   }
/*      */ 
/*      */   
/*      */   public Collection<V> values() {
/* 2914 */     Collection<V> vs = this.values;
/* 2915 */     return (vs == null) ? (this.values = new ValuesView<>(this)) : vs;
/*      */   }
/*      */ 
/*      */   
/*      */   public Set<Map.Entry<K, V>> entrySet() {
/* 2920 */     Set<Map.Entry<K, V>> es = this.entrySet;
/* 2921 */     return (es == null) ? (this.entrySet = new EntrySetView<>(this)) : es;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean equals(Object o) {
/* 2948 */     if (o == this)
/* 2949 */       return true; 
/* 2950 */     if (!(o instanceof Map)) {
/* 2951 */       return false;
/*      */     }
/*      */     
/* 2954 */     Map<?, ?> map = (Map<?, ?>)o;
/* 2955 */     if (size() != map.size()) {
/* 2956 */       return false;
/*      */     }
/*      */     
/* 2959 */     long now = expirationTicker().read();
/* 2960 */     for (Node<K, V> node : this.data.values()) {
/* 2961 */       K key = node.getKey();
/* 2962 */       V value = node.getValue();
/* 2963 */       if (key == null || value == null || 
/* 2964 */         !node.isAlive() || hasExpired(node, now)) {
/* 2965 */         scheduleDrainBuffers();
/* 2966 */         return false;
/*      */       } 
/* 2968 */       Object val = map.get(key);
/* 2969 */       if (val == null || (val != value && !val.equals(value))) {
/* 2970 */         return false;
/*      */       }
/*      */     } 
/*      */     
/* 2974 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int hashCode() {
/* 2980 */     int hash = 0;
/* 2981 */     long now = expirationTicker().read();
/* 2982 */     for (Node<K, V> node : this.data.values()) {
/* 2983 */       K key = node.getKey();
/* 2984 */       V value = node.getValue();
/* 2985 */       if (key == null || value == null || 
/* 2986 */         !node.isAlive() || hasExpired(node, now)) {
/* 2987 */         scheduleDrainBuffers(); continue;
/*      */       } 
/* 2989 */       hash += key.hashCode() ^ value.hashCode();
/*      */     } 
/*      */     
/* 2992 */     return hash;
/*      */   }
/*      */ 
/*      */   
/*      */   public String toString() {
/* 2997 */     StringBuilder result = (new StringBuilder()).append('{');
/* 2998 */     long now = expirationTicker().read();
/* 2999 */     for (Node<K, V> node : this.data.values()) {
/* 3000 */       K key = node.getKey();
/* 3001 */       V value = node.getValue();
/* 3002 */       if (key == null || value == null || 
/* 3003 */         !node.isAlive() || hasExpired(node, now)) {
/* 3004 */         scheduleDrainBuffers(); continue;
/*      */       } 
/* 3006 */       if (result.length() != 1) {
/* 3007 */         result.append(',').append(' ');
/*      */       }
/* 3009 */       result.append((key == this) ? "(this Map)" : key);
/* 3010 */       result.append('=');
/* 3011 */       result.append((value == this) ? "(this Map)" : value);
/*      */     } 
/*      */     
/* 3014 */     return result.append('}').toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   <T> T evictionOrder(boolean hottest, Function<V, V> transformer, Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) {
/*      */     Iterable<Node<K, V>> iterable;
/* 3028 */     Comparator<Node<K, V>> comparator = Comparator.comparingInt(node -> {
/*      */           K key = (K)node.getKey();
/*      */           
/*      */           return (key == null) ? 0 : frequencySketch().frequency(key);
/*      */         });
/* 3033 */     if (hottest) {
/* 3034 */       iterable = (() -> {
/*      */           LinkedDeque.PeekingIterator<Node<K, V>> secondary = LinkedDeque.PeekingIterator.comparing(accessOrderProbationDeque().descendingIterator(), accessOrderWindowDeque().descendingIterator(), comparator);
/*      */ 
/*      */ 
/*      */           
/*      */           return LinkedDeque.PeekingIterator.concat(accessOrderProtectedDeque().descendingIterator(), secondary);
/*      */         });
/*      */     } else {
/* 3042 */       iterable = (() -> {
/*      */           LinkedDeque.PeekingIterator<Node<K, V>> primary = LinkedDeque.PeekingIterator.comparing(accessOrderWindowDeque().iterator(), accessOrderProbationDeque().iterator(), comparator.reversed());
/*      */           
/*      */           return LinkedDeque.PeekingIterator.concat(primary, accessOrderProtectedDeque().iterator());
/*      */         });
/*      */     } 
/*      */     
/* 3049 */     return snapshot(iterable, transformer, mappingFunction);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   <T> T expireAfterAccessOrder(boolean oldest, Function<V, V> transformer, Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) {
/*      */     Iterable<Node<K, V>> iterable;
/* 3064 */     if (evicts()) {
/* 3065 */       iterable = (() -> {
/*      */           LinkedDeque.PeekingIterator<Node<K, V>> first;
/*      */           
/*      */           LinkedDeque.PeekingIterator<Node<K, V>> second;
/*      */           LinkedDeque.PeekingIterator<Node<K, V>> third;
/*      */           Comparator<Node<K, V>> comparator = Comparator.comparingLong(Node::getAccessTime);
/*      */           if (oldest) {
/*      */             first = accessOrderWindowDeque().iterator();
/*      */             second = accessOrderProbationDeque().iterator();
/*      */             third = accessOrderProtectedDeque().iterator();
/*      */           } else {
/*      */             comparator = comparator.reversed();
/*      */             first = accessOrderWindowDeque().descendingIterator();
/*      */             second = accessOrderProbationDeque().descendingIterator();
/*      */             third = accessOrderProtectedDeque().descendingIterator();
/*      */           } 
/*      */           return LinkedDeque.PeekingIterator.comparing(LinkedDeque.PeekingIterator.comparing(first, second, comparator), third, comparator);
/*      */         });
/*      */     } else {
/* 3084 */       Objects.requireNonNull(accessOrderWindowDeque()); iterable = oldest ? accessOrderWindowDeque() : accessOrderWindowDeque()::descendingIterator;
/*      */     } 
/* 3086 */     return snapshot(iterable, transformer, mappingFunction);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   <T> T snapshot(Iterable<Node<K, V>> iterable, Function<V, V> transformer, Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) {
/* 3099 */     Objects.requireNonNull(mappingFunction);
/* 3100 */     Objects.requireNonNull(transformer);
/* 3101 */     Objects.requireNonNull(iterable);
/*      */     
/* 3103 */     this.evictionLock.lock();
/*      */     try {
/* 3105 */       maintenance((Runnable)null);
/*      */ 
/*      */       
/* 3108 */       Stream<Node<K, V>> stream = StreamSupport.stream(Spliterators.spliteratorUnknownSize(iterable
/* 3109 */             .iterator(), 1297), false);
/*      */     
/*      */     }
/*      */     finally {
/*      */ 
/*      */       
/* 3115 */       this.evictionLock.unlock();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   Policy.CacheEntry<K, V> nodeToCacheEntry(Node<K, V> node, Function<V, V> transformer) {
/* 3121 */     V value = transformer.apply(node.getValue());
/* 3122 */     K key = node.getKey();
/*      */     long now;
/* 3124 */     if (key == null || value == null || !node.isAlive() || 
/* 3125 */       hasExpired(node, now = expirationTicker().read())) {
/* 3126 */       return null;
/*      */     }
/*      */     
/* 3129 */     long expiresAfter = Long.MAX_VALUE;
/* 3130 */     if (expiresAfterAccess()) {
/* 3131 */       expiresAfter = Math.min(expiresAfter, now - node.getAccessTime() + expiresAfterAccessNanos());
/*      */     }
/* 3133 */     if (expiresAfterWrite()) {
/* 3134 */       expiresAfter = Math.min(expiresAfter, (now & 0xFFFFFFFFFFFFFFFEL) - (node
/* 3135 */           .getWriteTime() & 0xFFFFFFFFFFFFFFFEL) + expiresAfterWriteNanos());
/*      */     }
/* 3137 */     if (expiresVariable()) {
/* 3138 */       expiresAfter = node.getVariableTime() - now;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 3143 */     long refreshableAt = refreshAfterWrite() ? (node.getWriteTime() + refreshAfterWriteNanos()) : (now + Long.MAX_VALUE);
/* 3144 */     int weight = node.getPolicyWeight();
/* 3145 */     return SnapshotEntry.forEntry(key, value, now, weight, now + expiresAfter, refreshableAt);
/*      */   }
/*      */   
/*      */   static final class SizeLimiter<K, V>
/*      */     implements Function<Stream<Policy.CacheEntry<K, V>>, Map<K, V>> {
/*      */     private final int expectedSize;
/*      */     private final long limit;
/*      */     
/*      */     SizeLimiter(int expectedSize, long limit) {
/* 3154 */       Caffeine.requireArgument((limit >= 0L));
/* 3155 */       this.expectedSize = expectedSize;
/* 3156 */       this.limit = limit;
/*      */     }
/*      */ 
/*      */     
/*      */     public Map<K, V> apply(Stream<Policy.CacheEntry<K, V>> stream) {
/* 3161 */       LinkedHashMap<K, V> map = new LinkedHashMap<>(Caffeine.calculateHashMapCapacity(this.expectedSize));
/* 3162 */       stream.limit(this.limit).forEach(entry -> map.put(entry.getKey(), entry.getValue()));
/* 3163 */       return Collections.unmodifiableMap(map);
/*      */     }
/*      */   }
/*      */   
/*      */   static final class WeightLimiter<K, V>
/*      */     implements Function<Stream<Policy.CacheEntry<K, V>>, Map<K, V>>
/*      */   {
/*      */     private final long weightLimit;
/*      */     private long weightedSize;
/*      */     
/*      */     WeightLimiter(long weightLimit) {
/* 3174 */       Caffeine.requireArgument((weightLimit >= 0L));
/* 3175 */       this.weightLimit = weightLimit;
/*      */     }
/*      */ 
/*      */     
/*      */     public Map<K, V> apply(Stream<Policy.CacheEntry<K, V>> stream) {
/* 3180 */       LinkedHashMap<K, V> map = new LinkedHashMap<>();
/* 3181 */       stream.takeWhile(entry -> {
/*      */             this.weightedSize = Math.addExact(this.weightedSize, entry.weight());
/*      */             return (this.weightedSize <= this.weightLimit);
/* 3184 */           }).forEach(entry -> map.put(entry.getKey(), entry.getValue()));
/* 3185 */       return Collections.unmodifiableMap(map);
/*      */     }
/*      */   }
/*      */   
/*      */   static final class KeySetView<K, V>
/*      */     extends AbstractSet<K> {
/*      */     final BoundedLocalCache<K, V> cache;
/*      */     
/*      */     KeySetView(BoundedLocalCache<K, V> cache) {
/* 3194 */       this.cache = Objects.<BoundedLocalCache<K, V>>requireNonNull(cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public int size() {
/* 3199 */       return this.cache.size();
/*      */     }
/*      */ 
/*      */     
/*      */     public void clear() {
/* 3204 */       this.cache.clear();
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean contains(Object o) {
/* 3209 */       return this.cache.containsKey(o);
/*      */     }
/*      */     
/*      */     public boolean removeAll(Collection<?> collection) {
/*      */       int i;
/* 3214 */       Objects.requireNonNull(collection);
/* 3215 */       boolean modified = false;
/* 3216 */       if (collection instanceof Set && collection.size() > size()) {
/* 3217 */         for (K key : this) {
/* 3218 */           if (collection.contains(key)) {
/* 3219 */             modified |= remove(key);
/*      */           }
/*      */         } 
/*      */       } else {
/* 3223 */         for (Object item : collection) {
/* 3224 */           i = modified | ((item != null && remove(item)) ? 1 : 0);
/*      */         }
/*      */       } 
/* 3227 */       return i;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean remove(Object o) {
/* 3232 */       return (this.cache.remove(o) != null);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean removeIf(Predicate<? super K> filter) {
/* 3237 */       Objects.requireNonNull(filter);
/* 3238 */       boolean modified = false;
/* 3239 */       for (K key : this) {
/* 3240 */         if (filter.test(key) && remove(key)) {
/* 3241 */           modified = true;
/*      */         }
/*      */       } 
/* 3244 */       return modified;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean retainAll(Collection<?> collection) {
/* 3249 */       Objects.requireNonNull(collection);
/* 3250 */       boolean modified = false;
/* 3251 */       for (K key : this) {
/* 3252 */         if (!collection.contains(key) && remove(key)) {
/* 3253 */           modified = true;
/*      */         }
/*      */       } 
/* 3256 */       return modified;
/*      */     }
/*      */ 
/*      */     
/*      */     public Iterator<K> iterator() {
/* 3261 */       return new BoundedLocalCache.KeyIterator<>(this.cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public Spliterator<K> spliterator() {
/* 3266 */       return new BoundedLocalCache.KeySpliterator<>(this.cache);
/*      */     }
/*      */   }
/*      */   
/*      */   static final class KeyIterator<K, V>
/*      */     implements Iterator<K> {
/*      */     final BoundedLocalCache.EntryIterator<K, V> iterator;
/*      */     
/*      */     KeyIterator(BoundedLocalCache<K, V> cache) {
/* 3275 */       this.iterator = new BoundedLocalCache.EntryIterator<>(cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean hasNext() {
/* 3280 */       return this.iterator.hasNext();
/*      */     }
/*      */ 
/*      */     
/*      */     public K next() {
/* 3285 */       return this.iterator.nextKey();
/*      */     }
/*      */ 
/*      */     
/*      */     public void remove() {
/* 3290 */       this.iterator.remove();
/*      */     }
/*      */   }
/*      */   
/*      */   static final class KeySpliterator<K, V>
/*      */     implements Spliterator<K> {
/*      */     final Spliterator<Node<K, V>> spliterator;
/*      */     final BoundedLocalCache<K, V> cache;
/*      */     
/*      */     KeySpliterator(BoundedLocalCache<K, V> cache) {
/* 3300 */       this(cache, cache.data.values().spliterator());
/*      */     }
/*      */     
/*      */     KeySpliterator(BoundedLocalCache<K, V> cache, Spliterator<Node<K, V>> spliterator) {
/* 3304 */       this.spliterator = Objects.<Spliterator<Node<K, V>>>requireNonNull(spliterator);
/* 3305 */       this.cache = Objects.<BoundedLocalCache<K, V>>requireNonNull(cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public void forEachRemaining(Consumer<? super K> action) {
/* 3310 */       Objects.requireNonNull(action);
/* 3311 */       Consumer<Node<K, V>> consumer = node -> {
/*      */           K key = (K)node.getKey();
/*      */           V value = (V)node.getValue();
/*      */           long now = this.cache.expirationTicker().read();
/*      */           if (key != null && value != null && node.isAlive() && !this.cache.hasExpired(node, now)) {
/*      */             action.accept(key);
/*      */           }
/*      */         };
/* 3319 */       this.spliterator.forEachRemaining(consumer);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean tryAdvance(Consumer<? super K> action) {
/* 3324 */       Objects.requireNonNull(action);
/* 3325 */       boolean[] advanced = { false };
/* 3326 */       Consumer<Node<K, V>> consumer = node -> {
/*      */           K key = (K)node.getKey();
/*      */           V value = (V)node.getValue();
/*      */           long now = this.cache.expirationTicker().read();
/*      */           if (key != null && value != null && node.isAlive() && !this.cache.hasExpired(node, now)) {
/*      */             action.accept(key);
/*      */             advanced[0] = true;
/*      */           } 
/*      */         };
/* 3335 */       while (this.spliterator.tryAdvance(consumer)) {
/* 3336 */         if (advanced[0]) {
/* 3337 */           return true;
/*      */         }
/*      */       } 
/* 3340 */       return false;
/*      */     }
/*      */ 
/*      */     
/*      */     public Spliterator<K> trySplit() {
/* 3345 */       Spliterator<Node<K, V>> split = this.spliterator.trySplit();
/* 3346 */       return (split == null) ? null : new KeySpliterator(this.cache, split);
/*      */     }
/*      */ 
/*      */     
/*      */     public long estimateSize() {
/* 3351 */       return this.spliterator.estimateSize();
/*      */     }
/*      */ 
/*      */     
/*      */     public int characteristics() {
/* 3356 */       return 4353;
/*      */     }
/*      */   }
/*      */   
/*      */   static final class ValuesView<K, V>
/*      */     extends AbstractCollection<V> {
/*      */     final BoundedLocalCache<K, V> cache;
/*      */     
/*      */     ValuesView(BoundedLocalCache<K, V> cache) {
/* 3365 */       this.cache = Objects.<BoundedLocalCache<K, V>>requireNonNull(cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public int size() {
/* 3370 */       return this.cache.size();
/*      */     }
/*      */ 
/*      */     
/*      */     public void clear() {
/* 3375 */       this.cache.clear();
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean contains(Object o) {
/* 3380 */       return this.cache.containsValue(o);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean removeAll(Collection<?> collection) {
/* 3386 */       Objects.requireNonNull(collection);
/* 3387 */       boolean modified = false;
/* 3388 */       for (BoundedLocalCache.EntryIterator<K, V> iterator = new BoundedLocalCache.EntryIterator<>(this.cache); iterator.hasNext(); ) {
/* 3389 */         if (collection.contains(iterator.value) && this.cache.remove(iterator.key, iterator.value)) {
/* 3390 */           modified = true;
/*      */         }
/* 3392 */         iterator.advance();
/*      */       } 
/* 3394 */       return modified;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean remove(Object o) {
/* 3400 */       if (o == null) {
/* 3401 */         return false;
/*      */       }
/* 3403 */       for (BoundedLocalCache.EntryIterator<K, V> iterator = new BoundedLocalCache.EntryIterator<>(this.cache); iterator.hasNext(); ) {
/* 3404 */         if (o.equals(iterator.value) && this.cache.remove(iterator.key, iterator.value)) {
/* 3405 */           return true;
/*      */         }
/* 3407 */         iterator.advance();
/*      */       } 
/* 3409 */       return false;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean removeIf(Predicate<? super V> filter) {
/* 3415 */       Objects.requireNonNull(filter);
/* 3416 */       boolean modified = false;
/* 3417 */       for (BoundedLocalCache.EntryIterator<K, V> iterator = new BoundedLocalCache.EntryIterator<>(this.cache); iterator.hasNext(); ) {
/* 3418 */         if (filter.test(iterator.value)) {
/* 3419 */           modified |= this.cache.remove(iterator.key, iterator.value);
/*      */         }
/* 3421 */         iterator.advance();
/*      */       } 
/* 3423 */       return modified;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean retainAll(Collection<?> collection) {
/* 3429 */       Objects.requireNonNull(collection);
/* 3430 */       boolean modified = false;
/* 3431 */       for (BoundedLocalCache.EntryIterator<K, V> iterator = new BoundedLocalCache.EntryIterator<>(this.cache); iterator.hasNext(); ) {
/* 3432 */         if (!collection.contains(iterator.value) && this.cache.remove(iterator.key, iterator.value)) {
/* 3433 */           modified = true;
/*      */         }
/* 3435 */         iterator.advance();
/*      */       } 
/* 3437 */       return modified;
/*      */     }
/*      */ 
/*      */     
/*      */     public Iterator<V> iterator() {
/* 3442 */       return new BoundedLocalCache.ValueIterator<>(this.cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public Spliterator<V> spliterator() {
/* 3447 */       return new BoundedLocalCache.ValueSpliterator<>(this.cache);
/*      */     }
/*      */   }
/*      */   
/*      */   static final class ValueIterator<K, V>
/*      */     implements Iterator<V> {
/*      */     final BoundedLocalCache.EntryIterator<K, V> iterator;
/*      */     
/*      */     ValueIterator(BoundedLocalCache<K, V> cache) {
/* 3456 */       this.iterator = new BoundedLocalCache.EntryIterator<>(cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean hasNext() {
/* 3461 */       return this.iterator.hasNext();
/*      */     }
/*      */ 
/*      */     
/*      */     public V next() {
/* 3466 */       return this.iterator.nextValue();
/*      */     }
/*      */ 
/*      */     
/*      */     public void remove() {
/* 3471 */       this.iterator.remove();
/*      */     }
/*      */   }
/*      */   
/*      */   static final class ValueSpliterator<K, V>
/*      */     implements Spliterator<V> {
/*      */     final Spliterator<Node<K, V>> spliterator;
/*      */     final BoundedLocalCache<K, V> cache;
/*      */     
/*      */     ValueSpliterator(BoundedLocalCache<K, V> cache) {
/* 3481 */       this(cache, cache.data.values().spliterator());
/*      */     }
/*      */     
/*      */     ValueSpliterator(BoundedLocalCache<K, V> cache, Spliterator<Node<K, V>> spliterator) {
/* 3485 */       this.spliterator = Objects.<Spliterator<Node<K, V>>>requireNonNull(spliterator);
/* 3486 */       this.cache = Objects.<BoundedLocalCache<K, V>>requireNonNull(cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public void forEachRemaining(Consumer<? super V> action) {
/* 3491 */       Objects.requireNonNull(action);
/* 3492 */       Consumer<Node<K, V>> consumer = node -> {
/*      */           K key = (K)node.getKey();
/*      */           V value = (V)node.getValue();
/*      */           long now = this.cache.expirationTicker().read();
/*      */           if (key != null && value != null && node.isAlive() && !this.cache.hasExpired(node, now)) {
/*      */             action.accept(value);
/*      */           }
/*      */         };
/* 3500 */       this.spliterator.forEachRemaining(consumer);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean tryAdvance(Consumer<? super V> action) {
/* 3505 */       Objects.requireNonNull(action);
/* 3506 */       boolean[] advanced = { false };
/* 3507 */       long now = this.cache.expirationTicker().read();
/* 3508 */       Consumer<Node<K, V>> consumer = node -> {
/*      */           K key = (K)node.getKey();
/*      */           V value = (V)node.getValue();
/*      */           if (key != null && value != null && !this.cache.hasExpired(node, now) && node.isAlive()) {
/*      */             action.accept(value);
/*      */             advanced[0] = true;
/*      */           } 
/*      */         };
/* 3516 */       while (this.spliterator.tryAdvance(consumer)) {
/* 3517 */         if (advanced[0]) {
/* 3518 */           return true;
/*      */         }
/*      */       } 
/* 3521 */       return false;
/*      */     }
/*      */ 
/*      */     
/*      */     public Spliterator<V> trySplit() {
/* 3526 */       Spliterator<Node<K, V>> split = this.spliterator.trySplit();
/* 3527 */       return (split == null) ? null : new ValueSpliterator(this.cache, split);
/*      */     }
/*      */ 
/*      */     
/*      */     public long estimateSize() {
/* 3532 */       return this.spliterator.estimateSize();
/*      */     }
/*      */ 
/*      */     
/*      */     public int characteristics() {
/* 3537 */       return 4352;
/*      */     }
/*      */   }
/*      */   
/*      */   static final class EntrySetView<K, V>
/*      */     extends AbstractSet<Map.Entry<K, V>> {
/*      */     final BoundedLocalCache<K, V> cache;
/*      */     
/*      */     EntrySetView(BoundedLocalCache<K, V> cache) {
/* 3546 */       this.cache = Objects.<BoundedLocalCache<K, V>>requireNonNull(cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public int size() {
/* 3551 */       return this.cache.size();
/*      */     }
/*      */ 
/*      */     
/*      */     public void clear() {
/* 3556 */       this.cache.clear();
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean contains(Object o) {
/* 3561 */       if (!(o instanceof Map.Entry)) {
/* 3562 */         return false;
/*      */       }
/* 3564 */       Map.Entry<?, ?> entry = (Map.Entry<?, ?>)o;
/* 3565 */       Object key = entry.getKey();
/* 3566 */       Object value = entry.getValue();
/* 3567 */       if (key == null || value == null) {
/* 3568 */         return false;
/*      */       }
/* 3570 */       Node<K, V> node = this.cache.data.get(this.cache.nodeFactory.newLookupKey(key));
/* 3571 */       return (node != null && node.containsValue(value));
/*      */     }
/*      */     
/*      */     public boolean removeAll(Collection<?> collection) {
/*      */       int i;
/* 3576 */       Objects.requireNonNull(collection);
/* 3577 */       boolean modified = false;
/* 3578 */       if (collection instanceof Set && collection.size() > size()) {
/* 3579 */         for (Map.Entry<K, V> entry : this) {
/* 3580 */           if (collection.contains(entry)) {
/* 3581 */             modified |= remove(entry);
/*      */           }
/*      */         } 
/*      */       } else {
/* 3585 */         for (Object item : collection) {
/* 3586 */           i = modified | ((item != null && remove(item)) ? 1 : 0);
/*      */         }
/*      */       } 
/* 3589 */       return i;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean remove(Object o) {
/* 3594 */       if (!(o instanceof Map.Entry)) {
/* 3595 */         return false;
/*      */       }
/* 3597 */       Map.Entry<?, ?> entry = (Map.Entry<?, ?>)o;
/* 3598 */       Object key = entry.getKey();
/* 3599 */       return (key != null && this.cache.remove(key, entry.getValue()));
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean removeIf(Predicate<? super Map.Entry<K, V>> filter) {
/* 3604 */       Objects.requireNonNull(filter);
/* 3605 */       boolean modified = false;
/* 3606 */       for (Map.Entry<K, V> entry : this) {
/* 3607 */         if (filter.test(entry)) {
/* 3608 */           modified |= this.cache.remove(entry.getKey(), entry.getValue());
/*      */         }
/*      */       } 
/* 3611 */       return modified;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean retainAll(Collection<?> collection) {
/* 3616 */       Objects.requireNonNull(collection);
/* 3617 */       boolean modified = false;
/* 3618 */       for (Map.Entry<K, V> entry : this) {
/* 3619 */         if (!collection.contains(entry) && remove(entry)) {
/* 3620 */           modified = true;
/*      */         }
/*      */       } 
/* 3623 */       return modified;
/*      */     }
/*      */ 
/*      */     
/*      */     public Iterator<Map.Entry<K, V>> iterator() {
/* 3628 */       return new BoundedLocalCache.EntryIterator<>(this.cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public Spliterator<Map.Entry<K, V>> spliterator() {
/* 3633 */       return new BoundedLocalCache.EntrySpliterator<>(this.cache);
/*      */     }
/*      */   }
/*      */   
/*      */   static final class EntryIterator<K, V>
/*      */     implements Iterator<Map.Entry<K, V>>
/*      */   {
/*      */     final BoundedLocalCache<K, V> cache;
/*      */     final Iterator<Node<K, V>> iterator;
/*      */     K key;
/*      */     V value;
/*      */     K removalKey;
/*      */     Node<K, V> next;
/*      */     
/*      */     EntryIterator(BoundedLocalCache<K, V> cache) {
/* 3648 */       this.iterator = cache.data.values().iterator();
/* 3649 */       this.cache = cache;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean hasNext() {
/* 3654 */       if (this.next != null) {
/* 3655 */         return true;
/*      */       }
/*      */       
/* 3658 */       long now = this.cache.expirationTicker().read();
/* 3659 */       while (this.iterator.hasNext()) {
/* 3660 */         this.next = this.iterator.next();
/* 3661 */         this.value = this.next.getValue();
/* 3662 */         this.key = this.next.getKey();
/*      */         
/* 3664 */         boolean evictable = (this.key == null || this.value == null || this.cache.hasExpired(this.next, now));
/* 3665 */         if (evictable || !this.next.isAlive()) {
/* 3666 */           if (evictable) {
/* 3667 */             this.cache.scheduleDrainBuffers();
/*      */           }
/* 3669 */           advance();
/*      */           continue;
/*      */         } 
/* 3672 */         return true;
/*      */       } 
/* 3674 */       return false;
/*      */     }
/*      */     
/*      */     void advance() {
/* 3678 */       this.value = null;
/* 3679 */       this.next = null;
/* 3680 */       this.key = null;
/*      */     }
/*      */ 
/*      */     
/*      */     K nextKey() {
/* 3685 */       if (!hasNext()) {
/* 3686 */         throw new NoSuchElementException();
/*      */       }
/* 3688 */       this.removalKey = this.key;
/* 3689 */       this.value = null;
/* 3690 */       this.next = null;
/* 3691 */       this.key = null;
/* 3692 */       return this.removalKey;
/*      */     }
/*      */ 
/*      */     
/*      */     V nextValue() {
/* 3697 */       if (!hasNext()) {
/* 3698 */         throw new NoSuchElementException();
/*      */       }
/* 3700 */       this.removalKey = this.key;
/* 3701 */       V val = this.value;
/* 3702 */       this.value = null;
/* 3703 */       this.next = null;
/* 3704 */       this.key = null;
/* 3705 */       return val;
/*      */     }
/*      */ 
/*      */     
/*      */     public Map.Entry<K, V> next() {
/* 3710 */       if (!hasNext()) {
/* 3711 */         throw new NoSuchElementException();
/*      */       }
/*      */       
/* 3714 */       WriteThroughEntry<K, V> entry = new WriteThroughEntry<>(this.cache, this.key, this.value);
/* 3715 */       this.removalKey = this.key;
/* 3716 */       this.value = null;
/* 3717 */       this.next = null;
/* 3718 */       this.key = null;
/* 3719 */       return entry;
/*      */     }
/*      */ 
/*      */     
/*      */     public void remove() {
/* 3724 */       if (this.removalKey == null) {
/* 3725 */         throw new IllegalStateException();
/*      */       }
/* 3727 */       this.cache.remove(this.removalKey);
/* 3728 */       this.removalKey = null;
/*      */     }
/*      */   }
/*      */   
/*      */   static final class EntrySpliterator<K, V>
/*      */     implements Spliterator<Map.Entry<K, V>> {
/*      */     final Spliterator<Node<K, V>> spliterator;
/*      */     final BoundedLocalCache<K, V> cache;
/*      */     
/*      */     EntrySpliterator(BoundedLocalCache<K, V> cache) {
/* 3738 */       this(cache, cache.data.values().spliterator());
/*      */     }
/*      */     
/*      */     EntrySpliterator(BoundedLocalCache<K, V> cache, Spliterator<Node<K, V>> spliterator) {
/* 3742 */       this.spliterator = Objects.<Spliterator<Node<K, V>>>requireNonNull(spliterator);
/* 3743 */       this.cache = Objects.<BoundedLocalCache<K, V>>requireNonNull(cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public void forEachRemaining(Consumer<? super Map.Entry<K, V>> action) {
/* 3748 */       Objects.requireNonNull(action);
/* 3749 */       Consumer<Node<K, V>> consumer = node -> {
/*      */           K key = (K)node.getKey();
/*      */           V value = (V)node.getValue();
/*      */           long now = this.cache.expirationTicker().read();
/*      */           if (key != null && value != null && node.isAlive() && !this.cache.hasExpired(node, now)) {
/*      */             action.accept(new WriteThroughEntry<>(this.cache, key, value));
/*      */           }
/*      */         };
/* 3757 */       this.spliterator.forEachRemaining(consumer);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean tryAdvance(Consumer<? super Map.Entry<K, V>> action) {
/* 3762 */       Objects.requireNonNull(action);
/* 3763 */       boolean[] advanced = { false };
/* 3764 */       Consumer<Node<K, V>> consumer = node -> {
/*      */           K key = (K)node.getKey();
/*      */           V value = (V)node.getValue();
/*      */           long now = this.cache.expirationTicker().read();
/*      */           if (key != null && value != null && node.isAlive() && !this.cache.hasExpired(node, now)) {
/*      */             action.accept(new WriteThroughEntry<>(this.cache, key, value));
/*      */             advanced[0] = true;
/*      */           } 
/*      */         };
/* 3773 */       while (this.spliterator.tryAdvance(consumer)) {
/* 3774 */         if (advanced[0]) {
/* 3775 */           return true;
/*      */         }
/*      */       } 
/* 3778 */       return false;
/*      */     }
/*      */ 
/*      */     
/*      */     public Spliterator<Map.Entry<K, V>> trySplit() {
/* 3783 */       Spliterator<Node<K, V>> split = this.spliterator.trySplit();
/* 3784 */       return (split == null) ? null : new EntrySpliterator(this.cache, split);
/*      */     }
/*      */ 
/*      */     
/*      */     public long estimateSize() {
/* 3789 */       return this.spliterator.estimateSize();
/*      */     }
/*      */ 
/*      */     
/*      */     public int characteristics() {
/* 3794 */       return 4353;
/*      */     }
/*      */   }
/*      */   
/*      */   static final class PerformCleanupTask
/*      */     extends ForkJoinTask<Void>
/*      */     implements Runnable {
/*      */     private static final long serialVersionUID = 1L;
/*      */     final WeakReference<BoundedLocalCache<?, ?>> reference;
/*      */     
/*      */     PerformCleanupTask(BoundedLocalCache<?, ?> cache) {
/* 3805 */       this.reference = new WeakReference<>(cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean exec() {
/*      */       try {
/* 3811 */         run();
/* 3812 */       } catch (Throwable t) {
/* 3813 */         BoundedLocalCache.logger.log(System.Logger.Level.ERROR, "Exception thrown when performing the maintenance task", t);
/*      */       } 
/*      */ 
/*      */       
/* 3817 */       return false;
/*      */     }
/*      */ 
/*      */     
/*      */     public void run() {
/* 3822 */       BoundedLocalCache<?, ?> cache = this.reference.get();
/* 3823 */       if (cache != null) {
/* 3824 */         cache.performCleanUp((Runnable)null);
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public Void getRawResult() {
/* 3835 */       return null;
/*      */     } public void setRawResult(Void v) {} public void complete(Void value) {}
/*      */     public void completeExceptionally(Throwable ex) {}
/*      */     public boolean cancel(boolean mayInterruptIfRunning) {
/* 3839 */       return false;
/*      */     }
/*      */   }
/*      */   
/*      */   static <K, V> SerializationProxy<K, V> makeSerializationProxy(BoundedLocalCache<?, ?> cache) {
/* 3844 */     SerializationProxy<K, V> proxy = new SerializationProxy<>();
/* 3845 */     proxy.weakKeys = cache.collectKeys();
/* 3846 */     proxy.weakValues = cache.nodeFactory.weakValues();
/* 3847 */     proxy.softValues = cache.nodeFactory.softValues();
/* 3848 */     proxy.isRecordingStats = cache.isRecordingStats();
/* 3849 */     proxy.evictionListener = cache.evictionListener;
/* 3850 */     proxy.removalListener = cache.removalListener();
/* 3851 */     proxy.ticker = cache.expirationTicker();
/* 3852 */     if (cache.expiresAfterAccess()) {
/* 3853 */       proxy.expiresAfterAccessNanos = cache.expiresAfterAccessNanos();
/*      */     }
/* 3855 */     if (cache.expiresAfterWrite()) {
/* 3856 */       proxy.expiresAfterWriteNanos = cache.expiresAfterWriteNanos();
/*      */     }
/* 3858 */     if (cache.expiresVariable()) {
/* 3859 */       proxy.expiry = cache.expiry();
/*      */     }
/* 3861 */     if (cache.refreshAfterWrite()) {
/* 3862 */       proxy.refreshAfterWriteNanos = cache.refreshAfterWriteNanos();
/*      */     }
/* 3864 */     if (cache.evicts()) {
/* 3865 */       if (cache.isWeighted) {
/* 3866 */         proxy.weigher = cache.weigher;
/* 3867 */         proxy.maximumWeight = cache.maximum();
/*      */       } else {
/* 3869 */         proxy.maximumSize = cache.maximum();
/*      */       } 
/*      */     }
/* 3872 */     proxy.cacheLoader = cache.cacheLoader;
/* 3873 */     proxy.async = cache.isAsync;
/* 3874 */     return proxy;
/*      */   }
/*      */ 
/*      */   
/*      */   static class BoundedLocalManualCache<K, V>
/*      */     implements LocalManualCache<K, V>, Serializable
/*      */   {
/*      */     private static final long serialVersionUID = 1L;
/*      */     
/*      */     final BoundedLocalCache<K, V> cache;
/*      */     Policy<K, V> policy;
/*      */     
/*      */     BoundedLocalManualCache(Caffeine<K, V> builder) {
/* 3887 */       this(builder, null);
/*      */     }
/*      */     
/*      */     BoundedLocalManualCache(Caffeine<K, V> builder, CacheLoader<? super K, V> loader) {
/* 3891 */       this.cache = LocalCacheFactory.newBoundedLocalCache(builder, loader, false);
/*      */     }
/*      */ 
/*      */     
/*      */     public BoundedLocalCache<K, V> cache() {
/* 3896 */       return this.cache;
/*      */     }
/*      */ 
/*      */     
/*      */     public Policy<K, V> policy() {
/* 3901 */       Policy<K, V> p = this.policy;
/* 3902 */       return (p == null) ? (this.policy = new BoundedLocalCache.BoundedPolicy<>(this.cache, Function.identity(), this.cache.isWeighted)) : p;
/*      */     }
/*      */ 
/*      */     
/*      */     private void readObject(ObjectInputStream stream) throws InvalidObjectException {
/* 3907 */       throw new InvalidObjectException("Proxy required");
/*      */     }
/*      */     
/*      */     private Object writeReplace() {
/* 3911 */       return BoundedLocalCache.makeSerializationProxy(this.cache);
/*      */     }
/*      */   }
/*      */   
/*      */   static final class BoundedPolicy<K, V>
/*      */     implements Policy<K, V> {
/*      */     final BoundedLocalCache<K, V> cache;
/*      */     final Function<V, V> transformer;
/*      */     final boolean isWeighted;
/*      */     Optional<Policy.Eviction<K, V>> eviction;
/*      */     Optional<Policy.FixedRefresh<K, V>> refreshes;
/*      */     Optional<Policy.FixedExpiration<K, V>> afterWrite;
/*      */     Optional<Policy.FixedExpiration<K, V>> afterAccess;
/*      */     Optional<Policy.VarExpiration<K, V>> variable;
/*      */     
/*      */     BoundedPolicy(BoundedLocalCache<K, V> cache, Function<V, V> transformer, boolean isWeighted) {
/* 3927 */       this.transformer = transformer;
/* 3928 */       this.isWeighted = isWeighted;
/* 3929 */       this.cache = cache;
/*      */     }
/*      */     
/*      */     public boolean isRecordingStats() {
/* 3933 */       return this.cache.isRecordingStats();
/*      */     }
/*      */     public V getIfPresentQuietly(K key) {
/* 3936 */       return this.transformer.apply(this.cache.getIfPresentQuietly(key));
/*      */     }
/*      */     public Policy.CacheEntry<K, V> getEntryIfPresentQuietly(K key) {
/* 3939 */       Node<K, V> node = this.cache.data.get(this.cache.nodeFactory.newLookupKey(key));
/* 3940 */       return (node == null) ? null : this.cache.nodeToCacheEntry(node, this.transformer);
/*      */     }
/*      */     public Map<K, CompletableFuture<V>> refreshes() {
/* 3943 */       ConcurrentMap<Object, CompletableFuture<?>> refreshes = this.cache.refreshes;
/* 3944 */       if (refreshes == null || refreshes.isEmpty())
/* 3945 */         return Map.of(); 
/* 3946 */       if (this.cache.collectKeys()) {
/* 3947 */         IdentityHashMap<K, CompletableFuture<V>> inFlight = new IdentityHashMap<>(refreshes.size());
/* 3948 */         for (Map.Entry<Object, CompletableFuture<?>> entry : refreshes.entrySet()) {
/*      */           
/* 3950 */           K key = ((References.InternalReference<K>)entry.getKey()).get();
/*      */           
/* 3952 */           CompletableFuture<V> future = (CompletableFuture<V>)entry.getValue();
/* 3953 */           if (key != null) {
/* 3954 */             inFlight.put(key, future);
/*      */           }
/*      */         } 
/* 3957 */         return Collections.unmodifiableMap(inFlight);
/*      */       } 
/*      */       
/* 3960 */       ConcurrentMap<Object, CompletableFuture<?>> concurrentMap1 = refreshes;
/* 3961 */       return Map.copyOf(concurrentMap1);
/*      */     }
/*      */     public Optional<Policy.Eviction<K, V>> eviction() {
/* 3964 */       return this.cache.evicts() ? (
/* 3965 */         (this.eviction == null) ? (this.eviction = Optional.of(new BoundedEviction())) : this.eviction) : 
/* 3966 */         Optional.<Policy.Eviction<K, V>>empty();
/*      */     }
/*      */     public Optional<Policy.FixedExpiration<K, V>> expireAfterAccess() {
/* 3969 */       if (!this.cache.expiresAfterAccess()) {
/* 3970 */         return Optional.empty();
/*      */       }
/* 3972 */       return (this.afterAccess == null) ? (
/* 3973 */         this.afterAccess = Optional.of(new BoundedExpireAfterAccess())) : 
/* 3974 */         this.afterAccess;
/*      */     }
/*      */     public Optional<Policy.FixedExpiration<K, V>> expireAfterWrite() {
/* 3977 */       if (!this.cache.expiresAfterWrite()) {
/* 3978 */         return Optional.empty();
/*      */       }
/* 3980 */       return (this.afterWrite == null) ? (
/* 3981 */         this.afterWrite = Optional.of(new BoundedExpireAfterWrite())) : 
/* 3982 */         this.afterWrite;
/*      */     }
/*      */     public Optional<Policy.VarExpiration<K, V>> expireVariably() {
/* 3985 */       if (!this.cache.expiresVariable()) {
/* 3986 */         return Optional.empty();
/*      */       }
/* 3988 */       return (this.variable == null) ? (
/* 3989 */         this.variable = Optional.of(new BoundedVarExpiration())) : 
/* 3990 */         this.variable;
/*      */     }
/*      */     public Optional<Policy.FixedRefresh<K, V>> refreshAfterWrite() {
/* 3993 */       if (!this.cache.refreshAfterWrite()) {
/* 3994 */         return Optional.empty();
/*      */       }
/* 3996 */       return (this.refreshes == null) ? (
/* 3997 */         this.refreshes = Optional.of(new BoundedRefreshAfterWrite())) : 
/* 3998 */         this.refreshes;
/*      */     }
/*      */     
/*      */     final class BoundedEviction implements Policy.Eviction<K, V> {
/*      */       public boolean isWeighted() {
/* 4003 */         return BoundedLocalCache.BoundedPolicy.this.isWeighted;
/*      */       }
/*      */       public OptionalInt weightOf(K key) {
/* 4006 */         Objects.requireNonNull(key);
/* 4007 */         if (!BoundedLocalCache.BoundedPolicy.this.isWeighted) {
/* 4008 */           return OptionalInt.empty();
/*      */         }
/* 4010 */         Node<K, V> node = (Node<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.data.get(BoundedLocalCache.BoundedPolicy.this.cache.nodeFactory.newLookupKey(key));
/* 4011 */         if (node == null || BoundedLocalCache.BoundedPolicy.this.cache.hasExpired(node, BoundedLocalCache.BoundedPolicy.this.cache.expirationTicker().read())) {
/* 4012 */           return OptionalInt.empty();
/*      */         }
/* 4014 */         synchronized (node) {
/* 4015 */           return OptionalInt.of(node.getWeight());
/*      */         } 
/*      */       }
/*      */       public OptionalLong weightedSize() {
/* 4019 */         if (BoundedLocalCache.BoundedPolicy.this.cache.evicts() && isWeighted()) {
/* 4020 */           BoundedLocalCache.BoundedPolicy.this.cache.evictionLock.lock();
/*      */           try {
/* 4022 */             return OptionalLong.of(Math.max(0L, BoundedLocalCache.BoundedPolicy.this.cache.weightedSize()));
/*      */           } finally {
/* 4024 */             BoundedLocalCache.BoundedPolicy.this.cache.evictionLock.unlock();
/*      */           } 
/*      */         } 
/* 4027 */         return OptionalLong.empty();
/*      */       }
/*      */       public long getMaximum() {
/* 4030 */         BoundedLocalCache.BoundedPolicy.this.cache.evictionLock.lock();
/*      */         try {
/* 4032 */           return BoundedLocalCache.BoundedPolicy.this.cache.maximum();
/*      */         } finally {
/* 4034 */           BoundedLocalCache.BoundedPolicy.this.cache.evictionLock.unlock();
/*      */         } 
/*      */       }
/*      */       public void setMaximum(long maximum) {
/* 4038 */         BoundedLocalCache.BoundedPolicy.this.cache.evictionLock.lock();
/*      */         try {
/* 4040 */           BoundedLocalCache.BoundedPolicy.this.cache.setMaximumSize(maximum);
/* 4041 */           BoundedLocalCache.BoundedPolicy.this.cache.maintenance((Runnable)null);
/*      */         } finally {
/* 4043 */           BoundedLocalCache.BoundedPolicy.this.cache.evictionLock.unlock();
/*      */         } 
/*      */       }
/*      */       public Map<K, V> coldest(int limit) {
/* 4047 */         int expectedSize = Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size());
/* 4048 */         BoundedLocalCache.SizeLimiter<K, V> limiter = new BoundedLocalCache.SizeLimiter<>(expectedSize, limit);
/* 4049 */         return (Map<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.evictionOrder(false, BoundedLocalCache.BoundedPolicy.this.transformer, limiter);
/*      */       }
/*      */ 
/*      */       
/*      */       public Map<K, V> coldestWeighted(long weightLimit) {
/* 4054 */         Function<Stream<Policy.CacheEntry<K, V>>, Map<K, V>> limiter = isWeighted() ? new BoundedLocalCache.WeightLimiter<>(weightLimit) : new BoundedLocalCache.SizeLimiter<>((int)Math.min(weightLimit, BoundedLocalCache.BoundedPolicy.this.cache.size()), weightLimit);
/* 4055 */         return BoundedLocalCache.BoundedPolicy.this.cache.<Map<K, V>>evictionOrder(false, BoundedLocalCache.BoundedPolicy.this.transformer, limiter);
/*      */       }
/*      */       
/*      */       public <T> T coldest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) {
/* 4059 */         Objects.requireNonNull(mappingFunction);
/* 4060 */         return BoundedLocalCache.BoundedPolicy.this.cache.evictionOrder(false, BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction);
/*      */       }
/*      */       public Map<K, V> hottest(int limit) {
/* 4063 */         int expectedSize = Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size());
/* 4064 */         BoundedLocalCache.SizeLimiter<K, V> limiter = new BoundedLocalCache.SizeLimiter<>(expectedSize, limit);
/* 4065 */         return (Map<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.evictionOrder(true, BoundedLocalCache.BoundedPolicy.this.transformer, limiter);
/*      */       }
/*      */ 
/*      */       
/*      */       public Map<K, V> hottestWeighted(long weightLimit) {
/* 4070 */         Function<Stream<Policy.CacheEntry<K, V>>, Map<K, V>> limiter = isWeighted() ? new BoundedLocalCache.WeightLimiter<>(weightLimit) : new BoundedLocalCache.SizeLimiter<>((int)Math.min(weightLimit, BoundedLocalCache.BoundedPolicy.this.cache.size()), weightLimit);
/* 4071 */         return BoundedLocalCache.BoundedPolicy.this.cache.<Map<K, V>>evictionOrder(true, BoundedLocalCache.BoundedPolicy.this.transformer, limiter);
/*      */       }
/*      */       
/*      */       public <T> T hottest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) {
/* 4075 */         Objects.requireNonNull(mappingFunction);
/* 4076 */         return BoundedLocalCache.BoundedPolicy.this.cache.evictionOrder(true, BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction);
/*      */       }
/*      */     }
/*      */     
/*      */     final class BoundedExpireAfterAccess
/*      */       implements Policy.FixedExpiration<K, V> {
/*      */       public OptionalLong ageOf(K key, TimeUnit unit) {
/* 4083 */         Objects.requireNonNull(key);
/* 4084 */         Objects.requireNonNull(unit);
/* 4085 */         Object lookupKey = BoundedLocalCache.BoundedPolicy.this.cache.nodeFactory.newLookupKey(key);
/* 4086 */         Node<K, V> node = (Node<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.data.get(lookupKey);
/* 4087 */         if (node == null) {
/* 4088 */           return OptionalLong.empty();
/*      */         }
/* 4090 */         long now = BoundedLocalCache.BoundedPolicy.this.cache.expirationTicker().read();
/* 4091 */         return BoundedLocalCache.BoundedPolicy.this.cache.hasExpired(node, now) ? 
/* 4092 */           OptionalLong.empty() : 
/* 4093 */           OptionalLong.of(unit.convert(now - node.getAccessTime(), TimeUnit.NANOSECONDS));
/*      */       }
/*      */       public long getExpiresAfter(TimeUnit unit) {
/* 4096 */         return unit.convert(BoundedLocalCache.BoundedPolicy.this.cache.expiresAfterAccessNanos(), TimeUnit.NANOSECONDS);
/*      */       }
/*      */       public void setExpiresAfter(long duration, TimeUnit unit) {
/* 4099 */         Caffeine.requireArgument((duration >= 0L));
/* 4100 */         BoundedLocalCache.BoundedPolicy.this.cache.setExpiresAfterAccessNanos(unit.toNanos(duration));
/* 4101 */         BoundedLocalCache.BoundedPolicy.this.cache.scheduleAfterWrite();
/*      */       }
/*      */       public Map<K, V> oldest(int limit) {
/* 4104 */         return oldest(new BoundedLocalCache.SizeLimiter<>(Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()), limit));
/*      */       }
/*      */       public <T> T oldest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) {
/* 4107 */         return BoundedLocalCache.BoundedPolicy.this.cache.expireAfterAccessOrder(true, BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction);
/*      */       }
/*      */       public Map<K, V> youngest(int limit) {
/* 4110 */         return youngest(new BoundedLocalCache.SizeLimiter<>(Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()), limit));
/*      */       }
/*      */       public <T> T youngest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) {
/* 4113 */         return BoundedLocalCache.BoundedPolicy.this.cache.expireAfterAccessOrder(false, BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction);
/*      */       }
/*      */     }
/*      */     
/*      */     final class BoundedExpireAfterWrite
/*      */       implements Policy.FixedExpiration<K, V> {
/*      */       public OptionalLong ageOf(K key, TimeUnit unit) {
/* 4120 */         Objects.requireNonNull(key);
/* 4121 */         Objects.requireNonNull(unit);
/* 4122 */         Object lookupKey = BoundedLocalCache.BoundedPolicy.this.cache.nodeFactory.newLookupKey(key);
/* 4123 */         Node<K, V> node = (Node<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.data.get(lookupKey);
/* 4124 */         if (node == null) {
/* 4125 */           return OptionalLong.empty();
/*      */         }
/* 4127 */         long now = BoundedLocalCache.BoundedPolicy.this.cache.expirationTicker().read();
/* 4128 */         return BoundedLocalCache.BoundedPolicy.this.cache.hasExpired(node, now) ? 
/* 4129 */           OptionalLong.empty() : 
/* 4130 */           OptionalLong.of(unit.convert(now - node.getWriteTime(), TimeUnit.NANOSECONDS));
/*      */       }
/*      */       public long getExpiresAfter(TimeUnit unit) {
/* 4133 */         return unit.convert(BoundedLocalCache.BoundedPolicy.this.cache.expiresAfterWriteNanos(), TimeUnit.NANOSECONDS);
/*      */       }
/*      */       public void setExpiresAfter(long duration, TimeUnit unit) {
/* 4136 */         Caffeine.requireArgument((duration >= 0L));
/* 4137 */         BoundedLocalCache.BoundedPolicy.this.cache.setExpiresAfterWriteNanos(unit.toNanos(duration));
/* 4138 */         BoundedLocalCache.BoundedPolicy.this.cache.scheduleAfterWrite();
/*      */       }
/*      */       public Map<K, V> oldest(int limit) {
/* 4141 */         return oldest(new BoundedLocalCache.SizeLimiter<>(Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()), limit));
/*      */       }
/*      */       
/*      */       public <T> T oldest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) {
/* 4145 */         return BoundedLocalCache.BoundedPolicy.this.cache.snapshot(BoundedLocalCache.BoundedPolicy.this.cache.writeOrderDeque(), BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction);
/*      */       }
/*      */       public Map<K, V> youngest(int limit) {
/* 4148 */         return youngest(new BoundedLocalCache.SizeLimiter<>(Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()), limit));
/*      */       }
/*      */       
/*      */       public <T> T youngest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) {
/* 4152 */         Objects.requireNonNull(BoundedLocalCache.BoundedPolicy.this.cache.writeOrderDeque()); return BoundedLocalCache.BoundedPolicy.this.cache.snapshot(BoundedLocalCache.BoundedPolicy.this.cache.writeOrderDeque()::descendingIterator, BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction);
/*      */       }
/*      */     }
/*      */     
/*      */     final class BoundedVarExpiration
/*      */       implements Policy.VarExpiration<K, V>
/*      */     {
/*      */       public OptionalLong getExpiresAfter(K key, TimeUnit unit) {
/* 4160 */         Objects.requireNonNull(key);
/* 4161 */         Objects.requireNonNull(unit);
/* 4162 */         Object lookupKey = BoundedLocalCache.BoundedPolicy.this.cache.nodeFactory.newLookupKey(key);
/* 4163 */         Node<K, V> node = (Node<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.data.get(lookupKey);
/* 4164 */         if (node == null) {
/* 4165 */           return OptionalLong.empty();
/*      */         }
/* 4167 */         long now = BoundedLocalCache.BoundedPolicy.this.cache.expirationTicker().read();
/* 4168 */         return BoundedLocalCache.BoundedPolicy.this.cache.hasExpired(node, now) ? 
/* 4169 */           OptionalLong.empty() : 
/* 4170 */           OptionalLong.of(unit.convert(node.getVariableTime() - now, TimeUnit.NANOSECONDS));
/*      */       }
/*      */       public void setExpiresAfter(K key, long duration, TimeUnit unit) {
/* 4173 */         Objects.requireNonNull(key);
/* 4174 */         Objects.requireNonNull(unit);
/* 4175 */         Caffeine.requireArgument((duration >= 0L));
/* 4176 */         Object lookupKey = BoundedLocalCache.BoundedPolicy.this.cache.nodeFactory.newLookupKey(key);
/* 4177 */         Node<K, V> node = (Node<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.data.get(lookupKey);
/* 4178 */         if (node != null) {
/*      */           
/* 4180 */           long now, durationNanos = TimeUnit.NANOSECONDS.convert(duration, unit);
/* 4181 */           synchronized (node) {
/* 4182 */             now = BoundedLocalCache.BoundedPolicy.this.cache.expirationTicker().read();
/* 4183 */             if (BoundedLocalCache.BoundedPolicy.this.cache.hasExpired(node, now)) {
/*      */               return;
/*      */             }
/* 4186 */             node.setVariableTime(now + Math.min(durationNanos, 4611686018427387903L));
/*      */           } 
/* 4188 */           BoundedLocalCache.BoundedPolicy.this.cache.afterRead(node, now, false);
/*      */         } 
/*      */       }
/*      */       public V put(K key, V value, long duration, TimeUnit unit) {
/* 4192 */         Objects.requireNonNull(unit);
/* 4193 */         Objects.requireNonNull(value);
/* 4194 */         Caffeine.requireArgument((duration >= 0L));
/* 4195 */         return BoundedLocalCache.BoundedPolicy.this.cache.isAsync ? 
/* 4196 */           putAsync(key, value, duration, unit) : 
/* 4197 */           putSync(key, value, duration, unit, false);
/*      */       }
/*      */       public V putIfAbsent(K key, V value, long duration, TimeUnit unit) {
/* 4200 */         Objects.requireNonNull(unit);
/* 4201 */         Objects.requireNonNull(value);
/* 4202 */         Caffeine.requireArgument((duration >= 0L));
/* 4203 */         return BoundedLocalCache.BoundedPolicy.this.cache.isAsync ? 
/* 4204 */           putIfAbsentAsync(key, value, duration, unit) : 
/* 4205 */           putSync(key, value, duration, unit, true);
/*      */       }
/*      */       V putSync(K key, V value, long duration, TimeUnit unit, boolean onlyIfAbsent) {
/* 4208 */         BoundedLocalCache.BoundedPolicy.FixedExpireAfterWrite<K, V> expiry = new BoundedLocalCache.BoundedPolicy.FixedExpireAfterWrite<>(duration, unit);
/* 4209 */         return BoundedLocalCache.BoundedPolicy.this.cache.put(key, value, expiry, onlyIfAbsent);
/*      */       }
/*      */ 
/*      */       
/*      */       V putIfAbsentAsync(K key, V value, long duration, TimeUnit unit) {
/* 4214 */         Expiry<K, V> expiry = (Expiry)new Async.AsyncExpiry<>(new BoundedLocalCache.BoundedPolicy.FixedExpireAfterWrite<>(duration, unit));
/* 4215 */         CompletableFuture<V> completableFuture = CompletableFuture.completedFuture(value);
/*      */         
/*      */         while (true) {
/* 4218 */           CompletableFuture<V> priorFuture = (CompletableFuture<V>)BoundedLocalCache.BoundedPolicy.this.cache.getIfPresent(key, false);
/* 4219 */           if (priorFuture != null) {
/* 4220 */             if (!priorFuture.isDone()) {
/* 4221 */               Async.getWhenSuccessful(priorFuture);
/*      */               
/*      */               continue;
/*      */             } 
/* 4225 */             V v = Async.getWhenSuccessful(priorFuture);
/* 4226 */             if (v != null) {
/* 4227 */               return v;
/*      */             }
/*      */           } 
/*      */           
/* 4231 */           boolean[] added = { false };
/* 4232 */           CompletableFuture<V> computed = BoundedLocalCache.BoundedPolicy.this.cache.compute(key, (k, oldValue) -> {
/*      */                 CompletableFuture<V> oldValueFuture = (CompletableFuture<V>)oldValue;
/* 4234 */                 added[0] = (oldValueFuture == null || (oldValueFuture.isDone() && Async.getIfReady(oldValueFuture) == null));
/*      */                 
/*      */                 return added[0] ? asyncValue : oldValue;
/*      */               }(Expiry)expiry, false, false);
/*      */           
/* 4239 */           if (added[0]) {
/* 4240 */             return null;
/*      */           }
/* 4242 */           V prior = Async.getWhenSuccessful(computed);
/* 4243 */           if (prior != null) {
/* 4244 */             return prior;
/*      */           }
/*      */         } 
/*      */       }
/*      */ 
/*      */       
/*      */       V putAsync(K key, V value, long duration, TimeUnit unit) {
/* 4251 */         Expiry<K, V> expiry = (Expiry)new Async.AsyncExpiry<>(new BoundedLocalCache.BoundedPolicy.FixedExpireAfterWrite<>(duration, unit));
/* 4252 */         CompletableFuture<V> completableFuture1 = CompletableFuture.completedFuture(value);
/*      */         
/* 4254 */         CompletableFuture<V> oldValueFuture = BoundedLocalCache.BoundedPolicy.this.cache.put(key, completableFuture1, (Expiry)expiry, false);
/*      */         
/* 4256 */         return Async.getWhenSuccessful(oldValueFuture);
/*      */       }
/*      */ 
/*      */ 
/*      */       
/*      */       public V compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction, Duration duration) {
/* 4262 */         Objects.requireNonNull(key);
/* 4263 */         Objects.requireNonNull(duration);
/* 4264 */         Objects.requireNonNull(remappingFunction);
/* 4265 */         Caffeine.requireArgument(!duration.isNegative(), "duration cannot be negative: %s", new Object[] { duration });
/*      */         
/* 4267 */         BoundedLocalCache.BoundedPolicy.FixedExpireAfterWrite<K, V> expiry = new BoundedLocalCache.BoundedPolicy.FixedExpireAfterWrite<>(Caffeine.saturatedToNanos(duration), TimeUnit.NANOSECONDS);
/*      */         
/* 4269 */         return BoundedLocalCache.BoundedPolicy.this.cache.isAsync ? 
/* 4270 */           computeAsync(key, remappingFunction, expiry) : 
/* 4271 */           BoundedLocalCache.BoundedPolicy.this.cache.compute(key, remappingFunction, expiry, true, true);
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       V computeAsync(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction, Expiry<? super K, ? super V> expiry) {
/* 4279 */         LocalCache<K, CompletableFuture<V>> delegate = BoundedLocalCache.BoundedPolicy.this.cache;
/*      */ 
/*      */         
/* 4282 */         V[] newValue = (V[])new Object[1];
/*      */         while (true) {
/* 4284 */           Async.getWhenSuccessful(delegate.getIfPresentQuietly(key));
/*      */           
/* 4286 */           CompletableFuture<V> valueFuture = delegate.compute(key, (k, oldValueFuture) -> { if (oldValueFuture != null && !oldValueFuture.isDone()) return oldValueFuture;  V oldValue = Async.getIfReady(oldValueFuture); BiFunction<? super K, ? super V, ? extends V> function = delegate.statsAware(remappingFunction, true, true); newValue[0] = function.apply((K)key, oldValue); return (newValue[0] == null) ? null : CompletableFuture.<Object>completedFuture(newValue[0]); }new Async.AsyncExpiry<>(expiry), false, false);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 4298 */           if (newValue[0] != null)
/* 4299 */             return newValue[0]; 
/* 4300 */           if (valueFuture == null)
/* 4301 */             return null; 
/*      */         } 
/*      */       }
/*      */       
/*      */       public Map<K, V> oldest(int limit) {
/* 4306 */         return oldest(new BoundedLocalCache.SizeLimiter<>(Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()), limit));
/*      */       }
/*      */       public <T> T oldest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) {
/* 4309 */         return BoundedLocalCache.BoundedPolicy.this.cache.snapshot(BoundedLocalCache.BoundedPolicy.this.cache.timerWheel(), BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction);
/*      */       }
/*      */       public Map<K, V> youngest(int limit) {
/* 4312 */         return youngest(new BoundedLocalCache.SizeLimiter<>(Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()), limit));
/*      */       }
/*      */       public <T> T youngest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) {
/* 4315 */         Objects.requireNonNull(BoundedLocalCache.BoundedPolicy.this.cache.timerWheel()); return BoundedLocalCache.BoundedPolicy.this.cache.snapshot(BoundedLocalCache.BoundedPolicy.this.cache.timerWheel()::descendingIterator, BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction);
/*      */       }
/*      */     }
/*      */     
/*      */     static final class FixedExpireAfterWrite<K, V> implements Expiry<K, V> {
/*      */       final long duration;
/*      */       final TimeUnit unit;
/*      */       
/*      */       FixedExpireAfterWrite(long duration, TimeUnit unit) {
/* 4324 */         this.duration = duration;
/* 4325 */         this.unit = unit;
/*      */       }
/*      */       public long expireAfterCreate(K key, V value, long currentTime) {
/* 4328 */         return this.unit.toNanos(this.duration);
/*      */       }
/*      */       
/*      */       public long expireAfterUpdate(K key, V value, long currentTime, long currentDuration) {
/* 4332 */         return this.unit.toNanos(this.duration);
/*      */       }
/*      */       
/*      */       public long expireAfterRead(K key, V value, long currentTime, long currentDuration) {
/* 4336 */         return currentDuration;
/*      */       }
/*      */     }
/*      */     
/*      */     final class BoundedRefreshAfterWrite
/*      */       implements Policy.FixedRefresh<K, V> {
/*      */       public OptionalLong ageOf(K key, TimeUnit unit) {
/* 4343 */         Objects.requireNonNull(key);
/* 4344 */         Objects.requireNonNull(unit);
/* 4345 */         Object lookupKey = BoundedLocalCache.BoundedPolicy.this.cache.nodeFactory.newLookupKey(key);
/* 4346 */         Node<K, V> node = (Node<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.data.get(lookupKey);
/* 4347 */         if (node == null) {
/* 4348 */           return OptionalLong.empty();
/*      */         }
/* 4350 */         long now = BoundedLocalCache.BoundedPolicy.this.cache.expirationTicker().read();
/* 4351 */         return BoundedLocalCache.BoundedPolicy.this.cache.hasExpired(node, now) ? 
/* 4352 */           OptionalLong.empty() : 
/* 4353 */           OptionalLong.of(unit.convert(now - node.getWriteTime(), TimeUnit.NANOSECONDS));
/*      */       }
/*      */       public long getRefreshesAfter(TimeUnit unit) {
/* 4356 */         return unit.convert(BoundedLocalCache.BoundedPolicy.this.cache.refreshAfterWriteNanos(), TimeUnit.NANOSECONDS);
/*      */       }
/*      */       
/* 4359 */       public void setRefreshesAfter(long duration, TimeUnit unit) { Caffeine.requireArgument((duration >= 0L));
/* 4360 */         BoundedLocalCache.BoundedPolicy.this.cache.setRefreshAfterWriteNanos(unit.toNanos(duration));
/* 4361 */         BoundedLocalCache.BoundedPolicy.this.cache.scheduleAfterWrite(); } } } final class BoundedEviction implements Policy.Eviction<K, V> { public boolean isWeighted() { return BoundedLocalCache.BoundedPolicy.this.isWeighted; } public OptionalInt weightOf(K key) { Objects.requireNonNull(key); if (!BoundedLocalCache.BoundedPolicy.this.isWeighted) return OptionalInt.empty();  Node<K, V> node = (Node<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.data.get(BoundedLocalCache.BoundedPolicy.this.cache.nodeFactory.newLookupKey(key)); if (node == null || BoundedLocalCache.BoundedPolicy.this.cache.hasExpired(node, BoundedLocalCache.BoundedPolicy.this.cache.expirationTicker().read())) return OptionalInt.empty();  synchronized (node) { return OptionalInt.of(node.getWeight()); }  } public OptionalLong weightedSize() { if (BoundedLocalCache.BoundedPolicy.this.cache.evicts() && isWeighted()) { BoundedLocalCache.BoundedPolicy.this.cache.evictionLock.lock(); try { return OptionalLong.of(Math.max(0L, BoundedLocalCache.BoundedPolicy.this.cache.weightedSize())); } finally { BoundedLocalCache.BoundedPolicy.this.cache.evictionLock.unlock(); }  }  return OptionalLong.empty(); } public long getMaximum() { BoundedLocalCache.BoundedPolicy.this.cache.evictionLock.lock(); try { return BoundedLocalCache.BoundedPolicy.this.cache.maximum(); } finally { BoundedLocalCache.BoundedPolicy.this.cache.evictionLock.unlock(); }  } public void setMaximum(long maximum) { BoundedLocalCache.BoundedPolicy.this.cache.evictionLock.lock(); try { BoundedLocalCache.BoundedPolicy.this.cache.setMaximumSize(maximum); BoundedLocalCache.BoundedPolicy.this.cache.maintenance((Runnable)null); } finally { BoundedLocalCache.BoundedPolicy.this.cache.evictionLock.unlock(); }  } public Map<K, V> coldest(int limit) { int expectedSize = Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()); BoundedLocalCache.SizeLimiter<K, V> limiter = new BoundedLocalCache.SizeLimiter<>(expectedSize, limit); return (Map<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.evictionOrder(false, BoundedLocalCache.BoundedPolicy.this.transformer, limiter); } public Map<K, V> coldestWeighted(long weightLimit) { Function<Stream<Policy.CacheEntry<K, V>>, Map<K, V>> limiter = isWeighted() ? new BoundedLocalCache.WeightLimiter<>(weightLimit) : new BoundedLocalCache.SizeLimiter<>((int)Math.min(weightLimit, BoundedLocalCache.BoundedPolicy.this.cache.size()), weightLimit); return BoundedLocalCache.BoundedPolicy.this.cache.<Map<K, V>>evictionOrder(false, BoundedLocalCache.BoundedPolicy.this.transformer, limiter); } public <T> T coldest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) { Objects.requireNonNull(mappingFunction); return BoundedLocalCache.BoundedPolicy.this.cache.evictionOrder(false, BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction); } public Map<K, V> hottest(int limit) { int expectedSize = Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()); BoundedLocalCache.SizeLimiter<K, V> limiter = new BoundedLocalCache.SizeLimiter<>(expectedSize, limit); return (Map<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.evictionOrder(true, BoundedLocalCache.BoundedPolicy.this.transformer, limiter); } public Map<K, V> hottestWeighted(long weightLimit) { Function<Stream<Policy.CacheEntry<K, V>>, Map<K, V>> limiter = isWeighted() ? new BoundedLocalCache.WeightLimiter<>(weightLimit) : new BoundedLocalCache.SizeLimiter<>((int)Math.min(weightLimit, BoundedLocalCache.BoundedPolicy.this.cache.size()), weightLimit); return BoundedLocalCache.BoundedPolicy.this.cache.<Map<K, V>>evictionOrder(true, BoundedLocalCache.BoundedPolicy.this.transformer, limiter); } public <T> T hottest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) { Objects.requireNonNull(mappingFunction); return BoundedLocalCache.BoundedPolicy.this.cache.evictionOrder(true, BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction); } } final class BoundedExpireAfterAccess implements Policy.FixedExpiration<K, V> { public OptionalLong ageOf(K key, TimeUnit unit) { Objects.requireNonNull(key); Objects.requireNonNull(unit); Object lookupKey = BoundedLocalCache.BoundedPolicy.this.cache.nodeFactory.newLookupKey(key); Node<K, V> node = (Node<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.data.get(lookupKey); if (node == null) return OptionalLong.empty();  long now = BoundedLocalCache.BoundedPolicy.this.cache.expirationTicker().read(); return BoundedLocalCache.BoundedPolicy.this.cache.hasExpired(node, now) ? OptionalLong.empty() : OptionalLong.of(unit.convert(now - node.getAccessTime(), TimeUnit.NANOSECONDS)); } public long getExpiresAfter(TimeUnit unit) { return unit.convert(BoundedLocalCache.BoundedPolicy.this.cache.expiresAfterAccessNanos(), TimeUnit.NANOSECONDS); } public void setExpiresAfter(long duration, TimeUnit unit) { Caffeine.requireArgument((duration >= 0L)); BoundedLocalCache.BoundedPolicy.this.cache.setExpiresAfterAccessNanos(unit.toNanos(duration)); BoundedLocalCache.BoundedPolicy.this.cache.scheduleAfterWrite(); } public Map<K, V> oldest(int limit) { return oldest(new BoundedLocalCache.SizeLimiter<>(Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()), limit)); } public <T> T oldest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) { return BoundedLocalCache.BoundedPolicy.this.cache.expireAfterAccessOrder(true, BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction); } public Map<K, V> youngest(int limit) { return youngest(new BoundedLocalCache.SizeLimiter<>(Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()), limit)); } public <T> T youngest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) { return BoundedLocalCache.BoundedPolicy.this.cache.expireAfterAccessOrder(false, BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction); } } final class BoundedExpireAfterWrite implements Policy.FixedExpiration<K, V> { public OptionalLong ageOf(K key, TimeUnit unit) { Objects.requireNonNull(key); Objects.requireNonNull(unit); Object lookupKey = BoundedLocalCache.BoundedPolicy.this.cache.nodeFactory.newLookupKey(key); Node<K, V> node = (Node<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.data.get(lookupKey); if (node == null) return OptionalLong.empty();  long now = BoundedLocalCache.BoundedPolicy.this.cache.expirationTicker().read(); return BoundedLocalCache.BoundedPolicy.this.cache.hasExpired(node, now) ? OptionalLong.empty() : OptionalLong.of(unit.convert(now - node.getWriteTime(), TimeUnit.NANOSECONDS)); } public long getExpiresAfter(TimeUnit unit) { return unit.convert(BoundedLocalCache.BoundedPolicy.this.cache.expiresAfterWriteNanos(), TimeUnit.NANOSECONDS); } public void setExpiresAfter(long duration, TimeUnit unit) { Caffeine.requireArgument((duration >= 0L)); BoundedLocalCache.BoundedPolicy.this.cache.setExpiresAfterWriteNanos(unit.toNanos(duration)); BoundedLocalCache.BoundedPolicy.this.cache.scheduleAfterWrite(); } public Map<K, V> oldest(int limit) { return oldest(new BoundedLocalCache.SizeLimiter<>(Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()), limit)); } public <T> T oldest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) { return BoundedLocalCache.BoundedPolicy.this.cache.snapshot(BoundedLocalCache.BoundedPolicy.this.cache.writeOrderDeque(), BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction); } public Map<K, V> youngest(int limit) { return youngest(new BoundedLocalCache.SizeLimiter<>(Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()), limit)); } public <T> T youngest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) { Objects.requireNonNull(BoundedLocalCache.BoundedPolicy.this.cache.writeOrderDeque()); return BoundedLocalCache.BoundedPolicy.this.cache.snapshot(BoundedLocalCache.BoundedPolicy.this.cache.writeOrderDeque()::descendingIterator, BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction); } } final class BoundedVarExpiration implements Policy.VarExpiration<K, V> { public OptionalLong getExpiresAfter(K key, TimeUnit unit) { Objects.requireNonNull(key); Objects.requireNonNull(unit); Object lookupKey = BoundedLocalCache.BoundedPolicy.this.cache.nodeFactory.newLookupKey(key); Node<K, V> node = (Node<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.data.get(lookupKey); if (node == null) return OptionalLong.empty();  long now = BoundedLocalCache.BoundedPolicy.this.cache.expirationTicker().read(); return BoundedLocalCache.BoundedPolicy.this.cache.hasExpired(node, now) ? OptionalLong.empty() : OptionalLong.of(unit.convert(node.getVariableTime() - now, TimeUnit.NANOSECONDS)); } public void setExpiresAfter(K key, long duration, TimeUnit unit) { Objects.requireNonNull(key); Objects.requireNonNull(unit); Caffeine.requireArgument((duration >= 0L)); Object lookupKey = BoundedLocalCache.BoundedPolicy.this.cache.nodeFactory.newLookupKey(key); Node<K, V> node = (Node<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.data.get(lookupKey); if (node != null) { long now, durationNanos = TimeUnit.NANOSECONDS.convert(duration, unit); synchronized (node) { now = BoundedLocalCache.BoundedPolicy.this.cache.expirationTicker().read(); if (BoundedLocalCache.BoundedPolicy.this.cache.hasExpired(node, now)) return;  node.setVariableTime(now + Math.min(durationNanos, 4611686018427387903L)); }  BoundedLocalCache.BoundedPolicy.this.cache.afterRead(node, now, false); }  } public V put(K key, V value, long duration, TimeUnit unit) { Objects.requireNonNull(unit); Objects.requireNonNull(value); Caffeine.requireArgument((duration >= 0L)); return BoundedLocalCache.BoundedPolicy.this.cache.isAsync ? putAsync(key, value, duration, unit) : putSync(key, value, duration, unit, false); } public V putIfAbsent(K key, V value, long duration, TimeUnit unit) { Objects.requireNonNull(unit); Objects.requireNonNull(value); Caffeine.requireArgument((duration >= 0L)); return BoundedLocalCache.BoundedPolicy.this.cache.isAsync ? putIfAbsentAsync(key, value, duration, unit) : putSync(key, value, duration, unit, true); } V putSync(K key, V value, long duration, TimeUnit unit, boolean onlyIfAbsent) { BoundedLocalCache.BoundedPolicy.FixedExpireAfterWrite<K, V> expiry = new BoundedLocalCache.BoundedPolicy.FixedExpireAfterWrite<>(duration, unit); return BoundedLocalCache.BoundedPolicy.this.cache.put(key, value, expiry, onlyIfAbsent); } V putIfAbsentAsync(K key, V value, long duration, TimeUnit unit) { Expiry<K, V> expiry = (Expiry)new Async.AsyncExpiry<>(new BoundedLocalCache.BoundedPolicy.FixedExpireAfterWrite<>(duration, unit)); CompletableFuture<V> completableFuture = CompletableFuture.completedFuture(value); while (true) { CompletableFuture<V> priorFuture = (CompletableFuture<V>)BoundedLocalCache.BoundedPolicy.this.cache.getIfPresent(key, false); if (priorFuture != null) { if (!priorFuture.isDone()) { Async.getWhenSuccessful(priorFuture); continue; }  V v = Async.getWhenSuccessful(priorFuture); if (v != null) return v;  }  boolean[] added = { false }; CompletableFuture<V> computed = BoundedLocalCache.BoundedPolicy.this.cache.compute(key, (k, oldValue) -> { CompletableFuture<V> oldValueFuture = (CompletableFuture<V>)oldValue; added[0] = (oldValueFuture == null || (oldValueFuture.isDone() && Async.getIfReady(oldValueFuture) == null)); return added[0] ? asyncValue : oldValue; }(Expiry)expiry, false, false); if (added[0]) return null;  V prior = Async.getWhenSuccessful(computed); if (prior != null) return prior;  }  } V putAsync(K key, V value, long duration, TimeUnit unit) { Expiry<K, V> expiry = (Expiry)new Async.AsyncExpiry<>(new BoundedLocalCache.BoundedPolicy.FixedExpireAfterWrite<>(duration, unit)); CompletableFuture<V> completableFuture1 = CompletableFuture.completedFuture(value); CompletableFuture<V> oldValueFuture = BoundedLocalCache.BoundedPolicy.this.cache.put(key, completableFuture1, (Expiry)expiry, false); return Async.getWhenSuccessful(oldValueFuture); } public V compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction, Duration duration) { Objects.requireNonNull(key); Objects.requireNonNull(duration); Objects.requireNonNull(remappingFunction); Caffeine.requireArgument(!duration.isNegative(), "duration cannot be negative: %s", new Object[] { duration }); BoundedLocalCache.BoundedPolicy.FixedExpireAfterWrite<K, V> expiry = new BoundedLocalCache.BoundedPolicy.FixedExpireAfterWrite<>(Caffeine.saturatedToNanos(duration), TimeUnit.NANOSECONDS); return BoundedLocalCache.BoundedPolicy.this.cache.isAsync ? computeAsync(key, remappingFunction, expiry) : BoundedLocalCache.BoundedPolicy.this.cache.compute(key, remappingFunction, expiry, true, true); } V computeAsync(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction, Expiry<? super K, ? super V> expiry) { LocalCache<K, CompletableFuture<V>> delegate = BoundedLocalCache.BoundedPolicy.this.cache; V[] newValue = (V[])new Object[1]; while (true) { Async.getWhenSuccessful(delegate.getIfPresentQuietly(key)); CompletableFuture<V> valueFuture = delegate.compute(key, (k, oldValueFuture) -> { if (oldValueFuture != null && !oldValueFuture.isDone()) return oldValueFuture;  V oldValue = Async.getIfReady(oldValueFuture); BiFunction<? super K, ? super V, ? extends V> function = delegate.statsAware(remappingFunction, true, true); newValue[0] = function.apply((K)key, oldValue); return (newValue[0] == null) ? null : CompletableFuture.<Object>completedFuture(newValue[0]); }new Async.AsyncExpiry<>(expiry), false, false); if (newValue[0] != null) return newValue[0];  if (valueFuture == null) return null;  }  } public Map<K, V> oldest(int limit) { return oldest(new BoundedLocalCache.SizeLimiter<>(Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()), limit)); } public <T> T oldest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) { return BoundedLocalCache.BoundedPolicy.this.cache.snapshot(BoundedLocalCache.BoundedPolicy.this.cache.timerWheel(), BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction); } public Map<K, V> youngest(int limit) { return youngest(new BoundedLocalCache.SizeLimiter<>(Math.min(limit, BoundedLocalCache.BoundedPolicy.this.cache.size()), limit)); } public <T> T youngest(Function<Stream<Policy.CacheEntry<K, V>>, T> mappingFunction) { Objects.requireNonNull(BoundedLocalCache.BoundedPolicy.this.cache.timerWheel()); return BoundedLocalCache.BoundedPolicy.this.cache.snapshot(BoundedLocalCache.BoundedPolicy.this.cache.timerWheel()::descendingIterator, BoundedLocalCache.BoundedPolicy.this.transformer, mappingFunction); } } static final class FixedExpireAfterWrite<K, V> implements Expiry<K, V> { final long duration; final TimeUnit unit; FixedExpireAfterWrite(long duration, TimeUnit unit) { this.duration = duration; this.unit = unit; } public long expireAfterCreate(K key, V value, long currentTime) { return this.unit.toNanos(this.duration); } public long expireAfterUpdate(K key, V value, long currentTime, long currentDuration) { return this.unit.toNanos(this.duration); } public long expireAfterRead(K key, V value, long currentTime, long currentDuration) { return currentDuration; } } final class BoundedRefreshAfterWrite implements Policy.FixedRefresh<K, V> { public void setRefreshesAfter(long duration, TimeUnit unit) { Caffeine.requireArgument((duration >= 0L)); BoundedLocalCache.BoundedPolicy.this.cache.setRefreshAfterWriteNanos(unit.toNanos(duration)); BoundedLocalCache.BoundedPolicy.this.cache.scheduleAfterWrite(); }
/*      */      public OptionalLong ageOf(K key, TimeUnit unit) {
/*      */       Objects.requireNonNull(key);
/*      */       Objects.requireNonNull(unit);
/*      */       Object lookupKey = BoundedLocalCache.BoundedPolicy.this.cache.nodeFactory.newLookupKey(key);
/*      */       Node<K, V> node = (Node<K, V>)BoundedLocalCache.BoundedPolicy.this.cache.data.get(lookupKey);
/*      */       if (node == null)
/*      */         return OptionalLong.empty(); 
/*      */       long now = BoundedLocalCache.BoundedPolicy.this.cache.expirationTicker().read();
/*      */       return BoundedLocalCache.BoundedPolicy.this.cache.hasExpired(node, now) ? OptionalLong.empty() : OptionalLong.of(unit.convert(now - node.getWriteTime(), TimeUnit.NANOSECONDS));
/*      */     } public long getRefreshesAfter(TimeUnit unit) {
/*      */       return unit.convert(BoundedLocalCache.BoundedPolicy.this.cache.refreshAfterWriteNanos(), TimeUnit.NANOSECONDS);
/*      */     } }
/*      */   static final class BoundedLocalLoadingCache<K, V> extends BoundedLocalManualCache<K, V> implements LocalLoadingCache<K, V> { private static final long serialVersionUID = 1L; final Function<K, V> mappingFunction; final Function<Set<? extends K>, Map<K, V>> bulkMappingFunction;
/*      */     BoundedLocalLoadingCache(Caffeine<K, V> builder, CacheLoader<? super K, V> loader) {
/* 4376 */       super(builder, loader);
/* 4377 */       Objects.requireNonNull(loader);
/* 4378 */       this.mappingFunction = LocalLoadingCache.newMappingFunction(loader);
/* 4379 */       this.bulkMappingFunction = LocalLoadingCache.newBulkMappingFunction(loader);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public AsyncCacheLoader<? super K, V> cacheLoader() {
/* 4385 */       return this.cache.cacheLoader;
/*      */     }
/*      */ 
/*      */     
/*      */     public Function<K, V> mappingFunction() {
/* 4390 */       return this.mappingFunction;
/*      */     }
/*      */ 
/*      */     
/*      */     public Function<Set<? extends K>, Map<K, V>> bulkMappingFunction() {
/* 4395 */       return this.bulkMappingFunction;
/*      */     }
/*      */ 
/*      */     
/*      */     private void readObject(ObjectInputStream stream) throws InvalidObjectException {
/* 4400 */       throw new InvalidObjectException("Proxy required");
/*      */     }
/*      */     
/*      */     private Object writeReplace() {
/* 4404 */       return BoundedLocalCache.makeSerializationProxy(this.cache);
/*      */     } }
/*      */ 
/*      */ 
/*      */   
/*      */   static final class BoundedLocalAsyncCache<K, V>
/*      */     implements LocalAsyncCache<K, V>, Serializable
/*      */   {
/*      */     private static final long serialVersionUID = 1L;
/*      */     
/*      */     final BoundedLocalCache<K, CompletableFuture<V>> cache;
/*      */     
/*      */     final boolean isWeighted;
/*      */     ConcurrentMap<K, CompletableFuture<V>> mapView;
/*      */     LocalAsyncCache.CacheView<K, V> cacheView;
/*      */     Policy<K, V> policy;
/*      */     
/*      */     BoundedLocalAsyncCache(Caffeine<K, V> builder) {
/* 4422 */       this
/* 4423 */         .cache = LocalCacheFactory.newBoundedLocalCache((Caffeine)builder, null, true);
/* 4424 */       this.isWeighted = builder.isWeighted();
/*      */     }
/*      */ 
/*      */     
/*      */     public BoundedLocalCache<K, CompletableFuture<V>> cache() {
/* 4429 */       return this.cache;
/*      */     }
/*      */ 
/*      */     
/*      */     public ConcurrentMap<K, CompletableFuture<V>> asMap() {
/* 4434 */       return (this.mapView == null) ? (this.mapView = new LocalAsyncCache.AsyncAsMapView<>(this)) : this.mapView;
/*      */     }
/*      */ 
/*      */     
/*      */     public Cache<K, V> synchronous() {
/* 4439 */       return (this.cacheView == null) ? (this.cacheView = new LocalAsyncCache.CacheView<>(this)) : this.cacheView;
/*      */     }
/*      */ 
/*      */     
/*      */     public Policy<K, V> policy() {
/* 4444 */       if (this.policy == null) {
/*      */         
/* 4446 */         BoundedLocalCache<K, CompletableFuture<V>> boundedLocalCache = this.cache;
/* 4447 */         Function<CompletableFuture<V>, V> transformer = Async::getIfReady;
/*      */         
/* 4449 */         Function<CompletableFuture<V>, V> function1 = transformer;
/* 4450 */         this.policy = new BoundedLocalCache.BoundedPolicy<>((BoundedLocalCache)boundedLocalCache, (Function)function1, this.isWeighted);
/*      */       } 
/* 4452 */       return this.policy;
/*      */     }
/*      */ 
/*      */     
/*      */     private void readObject(ObjectInputStream stream) throws InvalidObjectException {
/* 4457 */       throw new InvalidObjectException("Proxy required");
/*      */     }
/*      */     
/*      */     private Object writeReplace() {
/* 4461 */       return BoundedLocalCache.makeSerializationProxy(this.cache);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   static final class BoundedLocalAsyncLoadingCache<K, V>
/*      */     extends LocalAsyncLoadingCache<K, V>
/*      */     implements Serializable
/*      */   {
/*      */     private static final long serialVersionUID = 1L;
/*      */     
/*      */     final BoundedLocalCache<K, CompletableFuture<V>> cache;
/*      */     
/*      */     final boolean isWeighted;
/*      */     ConcurrentMap<K, CompletableFuture<V>> mapView;
/*      */     Policy<K, V> policy;
/*      */     
/*      */     BoundedLocalAsyncLoadingCache(Caffeine<K, V> builder, AsyncCacheLoader<? super K, V> loader) {
/* 4479 */       super(loader);
/* 4480 */       this.isWeighted = builder.isWeighted();
/* 4481 */       this
/* 4482 */         .cache = LocalCacheFactory.newBoundedLocalCache((Caffeine)builder, (AsyncCacheLoader)loader, true);
/*      */     }
/*      */ 
/*      */     
/*      */     public BoundedLocalCache<K, CompletableFuture<V>> cache() {
/* 4487 */       return this.cache;
/*      */     }
/*      */ 
/*      */     
/*      */     public ConcurrentMap<K, CompletableFuture<V>> asMap() {
/* 4492 */       return (this.mapView == null) ? (this.mapView = new LocalAsyncCache.AsyncAsMapView<>(this)) : this.mapView;
/*      */     }
/*      */ 
/*      */     
/*      */     public Policy<K, V> policy() {
/* 4497 */       if (this.policy == null) {
/*      */         
/* 4499 */         BoundedLocalCache<K, CompletableFuture<V>> boundedLocalCache = this.cache;
/* 4500 */         Function<CompletableFuture<V>, V> transformer = Async::getIfReady;
/*      */         
/* 4502 */         Function<CompletableFuture<V>, V> function1 = transformer;
/* 4503 */         this.policy = new BoundedLocalCache.BoundedPolicy<>((BoundedLocalCache)boundedLocalCache, (Function)function1, this.isWeighted);
/*      */       } 
/* 4505 */       return this.policy;
/*      */     }
/*      */ 
/*      */     
/*      */     private void readObject(ObjectInputStream stream) throws InvalidObjectException {
/* 4510 */       throw new InvalidObjectException("Proxy required");
/*      */     }
/*      */     
/*      */     private Object writeReplace() {
/* 4514 */       return BoundedLocalCache.makeSerializationProxy(this.cache);
/*      */     }
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\BoundedLocalCache.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */