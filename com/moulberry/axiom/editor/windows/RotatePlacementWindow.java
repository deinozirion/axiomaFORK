/*     */ package com.moulberry.axiom.editor.windows;
/*     */ 
/*     */ import com.google.common.math.DoubleMath;
/*     */ import com.moulberry.axiom.clipboard.Placement;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.scaling.RotSprite;
/*     */ import com.moulberry.axiom.scaling.Scale2x;
/*     */ import com.moulberry.axiom.scaling.Scale3x;
/*     */ import com.moulberry.axiom.utils.BlockHelper;
/*     */ import imgui.ImGui;
/*     */ import java.math.RoundingMode;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2470;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_3532;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Vector4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RotatePlacementWindow
/*     */ {
/*  26 */   private static final int[] algorithm = new int[] { 1 };
/*  27 */   private static final float[] rotationAmountX = new float[] { 0.0F };
/*  28 */   private static final float[] rotationAmountY = new float[] { 0.0F };
/*  29 */   private static final float[] rotationAmountZ = new float[] { 0.0F };
/*  30 */   private static final float[] scaleAmountX = new float[] { 1.0F };
/*  31 */   private static final float[] scaleAmountY = new float[] { 1.0F };
/*  32 */   private static final float[] scaleAmountZ = new float[] { 1.0F };
/*     */   
/*     */   public static void reset() {
/*  35 */     rotationAmountX[0] = 0.0F;
/*  36 */     rotationAmountY[0] = 0.0F;
/*  37 */     rotationAmountZ[0] = 0.0F;
/*  38 */     scaleAmountX[0] = 1.0F;
/*  39 */     scaleAmountY[0] = 1.0F;
/*  40 */     scaleAmountZ[0] = 1.0F;
/*     */   }
/*     */   
/*     */   public static void render() {
/*  44 */     if (!EditorWindowType.ROTATE_PLACEMENT.isOpen())
/*     */       return; 
/*  46 */     if (EditorWindowType.ROTATE_PLACEMENT.begin("###RotatePlacement", true)) {
/*  47 */       String buttonText; ImGuiHelper.combo(AxiomI18n.get("axiom.window.rotate_placement.algorithm"), RotatePlacementWindow.algorithm, new String[] {
/*  48 */             AxiomI18n.get("axiom.window.rotate_placement.nearest_neighbor"), 
/*  49 */             AxiomI18n.get("axiom.window.rotate_placement.rotsprite"), 
/*  50 */             AxiomI18n.get("axiom.window.rotate_placement.scale2x"), 
/*  51 */             AxiomI18n.get("axiom.window.rotate_placement.scale3x")
/*     */           });
/*     */       
/*  54 */       int algorithm = RotatePlacementWindow.algorithm[0];
/*     */       
/*  56 */       float rotationDegreesX = 0.0F;
/*  57 */       float rotationDegreesY = 0.0F;
/*  58 */       float rotationDegreesZ = 0.0F;
/*  59 */       float scaleX = 1.0F;
/*  60 */       float scaleY = 1.0F;
/*  61 */       float scaleZ = 1.0F;
/*     */       
/*  63 */       if (algorithm == 0 || algorithm == 1) {
/*  64 */         String rotation = AxiomI18n.get("axiom.window.rotate_placement.rotation");
/*  65 */         String scale = AxiomI18n.get("axiom.window.rotate_placement.scale");
/*     */         
/*  67 */         ImGui.sliderAngle(rotation + " X", rotationAmountX, -179.0F, 180.0F, "%.1f");
/*  68 */         ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*  69 */         ImGui.sliderAngle(rotation + " Y", rotationAmountY, -179.0F, 180.0F, "%.1f");
/*  70 */         ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*  71 */         ImGui.sliderAngle(rotation + " Z", rotationAmountZ, -179.0F, 180.0F, "%.1f");
/*  72 */         ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*     */         
/*  74 */         rotationDegreesX = (float)class_3532.method_15338(Math.toDegrees(rotationAmountX[0]));
/*  75 */         rotationDegreesY = (float)class_3532.method_15338(Math.toDegrees(rotationAmountY[0]));
/*  76 */         rotationDegreesZ = (float)class_3532.method_15338(Math.toDegrees(rotationAmountZ[0]));
/*     */         
/*  78 */         if (algorithm == 0) {
/*  79 */           ImGui.sliderFloat(scale + " X", scaleAmountX, 0.1F, 10.0F, "%.2f", 32);
/*  80 */           ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*  81 */           ImGui.sliderFloat(scale + " Y", scaleAmountY, 0.1F, 10.0F, "%.2f", 32);
/*  82 */           ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*  83 */           ImGui.sliderFloat(scale + " Z", scaleAmountZ, 0.1F, 10.0F, "%.2f", 32);
/*  84 */           ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*     */           
/*  86 */           scaleX = Math.round(scaleAmountX[0] * 100.0F) / 100.0F;
/*  87 */           scaleY = Math.round(scaleAmountY[0] * 100.0F) / 100.0F;
/*  88 */           scaleZ = Math.round(scaleAmountZ[0] * 100.0F) / 100.0F;
/*     */         } 
/*  90 */       } else if (algorithm == 2) {
/*  91 */         scaleX = scaleY = scaleZ = 2.0F;
/*  92 */       } else if (algorithm == 3) {
/*  93 */         scaleX = scaleY = scaleZ = 3.0F;
/*  94 */       } else if (algorithm == 4) {
/*  95 */         scaleX = scaleY = scaleZ = 4.0F;
/*     */       } 
/*     */       
/*  98 */       boolean canRotate = (rotationDegreesX != 0.0F || rotationDegreesY != 0.0F || rotationDegreesZ != 0.0F);
/*  99 */       boolean canScale = (scaleX != 1.0F || scaleY != 1.0F || scaleZ != 1.0F);
/*     */ 
/*     */       
/* 102 */       if (canRotate == canScale) {
/* 103 */         if (algorithm == 0) {
/* 104 */           buttonText = AxiomI18n.get("axiom.window.rotate_placement.do_rotate_and_scale");
/* 105 */         } else if (algorithm == 1) {
/* 106 */           buttonText = AxiomI18n.get("axiom.window.rotate_placement.do_rotate");
/*     */         } else {
/* 108 */           buttonText = AxiomI18n.get("axiom.window.rotate_placement.do_scale");
/*     */         } 
/* 110 */       } else if (canRotate) {
/* 111 */         buttonText = AxiomI18n.get("axiom.window.rotate_placement.do_rotate");
/*     */       } else {
/* 113 */         buttonText = AxiomI18n.get("axiom.window.rotate_placement.do_scale");
/*     */       } 
/*     */       
/* 116 */       ChunkedBlockRegion placement = Placement.INSTANCE.getBlockRegion();
/* 117 */       boolean disabled = ((!canRotate && !canScale) || placement == null);
/*     */       
/* 119 */       if (disabled) ImGui.beginDisabled(); 
/* 120 */       if (ImGui.button(buttonText)) {
/* 121 */         if (algorithm == 0) {
/* 122 */           if (!canScale && rotationDegreesX % 90.0F == 0.0F && rotationDegreesY % 90.0F == 0.0F && rotationDegreesZ % 90.0F == 0.0F) {
/* 123 */             placement = placement.rotate(class_2350.class_2351.field_11052, -Math.round(rotationDegreesY / 90.0F));
/* 124 */             placement = placement.rotate(class_2350.class_2351.field_11048, -Math.round(rotationDegreesX / 90.0F));
/* 125 */             placement = placement.rotate(class_2350.class_2351.field_11051, -Math.round(rotationDegreesZ / 90.0F));
/* 126 */             Placement.INSTANCE.replacePlacement(placement);
/*     */           } else {
/* 128 */             Matrix4f matrix4f = new Matrix4f();
/*     */             
/* 130 */             matrix4f.scale(scaleAmountX[0], scaleAmountY[0], scaleAmountZ[0]);
/* 131 */             matrix4f.rotateYXZ((float)Math.toRadians(rotationDegreesY), (float)Math.toRadians(rotationDegreesX), 
/* 132 */                 (float)Math.toRadians(rotationDegreesZ));
/*     */             
/* 134 */             int minX = placement.min().method_10263();
/* 135 */             int minY = placement.min().method_10264();
/* 136 */             int minZ = placement.min().method_10260();
/* 137 */             int maxX = placement.max().method_10263();
/* 138 */             int maxY = placement.max().method_10264();
/* 139 */             int maxZ = placement.max().method_10260();
/*     */             
/* 141 */             int newMinX = Integer.MAX_VALUE;
/* 142 */             int newMinY = Integer.MAX_VALUE;
/* 143 */             int newMinZ = Integer.MAX_VALUE;
/* 144 */             int newMaxX = Integer.MIN_VALUE;
/* 145 */             int newMaxY = Integer.MIN_VALUE;
/* 146 */             int newMaxZ = Integer.MIN_VALUE;
/*     */             
/* 148 */             Vector4f vector4f = new Vector4f();
/*     */             int x;
/* 150 */             for (x = minX; x <= maxX; x = maxX) {
/* 151 */               int y; for (y = minY; y <= maxY; y = maxY) {
/* 152 */                 int z; for (z = minZ; z <= maxZ; z = maxZ) {
/* 153 */                   vector4f.set(x, y, z, 1.0F);
/* 154 */                   matrix4f.transform(vector4f);
/*     */                   
/* 156 */                   newMinX = Math.min(newMinX, (int)Math.floor(vector4f.x));
/* 157 */                   newMinY = Math.min(newMinY, (int)Math.floor(vector4f.y));
/* 158 */                   newMinZ = Math.min(newMinZ, (int)Math.floor(vector4f.z));
/* 159 */                   newMaxX = Math.max(newMaxX, (int)Math.ceil(vector4f.x));
/* 160 */                   newMaxY = Math.max(newMaxY, (int)Math.ceil(vector4f.y));
/* 161 */                   newMaxZ = Math.max(newMaxZ, (int)Math.ceil(vector4f.z));
/* 162 */                   if (z == maxZ)
/*     */                     break; 
/* 164 */                 }  if (y == maxY)
/*     */                   break; 
/* 166 */               }  if (x == maxX)
/*     */                 break; 
/*     */             } 
/* 169 */             Matrix4f inverted = matrix4f.invert(new Matrix4f());
/*     */             
/* 171 */             int rotationCount = Math.round(rotationDegreesY / 90.0F);
/* 172 */             rotationCount %= 4;
/* 173 */             if (rotationCount < 0) rotationCount += 4; 
/* 174 */             switch (rotationCount) { default: 
/*     */               case 1: 
/*     */               case 2: 
/*     */               case 3:
/* 178 */                 break; }  class_2470 rotation = class_2470.field_11463;
/*     */ 
/*     */             
/* 181 */             ChunkedBlockRegion out = new ChunkedBlockRegion();
/*     */             
/* 183 */             for (int i = newMinX; i <= newMaxX; i++) {
/* 184 */               for (int y = newMinY; y <= newMaxY; y++) {
/* 185 */                 for (int z = newMinZ; z <= newMaxZ; z++) {
/* 186 */                   vector4f.set(i, y, z, 1.0F);
/* 187 */                   inverted.transform(vector4f);
/*     */                   
/* 189 */                   int sampleX = DoubleMath.roundToInt(vector4f.x, RoundingMode.HALF_DOWN);
/* 190 */                   int sampleY = DoubleMath.roundToInt(vector4f.y, RoundingMode.HALF_DOWN);
/* 191 */                   int sampleZ = DoubleMath.roundToInt(vector4f.z, RoundingMode.HALF_DOWN);
/*     */                   
/* 193 */                   class_2680 blockState = placement.getBlockStateOrAir(sampleX, sampleY, sampleZ);
/* 194 */                   if (!blockState.method_26215()) {
/* 195 */                     out.addBlock(i, y, z, BlockHelper.rotate(blockState, rotation));
/*     */                   }
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */             
/* 201 */             Placement.INSTANCE.replacePlacement(out);
/*     */           } 
/* 203 */         } else if (algorithm == 1) {
/* 204 */           if (rotationDegreesX % 90.0F == 0.0F && rotationDegreesY % 90.0F == 0.0F && rotationDegreesZ % 90.0F == 0.0F) {
/* 205 */             placement = placement.rotate(class_2350.class_2351.field_11052, -Math.round(rotationDegreesY / 90.0F));
/* 206 */             placement = placement.rotate(class_2350.class_2351.field_11048, -Math.round(rotationDegreesX / 90.0F));
/* 207 */             placement = placement.rotate(class_2350.class_2351.field_11051, -Math.round(rotationDegreesZ / 90.0F));
/* 208 */             Placement.INSTANCE.replacePlacement(placement);
/*     */           } else {
/* 210 */             ChunkedBlockRegion rotated = RotSprite.rotate(placement, (float)Math.toRadians(rotationDegreesX), (float)Math.toRadians(rotationDegreesY), 
/* 211 */                 (float)Math.toRadians(rotationDegreesZ));
/* 212 */             Placement.INSTANCE.replacePlacement(rotated);
/*     */           } 
/* 214 */         } else if (algorithm == 2) {
/* 215 */           ChunkedBlockRegion scaled = Scale2x.scale2x(placement, true);
/* 216 */           Placement.INSTANCE.replacePlacement(scaled);
/* 217 */         } else if (algorithm == 3) {
/* 218 */           ChunkedBlockRegion scaled = Scale3x.scale3x(placement, true);
/* 219 */           Placement.INSTANCE.replacePlacement(scaled);
/*     */         } 
/*     */       }
/* 222 */       if (rotationDegreesX % 90.0F != 0.0F || rotationDegreesY % 90.0F != 0.0F || rotationDegreesZ % 90.0F != 0.0F) {
/* 223 */         ImGui.sameLine();
/* 224 */         ImGui.text("⚠ " + AxiomI18n.get("axiom.window.rotate_placement.lossy_rotation_warning"));
/* 225 */       } else if (scaleX % 1.0F != 0.0F || scaleY % 1.0F != 0.0F || scaleZ % 1.0F != 0.0F) {
/* 226 */         ImGui.sameLine();
/* 227 */         ImGui.text("⚠ " + AxiomI18n.get("axiom.window.rotate_placement.lossy_scaling_warning"));
/*     */       } 
/* 229 */       if (disabled) ImGui.endDisabled(); 
/*     */     } 
/* 231 */     EditorWindowType.ROTATE_PLACEMENT.end();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\RotatePlacementWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */