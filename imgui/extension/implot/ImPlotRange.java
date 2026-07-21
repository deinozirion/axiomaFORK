/*    */ package imgui.extension.implot;
/*    */ 
/*    */ import imgui.binding.ImGuiStructDestroyable;
/*    */ 
/*    */ public final class ImPlotRange extends ImGuiStructDestroyable {
/*    */   public ImPlotRange(long ptr) {
/*  7 */     super(ptr);
/*    */   }
/*    */   
/*    */   public ImPlotRange() {
/* 11 */     this(0.0D, 0.0D);
/*    */   }
/*    */   
/*    */   public ImPlotRange(double min, double max) {
/* 15 */     this(0L);
/* 16 */     this.ptr = create(min, max);
/*    */   }
/*    */   
/*    */   protected native long create();
/*    */   
/*    */   protected native long create(double paramDouble1, double paramDouble2);
/*    */   
/*    */   public native boolean contains(double paramDouble);
/*    */   
/*    */   public native double size();
/*    */   
/*    */   public native double getMin();
/*    */   
/*    */   public native double getMax();
/*    */   
/*    */   public native void setMin(double paramDouble);
/*    */   
/*    */   public native void nSetMax(double paramDouble);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\implot\ImPlotRange.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */