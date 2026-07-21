/*     */ package imgui.extension.nodeditor;
/*     */ 
/*     */ import imgui.ImVec2;
/*     */ import imgui.ImVec4;
/*     */ import imgui.binding.ImGuiStruct;
/*     */ 
/*     */ public final class NodeEditorStyle
/*     */   extends ImGuiStruct {
/*     */   public NodeEditorStyle(long ptr) {
/*  10 */     super(ptr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec4 getNodePadding() {
/*  22 */     ImVec4 value = new ImVec4();
/*  23 */     getNodePadding(value);
/*  24 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getNodePadding(ImVec4 paramImVec4);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setNodePadding(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getNodeRounding();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setNodeRounding(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getNodeBorderWidth();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setNodeBorderWidth(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getHoveredNodeBorderWidth();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setHoveredNodeBorderWidth(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getSelectedNodeBorderWidth();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setSelectedNodeBorderWidth(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPinRounding();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPinRounding(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPinBorderWidth();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPinBorderWidth(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getLinkStrength();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setLinkStrength(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getSourceDirection() {
/*  96 */     ImVec2 value = new ImVec2();
/*  97 */     getSourceDirection(value);
/*  98 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getSourceDirection(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getSourceDirectionX();
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getSourceDirectionY();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setSourceDirection(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getTargetDirection() {
/* 119 */     ImVec2 value = new ImVec2();
/* 120 */     getTargetDirection(value);
/* 121 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getTargetDirection(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getTargetDirectionX();
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getTargetDirectionY();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setTargetDirection(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getScrollDuration();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setScrollDuration(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getFlowMarkerDistance();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setFlowMarkerDistance(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getFlowSpeed();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setFlowSpeed(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getFlowDuration();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setFlowDuration(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec2 getPivotAlignment() {
/* 175 */     ImVec2 value = new ImVec2();
/* 176 */     getPivotAlignment(value);
/* 177 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getPivotAlignment(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPivotAlignmentX();
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPivotAlignmentY();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPivotAlignment(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getPivotSize() {
/* 198 */     ImVec2 value = new ImVec2();
/* 199 */     getPivotSize(value);
/* 200 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getPivotSize(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPivotSizeX();
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPivotSizeY();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPivotSize(float paramFloat1, float paramFloat2);
/*     */ 
/*     */   
/*     */   public ImVec2 getPivotScale() {
/* 221 */     ImVec2 value = new ImVec2();
/* 222 */     getPivotScale(value);
/* 223 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getPivotScale(ImVec2 paramImVec2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPivotScaleX();
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPivotScaleY();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPivotScale(float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPinCorners();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPinCorners(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPinRadius();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPinRadius(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPinArrowSize();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPinArrowSize(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getPinArrowWidth();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setPinArrowWidth(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getGroupRounding();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setGroupRounding(float paramFloat);
/*     */ 
/*     */ 
/*     */   
/*     */   public native float getGroupBorderWidth();
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setGroupBorderWidth(float paramFloat);
/*     */ 
/*     */   
/*     */   public float[][] getColors() {
/* 292 */     float[][] colors = new float[18][4];
/* 293 */     getColors(colors);
/* 294 */     return colors;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void getColors(float[][] paramArrayOffloat);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public native void setColors(float[][] paramArrayOffloat);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec4 getColor(int styleColor) {
/* 331 */     ImVec4 value = new ImVec4();
/* 332 */     getColor(styleColor, value);
/* 333 */     return value;
/*     */   }
/*     */   
/*     */   public native void getColor(int paramInt, ImVec4 paramImVec4);
/*     */   
/*     */   public native void setColor(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */   
/*     */   public native void setColor(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5);
/*     */   
/*     */   public native void setColor(int paramInt1, int paramInt2);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\extension\nodeditor\NodeEditorStyle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */