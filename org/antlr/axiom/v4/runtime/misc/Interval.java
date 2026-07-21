/*     */ package org.antlr.axiom.v4.runtime.misc;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Interval
/*     */ {
/*     */   public static final int INTERVAL_POOL_MAX_VALUE = 1000;
/*  12 */   public static final Interval INVALID = new Interval(-1, -2);
/*     */   
/*  14 */   static Interval[] cache = new Interval[1001];
/*     */   
/*     */   public int a;
/*     */   
/*     */   public int b;
/*  19 */   public static int creates = 0;
/*  20 */   public static int misses = 0;
/*  21 */   public static int hits = 0;
/*  22 */   public static int outOfRange = 0;
/*     */   public Interval(int a, int b) {
/*  24 */     this.a = a; this.b = b;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Interval of(int a, int b) {
/*  34 */     if (a != b || a < 0 || a > 1000) {
/*  35 */       return new Interval(a, b);
/*     */     }
/*  37 */     if (cache[a] == null) {
/*  38 */       cache[a] = new Interval(a, a);
/*     */     }
/*  40 */     return cache[a];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int length() {
/*  47 */     if (this.b < this.a) return 0; 
/*  48 */     return this.b - this.a + 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/*  53 */     if (o == null || !(o instanceof Interval)) {
/*  54 */       return false;
/*     */     }
/*  56 */     Interval other = (Interval)o;
/*  57 */     return (this.a == other.a && this.b == other.b);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  62 */     int hash = 23;
/*  63 */     hash = hash * 31 + this.a;
/*  64 */     hash = hash * 31 + this.b;
/*  65 */     return hash;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean startsBeforeDisjoint(Interval other) {
/*  70 */     return (this.a < other.a && this.b < other.a);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean startsBeforeNonDisjoint(Interval other) {
/*  75 */     return (this.a <= other.a && this.b >= other.a);
/*     */   }
/*     */   
/*     */   public boolean startsAfter(Interval other) {
/*  79 */     return (this.a > other.a);
/*     */   }
/*     */   
/*     */   public boolean startsAfterDisjoint(Interval other) {
/*  83 */     return (this.a > other.b);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean startsAfterNonDisjoint(Interval other) {
/*  88 */     return (this.a > other.a && this.a <= other.b);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean disjoint(Interval other) {
/*  93 */     return (startsBeforeDisjoint(other) || startsAfterDisjoint(other));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean adjacent(Interval other) {
/*  98 */     return (this.a == other.b + 1 || this.b == other.a - 1);
/*     */   }
/*     */   
/*     */   public boolean properlyContains(Interval other) {
/* 102 */     return (other.a >= this.a && other.b <= this.b);
/*     */   }
/*     */ 
/*     */   
/*     */   public Interval union(Interval other) {
/* 107 */     return of(Math.min(this.a, other.a), Math.max(this.b, other.b));
/*     */   }
/*     */ 
/*     */   
/*     */   public Interval intersection(Interval other) {
/* 112 */     return of(Math.max(this.a, other.a), Math.min(this.b, other.b));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Interval differenceNotProperlyContained(Interval other) {
/* 121 */     Interval diff = null;
/*     */     
/* 123 */     if (other.startsBeforeNonDisjoint(this)) {
/* 124 */       diff = of(Math.max(this.a, other.b + 1), this.b);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 129 */     else if (other.startsAfterNonDisjoint(this)) {
/* 130 */       diff = of(this.a, other.a - 1);
/*     */     } 
/* 132 */     return diff;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 137 */     return this.a + ".." + this.b;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\misc\Interval.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */