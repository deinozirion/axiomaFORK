/*     */ package imgui.extension.implot;
/*     */ 
/*     */ import imgui.ImVec2;
/*     */ import imgui.binding.ImGuiStructDestroyable;
/*     */ 
/*     */ public final class ImPlotLimits extends ImGuiStructDestroyable {
/*     */   public ImPlotLimits(long ptr) {
/*   8 */     super(ptr);
/*     */   }
/*     */   
/*     */   public ImPlotLimits() {
/*  12 */     this(0.0D, 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */   
/*     */   public ImPlotLimits(double xMin, double xMax, double yMin, double yMax) {
/*  16 */     this(0L);
/*  17 */     this.ptr = create(xMin, xMax, yMin, yMax);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected native long create();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected native long create(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(ImPlotPoint plotPoint) {
/*  37 */     return contains(plotPoint.getX(), plotPoint.getY());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native boolean contains(double paramDouble1, double paramDouble2);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 minVec() {
/*  48 */     ImPlotPoint val = min();
/*  49 */     ImVec2 vec = new ImVec2((float)val.getX(), (float)val.getY());
/*  50 */     val.destroy();
/*  51 */     return vec;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImPlotPoint min() {
/*  58 */     return new ImPlotPoint(nMin());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nMin();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImPlotPoint max() {
/*  70 */     return new ImPlotPoint(nMax());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 maxVec() {
/*  77 */     ImPlotPoint val = max();
/*  78 */     ImVec2 vec = new ImVec2((float)val.getX(), (float)val.getY());
/*  79 */     val.destroy();
/*  80 */     return vec;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private native long nMax();
/*     */ 
/*     */   
/*     */   public ImPlotRange getX() {
/*  89 */     return new ImPlotRange(nGetX(this.ptr));
/*     */   }
/*     */ 
/*     */   
/*     */   private native long nGetX(long paramLong);
/*     */ 
/*     */   
/*     */   public ImPlotRange getY() {
/*  97 */     return new ImPlotRange(nGetY(this.ptr));
/*     */   }
/*     */ 
/*     */   
/*     */   private native long nGetY(long paramLong);
/*     */ 
/*     */   
/*     */   public void setX(ImPlotRange value) {
/* 105 */     nSetX(value.ptr);
/*     */   }
/*     */ 
/*     */   
/*     */   private native void nSetX(long paramLong);
/*     */ 
/*     */   
/*     */   public void setY(ImPlotRange value) {
/* 113 */     nSetY(value.ptr);
/*     */   }
/*     */   
/*     */   private native void nSetY(long paramLong);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\implot\ImPlotLimits.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */