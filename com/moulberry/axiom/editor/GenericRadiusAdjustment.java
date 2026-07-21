/*     */ package com.moulberry.axiom.editor;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import imgui.ImDrawList;
/*     */ import imgui.ImGui;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3532;
/*     */ 
/*     */ public class GenericRadiusAdjustment
/*     */ {
/*  13 */   private int radius = 0;
/*  14 */   private int height = 0;
/*     */   
/*     */   private final int maxRadius;
/*  17 */   private float baseRadiusAdjustment = 0.0F;
/*  18 */   private float baseHeightAdjustment = 0.0F;
/*  19 */   private float distance = 16.0F;
/*     */   
/*     */   public GenericRadiusAdjustment(int maxRadius) {
/*  22 */     this.maxRadius = maxRadius;
/*     */   }
/*     */   
/*     */   public boolean initiateAdjustment(int radius, int height) {
/*  26 */     RayCaster.RaycastResult result = Tool.raycastBlock();
/*  27 */     if (result == null) return false;
/*     */     
/*  29 */     float raycastDistance = (float)result.getLocation().method_1022((class_310.method_1551()).field_1724.method_33571());
/*  30 */     initiateAdjustment(radius, height, raycastDistance);
/*  31 */     return true;
/*     */   }
/*     */   
/*     */   public void initiateAdjustment(int radius, int height, float distance) {
/*  35 */     this.radius = radius;
/*  36 */     this.height = height;
/*     */     
/*  38 */     float m11 = EditorUI.lastProjectionMatrix.m11();
/*  39 */     this.baseRadiusAdjustment = this.radius / distance / 2.0F * m11 * ImGui.getMainViewport().getSizeY();
/*  40 */     if (height >= 0) {
/*  41 */       this.baseHeightAdjustment = this.height / distance / 2.0F * m11 * ImGui.getMainViewport().getSizeY();
/*     */       
/*  43 */       float r = this.baseRadiusAdjustment;
/*  44 */       float h = this.baseHeightAdjustment;
/*     */       
/*  46 */       if (r > h) {
/*  47 */         this.baseHeightAdjustment = r / (float)Math.sqrt((r / h * r / h + 1.0F));
/*  48 */         this.baseRadiusAdjustment = (float)Math.sqrt((r * r - this.baseHeightAdjustment * this.baseHeightAdjustment));
/*     */       } else {
/*  50 */         this.baseRadiusAdjustment = h / (float)Math.sqrt((h / r * h / r + 1.0F));
/*  51 */         this.baseHeightAdjustment = (float)Math.sqrt((h * h - this.baseRadiusAdjustment * this.baseRadiusAdjustment));
/*     */       } 
/*     */     } else {
/*  54 */       this.baseHeightAdjustment = 0.0F;
/*     */     } 
/*     */     
/*  57 */     this.distance = distance;
/*     */   }
/*     */   public static final class Result extends Record { private final class_241 mouseDelta; private final int radius; private final int height; private final boolean changed;
/*  60 */     public Result(class_241 mouseDelta, int radius, int height, boolean changed) { this.mouseDelta = mouseDelta; this.radius = radius; this.height = height; this.changed = changed; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/GenericRadiusAdjustment$Result;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #60	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  60 */       //   0	7	0	this	Lcom/moulberry/axiom/editor/GenericRadiusAdjustment$Result; } public class_241 mouseDelta() { return this.mouseDelta; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/GenericRadiusAdjustment$Result;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #60	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  60 */       //   0	7	0	this	Lcom/moulberry/axiom/editor/GenericRadiusAdjustment$Result; } public int radius() { return this.radius; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/GenericRadiusAdjustment$Result;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #60	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/GenericRadiusAdjustment$Result;
/*  60 */       //   0	8	1	o	Ljava/lang/Object; } public int height() { return this.height; } public boolean changed() { return this.changed; }
/*     */      } public Result renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/*     */     int newRadius, newHeight;
/*  63 */     float deltaX = mouseDelta.field_1343 + this.baseRadiusAdjustment;
/*  64 */     float deltaY = mouseDelta.field_1342 - this.baseHeightAdjustment;
/*     */     
/*  66 */     float actualLength = (float)Math.sqrt((deltaX * deltaX + deltaY * deltaY));
/*     */     
/*  68 */     float factor = actualLength / Math.max(Math.abs(deltaX), Math.abs(deltaY));
/*     */ 
/*     */ 
/*     */     
/*  72 */     float m11 = EditorUI.lastProjectionMatrix.m11();
/*     */     
/*  74 */     if (this.height >= 0) {
/*  75 */       float lengthForHeight = Math.abs(deltaY * factor);
/*  76 */       float lengthForRadius = Math.abs(deltaX * factor);
/*     */       
/*  78 */       newRadius = Math.round(lengthForRadius / ImGui.getMainViewport().getSizeY() * this.distance * 2.0F / m11);
/*  79 */       newHeight = Math.round(lengthForHeight / ImGui.getMainViewport().getSizeY() * this.distance * 2.0F / m11);
/*     */       
/*  81 */       if (newRadius < 0) newRadius = 0; 
/*  82 */       if (newRadius > this.maxRadius * 4) {
/*  83 */         newRadius = this.maxRadius * 4;
/*     */       }
/*  85 */       if (newHeight < 0) newHeight = 0; 
/*  86 */       if (newHeight > this.maxRadius * 4) {
/*  87 */         newHeight = this.maxRadius * 4;
/*     */       }
/*     */       
/*  90 */       int maxVolume = this.maxRadius * this.maxRadius;
/*  91 */       if (newRadius * newHeight > maxVolume) {
/*  92 */         float scaleDown = (float)Math.sqrt((maxVolume / (newRadius * newHeight)));
/*  93 */         newRadius = Math.round(newRadius * scaleDown);
/*  94 */         newHeight = Math.round(newHeight * scaleDown);
/*     */       } 
/*     */     } else {
/*  97 */       newRadius = Math.round(actualLength / ImGui.getMainViewport().getSizeY() * this.distance * 2.0F / m11);
/*  98 */       newHeight = this.height;
/*     */       
/* 100 */       if (newRadius < 0) newRadius = 0; 
/* 101 */       if (newRadius > this.maxRadius) newRadius = this.maxRadius;
/*     */     
/*     */     } 
/* 104 */     boolean changed = false;
/* 105 */     if (this.radius != newRadius) {
/* 106 */       this.radius = newRadius;
/* 107 */       changed = true;
/*     */     } 
/* 109 */     if (this.height != newHeight) {
/* 110 */       this.height = newHeight;
/* 111 */       changed = true;
/*     */     } 
/*     */     
/* 114 */     if (deltaX != 0.0F || deltaY != 0.0F) {
/* 115 */       ImDrawList drawList = ImGui.getForegroundDrawList();
/*     */       
/* 117 */       float targetLength = 6.0F;
/* 118 */       float divisions = actualLength / targetLength;
/*     */       
/* 120 */       if (divisions < 1.0F) divisions = 1.0F; 
/* 121 */       if (divisions > 100.0F) divisions = 100.0F;
/*     */       
/* 123 */       for (int i = 1; i < divisions; i += 2) {
/* 124 */         float x1 = deltaX - deltaX * i / divisions;
/* 125 */         float y1 = deltaY - deltaY * i / divisions;
/* 126 */         float x2 = deltaX - deltaX * Math.min(1.0F, (i + 1) / divisions);
/* 127 */         float y2 = deltaY - deltaY * Math.min(1.0F, (i + 1) / divisions);
/*     */         
/* 129 */         drawList.addLine(mouseX + x1, mouseY + y1, mouseX + x2, mouseY + y2, -16777216, 1.0F);
/*     */       } 
/*     */       
/* 132 */       float angle = (float)Math.atan2(deltaX, deltaY);
/* 133 */       float arrowMainX = class_3532.method_15374(angle);
/* 134 */       float arrowMainY = class_3532.method_15362(angle);
/* 135 */       float arrowLeftX = class_3532.method_15374(angle + 2.3561945F);
/* 136 */       float arrowLeftY = class_3532.method_15362(angle + 2.3561945F);
/* 137 */       float arrowRightX = class_3532.method_15374(angle - 2.3561945F);
/* 138 */       float arrowRightY = class_3532.method_15362(angle - 2.3561945F);
/*     */       
/* 140 */       drawList.addLine(mouseX + deltaX + arrowMainX * 4.0F, mouseY + deltaY + arrowMainY * 4.0F, mouseX + deltaX + arrowMainX * 15.0F, mouseY + deltaY + arrowMainY * 15.0F, -16777216, 2.0F);
/*     */ 
/*     */       
/* 143 */       drawList.addLine(mouseX + deltaX + arrowMainX * 15.0F - arrowLeftX, mouseY + deltaY + arrowMainY * 15.0F - arrowLeftY, mouseX + deltaX + arrowMainX * 15.0F + arrowLeftX * 7.0F, mouseY + deltaY + arrowMainY * 15.0F + arrowLeftY * 7.0F, -16777216, 2.0F);
/*     */ 
/*     */       
/* 146 */       drawList.addLine(mouseX + deltaX + arrowMainX * 15.0F - arrowRightX, mouseY + deltaY + arrowMainY * 15.0F - arrowRightY, mouseX + deltaX + arrowMainX * 15.0F + arrowRightX * 7.0F, mouseY + deltaY + arrowMainY * 15.0F + arrowRightY * 7.0F, -16777216, 2.0F);
/*     */ 
/*     */ 
/*     */       
/* 150 */       drawList.addLine(mouseX + deltaX - arrowMainX * 4.0F, mouseY + deltaY - arrowMainY * 4.0F, mouseX + deltaX - arrowMainX * 15.0F, mouseY + deltaY - arrowMainY * 15.0F, -16777216, 2.0F);
/*     */ 
/*     */       
/* 153 */       drawList.addLine(mouseX + deltaX - arrowMainX * 15.0F + arrowLeftX, mouseY + deltaY - arrowMainY * 15.0F + arrowLeftY, mouseX + deltaX - arrowMainX * 15.0F - arrowLeftX * 7.0F, mouseY + deltaY - arrowMainY * 15.0F - arrowLeftY * 7.0F, -16777216, 2.0F);
/*     */ 
/*     */       
/* 156 */       drawList.addLine(mouseX + deltaX - arrowMainX * 15.0F + arrowRightX, mouseY + deltaY - arrowMainY * 15.0F + arrowRightY, mouseX + deltaX - arrowMainX * 15.0F - arrowRightX * 7.0F, mouseY + deltaY - arrowMainY * 15.0F - arrowRightY * 7.0F, -16777216, 2.0F);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 161 */     return new Result(mouseDelta, this.radius, this.height, changed);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\GenericRadiusAdjustment.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */