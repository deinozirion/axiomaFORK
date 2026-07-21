/*      */ package com.github.quickhull3d;
/*      */ 
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.io.InputStreamReader;
/*      */ import java.io.PrintStream;
/*      */ import java.io.StreamTokenizer;
/*      */ import java.util.Iterator;
/*      */ import java.util.Vector;
/*      */ import org.slf4j.Logger;
/*      */ import org.slf4j.LoggerFactory;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class QuickHull3D
/*      */ {
/*  132 */   private static Logger LOG = LoggerFactory.getLogger(QuickHull3D.class);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int CLOCKWISE = 1;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int INDEXED_FROM_ONE = 2;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int INDEXED_FROM_ZERO = 4;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int POINT_RELATIVE = 8;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final double AUTOMATIC_TOLERANCE = -1.0D;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  164 */   protected int findIndex = -1;
/*      */ 
/*      */   
/*      */   protected double charLength;
/*      */   
/*  169 */   protected Vertex[] pointBuffer = new Vertex[0];
/*      */   
/*  171 */   protected int[] vertexPointIndices = new int[0];
/*      */   
/*  173 */   private Face[] discardedFaces = new Face[3];
/*      */   
/*  175 */   private Vertex[] maxVtxs = new Vertex[3];
/*      */   
/*  177 */   private Vertex[] minVtxs = new Vertex[3];
/*      */   
/*  179 */   protected Vector faces = new Vector(16);
/*      */   
/*  181 */   protected Vector horizon = new Vector(16);
/*      */   
/*  183 */   private FaceList newFaces = new FaceList();
/*      */   
/*  185 */   private VertexList unclaimed = new VertexList();
/*      */   
/*  187 */   private VertexList claimed = new VertexList();
/*      */   
/*      */   protected int numVertices;
/*      */   
/*      */   protected int numFaces;
/*      */   
/*      */   protected int numPoints;
/*      */   
/*  195 */   protected double explicitTolerance = -1.0D;
/*      */ 
/*      */ 
/*      */   
/*      */   protected double tolerance;
/*      */ 
/*      */ 
/*      */   
/*      */   private static final double DOUBLE_PREC = 2.220446049250313E-16D;
/*      */ 
/*      */ 
/*      */   
/*      */   private static final int NONCONVEX_WRT_LARGER_FACE = 1;
/*      */ 
/*      */ 
/*      */   
/*      */   private static final int NONCONVEX = 2;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double getDistanceTolerance() {
/*  217 */     return this.tolerance;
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
/*      */   public void setExplicitDistanceTolerance(double tol) {
/*  231 */     this.explicitTolerance = tol;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double getExplicitDistanceTolerance() {
/*  241 */     return this.explicitTolerance;
/*      */   }
/*      */   
/*      */   private void addPointToFace(Vertex vtx, Face face) {
/*  245 */     vtx.face = face;
/*      */     
/*  247 */     if (face.outside == null) {
/*  248 */       this.claimed.add(vtx);
/*      */     } else {
/*  250 */       this.claimed.insertBefore(vtx, face.outside);
/*      */     } 
/*  252 */     face.outside = vtx;
/*      */   }
/*      */   
/*      */   private void removePointFromFace(Vertex vtx, Face face) {
/*  256 */     if (vtx == face.outside) {
/*  257 */       if (vtx.next != null && vtx.next.face == face) {
/*  258 */         face.outside = vtx.next;
/*      */       } else {
/*  260 */         face.outside = null;
/*      */       } 
/*      */     }
/*  263 */     this.claimed.delete(vtx);
/*      */   }
/*      */   
/*      */   private Vertex removeAllPointsFromFace(Face face) {
/*  267 */     if (face.outside != null) {
/*  268 */       Vertex end = face.outside;
/*  269 */       while (end.next != null && end.next.face == face) {
/*  270 */         end = end.next;
/*      */       }
/*  272 */       this.claimed.delete(face.outside, end);
/*  273 */       end.next = null;
/*  274 */       return face.outside;
/*      */     } 
/*  276 */     return null;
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
/*      */   public QuickHull3D() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public QuickHull3D(double[] coords) throws IllegalArgumentException {
/*  298 */     build(coords, coords.length / 3);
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
/*      */   public QuickHull3D(Point3d[] points) throws IllegalArgumentException {
/*  312 */     build(points, points.length);
/*      */   }
/*      */ 
/*      */   
/*      */   private HalfEdge findHalfEdge(Vertex tail, Vertex head) {
/*  317 */     for (Iterator<Face> it = this.faces.iterator(); it.hasNext(); ) {
/*  318 */       HalfEdge he = ((Face)it.next()).findEdge(tail, head);
/*  319 */       if (he != null) {
/*  320 */         return he;
/*      */       }
/*      */     } 
/*  323 */     return null;
/*      */   }
/*      */   
/*      */   protected void setHull(double[] coords, int nump, int[][] faceIndices, int numf) {
/*  327 */     initBuffers(nump);
/*  328 */     setPoints(coords, nump);
/*  329 */     computeMaxAndMin();
/*  330 */     for (int i = 0; i < numf; i++) {
/*  331 */       Face face = Face.create(this.pointBuffer, faceIndices[i]);
/*  332 */       HalfEdge he = face.he0;
/*      */       while (true) {
/*  334 */         HalfEdge heOpp = findHalfEdge(he.head(), he.tail());
/*  335 */         if (heOpp != null) {
/*  336 */           he.setOpposite(heOpp);
/*      */         }
/*  338 */         he = he.next;
/*  339 */         if (he == face.he0) {
/*  340 */           this.faces.add(face);
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     }  } private void printQhullErrors(Process proc) throws IOException {
/*  345 */     boolean wrote = false;
/*  346 */     InputStream es = proc.getErrorStream();
/*  347 */     StringBuffer error = new StringBuffer();
/*  348 */     while (es.available() > 0) {
/*  349 */       error.append((char)es.read());
/*  350 */       wrote = true;
/*      */     } 
/*  352 */     if (wrote) {
/*  353 */       error.append(" ");
/*  354 */       LOG.error(error.toString());
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void setFromQhull(double[] coords, int nump, boolean triangulate) {
/*  359 */     String commandStr = "./qhull i";
/*  360 */     if (triangulate) {
/*  361 */       commandStr = commandStr + " -Qt";
/*      */     }
/*      */     try {
/*  364 */       Process proc = Runtime.getRuntime().exec(commandStr);
/*  365 */       PrintStream ps = new PrintStream(proc.getOutputStream());
/*  366 */       StreamTokenizer stok = new StreamTokenizer(new InputStreamReader(proc.getInputStream()));
/*      */       
/*  368 */       ps.println("3 " + nump);
/*  369 */       for (int i = 0; i < nump; i++) {
/*  370 */         ps.println(coords[i * 3 + 0] + " " + coords[i * 3 + 1] + " " + coords[i * 3 + 2]);
/*      */       }
/*  372 */       ps.flush();
/*  373 */       ps.close();
/*  374 */       Vector<Integer> indexList = new Vector(3);
/*  375 */       stok.eolIsSignificant(true);
/*  376 */       printQhullErrors(proc);
/*      */       
/*      */       while (true)
/*  379 */       { stok.nextToken();
/*  380 */         if (stok.sval != null && stok.sval.startsWith("MERGEexact"))
/*  381 */         { for (int j = 0; j < 4; j++) {
/*  382 */             stok.nextToken();
/*      */           }
/*  384 */           if (stok.ttype != -2) {
/*  385 */             throw new IllegalArgumentException("Expecting number of faces");
/*      */           }
/*  387 */           int numf = (int)stok.nval;
/*  388 */           stok.nextToken();
/*  389 */           int[][] faceIndices = new int[numf][];
/*  390 */           for (int k = 0; k < numf; k++) {
/*  391 */             indexList.clear();
/*  392 */             while (stok.nextToken() != 10) {
/*  393 */               if (stok.ttype != -2) {
/*  394 */                 throw new IllegalArgumentException("Expecting face index");
/*      */               }
/*  396 */               indexList.add(0, new Integer((int)stok.nval));
/*      */             } 
/*  398 */             faceIndices[k] = new int[indexList.size()];
/*  399 */             int m = 0;
/*  400 */             for (Iterator<Integer> it = indexList.iterator(); it.hasNext();) {
/*  401 */               faceIndices[k][m++] = ((Integer)it.next()).intValue();
/*      */             }
/*      */           } 
/*  404 */           setHull(coords, nump, faceIndices, numf); return; }  } 
/*  405 */     } catch (Exception e) {
/*  406 */       throw new IllegalStateException("problem during hull calculation", e);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void printPoints(PrintStream ps) {
/*  411 */     for (int i = 0; i < this.numPoints; i++) {
/*  412 */       Point3d pnt = (this.pointBuffer[i]).pnt;
/*  413 */       ps.println(pnt.x + ", " + pnt.y + ", " + pnt.z + ",");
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
/*      */   public void build(double[] coords) throws IllegalArgumentException {
/*  429 */     build(coords, coords.length / 3);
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
/*      */   public void build(double[] coords, int nump) throws IllegalArgumentException {
/*  447 */     if (nump < 4) {
/*  448 */       throw new IllegalArgumentException("Less than four input points specified");
/*      */     }
/*  450 */     if (coords.length / 3 < nump) {
/*  451 */       throw new IllegalArgumentException("Coordinate array too small for specified number of points");
/*      */     }
/*  453 */     initBuffers(nump);
/*  454 */     setPoints(coords, nump);
/*  455 */     buildHull();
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
/*      */   public void build(Point3d[] points) throws IllegalArgumentException {
/*  468 */     build(points, points.length);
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
/*      */   public void build(Point3d[] points, int nump) throws IllegalArgumentException {
/*  484 */     if (nump < 4) {
/*  485 */       throw new IllegalArgumentException("Less than four input points specified");
/*      */     }
/*  487 */     if (points.length < nump) {
/*  488 */       throw new IllegalArgumentException("Point array too small for specified number of points");
/*      */     }
/*  490 */     initBuffers(nump);
/*  491 */     setPoints(points, nump);
/*  492 */     buildHull();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void triangulate() {
/*  502 */     double minArea = 1000.0D * this.charLength * 2.220446049250313E-16D;
/*  503 */     this.newFaces.clear();
/*  504 */     for (Iterator<Face> it = this.faces.iterator(); it.hasNext(); ) {
/*  505 */       Face face1 = it.next();
/*  506 */       if (face1.mark == 1) {
/*  507 */         face1.triangulate(this.newFaces, minArea);
/*      */       }
/*      */     } 
/*      */     
/*  511 */     for (Face face = this.newFaces.first(); face != null; face = face.next) {
/*  512 */       this.faces.add(face);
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
/*      */   protected void initBuffers(int nump) {
/*  527 */     if (this.pointBuffer.length < nump) {
/*  528 */       Vertex[] newBuffer = new Vertex[nump];
/*  529 */       this.vertexPointIndices = new int[nump]; int i;
/*  530 */       for (i = 0; i < this.pointBuffer.length; i++) {
/*  531 */         newBuffer[i] = this.pointBuffer[i];
/*      */       }
/*  533 */       for (i = this.pointBuffer.length; i < nump; i++) {
/*  534 */         newBuffer[i] = new Vertex();
/*      */       }
/*  536 */       this.pointBuffer = newBuffer;
/*      */     } 
/*  538 */     this.faces.clear();
/*  539 */     this.claimed.clear();
/*  540 */     this.numFaces = 0;
/*  541 */     this.numPoints = nump;
/*      */   }
/*      */   
/*      */   protected void setPoints(double[] coords, int nump) {
/*  545 */     for (int i = 0; i < nump; i++) {
/*  546 */       Vertex vtx = this.pointBuffer[i];
/*  547 */       vtx.pnt.set(coords[i * 3 + 0], coords[i * 3 + 1], coords[i * 3 + 2]);
/*  548 */       vtx.index = i;
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void setPoints(Point3d[] pnts, int nump) {
/*  553 */     for (int i = 0; i < nump; i++) {
/*  554 */       Vertex vtx = this.pointBuffer[i];
/*  555 */       vtx.pnt.set(pnts[i]);
/*  556 */       vtx.index = i;
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void computeMaxAndMin() {
/*  561 */     Vector3d max = new Vector3d();
/*  562 */     Vector3d min = new Vector3d();
/*      */     int i;
/*  564 */     for (i = 0; i < 3; i++) {
/*  565 */       this.minVtxs[i] = this.pointBuffer[0]; this.maxVtxs[i] = this.pointBuffer[0];
/*      */     } 
/*  567 */     max.set((this.pointBuffer[0]).pnt);
/*  568 */     min.set((this.pointBuffer[0]).pnt);
/*      */     
/*  570 */     for (i = 1; i < this.numPoints; i++) {
/*  571 */       Point3d pnt = (this.pointBuffer[i]).pnt;
/*  572 */       if (pnt.x > max.x) {
/*  573 */         max.x = pnt.x;
/*  574 */         this.maxVtxs[0] = this.pointBuffer[i];
/*  575 */       } else if (pnt.x < min.x) {
/*  576 */         min.x = pnt.x;
/*  577 */         this.minVtxs[0] = this.pointBuffer[i];
/*      */       } 
/*  579 */       if (pnt.y > max.y) {
/*  580 */         max.y = pnt.y;
/*  581 */         this.maxVtxs[1] = this.pointBuffer[i];
/*  582 */       } else if (pnt.y < min.y) {
/*  583 */         min.y = pnt.y;
/*  584 */         this.minVtxs[1] = this.pointBuffer[i];
/*      */       } 
/*  586 */       if (pnt.z > max.z) {
/*  587 */         max.z = pnt.z;
/*  588 */         this.maxVtxs[2] = this.pointBuffer[i];
/*  589 */       } else if (pnt.z < min.z) {
/*  590 */         min.z = pnt.z;
/*  591 */         this.minVtxs[2] = this.pointBuffer[i];
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  597 */     this.charLength = Math.max(max.x - min.x, max.y - min.y);
/*  598 */     this.charLength = Math.max(max.z - min.z, this.charLength);
/*  599 */     if (this.explicitTolerance == -1.0D) {
/*  600 */       this.tolerance = 6.661338147750939E-16D * (Math.max(Math.abs(max.x), Math.abs(min.x)) + Math.max(Math.abs(max.y), Math.abs(min.y)) + Math.max(Math.abs(max.z), Math.abs(min.z)));
/*      */     } else {
/*      */       
/*  603 */       this.tolerance = this.explicitTolerance;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void createInitialSimplex() throws IllegalArgumentException {
/*  611 */     double max = 0.0D;
/*  612 */     int imax = 0;
/*      */     
/*  614 */     for (int i = 0; i < 3; i++) {
/*  615 */       double diff = (this.maxVtxs[i]).pnt.get(i) - (this.minVtxs[i]).pnt.get(i);
/*  616 */       if (diff > max) {
/*  617 */         max = diff;
/*  618 */         imax = i;
/*      */       } 
/*      */     } 
/*      */     
/*  622 */     if (max <= this.tolerance) {
/*  623 */       throw new IllegalArgumentException("Input points appear to be coincident");
/*      */     }
/*  625 */     Vertex[] vtx = new Vertex[4];
/*      */ 
/*      */ 
/*      */     
/*  629 */     vtx[0] = this.maxVtxs[imax];
/*  630 */     vtx[1] = this.minVtxs[imax];
/*      */ 
/*      */ 
/*      */     
/*  634 */     Vector3d u01 = new Vector3d();
/*  635 */     Vector3d diff02 = new Vector3d();
/*  636 */     Vector3d nrml = new Vector3d();
/*  637 */     Vector3d xprod = new Vector3d();
/*  638 */     double maxSqr = 0.0D;
/*  639 */     u01.sub((vtx[1]).pnt, (vtx[0]).pnt);
/*  640 */     u01.normalize();
/*  641 */     for (int j = 0; j < this.numPoints; j++) {
/*  642 */       diff02.sub((this.pointBuffer[j]).pnt, (vtx[0]).pnt);
/*  643 */       xprod.cross(u01, diff02);
/*  644 */       double lenSqr = xprod.normSquared();
/*  645 */       if (lenSqr > maxSqr && this.pointBuffer[j] != vtx[0] && this.pointBuffer[j] != vtx[1]) {
/*      */         
/*  647 */         maxSqr = lenSqr;
/*  648 */         vtx[2] = this.pointBuffer[j];
/*  649 */         nrml.set(xprod);
/*      */       } 
/*      */     } 
/*  652 */     if (Math.sqrt(maxSqr) <= 100.0D * this.tolerance) {
/*  653 */       throw new IllegalArgumentException("Input points appear to be colinear");
/*      */     }
/*  655 */     nrml.normalize();
/*      */     
/*  657 */     double maxDist = 0.0D;
/*  658 */     double d0 = (vtx[2]).pnt.dot(nrml);
/*  659 */     for (int k = 0; k < this.numPoints; k++) {
/*  660 */       double dist = Math.abs((this.pointBuffer[k]).pnt.dot(nrml) - d0);
/*  661 */       if (dist > maxDist && this.pointBuffer[k] != vtx[0] && this.pointBuffer[k] != vtx[1] && this.pointBuffer[k] != vtx[2]) {
/*      */         
/*  663 */         maxDist = dist;
/*  664 */         vtx[3] = this.pointBuffer[k];
/*      */       } 
/*      */     } 
/*  667 */     if (Math.abs(maxDist) <= 100.0D * this.tolerance) {
/*  668 */       throw new IllegalArgumentException("Input points appear to be coplanar");
/*      */     }
/*      */     
/*  671 */     if (LOG.isDebugEnabled()) {
/*  672 */       LOG.debug("initial vertices:");
/*  673 */       LOG.debug((vtx[0]).index + ": " + (vtx[0]).pnt);
/*  674 */       LOG.debug((vtx[1]).index + ": " + (vtx[1]).pnt);
/*  675 */       LOG.debug((vtx[2]).index + ": " + (vtx[2]).pnt);
/*  676 */       LOG.debug((vtx[3]).index + ": " + (vtx[3]).pnt);
/*      */     } 
/*      */     
/*  679 */     Face[] tris = new Face[4];
/*      */     
/*  681 */     if ((vtx[3]).pnt.dot(nrml) - d0 < 0.0D) {
/*  682 */       tris[0] = Face.createTriangle(vtx[0], vtx[1], vtx[2]);
/*  683 */       tris[1] = Face.createTriangle(vtx[3], vtx[1], vtx[0]);
/*  684 */       tris[2] = Face.createTriangle(vtx[3], vtx[2], vtx[1]);
/*  685 */       tris[3] = Face.createTriangle(vtx[3], vtx[0], vtx[2]);
/*      */       
/*  687 */       for (int n = 0; n < 3; n++) {
/*  688 */         int i1 = (n + 1) % 3;
/*  689 */         tris[n + 1].getEdge(1).setOpposite(tris[i1 + 1].getEdge(0));
/*  690 */         tris[n + 1].getEdge(2).setOpposite(tris[0].getEdge(i1));
/*      */       } 
/*      */     } else {
/*  693 */       tris[0] = Face.createTriangle(vtx[0], vtx[2], vtx[1]);
/*  694 */       tris[1] = Face.createTriangle(vtx[3], vtx[0], vtx[1]);
/*  695 */       tris[2] = Face.createTriangle(vtx[3], vtx[1], vtx[2]);
/*  696 */       tris[3] = Face.createTriangle(vtx[3], vtx[2], vtx[0]);
/*      */       
/*  698 */       for (int n = 0; n < 3; n++) {
/*  699 */         int i1 = (n + 1) % 3;
/*  700 */         tris[n + 1].getEdge(0).setOpposite(tris[i1 + 1].getEdge(1));
/*  701 */         tris[n + 1].getEdge(2).setOpposite(tris[0].getEdge((3 - n) % 3));
/*      */       } 
/*      */     } 
/*      */     int m;
/*  705 */     for (m = 0; m < 4; m++) {
/*  706 */       this.faces.add(tris[m]);
/*      */     }
/*      */     
/*  709 */     for (m = 0; m < this.numPoints; m++) {
/*  710 */       Vertex v = this.pointBuffer[m];
/*      */       
/*  712 */       if (v != vtx[0] && v != vtx[1] && v != vtx[2] && v != vtx[3]) {
/*      */ 
/*      */ 
/*      */         
/*  716 */         maxDist = this.tolerance;
/*  717 */         Face maxFace = null;
/*  718 */         for (int n = 0; n < 4; n++) {
/*  719 */           double dist = tris[n].distanceToPlane(v.pnt);
/*  720 */           if (dist > maxDist) {
/*  721 */             maxFace = tris[n];
/*  722 */             maxDist = dist;
/*      */           } 
/*      */         } 
/*  725 */         if (maxFace != null) {
/*  726 */           addPointToFace(v, maxFace);
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNumVertices() {
/*  737 */     return this.numVertices;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Point3d[] getVertices() {
/*  748 */     Point3d[] vtxs = new Point3d[this.numVertices];
/*  749 */     for (int i = 0; i < this.numVertices; i++) {
/*  750 */       vtxs[i] = (this.pointBuffer[this.vertexPointIndices[i]]).pnt;
/*      */     }
/*  752 */     return vtxs;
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
/*      */   public int getVertices(double[] coords) {
/*  767 */     for (int i = 0; i < this.numVertices; i++) {
/*  768 */       Point3d pnt = (this.pointBuffer[this.vertexPointIndices[i]]).pnt;
/*  769 */       coords[i * 3 + 0] = pnt.x;
/*  770 */       coords[i * 3 + 1] = pnt.y;
/*  771 */       coords[i * 3 + 2] = pnt.z;
/*      */     } 
/*  773 */     return this.numVertices;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int[] getVertexPointIndices() {
/*  783 */     int[] indices = new int[this.numVertices];
/*  784 */     for (int i = 0; i < this.numVertices; i++) {
/*  785 */       indices[i] = this.vertexPointIndices[i];
/*      */     }
/*  787 */     return indices;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNumFaces() {
/*  796 */     return this.faces.size();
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
/*      */   public int[][] getFaces() {
/*  813 */     return getFaces(0);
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
/*      */   public int[][] getFaces(int indexFlags) {
/*  833 */     int[][] allFaces = new int[this.faces.size()][];
/*  834 */     int k = 0;
/*  835 */     for (Iterator<Face> it = this.faces.iterator(); it.hasNext(); ) {
/*  836 */       Face face = it.next();
/*  837 */       allFaces[k] = new int[face.numVertices()];
/*  838 */       getFaceIndices(allFaces[k], face, indexFlags);
/*  839 */       k++;
/*      */     } 
/*  841 */     return allFaces;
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
/*      */   public void print(PrintStream ps) {
/*  864 */     print(ps, 0);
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
/*      */   public void print(PrintStream ps, int indexFlags) {
/*  890 */     if ((indexFlags & 0x4) == 0) {
/*  891 */       indexFlags |= 0x2;
/*      */     }
/*  893 */     for (int i = 0; i < this.numVertices; i++) {
/*  894 */       Point3d pnt = (this.pointBuffer[this.vertexPointIndices[i]]).pnt;
/*  895 */       ps.println("v " + pnt.x + " " + pnt.y + " " + pnt.z);
/*      */     } 
/*  897 */     for (Iterator<Face> fi = this.faces.iterator(); fi.hasNext(); ) {
/*  898 */       Face face = fi.next();
/*  899 */       int[] indices = new int[face.numVertices()];
/*  900 */       getFaceIndices(indices, face, indexFlags);
/*      */       
/*  902 */       ps.print("f");
/*  903 */       for (int k = 0; k < indices.length; k++) {
/*  904 */         ps.print(" " + indices[k]);
/*      */       }
/*  906 */       ps.println("");
/*      */     } 
/*      */   }
/*      */   
/*      */   private void getFaceIndices(int[] indices, Face face, int flags) {
/*  911 */     boolean ccw = ((flags & 0x1) == 0);
/*  912 */     boolean indexedFromOne = ((flags & 0x2) != 0);
/*  913 */     boolean pointRelative = ((flags & 0x8) != 0);
/*      */     
/*  915 */     HalfEdge hedge = face.he0;
/*  916 */     int k = 0;
/*      */     do {
/*  918 */       int idx = (hedge.head()).index;
/*  919 */       if (pointRelative) {
/*  920 */         idx = this.vertexPointIndices[idx];
/*      */       }
/*  922 */       if (indexedFromOne) {
/*  923 */         idx++;
/*      */       }
/*  925 */       indices[k++] = idx;
/*  926 */       hedge = ccw ? hedge.next : hedge.prev;
/*  927 */     } while (hedge != face.he0);
/*      */   }
/*      */   
/*      */   protected void resolveUnclaimedPoints(FaceList newFaces) {
/*  931 */     Vertex vtxNext = this.unclaimed.first();
/*  932 */     for (Vertex vtx = vtxNext; vtx != null; vtx = vtxNext) {
/*  933 */       vtxNext = vtx.next;
/*      */       
/*  935 */       double maxDist = this.tolerance;
/*  936 */       Face maxFace = null;
/*  937 */       for (Face newFace = newFaces.first(); newFace != null; newFace = newFace.next) {
/*  938 */         if (newFace.mark == 1) {
/*  939 */           double dist = newFace.distanceToPlane(vtx.pnt);
/*  940 */           if (dist > maxDist) {
/*  941 */             maxDist = dist;
/*  942 */             maxFace = newFace;
/*      */           } 
/*  944 */           if (maxDist > 1000.0D * this.tolerance) {
/*      */             break;
/*      */           }
/*      */         } 
/*      */       } 
/*  949 */       if (maxFace != null) {
/*  950 */         addPointToFace(vtx, maxFace);
/*  951 */         if (LOG.isDebugEnabled() && vtx.index == this.findIndex) {
/*  952 */           LOG.debug(this.findIndex + " CLAIMED BY " + maxFace.getVertexString());
/*      */         }
/*      */       }
/*  955 */       else if (LOG.isDebugEnabled() && vtx.index == this.findIndex) {
/*  956 */         LOG.debug(this.findIndex + " DISCARDED");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void deleteFacePoints(Face face, Face absorbingFace) {
/*  963 */     Vertex faceVtxs = removeAllPointsFromFace(face);
/*  964 */     if (faceVtxs != null) {
/*  965 */       if (absorbingFace == null) {
/*  966 */         this.unclaimed.addAll(faceVtxs);
/*      */       } else {
/*  968 */         Vertex vtxNext = faceVtxs;
/*  969 */         for (Vertex vtx = vtxNext; vtx != null; vtx = vtxNext) {
/*  970 */           vtxNext = vtx.next;
/*  971 */           double dist = absorbingFace.distanceToPlane(vtx.pnt);
/*  972 */           if (dist > this.tolerance) {
/*  973 */             addPointToFace(vtx, absorbingFace);
/*      */           } else {
/*  975 */             this.unclaimed.add(vtx);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected double oppFaceDistance(HalfEdge he) {
/*  987 */     return he.face.distanceToPlane(he.opposite.face.getCentroid());
/*      */   }
/*      */   
/*      */   private boolean doAdjacentMerge(Face face, int mergeType) {
/*  991 */     HalfEdge hedge = face.he0;
/*      */     
/*  993 */     boolean convex = true;
/*      */     while (true) {
/*  995 */       Face oppFace = hedge.oppositeFace();
/*  996 */       boolean merge = false;
/*      */ 
/*      */       
/*  999 */       if (mergeType == 2) {
/*      */         
/* 1001 */         if (oppFaceDistance(hedge) > -this.tolerance || oppFaceDistance(hedge.opposite) > -this.tolerance) {
/* 1002 */           merge = true;
/*      */ 
/*      */         
/*      */         }
/*      */ 
/*      */       
/*      */       }
/* 1009 */       else if (face.area > oppFace.area) {
/* 1010 */         double dist1; if ((dist1 = oppFaceDistance(hedge)) > -this.tolerance) {
/* 1011 */           merge = true;
/* 1012 */         } else if (oppFaceDistance(hedge.opposite) > -this.tolerance) {
/* 1013 */           convex = false;
/*      */         }
/*      */       
/* 1016 */       } else if (oppFaceDistance(hedge.opposite) > -this.tolerance) {
/* 1017 */         merge = true;
/* 1018 */       } else if (oppFaceDistance(hedge) > -this.tolerance) {
/* 1019 */         convex = false;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1024 */       if (merge) {
/* 1025 */         if (LOG.isDebugEnabled()) {
/* 1026 */           LOG.debug("  merging " + face.getVertexString() + "  and  " + oppFace.getVertexString());
/*      */         }
/*      */         
/* 1029 */         int numd = face.mergeAdjacentFace(hedge, this.discardedFaces);
/* 1030 */         for (int i = 0; i < numd; i++) {
/* 1031 */           deleteFacePoints(this.discardedFaces[i], face);
/*      */         }
/* 1033 */         if (LOG.isDebugEnabled()) {
/* 1034 */           LOG.debug("  result: " + face.getVertexString());
/*      */         }
/* 1036 */         return true;
/*      */       } 
/* 1038 */       hedge = hedge.next;
/* 1039 */       if (hedge == face.he0) {
/* 1040 */         if (!convex) {
/* 1041 */           face.mark = 2;
/*      */         }
/* 1043 */         return false;
/*      */       } 
/*      */     } 
/*      */   } protected void calculateHorizon(Point3d eyePnt, HalfEdge edge0, Face face, Vector<HalfEdge> horizon) {
/*      */     HalfEdge edge;
/* 1048 */     deleteFacePoints(face, null);
/* 1049 */     face.mark = 3;
/* 1050 */     if (LOG.isDebugEnabled()) {
/* 1051 */       LOG.debug("  visiting face " + face.getVertexString());
/*      */     }
/*      */     
/* 1054 */     if (edge0 == null) {
/* 1055 */       edge0 = face.getEdge(0);
/* 1056 */       edge = edge0;
/*      */     } else {
/* 1058 */       edge = edge0.getNext();
/*      */     } 
/*      */     do {
/* 1061 */       Face oppFace = edge.oppositeFace();
/* 1062 */       if (oppFace.mark == 1) {
/* 1063 */         if (oppFace.distanceToPlane(eyePnt) > this.tolerance) {
/* 1064 */           calculateHorizon(eyePnt, edge.getOpposite(), oppFace, horizon);
/*      */         } else {
/* 1066 */           horizon.add(edge);
/* 1067 */           if (LOG.isDebugEnabled()) {
/* 1068 */             LOG.debug("  adding horizon edge " + edge.getVertexString());
/*      */           }
/*      */         } 
/*      */       }
/* 1072 */       edge = edge.getNext();
/* 1073 */     } while (edge != edge0);
/*      */   }
/*      */   
/*      */   private HalfEdge addAdjoiningFace(Vertex eyeVtx, HalfEdge he) {
/* 1077 */     Face face = Face.createTriangle(eyeVtx, he.tail(), he.head());
/* 1078 */     this.faces.add(face);
/* 1079 */     face.getEdge(-1).setOpposite(he.getOpposite());
/* 1080 */     return face.getEdge(0);
/*      */   }
/*      */   
/*      */   protected void addNewFaces(FaceList newFaces, Vertex eyeVtx, Vector horizon) {
/* 1084 */     newFaces.clear();
/*      */     
/* 1086 */     HalfEdge hedgeSidePrev = null;
/* 1087 */     HalfEdge hedgeSideBegin = null;
/*      */     
/* 1089 */     for (Iterator<HalfEdge> it = horizon.iterator(); it.hasNext(); ) {
/* 1090 */       HalfEdge horizonHe = it.next();
/* 1091 */       HalfEdge hedgeSide = addAdjoiningFace(eyeVtx, horizonHe);
/* 1092 */       if (LOG.isDebugEnabled()) {
/* 1093 */         LOG.debug("new face: " + hedgeSide.face.getVertexString());
/*      */       }
/* 1095 */       if (hedgeSidePrev != null) {
/* 1096 */         hedgeSide.next.setOpposite(hedgeSidePrev);
/*      */       } else {
/* 1098 */         hedgeSideBegin = hedgeSide;
/*      */       } 
/* 1100 */       newFaces.add(hedgeSide.getFace());
/* 1101 */       hedgeSidePrev = hedgeSide;
/*      */     } 
/* 1103 */     hedgeSideBegin.next.setOpposite(hedgeSidePrev);
/*      */   }
/*      */   
/*      */   protected Vertex nextPointToAdd() {
/* 1107 */     if (!this.claimed.isEmpty()) {
/* 1108 */       Face eyeFace = (this.claimed.first()).face;
/* 1109 */       Vertex eyeVtx = null;
/* 1110 */       double maxDist = 0.0D;
/* 1111 */       for (Vertex vtx = eyeFace.outside; vtx != null && vtx.face == eyeFace; vtx = vtx.next) {
/* 1112 */         double dist = eyeFace.distanceToPlane(vtx.pnt);
/* 1113 */         if (dist > maxDist) {
/* 1114 */           maxDist = dist;
/* 1115 */           eyeVtx = vtx;
/*      */         } 
/*      */       } 
/* 1118 */       return eyeVtx;
/*      */     } 
/* 1120 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void addPointToHull(Vertex eyeVtx) {
/* 1125 */     this.horizon.clear();
/* 1126 */     this.unclaimed.clear();
/*      */     
/* 1128 */     if (LOG.isDebugEnabled()) {
/* 1129 */       LOG.debug("Adding point: " + eyeVtx.index);
/* 1130 */       LOG.debug(" which is " + eyeVtx.face.distanceToPlane(eyeVtx.pnt) + " above face " + eyeVtx.face.getVertexString());
/*      */     } 
/* 1132 */     removePointFromFace(eyeVtx, eyeVtx.face);
/* 1133 */     calculateHorizon(eyeVtx.pnt, null, eyeVtx.face, this.horizon);
/* 1134 */     this.newFaces.clear();
/* 1135 */     addNewFaces(this.newFaces, eyeVtx, this.horizon);
/*      */ 
/*      */     
/*      */     Face face;
/*      */     
/* 1140 */     for (face = this.newFaces.first(); face != null; face = face.next) {
/* 1141 */       if (face.mark == 1) {
/* 1142 */         while (doAdjacentMerge(face, 1));
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1148 */     for (face = this.newFaces.first(); face != null; face = face.next) {
/* 1149 */       if (face.mark == 2) {
/* 1150 */         face.mark = 1;
/* 1151 */         while (doAdjacentMerge(face, 2));
/*      */       } 
/*      */     } 
/*      */     
/* 1155 */     resolveUnclaimedPoints(this.newFaces);
/*      */   }
/*      */   
/*      */   protected void buildHull() {
/* 1159 */     int cnt = 0;
/*      */ 
/*      */     
/* 1162 */     computeMaxAndMin();
/* 1163 */     createInitialSimplex(); Vertex eyeVtx;
/* 1164 */     while ((eyeVtx = nextPointToAdd()) != null) {
/* 1165 */       addPointToHull(eyeVtx);
/* 1166 */       cnt++;
/* 1167 */       LOG.debug("iteration " + cnt + " done");
/*      */     } 
/* 1169 */     reindexFacesAndVertices();
/* 1170 */     LOG.debug("hull done");
/*      */   }
/*      */   
/*      */   private void markFaceVertices(Face face, int mark) {
/* 1174 */     HalfEdge he0 = face.getFirstEdge();
/* 1175 */     HalfEdge he = he0;
/*      */     do {
/* 1177 */       (he.head()).index = mark;
/* 1178 */       he = he.next;
/* 1179 */     } while (he != he0);
/*      */   }
/*      */   
/*      */   protected void reindexFacesAndVertices() {
/* 1183 */     for (int j = 0; j < this.numPoints; j++) {
/* 1184 */       (this.pointBuffer[j]).index = -1;
/*      */     }
/*      */     
/* 1187 */     this.numFaces = 0;
/* 1188 */     for (Iterator<Face> it = this.faces.iterator(); it.hasNext(); ) {
/* 1189 */       Face face = it.next();
/* 1190 */       if (face.mark != 1) {
/* 1191 */         it.remove(); continue;
/*      */       } 
/* 1193 */       markFaceVertices(face, 0);
/* 1194 */       this.numFaces++;
/*      */     } 
/*      */ 
/*      */     
/* 1198 */     this.numVertices = 0;
/* 1199 */     for (int i = 0; i < this.numPoints; i++) {
/* 1200 */       Vertex vtx = this.pointBuffer[i];
/* 1201 */       if (vtx.index == 0) {
/* 1202 */         this.vertexPointIndices[this.numVertices] = i;
/* 1203 */         vtx.index = this.numVertices++;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean checkFaceConvexity(Face face, double tol, PrintStream ps) {
/* 1210 */     HalfEdge he = face.he0;
/*      */     while (true) {
/* 1212 */       face.checkConsistency();
/*      */       
/* 1214 */       double dist = oppFaceDistance(he);
/* 1215 */       if (dist > tol) {
/* 1216 */         if (ps != null) {
/* 1217 */           ps.println("Edge " + he.getVertexString() + " non-convex by " + dist);
/*      */         }
/* 1219 */         return false;
/*      */       } 
/* 1221 */       dist = oppFaceDistance(he.opposite);
/* 1222 */       if (dist > tol) {
/* 1223 */         if (ps != null) {
/* 1224 */           ps.println("Opposite edge " + he.opposite.getVertexString() + " non-convex by " + dist);
/*      */         }
/* 1226 */         return false;
/*      */       } 
/* 1228 */       if (he.next.oppositeFace() == he.oppositeFace()) {
/* 1229 */         if (ps != null) {
/* 1230 */           ps.println("Redundant vertex " + (he.head()).index + " in face " + face.getVertexString());
/*      */         }
/* 1232 */         return false;
/*      */       } 
/* 1234 */       he = he.next;
/* 1235 */       if (he == face.he0)
/* 1236 */         return true; 
/*      */     } 
/*      */   }
/*      */   
/*      */   protected boolean checkFaces(double tol, PrintStream ps) {
/* 1241 */     boolean convex = true;
/* 1242 */     for (Iterator<Face> it = this.faces.iterator(); it.hasNext(); ) {
/* 1243 */       Face face = it.next();
/* 1244 */       if (face.mark == 1 && 
/* 1245 */         !checkFaceConvexity(face, tol, ps)) {
/* 1246 */         convex = false;
/*      */       }
/*      */     } 
/*      */     
/* 1250 */     return convex;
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
/*      */   public boolean check(PrintStream ps) {
/* 1266 */     return check(ps, getDistanceTolerance());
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
/*      */   public boolean check(PrintStream ps, double tol) {
/* 1296 */     double pointTol = 10.0D * tol;
/*      */     
/* 1298 */     if (!checkFaces(this.tolerance, ps)) {
/* 1299 */       return false;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1304 */     for (int i = 0; i < this.numPoints; i++) {
/* 1305 */       Point3d pnt = (this.pointBuffer[i]).pnt;
/* 1306 */       for (Iterator<Face> it = this.faces.iterator(); it.hasNext(); ) {
/* 1307 */         Face face = it.next();
/* 1308 */         if (face.mark == 1) {
/* 1309 */           double dist = face.distanceToPlane(pnt);
/* 1310 */           if (dist > pointTol) {
/* 1311 */             if (ps != null) {
/* 1312 */               ps.println("Point " + i + " " + dist + " above face " + face.getVertexString());
/*      */             }
/* 1314 */             return false;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/* 1319 */     return true;
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\quickhull3d\QuickHull3D.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */