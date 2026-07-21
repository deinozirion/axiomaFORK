/*   */ package imgui.extension.imnodes;
/*   */ 
/*   */ import imgui.ImVec2;
/*   */ import imgui.binding.ImGuiStruct;
/*   */ 
/*   */ public final class ImNodesStyle extends ImGuiStruct {
/*   */   public ImNodesStyle(long ptr) {
/* 8 */     super(ptr);
/*   */   }
/*   */   
/*   */   public native float getGridSpacing();
/*   */   
/*   */   public native void setGridSpacing(float paramFloat);
/*   */   
/*   */   public native float getNodeCornerRounding();
/*   */   
/*   */   public native void setNodeCornerRounding(float paramFloat);
/*   */   
/*   */   public native void getNodePadding(ImVec2 paramImVec2);
/*   */   
/*   */   public native void setNodePadding(float paramFloat1, float paramFloat2);
/*   */   
/*   */   public native float getNodeBorderThickness();
/*   */   
/*   */   public native void setNodeBorderThickness(float paramFloat);
/*   */   
/*   */   public native float getLinkThickness();
/*   */   
/*   */   public native void setLinkThickness(float paramFloat);
/*   */   
/*   */   public native float getLinkLineSegmentsPerLength();
/*   */   
/*   */   public native void setLinkLineSegmentsPerLength(float paramFloat);
/*   */   
/*   */   public native float getLinkHoverDistance();
/*   */   
/*   */   public native void setLinkHoverDistance(float paramFloat);
/*   */   
/*   */   public native float getPinCircleRadius();
/*   */   
/*   */   public native void setPinCircleRadius(float paramFloat);
/*   */   
/*   */   public native float getPinQuadSideLength();
/*   */   
/*   */   public native void setPinQuadSideLength(float paramFloat);
/*   */   
/*   */   public native float getPinTriangleSideLength();
/*   */   
/*   */   public native void setPinTriangleSideLength(float paramFloat);
/*   */   
/*   */   public native float getPinLineThickness();
/*   */   
/*   */   public native void setPinLineThickness(float paramFloat);
/*   */   
/*   */   public native float getPinHoverRadius();
/*   */   
/*   */   public native void setPinHoverRadius(float paramFloat);
/*   */   
/*   */   public native float getPinOffset();
/*   */   
/*   */   public native void setPinOffset(float paramFloat);
/*   */   
/*   */   public native void getMiniMapPadding(ImVec2 paramImVec2);
/*   */   
/*   */   public native void setMiniMapPadding(float paramFloat1, float paramFloat2);
/*   */   
/*   */   public native ImVec2 getMiniMapOffset(ImVec2 paramImVec2);
/*   */   
/*   */   public native void setMiniMapOffset(float paramFloat1, float paramFloat2);
/*   */   
/*   */   public native int getFlags();
/*   */   
/*   */   public native void setFlags(int paramInt);
/*   */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\imnodes\ImNodesStyle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */