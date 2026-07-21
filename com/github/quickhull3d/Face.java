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
/*     */ class Face
/*     */ {
/*     */   protected static final int DELETED = 3;
/*     */   protected static final int NON_CONVEX = 2;
/*     */   protected static final int VISIBLE = 1;
/*     */   protected double area;
/*     */   protected HalfEdge he0;
/*     */   protected int index;
/*  48 */   protected int mark = 1;
/*     */   
/*     */   protected Face next;
/*     */   
/*     */   protected int numVerts;
/*     */   
/*     */   protected Vertex outside;
/*     */   
/*     */   protected double planeOffset;
/*     */   
/*     */   private Point3d centroid;
/*     */   
/*     */   private Vector3d normal;
/*     */   
/*     */   public Face() {
/*  63 */     this.normal = new Vector3d();
/*  64 */     this.centroid = new Point3d();
/*  65 */     this.mark = 1;
/*     */   }
/*     */   
/*     */   public static Face create(Vertex[] vtxArray, int[] indices) {
/*  69 */     Face face = new Face();
/*  70 */     HalfEdge hePrev = null;
/*  71 */     for (int i = 0; i < indices.length; i++) {
/*  72 */       HalfEdge he = new HalfEdge(vtxArray[indices[i]], face);
/*  73 */       if (hePrev != null) {
/*  74 */         he.setPrev(hePrev);
/*  75 */         hePrev.setNext(he);
/*     */       } else {
/*  77 */         face.he0 = he;
/*     */       } 
/*  79 */       hePrev = he;
/*     */     } 
/*  81 */     face.he0.setPrev(hePrev);
/*  82 */     hePrev.setNext(face.he0);
/*     */ 
/*     */     
/*  85 */     face.computeNormalAndCentroid();
/*  86 */     return face;
/*     */   }
/*     */   
/*     */   public static Face createTriangle(Vertex v0, Vertex v1, Vertex v2) {
/*  90 */     return createTriangle(v0, v1, v2, 0.0D);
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
/*     */   public static Face createTriangle(Vertex v0, Vertex v1, Vertex v2, double minArea) {
/* 104 */     Face face = new Face();
/* 105 */     HalfEdge he0 = new HalfEdge(v0, face);
/* 106 */     HalfEdge he1 = new HalfEdge(v1, face);
/* 107 */     HalfEdge he2 = new HalfEdge(v2, face);
/*     */     
/* 109 */     he0.prev = he2;
/* 110 */     he0.next = he1;
/* 111 */     he1.prev = he0;
/* 112 */     he1.next = he2;
/* 113 */     he2.prev = he1;
/* 114 */     he2.next = he0;
/*     */     
/* 116 */     face.he0 = he0;
/*     */ 
/*     */     
/* 119 */     face.computeNormalAndCentroid(minArea);
/* 120 */     return face;
/*     */   }
/*     */   
/*     */   public void computeCentroid(Point3d centroid) {
/* 124 */     centroid.setZero();
/* 125 */     HalfEdge he = this.he0;
/*     */     while (true) {
/* 127 */       centroid.add((he.head()).pnt);
/* 128 */       he = he.next;
/* 129 */       if (he == this.he0) {
/* 130 */         centroid.scale(1.0D / this.numVerts);
/*     */         return;
/*     */       } 
/*     */     }  } public void computeNormal(Vector3d normal) {
/* 134 */     HalfEdge he1 = this.he0.next;
/* 135 */     HalfEdge he2 = he1.next;
/*     */     
/* 137 */     Point3d p0 = (this.he0.head()).pnt;
/* 138 */     Point3d p2 = (he1.head()).pnt;
/*     */     
/* 140 */     double d2x = p2.x - p0.x;
/* 141 */     double d2y = p2.y - p0.y;
/* 142 */     double d2z = p2.z - p0.z;
/*     */     
/* 144 */     normal.setZero();
/*     */     
/* 146 */     this.numVerts = 2;
/*     */     
/* 148 */     while (he2 != this.he0) {
/* 149 */       double d1x = d2x;
/* 150 */       double d1y = d2y;
/* 151 */       double d1z = d2z;
/*     */       
/* 153 */       p2 = (he2.head()).pnt;
/* 154 */       d2x = p2.x - p0.x;
/* 155 */       d2y = p2.y - p0.y;
/* 156 */       d2z = p2.z - p0.z;
/*     */       
/* 158 */       normal.x += d1y * d2z - d1z * d2y;
/* 159 */       normal.y += d1z * d2x - d1x * d2z;
/* 160 */       normal.z += d1x * d2y - d1y * d2x;
/*     */       
/* 162 */       he1 = he2;
/* 163 */       he2 = he2.next;
/* 164 */       this.numVerts++;
/*     */     } 
/* 166 */     this.area = normal.norm();
/* 167 */     normal.scale(1.0D / this.area);
/*     */   }
/*     */   
/*     */   public void computeNormal(Vector3d normal, double minArea) {
/* 171 */     computeNormal(normal);
/*     */     
/* 173 */     if (this.area < minArea) {
/*     */ 
/*     */ 
/*     */       
/* 177 */       HalfEdge hedgeMax = null;
/* 178 */       double lenSqrMax = 0.0D;
/* 179 */       HalfEdge hedge = this.he0;
/*     */       do {
/* 181 */         double lenSqr = hedge.lengthSquared();
/* 182 */         if (lenSqr > lenSqrMax) {
/* 183 */           hedgeMax = hedge;
/* 184 */           lenSqrMax = lenSqr;
/*     */         } 
/* 186 */         hedge = hedge.next;
/* 187 */       } while (hedge != this.he0);
/*     */       
/* 189 */       Point3d p2 = (hedgeMax.head()).pnt;
/* 190 */       Point3d p1 = (hedgeMax.tail()).pnt;
/* 191 */       double lenMax = Math.sqrt(lenSqrMax);
/* 192 */       double ux = (p2.x - p1.x) / lenMax;
/* 193 */       double uy = (p2.y - p1.y) / lenMax;
/* 194 */       double uz = (p2.z - p1.z) / lenMax;
/* 195 */       double dot = normal.x * ux + normal.y * uy + normal.z * uz;
/* 196 */       normal.x -= dot * ux;
/* 197 */       normal.y -= dot * uy;
/* 198 */       normal.z -= dot * uz;
/*     */       
/* 200 */       normal.normalize();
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
/*     */   public double distanceToPlane(Point3d p) {
/* 212 */     return this.normal.x * p.x + this.normal.y * p.y + this.normal.z * p.z - this.planeOffset;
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
/*     */   public HalfEdge findEdge(Vertex vt, Vertex vh) {
/* 226 */     HalfEdge he = this.he0;
/*     */     while (true) {
/* 228 */       if (he.head() == vh && he.tail() == vt) {
/* 229 */         return he;
/*     */       }
/* 231 */       he = he.next;
/* 232 */       if (he == this.he0)
/* 233 */         return null; 
/*     */     } 
/*     */   }
/*     */   public Point3d getCentroid() {
/* 237 */     return this.centroid;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HalfEdge getEdge(int i) {
/* 248 */     HalfEdge he = this.he0;
/* 249 */     while (i > 0) {
/* 250 */       he = he.next;
/* 251 */       i--;
/*     */     } 
/* 253 */     while (i < 0) {
/* 254 */       he = he.prev;
/* 255 */       i++;
/*     */     } 
/* 257 */     return he;
/*     */   }
/*     */   
/*     */   public HalfEdge getFirstEdge() {
/* 261 */     return this.he0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3d getNormal() {
/* 270 */     return this.normal;
/*     */   }
/*     */   
/*     */   public void getVertexIndices(int[] idxs) {
/* 274 */     HalfEdge he = this.he0;
/* 275 */     int i = 0;
/*     */     do {
/* 277 */       idxs[i++] = (he.head()).index;
/* 278 */       he = he.next;
/* 279 */     } while (he != this.he0);
/*     */   }
/*     */   
/*     */   public String getVertexString() {
/* 283 */     String s = null;
/* 284 */     HalfEdge he = this.he0;
/*     */     while (true) {
/* 286 */       if (s == null) {
/* 287 */         s = "" + (he.head()).index;
/*     */       } else {
/* 289 */         s = s + " " + (he.head()).index;
/*     */       } 
/* 291 */       he = he.next;
/* 292 */       if (he == this.he0)
/* 293 */         return s; 
/*     */     } 
/*     */   }
/*     */   public int mergeAdjacentFace(HalfEdge hedgeAdj, Face[] discarded) {
/* 297 */     Face oppFace = hedgeAdj.oppositeFace();
/* 298 */     int numDiscarded = 0;
/*     */     
/* 300 */     discarded[numDiscarded++] = oppFace;
/* 301 */     oppFace.mark = 3;
/*     */     
/* 303 */     HalfEdge hedgeOpp = hedgeAdj.getOpposite();
/*     */     
/* 305 */     HalfEdge hedgeAdjPrev = hedgeAdj.prev;
/* 306 */     HalfEdge hedgeAdjNext = hedgeAdj.next;
/* 307 */     HalfEdge hedgeOppPrev = hedgeOpp.prev;
/* 308 */     HalfEdge hedgeOppNext = hedgeOpp.next;
/*     */     
/* 310 */     while (hedgeAdjPrev.oppositeFace() == oppFace) {
/* 311 */       hedgeAdjPrev = hedgeAdjPrev.prev;
/* 312 */       hedgeOppNext = hedgeOppNext.next;
/*     */     } 
/*     */     
/* 315 */     while (hedgeAdjNext.oppositeFace() == oppFace) {
/* 316 */       hedgeOppPrev = hedgeOppPrev.prev;
/* 317 */       hedgeAdjNext = hedgeAdjNext.next;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 322 */     for (HalfEdge hedge = hedgeOppNext; hedge != hedgeOppPrev.next; hedge = hedge.next) {
/* 323 */       hedge.face = this;
/*     */     }
/*     */     
/* 326 */     if (hedgeAdj == this.he0) {
/* 327 */       this.he0 = hedgeAdjNext;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 333 */     Face discardedFace = connectHalfEdges(hedgeOppPrev, hedgeAdjNext);
/* 334 */     if (discardedFace != null) {
/* 335 */       discarded[numDiscarded++] = discardedFace;
/*     */     }
/*     */ 
/*     */     
/* 339 */     discardedFace = connectHalfEdges(hedgeAdjPrev, hedgeOppNext);
/* 340 */     if (discardedFace != null) {
/* 341 */       discarded[numDiscarded++] = discardedFace;
/*     */     }
/*     */     
/* 344 */     computeNormalAndCentroid();
/* 345 */     checkConsistency();
/*     */     
/* 347 */     return numDiscarded;
/*     */   }
/*     */   
/*     */   public int numVertices() {
/* 351 */     return this.numVerts;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void triangulate(FaceList newFaces, double minArea) {
/* 357 */     if (numVertices() < 4) {
/*     */       return;
/*     */     }
/*     */     
/* 361 */     Vertex v0 = this.he0.head();
/* 362 */     Face prevFace = null;
/*     */     
/* 364 */     HalfEdge hedge = this.he0.next;
/* 365 */     HalfEdge oppPrev = hedge.opposite;
/* 366 */     Face face0 = null;
/*     */     
/* 368 */     for (hedge = hedge.next; hedge != this.he0.prev; hedge = hedge.next) {
/* 369 */       Face face1 = createTriangle(v0, hedge.prev.head(), hedge.head(), minArea);
/* 370 */       face1.he0.next.setOpposite(oppPrev);
/* 371 */       face1.he0.prev.setOpposite(hedge.opposite);
/* 372 */       oppPrev = face1.he0;
/* 373 */       newFaces.add(face1);
/* 374 */       if (face0 == null) {
/* 375 */         face0 = face1;
/*     */       }
/*     */     } 
/* 378 */     hedge = new HalfEdge(this.he0.prev.prev.head(), this);
/* 379 */     hedge.setOpposite(oppPrev);
/*     */     
/* 381 */     hedge.prev = this.he0;
/* 382 */     hedge.prev.next = hedge;
/*     */     
/* 384 */     hedge.next = this.he0.prev;
/* 385 */     hedge.next.prev = hedge;
/*     */     
/* 387 */     computeNormalAndCentroid(minArea);
/* 388 */     checkConsistency();
/*     */     
/* 390 */     for (Face face = face0; face != null; face = face.next) {
/* 391 */       face.checkConsistency();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private double areaSquared(HalfEdge hedge0, HalfEdge hedge1) {
/* 401 */     Point3d p0 = (hedge0.tail()).pnt;
/* 402 */     Point3d p1 = (hedge0.head()).pnt;
/* 403 */     Point3d p2 = (hedge1.head()).pnt;
/*     */     
/* 405 */     double dx1 = p1.x - p0.x;
/* 406 */     double dy1 = p1.y - p0.y;
/* 407 */     double dz1 = p1.z - p0.z;
/*     */     
/* 409 */     double dx2 = p2.x - p0.x;
/* 410 */     double dy2 = p2.y - p0.y;
/* 411 */     double dz2 = p2.z - p0.z;
/*     */     
/* 413 */     double x = dy1 * dz2 - dz1 * dy2;
/* 414 */     double y = dz1 * dx2 - dx1 * dz2;
/* 415 */     double z = dx1 * dy2 - dy1 * dx2;
/*     */     
/* 417 */     return x * x + y * y + z * z;
/*     */   }
/*     */   
/*     */   private void computeNormalAndCentroid() {
/* 421 */     computeNormal(this.normal);
/* 422 */     computeCentroid(this.centroid);
/* 423 */     this.planeOffset = this.normal.dot(this.centroid);
/* 424 */     int numv = 0;
/* 425 */     HalfEdge he = this.he0;
/*     */     while (true) {
/* 427 */       numv++;
/* 428 */       he = he.next;
/* 429 */       if (he == this.he0) {
/* 430 */         if (numv != this.numVerts)
/* 431 */           throw new InternalErrorException("face " + getVertexString() + " numVerts=" + this.numVerts + " should be " + numv); 
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   } private void computeNormalAndCentroid(double minArea) {
/* 436 */     computeNormal(this.normal, minArea);
/* 437 */     computeCentroid(this.centroid);
/* 438 */     this.planeOffset = this.normal.dot(this.centroid);
/*     */   }
/*     */   
/*     */   private Face connectHalfEdges(HalfEdge hedgePrev, HalfEdge hedge) {
/* 442 */     Face discardedFace = null;
/*     */     
/* 444 */     if (hedgePrev.oppositeFace() == hedge.oppositeFace()) {
/*     */       HalfEdge hedgeOpp;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 450 */       Face oppFace = hedge.oppositeFace();
/*     */ 
/*     */       
/* 453 */       if (hedgePrev == this.he0) {
/* 454 */         this.he0 = hedge;
/*     */       }
/* 456 */       if (oppFace.numVertices() == 3) {
/*     */         
/* 458 */         hedgeOpp = (hedge.getOpposite()).prev.getOpposite();
/*     */         
/* 460 */         oppFace.mark = 3;
/* 461 */         discardedFace = oppFace;
/*     */       } else {
/* 463 */         hedgeOpp = (hedge.getOpposite()).next;
/*     */         
/* 465 */         if (oppFace.he0 == hedgeOpp.prev) {
/* 466 */           oppFace.he0 = hedgeOpp;
/*     */         }
/* 468 */         hedgeOpp.prev = hedgeOpp.prev.prev;
/* 469 */         hedgeOpp.prev.next = hedgeOpp;
/*     */       } 
/* 471 */       hedge.prev = hedgePrev.prev;
/* 472 */       hedge.prev.next = hedge;
/*     */       
/* 474 */       hedge.opposite = hedgeOpp;
/* 475 */       hedgeOpp.opposite = hedge;
/*     */ 
/*     */       
/* 478 */       oppFace.computeNormalAndCentroid();
/*     */     } else {
/* 480 */       hedgePrev.next = hedge;
/* 481 */       hedge.prev = hedgePrev;
/*     */     } 
/* 483 */     return discardedFace;
/*     */   }
/*     */ 
/*     */   
/*     */   void checkConsistency() {
/* 488 */     HalfEdge hedge = this.he0;
/* 489 */     double maxd = 0.0D;
/* 490 */     int numv = 0;
/*     */     
/* 492 */     if (this.numVerts < 3) {
/* 493 */       throw new InternalErrorException("degenerate face: " + getVertexString());
/*     */     }
/*     */     do {
/* 496 */       HalfEdge hedgeOpp = hedge.getOpposite();
/* 497 */       if (hedgeOpp == null)
/* 498 */         throw new InternalErrorException("face " + getVertexString() + ": " + "unreflected half edge " + hedge.getVertexString()); 
/* 499 */       if (hedgeOpp.getOpposite() != hedge) {
/* 500 */         throw new InternalErrorException("face " + getVertexString() + ": " + "opposite half edge " + hedgeOpp.getVertexString() + " has opposite " + hedgeOpp.getOpposite().getVertexString());
/*     */       }
/*     */       
/* 503 */       if (hedgeOpp.head() != hedge.tail() || hedge.head() != hedgeOpp.tail()) {
/* 504 */         throw new InternalErrorException("face " + getVertexString() + ": " + "half edge " + hedge.getVertexString() + " reflected by " + hedgeOpp.getVertexString());
/*     */       }
/* 506 */       Face oppFace = hedgeOpp.face;
/* 507 */       if (oppFace == null)
/* 508 */         throw new InternalErrorException("face " + getVertexString() + ": " + "no face on half edge " + hedgeOpp.getVertexString()); 
/* 509 */       if (oppFace.mark == 3) {
/* 510 */         throw new InternalErrorException("face " + getVertexString() + ": " + "opposite face " + oppFace.getVertexString() + " not on hull");
/*     */       }
/* 512 */       double d = Math.abs(distanceToPlane((hedge.head()).pnt));
/* 513 */       if (d > maxd) {
/* 514 */         maxd = d;
/*     */       }
/* 516 */       numv++;
/* 517 */       hedge = hedge.next;
/* 518 */     } while (hedge != this.he0);
/*     */     
/* 520 */     if (numv != this.numVerts)
/* 521 */       throw new InternalErrorException("face " + getVertexString() + " numVerts=" + this.numVerts + " should be " + numv); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\quickhull3d\Face.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */