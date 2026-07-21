/*     */ package com.harium.storage.kdtree;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.List;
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
/*     */ class KDNode<T>
/*     */   implements Serializable
/*     */ {
/*     */   protected HPoint k;
/*     */   T v;
/*     */   protected KDNode<T> left;
/*     */   protected KDNode<T> right;
/*     */   protected boolean deleted;
/*     */   
/*     */   protected static <T> int edit(HPoint key, Editor<T> editor, KDNode<T> t, int lev, int K) {
/*  39 */     KDNode<T> next_node = null;
/*  40 */     int next_lev = (lev + 1) % K;
/*  41 */     synchronized (t) {
/*  42 */       if (key.equals(t.k)) {
/*  43 */         boolean was_deleted = t.deleted;
/*  44 */         t.v = editor.edit(t.deleted ? null : t.v);
/*  45 */         t.deleted = (t.v == null);
/*     */         
/*  47 */         if (t.deleted == was_deleted)
/*     */         {
/*  49 */           return 0; } 
/*  50 */         if (was_deleted)
/*     */         {
/*  52 */           return 1;
/*     */         }
/*     */         
/*  55 */         return -1;
/*  56 */       }  if (key.coord[lev] > t.k.coord[lev]) {
/*  57 */         next_node = t.right;
/*  58 */         if (next_node == null) {
/*  59 */           t.right = create(key, editor);
/*  60 */           return t.right.deleted ? 0 : 1;
/*     */         } 
/*     */       } else {
/*  63 */         next_node = t.left;
/*  64 */         if (next_node == null) {
/*  65 */           t.left = create(key, editor);
/*  66 */           return t.left.deleted ? 0 : 1;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  71 */     return edit(key, editor, next_node, next_lev, K);
/*     */   }
/*     */   
/*     */   protected static <T> KDNode<T> create(HPoint key, Editor<T> editor) {
/*  75 */     KDNode<T> t = new KDNode<>(key, editor.edit(null));
/*  76 */     if (t.v == null) {
/*  77 */       t.deleted = true;
/*     */     }
/*  79 */     return t;
/*     */   }
/*     */   
/*     */   protected static <T> boolean del(KDNode<T> t) {
/*  83 */     synchronized (t) {
/*  84 */       if (!t.deleted) {
/*  85 */         t.deleted = true;
/*  86 */         return true;
/*     */       } 
/*     */     } 
/*  89 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected static <T> KDNode<T> srch(HPoint key, KDNode<T> t, int K) {
/*  95 */     for (int lev = 0; t != null; lev = (lev + 1) % K) {
/*     */       
/*  97 */       if (!t.deleted && key.equals(t.k))
/*  98 */         return t; 
/*  99 */       if (key.coord[lev] > t.k.coord[lev]) {
/* 100 */         t = t.right;
/*     */       } else {
/* 102 */         t = t.left;
/*     */       } 
/*     */     } 
/*     */     
/* 106 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static <T> void rsearch(HPoint lowk, HPoint uppk, KDNode<T> t, int lev, int K, List<KDNode<T>> v) {
/* 113 */     if (t == null)
/* 114 */       return;  if (lowk.coord[lev] <= t.k.coord[lev]) {
/* 115 */       rsearch(lowk, uppk, t.left, (lev + 1) % K, K, v);
/*     */     }
/* 117 */     if (!t.deleted) {
/* 118 */       int j = 0;
/* 119 */       while (j < K && lowk.coord[j] <= t.k.coord[j] && uppk.coord[j] >= t.k.coord[j])
/*     */       {
/* 121 */         j++;
/*     */       }
/* 123 */       if (j == K) v.add(t); 
/*     */     } 
/* 125 */     if (uppk.coord[lev] > t.k.coord[lev]) {
/* 126 */       rsearch(lowk, uppk, t.right, (lev + 1) % K, K, v);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static <T> void nnbr(KDNode<T> kd, HPoint target, HRect hr, double max_dist_sqd, int lev, int K, NearestNeighborList<KDNode<T>> nnl, Checker<T> checker, long timeout) {
/*     */     KDNode<T> nearer_kd;
/*     */     HRect nearer_hr;
/*     */     KDNode<T> further_kd;
/*     */     HRect further_hr;
/*     */     double dist_sqd;
/* 140 */     if (kd == null) {
/*     */       return;
/*     */     }
/*     */     
/* 144 */     if (timeout > 0L && timeout < System.currentTimeMillis()) {
/*     */       return;
/*     */     }
/*     */     
/* 148 */     int s = lev % K;
/*     */ 
/*     */     
/* 151 */     HPoint pivot = kd.k;
/* 152 */     double pivot_to_target = HPoint.sqrdist(pivot, target);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 157 */     HRect left_hr = hr;
/* 158 */     HRect right_hr = (HRect)hr.clone();
/* 159 */     left_hr.max.coord[s] = pivot.coord[s];
/* 160 */     right_hr.min.coord[s] = pivot.coord[s];
/*     */ 
/*     */     
/* 163 */     boolean target_in_left = (target.coord[s] < pivot.coord[s]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 173 */     if (target_in_left) {
/* 174 */       nearer_kd = kd.left;
/* 175 */       nearer_hr = left_hr;
/* 176 */       further_kd = kd.right;
/* 177 */       further_hr = right_hr;
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 184 */       nearer_kd = kd.right;
/* 185 */       nearer_hr = right_hr;
/* 186 */       further_kd = kd.left;
/* 187 */       further_hr = left_hr;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 193 */     nnbr(nearer_kd, target, nearer_hr, max_dist_sqd, lev + 1, K, nnl, checker, timeout);
/*     */     
/* 195 */     KDNode<T> nearest = nnl.getHighest();
/*     */ 
/*     */     
/* 198 */     if (!nnl.isCapacityReached()) {
/* 199 */       dist_sqd = Double.MAX_VALUE;
/*     */     } else {
/* 201 */       dist_sqd = nnl.getMaxPriority();
/*     */     } 
/*     */ 
/*     */     
/* 205 */     max_dist_sqd = Math.min(max_dist_sqd, dist_sqd);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 210 */     HPoint closest = further_hr.closest(target);
/* 211 */     if (HPoint.sqrdist(closest, target) < max_dist_sqd) {
/*     */ 
/*     */       
/* 214 */       if (pivot_to_target < dist_sqd) {
/*     */ 
/*     */         
/* 217 */         nearest = kd;
/*     */ 
/*     */         
/* 220 */         dist_sqd = pivot_to_target;
/*     */ 
/*     */         
/* 223 */         if (!kd.deleted && (checker == null || checker.usable(kd.v))) {
/* 224 */           nnl.insert(kd, dist_sqd);
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 229 */         if (nnl.isCapacityReached()) {
/* 230 */           max_dist_sqd = nnl.getMaxPriority();
/*     */         } else {
/* 232 */           max_dist_sqd = Double.MAX_VALUE;
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 239 */       nnbr(further_kd, target, further_hr, max_dist_sqd, lev + 1, K, nnl, checker, timeout);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private KDNode(HPoint key, T val) {
/* 246 */     this.k = key;
/* 247 */     this.v = val;
/* 248 */     this.left = null;
/* 249 */     this.right = null;
/* 250 */     this.deleted = false;
/*     */   }
/*     */   
/*     */   protected String toString(int depth) {
/* 254 */     String s = this.k + "  " + this.v + (this.deleted ? "*" : "");
/* 255 */     if (this.left != null) {
/* 256 */       s = s + "\n" + pad(depth) + "L " + this.left.toString(depth + 1);
/*     */     }
/* 258 */     if (this.right != null) {
/* 259 */       s = s + "\n" + pad(depth) + "R " + this.right.toString(depth + 1);
/*     */     }
/* 261 */     return s;
/*     */   }
/*     */   
/*     */   private static String pad(int n) {
/* 265 */     String s = "";
/* 266 */     for (int i = 0; i < n; i++) {
/* 267 */       s = s + " ";
/*     */     }
/* 269 */     return s;
/*     */   }
/*     */   
/*     */   private static void hrcopy(HRect hr_src, HRect hr_dst) {
/* 273 */     hpcopy(hr_src.min, hr_dst.min);
/* 274 */     hpcopy(hr_src.max, hr_dst.max);
/*     */   }
/*     */   
/*     */   private static void hpcopy(HPoint hp_src, HPoint hp_dst) {
/* 278 */     for (int i = 0; i < hp_dst.coord.length; i++)
/* 279 */       hp_dst.coord[i] = hp_src.coord[i]; 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\harium\storage\kdtree\KDNode.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */