/*     */ package com.github.quickhull3d;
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
/*     */ class VertexList
/*     */ {
/*     */   private Vertex head;
/*     */   private Vertex tail;
/*     */   
/*     */   public void clear() {
/*  38 */     this.head = this.tail = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void add(Vertex vtx) {
/*  45 */     if (this.head == null) {
/*  46 */       this.head = vtx;
/*     */     } else {
/*  48 */       this.tail.next = vtx;
/*     */     } 
/*  50 */     vtx.prev = this.tail;
/*  51 */     vtx.next = null;
/*  52 */     this.tail = vtx;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addAll(Vertex vtx) {
/*  59 */     if (this.head == null) {
/*  60 */       this.head = vtx;
/*     */     } else {
/*  62 */       this.tail.next = vtx;
/*     */     } 
/*  64 */     vtx.prev = this.tail;
/*  65 */     while (vtx.next != null) {
/*  66 */       vtx = vtx.next;
/*     */     }
/*  68 */     this.tail = vtx;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete(Vertex vtx) {
/*  75 */     if (vtx.prev == null) {
/*  76 */       this.head = vtx.next;
/*     */     } else {
/*  78 */       vtx.prev.next = vtx.next;
/*     */     } 
/*  80 */     if (vtx.next == null) {
/*  81 */       this.tail = vtx.prev;
/*     */     } else {
/*  83 */       vtx.next.prev = vtx.prev;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete(Vertex vtx1, Vertex vtx2) {
/*  91 */     if (vtx1.prev == null) {
/*  92 */       this.head = vtx2.next;
/*     */     } else {
/*  94 */       vtx1.prev.next = vtx2.next;
/*     */     } 
/*  96 */     if (vtx2.next == null) {
/*  97 */       this.tail = vtx1.prev;
/*     */     } else {
/*  99 */       vtx2.next.prev = vtx1.prev;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void insertBefore(Vertex vtx, Vertex next) {
/* 107 */     vtx.prev = next.prev;
/* 108 */     if (next.prev == null) {
/* 109 */       this.head = vtx;
/*     */     } else {
/* 111 */       next.prev.next = vtx;
/*     */     } 
/* 113 */     vtx.next = next;
/* 114 */     next.prev = vtx;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vertex first() {
/* 121 */     return this.head;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 128 */     return (this.head == null);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\quickhull3d\VertexList.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */