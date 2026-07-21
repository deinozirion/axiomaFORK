/*    */ package com.moulberry.axiom.operations;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.Selection;
/*    */ import com.moulberry.axiom.collections.Position2FloatMap;
/*    */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*    */ import com.moulberry.axiom.utils.GaussianBlurTable;
/*    */ import de.articdive.jnoise.generators.noise_parameters.fade_functions.FadeFunction;
/*    */ import de.articdive.jnoise.generators.noise_parameters.interpolation.Interpolation;
/*    */ import de.articdive.jnoise.pipeline.JNoise;
/*    */ import java.util.concurrent.ThreadLocalRandom;
/*    */ 
/*    */ 
/*    */ public class DistortSelection
/*    */ {
/*    */   public static void distort(float noiseRadius, float stddev) {
/* 17 */     Selection.modify(region -> {
/*    */           GaussianBlurTable blurTable = new GaussianBlurTable(Math.max(1.0F, stddev), 0.01F);
/*    */           Position2FloatMap map = new Position2FloatMap();
/*    */           blurTable.applyBlur(region.unsafeGetPositionSet(), map);
/*    */           JNoise noise = JNoise.newBuilder().scale((0.617F / noiseRadius)).perlin(ThreadLocalRandom.current().nextLong(), Interpolation.QUADRATIC, FadeFunction.NONE).build();
/*    */           ChunkedBooleanRegion newRegion = new ChunkedBooleanRegion();
/*    */           map.forEachEntry(());
/*    */           return newRegion;
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void smooth(float stddev, float threshold) {
/* 43 */     Selection.modify(region -> {
/*    */           GaussianBlurTable blurTable = new GaussianBlurTable(Math.max(1.0F, stddev), 0.01F);
/*    */           if (blurTable.isSingleValued())
/*    */             return region; 
/*    */           float[] table = blurTable.getTable();
/*    */           int radius = table.length / 2;
/*    */           if (radius == 0)
/*    */             throw new FaultyImplementationError(); 
/*    */           Position2FloatMap smoothedX = new Position2FloatMap();
/*    */           region.forEach(());
/*    */           Position2FloatMap smoothedZ = new Position2FloatMap();
/*    */           smoothedX.forEachEntry(());
/*    */           Position2FloatMap output = new Position2FloatMap();
/*    */           ChunkedBooleanRegion newRegion = new ChunkedBooleanRegion();
/*    */           smoothedZ.forEachEntry(());
/*    */           return newRegion;
/*    */         });
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\DistortSelection.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */