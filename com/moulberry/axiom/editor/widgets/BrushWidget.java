/*     */ package com.moulberry.axiom.editor.widgets;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.SharedBrushPreviewRenderer;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import imgui.ImDrawList;
/*     */ import imgui.ImGui;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class BrushWidget
/*     */ {
/*     */   private static final int MAX_RADIUS = 50;
/*  26 */   private final int[] shape = new int[] { 0 };
/*  27 */   private final int[] radius = new int[] { 5 };
/*  28 */   private final int[] height = new int[] { 5 };
/*     */   
/*  30 */   private final float[] coneRounding = new float[] { 0.0F };
/*  31 */   private final int[] coneDirection = new int[] { 0 };
/*     */   
/*     */   private boolean dirty = false;
/*  34 */   private BrushShape brushShape = null;
/*     */   
/*     */   private static final int SHAPE_SPHERE = 0;
/*     */   private static final int SHAPE_CUBE = 1;
/*     */   private static final int SHAPE_OCTAHEDRON = 2;
/*     */   private static final int SHAPE_CYLINDER = 3;
/*     */   private static final int SHAPE_ELLIPSOID = 4;
/*     */   private static final int SHAPE_CUBOID = 5;
/*     */   private static final int SHAPE_CAPSULE = 6;
/*     */   private static final int SHAPE_CONE = 7;
/*     */   
/*     */   public boolean displayImgui() {
/*  46 */     boolean changed = ImGuiHelper.combo(AxiomI18n.get("axiom.tool.generic.brush_shape"), this.shape, new String[] {
/*  47 */           AxiomI18n.get("axiom.tool.shape.sphere"), 
/*  48 */           AxiomI18n.get("axiom.tool.shape.cube"), 
/*  49 */           AxiomI18n.get("axiom.tool.shape.octahedron"), 
/*  50 */           AxiomI18n.get("axiom.tool.shape.cylinder"), 
/*  51 */           AxiomI18n.get("axiom.tool.generic.brush_shape.ellipsoid"), 
/*  52 */           AxiomI18n.get("axiom.tool.generic.brush_shape.cuboid"), 
/*  53 */           AxiomI18n.get("axiom.tool.generic.brush_shape.capsule"), 
/*  54 */           AxiomI18n.get("axiom.tool.generic.brush_shape.cone")
/*     */         });
/*     */     
/*  57 */     changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.generic.brush_radius"), this.radius, 0, 50);
/*  58 */     ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*     */     
/*  60 */     if (hasHeight(this.shape[0])) {
/*  61 */       changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.generic.brush_height"), this.height, 0, 50);
/*  62 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*     */     } 
/*     */     
/*  65 */     if (this.shape[0] == 7) {
/*  66 */       changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.shape.cone.rounding"), this.coneRounding, 0.0F, 1.0F);
/*  67 */       changed |= ImGuiHelper.combo("Direction", this.coneDirection, new String[] { "Both", "Up", "Down" });
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  74 */     this.dirty |= changed;
/*  75 */     return changed;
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
/*     */   public void writeSettings(class_2487 tag) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: getfield shape : [I
/*     */     //   4: iconst_0
/*     */     //   5: iaload
/*     */     //   6: tableswitch default -> 92, 0 -> 52, 1 -> 57, 2 -> 62, 3 -> 67, 4 -> 72, 5 -> 77, 6 -> 82, 7 -> 87
/*     */     //   52: ldc 'Sphere'
/*     */     //   54: goto -> 100
/*     */     //   57: ldc 'Cube'
/*     */     //   59: goto -> 100
/*     */     //   62: ldc 'Octahedron'
/*     */     //   64: goto -> 100
/*     */     //   67: ldc 'Cylinder'
/*     */     //   69: goto -> 100
/*     */     //   72: ldc 'Ellipsoid'
/*     */     //   74: goto -> 100
/*     */     //   77: ldc 'Cuboid'
/*     */     //   79: goto -> 100
/*     */     //   82: ldc 'Capsule'
/*     */     //   84: goto -> 100
/*     */     //   87: ldc 'Bicone'
/*     */     //   89: goto -> 100
/*     */     //   92: new com/moulberry/axiom/exceptions/FaultyImplementationError
/*     */     //   95: dup
/*     */     //   96: invokespecial <init> : ()V
/*     */     //   99: athrow
/*     */     //   100: astore_2
/*     */     //   101: aload_1
/*     */     //   102: ldc 'BrushShape'
/*     */     //   104: aload_2
/*     */     //   105: invokevirtual method_10582 : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   108: aload_1
/*     */     //   109: ldc 'BrushRadius'
/*     */     //   111: aload_0
/*     */     //   112: getfield radius : [I
/*     */     //   115: iconst_0
/*     */     //   116: iaload
/*     */     //   117: invokevirtual method_10569 : (Ljava/lang/String;I)V
/*     */     //   120: aload_0
/*     */     //   121: getfield shape : [I
/*     */     //   124: iconst_0
/*     */     //   125: iaload
/*     */     //   126: invokestatic hasHeight : (I)Z
/*     */     //   129: ifeq -> 144
/*     */     //   132: aload_1
/*     */     //   133: ldc 'BrushHeight'
/*     */     //   135: aload_0
/*     */     //   136: getfield height : [I
/*     */     //   139: iconst_0
/*     */     //   140: iaload
/*     */     //   141: invokevirtual method_10569 : (Ljava/lang/String;I)V
/*     */     //   144: aload_0
/*     */     //   145: getfield shape : [I
/*     */     //   148: iconst_0
/*     */     //   149: iaload
/*     */     //   150: bipush #7
/*     */     //   152: if_icmpne -> 179
/*     */     //   155: aload_1
/*     */     //   156: ldc 'ConeRounding'
/*     */     //   158: aload_0
/*     */     //   159: getfield coneRounding : [F
/*     */     //   162: iconst_0
/*     */     //   163: faload
/*     */     //   164: invokevirtual method_10548 : (Ljava/lang/String;F)V
/*     */     //   167: aload_1
/*     */     //   168: ldc 'ConeDirection'
/*     */     //   170: aload_0
/*     */     //   171: getfield coneDirection : [I
/*     */     //   174: iconst_0
/*     */     //   175: iaload
/*     */     //   176: invokevirtual method_10569 : (Ljava/lang/String;I)V
/*     */     //   179: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #79	-> 0
/*     */     //   #80	-> 52
/*     */     //   #81	-> 57
/*     */     //   #82	-> 62
/*     */     //   #83	-> 67
/*     */     //   #84	-> 72
/*     */     //   #85	-> 77
/*     */     //   #86	-> 82
/*     */     //   #87	-> 87
/*     */     //   #88	-> 92
/*     */     //   #90	-> 101
/*     */     //   #91	-> 108
/*     */     //   #92	-> 120
/*     */     //   #93	-> 132
/*     */     //   #95	-> 144
/*     */     //   #96	-> 155
/*     */     //   #97	-> 167
/*     */     //   #99	-> 179
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	180	0	this	Lcom/moulberry/axiom/editor/widgets/BrushWidget;
/*     */     //   0	180	1	tag	Lnet/minecraft/class_2487;
/*     */     //   101	79	2	shapeString	Ljava/lang/String;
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
/*     */   public void loadSettings(class_2487 tag) {
/* 102 */     String brushShape = VersionUtilsNbt.helperCompoundTagGetStringOr(tag, "BrushShape", "Sphere");
/*     */     
/* 104 */     switch (brushShape) { default: case "Cube": case "Octahedron": case "Cylinder": case "Ellipsoid": case "Cuboid": case "Capsule": case "Bicone": break; }  this.shape[0] = 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 112 */       7;
/*     */     
/* 114 */     this.radius[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "BrushRadius", 5);
/* 115 */     this.height[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "BrushHeight", 5);
/* 116 */     if (this.shape[0] == 7) {
/* 117 */       this.coneRounding[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "ConeRounding", 0.0F);
/* 118 */       this.coneDirection[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "ConeDirection", 0);
/*     */     } 
/* 120 */     this.dirty = true;
/*     */   }
/*     */   
/*     */   private static boolean hasHeight(int shapeType) {
/* 124 */     switch (shapeType) { case 0: case 1: case 2: 
/*     */       case 3: case 4: case 5: case 6:
/*     */       case 7:
/* 127 */        }  throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */   
/*     */   public BrushShape createBrushShapeWithAdditional(int extra) {
/* 132 */     int extraSqrt3 = (int)Math.ceil(extra * Math.sqrt(3.0D));
/*     */     
/* 134 */     switch (this.shape[0]) { case 0: 
/*     */       case 1: 
/*     */       case 2: 
/*     */       case 3: 
/*     */       case 4: 
/*     */       case 5: 
/*     */       case 6:
/*     */       
/*     */       case 7:
/* 143 */        }  throw new FaultyImplementationError();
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
/*     */   public BrushShape getBrushShape() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: getfield brushShape : Lcom/moulberry/axiom/brush_shapes/BrushShape;
/*     */     //   4: ifnull -> 14
/*     */     //   7: aload_0
/*     */     //   8: getfield dirty : Z
/*     */     //   11: ifeq -> 234
/*     */     //   14: aload_0
/*     */     //   15: aload_0
/*     */     //   16: getfield shape : [I
/*     */     //   19: iconst_0
/*     */     //   20: iaload
/*     */     //   21: tableswitch default -> 218, 0 -> 68, 1 -> 80, 2 -> 92, 3 -> 104, 4 -> 122, 5 -> 146, 6 -> 170, 7 -> 188
/*     */     //   68: aload_0
/*     */     //   69: getfield radius : [I
/*     */     //   72: iconst_0
/*     */     //   73: iaload
/*     */     //   74: invokestatic create : (I)Lcom/moulberry/axiom/brush_shapes/SphereBrushShape;
/*     */     //   77: goto -> 226
/*     */     //   80: aload_0
/*     */     //   81: getfield radius : [I
/*     */     //   84: iconst_0
/*     */     //   85: iaload
/*     */     //   86: invokestatic create : (I)Lcom/moulberry/axiom/brush_shapes/CubeBrushShape;
/*     */     //   89: goto -> 226
/*     */     //   92: aload_0
/*     */     //   93: getfield radius : [I
/*     */     //   96: iconst_0
/*     */     //   97: iaload
/*     */     //   98: invokestatic create : (I)Lcom/moulberry/axiom/brush_shapes/OctahedronBrushShape;
/*     */     //   101: goto -> 226
/*     */     //   104: aload_0
/*     */     //   105: getfield radius : [I
/*     */     //   108: iconst_0
/*     */     //   109: iaload
/*     */     //   110: aload_0
/*     */     //   111: getfield height : [I
/*     */     //   114: iconst_0
/*     */     //   115: iaload
/*     */     //   116: invokestatic create : (II)Lcom/moulberry/axiom/brush_shapes/BrushShape;
/*     */     //   119: goto -> 226
/*     */     //   122: aload_0
/*     */     //   123: getfield radius : [I
/*     */     //   126: iconst_0
/*     */     //   127: iaload
/*     */     //   128: aload_0
/*     */     //   129: getfield height : [I
/*     */     //   132: iconst_0
/*     */     //   133: iaload
/*     */     //   134: aload_0
/*     */     //   135: getfield radius : [I
/*     */     //   138: iconst_0
/*     */     //   139: iaload
/*     */     //   140: invokestatic create : (III)Lcom/moulberry/axiom/brush_shapes/SphereBrushShape;
/*     */     //   143: goto -> 226
/*     */     //   146: aload_0
/*     */     //   147: getfield radius : [I
/*     */     //   150: iconst_0
/*     */     //   151: iaload
/*     */     //   152: aload_0
/*     */     //   153: getfield height : [I
/*     */     //   156: iconst_0
/*     */     //   157: iaload
/*     */     //   158: aload_0
/*     */     //   159: getfield radius : [I
/*     */     //   162: iconst_0
/*     */     //   163: iaload
/*     */     //   164: invokestatic create : (III)Lcom/moulberry/axiom/brush_shapes/CubeBrushShape;
/*     */     //   167: goto -> 226
/*     */     //   170: aload_0
/*     */     //   171: getfield radius : [I
/*     */     //   174: iconst_0
/*     */     //   175: iaload
/*     */     //   176: aload_0
/*     */     //   177: getfield height : [I
/*     */     //   180: iconst_0
/*     */     //   181: iaload
/*     */     //   182: invokestatic create : (II)Lcom/moulberry/axiom/brush_shapes/BrushShape;
/*     */     //   185: goto -> 226
/*     */     //   188: aload_0
/*     */     //   189: getfield radius : [I
/*     */     //   192: iconst_0
/*     */     //   193: iaload
/*     */     //   194: aload_0
/*     */     //   195: getfield height : [I
/*     */     //   198: iconst_0
/*     */     //   199: iaload
/*     */     //   200: aload_0
/*     */     //   201: getfield coneRounding : [F
/*     */     //   204: iconst_0
/*     */     //   205: faload
/*     */     //   206: aload_0
/*     */     //   207: getfield coneDirection : [I
/*     */     //   210: iconst_0
/*     */     //   211: iaload
/*     */     //   212: invokestatic create : (IIFI)Lcom/moulberry/axiom/brush_shapes/BrushShape;
/*     */     //   215: goto -> 226
/*     */     //   218: new com/moulberry/axiom/exceptions/FaultyImplementationError
/*     */     //   221: dup
/*     */     //   222: invokespecial <init> : ()V
/*     */     //   225: athrow
/*     */     //   226: putfield brushShape : Lcom/moulberry/axiom/brush_shapes/BrushShape;
/*     */     //   229: aload_0
/*     */     //   230: iconst_0
/*     */     //   231: putfield dirty : Z
/*     */     //   234: aload_0
/*     */     //   235: getfield brushShape : Lcom/moulberry/axiom/brush_shapes/BrushShape;
/*     */     //   238: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #148	-> 0
/*     */     //   #149	-> 14
/*     */     //   #150	-> 68
/*     */     //   #151	-> 80
/*     */     //   #152	-> 92
/*     */     //   #153	-> 104
/*     */     //   #154	-> 122
/*     */     //   #155	-> 146
/*     */     //   #156	-> 170
/*     */     //   #157	-> 188
/*     */     //   #158	-> 218
/*     */     //   #160	-> 229
/*     */     //   #163	-> 234
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	239	0	this	Lcom/moulberry/axiom/editor/widgets/BrushWidget;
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
/*     */   public void renderPreview(class_4184 camera, class_243 translation, class_4587 matrix, Matrix4f projection, long time, int effects) {
/* 167 */     SharedBrushPreviewRenderer.render(getBrushShape(), camera, translation, matrix, projection, time, effects);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 172 */   private float baseHeightAdjustment = 0.0F;
/* 173 */   private float baseRadiusAdjustment = 0.0F;
/* 174 */   private float raycastDistance = 16.0F;
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 177 */     RayCaster.RaycastResult result = Tool.raycastBlock();
/* 178 */     if (result == null) return false;
/*     */     
/* 180 */     this.raycastDistance = (float)result.getLocation().method_1022((class_310.method_1551()).field_1724.method_33571());
/*     */     
/* 182 */     float m11 = EditorUI.lastProjectionMatrix.m11();
/* 183 */     this.baseRadiusAdjustment = this.radius[0] / this.raycastDistance / 2.0F * m11 * ImGui.getMainViewport().getSizeY();
/* 184 */     if (hasHeight(this.shape[0])) {
/* 185 */       int height = this.height[0];
/* 186 */       if (this.shape[0] == 6) {
/* 187 */         height += this.radius[0];
/*     */       }
/* 189 */       this.baseHeightAdjustment = height / this.raycastDistance / 2.0F * m11 * ImGui.getMainViewport().getSizeY();
/*     */       
/* 191 */       float r = this.baseRadiusAdjustment;
/* 192 */       float h = this.baseHeightAdjustment;
/*     */       
/* 194 */       if (r > h) {
/* 195 */         this.baseHeightAdjustment = r / (float)Math.sqrt((r / h * r / h + 1.0F));
/* 196 */         this.baseRadiusAdjustment = (float)Math.sqrt((r * r - this.baseHeightAdjustment * this.baseHeightAdjustment));
/*     */       } else {
/* 198 */         this.baseRadiusAdjustment = h / (float)Math.sqrt((h / r * h / r + 1.0F));
/* 199 */         this.baseHeightAdjustment = (float)Math.sqrt((h * h - this.baseRadiusAdjustment * this.baseRadiusAdjustment));
/*     */       } 
/*     */     } else {
/* 202 */       this.baseHeightAdjustment = 0.0F;
/*     */     } 
/* 204 */     return true;
/*     */   }
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/*     */     int newRadius, newHeight;
/* 208 */     float deltaX = mouseDelta.field_1343 + this.baseRadiusAdjustment;
/* 209 */     float deltaY = mouseDelta.field_1342 - this.baseHeightAdjustment;
/*     */     
/* 211 */     float actualLength = (float)Math.sqrt((deltaX * deltaX + deltaY * deltaY));
/*     */     
/* 213 */     float factor = actualLength / Math.max(Math.abs(deltaX), Math.abs(deltaY));
/*     */ 
/*     */ 
/*     */     
/* 217 */     float m11 = EditorUI.lastProjectionMatrix.m11();
/*     */     
/* 219 */     if (hasHeight(this.shape[0])) {
/* 220 */       float lengthForHeight = Math.abs(deltaY * factor);
/* 221 */       float lengthForRadius = Math.abs(deltaX * factor);
/*     */       
/* 223 */       newRadius = Math.round(lengthForRadius / ImGui.getMainViewport().getSizeY() * this.raycastDistance * 2.0F / m11);
/* 224 */       newHeight = Math.round(lengthForHeight / ImGui.getMainViewport().getSizeY() * this.raycastDistance * 2.0F / m11);
/*     */       
/* 226 */       if (newRadius < 0) newRadius = 0; 
/* 227 */       if (newRadius > 200) {
/* 228 */         newRadius = 200;
/*     */       }
/* 230 */       if (newHeight < 0) newHeight = 0; 
/* 231 */       if (newHeight > 200) {
/* 232 */         newHeight = 200;
/*     */       }
/*     */       
/* 235 */       if (this.shape[0] == 6 && newHeight < newRadius) {
/* 236 */         newHeight = newRadius;
/*     */       }
/*     */       
/* 239 */       int maxVolume = 2500;
/* 240 */       if (newRadius * newHeight > maxVolume) {
/* 241 */         float scaleDown = (float)Math.sqrt((maxVolume / (newRadius * newHeight)));
/* 242 */         newRadius = Math.round(newRadius * scaleDown);
/* 243 */         newHeight = Math.round(newHeight * scaleDown);
/*     */       } 
/*     */       
/* 246 */       if (this.shape[0] == 6) {
/* 247 */         newHeight = Math.max(0, newHeight - newRadius);
/*     */       }
/*     */     } else {
/* 250 */       newRadius = Math.round(actualLength / ImGui.getMainViewport().getSizeY() * this.raycastDistance * 2.0F / m11);
/* 251 */       newHeight = this.height[0];
/*     */       
/* 253 */       if (newRadius < 0) newRadius = 0; 
/* 254 */       if (newRadius > 50) newRadius = 50;
/*     */     
/*     */     } 
/* 257 */     if (this.radius[0] != newRadius) {
/* 258 */       this.radius[0] = newRadius;
/* 259 */       this.dirty = true;
/*     */     } 
/* 261 */     if (this.height[0] != newHeight) {
/* 262 */       this.height[0] = newHeight;
/* 263 */       this.dirty = true;
/*     */     } 
/*     */     
/* 266 */     if (deltaX != 0.0F || deltaY != 0.0F) {
/* 267 */       ImDrawList drawList = ImGui.getForegroundDrawList();
/*     */       
/* 269 */       float targetLength = 6.0F;
/* 270 */       float divisions = actualLength / targetLength;
/*     */       
/* 272 */       if (divisions < 1.0F) divisions = 1.0F; 
/* 273 */       if (divisions > 100.0F) divisions = 100.0F;
/*     */       
/* 275 */       for (int i = 1; i < divisions; i += 2) {
/* 276 */         float x1 = deltaX - deltaX * i / divisions;
/* 277 */         float y1 = deltaY - deltaY * i / divisions;
/* 278 */         float x2 = deltaX - deltaX * Math.min(1.0F, (i + 1) / divisions);
/* 279 */         float y2 = deltaY - deltaY * Math.min(1.0F, (i + 1) / divisions);
/*     */         
/* 281 */         drawList.addLine(mouseX + x1, mouseY + y1, mouseX + x2, mouseY + y2, -16777216, 1.0F);
/*     */       } 
/*     */       
/* 284 */       float angle = (float)Math.atan2(deltaX, deltaY);
/* 285 */       float arrowMainX = class_3532.method_15374(angle);
/* 286 */       float arrowMainY = class_3532.method_15362(angle);
/* 287 */       float arrowLeftX = class_3532.method_15374(angle + 2.3561945F);
/* 288 */       float arrowLeftY = class_3532.method_15362(angle + 2.3561945F);
/* 289 */       float arrowRightX = class_3532.method_15374(angle - 2.3561945F);
/* 290 */       float arrowRightY = class_3532.method_15362(angle - 2.3561945F);
/*     */       
/* 292 */       drawList.addLine(mouseX + deltaX + arrowMainX * 4.0F, mouseY + deltaY + arrowMainY * 4.0F, mouseX + deltaX + arrowMainX * 15.0F, mouseY + deltaY + arrowMainY * 15.0F, -16777216, 2.0F);
/*     */ 
/*     */       
/* 295 */       drawList.addLine(mouseX + deltaX + arrowMainX * 15.0F - arrowLeftX, mouseY + deltaY + arrowMainY * 15.0F - arrowLeftY, mouseX + deltaX + arrowMainX * 15.0F + arrowLeftX * 7.0F, mouseY + deltaY + arrowMainY * 15.0F + arrowLeftY * 7.0F, -16777216, 2.0F);
/*     */ 
/*     */       
/* 298 */       drawList.addLine(mouseX + deltaX + arrowMainX * 15.0F - arrowRightX, mouseY + deltaY + arrowMainY * 15.0F - arrowRightY, mouseX + deltaX + arrowMainX * 15.0F + arrowRightX * 7.0F, mouseY + deltaY + arrowMainY * 15.0F + arrowRightY * 7.0F, -16777216, 2.0F);
/*     */ 
/*     */ 
/*     */       
/* 302 */       drawList.addLine(mouseX + deltaX - arrowMainX * 4.0F, mouseY + deltaY - arrowMainY * 4.0F, mouseX + deltaX - arrowMainX * 15.0F, mouseY + deltaY - arrowMainY * 15.0F, -16777216, 2.0F);
/*     */ 
/*     */       
/* 305 */       drawList.addLine(mouseX + deltaX - arrowMainX * 15.0F + arrowLeftX, mouseY + deltaY - arrowMainY * 15.0F + arrowLeftY, mouseX + deltaX - arrowMainX * 15.0F - arrowLeftX * 7.0F, mouseY + deltaY - arrowMainY * 15.0F - arrowLeftY * 7.0F, -16777216, 2.0F);
/*     */ 
/*     */       
/* 308 */       drawList.addLine(mouseX + deltaX - arrowMainX * 15.0F + arrowRightX, mouseY + deltaY - arrowMainY * 15.0F + arrowRightY, mouseX + deltaX - arrowMainX * 15.0F - arrowRightX * 7.0F, mouseY + deltaY - arrowMainY * 15.0F - arrowRightY * 7.0F, -16777216, 2.0F);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 313 */     return mouseDelta;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\widgets\BrushWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */