/*    */ package com.mortennobel.imagescaling;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ResampleFilters
/*    */ {
/* 10 */   private static BellFilter bellFilter = new BellFilter();
/* 11 */   private static BiCubicFilter biCubicFilter = new BiCubicFilter();
/* 12 */   private static BiCubicHighFreqResponse biCubicHighFreqResponse = new BiCubicHighFreqResponse();
/* 13 */   private static BoxFilter boxFilter = new BoxFilter();
/* 14 */   private static BSplineFilter bSplineFilter = new BSplineFilter();
/* 15 */   private static HermiteFilter hermiteFilter = new HermiteFilter();
/* 16 */   private static Lanczos3Filter lanczos3Filter = new Lanczos3Filter();
/* 17 */   private static MitchellFilter mitchellFilter = new MitchellFilter();
/* 18 */   private static TriangleFilter triangleFilter = new TriangleFilter();
/*    */   
/*    */   public static ResampleFilter getBellFilter() {
/* 21 */     return bellFilter;
/*    */   }
/*    */   
/*    */   public static ResampleFilter getBiCubicFilter() {
/* 25 */     return biCubicFilter;
/*    */   }
/*    */   
/*    */   public static ResampleFilter getBiCubicHighFreqResponse() {
/* 29 */     return biCubicHighFreqResponse;
/*    */   }
/*    */   
/*    */   public static ResampleFilter getBoxFilter() {
/* 33 */     return boxFilter;
/*    */   }
/*    */   
/*    */   public static ResampleFilter getBSplineFilter() {
/* 37 */     return bSplineFilter;
/*    */   }
/*    */   
/*    */   public static ResampleFilter getHermiteFilter() {
/* 41 */     return hermiteFilter;
/*    */   }
/*    */   
/*    */   public static ResampleFilter getLanczos3Filter() {
/* 45 */     return lanczos3Filter;
/*    */   }
/*    */   
/*    */   public static ResampleFilter getMitchellFilter() {
/* 49 */     return mitchellFilter;
/*    */   }
/*    */   
/*    */   public static ResampleFilter getTriangleFilter() {
/* 53 */     return triangleFilter;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\ResampleFilters.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */