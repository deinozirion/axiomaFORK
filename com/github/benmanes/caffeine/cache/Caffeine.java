/*      */ package com.github.benmanes.caffeine.cache;
/*      */ 
/*      */ import com.github.benmanes.caffeine.cache.stats.StatsCounter;
/*      */ import com.google.errorprone.annotations.CanIgnoreReturnValue;
/*      */ import com.google.errorprone.annotations.CheckReturnValue;
/*      */ import com.google.errorprone.annotations.FormatMethod;
/*      */ import java.time.Duration;
/*      */ import java.util.Collection;
/*      */ import java.util.Locale;
/*      */ import java.util.Objects;
/*      */ import java.util.concurrent.Executor;
/*      */ import java.util.concurrent.ForkJoinPool;
/*      */ import java.util.concurrent.TimeUnit;
/*      */ import java.util.function.Supplier;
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
/*      */ public final class Caffeine<K, V>
/*      */ {
/*  142 */   static final Supplier<StatsCounter> ENABLED_STATS_COUNTER_SUPPLIER = com.github.benmanes.caffeine.cache.stats.ConcurrentStatsCounter::new; static final double DEFAULT_LOAD_FACTOR = 0.75D; static final int UNSET_INT = -1; static final int DEFAULT_INITIAL_CAPACITY = 16;
/*  143 */   static final System.Logger logger = System.getLogger(Caffeine.class.getName()); static final int DEFAULT_EXPIRATION_NANOS = 0;
/*      */   static final int DEFAULT_REFRESH_NANOS = 0;
/*      */   
/*  146 */   enum Strength { WEAK, SOFT; }
/*      */ 
/*      */ 
/*      */   
/*      */   boolean strictParsing = true;
/*      */ 
/*      */   
/*      */   boolean interner;
/*      */ 
/*      */   
/*  156 */   long maximumSize = -1L;
/*  157 */   long maximumWeight = -1L;
/*  158 */   int initialCapacity = -1;
/*      */   
/*  160 */   long expireAfterWriteNanos = -1L;
/*  161 */   long expireAfterAccessNanos = -1L;
/*  162 */   long refreshAfterWriteNanos = -1L;
/*      */   
/*      */   RemovalListener<? super K, ? super V> evictionListener;
/*      */   
/*      */   RemovalListener<? super K, ? super V> removalListener;
/*      */   
/*      */   Supplier<StatsCounter> statsCounterSupplier;
/*      */   
/*      */   Weigher<? super K, ? super V> weigher;
/*      */   
/*      */   Expiry<? super K, ? super V> expiry;
/*      */   Scheduler scheduler;
/*      */   Executor executor;
/*      */   Ticker ticker;
/*      */   Strength keyStrength;
/*      */   Strength valueStrength;
/*      */   
/*      */   @FormatMethod
/*      */   static void requireArgument(boolean expression, String template, Object... args) {
/*  181 */     if (!expression) {
/*  182 */       throw new IllegalArgumentException(String.format(Locale.US, template, args));
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   static void requireArgument(boolean expression) {
/*  188 */     if (!expression) {
/*  189 */       throw new IllegalArgumentException();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   static void requireState(boolean expression) {
/*  195 */     if (!expression) {
/*  196 */       throw new IllegalStateException();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   @FormatMethod
/*      */   static void requireState(boolean expression, String template, Object... args) {
/*  203 */     if (!expression) {
/*  204 */       throw new IllegalStateException(String.format(Locale.US, template, args));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   static int ceilingPowerOfTwo(int x) {
/*  211 */     return 1 << -Integer.numberOfLeadingZeros(x - 1);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   static long ceilingPowerOfTwo(long x) {
/*  217 */     return 1L << -Long.numberOfLeadingZeros(x - 1L);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static int calculateHashMapCapacity(int numMappings) {
/*  228 */     return (int)Math.ceil(numMappings / 0.75D);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static int calculateHashMapCapacity(Iterable<?> iterable) {
/*  239 */     return (iterable instanceof Collection) ? 
/*  240 */       calculateHashMapCapacity(((Collection)iterable).size()) : 
/*  241 */       16;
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
/*      */   @CheckReturnValue
/*      */   public static Caffeine<Object, Object> newBuilder() {
/*  255 */     return new Caffeine<>();
/*      */   }
/*      */ 
/*      */   
/*      */   @CheckReturnValue
/*      */   static <K> BoundedLocalCache<K, Boolean> newWeakInterner() {
/*  261 */     Caffeine<K, Boolean> builder = (new Caffeine<>()).executor(Runnable::run).weakKeys();
/*  262 */     builder.interner = true;
/*  263 */     return LocalCacheFactory.newBoundedLocalCache(builder, null, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @CheckReturnValue
/*      */   public static Caffeine<Object, Object> from(CaffeineSpec spec) {
/*  274 */     Caffeine<Object, Object> builder = spec.toBuilder();
/*  275 */     builder.strictParsing = false;
/*  276 */     return builder;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @CheckReturnValue
/*      */   public static Caffeine<Object, Object> from(String spec) {
/*  287 */     return from(CaffeineSpec.parse(spec));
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> initialCapacity(int initialCapacity) {
/*  302 */     requireState((this.initialCapacity == -1), "initial capacity was already set to %s", new Object[] {
/*  303 */           Integer.valueOf(this.initialCapacity) });
/*  304 */     requireArgument((initialCapacity >= 0));
/*  305 */     this.initialCapacity = initialCapacity;
/*  306 */     return this;
/*      */   }
/*      */   
/*      */   boolean hasInitialCapacity() {
/*  310 */     return (this.initialCapacity != -1);
/*      */   }
/*      */   
/*      */   int getInitialCapacity() {
/*  314 */     return hasInitialCapacity() ? this.initialCapacity : 16;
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> executor(Executor executor) {
/*  336 */     requireState((this.executor == null), "executor was already set to %s", new Object[] { this.executor });
/*  337 */     this.executor = Objects.<Executor>requireNonNull(executor);
/*  338 */     return this;
/*      */   }
/*      */   
/*      */   Executor getExecutor() {
/*  342 */     return (this.executor == null) ? ForkJoinPool.commonPool() : this.executor;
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> scheduler(Scheduler scheduler) {
/*  368 */     requireState((this.scheduler == null), "scheduler was already set to %s", new Object[] { this.scheduler });
/*  369 */     this.scheduler = Objects.<Scheduler>requireNonNull(scheduler);
/*  370 */     return this;
/*      */   }
/*      */   
/*      */   Scheduler getScheduler() {
/*  374 */     if (this.scheduler == null || this.scheduler == Scheduler.disabledScheduler())
/*  375 */       return Scheduler.disabledScheduler(); 
/*  376 */     if (this.scheduler == Scheduler.systemScheduler()) {
/*  377 */       return this.scheduler;
/*      */     }
/*  379 */     return Scheduler.guardedScheduler(this.scheduler);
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> maximumSize(long maximumSize) {
/*  403 */     requireState((this.maximumSize == -1L), "maximum size was already set to %s", new Object[] {
/*  404 */           Long.valueOf(this.maximumSize) });
/*  405 */     requireState((this.maximumWeight == -1L), "maximum weight was already set to %s", new Object[] {
/*  406 */           Long.valueOf(this.maximumWeight) });
/*  407 */     requireState((this.weigher == null), "maximum size can not be combined with weigher", new Object[0]);
/*  408 */     requireArgument((maximumSize >= 0L), "maximum size must not be negative", new Object[0]);
/*  409 */     this.maximumSize = maximumSize;
/*  410 */     return this;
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
/*      */ 
/*      */   
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> maximumWeight(long maximumWeight) {
/*  440 */     requireState((this.maximumWeight == -1L), "maximum weight was already set to %s", new Object[] {
/*  441 */           Long.valueOf(this.maximumWeight) });
/*  442 */     requireState((this.maximumSize == -1L), "maximum size was already set to %s", new Object[] {
/*  443 */           Long.valueOf(this.maximumSize) });
/*  444 */     requireArgument((maximumWeight >= 0L), "maximum weight must not be negative", new Object[0]);
/*  445 */     this.maximumWeight = maximumWeight;
/*  446 */     return this;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <K1 extends K, V1 extends V> Caffeine<K1, V1> weigher(Weigher<? super K1, ? super V1> weigher) {
/*  481 */     Objects.requireNonNull(weigher);
/*  482 */     requireState((this.weigher == null), "weigher was already set to %s", new Object[] { this.weigher });
/*  483 */     requireState((!this.strictParsing || this.maximumSize == -1L), "weigher can not be combined with maximum size", new Object[0]);
/*      */ 
/*      */ 
/*      */     
/*  487 */     Caffeine<K1, V1> self = this;
/*  488 */     self.weigher = weigher;
/*  489 */     return self;
/*      */   }
/*      */   
/*      */   boolean evicts() {
/*  493 */     return (getMaximum() != -1L);
/*      */   }
/*      */   
/*      */   boolean isWeighted() {
/*  497 */     return (this.weigher != null);
/*      */   }
/*      */   
/*      */   long getMaximum() {
/*  501 */     return isWeighted() ? this.maximumWeight : this.maximumSize;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   <K1 extends K, V1 extends V> Weigher<K1, V1> getWeigher(boolean isAsync) {
/*  508 */     Weigher<K1, V1> delegate = (this.weigher == null || this.weigher == Weigher.singletonWeigher()) ? Weigher.<K1, V1>singletonWeigher() : Weigher.<K1, V1>boundedWeigher((Weigher)this.weigher);
/*  509 */     return isAsync ? (Weigher<K1, V1>)new Async.AsyncWeigher<>(delegate) : delegate;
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> weakKeys() {
/*  533 */     requireState((this.keyStrength == null), "Key strength was already set to %s", new Object[] { this.keyStrength });
/*  534 */     this.keyStrength = Strength.WEAK;
/*  535 */     return this;
/*      */   }
/*      */   
/*      */   boolean isStrongKeys() {
/*  539 */     return (this.keyStrength == null);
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> weakValues() {
/*  563 */     requireState((this.valueStrength == null), "Value strength was already set to %s", new Object[] { this.valueStrength });
/*  564 */     this.valueStrength = Strength.WEAK;
/*  565 */     return this;
/*      */   }
/*      */   
/*      */   boolean isStrongValues() {
/*  569 */     return (this.valueStrength == null);
/*      */   }
/*      */   
/*      */   boolean isWeakValues() {
/*  573 */     return (this.valueStrength == Strength.WEAK);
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> softValues() {
/*  600 */     requireState((this.valueStrength == null), "Value strength was already set to %s", new Object[] { this.valueStrength });
/*  601 */     this.valueStrength = Strength.SOFT;
/*  602 */     return this;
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> expireAfterWrite(Duration duration) {
/*  623 */     return expireAfterWrite(saturatedToNanos(duration), TimeUnit.NANOSECONDS);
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> expireAfterWrite(long duration, TimeUnit unit) {
/*  647 */     requireState((this.expireAfterWriteNanos == -1L), "expireAfterWrite was already set to %s ns", new Object[] {
/*  648 */           Long.valueOf(this.expireAfterWriteNanos) });
/*  649 */     requireState((this.expiry == null), "expireAfterWrite may not be used with variable expiration", new Object[0]);
/*  650 */     requireArgument((duration >= 0L), "duration cannot be negative: %s %s", new Object[] { Long.valueOf(duration), unit });
/*  651 */     this.expireAfterWriteNanos = unit.toNanos(duration);
/*  652 */     return this;
/*      */   }
/*      */   
/*      */   long getExpiresAfterWriteNanos() {
/*  656 */     return expiresAfterWrite() ? this.expireAfterWriteNanos : 0L;
/*      */   }
/*      */   
/*      */   boolean expiresAfterWrite() {
/*  660 */     return (this.expireAfterWriteNanos != -1L);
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> expireAfterAccess(Duration duration) {
/*  684 */     return expireAfterAccess(saturatedToNanos(duration), TimeUnit.NANOSECONDS);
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> expireAfterAccess(long duration, TimeUnit unit) {
/*  711 */     requireState((this.expireAfterAccessNanos == -1L), "expireAfterAccess was already set to %s ns", new Object[] {
/*  712 */           Long.valueOf(this.expireAfterAccessNanos) });
/*  713 */     requireState((this.expiry == null), "expireAfterAccess may not be used with variable expiration", new Object[0]);
/*  714 */     requireArgument((duration >= 0L), "duration cannot be negative: %s %s", new Object[] { Long.valueOf(duration), unit });
/*  715 */     this.expireAfterAccessNanos = unit.toNanos(duration);
/*  716 */     return this;
/*      */   }
/*      */   
/*      */   long getExpiresAfterAccessNanos() {
/*  720 */     return expiresAfterAccess() ? this.expireAfterAccessNanos : 0L;
/*      */   }
/*      */   
/*      */   boolean expiresAfterAccess() {
/*  724 */     return (this.expireAfterAccessNanos != -1L);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <K1 extends K, V1 extends V> Caffeine<K1, V1> expireAfter(Expiry<? super K1, ? super V1> expiry) {
/*  756 */     Objects.requireNonNull(expiry);
/*  757 */     requireState((this.expiry == null), "Expiry was already set to %s", new Object[] { this.expiry });
/*  758 */     requireState((this.expireAfterAccessNanos == -1L), "Expiry may not be used with expiresAfterAccess", new Object[0]);
/*      */     
/*  760 */     requireState((this.expireAfterWriteNanos == -1L), "Expiry may not be used with expiresAfterWrite", new Object[0]);
/*      */ 
/*      */ 
/*      */     
/*  764 */     Caffeine<K1, V1> self = this;
/*  765 */     self.expiry = expiry;
/*  766 */     return self;
/*      */   }
/*      */   
/*      */   boolean expiresVariable() {
/*  770 */     return (this.expiry != null);
/*      */   }
/*      */ 
/*      */   
/*      */   Expiry<K, V> getExpiry(boolean isAsync) {
/*  775 */     return (isAsync && this.expiry != null) ? 
/*  776 */       (Expiry<K, V>)new Async.AsyncExpiry<>(this.expiry) : 
/*  777 */       (Expiry)this.expiry;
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> refreshAfterWrite(Duration duration) {
/*  802 */     return refreshAfterWrite(saturatedToNanos(duration), TimeUnit.NANOSECONDS);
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> refreshAfterWrite(long duration, TimeUnit unit) {
/*  830 */     Objects.requireNonNull(unit);
/*  831 */     requireState((this.refreshAfterWriteNanos == -1L), "refreshAfterWriteNanos was already set to %s ns", new Object[] {
/*  832 */           Long.valueOf(this.refreshAfterWriteNanos) });
/*  833 */     requireArgument((duration > 0L), "duration must be positive: %s %s", new Object[] { Long.valueOf(duration), unit });
/*  834 */     this.refreshAfterWriteNanos = unit.toNanos(duration);
/*  835 */     return this;
/*      */   }
/*      */   
/*      */   long getRefreshAfterWriteNanos() {
/*  839 */     return refreshAfterWrite() ? this.refreshAfterWriteNanos : 0L;
/*      */   }
/*      */   
/*      */   boolean refreshAfterWrite() {
/*  843 */     return (this.refreshAfterWriteNanos != -1L);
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> ticker(Ticker ticker) {
/*  860 */     requireState((this.ticker == null), "Ticker was already set to %s", new Object[] { this.ticker });
/*  861 */     this.ticker = Objects.<Ticker>requireNonNull(ticker);
/*  862 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   Ticker getTicker() {
/*  867 */     boolean useTicker = (expiresVariable() || expiresAfterAccess() || expiresAfterWrite() || refreshAfterWrite() || isRecordingStats());
/*  868 */     return useTicker ? (
/*  869 */       (this.ticker == null) ? Ticker.systemTicker() : this.ticker) : 
/*  870 */       Ticker.disabledTicker();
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
/*      */   public <K1 extends K, V1 extends V> Caffeine<K1, V1> evictionListener(RemovalListener<? super K1, ? super V1> evictionListener) {
/*  909 */     requireState((this.evictionListener == null), "eviction listener was already set to %s", new Object[] { this.evictionListener });
/*      */ 
/*      */ 
/*      */     
/*  913 */     Caffeine<K1, V1> self = this;
/*  914 */     self.evictionListener = Objects.<RemovalListener<? super K, ? super V>>requireNonNull(evictionListener);
/*  915 */     return self;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   <K1 extends K, V1 extends V> RemovalListener<K1, V1> getEvictionListener(boolean async) {
/*  921 */     RemovalListener<? super K, ? super V> removalListener = this.evictionListener;
/*  922 */     return (async && removalListener != null) ? 
/*  923 */       (RemovalListener<K1, V1>)new Async.AsyncEvictionListener<>((RemovalListener)removalListener) : 
/*  924 */       (RemovalListener)removalListener;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <K1 extends K, V1 extends V> Caffeine<K1, V1> removalListener(RemovalListener<? super K1, ? super V1> removalListener) {
/*  960 */     requireState((this.removalListener == null), "removal listener was already set to %s", new Object[] { this.removalListener });
/*      */ 
/*      */ 
/*      */     
/*  964 */     Caffeine<K1, V1> self = this;
/*  965 */     self.removalListener = Objects.<RemovalListener<? super K, ? super V>>requireNonNull(removalListener);
/*  966 */     return self;
/*      */   }
/*      */ 
/*      */   
/*      */   <K1 extends K, V1 extends V> RemovalListener<K1, V1> getRemovalListener(boolean async) {
/*  971 */     RemovalListener<? super K, ? super V> removalListener = this.removalListener;
/*  972 */     return (async && removalListener != null) ? 
/*  973 */       (RemovalListener<K1, V1>)new Async.AsyncRemovalListener<>((RemovalListener)removalListener, getExecutor()) : 
/*  974 */       (RemovalListener)removalListener;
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> recordStats() {
/*  987 */     requireState((this.statsCounterSupplier == null), "Statistics recording was already set", new Object[0]);
/*  988 */     this.statsCounterSupplier = ENABLED_STATS_COUNTER_SUPPLIER;
/*  989 */     return this;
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
/*      */   @CanIgnoreReturnValue
/*      */   public Caffeine<K, V> recordStats(Supplier<? extends StatsCounter> statsCounterSupplier) {
/* 1004 */     requireState((this.statsCounterSupplier == null), "Statistics recording was already set", new Object[0]);
/* 1005 */     Objects.requireNonNull(statsCounterSupplier);
/* 1006 */     this.statsCounterSupplier = (() -> StatsCounter.guardedStatsCounter(statsCounterSupplier.get()));
/* 1007 */     return this;
/*      */   }
/*      */   
/*      */   boolean isRecordingStats() {
/* 1011 */     return (this.statsCounterSupplier != null);
/*      */   }
/*      */   
/*      */   Supplier<StatsCounter> getStatsCounterSupplier() {
/* 1015 */     return (this.statsCounterSupplier == null) ? 
/* 1016 */       StatsCounter::disabledStatsCounter : 
/* 1017 */       this.statsCounterSupplier;
/*      */   }
/*      */   
/*      */   boolean isBounded() {
/* 1021 */     return (this.maximumSize != -1L || this.maximumWeight != -1L || this.expireAfterAccessNanos != -1L || this.expireAfterWriteNanos != -1L || this.expiry != null || this.keyStrength != null || this.valueStrength != null);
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
/*      */   @CheckReturnValue
/*      */   public <K1 extends K, V1 extends V> Cache<K1, V1> build() {
/* 1047 */     requireWeightWithWeigher();
/* 1048 */     requireNonLoadingCache();
/*      */ 
/*      */     
/* 1051 */     Caffeine<K1, V1> self = this;
/* 1052 */     return isBounded() ? 
/* 1053 */       new BoundedLocalCache.BoundedLocalManualCache<>(self) : 
/* 1054 */       new UnboundedLocalCache.UnboundedLocalManualCache<>(self);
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
/*      */   @CheckReturnValue
/*      */   public <K1 extends K, V1 extends V> LoadingCache<K1, V1> build(CacheLoader<? super K1, V1> loader) {
/* 1074 */     requireWeightWithWeigher();
/*      */ 
/*      */     
/* 1077 */     Caffeine<K1, V1> self = this;
/* 1078 */     return (isBounded() || refreshAfterWrite()) ? 
/* 1079 */       new BoundedLocalCache.BoundedLocalLoadingCache<>(self, loader) : 
/* 1080 */       new UnboundedLocalCache.UnboundedLocalLoadingCache<>(self, loader);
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
/*      */   @CheckReturnValue
/*      */   public <K1 extends K, V1 extends V> AsyncCache<K1, V1> buildAsync() {
/* 1105 */     requireState((this.valueStrength == null), "Weak or soft values can not be combined with AsyncCache", new Object[0]);
/* 1106 */     requireState((isStrongKeys() || this.evictionListener == null), "Weak keys cannot be combined eviction listener and with AsyncLoadingCache", new Object[0]);
/*      */     
/* 1108 */     requireWeightWithWeigher();
/* 1109 */     requireNonLoadingCache();
/*      */ 
/*      */     
/* 1112 */     Caffeine<K1, V1> self = this;
/* 1113 */     return isBounded() ? 
/* 1114 */       new BoundedLocalCache.BoundedLocalAsyncCache<>(self) : 
/* 1115 */       new UnboundedLocalCache.UnboundedLocalAsyncCache<>(self);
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
/*      */   @CheckReturnValue
/*      */   public <K1 extends K, V1 extends V> AsyncLoadingCache<K1, V1> buildAsync(CacheLoader<? super K1, V1> loader) {
/* 1139 */     return buildAsync(loader);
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
/*      */   @CheckReturnValue
/*      */   public <K1 extends K, V1 extends V> AsyncLoadingCache<K1, V1> buildAsync(AsyncCacheLoader<? super K1, V1> loader) {
/* 1163 */     requireState((this.valueStrength == null), "Weak or soft values can not be combined with AsyncLoadingCache", new Object[0]);
/*      */     
/* 1165 */     requireState((isStrongKeys() || this.evictionListener == null), "Weak keys cannot be combined eviction listener and with AsyncLoadingCache", new Object[0]);
/*      */     
/* 1167 */     requireWeightWithWeigher();
/* 1168 */     Objects.requireNonNull(loader);
/*      */ 
/*      */     
/* 1171 */     Caffeine<K1, V1> self = this;
/* 1172 */     return (isBounded() || refreshAfterWrite()) ? 
/* 1173 */       new BoundedLocalCache.BoundedLocalAsyncLoadingCache<>(self, loader) : 
/* 1174 */       new UnboundedLocalCache.UnboundedLocalAsyncLoadingCache<>(self, loader);
/*      */   }
/*      */   
/*      */   void requireNonLoadingCache() {
/* 1178 */     requireState((this.refreshAfterWriteNanos == -1L), "refreshAfterWrite requires a LoadingCache", new Object[0]);
/*      */   }
/*      */   
/*      */   void requireWeightWithWeigher() {
/* 1182 */     if (this.weigher == null) {
/* 1183 */       requireState((this.maximumWeight == -1L), "maximumWeight requires weigher", new Object[0]);
/* 1184 */     } else if (this.strictParsing) {
/* 1185 */       requireState((this.maximumWeight != -1L), "weigher requires maximumWeight", new Object[0]);
/* 1186 */     } else if (this.maximumWeight == -1L) {
/* 1187 */       logger.log(System.Logger.Level.WARNING, "ignoring weigher specified without maximumWeight");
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
/*      */   static long saturatedToNanos(Duration duration) {
/*      */     try {
/* 1202 */       return duration.toNanos();
/* 1203 */     } catch (ArithmeticException tooBig) {
/* 1204 */       return duration.isNegative() ? Long.MIN_VALUE : Long.MAX_VALUE;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString() {
/* 1214 */     StringBuilder s = new StringBuilder(75);
/* 1215 */     s.append(getClass().getSimpleName()).append('{');
/* 1216 */     int baseLength = s.length();
/* 1217 */     if (this.initialCapacity != -1) {
/* 1218 */       s.append("initialCapacity=").append(this.initialCapacity).append(", ");
/*      */     }
/* 1220 */     if (this.maximumSize != -1L) {
/* 1221 */       s.append("maximumSize=").append(this.maximumSize).append(", ");
/*      */     }
/* 1223 */     if (this.maximumWeight != -1L) {
/* 1224 */       s.append("maximumWeight=").append(this.maximumWeight).append(", ");
/*      */     }
/* 1226 */     if (this.expireAfterWriteNanos != -1L) {
/* 1227 */       s.append("expireAfterWrite=").append(this.expireAfterWriteNanos).append("ns, ");
/*      */     }
/* 1229 */     if (this.expireAfterAccessNanos != -1L) {
/* 1230 */       s.append("expireAfterAccess=").append(this.expireAfterAccessNanos).append("ns, ");
/*      */     }
/* 1232 */     if (this.expiry != null) {
/* 1233 */       s.append("expiry, ");
/*      */     }
/* 1235 */     if (this.refreshAfterWriteNanos != -1L) {
/* 1236 */       s.append("refreshAfterWrite=").append(this.refreshAfterWriteNanos).append("ns, ");
/*      */     }
/* 1238 */     if (this.keyStrength != null) {
/* 1239 */       s.append("keyStrength=").append(this.keyStrength.toString().toLowerCase(Locale.US)).append(", ");
/*      */     }
/* 1241 */     if (this.valueStrength != null) {
/* 1242 */       s.append("valueStrength=").append(this.valueStrength.toString().toLowerCase(Locale.US)).append(", ");
/*      */     }
/* 1244 */     if (this.evictionListener != null) {
/* 1245 */       s.append("evictionListener, ");
/*      */     }
/* 1247 */     if (this.removalListener != null) {
/* 1248 */       s.append("removalListener, ");
/*      */     }
/* 1250 */     if (s.length() > baseLength) {
/* 1251 */       s.delete(s.length() - 2, s.length());
/*      */     }
/* 1253 */     return s.append('}').toString();
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\Caffeine.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */