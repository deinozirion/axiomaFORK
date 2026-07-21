/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import com.jhlabs.math.Function2D;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MapFilter
/*    */   extends TransformFilter
/*    */ {
/*    */   private Function2D xMapFunction;
/*    */   private Function2D yMapFunction;
/*    */   
/*    */   public void setXMapFunction(Function2D xMapFunction) {
/* 32 */     this.xMapFunction = xMapFunction;
/*    */   }
/*    */   
/*    */   public Function2D getXMapFunction() {
/* 36 */     return this.xMapFunction;
/*    */   }
/*    */   
/*    */   public void setYMapFunction(Function2D yMapFunction) {
/* 40 */     this.yMapFunction = yMapFunction;
/*    */   }
/*    */   
/*    */   public Function2D getYMapFunction() {
/* 44 */     return this.yMapFunction;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void transformInverse(int x, int y, float[] out) {
/* 49 */     float xMap = this.xMapFunction.evaluate(x, y);
/* 50 */     float yMap = this.yMapFunction.evaluate(x, y);
/* 51 */     out[0] = xMap * this.transformedSpace.width;
/* 52 */     out[1] = yMap * this.transformedSpace.height;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 56 */     return "Distort/Map Coordinates...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\MapFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */