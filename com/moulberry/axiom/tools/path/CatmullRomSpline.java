/*     */ package com.moulberry.axiom.tools.path;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.floats.FloatArrayList;
/*     */ import it.unimi.dsi.fastutil.floats.FloatList;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.joml.Vector3d;
/*     */ import org.joml.Vector3dc;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector3fc;
/*     */ import org.joml.Vector4f;
/*     */ 
/*     */ public class CatmullRomSpline {
/*     */   private static float tj(float ti, Vector3f p1, Vector3f p2, float alpha) {
/*  15 */     float dx = p2.x - p1.x;
/*  16 */     float dy = p2.y - p1.y;
/*  17 */     float dz = p2.z - p1.z;
/*  18 */     return (float)Math.pow(Math.sqrt((dx * dx + dy * dy + dz * dz)), alpha) + ti;
/*     */   }
/*     */   
/*     */   private static FloatList linspace(float t1, float t2, int points) {
/*  22 */     FloatArrayList floatArrayList = new FloatArrayList(points);
/*     */     
/*  24 */     float delta = t2 - t1;
/*     */     
/*  26 */     for (int i = 0; i < points; i++) {
/*  27 */       floatArrayList.add(t1 + delta * i / (points - 1));
/*     */     }
/*     */     
/*  30 */     return (FloatList)floatArrayList;
/*     */   }
/*     */   
/*     */   private static List<Vector3f> catmullInterp(FloatList list, Vector3f p1, Vector3f p2, float t1, float t0) {
/*  34 */     List<Vector3f> newList = new ArrayList<>();
/*  35 */     for (int i = 0; i < list.size(); i++) {
/*  36 */       float t = list.getFloat(i);
/*     */       
/*  38 */       Vector3f p1_2 = p1.mul((t1 - t) / (t1 - t0), new Vector3f());
/*  39 */       Vector3f p2_2 = p2.mul((t - t0) / (t1 - t0), new Vector3f());
/*     */       
/*  41 */       newList.add(p1_2.add((Vector3fc)p2_2));
/*     */     } 
/*  43 */     return newList;
/*     */   }
/*     */   
/*     */   private static List<Vector3f> catmullInterp(FloatList list, List<Vector3f> p1, List<Vector3f> p2, float t1, float t0) {
/*  47 */     List<Vector3f> newList = new ArrayList<>();
/*  48 */     for (int i = 0; i < list.size(); i++) {
/*  49 */       float t = list.getFloat(i);
/*     */       
/*  51 */       Vector3f p1_2 = ((Vector3f)p1.get(i)).mul((t1 - t) / (t1 - t0), new Vector3f());
/*  52 */       Vector3f p2_2 = ((Vector3f)p2.get(i)).mul((t - t0) / (t1 - t0), new Vector3f());
/*     */       
/*  54 */       newList.add(p1_2.add((Vector3fc)p2_2));
/*     */     } 
/*  56 */     return newList;
/*     */   }
/*     */   
/*     */   public static List<Vector3f> createCatmullRomSpline(Vector3f p1, Vector3f p2, Vector3f p3, Vector3f p4, int pointNum, float alpha) {
/*  60 */     float t0 = 0.0F;
/*  61 */     float t1 = tj(t0, p1, p2, alpha);
/*  62 */     float t2 = tj(t1, p2, p3, alpha);
/*  63 */     float t3 = tj(t2, p3, p4, alpha);
/*     */     
/*  65 */     FloatList points = linspace(t1, t2, pointNum);
/*     */     
/*  67 */     List<Vector3f> A1 = catmullInterp(points, p1, p2, t1, t0);
/*  68 */     List<Vector3f> A2 = catmullInterp(points, p2, p3, t2, t1);
/*  69 */     List<Vector3f> A3 = catmullInterp(points, p3, p4, t3, t2);
/*     */     
/*  71 */     List<Vector3f> B1 = catmullInterp(points, A1, A2, t2, t0);
/*  72 */     List<Vector3f> B2 = catmullInterp(points, A2, A3, t3, t1);
/*     */     
/*  74 */     List<Vector3f> C = catmullInterp(points, B1, B2, t2, t1);
/*  75 */     return C;
/*     */   }
/*     */   
/*     */   public static List<Vector4f> createCatmullRomSplineWithPartial(Vector3f p1, Vector3f p2, Vector3f p3, Vector3f p4, int pointNum, float alpha) {
/*  79 */     float t0 = 0.0F;
/*  80 */     float t1 = tj(t0, p1, p2, alpha);
/*  81 */     float t2 = tj(t1, p2, p3, alpha);
/*  82 */     float t3 = tj(t2, p3, p4, alpha);
/*     */     
/*  84 */     FloatList points = linspace(t1, t2, pointNum);
/*     */     
/*  86 */     List<Vector3f> A1 = catmullInterp(points, p1, p2, t1, t0);
/*  87 */     List<Vector3f> A2 = catmullInterp(points, p2, p3, t2, t1);
/*  88 */     List<Vector3f> A3 = catmullInterp(points, p3, p4, t3, t2);
/*     */     
/*  90 */     List<Vector3f> B1 = catmullInterp(points, A1, A2, t2, t0);
/*  91 */     List<Vector3f> B2 = catmullInterp(points, A2, A3, t3, t1);
/*     */     
/*  93 */     List<Vector3f> C = catmullInterp(points, B1, B2, t2, t1);
/*     */     
/*  95 */     List<Vector4f> result = new ArrayList<>();
/*  96 */     for (int i = 0; i < C.size(); i++) {
/*  97 */       Vector3f vector3f = C.get(i);
/*  98 */       result.add(new Vector4f(vector3f.x, vector3f.y, vector3f.z, points.getFloat(i) - 1.0F));
/*     */     } 
/* 100 */     return result;
/*     */   }
/*     */   
/*     */   private static double positionCentripetalTj(Vector3d p1, Vector3d p2) {
/* 104 */     double dx = p2.x - p1.x;
/* 105 */     double dy = p2.y - p1.y;
/* 106 */     double dz = p2.z - p1.z;
/* 107 */     return Math.pow(dx * dx + dy * dy + dz * dz, 0.25D);
/*     */   }
/*     */   public static Vector3d position(Vector3d p0, Vector3d p1, Vector3d p2, Vector3d p3, float amount) {
/*     */     Vector3d a1, a2, a3, b1, b2;
/* 111 */     double tj1 = positionCentripetalTj(p0, p1);
/* 112 */     double tj2 = positionCentripetalTj(p1, p2);
/* 113 */     double tj3 = positionCentripetalTj(p2, p3);
/*     */     
/* 115 */     double t0 = 0.0D;
/* 116 */     double t1 = t0 + tj1;
/* 117 */     double t2 = t1 + tj2;
/* 118 */     double t3 = t2 + tj3;
/*     */     
/* 120 */     double t = t1 + (t2 - t1) * amount;
/*     */ 
/*     */     
/* 123 */     if (t0 == t1) {
/* 124 */       a1 = p0.lerp((Vector3dc)p1, 0.5D, new Vector3d());
/*     */     } else {
/* 126 */       a1 = p0.lerp((Vector3dc)p1, (t - t0) / (t1 - t0), new Vector3d());
/*     */     } 
/*     */ 
/*     */     
/* 130 */     if (t1 == t2) {
/* 131 */       a2 = p1.lerp((Vector3dc)p2, 0.5D, new Vector3d());
/*     */     } else {
/* 133 */       a2 = p1.lerp((Vector3dc)p2, (t - t1) / (t2 - t1), new Vector3d());
/*     */     } 
/*     */ 
/*     */     
/* 137 */     if (t2 == t3) {
/* 138 */       a3 = p2.lerp((Vector3dc)p3, 0.5D, new Vector3d());
/*     */     } else {
/* 140 */       a3 = p2.lerp((Vector3dc)p3, (t - t2) / (t3 - t2), new Vector3d());
/*     */     } 
/*     */ 
/*     */     
/* 144 */     if (t0 == t2) {
/* 145 */       b1 = a1.lerp((Vector3dc)a2, 0.5D, new Vector3d());
/*     */     } else {
/* 147 */       b1 = a1.lerp((Vector3dc)a2, (t - t0) / (t2 - t0), new Vector3d());
/*     */     } 
/*     */ 
/*     */     
/* 151 */     if (t1 == t3) {
/* 152 */       b2 = a2.lerp((Vector3dc)a3, 0.5D, new Vector3d());
/*     */     } else {
/* 154 */       b2 = a2.lerp((Vector3dc)a3, (t - t1) / (t3 - t1), new Vector3d());
/*     */     } 
/*     */     
/* 157 */     if (t1 == t2) {
/* 158 */       return b1.lerp((Vector3dc)b2, 0.5D, new Vector3d());
/*     */     }
/* 160 */     return b1.lerp((Vector3dc)b2, (t - t1) / (t2 - t1), new Vector3d());
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\path\CatmullRomSpline.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */