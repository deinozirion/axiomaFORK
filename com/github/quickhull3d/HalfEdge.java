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
/*     */ class HalfEdge
/*     */ {
/*     */   protected Vertex vertex;
/*     */   protected Face face;
/*     */   protected HalfEdge next;
/*     */   protected HalfEdge prev;
/*     */   protected HalfEdge opposite;
/*     */   
/*     */   public HalfEdge(Vertex v, Face f) {
/*  68 */     this.vertex = v;
/*  69 */     this.face = f;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HalfEdge() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNext(HalfEdge edge) {
/*  83 */     this.next = edge;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HalfEdge getNext() {
/*  93 */     return this.next;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPrev(HalfEdge edge) {
/* 104 */     this.prev = edge;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HalfEdge getPrev() {
/* 114 */     return this.prev;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Face getFace() {
/* 123 */     return this.face;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HalfEdge getOpposite() {
/* 132 */     return this.opposite;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOpposite(HalfEdge edge) {
/* 142 */     this.opposite = edge;
/* 143 */     edge.opposite = this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vertex head() {
/* 152 */     return this.vertex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vertex tail() {
/* 161 */     return (this.prev != null) ? this.prev.vertex : null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Face oppositeFace() {
/* 170 */     return (this.opposite != null) ? this.opposite.face : null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVertexString() {
/* 180 */     if (tail() != null) {
/* 181 */       return "" + (tail()).index + "-" + (head()).index;
/*     */     }
/* 183 */     return "?-" + (head()).index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double length() {
/* 193 */     if (tail() != null) {
/* 194 */       return (head()).pnt.distance((tail()).pnt);
/*     */     }
/* 196 */     return -1.0D;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double lengthSquared() {
/* 206 */     if (tail() != null) {
/* 207 */       return (head()).pnt.distanceSquared((tail()).pnt);
/*     */     }
/* 209 */     return -1.0D;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\quickhull3d\HalfEdge.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */