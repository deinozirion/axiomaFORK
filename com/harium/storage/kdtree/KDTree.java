/*     */ package com.harium.storage.kdtree;
/*     */ 
/*     */ import com.harium.storage.kdtree.exception.KeyMissingException;
/*     */ import com.harium.storage.kdtree.exception.KeySizeException;
/*     */ import java.io.Serializable;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Stack;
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
/*     */ public class KDTree<T>
/*     */   implements Serializable
/*     */ {
/*     */   final long m_timeout;
/*     */   private final int m_K;
/*     */   private KDNode<T> m_root;
/*     */   private int m_count;
/*     */   
/*     */   public KDTree(int k) {
/*  83 */     this(k, 0L);
/*     */   }
/*     */   
/*     */   public KDTree(int k, long timeout) {
/*  87 */     this.m_timeout = timeout;
/*  88 */     this.m_K = k;
/*  89 */     this.m_root = null;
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
/*     */   public void insert(double[] key, T value) {
/* 110 */     edit(key, new Editor.Inserter<>(value));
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
/*     */   public void edit(double[] key, Editor<T> editor) {
/* 124 */     if (key.length != this.m_K) {
/* 125 */       throw new KeySizeException();
/*     */     }
/*     */     
/* 128 */     synchronized (this) {
/*     */       
/* 130 */       if (null == this.m_root) {
/* 131 */         this.m_root = KDNode.create(new HPoint(key), editor);
/* 132 */         this.m_count = this.m_root.deleted ? 0 : 1;
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 137 */     this.m_count += KDNode.<T>edit(new HPoint(key), editor, this.m_root, 0, this.m_K);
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
/*     */   public T search(double[] key) {
/* 150 */     if (key.length != this.m_K) {
/* 151 */       throw new KeySizeException();
/*     */     }
/*     */     
/* 154 */     KDNode<T> kd = KDNode.srch(new HPoint(key), this.m_root, this.m_K);
/*     */     
/* 156 */     return (kd == null) ? null : kd.v;
/*     */   }
/*     */ 
/*     */   
/*     */   public void delete(double[] key) {
/* 161 */     delete(key, false);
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
/*     */   public void delete(double[] key, boolean optional) {
/* 176 */     if (key.length != this.m_K) {
/* 177 */       throw new KeySizeException();
/*     */     }
/* 179 */     KDNode<T> t = KDNode.srch(new HPoint(key), this.m_root, this.m_K);
/* 180 */     if (t == null) {
/* 181 */       if (!optional) {
/* 182 */         throw new KeyMissingException();
/*     */       }
/*     */     }
/* 185 */     else if (KDNode.del(t)) {
/* 186 */       this.m_count--;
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
/*     */   public T nearest(double[] key) {
/* 201 */     List<T> nbrs = nearest(key, 1, null);
/* 202 */     return nbrs.get(0);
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
/*     */   public List<T> nearest(double[] key, int n) {
/* 215 */     return nearest(key, n, null);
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
/*     */   public List<T> nearestEuclidean(double[] key, double dist) {
/* 228 */     return nearestDistance(key, dist, new EuclideanDistance());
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
/*     */   public List<T> nearestHamming(double[] key, double dist) {
/* 242 */     return nearestDistance(key, dist, new HammingDistance());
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
/*     */   public List<T> nearest(double[] key, int n, Checker<T> checker) {
/* 260 */     if (n <= 0) {
/* 261 */       return new LinkedList<>();
/*     */     }
/*     */     
/* 264 */     NearestNeighborList<KDNode<T>> nnl = getnbrs(key, n, checker);
/*     */     
/* 266 */     n = nnl.getSize();
/* 267 */     Stack<T> nbrs = new Stack<>();
/*     */     
/* 269 */     for (int i = 0; i < n; i++) {
/* 270 */       KDNode<T> kd = nnl.removeHighest();
/* 271 */       nbrs.push(kd.v);
/*     */     } 
/*     */     
/* 274 */     return nbrs;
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
/*     */   public List<T> range(double[] lowk, double[] uppk) {
/* 288 */     if (lowk.length != uppk.length)
/* 289 */       throw new KeySizeException(); 
/* 290 */     if (lowk.length != this.m_K) {
/* 291 */       throw new KeySizeException();
/*     */     }
/* 293 */     List<KDNode<T>> found = new LinkedList<>();
/* 294 */     KDNode.rsearch(new HPoint(lowk), new HPoint(uppk), this.m_root, 0, this.m_K, found);
/*     */     
/* 296 */     List<T> o = new LinkedList<>();
/* 297 */     for (KDNode<T> node : found) {
/* 298 */       o.add(node.v);
/*     */     }
/* 300 */     return o;
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 305 */     return this.m_count;
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/* 309 */     return (size() == 0);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 313 */     return this.m_root.toString(0);
/*     */   }
/*     */   
/*     */   private NearestNeighborList<KDNode<T>> getnbrs(double[] key) {
/* 317 */     return getnbrs(key, this.m_count, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private NearestNeighborList<KDNode<T>> getnbrs(double[] key, int n, Checker<T> checker) {
/* 323 */     if (key.length != this.m_K) {
/* 324 */       throw new KeySizeException();
/*     */     }
/*     */     
/* 327 */     NearestNeighborList<KDNode<T>> nnl = new NearestNeighborList<>(n);
/*     */ 
/*     */     
/* 330 */     HRect hr = HRect.infiniteHRect(key.length);
/* 331 */     double max_dist_sqd = Double.MAX_VALUE;
/* 332 */     HPoint keyp = new HPoint(key);
/*     */     
/* 334 */     if (this.m_count > 0) {
/* 335 */       long timeout = (this.m_timeout > 0L) ? (System.currentTimeMillis() + this.m_timeout) : 0L;
/* 336 */       KDNode.nnbr(this.m_root, keyp, hr, max_dist_sqd, 0, this.m_K, nnl, checker, timeout);
/*     */     } 
/*     */     
/* 339 */     return nnl;
/*     */   }
/*     */ 
/*     */   
/*     */   private List<T> nearestDistance(double[] key, double dist, DistanceMetric metric) {
/* 344 */     NearestNeighborList<KDNode<T>> nnl = getnbrs(key);
/* 345 */     int n = nnl.getSize();
/* 346 */     Stack<T> nbrs = new Stack<>();
/*     */     
/* 348 */     for (int i = 0; i < n; i++) {
/* 349 */       KDNode<T> kd = nnl.removeHighest();
/*     */       
/* 351 */       HPoint p = kd.k;
/* 352 */       if (metric.distance(p.coord, key) < dist) {
/* 353 */         nbrs.push(kd.v);
/*     */       }
/*     */     } 
/*     */     
/* 357 */     return nbrs;
/*     */   }
/*     */   
/*     */   public void clear() {
/* 361 */     this.m_root = null;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\harium\storage\kdtree\KDTree.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */