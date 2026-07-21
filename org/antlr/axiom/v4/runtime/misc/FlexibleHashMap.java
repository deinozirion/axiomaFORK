/*     */ package org.antlr.axiom.v4.runtime.misc;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FlexibleHashMap<K, V>
/*     */   implements Map<K, V>
/*     */ {
/*     */   public static final int INITAL_CAPACITY = 16;
/*     */   public static final int INITAL_BUCKET_CAPACITY = 8;
/*     */   public static final double LOAD_FACTOR = 0.75D;
/*     */   protected final AbstractEqualityComparator<? super K> comparator;
/*     */   protected LinkedList<Entry<K, V>>[] buckets;
/*     */   
/*     */   public static class Entry<K, V>
/*     */   {
/*     */     public final K key;
/*     */     public V value;
/*     */     
/*     */     public Entry(K key, V value) {
/*  28 */       this.key = key; this.value = value;
/*     */     }
/*     */     
/*     */     public String toString() {
/*  32 */       return this.key.toString() + ":" + this.value.toString();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  42 */   protected int n = 0;
/*     */   
/*  44 */   protected int threshold = 12;
/*     */   
/*  46 */   protected int currentPrime = 1;
/*  47 */   protected int initialBucketCapacity = 8;
/*     */   
/*     */   public FlexibleHashMap() {
/*  50 */     this(null, 16, 8);
/*     */   }
/*     */   
/*     */   public FlexibleHashMap(AbstractEqualityComparator<? super K> comparator) {
/*  54 */     this(comparator, 16, 8);
/*     */   }
/*     */   
/*     */   public FlexibleHashMap(AbstractEqualityComparator<? super K> comparator, int initialCapacity, int initialBucketCapacity) {
/*  58 */     if (comparator == null) {
/*  59 */       comparator = ObjectEqualityComparator.INSTANCE;
/*     */     }
/*     */     
/*  62 */     this.comparator = comparator;
/*  63 */     this.buckets = createEntryListArray(initialBucketCapacity);
/*  64 */     this.initialBucketCapacity = initialBucketCapacity;
/*     */   }
/*     */ 
/*     */   
/*     */   private static <K, V> LinkedList<Entry<K, V>>[] createEntryListArray(int length) {
/*  69 */     return (LinkedList<Entry<K, V>>[])new LinkedList[length];
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getBucket(K key) {
/*  74 */     int hash = this.comparator.hashCode(key);
/*  75 */     int b = hash & this.buckets.length - 1;
/*  76 */     return b;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public V get(Object key) {
/*  82 */     K typedKey = (K)key;
/*  83 */     if (key == null) return null; 
/*  84 */     int b = getBucket(typedKey);
/*  85 */     LinkedList<Entry<K, V>> bucket = this.buckets[b];
/*  86 */     if (bucket == null) return null; 
/*  87 */     for (Entry<K, V> e : bucket) {
/*  88 */       if (this.comparator.equals(e.key, typedKey)) {
/*  89 */         return e.value;
/*     */       }
/*     */     } 
/*  92 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public V put(K key, V value) {
/*  97 */     if (key == null) return null; 
/*  98 */     if (this.n > this.threshold) expand(); 
/*  99 */     int b = getBucket(key);
/* 100 */     LinkedList<Entry<K, V>> bucket = this.buckets[b];
/* 101 */     if (bucket == null) {
/* 102 */       bucket = this.buckets[b] = new LinkedList<>();
/*     */     }
/* 104 */     for (Entry<K, V> e : bucket) {
/* 105 */       if (this.comparator.equals(e.key, key)) {
/* 106 */         V prev = e.value;
/* 107 */         e.value = value;
/* 108 */         this.n++;
/* 109 */         return prev;
/*     */       } 
/*     */     } 
/*     */     
/* 113 */     bucket.add(new Entry<>(key, value));
/* 114 */     this.n++;
/* 115 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public V remove(Object key) {
/* 120 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */   
/*     */   public void putAll(Map<? extends K, ? extends V> m) {
/* 125 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<K> keySet() {
/* 130 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<V> values() {
/* 135 */     List<V> a = new ArrayList<>(size());
/* 136 */     for (LinkedList<Entry<K, V>> bucket : this.buckets) {
/* 137 */       if (bucket != null)
/* 138 */         for (Entry<K, V> e : bucket) {
/* 139 */           a.add(e.value);
/*     */         } 
/*     */     } 
/* 142 */     return a;
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<Map.Entry<K, V>> entrySet() {
/* 147 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsKey(Object key) {
/* 152 */     return (get(key) != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsValue(Object value) {
/* 157 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 162 */     int hash = MurmurHash.initialize();
/* 163 */     for (LinkedList<Entry<K, V>> bucket : this.buckets) {
/* 164 */       if (bucket != null) {
/* 165 */         for (Entry<K, V> e : bucket) {
/* 166 */           if (e == null)
/* 167 */             break;  hash = MurmurHash.update(hash, this.comparator.hashCode(e.key));
/*     */         } 
/*     */       }
/*     */     } 
/* 171 */     hash = MurmurHash.finish(hash, size());
/* 172 */     return hash;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 177 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   protected void expand() {
/* 181 */     LinkedList<Entry<K, V>>[] old = this.buckets;
/* 182 */     this.currentPrime += 4;
/* 183 */     int newCapacity = this.buckets.length * 2;
/* 184 */     LinkedList[] arrayOfLinkedList = (LinkedList[])createEntryListArray(newCapacity);
/* 185 */     this.buckets = (LinkedList<Entry<K, V>>[])arrayOfLinkedList;
/* 186 */     this.threshold = (int)(newCapacity * 0.75D);
/*     */ 
/*     */     
/* 189 */     int oldSize = size();
/* 190 */     for (LinkedList<Entry<K, V>> bucket : old) {
/* 191 */       if (bucket != null)
/* 192 */         for (Entry<K, V> e : bucket) {
/* 193 */           if (e == null)
/* 194 */             break;  put(e.key, e.value);
/*     */         }  
/*     */     } 
/* 197 */     this.n = oldSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 202 */     return this.n;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 207 */     return (this.n == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 212 */     this.buckets = createEntryListArray(16);
/* 213 */     this.n = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 218 */     if (size() == 0) return "{}";
/*     */     
/* 220 */     StringBuilder buf = new StringBuilder();
/* 221 */     buf.append('{');
/* 222 */     boolean first = true;
/* 223 */     for (LinkedList<Entry<K, V>> bucket : this.buckets) {
/* 224 */       if (bucket != null)
/* 225 */         for (Entry<K, V> e : bucket) {
/* 226 */           if (e == null)
/* 227 */             break;  if (first) { first = false; }
/* 228 */           else { buf.append(", "); }
/* 229 */            buf.append(e.toString());
/*     */         }  
/*     */     } 
/* 232 */     buf.append('}');
/* 233 */     return buf.toString();
/*     */   }
/*     */   
/*     */   public String toTableString() {
/* 237 */     StringBuilder buf = new StringBuilder();
/* 238 */     for (LinkedList<Entry<K, V>> bucket : this.buckets) {
/* 239 */       if (bucket == null) {
/* 240 */         buf.append("null\n");
/*     */       } else {
/*     */         
/* 243 */         buf.append('[');
/* 244 */         boolean first = true;
/* 245 */         for (Entry<K, V> e : bucket) {
/* 246 */           if (first) { first = false; }
/* 247 */           else { buf.append(" "); }
/* 248 */            if (e == null) { buf.append("_"); continue; }
/* 249 */            buf.append(e.toString());
/*     */         } 
/* 251 */         buf.append("]\n");
/*     */       } 
/* 253 */     }  return buf.toString();
/*     */   }
/*     */   
/*     */   public static void main(String[] args) {
/* 257 */     FlexibleHashMap<String, Integer> map = new FlexibleHashMap<>();
/* 258 */     map.put("hi", Integer.valueOf(1));
/* 259 */     map.put("mom", Integer.valueOf(2));
/* 260 */     map.put("foo", Integer.valueOf(3));
/* 261 */     map.put("ach", Integer.valueOf(4));
/* 262 */     map.put("cbba", Integer.valueOf(5));
/* 263 */     map.put("d", Integer.valueOf(6));
/* 264 */     map.put("edf", Integer.valueOf(7));
/* 265 */     map.put("mom", Integer.valueOf(8));
/* 266 */     map.put("hi", Integer.valueOf(9));
/* 267 */     System.out.println(map);
/* 268 */     System.out.println(map.toTableString());
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\misc\FlexibleHashMap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */