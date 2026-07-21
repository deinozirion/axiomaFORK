/*    */ package imgui.extension.memedit;
/*    */ 
/*    */ import imgui.binding.ImGuiStructDestroyable;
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
/*    */ public final class MemoryEditor
/*    */   extends ImGuiStructDestroyable
/*    */ {
/*    */   public MemoryEditor() {}
/*    */   
/*    */   public MemoryEditor(long ptr) {
/* 22 */     super(ptr);
/*    */   }
/*    */ 
/*    */   
/*    */   protected long create() {
/* 27 */     return nCreate();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private native long nCreate();
/*    */ 
/*    */   
/*    */   public native void gotoAddrAndHighlight(long paramLong1, long paramLong2);
/*    */ 
/*    */   
/*    */   public void calcSizes(MemoryEditorSizes s, long memSize, long baseDisplayAddr) {
/* 39 */     nCalcSizes(s.ptr, memSize, baseDisplayAddr);
/*    */   }
/*    */ 
/*    */   
/*    */   public native void nCalcSizes(long paramLong1, long paramLong2, long paramLong3);
/*    */ 
/*    */   
/*    */   public void drawWindow(String title, long memData, long memSize) {
/* 47 */     drawWindow(title, memData, memSize, 0L);
/*    */   }
/*    */ 
/*    */   
/*    */   public native void drawWindow(String paramString, long paramLong1, long paramLong2, long paramLong3);
/*    */ 
/*    */   
/*    */   public void drawContents(long memData, long memSize) {
/* 55 */     drawContents(memData, memSize, 0L);
/*    */   }
/*    */ 
/*    */   
/*    */   public native void drawContents(long paramLong1, long paramLong2, long paramLong3);
/*    */ 
/*    */   
/*    */   public void drawOptionsLine(MemoryEditorSizes s, long memData, long memSize, long baseDisplayAddr) {
/* 63 */     nDrawOptionsLine(s.ptr, memData, memSize, baseDisplayAddr);
/*    */   }
/*    */ 
/*    */   
/*    */   public native void nDrawOptionsLine(long paramLong1, long paramLong2, long paramLong3, long paramLong4);
/*    */ 
/*    */   
/*    */   public void drawPreviewLine(MemoryEditorSizes s, long memDataVoid, long memSize, long baseDisplayAddr) {
/* 71 */     nDrawPreviewLine(s.ptr, memDataVoid, memSize, baseDisplayAddr);
/*    */   }
/*    */   
/*    */   public native void nDrawPreviewLine(long paramLong1, long paramLong2, long paramLong3, long paramLong4);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\memedit\MemoryEditor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */