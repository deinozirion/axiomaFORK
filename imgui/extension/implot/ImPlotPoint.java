/*    */ package imgui.extension.implot;
/*    */ 
/*    */ import imgui.ImVec2;
/*    */ import imgui.binding.ImGuiStructDestroyable;
/*    */ 
/*    */ public final class ImPlotPoint extends ImGuiStructDestroyable {
/*    */   public ImPlotPoint(long ptr) {
/*  8 */     super(ptr);
/*    */   }
/*    */   
/*    */   public ImPlotPoint() {
/* 12 */     this(0.0D, 0.0D);
/*    */   }
/*    */   
/*    */   public ImPlotPoint(ImVec2 vec) {
/* 16 */     this(vec.x, vec.y);
/*    */   }
/*    */   
/*    */   public ImPlotPoint(double x, double y) {
/* 20 */     this(0L);
/* 21 */     this.ptr = create(x, y);
/*    */   }
/*    */   
/*    */   protected native long create();
/*    */   
/*    */   protected native long create(double paramDouble1, double paramDouble2);
/*    */   
/*    */   public native double getX();
/*    */   
/*    */   public native double getY();
/*    */   
/*    */   public native void setX(double paramDouble);
/*    */   
/*    */   public native void setY(double paramDouble);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\implot\ImPlotPoint.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */