/*     */ package org.antlr.axiom.v4.runtime.misc;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.NoSuchElementException;
/*     */ import java.util.Set;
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
/*     */ public class Array2DHashSet<T>
/*     */   implements Set<T>
/*     */ {
/*     */   public static final int INITAL_CAPACITY = 16;
/*     */   public static final int INITAL_BUCKET_CAPACITY = 8;
/*     */   public static final double LOAD_FACTOR = 0.75D;
/*     */   protected final AbstractEqualityComparator<? super T> comparator;
/*     */   protected T[][] buckets;
/*  27 */   protected int n = 0;
/*     */   
/*  29 */   protected int threshold = (int)Math.floor(12.0D);
/*     */   
/*  31 */   protected int currentPrime = 1;
/*  32 */   protected int initialBucketCapacity = 8;
/*     */   
/*     */   public Array2DHashSet() {
/*  35 */     this(null, 16, 8);
/*     */   }
/*     */   
/*     */   public Array2DHashSet(AbstractEqualityComparator<? super T> comparator) {
/*  39 */     this(comparator, 16, 8);
/*     */   }
/*     */   
/*     */   public Array2DHashSet(AbstractEqualityComparator<? super T> comparator, int initialCapacity, int initialBucketCapacity) {
/*  43 */     if (comparator == null) {
/*  44 */       comparator = ObjectEqualityComparator.INSTANCE;
/*     */     }
/*     */     
/*  47 */     this.comparator = comparator;
/*  48 */     this.buckets = createBuckets(initialCapacity);
/*  49 */     this.initialBucketCapacity = initialBucketCapacity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final T getOrAdd(T o) {
/*  58 */     if (this.n > this.threshold) expand(); 
/*  59 */     return getOrAddImpl(o);
/*     */   }
/*     */   
/*     */   protected T getOrAddImpl(T o) {
/*  63 */     int b = getBucket(o);
/*  64 */     T[] bucket = this.buckets[b];
/*     */ 
/*     */     
/*  67 */     if (bucket == null) {
/*  68 */       bucket = createBucket(this.initialBucketCapacity);
/*  69 */       bucket[0] = o;
/*  70 */       this.buckets[b] = bucket;
/*  71 */       this.n++;
/*  72 */       return o;
/*     */     } 
/*     */ 
/*     */     
/*  76 */     for (int i = 0; i < bucket.length; i++) {
/*  77 */       T existing = bucket[i];
/*  78 */       if (existing == null) {
/*  79 */         bucket[i] = o;
/*  80 */         this.n++;
/*  81 */         return o;
/*     */       } 
/*  83 */       if (this.comparator.equals(existing, o)) return existing;
/*     */     
/*     */     } 
/*     */     
/*  87 */     int oldLength = bucket.length;
/*  88 */     bucket = Arrays.copyOf(bucket, bucket.length * 2);
/*  89 */     this.buckets[b] = bucket;
/*  90 */     bucket[oldLength] = o;
/*  91 */     this.n++;
/*  92 */     return o;
/*     */   }
/*     */   
/*     */   public T get(T o) {
/*  96 */     if (o == null) return o; 
/*  97 */     int b = getBucket(o);
/*  98 */     T[] bucket = this.buckets[b];
/*  99 */     if (bucket == null) return null; 
/* 100 */     for (T e : bucket) {
/* 101 */       if (e == null) return null; 
/* 102 */       if (this.comparator.equals(e, o)) return e; 
/*     */     } 
/* 104 */     return null;
/*     */   }
/*     */   
/*     */   protected final int getBucket(T o) {
/* 108 */     int hash = this.comparator.hashCode(o);
/* 109 */     int b = hash & this.buckets.length - 1;
/* 110 */     return b;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 115 */     int hash = MurmurHash.initialize();
/* 116 */     for (T[] bucket : this.buckets) {
/* 117 */       if (bucket != null) {
/* 118 */         for (T o : bucket) {
/* 119 */           if (o == null)
/* 120 */             break;  hash = MurmurHash.update(hash, this.comparator.hashCode(o));
/*     */         } 
/*     */       }
/*     */     } 
/* 124 */     hash = MurmurHash.finish(hash, size());
/* 125 */     return hash;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 130 */     if (o == this) return true; 
/* 131 */     if (!(o instanceof Array2DHashSet)) return false; 
/* 132 */     Array2DHashSet<?> other = (Array2DHashSet)o;
/* 133 */     if (other.size() != size()) return false; 
/* 134 */     boolean same = containsAll(other);
/* 135 */     return same;
/*     */   }
/*     */   
/*     */   protected void expand() {
/* 139 */     T[][] old = this.buckets;
/* 140 */     this.currentPrime += 4;
/* 141 */     int newCapacity = this.buckets.length * 2;
/* 142 */     T[][] newTable = createBuckets(newCapacity);
/* 143 */     int[] newBucketLengths = new int[newTable.length];
/* 144 */     this.buckets = newTable;
/* 145 */     this.threshold = (int)(newCapacity * 0.75D);
/*     */ 
/*     */     
/* 148 */     int oldSize = size();
/* 149 */     for (T[] bucket : old) {
/* 150 */       if (bucket != null)
/*     */       {
/*     */ 
/*     */         
/* 154 */         for (T o : bucket) {
/* 155 */           T[] newBucket; if (o == null) {
/*     */             break;
/*     */           }
/*     */           
/* 159 */           int b = getBucket(o);
/* 160 */           int bucketLength = newBucketLengths[b];
/*     */           
/* 162 */           if (bucketLength == 0) {
/*     */             
/* 164 */             newBucket = createBucket(this.initialBucketCapacity);
/* 165 */             newTable[b] = newBucket;
/*     */           } else {
/*     */             
/* 168 */             newBucket = newTable[b];
/* 169 */             if (bucketLength == newBucket.length) {
/*     */               
/* 171 */               newBucket = Arrays.copyOf(newBucket, newBucket.length * 2);
/* 172 */               newTable[b] = newBucket;
/*     */             } 
/*     */           } 
/*     */           
/* 176 */           newBucket[bucketLength] = o;
/* 177 */           newBucketLengths[b] = newBucketLengths[b] + 1;
/*     */         } 
/*     */       }
/*     */     } 
/* 181 */     assert this.n == oldSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean add(T t) {
/* 186 */     T existing = getOrAdd(t);
/* 187 */     return (existing == t);
/*     */   }
/*     */ 
/*     */   
/*     */   public final int size() {
/* 192 */     return this.n;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isEmpty() {
/* 197 */     return (this.n == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean contains(Object o) {
/* 202 */     return containsFast(asElementType(o));
/*     */   }
/*     */   
/*     */   public boolean containsFast(T obj) {
/* 206 */     if (obj == null) {
/* 207 */       return false;
/*     */     }
/*     */     
/* 210 */     return (get(obj) != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterator<T> iterator() {
/* 215 */     return new SetIterator(toArray());
/*     */   }
/*     */ 
/*     */   
/*     */   public T[] toArray() {
/* 220 */     T[] a = createBucket(size());
/* 221 */     int i = 0;
/* 222 */     for (T[] bucket : this.buckets) {
/* 223 */       if (bucket != null)
/*     */       {
/*     */ 
/*     */         
/* 227 */         for (T o : bucket) {
/* 228 */           if (o == null) {
/*     */             break;
/*     */           }
/*     */           
/* 232 */           a[i++] = o;
/*     */         } 
/*     */       }
/*     */     } 
/* 236 */     return a;
/*     */   }
/*     */ 
/*     */   
/*     */   public <U> U[] toArray(U[] a) {
/* 241 */     if (a.length < size()) {
/* 242 */       a = Arrays.copyOf(a, size());
/*     */     }
/*     */     
/* 245 */     int i = 0;
/* 246 */     for (T[] bucket : this.buckets) {
/* 247 */       if (bucket != null)
/*     */       {
/*     */ 
/*     */         
/* 251 */         for (T o : bucket) {
/* 252 */           if (o == null) {
/*     */             break;
/*     */           }
/*     */ 
/*     */           
/* 257 */           T t1 = o;
/* 258 */           a[i++] = (U)t1;
/*     */         }  } 
/*     */     } 
/* 261 */     return a;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean remove(Object o) {
/* 266 */     return removeFast(asElementType(o));
/*     */   }
/*     */   
/*     */   public boolean removeFast(T obj) {
/* 270 */     if (obj == null) {
/* 271 */       return false;
/*     */     }
/*     */     
/* 274 */     int b = getBucket(obj);
/* 275 */     T[] bucket = this.buckets[b];
/* 276 */     if (bucket == null)
/*     */     {
/* 278 */       return false;
/*     */     }
/*     */     
/* 281 */     for (int i = 0; i < bucket.length; i++) {
/* 282 */       T e = bucket[i];
/* 283 */       if (e == null)
/*     */       {
/* 285 */         return false;
/*     */       }
/*     */       
/* 288 */       if (this.comparator.equals(e, obj)) {
/*     */         
/* 290 */         System.arraycopy(bucket, i + 1, bucket, i, bucket.length - i - 1);
/* 291 */         bucket[bucket.length - 1] = null;
/* 292 */         this.n--;
/* 293 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 297 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsAll(Collection<?> collection) {
/* 302 */     if (collection instanceof Array2DHashSet) {
/* 303 */       Array2DHashSet<?> s = (Array2DHashSet)collection;
/* 304 */       for (T[] arrayOfT : s.buckets) {
/* 305 */         if (arrayOfT != null)
/* 306 */           for (T o : arrayOfT) {
/* 307 */             if (o == null)
/* 308 */               break;  if (!containsFast(asElementType(o))) return false;
/*     */           
/*     */           }  
/*     */       } 
/*     */     } else {
/* 313 */       for (Object o : collection) {
/* 314 */         if (!containsFast(asElementType(o))) return false; 
/*     */       } 
/*     */     } 
/* 317 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean addAll(Collection<? extends T> c) {
/* 322 */     boolean changed = false;
/* 323 */     for (T o : c) {
/* 324 */       T existing = getOrAdd(o);
/* 325 */       if (existing != o) changed = true; 
/*     */     } 
/* 327 */     return changed;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean retainAll(Collection<?> c) {
/* 332 */     int newsize = 0;
/* 333 */     for (T[] bucket : this.buckets) {
/* 334 */       if (bucket != null) {
/*     */         int i;
/*     */ 
/*     */         
/*     */         int j;
/*     */         
/* 340 */         for (i = 0, j = 0; i < bucket.length && 
/* 341 */           bucket[i] != null; i++) {
/*     */ 
/*     */ 
/*     */           
/* 345 */           if (c.contains(bucket[i])) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 351 */             if (i != j) {
/* 352 */               bucket[j] = bucket[i];
/*     */             }
/*     */             
/* 355 */             j++;
/* 356 */             newsize++;
/*     */           } 
/*     */         } 
/* 359 */         newsize += j;
/*     */         
/* 361 */         while (j < i) {
/* 362 */           bucket[j] = null;
/* 363 */           j++;
/*     */         } 
/*     */       } 
/*     */     } 
/* 367 */     boolean changed = (newsize != this.n);
/* 368 */     this.n = newsize;
/* 369 */     return changed;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean removeAll(Collection<?> c) {
/* 374 */     boolean changed = false;
/* 375 */     for (Object o : c) {
/* 376 */       changed |= removeFast(asElementType(o));
/*     */     }
/*     */     
/* 379 */     return changed;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 384 */     this.buckets = createBuckets(16);
/* 385 */     this.n = 0;
/* 386 */     this.threshold = (int)Math.floor(12.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 391 */     if (size() == 0) return "{}";
/*     */     
/* 393 */     StringBuilder buf = new StringBuilder();
/* 394 */     buf.append('{');
/* 395 */     boolean first = true;
/* 396 */     for (T[] bucket : this.buckets) {
/* 397 */       if (bucket != null)
/* 398 */         for (T o : bucket) {
/* 399 */           if (o == null)
/* 400 */             break;  if (first) { first = false; }
/* 401 */           else { buf.append(", "); }
/* 402 */            buf.append(o.toString());
/*     */         }  
/*     */     } 
/* 405 */     buf.append('}');
/* 406 */     return buf.toString();
/*     */   }
/*     */   
/*     */   public String toTableString() {
/* 410 */     StringBuilder buf = new StringBuilder();
/* 411 */     for (T[] bucket : this.buckets) {
/* 412 */       if (bucket == null) {
/* 413 */         buf.append("null\n");
/*     */       } else {
/*     */         
/* 416 */         buf.append('[');
/* 417 */         boolean first = true;
/* 418 */         for (T o : bucket) {
/* 419 */           if (first) { first = false; }
/* 420 */           else { buf.append(" "); }
/* 421 */            if (o == null) { buf.append("_"); }
/* 422 */           else { buf.append(o.toString()); }
/*     */         
/* 424 */         }  buf.append("]\n");
/*     */       } 
/* 426 */     }  return buf.toString();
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
/*     */   protected T asElementType(Object o) {
/* 444 */     return (T)o;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected T[][] createBuckets(int capacity) {
/* 455 */     return (T[][])new Object[capacity][];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected T[] createBucket(int capacity) {
/* 466 */     return (T[])new Object[capacity];
/*     */   }
/*     */   
/*     */   protected class SetIterator implements Iterator<T> {
/*     */     final T[] data;
/* 471 */     int nextIndex = 0;
/*     */     boolean removed = true;
/*     */     
/*     */     public SetIterator(T[] data) {
/* 475 */       this.data = data;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean hasNext() {
/* 480 */       return (this.nextIndex < this.data.length);
/*     */     }
/*     */ 
/*     */     
/*     */     public T next() {
/* 485 */       if (!hasNext()) {
/* 486 */         throw new NoSuchElementException();
/*     */       }
/*     */       
/* 489 */       this.removed = false;
/* 490 */       return this.data[this.nextIndex++];
/*     */     }
/*     */ 
/*     */     
/*     */     public void remove() {
/* 495 */       if (this.removed) {
/* 496 */         throw new IllegalStateException();
/*     */       }
/*     */       
/* 499 */       Array2DHashSet.this.remove(this.data[this.nextIndex - 1]);
/* 500 */       this.removed = true;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\misc\Array2DHashSet.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */