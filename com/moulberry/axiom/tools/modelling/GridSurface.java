/*     */ package com.moulberry.axiom.tools.modelling;
/*     */ 
/*     */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*     */ import com.moulberry.axiom.tools.path.CatmullRomSpline;
/*     */ import com.moulberry.axiom.utils.BezierOperator;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_2338;
/*     */ import org.joml.Vector3d;
/*     */ import org.joml.Vector3dc;
/*     */ 
/*     */ 
/*     */ public class GridSurface
/*     */ {
/*     */   private static int calculateMinSubdivisionCount(List<List<class_2338>> grid) {
/*  16 */     int count = grid.size();
/*  17 */     for (List<class_2338> line : grid) {
/*  18 */       count = Math.max(line.size(), count);
/*     */     }
/*     */     
/*  21 */     if (count <= 4) {
/*  22 */       return count;
/*     */     }
/*     */ 
/*     */     
/*  26 */     double log = Math.log(count) / Math.log(2.0D);
/*  27 */     return Math.max(4, (int)Math.ceil(log));
/*     */   }
/*     */   
/*     */   public static void calculateBezier(List<List<class_2338>> grid, TriIntConsumer consumer) {
/*  31 */     BezierOperator[] factorsU = new BezierOperator[grid.size()];
/*  32 */     BezierOperator[][] factorsV = new BezierOperator[grid.size()][];
/*     */     
/*  34 */     for (int i = 0; i < grid.size(); i++) {
/*  35 */       factorsU[i] = new BezierOperator(i, grid.size());
/*     */       
/*  37 */       int gizmoLineCount = ((List)grid.get(i)).size();
/*     */       
/*  39 */       factorsV[i] = new BezierOperator[gizmoLineCount];
/*  40 */       for (int i1 = 0; i1 < gizmoLineCount; i1++) {
/*  41 */         factorsV[i][i1] = new BezierOperator(i1, gizmoLineCount);
/*     */       }
/*     */     } 
/*     */     
/*  45 */     Vector3d pos00 = new Vector3d();
/*  46 */     Vector3d pos01 = new Vector3d();
/*  47 */     Vector3d pos10 = new Vector3d();
/*  48 */     Vector3d pos11 = new Vector3d();
/*     */     
/*  50 */     for (int j = 0; j < grid.size(); j++) {
/*  51 */       List<class_2338> gizmoLine = grid.get(j);
/*     */       
/*  53 */       double factorU0 = factorsU[j].applyAsDouble(0.0D);
/*  54 */       double factorU1 = factorsU[j].applyAsDouble(1.0D);
/*     */       
/*  56 */       for (int k = 0; k < gizmoLine.size(); k++) {
/*  57 */         double factorV0 = factorsV[j][k].applyAsDouble(0.0D);
/*  58 */         double factorV1 = factorsV[j][k].applyAsDouble(1.0D);
/*     */         
/*  60 */         class_2338 pos = gizmoLine.get(k);
/*     */         
/*  62 */         pos00.add(pos.method_10263() * factorU0 * factorV0, pos.method_10264() * factorU0 * factorV0, pos.method_10260() * factorU0 * factorV0);
/*  63 */         pos01.add(pos.method_10263() * factorU0 * factorV1, pos.method_10264() * factorU0 * factorV1, pos.method_10260() * factorU0 * factorV1);
/*  64 */         pos10.add(pos.method_10263() * factorU1 * factorV0, pos.method_10264() * factorU1 * factorV0, pos.method_10260() * factorU1 * factorV0);
/*  65 */         pos11.add(pos.method_10263() * factorU1 * factorV1, pos.method_10264() * factorU1 * factorV1, pos.method_10260() * factorU1 * factorV1);
/*     */       } 
/*     */     } 
/*     */     
/*  69 */     int remainingSubdivisions = calculateMinSubdivisionCount(grid);
/*  70 */     surfaceBezier(pos00, pos01, pos10, pos11, 0.0D, 1.0D, 0.0D, 1.0D, factorsU, factorsV, grid, consumer, new Vector3d(), new Vector3d(), remainingSubdivisions);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void surfaceBezier(Vector3d pos00, Vector3d pos01, Vector3d pos10, Vector3d pos11, double u0, double u1, double v0, double v1, BezierOperator[] factorsU, BezierOperator[][] factorsV, List<List<class_2338>> grid, TriIntConsumer consumer, Vector3d from, Vector3d to, int remainingSubdivisions) {
/*  76 */     if (remainingSubdivisions <= 0) {
/*  77 */       double maximumDistance = 0.0D;
/*  78 */       maximumDistance = Math.max(maximumDistance, pos00.distanceSquared((Vector3dc)pos01));
/*  79 */       maximumDistance = Math.max(maximumDistance, pos00.distanceSquared((Vector3dc)pos10));
/*  80 */       maximumDistance = Math.max(maximumDistance, pos00.distanceSquared((Vector3dc)pos11));
/*  81 */       maximumDistance = Math.max(maximumDistance, pos11.distanceSquared((Vector3dc)pos10));
/*  82 */       maximumDistance = Math.max(maximumDistance, pos11.distanceSquared((Vector3dc)pos01));
/*  83 */       maximumDistance = Math.max(maximumDistance, pos10.distanceSquared((Vector3dc)pos01));
/*     */       
/*  85 */       if (maximumDistance <= 4.0D) {
/*  86 */         Rasterization3D.dda(from.set((Vector3dc)pos00).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos01).add(0.5D, 0.5D, 0.5D), consumer);
/*  87 */         Rasterization3D.dda(from.set((Vector3dc)pos00).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos10).add(0.5D, 0.5D, 0.5D), consumer);
/*  88 */         Rasterization3D.dda(from.set((Vector3dc)pos00).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos11).add(0.5D, 0.5D, 0.5D), consumer);
/*  89 */         Rasterization3D.dda(from.set((Vector3dc)pos11).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos10).add(0.5D, 0.5D, 0.5D), consumer);
/*  90 */         Rasterization3D.dda(from.set((Vector3dc)pos11).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos01).add(0.5D, 0.5D, 0.5D), consumer);
/*  91 */         Rasterization3D.dda(from.set((Vector3dc)pos10).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos01).add(0.5D, 0.5D, 0.5D), consumer);
/*     */         return;
/*     */       } 
/*     */     } else {
/*  95 */       remainingSubdivisions--;
/*     */     } 
/*     */ 
/*     */     
/*  99 */     double midU = (u0 + u1) / 2.0D;
/* 100 */     double midV = (v0 + v1) / 2.0D;
/*     */     
/* 102 */     Vector3d zeroUMidV = new Vector3d();
/* 103 */     Vector3d midUZeroV = new Vector3d();
/* 104 */     Vector3d oneUMidV = new Vector3d();
/* 105 */     Vector3d midUoneV = new Vector3d();
/* 106 */     Vector3d midUmidV = new Vector3d();
/*     */     
/* 108 */     for (int i = 0; i < grid.size(); i++) {
/* 109 */       List<class_2338> gizmoLine = grid.get(i);
/*     */       
/* 111 */       double factorU0 = factorsU[i].applyAsDouble(u0);
/* 112 */       double factorMidU = factorsU[i].applyAsDouble(midU);
/* 113 */       double factorU1 = factorsU[i].applyAsDouble(u1);
/*     */       
/* 115 */       for (int j = 0; j < gizmoLine.size(); j++) {
/* 116 */         double factorV0 = factorsV[i][j].applyAsDouble(v0);
/* 117 */         double factorMidV = factorsV[i][j].applyAsDouble(midV);
/* 118 */         double factorV1 = factorsV[i][j].applyAsDouble(v1);
/*     */         
/* 120 */         class_2338 pos = gizmoLine.get(j);
/*     */         
/* 122 */         zeroUMidV.add(pos.method_10263() * factorU0 * factorMidV, pos.method_10264() * factorU0 * factorMidV, pos.method_10260() * factorU0 * factorMidV);
/* 123 */         midUZeroV.add(pos.method_10263() * factorMidU * factorV0, pos.method_10264() * factorMidU * factorV0, pos.method_10260() * factorMidU * factorV0);
/* 124 */         oneUMidV.add(pos.method_10263() * factorU1 * factorMidV, pos.method_10264() * factorU1 * factorMidV, pos.method_10260() * factorU1 * factorMidV);
/* 125 */         midUoneV.add(pos.method_10263() * factorMidU * factorV1, pos.method_10264() * factorMidU * factorV1, pos.method_10260() * factorMidU * factorV1);
/* 126 */         midUmidV.add(pos.method_10263() * factorMidU * factorMidV, pos.method_10264() * factorMidU * factorMidV, pos.method_10260() * factorMidU * factorMidV);
/*     */       } 
/*     */     } 
/*     */     
/* 130 */     surfaceBezier(pos00, zeroUMidV, midUZeroV, midUmidV, u0, midU, v0, midV, factorsU, factorsV, grid, consumer, from, to, remainingSubdivisions);
/* 131 */     surfaceBezier(midUZeroV, midUmidV, pos10, oneUMidV, midU, u1, v0, midV, factorsU, factorsV, grid, consumer, from, to, remainingSubdivisions);
/* 132 */     surfaceBezier(zeroUMidV, pos01, midUmidV, midUoneV, u0, midU, midV, v1, factorsU, factorsV, grid, consumer, from, to, remainingSubdivisions);
/* 133 */     surfaceBezier(midUmidV, midUoneV, oneUMidV, pos11, midU, u1, midV, v1, factorsU, factorsV, grid, consumer, from, to, remainingSubdivisions);
/*     */   }
/*     */   
/*     */   public static void calculateCatmullRom(List<List<class_2338>> grid, TriIntConsumer consumer) {
/* 137 */     Vector3d pos00 = catmullRom2D(0.0D, 0.0D, grid);
/* 138 */     Vector3d pos01 = catmullRom2D(0.0D, 1.0D, grid);
/* 139 */     Vector3d pos10 = catmullRom2D(1.0D, 0.0D, grid);
/* 140 */     Vector3d pos11 = catmullRom2D(1.0D, 1.0D, grid);
/*     */     
/* 142 */     int remainingSubdivisions = calculateMinSubdivisionCount(grid);
/* 143 */     surfaceCatmullRom(pos00, pos01, pos10, pos11, 0.0D, 1.0D, 0.0D, 1.0D, grid, consumer, new Vector3d(), new Vector3d(), remainingSubdivisions);
/*     */   }
/*     */   
/*     */   private static Vector3d catmullRom2D(double u, double v, List<List<class_2338>> grid) {
/* 147 */     double partialV = v * (grid.size() - 1);
/*     */     
/* 149 */     int floorPartialV = (int)partialV;
/* 150 */     double remainderPartialV = partialV - floorPartialV;
/*     */     
/* 152 */     int indexV0 = Math.max(0, floorPartialV - 1);
/* 153 */     int indexV1 = floorPartialV;
/* 154 */     int indexV2 = Math.min(grid.size() - 1, floorPartialV + 1);
/* 155 */     int indexV3 = Math.min(grid.size() - 1, floorPartialV + 2);
/*     */     
/* 157 */     if (indexV1 == indexV2) {
/* 158 */       return catmullRom1D(u, grid.get(indexV1));
/*     */     }
/*     */     
/* 161 */     Vector3d position1 = catmullRom1D(u, grid.get(indexV1));
/* 162 */     Vector3d position2 = catmullRom1D(u, grid.get(indexV2));
/*     */     
/* 164 */     Vector3d position0 = (indexV0 == indexV1) ? position1 : catmullRom1D(u, grid.get(indexV0));
/* 165 */     Vector3d position3 = (indexV3 == indexV2) ? position2 : catmullRom1D(u, grid.get(indexV3));
/*     */     
/* 167 */     return CatmullRomSpline.position(position0, position1, position2, position3, (float)remainderPartialV);
/*     */   }
/*     */   
/*     */   private static Vector3d catmullRom1D(double u, List<class_2338> line) {
/* 171 */     double partialU = u * (line.size() - 1);
/*     */     
/* 173 */     int floorPartialU = (int)partialU;
/* 174 */     double remainderPartialU = partialU - floorPartialU;
/*     */     
/* 176 */     int indexU0 = Math.max(0, floorPartialU - 1);
/* 177 */     int indexU1 = floorPartialU;
/* 178 */     int indexU2 = Math.min(line.size() - 1, floorPartialU + 1);
/* 179 */     int indexU3 = Math.min(line.size() - 1, floorPartialU + 2);
/*     */     
/* 181 */     class_2338 blockPos1 = line.get(indexU1);
/* 182 */     Vector3d position1 = new Vector3d(blockPos1.method_10263(), blockPos1.method_10264(), blockPos1.method_10260());
/*     */     
/* 184 */     if (indexU1 == indexU2) {
/* 185 */       return position1;
/*     */     }
/*     */     
/* 188 */     class_2338 blockPos0 = line.get(indexU0);
/* 189 */     Vector3d position0 = new Vector3d(blockPos0.method_10263(), blockPos0.method_10264(), blockPos0.method_10260());
/* 190 */     class_2338 blockPos2 = line.get(indexU2);
/* 191 */     Vector3d position2 = new Vector3d(blockPos2.method_10263(), blockPos2.method_10264(), blockPos2.method_10260());
/* 192 */     class_2338 blockPos3 = line.get(indexU3);
/* 193 */     Vector3d position3 = new Vector3d(blockPos3.method_10263(), blockPos3.method_10264(), blockPos3.method_10260());
/*     */     
/* 195 */     return CatmullRomSpline.position(position0, position1, position2, position3, (float)remainderPartialU);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void surfaceCatmullRom(Vector3d pos00, Vector3d pos01, Vector3d pos10, Vector3d pos11, double u0, double u1, double v0, double v1, List<List<class_2338>> grid, TriIntConsumer consumer, Vector3d from, Vector3d to, int remainingSubdivisions) {
/* 200 */     if (remainingSubdivisions <= 0) {
/* 201 */       double maximumDistance = 0.0D;
/* 202 */       maximumDistance = Math.max(maximumDistance, pos00.distanceSquared((Vector3dc)pos01));
/* 203 */       maximumDistance = Math.max(maximumDistance, pos00.distanceSquared((Vector3dc)pos10));
/* 204 */       maximumDistance = Math.max(maximumDistance, pos00.distanceSquared((Vector3dc)pos11));
/* 205 */       maximumDistance = Math.max(maximumDistance, pos11.distanceSquared((Vector3dc)pos10));
/* 206 */       maximumDistance = Math.max(maximumDistance, pos11.distanceSquared((Vector3dc)pos01));
/* 207 */       maximumDistance = Math.max(maximumDistance, pos10.distanceSquared((Vector3dc)pos01));
/*     */       
/* 209 */       if (maximumDistance <= 4.0D) {
/* 210 */         Rasterization3D.dda(from.set((Vector3dc)pos00).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos01).add(0.5D, 0.5D, 0.5D), consumer);
/* 211 */         Rasterization3D.dda(from.set((Vector3dc)pos00).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos10).add(0.5D, 0.5D, 0.5D), consumer);
/* 212 */         Rasterization3D.dda(from.set((Vector3dc)pos00).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos11).add(0.5D, 0.5D, 0.5D), consumer);
/* 213 */         Rasterization3D.dda(from.set((Vector3dc)pos11).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos10).add(0.5D, 0.5D, 0.5D), consumer);
/* 214 */         Rasterization3D.dda(from.set((Vector3dc)pos11).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos01).add(0.5D, 0.5D, 0.5D), consumer);
/* 215 */         Rasterization3D.dda(from.set((Vector3dc)pos10).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos01).add(0.5D, 0.5D, 0.5D), consumer);
/*     */         return;
/*     */       } 
/*     */     } else {
/* 219 */       remainingSubdivisions--;
/*     */     } 
/*     */ 
/*     */     
/* 223 */     double midU = (u0 + u1) / 2.0D;
/* 224 */     double midV = (v0 + v1) / 2.0D;
/*     */     
/* 226 */     Vector3d zeroUMidV = catmullRom2D(u0, midV, grid);
/* 227 */     Vector3d midUZeroV = catmullRom2D(midU, v0, grid);
/* 228 */     Vector3d oneUMidV = catmullRom2D(u1, midV, grid);
/* 229 */     Vector3d midUoneV = catmullRom2D(midU, v1, grid);
/* 230 */     Vector3d midUmidV = catmullRom2D(midU, midV, grid);
/*     */     
/* 232 */     surfaceCatmullRom(pos00, zeroUMidV, midUZeroV, midUmidV, u0, midU, v0, midV, grid, consumer, from, to, remainingSubdivisions);
/* 233 */     surfaceCatmullRom(midUZeroV, midUmidV, pos10, oneUMidV, midU, u1, v0, midV, grid, consumer, from, to, remainingSubdivisions);
/* 234 */     surfaceCatmullRom(zeroUMidV, pos01, midUmidV, midUoneV, u0, midU, midV, v1, grid, consumer, from, to, remainingSubdivisions);
/* 235 */     surfaceCatmullRom(midUmidV, midUoneV, oneUMidV, pos11, midU, u1, midV, v1, grid, consumer, from, to, remainingSubdivisions);
/*     */   }
/*     */   
/*     */   public static void calculateFlat(List<List<class_2338>> grid, TriIntConsumer consumer) {
/* 239 */     Vector3d pos00 = flat2D(0.0D, 0.0D, grid);
/* 240 */     Vector3d pos01 = flat2D(0.0D, 1.0D, grid);
/* 241 */     Vector3d pos10 = flat2D(1.0D, 0.0D, grid);
/* 242 */     Vector3d pos11 = flat2D(1.0D, 1.0D, grid);
/*     */     
/* 244 */     int remainingSubdivisions = calculateMinSubdivisionCount(grid);
/* 245 */     surfaceFlat(pos00, pos01, pos10, pos11, 0.0D, 1.0D, 0.0D, 1.0D, grid, consumer, new Vector3d(), new Vector3d(), remainingSubdivisions);
/*     */   }
/*     */   
/*     */   private static Vector3d flat2D(double u, double v, List<List<class_2338>> grid) {
/* 249 */     double partialV = v * (grid.size() - 1);
/*     */     
/* 251 */     int floorPartialV = (int)partialV;
/* 252 */     double remainderPartialV = partialV - floorPartialV;
/*     */     
/* 254 */     int indexV1 = floorPartialV;
/* 255 */     int indexV2 = Math.min(grid.size() - 1, floorPartialV + 1);
/*     */     
/* 257 */     if (indexV1 == indexV2) {
/* 258 */       return flat1D(u, grid.get(indexV1));
/*     */     }
/*     */     
/* 261 */     Vector3d position1 = flat1D(u, grid.get(indexV1));
/* 262 */     Vector3d position2 = flat1D(u, grid.get(indexV2));
/*     */     
/* 264 */     return position1.lerp((Vector3dc)position2, (float)remainderPartialV);
/*     */   }
/*     */   
/*     */   private static Vector3d flat1D(double u, List<class_2338> line) {
/* 268 */     double partialU = u * (line.size() - 1);
/*     */     
/* 270 */     int floorPartialU = (int)partialU;
/* 271 */     double remainderPartialU = partialU - floorPartialU;
/*     */     
/* 273 */     int indexU1 = floorPartialU;
/* 274 */     int indexU2 = Math.min(line.size() - 1, floorPartialU + 1);
/*     */     
/* 276 */     class_2338 blockPos1 = line.get(indexU1);
/* 277 */     Vector3d position1 = new Vector3d(blockPos1.method_10263(), blockPos1.method_10264(), blockPos1.method_10260());
/*     */     
/* 279 */     if (indexU1 == indexU2) {
/* 280 */       return position1;
/*     */     }
/*     */     
/* 283 */     class_2338 blockPos2 = line.get(indexU2);
/* 284 */     Vector3d position2 = new Vector3d(blockPos2.method_10263(), blockPos2.method_10264(), blockPos2.method_10260());
/*     */     
/* 286 */     return position1.lerp((Vector3dc)position2, (float)remainderPartialU);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void surfaceFlat(Vector3d pos00, Vector3d pos01, Vector3d pos10, Vector3d pos11, double u0, double u1, double v0, double v1, List<List<class_2338>> grid, TriIntConsumer consumer, Vector3d from, Vector3d to, int remainingSubdivisions) {
/* 291 */     if (remainingSubdivisions <= 0) {
/* 292 */       double maximumDistance = 0.0D;
/* 293 */       maximumDistance = Math.max(maximumDistance, pos00.distanceSquared((Vector3dc)pos01));
/* 294 */       maximumDistance = Math.max(maximumDistance, pos00.distanceSquared((Vector3dc)pos10));
/* 295 */       maximumDistance = Math.max(maximumDistance, pos00.distanceSquared((Vector3dc)pos11));
/* 296 */       maximumDistance = Math.max(maximumDistance, pos11.distanceSquared((Vector3dc)pos10));
/* 297 */       maximumDistance = Math.max(maximumDistance, pos11.distanceSquared((Vector3dc)pos01));
/* 298 */       maximumDistance = Math.max(maximumDistance, pos10.distanceSquared((Vector3dc)pos01));
/*     */       
/* 300 */       if (maximumDistance <= 4.0D) {
/* 301 */         Rasterization3D.dda(from.set((Vector3dc)pos00).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos01).add(0.5D, 0.5D, 0.5D), consumer);
/* 302 */         Rasterization3D.dda(from.set((Vector3dc)pos00).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos10).add(0.5D, 0.5D, 0.5D), consumer);
/* 303 */         Rasterization3D.dda(from.set((Vector3dc)pos00).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos11).add(0.5D, 0.5D, 0.5D), consumer);
/* 304 */         Rasterization3D.dda(from.set((Vector3dc)pos11).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos10).add(0.5D, 0.5D, 0.5D), consumer);
/* 305 */         Rasterization3D.dda(from.set((Vector3dc)pos11).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos01).add(0.5D, 0.5D, 0.5D), consumer);
/* 306 */         Rasterization3D.dda(from.set((Vector3dc)pos10).add(0.5D, 0.5D, 0.5D), to.set((Vector3dc)pos01).add(0.5D, 0.5D, 0.5D), consumer);
/*     */         return;
/*     */       } 
/*     */     } else {
/* 310 */       remainingSubdivisions--;
/*     */     } 
/*     */ 
/*     */     
/* 314 */     double midU = (u0 + u1) / 2.0D;
/* 315 */     double midV = (v0 + v1) / 2.0D;
/*     */     
/* 317 */     Vector3d zeroUMidV = flat2D(u0, midV, grid);
/* 318 */     Vector3d midUZeroV = flat2D(midU, v0, grid);
/* 319 */     Vector3d oneUMidV = flat2D(u1, midV, grid);
/* 320 */     Vector3d midUoneV = flat2D(midU, v1, grid);
/* 321 */     Vector3d midUmidV = flat2D(midU, midV, grid);
/*     */     
/* 323 */     surfaceFlat(pos00, zeroUMidV, midUZeroV, midUmidV, u0, midU, v0, midV, grid, consumer, from, to, remainingSubdivisions);
/* 324 */     surfaceFlat(midUZeroV, midUmidV, pos10, oneUMidV, midU, u1, v0, midV, grid, consumer, from, to, remainingSubdivisions);
/* 325 */     surfaceFlat(zeroUMidV, pos01, midUmidV, midUoneV, u0, midU, midV, v1, grid, consumer, from, to, remainingSubdivisions);
/* 326 */     surfaceFlat(midUmidV, midUoneV, oneUMidV, pos11, midU, u1, midV, v1, grid, consumer, from, to, remainingSubdivisions);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\modelling\GridSurface.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */