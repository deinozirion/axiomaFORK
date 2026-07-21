/*     */ package com.moulberry.axiom.tools.slope;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.core_rendering.AxiomBufferUsage;
/*     */ import com.moulberry.axiom.core_rendering.AxiomDrawBuffer;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.tutorial.Tutorial;
/*     */ import com.moulberry.axiom.editor.widgets.FalloffWidget;
/*     */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.HeightmapApplier;
/*     */ import com.moulberry.axiom.tools.SimpleRadiusAdjustment;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.ProjectedText;
/*     */ import imgui.ImGui;
/*     */ import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_2902;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_9801;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SlopeTool
/*     */   implements Tool
/*     */ {
/*  53 */   private final ChunkedBooleanRegion previewRegion = new ChunkedBooleanRegion();
/*  54 */   private int lastPreviewRadius = -1;
/*  55 */   private int lastPreviewHeight = -1;
/*     */   
/*  57 */   private AxiomDrawBuffer gridBuffer = null;
/*     */   
/*  59 */   private final HeightmapApplier heightmapApplier = new HeightmapApplier();
/*     */   
/*     */   private boolean usingTool = false;
/*  62 */   private class_2338 lastPosition = null;
/*     */   
/*  64 */   private MaskElement cachedSourceMask = null;
/*  65 */   private MaskContext cachedMaskContext = null;
/*     */   
/*  67 */   private final float[] falloffLut = new float[1057];
/*  68 */   private int falloffLutSize = this.falloffLut.length;
/*     */   
/*  70 */   private class_2338 currentTargetPos = null;
/*  71 */   private class_2338 pendingTargetPos = null;
/*  72 */   private class_243 pendingTargetPosVec3 = null;
/*     */   
/*  74 */   private float coneSlope = 0.0F;
/*  75 */   private class_243 planeNormal = null;
/*  76 */   private double planarK = 0.0D;
/*     */   
/*     */   private static final int MODE_RAISE = 0;
/*     */   
/*     */   private static final int MODE_LOWER = 1;
/*     */   
/*     */   private static final int MODE_BOTH_RAISE_LOWER = 2;
/*     */   
/*     */   private static final int SHAPE_PLANE = 0;
/*     */   private static final int SHAPE_CONE = 1;
/*  86 */   private final int[] radius = new int[] { 8 };
/*  87 */   private final int[] height = new int[] { 63 };
/*  88 */   private final float[] smoothing = new float[] { 1.0F };
/*  89 */   private final int[] raiseLowerMode = new int[] { 0 };
/*  90 */   private int shape = 0;
/*  91 */   private final FalloffWidget falloffWidget = new FalloffWidget();
/*  92 */   private final PresetWidget presetWidget = new PresetWidget(this, "slope");
/*     */ 
/*     */   
/*     */   public void reset() {
/*  96 */     if (this.usingTool) {
/*  97 */       this.usingTool = false;
/*  98 */       ChunkRenderOverrider.INSTANCE.release("slope_tool");
/*     */     } 
/* 100 */     this.cachedSourceMask = null;
/* 101 */     this.cachedMaskContext = null;
/* 102 */     this.previewRegion.clear();
/* 103 */     this.lastPreviewRadius = -1;
/* 104 */     this.lastPreviewHeight = -1;
/* 105 */     this.pendingTargetPos = null;
/* 106 */     this.pendingTargetPosVec3 = null;
/* 107 */     this.lastPosition = null;
/* 108 */     this.planeNormal = null;
/* 109 */     this.planarK = 0.0D;
/* 110 */     this.coneSlope = 0.0F;
/* 111 */     this.heightmapApplier.reset(this.smoothing[0]);
/*     */     
/* 113 */     if (this.gridBuffer != null) {
/* 114 */       this.gridBuffer.close();
/* 115 */       this.gridBuffer = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void toolDeselected() {
/* 121 */     this.falloffWidget.unload(); } public UserAction.ActionResult callAction(UserAction action, Object object) { RayCaster.RaycastResult result; class_243 first;
/*     */     class_243 second;
/*     */     int radius;
/*     */     FloatUnaryOperator operator;
/*     */     int i;
/* 126 */     switch (action) { case ESCAPE:
/*     */       case DELETE:
/* 128 */         if (this.pendingTargetPos != null || this.usingTool) {
/* 129 */           reset();
/* 130 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */       case RIGHT_MOUSE:
/* 134 */         result = Tool.raycastBlock(false, false, false);
/* 135 */         if (result == null) return UserAction.ActionResult.USED_STOP;
/*     */         
/* 137 */         if (this.pendingTargetPos == null) {
/* 138 */           this.pendingTargetPos = result.blockPos();
/* 139 */           this.pendingTargetPosVec3 = result.worldPos();
/* 140 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         
/* 143 */         this.currentTargetPos = this.pendingTargetPos;
/* 144 */         reset();
/*     */         
/* 146 */         first = class_243.method_24953((class_2382)this.currentTargetPos);
/* 147 */         second = class_243.method_24953((class_2382)result.blockPos());
/*     */         
/* 149 */         if (this.shape == 0) {
/* 150 */           if (first.method_1022(second) < 0.5D) {
/* 151 */             this.planeNormal = new class_243(0.0D, 1.0D, 0.0D);
/*     */           } else {
/* 153 */             double dx = first.field_1352 - second.field_1352;
/* 154 */             double dy = first.field_1351 - second.field_1351;
/* 155 */             double dz = first.field_1350 - second.field_1350;
/*     */             
/* 157 */             if (dy == 0.0D) {
/* 158 */               this.planeNormal = new class_243(0.0D, 1.0D, 0.0D);
/*     */             } else {
/* 160 */               double horzDist = Math.sqrt(dx * dx + dz * dz);
/* 161 */               this.planeNormal = (new class_243(dx / horzDist, -1.0D / dy / horzDist, dz / horzDist)).method_1029();
/*     */             } 
/*     */           } 
/*     */           
/* 165 */           this.planarK = -(first.field_1352 * this.planeNormal.field_1352 + first.field_1351 * this.planeNormal.field_1351 + first.field_1350 * this.planeNormal.field_1350);
/*     */         } else {
/* 167 */           double dx = first.field_1352 - second.field_1352;
/* 168 */           double dy = first.field_1351 - second.field_1351;
/* 169 */           double dz = first.field_1350 - second.field_1350;
/*     */           
/* 171 */           this.coneSlope = (float)(dy / Math.sqrt(dx * dx + dz * dz));
/*     */         } 
/*     */         
/* 174 */         radius = this.radius[0];
/* 175 */         this.falloffLutSize = Math.min(this.falloffLut.length, radius * radius + radius + 1);
/*     */         
/* 177 */         operator = this.falloffWidget.getFalloffFunction();
/* 178 */         for (i = 0; i < this.falloffLutSize; i++) {
/* 179 */           double distance = Math.sqrt(i) / Math.sqrt((this.falloffLutSize - 1));
/* 180 */           this.falloffLut[i] = operator.apply((float)distance);
/*     */         } 
/*     */         
/* 183 */         if (!this.usingTool) {
/* 184 */           this.usingTool = true;
/* 185 */           ChunkRenderOverrider.INSTANCE.acquire("slope_tool");
/*     */         } 
/* 187 */         return UserAction.ActionResult.USED_STOP; }
/*     */ 
/*     */     
/* 190 */     return UserAction.ActionResult.NOT_HANDLED; }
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrix, Matrix4f projection) {
/*     */     // Byte code:
/*     */     //   0: aload_1
/*     */     //   1: lload_3
/*     */     //   2: aload #5
/*     */     //   4: aload #6
/*     */     //   6: iconst_4
/*     */     //   7: invokestatic render : (Lnet/minecraft/class_4184;JLnet/minecraft/class_4587;Lorg/joml/Matrix4f;I)V
/*     */     //   10: aload_0
/*     */     //   11: getfield usingTool : Z
/*     */     //   14: ifne -> 255
/*     */     //   17: iconst_0
/*     */     //   18: iconst_0
/*     */     //   19: iconst_0
/*     */     //   20: invokestatic raycastBlock : (ZZZ)Lcom/moulberry/axiom/RayCaster$RaycastResult;
/*     */     //   23: astore #7
/*     */     //   25: aload #7
/*     */     //   27: ifnonnull -> 31
/*     */     //   30: return
/*     */     //   31: aload_0
/*     */     //   32: getfield radius : [I
/*     */     //   35: iconst_0
/*     */     //   36: iaload
/*     */     //   37: istore #8
/*     */     //   39: aload_0
/*     */     //   40: getfield height : [I
/*     */     //   43: iconst_0
/*     */     //   44: iaload
/*     */     //   45: istore #9
/*     */     //   47: aload_0
/*     */     //   48: getfield lastPreviewRadius : I
/*     */     //   51: iload #8
/*     */     //   53: if_icmpne -> 65
/*     */     //   56: aload_0
/*     */     //   57: getfield lastPreviewHeight : I
/*     */     //   60: iload #9
/*     */     //   62: if_icmpeq -> 187
/*     */     //   65: aload_0
/*     */     //   66: iload #8
/*     */     //   68: putfield lastPreviewRadius : I
/*     */     //   71: aload_0
/*     */     //   72: iload #9
/*     */     //   74: putfield lastPreviewHeight : I
/*     */     //   77: aload_0
/*     */     //   78: getfield previewRegion : Lcom/moulberry/axiom/render/regions/ChunkedBooleanRegion;
/*     */     //   81: invokevirtual clear : ()V
/*     */     //   84: iload #8
/*     */     //   86: i2f
/*     */     //   87: ldc_w 0.5
/*     */     //   90: fadd
/*     */     //   91: iload #8
/*     */     //   93: i2f
/*     */     //   94: ldc_w 0.5
/*     */     //   97: fadd
/*     */     //   98: fmul
/*     */     //   99: fstore #10
/*     */     //   101: iload #8
/*     */     //   103: ineg
/*     */     //   104: istore #11
/*     */     //   106: iload #11
/*     */     //   108: iload #8
/*     */     //   110: if_icmpgt -> 187
/*     */     //   113: iload #8
/*     */     //   115: ineg
/*     */     //   116: istore #12
/*     */     //   118: iload #12
/*     */     //   120: iload #8
/*     */     //   122: if_icmpgt -> 181
/*     */     //   125: iload #11
/*     */     //   127: iload #11
/*     */     //   129: imul
/*     */     //   130: iload #12
/*     */     //   132: iload #12
/*     */     //   134: imul
/*     */     //   135: iadd
/*     */     //   136: i2f
/*     */     //   137: fload #10
/*     */     //   139: fcmpg
/*     */     //   140: ifge -> 175
/*     */     //   143: iload #9
/*     */     //   145: ineg
/*     */     //   146: istore #13
/*     */     //   148: iload #13
/*     */     //   150: iload #9
/*     */     //   152: if_icmpgt -> 175
/*     */     //   155: aload_0
/*     */     //   156: getfield previewRegion : Lcom/moulberry/axiom/render/regions/ChunkedBooleanRegion;
/*     */     //   159: iload #11
/*     */     //   161: iload #13
/*     */     //   163: iload #12
/*     */     //   165: invokevirtual add : (III)Z
/*     */     //   168: pop
/*     */     //   169: iinc #13, 1
/*     */     //   172: goto -> 148
/*     */     //   175: iinc #12, 1
/*     */     //   178: goto -> 118
/*     */     //   181: iinc #11, 1
/*     */     //   184: goto -> 106
/*     */     //   187: aload_0
/*     */     //   188: getfield pendingTargetPos : Lnet/minecraft/class_2338;
/*     */     //   191: ifnull -> 230
/*     */     //   194: aload_0
/*     */     //   195: getfield previewRegion : Lcom/moulberry/axiom/render/regions/ChunkedBooleanRegion;
/*     */     //   198: aload_1
/*     */     //   199: aload #7
/*     */     //   201: invokevirtual getBlockPos : ()Lnet/minecraft/class_2338;
/*     */     //   204: invokestatic method_24954 : (Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;
/*     */     //   207: aload #5
/*     */     //   209: aload #6
/*     */     //   211: lload_3
/*     */     //   212: iconst_2
/*     */     //   213: invokevirtual render : (Lnet/minecraft/class_4184;Lnet/minecraft/class_243;Lnet/minecraft/class_4587;Lorg/joml/Matrix4f;JI)V
/*     */     //   216: aload_0
/*     */     //   217: aload_1
/*     */     //   218: aload #5
/*     */     //   220: aload #6
/*     */     //   222: aload #7
/*     */     //   224: invokevirtual renderTargetTrianglePreview : (Lnet/minecraft/class_4184;Lnet/minecraft/class_4587;Lorg/joml/Matrix4f;Lcom/moulberry/axiom/RayCaster$RaycastResult;)V
/*     */     //   227: goto -> 252
/*     */     //   230: aload_0
/*     */     //   231: getfield previewRegion : Lcom/moulberry/axiom/render/regions/ChunkedBooleanRegion;
/*     */     //   234: aload_1
/*     */     //   235: aload #7
/*     */     //   237: invokevirtual getBlockPos : ()Lnet/minecraft/class_2338;
/*     */     //   240: invokestatic method_24954 : (Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;
/*     */     //   243: aload #5
/*     */     //   245: aload #6
/*     */     //   247: lload_3
/*     */     //   248: iconst_3
/*     */     //   249: invokevirtual render : (Lnet/minecraft/class_4184;Lnet/minecraft/class_243;Lnet/minecraft/class_4587;Lorg/joml/Matrix4f;JI)V
/*     */     //   252: goto -> 1426
/*     */     //   255: invokestatic cancelUsing : ()Z
/*     */     //   258: ifeq -> 268
/*     */     //   261: aload_0
/*     */     //   262: invokevirtual reset : ()V
/*     */     //   265: goto -> 1426
/*     */     //   268: iconst_1
/*     */     //   269: invokestatic isMouseDown : (I)Z
/*     */     //   272: ifne -> 330
/*     */     //   275: invokestatic getInstance : ()Ljava/text/NumberFormat;
/*     */     //   278: aload_0
/*     */     //   279: getfield heightmapApplier : Lcom/moulberry/axiom/tools/HeightmapApplier;
/*     */     //   282: getfield blockRegion : Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion;
/*     */     //   285: invokevirtual count : ()I
/*     */     //   288: i2l
/*     */     //   289: invokevirtual format : (J)Ljava/lang/String;
/*     */     //   292: astore #7
/*     */     //   294: ldc_w 'axiom.history_description.slope_tool'
/*     */     //   297: iconst_1
/*     */     //   298: anewarray java/lang/Object
/*     */     //   301: dup
/*     */     //   302: iconst_0
/*     */     //   303: aload #7
/*     */     //   305: aastore
/*     */     //   306: invokestatic get : (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
/*     */     //   309: astore #8
/*     */     //   311: aload_0
/*     */     //   312: getfield heightmapApplier : Lcom/moulberry/axiom/tools/HeightmapApplier;
/*     */     //   315: getfield blockRegion : Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion;
/*     */     //   318: aload #8
/*     */     //   320: invokestatic pushBlockRegionChange : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion;Ljava/lang/String;)V
/*     */     //   323: aload_0
/*     */     //   324: invokevirtual reset : ()V
/*     */     //   327: goto -> 1426
/*     */     //   330: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */     //   333: getfield field_1687 : Lnet/minecraft/class_638;
/*     */     //   336: astore #7
/*     */     //   338: aload #7
/*     */     //   340: ifnonnull -> 344
/*     */     //   343: return
/*     */     //   344: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */     //   347: getfield field_1724 : Lnet/minecraft/class_746;
/*     */     //   350: astore #8
/*     */     //   352: aload #8
/*     */     //   354: ifnonnull -> 358
/*     */     //   357: return
/*     */     //   358: aload_0
/*     */     //   359: getfield radius : [I
/*     */     //   362: iconst_0
/*     */     //   363: iaload
/*     */     //   364: istore #9
/*     */     //   366: aload_0
/*     */     //   367: getfield height : [I
/*     */     //   370: iconst_0
/*     */     //   371: iaload
/*     */     //   372: istore #10
/*     */     //   374: new net/minecraft/class_2338$class_2339
/*     */     //   377: dup
/*     */     //   378: invokespecial <init> : ()V
/*     */     //   381: astore #11
/*     */     //   383: aload #8
/*     */     //   385: invokevirtual method_33571 : ()Lnet/minecraft/class_243;
/*     */     //   388: astore #12
/*     */     //   390: invokestatic getLookDirection : ()Lnet/minecraft/class_243;
/*     */     //   393: astore #13
/*     */     //   395: aload #13
/*     */     //   397: ifnull -> 1228
/*     */     //   400: aload_0
/*     */     //   401: getfield shape : I
/*     */     //   404: ifne -> 539
/*     */     //   407: aload #12
/*     */     //   409: getfield field_1352 : D
/*     */     //   412: aload_0
/*     */     //   413: getfield planeNormal : Lnet/minecraft/class_243;
/*     */     //   416: getfield field_1352 : D
/*     */     //   419: dmul
/*     */     //   420: aload #12
/*     */     //   422: getfield field_1350 : D
/*     */     //   425: aload_0
/*     */     //   426: getfield planeNormal : Lnet/minecraft/class_243;
/*     */     //   429: getfield field_1350 : D
/*     */     //   432: dmul
/*     */     //   433: dadd
/*     */     //   434: aload_0
/*     */     //   435: getfield planarK : D
/*     */     //   438: dadd
/*     */     //   439: aload_0
/*     */     //   440: getfield planeNormal : Lnet/minecraft/class_243;
/*     */     //   443: getfield field_1351 : D
/*     */     //   446: ddiv
/*     */     //   447: d2f
/*     */     //   448: fneg
/*     */     //   449: fstore #16
/*     */     //   451: aload_0
/*     */     //   452: getfield planeNormal : Lnet/minecraft/class_243;
/*     */     //   455: getfield field_1352 : D
/*     */     //   458: aload #13
/*     */     //   460: getfield field_1352 : D
/*     */     //   463: dmul
/*     */     //   464: aload_0
/*     */     //   465: getfield planeNormal : Lnet/minecraft/class_243;
/*     */     //   468: getfield field_1351 : D
/*     */     //   471: aload #13
/*     */     //   473: getfield field_1351 : D
/*     */     //   476: dmul
/*     */     //   477: dadd
/*     */     //   478: aload_0
/*     */     //   479: getfield planeNormal : Lnet/minecraft/class_243;
/*     */     //   482: getfield field_1350 : D
/*     */     //   485: aload #13
/*     */     //   487: getfield field_1350 : D
/*     */     //   490: dmul
/*     */     //   491: dadd
/*     */     //   492: dstore #17
/*     */     //   494: dload #17
/*     */     //   496: invokestatic abs : (D)D
/*     */     //   499: ldc2_w 9.999999747378752E-6
/*     */     //   502: dcmpl
/*     */     //   503: ifle -> 531
/*     */     //   506: fload #16
/*     */     //   508: f2d
/*     */     //   509: aload #12
/*     */     //   511: getfield field_1351 : D
/*     */     //   514: dsub
/*     */     //   515: aload_0
/*     */     //   516: getfield planeNormal : Lnet/minecraft/class_243;
/*     */     //   519: getfield field_1351 : D
/*     */     //   522: dmul
/*     */     //   523: dload #17
/*     */     //   525: ddiv
/*     */     //   526: dstore #14
/*     */     //   528: goto -> 536
/*     */     //   531: ldc2_w NaN
/*     */     //   534: dstore #14
/*     */     //   536: goto -> 1055
/*     */     //   539: aload #12
/*     */     //   541: aload_0
/*     */     //   542: getfield currentTargetPos : Lnet/minecraft/class_2338;
/*     */     //   545: invokevirtual method_10263 : ()I
/*     */     //   548: i2f
/*     */     //   549: ldc_w 0.5
/*     */     //   552: fadd
/*     */     //   553: f2d
/*     */     //   554: aload_0
/*     */     //   555: getfield currentTargetPos : Lnet/minecraft/class_2338;
/*     */     //   558: invokevirtual method_10264 : ()I
/*     */     //   561: i2f
/*     */     //   562: ldc_w 0.5
/*     */     //   565: fadd
/*     */     //   566: f2d
/*     */     //   567: aload_0
/*     */     //   568: getfield currentTargetPos : Lnet/minecraft/class_2338;
/*     */     //   571: invokevirtual method_10260 : ()I
/*     */     //   574: i2f
/*     */     //   575: ldc_w 0.5
/*     */     //   578: fadd
/*     */     //   579: f2d
/*     */     //   580: invokevirtual method_1023 : (DDD)Lnet/minecraft/class_243;
/*     */     //   583: astore #16
/*     */     //   585: aload #16
/*     */     //   587: getfield field_1351 : D
/*     */     //   590: aload #16
/*     */     //   592: getfield field_1351 : D
/*     */     //   595: dmul
/*     */     //   596: aload_0
/*     */     //   597: getfield coneSlope : F
/*     */     //   600: aload_0
/*     */     //   601: getfield coneSlope : F
/*     */     //   604: fmul
/*     */     //   605: f2d
/*     */     //   606: aload #16
/*     */     //   608: getfield field_1352 : D
/*     */     //   611: aload #16
/*     */     //   613: getfield field_1352 : D
/*     */     //   616: dmul
/*     */     //   617: aload #16
/*     */     //   619: getfield field_1350 : D
/*     */     //   622: aload #16
/*     */     //   624: getfield field_1350 : D
/*     */     //   627: dmul
/*     */     //   628: dadd
/*     */     //   629: dmul
/*     */     //   630: dsub
/*     */     //   631: dstore #17
/*     */     //   633: ldc2_w 2.0
/*     */     //   636: aload #13
/*     */     //   638: getfield field_1351 : D
/*     */     //   641: dmul
/*     */     //   642: aload #16
/*     */     //   644: getfield field_1351 : D
/*     */     //   647: dmul
/*     */     //   648: aload_0
/*     */     //   649: getfield coneSlope : F
/*     */     //   652: aload_0
/*     */     //   653: getfield coneSlope : F
/*     */     //   656: fmul
/*     */     //   657: f2d
/*     */     //   658: ldc2_w 2.0
/*     */     //   661: aload #13
/*     */     //   663: getfield field_1352 : D
/*     */     //   666: dmul
/*     */     //   667: aload #16
/*     */     //   669: getfield field_1352 : D
/*     */     //   672: dmul
/*     */     //   673: ldc2_w 2.0
/*     */     //   676: aload #13
/*     */     //   678: getfield field_1350 : D
/*     */     //   681: dmul
/*     */     //   682: aload #16
/*     */     //   684: getfield field_1350 : D
/*     */     //   687: dmul
/*     */     //   688: dadd
/*     */     //   689: dmul
/*     */     //   690: dsub
/*     */     //   691: dstore #19
/*     */     //   693: aload #13
/*     */     //   695: getfield field_1351 : D
/*     */     //   698: aload #13
/*     */     //   700: getfield field_1351 : D
/*     */     //   703: dmul
/*     */     //   704: aload_0
/*     */     //   705: getfield coneSlope : F
/*     */     //   708: aload_0
/*     */     //   709: getfield coneSlope : F
/*     */     //   712: fmul
/*     */     //   713: f2d
/*     */     //   714: aload #13
/*     */     //   716: getfield field_1352 : D
/*     */     //   719: aload #13
/*     */     //   721: getfield field_1352 : D
/*     */     //   724: dmul
/*     */     //   725: aload #13
/*     */     //   727: getfield field_1350 : D
/*     */     //   730: aload #13
/*     */     //   732: getfield field_1350 : D
/*     */     //   735: dmul
/*     */     //   736: dadd
/*     */     //   737: dmul
/*     */     //   738: dsub
/*     */     //   739: dstore #21
/*     */     //   741: dload #21
/*     */     //   743: invokestatic abs : (D)D
/*     */     //   746: ldc2_w 1.0E-5
/*     */     //   749: dcmpg
/*     */     //   750: ifge -> 761
/*     */     //   753: ldc2_w NaN
/*     */     //   756: dstore #14
/*     */     //   758: goto -> 1055
/*     */     //   761: dload #19
/*     */     //   763: dload #19
/*     */     //   765: dmul
/*     */     //   766: ldc2_w 4.0
/*     */     //   769: dload #21
/*     */     //   771: dmul
/*     */     //   772: dload #17
/*     */     //   774: dmul
/*     */     //   775: dsub
/*     */     //   776: dstore #23
/*     */     //   778: dload #23
/*     */     //   780: invokestatic abs : (D)D
/*     */     //   783: ldc2_w 1.0E-5
/*     */     //   786: dcmpg
/*     */     //   787: ifge -> 858
/*     */     //   790: dload #19
/*     */     //   792: dneg
/*     */     //   793: ldc2_w 2.0
/*     */     //   796: dload #21
/*     */     //   798: dmul
/*     */     //   799: ddiv
/*     */     //   800: dstore #14
/*     */     //   802: dload #14
/*     */     //   804: dconst_0
/*     */     //   805: dcmpg
/*     */     //   806: iflt -> 850
/*     */     //   809: aload #16
/*     */     //   811: getfield field_1351 : D
/*     */     //   814: dload #14
/*     */     //   816: aload #13
/*     */     //   818: getfield field_1351 : D
/*     */     //   821: dmul
/*     */     //   822: dadd
/*     */     //   823: dconst_0
/*     */     //   824: dcmpg
/*     */     //   825: ifge -> 832
/*     */     //   828: iconst_1
/*     */     //   829: goto -> 833
/*     */     //   832: iconst_0
/*     */     //   833: aload_0
/*     */     //   834: getfield coneSlope : F
/*     */     //   837: fconst_0
/*     */     //   838: fcmpg
/*     */     //   839: ifge -> 846
/*     */     //   842: iconst_1
/*     */     //   843: goto -> 847
/*     */     //   846: iconst_0
/*     */     //   847: if_icmpne -> 1055
/*     */     //   850: ldc2_w NaN
/*     */     //   853: dstore #14
/*     */     //   855: goto -> 1055
/*     */     //   858: dload #23
/*     */     //   860: dconst_0
/*     */     //   861: dcmpg
/*     */     //   862: ifge -> 873
/*     */     //   865: ldc2_w NaN
/*     */     //   868: dstore #14
/*     */     //   870: goto -> 1055
/*     */     //   873: dload #23
/*     */     //   875: invokestatic sqrt : (D)D
/*     */     //   878: dstore #25
/*     */     //   880: dload #19
/*     */     //   882: dneg
/*     */     //   883: dload #25
/*     */     //   885: dadd
/*     */     //   886: ldc2_w 2.0
/*     */     //   889: dload #21
/*     */     //   891: dmul
/*     */     //   892: ddiv
/*     */     //   893: dstore #27
/*     */     //   895: dload #19
/*     */     //   897: dneg
/*     */     //   898: dload #25
/*     */     //   900: dsub
/*     */     //   901: ldc2_w 2.0
/*     */     //   904: dload #21
/*     */     //   906: dmul
/*     */     //   907: ddiv
/*     */     //   908: dstore #29
/*     */     //   910: dload #27
/*     */     //   912: dconst_0
/*     */     //   913: dcmpg
/*     */     //   914: iflt -> 958
/*     */     //   917: aload #16
/*     */     //   919: getfield field_1351 : D
/*     */     //   922: dload #27
/*     */     //   924: aload #13
/*     */     //   926: getfield field_1351 : D
/*     */     //   929: dmul
/*     */     //   930: dadd
/*     */     //   931: dconst_0
/*     */     //   932: dcmpg
/*     */     //   933: ifge -> 940
/*     */     //   936: iconst_1
/*     */     //   937: goto -> 941
/*     */     //   940: iconst_0
/*     */     //   941: aload_0
/*     */     //   942: getfield coneSlope : F
/*     */     //   945: fconst_0
/*     */     //   946: fcmpg
/*     */     //   947: ifge -> 954
/*     */     //   950: iconst_1
/*     */     //   951: goto -> 955
/*     */     //   954: iconst_0
/*     */     //   955: if_icmpne -> 963
/*     */     //   958: ldc2_w NaN
/*     */     //   961: dstore #27
/*     */     //   963: dload #29
/*     */     //   965: dconst_0
/*     */     //   966: dcmpg
/*     */     //   967: iflt -> 1011
/*     */     //   970: aload #16
/*     */     //   972: getfield field_1351 : D
/*     */     //   975: dload #29
/*     */     //   977: aload #13
/*     */     //   979: getfield field_1351 : D
/*     */     //   982: dmul
/*     */     //   983: dadd
/*     */     //   984: dconst_0
/*     */     //   985: dcmpg
/*     */     //   986: ifge -> 993
/*     */     //   989: iconst_1
/*     */     //   990: goto -> 994
/*     */     //   993: iconst_0
/*     */     //   994: aload_0
/*     */     //   995: getfield coneSlope : F
/*     */     //   998: fconst_0
/*     */     //   999: fcmpg
/*     */     //   1000: ifge -> 1007
/*     */     //   1003: iconst_1
/*     */     //   1004: goto -> 1008
/*     */     //   1007: iconst_0
/*     */     //   1008: if_icmpne -> 1016
/*     */     //   1011: ldc2_w NaN
/*     */     //   1014: dstore #29
/*     */     //   1016: dload #27
/*     */     //   1018: invokestatic isFinite : (D)Z
/*     */     //   1021: ifne -> 1031
/*     */     //   1024: dload #29
/*     */     //   1026: dstore #14
/*     */     //   1028: goto -> 1055
/*     */     //   1031: dload #29
/*     */     //   1033: invokestatic isFinite : (D)Z
/*     */     //   1036: ifne -> 1046
/*     */     //   1039: dload #27
/*     */     //   1041: dstore #14
/*     */     //   1043: goto -> 1055
/*     */     //   1046: dload #27
/*     */     //   1048: dload #29
/*     */     //   1050: invokestatic min : (DD)D
/*     */     //   1053: dstore #14
/*     */     //   1055: dload #14
/*     */     //   1057: dconst_0
/*     */     //   1058: dcmpl
/*     */     //   1059: ifle -> 1223
/*     */     //   1062: dload #14
/*     */     //   1064: ldc2_w 1024.0
/*     */     //   1067: dcmpg
/*     */     //   1068: ifge -> 1223
/*     */     //   1071: aload #12
/*     */     //   1073: getfield field_1352 : D
/*     */     //   1076: dload #14
/*     */     //   1078: aload #13
/*     */     //   1080: getfield field_1352 : D
/*     */     //   1083: dmul
/*     */     //   1084: dadd
/*     */     //   1085: invokestatic round : (D)J
/*     */     //   1088: l2i
/*     */     //   1089: istore #16
/*     */     //   1091: aload #12
/*     */     //   1093: getfield field_1351 : D
/*     */     //   1096: dload #14
/*     */     //   1098: aload #13
/*     */     //   1100: getfield field_1351 : D
/*     */     //   1103: dmul
/*     */     //   1104: dadd
/*     */     //   1105: invokestatic round : (D)J
/*     */     //   1108: l2i
/*     */     //   1109: istore #17
/*     */     //   1111: aload #12
/*     */     //   1113: getfield field_1350 : D
/*     */     //   1116: dload #14
/*     */     //   1118: aload #13
/*     */     //   1120: getfield field_1350 : D
/*     */     //   1123: dmul
/*     */     //   1124: dadd
/*     */     //   1125: invokestatic round : (D)J
/*     */     //   1128: l2i
/*     */     //   1129: istore #18
/*     */     //   1131: aload_0
/*     */     //   1132: getfield lastPosition : Lnet/minecraft/class_2338;
/*     */     //   1135: ifnonnull -> 1176
/*     */     //   1138: aload_0
/*     */     //   1139: aload #7
/*     */     //   1141: iload #9
/*     */     //   1143: iload #10
/*     */     //   1145: aload #11
/*     */     //   1147: iload #16
/*     */     //   1149: iload #17
/*     */     //   1151: iload #18
/*     */     //   1153: invokevirtual apply : (Lnet/minecraft/class_638;IILnet/minecraft/class_2338$class_2339;III)V
/*     */     //   1156: aload_0
/*     */     //   1157: new net/minecraft/class_2338
/*     */     //   1160: dup
/*     */     //   1161: iload #16
/*     */     //   1163: iload #17
/*     */     //   1165: iload #18
/*     */     //   1167: invokespecial <init> : (III)V
/*     */     //   1170: putfield lastPosition : Lnet/minecraft/class_2338;
/*     */     //   1173: goto -> 1220
/*     */     //   1176: new net/minecraft/class_2338
/*     */     //   1179: dup
/*     */     //   1180: iload #16
/*     */     //   1182: iload #17
/*     */     //   1184: iload #18
/*     */     //   1186: invokespecial <init> : (III)V
/*     */     //   1189: astore #19
/*     */     //   1191: aload_0
/*     */     //   1192: getfield lastPosition : Lnet/minecraft/class_2338;
/*     */     //   1195: aload #19
/*     */     //   1197: aload_0
/*     */     //   1198: aload #7
/*     */     //   1200: iload #9
/*     */     //   1202: iload #10
/*     */     //   1204: aload #11
/*     */     //   1206: <illegal opcode> accept : (Lcom/moulberry/axiom/tools/slope/SlopeTool;Lnet/minecraft/class_638;IILnet/minecraft/class_2338$class_2339;)Lcom/moulberry/axiomclientapi/funcinterfaces/TriIntConsumer;
/*     */     //   1211: invokestatic ddaSkipFrom : (Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;Lcom/moulberry/axiomclientapi/funcinterfaces/TriIntConsumer;)V
/*     */     //   1214: aload_0
/*     */     //   1215: aload #19
/*     */     //   1217: putfield lastPosition : Lnet/minecraft/class_2338;
/*     */     //   1220: goto -> 1228
/*     */     //   1223: aload_0
/*     */     //   1224: aconst_null
/*     */     //   1225: putfield lastPosition : Lnet/minecraft/class_2338;
/*     */     //   1228: aload_0
/*     */     //   1229: getfield currentTargetPos : Lnet/minecraft/class_2338;
/*     */     //   1232: ifnull -> 1334
/*     */     //   1235: aload_0
/*     */     //   1236: getfield gridBuffer : Lcom/moulberry/axiom/core_rendering/AxiomDrawBuffer;
/*     */     //   1239: ifnonnull -> 1246
/*     */     //   1242: aload_0
/*     */     //   1243: invokevirtual renderGridBuffer : ()V
/*     */     //   1246: aload #5
/*     */     //   1248: invokevirtual method_22903 : ()V
/*     */     //   1251: aload #5
/*     */     //   1253: aload_0
/*     */     //   1254: getfield currentTargetPos : Lnet/minecraft/class_2338;
/*     */     //   1257: invokevirtual method_10263 : ()I
/*     */     //   1260: i2d
/*     */     //   1261: aload_1
/*     */     //   1262: invokevirtual method_19326 : ()Lnet/minecraft/class_243;
/*     */     //   1265: getfield field_1352 : D
/*     */     //   1268: dsub
/*     */     //   1269: aload_0
/*     */     //   1270: getfield currentTargetPos : Lnet/minecraft/class_2338;
/*     */     //   1273: invokevirtual method_10264 : ()I
/*     */     //   1276: i2d
/*     */     //   1277: aload_1
/*     */     //   1278: invokevirtual method_19326 : ()Lnet/minecraft/class_243;
/*     */     //   1281: getfield field_1351 : D
/*     */     //   1284: dsub
/*     */     //   1285: aload_0
/*     */     //   1286: getfield currentTargetPos : Lnet/minecraft/class_2338;
/*     */     //   1289: invokevirtual method_10260 : ()I
/*     */     //   1292: i2d
/*     */     //   1293: aload_1
/*     */     //   1294: invokevirtual method_19326 : ()Lnet/minecraft/class_243;
/*     */     //   1297: getfield field_1350 : D
/*     */     //   1300: dsub
/*     */     //   1301: invokevirtual method_22904 : (DDD)V
/*     */     //   1304: aload #5
/*     */     //   1306: invokevirtual method_23760 : ()Lnet/minecraft/class_4587$class_4665;
/*     */     //   1309: invokevirtual method_23761 : ()Lorg/joml/Matrix4f;
/*     */     //   1312: invokestatic pushModelViewMatrix : (Lorg/joml/Matrix4f;)V
/*     */     //   1315: invokestatic pushDisableFog : ()V
/*     */     //   1318: getstatic com/moulberry/axiom/core_rendering/AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH : Lcom/moulberry/axiom/core_rendering/AxiomRenderPipeline;
/*     */     //   1321: aload_0
/*     */     //   1322: getfield gridBuffer : Lcom/moulberry/axiom/core_rendering/AxiomDrawBuffer;
/*     */     //   1325: invokevirtual render : (Lcom/moulberry/axiom/core_rendering/AxiomDrawBuffer;)V
/*     */     //   1328: invokestatic popDisableFog : ()V
/*     */     //   1331: invokestatic popModelViewStack : ()V
/*     */     //   1334: aload #5
/*     */     //   1336: invokevirtual method_22909 : ()V
/*     */     //   1339: lload_3
/*     */     //   1340: l2f
/*     */     //   1341: ldc_w 1000000.0
/*     */     //   1344: fdiv
/*     */     //   1345: ldc_w 50.0
/*     */     //   1348: fdiv
/*     */     //   1349: ldc_w 8.0
/*     */     //   1352: fdiv
/*     */     //   1353: f2d
/*     */     //   1354: invokestatic sin : (D)D
/*     */     //   1357: d2f
/*     */     //   1358: fstore #14
/*     */     //   1360: aload_0
/*     */     //   1361: getfield heightmapApplier : Lcom/moulberry/axiom/tools/HeightmapApplier;
/*     */     //   1364: invokevirtual update : ()V
/*     */     //   1367: aload_0
/*     */     //   1368: getfield heightmapApplier : Lcom/moulberry/axiom/tools/HeightmapApplier;
/*     */     //   1371: getfield blockRegion : Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion;
/*     */     //   1374: aload_1
/*     */     //   1375: getstatic net/minecraft/class_243.field_1353 : Lnet/minecraft/class_243;
/*     */     //   1378: aload #5
/*     */     //   1380: aload #6
/*     */     //   1382: ldc_w 0.75
/*     */     //   1385: fload #14
/*     */     //   1387: ldc_w 0.25
/*     */     //   1390: fmul
/*     */     //   1391: fadd
/*     */     //   1392: ldc_w 0.3
/*     */     //   1395: fload #14
/*     */     //   1397: ldc_w 0.2
/*     */     //   1400: fmul
/*     */     //   1401: fsub
/*     */     //   1402: invokevirtual render : (Lnet/minecraft/class_4184;Lnet/minecraft/class_243;Lnet/minecraft/class_4587;Lorg/joml/Matrix4f;FF)V
/*     */     //   1405: aload_0
/*     */     //   1406: getfield heightmapApplier : Lcom/moulberry/axiom/tools/HeightmapApplier;
/*     */     //   1409: getfield removeRegion : Lcom/moulberry/axiom/render/regions/ChunkedBooleanRegion;
/*     */     //   1412: aload_1
/*     */     //   1413: getstatic net/minecraft/class_243.field_1353 : Lnet/minecraft/class_243;
/*     */     //   1416: aload #5
/*     */     //   1418: aload #6
/*     */     //   1420: lload_3
/*     */     //   1421: bipush #8
/*     */     //   1423: invokevirtual render : (Lnet/minecraft/class_4184;Lnet/minecraft/class_243;Lnet/minecraft/class_4587;Lorg/joml/Matrix4f;JI)V
/*     */     //   1426: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #195	-> 0
/*     */     //   #197	-> 10
/*     */     //   #198	-> 17
/*     */     //   #199	-> 25
/*     */     //   #200	-> 30
/*     */     //   #203	-> 31
/*     */     //   #204	-> 39
/*     */     //   #206	-> 47
/*     */     //   #207	-> 65
/*     */     //   #208	-> 71
/*     */     //   #209	-> 77
/*     */     //   #211	-> 84
/*     */     //   #212	-> 101
/*     */     //   #213	-> 113
/*     */     //   #214	-> 125
/*     */     //   #215	-> 143
/*     */     //   #216	-> 155
/*     */     //   #215	-> 169
/*     */     //   #213	-> 175
/*     */     //   #212	-> 181
/*     */     //   #223	-> 187
/*     */     //   #224	-> 194
/*     */     //   #225	-> 216
/*     */     //   #227	-> 230
/*     */     //   #229	-> 252
/*     */     //   #230	-> 261
/*     */     //   #231	-> 268
/*     */     //   #232	-> 275
/*     */     //   #233	-> 294
/*     */     //   #234	-> 311
/*     */     //   #235	-> 323
/*     */     //   #236	-> 327
/*     */     //   #237	-> 330
/*     */     //   #238	-> 338
/*     */     //   #239	-> 344
/*     */     //   #240	-> 352
/*     */     //   #242	-> 358
/*     */     //   #243	-> 366
/*     */     //   #245	-> 374
/*     */     //   #247	-> 383
/*     */     //   #248	-> 390
/*     */     //   #249	-> 395
/*     */     //   #251	-> 400
/*     */     //   #252	-> 407
/*     */     //   #254	-> 451
/*     */     //   #255	-> 494
/*     */     //   #256	-> 506
/*     */     //   #258	-> 531
/*     */     //   #260	-> 536
/*     */     //   #261	-> 539
/*     */     //   #262	-> 545
/*     */     //   #263	-> 558
/*     */     //   #264	-> 571
/*     */     //   #261	-> 580
/*     */     //   #267	-> 585
/*     */     //   #268	-> 633
/*     */     //   #269	-> 693
/*     */     //   #271	-> 741
/*     */     //   #272	-> 753
/*     */     //   #274	-> 761
/*     */     //   #276	-> 778
/*     */     //   #277	-> 790
/*     */     //   #278	-> 802
/*     */     //   #279	-> 850
/*     */     //   #281	-> 858
/*     */     //   #282	-> 865
/*     */     //   #284	-> 873
/*     */     //   #285	-> 880
/*     */     //   #286	-> 895
/*     */     //   #288	-> 910
/*     */     //   #289	-> 958
/*     */     //   #291	-> 963
/*     */     //   #292	-> 1011
/*     */     //   #295	-> 1016
/*     */     //   #296	-> 1024
/*     */     //   #297	-> 1031
/*     */     //   #298	-> 1039
/*     */     //   #300	-> 1046
/*     */     //   #306	-> 1055
/*     */     //   #307	-> 1071
/*     */     //   #308	-> 1091
/*     */     //   #309	-> 1111
/*     */     //   #311	-> 1131
/*     */     //   #312	-> 1138
/*     */     //   #313	-> 1156
/*     */     //   #315	-> 1176
/*     */     //   #316	-> 1191
/*     */     //   #318	-> 1214
/*     */     //   #320	-> 1220
/*     */     //   #321	-> 1223
/*     */     //   #326	-> 1228
/*     */     //   #327	-> 1235
/*     */     //   #328	-> 1242
/*     */     //   #331	-> 1246
/*     */     //   #332	-> 1251
/*     */     //   #334	-> 1304
/*     */     //   #336	-> 1315
/*     */     //   #337	-> 1318
/*     */     //   #338	-> 1328
/*     */     //   #340	-> 1331
/*     */     //   #343	-> 1334
/*     */     //   #345	-> 1339
/*     */     //   #346	-> 1360
/*     */     //   #347	-> 1367
/*     */     //   #348	-> 1405
/*     */     //   #350	-> 1426
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   148	27	13	y	I
/*     */     //   118	63	12	z	I
/*     */     //   106	81	11	x	I
/*     */     //   101	86	10	maxRadiusSq	F
/*     */     //   25	227	7	result	Lcom/moulberry/axiom/RayCaster$RaycastResult;
/*     */     //   39	213	8	radius	I
/*     */     //   47	205	9	height	I
/*     */     //   294	33	7	countString	Ljava/lang/String;
/*     */     //   311	16	8	historyDescription	Ljava/lang/String;
/*     */     //   528	3	14	t	D
/*     */     //   451	85	16	y0	F
/*     */     //   494	42	17	denom	D
/*     */     //   536	3	14	t	D
/*     */     //   758	3	14	t	D
/*     */     //   802	56	14	t	D
/*     */     //   870	3	14	t	D
/*     */     //   1028	3	14	t	D
/*     */     //   1043	3	14	t	D
/*     */     //   880	175	25	sqrt	D
/*     */     //   895	160	27	t1	D
/*     */     //   910	145	29	t2	D
/*     */     //   778	277	23	discrim	D
/*     */     //   585	470	16	from	Lnet/minecraft/class_243;
/*     */     //   633	422	17	c	D
/*     */     //   693	362	19	b	D
/*     */     //   741	314	21	a	D
/*     */     //   1191	29	19	newPosition	Lnet/minecraft/class_2338;
/*     */     //   1091	129	16	intersectionX	I
/*     */     //   1111	109	17	intersectionY	I
/*     */     //   1131	89	18	intersectionZ	I
/*     */     //   1055	173	14	t	D
/*     */     //   338	1088	7	level	Lnet/minecraft/class_638;
/*     */     //   352	1074	8	player	Lnet/minecraft/class_746;
/*     */     //   366	1060	9	radius	I
/*     */     //   374	1052	10	height	I
/*     */     //   383	1043	11	mutableBlockPos	Lnet/minecraft/class_2338$class_2339;
/*     */     //   390	1036	12	lookFrom	Lnet/minecraft/class_243;
/*     */     //   395	1031	13	look	Lnet/minecraft/class_243;
/*     */     //   1360	66	14	opacity	F
/*     */     //   0	1427	0	this	Lcom/moulberry/axiom/tools/slope/SlopeTool;
/*     */     //   0	1427	1	camera	Lnet/minecraft/class_4184;
/*     */     //   0	1427	2	tickDelta	F
/*     */     //   0	1427	3	time	J
/*     */     //   0	1427	5	matrix	Lnet/minecraft/class_4587;
/*     */     //   0	1427	6	projection	Lorg/joml/Matrix4f;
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
/*     */   
/*     */   private void renderTargetTrianglePreview(class_4184 camera, class_4587 matrix, Matrix4f projection, RayCaster.RaycastResult result) {
/* 353 */     class_243 from = this.pendingTargetPosVec3;
/* 354 */     class_243 to = result.worldPos();
/* 355 */     class_243 mid = from.method_35590(to, 0.5D);
/* 356 */     from = from.method_1020(mid);
/* 357 */     to = to.method_1020(mid);
/*     */     
/* 359 */     double dx = to.field_1352 - from.field_1352;
/* 360 */     double dy = to.field_1351 - from.field_1351;
/* 361 */     double dz = to.field_1350 - from.field_1350;
/* 362 */     double horzDist = Math.sqrt(dx * dx + dz * dz);
/* 363 */     double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
/*     */     
/* 365 */     float nx = (float)(dx / dist);
/* 366 */     float ny = (float)(dy / dist);
/* 367 */     float nz = (float)(dz / dist);
/* 368 */     float nxh = (float)(dx / horzDist);
/* 369 */     float nzh = (float)(dz / horzDist);
/*     */     
/* 371 */     matrix.method_22903();
/* 372 */     matrix.method_22904(mid.field_1352 - (camera.method_19326()).field_1352, mid.field_1351 - (camera.method_19326()).field_1351, mid.field_1350 - (camera.method_19326()).field_1350);
/* 373 */     class_4587.class_4665 pose = matrix.method_23760();
/*     */     
/* 375 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 376 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 377 */     bufferBuilder.method_56824(pose, (float)from.field_1352, (float)from.field_1351, (float)from.field_1350)
/* 378 */       .method_39415(-2147418368).method_60831(pose, nx, ny, nz);
/* 379 */     bufferBuilder.method_56824(pose, (float)to.field_1352, (float)to.field_1351, (float)to.field_1350)
/* 380 */       .method_39415(-2147418368).method_60831(pose, nx, ny, nz);
/* 381 */     bufferBuilder.method_56824(pose, (float)from.field_1352, (float)from.field_1351, (float)from.field_1350)
/* 382 */       .method_39415(-2147418368).method_60831(pose, 0.0F, 1.0F, 0.0F);
/* 383 */     bufferBuilder.method_56824(pose, (float)from.field_1352, (float)to.field_1351, (float)from.field_1350)
/* 384 */       .method_39415(-2147418368).method_60831(pose, 0.0F, 1.0F, 0.0F);
/* 385 */     bufferBuilder.method_56824(pose, (float)from.field_1352, (float)to.field_1351, (float)from.field_1350)
/* 386 */       .method_39415(-2147418368).method_60831(pose, nxh, 0.0F, nzh);
/* 387 */     bufferBuilder.method_56824(pose, (float)to.field_1352, (float)to.field_1351, (float)to.field_1350)
/* 388 */       .method_39415(-2147418368).method_60831(pose, nxh, 0.0F, nzh);
/* 389 */     class_9801 meshData = bufferBuilder.method_60794();
/*     */     
/* 391 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/* 392 */     AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH, null, meshData, false);
/* 393 */     AxiomRenderer.setShaderColour(0.66F, 0.66F, 0.66F, 0.875F);
/* 394 */     AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_IGNORE_DEPTH, null, meshData, true);
/* 395 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     
/* 397 */     renderInfoText(matrix, projection, result, from, to);
/*     */     
/* 399 */     matrix.method_22909();
/*     */   }
/*     */   
/*     */   private void renderInfoText(class_4587 matrix, Matrix4f projection, RayCaster.RaycastResult result, class_243 from, class_243 to) {
/* 403 */     ProjectedText.setupProjectedText();
/*     */     
/* 405 */     int targetHeight = Math.abs(this.pendingTargetPos.method_10264() - result.getBlockPos().method_10264());
/* 406 */     if (targetHeight > 0) {
/* 407 */       ProjectedText.renderProjectedText(String.valueOf(targetHeight), matrix, projection, (float)from.field_1352, (float)(from.field_1351 + to.field_1351) / 2.0F, (float)from.field_1350);
/*     */     }
/*     */ 
/*     */     
/* 411 */     int dx = this.pendingTargetPos.method_10263() - result.getBlockPos().method_10263();
/* 412 */     int dz = this.pendingTargetPos.method_10260() - result.getBlockPos().method_10260();
/* 413 */     float targetHorizontalDistance = (float)Math.sqrt((dx * dx + dz * dz));
/* 414 */     if (targetHorizontalDistance > 0.0F) {
/* 415 */       ProjectedText.renderProjectedText(String.format("%.2f", new Object[] { Float.valueOf(targetHorizontalDistance) }), matrix, projection, (float)(from.field_1352 + to.field_1352) / 2.0F, (float)to.field_1351, (float)(from.field_1350 + to.field_1350) / 2.0F);
/*     */     }
/*     */ 
/*     */     
/* 419 */     float targetAngle = (float)Math.abs(Math.atan2(targetHeight, targetHorizontalDistance));
/* 420 */     ProjectedText.renderProjectedText(String.format("%.2f°", new Object[] { Double.valueOf(Math.toDegrees(targetAngle)) }), matrix, projection, (float)(from.field_1352 + to.field_1352) / 2.0F, (float)(from.field_1351 + to.field_1351) / 2.0F, (float)(from.field_1350 + to.field_1350) / 2.0F);
/*     */ 
/*     */     
/* 423 */     ProjectedText.finishProjectedText();
/*     */   }
/*     */   
/*     */   private void renderGridBuffer() {
/* 427 */     if (this.gridBuffer == null) {
/* 428 */       this.gridBuffer = new AxiomDrawBuffer(AxiomBufferUsage.STATIC_WRITE);
/*     */     }
/*     */     
/* 431 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 432 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*     */     
/* 434 */     int horzColour = -1438588720;
/* 435 */     int vertColour = -2147418368;
/*     */     
/* 437 */     if (this.shape == 0) {
/* 438 */       double angle = Math.atan2(this.planeNormal.field_1352, this.planeNormal.field_1350);
/*     */       
/* 440 */       for (int h = -256; h <= 256; h += 8) {
/* 441 */         float x1 = (float)(h * Math.sin(angle) - 256.0D * Math.cos(angle));
/* 442 */         float x2 = (float)(h * Math.sin(angle) + 256.0D * Math.cos(angle));
/* 443 */         float z1 = (float)(h * Math.cos(angle) + 256.0D * Math.sin(angle));
/* 444 */         float z2 = (float)(h * Math.cos(angle) - 256.0D * Math.sin(angle));
/*     */         
/* 446 */         x1 = (float)(x1 + this.currentTargetPos.method_10263() + 0.5D);
/* 447 */         x2 = (float)(x2 + this.currentTargetPos.method_10263() + 0.5D);
/* 448 */         z1 = (float)(z1 + this.currentTargetPos.method_10260() + 0.5D);
/* 449 */         z2 = (float)(z2 + this.currentTargetPos.method_10260() + 0.5D);
/*     */         
/* 451 */         float y1 = -((float)(((x1 + 0.5D) * this.planeNormal.field_1352 + (z1 + 0.5D) * this.planeNormal.field_1350 + this.planarK) / this.planeNormal.field_1351)) - this.currentTargetPos.method_10264();
/* 452 */         float y2 = -((float)(((x2 + 0.5D) * this.planeNormal.field_1352 + (z2 + 0.5D) * this.planeNormal.field_1350 + this.planarK) / this.planeNormal.field_1351)) - this.currentTargetPos.method_10264();
/*     */         
/* 454 */         x1 -= this.currentTargetPos.method_10263();
/* 455 */         x2 -= this.currentTargetPos.method_10263();
/* 456 */         z1 -= this.currentTargetPos.method_10260();
/* 457 */         z2 -= this.currentTargetPos.method_10260();
/*     */         
/* 459 */         float dx = x2 - x1;
/* 460 */         float dy = y2 - y1;
/* 461 */         float dz = z2 - z1;
/* 462 */         float distance = (float)Math.sqrt((dx * dx + dz * dz + dy * dy));
/* 463 */         float nx = dx / distance;
/* 464 */         float ny = dy / distance;
/* 465 */         float nz = dz / distance;
/*     */         
/* 467 */         bufferBuilder.method_22912(x1, y1, z1).method_39415(horzColour).method_22914(nx, ny, nz);
/* 468 */         bufferBuilder.method_22912(x1 + dx * 0.25F, y1 + dy * 0.25F, z1 + dz * 0.25F).method_39415(horzColour).method_22914(nx, ny, nz);
/* 469 */         bufferBuilder.method_22912(x1 + dx * 0.25F, y1 + dy * 0.25F, z1 + dz * 0.25F).method_39415(horzColour).method_22914(nx, ny, nz);
/* 470 */         bufferBuilder.method_22912(x1 + dx * 0.5F, y1 + dy * 0.5F, z1 + dz * 0.5F).method_39415(horzColour).method_22914(nx, ny, nz);
/* 471 */         bufferBuilder.method_22912(x1 + dx * 0.5F, y1 + dy * 0.5F, z1 + dz * 0.5F).method_39415(horzColour).method_22914(nx, ny, nz);
/* 472 */         bufferBuilder.method_22912(x1 + dx * 0.75F, y1 + dy * 0.75F, z1 + dz * 0.75F).method_39415(horzColour).method_22914(nx, ny, nz);
/* 473 */         bufferBuilder.method_22912(x1 + dx * 0.75F, y1 + dy * 0.75F, z1 + dz * 0.75F).method_39415(horzColour).method_22914(nx, ny, nz);
/* 474 */         bufferBuilder.method_22912(x2, y2, z2).method_39415(horzColour).method_22914(nx, ny, nz);
/*     */       } 
/*     */       
/* 477 */       angle += 1.5707963267948966D;
/*     */       
/* 479 */       for (int v = -256; v <= 256; v += 8) {
/* 480 */         float x1 = (float)(v * Math.sin(angle) - 256.0D * Math.cos(angle));
/* 481 */         float x2 = (float)(v * Math.sin(angle) + 256.0D * Math.cos(angle));
/* 482 */         float z1 = (float)(v * Math.cos(angle) + 256.0D * Math.sin(angle));
/* 483 */         float z2 = (float)(v * Math.cos(angle) - 256.0D * Math.sin(angle));
/*     */         
/* 485 */         x1 = (float)(x1 + this.currentTargetPos.method_10263() + 0.5D);
/* 486 */         x2 = (float)(x2 + this.currentTargetPos.method_10263() + 0.5D);
/* 487 */         z1 = (float)(z1 + this.currentTargetPos.method_10260() + 0.5D);
/* 488 */         z2 = (float)(z2 + this.currentTargetPos.method_10260() + 0.5D);
/*     */         
/* 490 */         float y1 = -((float)(((x1 + 0.5D) * this.planeNormal.field_1352 + (z1 + 0.5D) * this.planeNormal.field_1350 + this.planarK) / this.planeNormal.field_1351)) - this.currentTargetPos.method_10264();
/* 491 */         float y2 = -((float)(((x2 + 0.5D) * this.planeNormal.field_1352 + (z2 + 0.5D) * this.planeNormal.field_1350 + this.planarK) / this.planeNormal.field_1351)) - this.currentTargetPos.method_10264();
/*     */         
/* 493 */         x1 -= this.currentTargetPos.method_10263();
/* 494 */         x2 -= this.currentTargetPos.method_10263();
/* 495 */         z1 -= this.currentTargetPos.method_10260();
/* 496 */         z2 -= this.currentTargetPos.method_10260();
/*     */         
/* 498 */         float dx = x2 - x1;
/* 499 */         float dy = y2 - y1;
/* 500 */         float dz = z2 - z1;
/* 501 */         float distance = (float)Math.sqrt((dx * dx + dz * dz + dy * dy));
/* 502 */         float nx = dx / distance;
/* 503 */         float ny = dy / distance;
/* 504 */         float nz = dz / distance;
/*     */         
/* 506 */         bufferBuilder.method_22912(x1, y1, z1).method_39415(vertColour).method_22914(nx, ny, nz);
/* 507 */         bufferBuilder.method_22912(x1 + dx * 0.25F, y1 + dy * 0.25F, z1 + dz * 0.25F).method_39415(vertColour).method_22914(nx, ny, nz);
/* 508 */         bufferBuilder.method_22912(x1 + dx * 0.25F, y1 + dy * 0.25F, z1 + dz * 0.25F).method_39415(vertColour).method_22914(nx, ny, nz);
/* 509 */         bufferBuilder.method_22912(x1 + dx * 0.5F, y1 + dy * 0.5F, z1 + dz * 0.5F).method_39415(vertColour).method_22914(nx, ny, nz);
/* 510 */         bufferBuilder.method_22912(x1 + dx * 0.5F, y1 + dy * 0.5F, z1 + dz * 0.5F).method_39415(vertColour).method_22914(nx, ny, nz);
/* 511 */         bufferBuilder.method_22912(x1 + dx * 0.75F, y1 + dy * 0.75F, z1 + dz * 0.75F).method_39415(vertColour).method_22914(nx, ny, nz);
/* 512 */         bufferBuilder.method_22912(x1 + dx * 0.75F, y1 + dy * 0.75F, z1 + dz * 0.75F).method_39415(vertColour).method_22914(nx, ny, nz);
/* 513 */         bufferBuilder.method_22912(x2, y2, z2).method_39415(vertColour).method_22914(nx, ny, nz);
/*     */       } 
/*     */     } else {
/* 516 */       for (int angle = 0; angle < 360; angle += 8) {
/* 517 */         float sin = (float)Math.sin(Math.toRadians(angle));
/* 518 */         float cos = (float)Math.cos(Math.toRadians(angle));
/* 519 */         float sinPlus8 = (float)Math.sin(Math.toRadians((angle + 8)));
/* 520 */         float cosPlus8 = (float)Math.cos(Math.toRadians((angle + 8)));
/*     */ 
/*     */         
/* 523 */         for (int v = 8; v <= 256; v += 8) {
/* 524 */           float y = 0.5F - this.coneSlope * v;
/*     */           
/* 526 */           float f1 = 0.5F + v * sin;
/* 527 */           float f2 = 0.5F + v * cos;
/*     */           
/* 529 */           float f3 = 0.5F + v * sinPlus8;
/* 530 */           float f4 = 0.5F + v * cosPlus8;
/*     */           
/* 532 */           float f5 = f3 - f1;
/* 533 */           float f6 = f4 - f2;
/* 534 */           float f7 = (float)Math.sqrt((f5 * f5 + f6 * f6));
/* 535 */           float f8 = f5 / f7;
/* 536 */           float f9 = f6 / f7;
/*     */           
/* 538 */           bufferBuilder.method_22912(f1, y, f2).method_39415(horzColour).method_22914(f8, 0.0F, f9);
/* 539 */           bufferBuilder.method_22912(f1 + f5 * 0.25F, y, f2 + f6 * 0.25F).method_39415(horzColour).method_22914(f8, 0.0F, f9);
/* 540 */           bufferBuilder.method_22912(f1 + f5 * 0.25F, y, f2 + f6 * 0.25F).method_39415(horzColour).method_22914(f8, 0.0F, f9);
/* 541 */           bufferBuilder.method_22912(f1 + f5 * 0.5F, y, f2 + f6 * 0.5F).method_39415(horzColour).method_22914(f8, 0.0F, f9);
/* 542 */           bufferBuilder.method_22912(f1 + f5 * 0.5F, y, f2 + f6 * 0.5F).method_39415(horzColour).method_22914(f8, 0.0F, f9);
/* 543 */           bufferBuilder.method_22912(f1 + f5 * 0.75F, y, f2 + f6 * 0.75F).method_39415(horzColour).method_22914(f8, 0.0F, f9);
/* 544 */           bufferBuilder.method_22912(f1 + f5 * 0.75F, y, f2 + f6 * 0.75F).method_39415(horzColour).method_22914(f8, 0.0F, f9);
/* 545 */           bufferBuilder.method_22912(f3, y, f4).method_39415(horzColour).method_22914(f8, 0.0F, f9);
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 550 */         float x1 = 0.5F;
/* 551 */         float y1 = 0.5F;
/* 552 */         float z1 = 0.5F;
/*     */         
/* 554 */         float x2 = x1 + 256.0F * sin;
/* 555 */         float y2 = y1 - this.coneSlope * 256.0F;
/* 556 */         float z2 = z1 + 256.0F * cos;
/*     */         
/* 558 */         float dx = x2 - x1;
/* 559 */         float dy = y2 - y1;
/* 560 */         float dz = z2 - z1;
/* 561 */         float distance = (float)Math.sqrt((dx * dx + dz * dz + dy * dy));
/* 562 */         float nx = dx / distance;
/* 563 */         float ny = dy / distance;
/* 564 */         float nz = dz / distance;
/*     */         
/* 566 */         bufferBuilder.method_22912(x1, y1, z1).method_39415(vertColour).method_22914(nx, ny, nz);
/* 567 */         bufferBuilder.method_22912(x1 + dx * 0.25F, y1 + dy * 0.25F, z1 + dz * 0.25F).method_39415(vertColour).method_22914(nx, ny, nz);
/* 568 */         bufferBuilder.method_22912(x1 + dx * 0.25F, y1 + dy * 0.25F, z1 + dz * 0.25F).method_39415(vertColour).method_22914(nx, ny, nz);
/* 569 */         bufferBuilder.method_22912(x1 + dx * 0.5F, y1 + dy * 0.5F, z1 + dz * 0.5F).method_39415(vertColour).method_22914(nx, ny, nz);
/* 570 */         bufferBuilder.method_22912(x1 + dx * 0.5F, y1 + dy * 0.5F, z1 + dz * 0.5F).method_39415(vertColour).method_22914(nx, ny, nz);
/* 571 */         bufferBuilder.method_22912(x1 + dx * 0.75F, y1 + dy * 0.75F, z1 + dz * 0.75F).method_39415(vertColour).method_22914(nx, ny, nz);
/* 572 */         bufferBuilder.method_22912(x1 + dx * 0.75F, y1 + dy * 0.75F, z1 + dz * 0.75F).method_39415(vertColour).method_22914(nx, ny, nz);
/* 573 */         bufferBuilder.method_22912(x2, y2, z2).method_39415(vertColour).method_22914(nx, ny, nz);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 578 */     class_9801 meshData = bufferBuilder.method_60794();
/* 579 */     if (meshData != null) {
/* 580 */       this.gridBuffer.upload(meshData);
/*     */     }
/*     */   }
/*     */   
/*     */   private void apply(class_638 level, int maxRadius, int height, class_2338.class_2339 mutableBlockPos, int x, int y, int z) {
/* 585 */     float maxRadiusSq = (maxRadius + 0.5F) * (maxRadius + 0.5F);
/* 586 */     float expandedMaxRadiusSq = (maxRadius + 1.5F) * (maxRadius + 1.5F);
/*     */     
/* 588 */     if (this.cachedSourceMask == null) {
/* 589 */       this.cachedSourceMask = MaskManager.getSourceMask();
/* 590 */       this.cachedMaskContext = new MaskContext((class_1937)level);
/*     */     } 
/*     */     
/* 593 */     for (int xo = -maxRadius - 1; xo <= maxRadius + 1; xo++) {
/*     */       int zo;
/* 595 */       label65: for (zo = -maxRadius - 1; zo <= maxRadius + 1; zo++) {
/* 596 */         int radiusSq = xo * xo + zo * zo;
/* 597 */         if (radiusSq <= expandedMaxRadiusSq) {
/*     */           double desiredY;
/* 599 */           if (this.shape == 0) {
/* 600 */             desiredY = -(((x + xo) + 0.5D) * this.planeNormal.field_1352 + ((z + zo) + 0.5D) * this.planeNormal.field_1350 + this.planarK) / this.planeNormal.field_1351;
/*     */           } else {
/* 602 */             int dx = x + xo - this.currentTargetPos.method_10263();
/* 603 */             int dz = z + zo - this.currentTargetPos.method_10260();
/* 604 */             desiredY = 0.5D + this.currentTargetPos.method_10264() - this.coneSlope * Math.sqrt((dx * dx + dz * dz));
/*     */           } 
/*     */           
/* 607 */           int currentOriginalHeight = this.heightmapApplier.getOriginalY(x + xo, z + zo);
/* 608 */           if (currentOriginalHeight != Integer.MIN_VALUE) {
/* 609 */             if (radiusSq <= maxRadiusSq) {
/* 610 */               float falloff = this.falloffLut[radiusSq * (this.falloffLutSize - 1) / (maxRadius * maxRadius + maxRadius)];
/* 611 */               int newY = (int)Math.floor((currentOriginalHeight + 0.5D) * (1.0F - falloff) + desiredY * falloff);
/*     */               
/* 613 */               if (this.raiseLowerMode[0] == 0) {
/* 614 */                 newY = Math.max(newY, currentOriginalHeight);
/* 615 */               } else if (this.raiseLowerMode[0] == 1) {
/* 616 */                 newY = Math.min(newY, currentOriginalHeight);
/*     */               } 
/*     */               
/* 619 */               int oldModifiedHeight = this.heightmapApplier.getModifiedY(x + xo, z + zo);
/*     */               
/* 621 */               if (oldModifiedHeight == Integer.MIN_VALUE) {
/* 622 */                 this.heightmapApplier.setModifiedY(x + xo, z + zo, newY);
/*     */               } else {
/* 624 */                 double newDesiredDelta = Math.abs(newY - desiredY);
/* 625 */                 double oldDesiredDelta = Math.abs(oldModifiedHeight - desiredY);
/* 626 */                 if (newDesiredDelta < oldDesiredDelta) {
/* 627 */                   this.heightmapApplier.setModifiedY(x + xo, z + zo, newY);
/*     */                 }
/*     */               }
/*     */             
/*     */             } 
/*     */           } else {
/*     */             
/* 634 */             int motionBlockingHeight = level.method_8624(class_2902.class_2903.field_13197, x + xo, z + zo);
/* 635 */             int startY = Math.min(motionBlockingHeight, y + height);
/* 636 */             for (int h = startY; h >= y - height; h--) {
/* 637 */               mutableBlockPos.method_10103(x + xo, h, z + zo);
/* 638 */               class_2680 block = level.method_8320((class_2338)mutableBlockPos);
/*     */               
/* 640 */               if (block.method_51366()) {
/* 641 */                 if (radiusSq <= maxRadiusSq && this.cachedSourceMask.test(this.cachedMaskContext.reset(), x + xo, h, z + zo)) {
/* 642 */                   float falloff = this.falloffLut[radiusSq * (this.falloffLutSize - 1) / (maxRadius * maxRadius + maxRadius)];
/* 643 */                   int newY = (int)Math.floor((h + 0.5D) * (1.0F - falloff) + desiredY * falloff);
/*     */                   
/* 645 */                   if (this.raiseLowerMode[0] == 0) {
/* 646 */                     newY = Math.max(newY, h);
/* 647 */                   } else if (this.raiseLowerMode[0] == 1) {
/* 648 */                     newY = Math.min(newY, h);
/*     */                   } 
/*     */                   
/* 651 */                   this.heightmapApplier.setOriginalY(x + xo, z + zo, h);
/* 652 */                   this.heightmapApplier.setModifiedY(x + xo, z + zo, newY);
/*     */                   continue label65;
/*     */                 } 
/* 655 */                 int i = this.heightmapApplier.getModifiedY(x + xo, z + zo);
/* 656 */                 if (i == Integer.MIN_VALUE || i > h) {
/* 657 */                   this.heightmapApplier.setModifiedY(x + xo, z + zo, h);
/*     */                   
/*     */                   continue label65;
/*     */                 } 
/*     */                 
/*     */                 continue label65;
/*     */               } 
/*     */             } 
/* 665 */             int temporaryHeight = Math.min(motionBlockingHeight, y - height - 1);
/* 666 */             int oldModifiedY = this.heightmapApplier.getModifiedY(x + xo, z + zo);
/* 667 */             if (oldModifiedY == Integer.MIN_VALUE || oldModifiedY > temporaryHeight) {
/* 668 */               this.heightmapApplier.setModifiedY(x + xo, z + zo, temporaryHeight);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void displayImguiOptions() {
/* 677 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 678 */     boolean changed = ImGui.sliderInt(AxiomI18n.get("axiom.tool.generic.brush_radius"), this.radius, 1, 32);
/*     */     
/* 680 */     int[] modifiedHeight = { this.height[0] + 1 };
/* 681 */     changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.heightmap.y_limit"), modifiedHeight, 1, 64);
/* 682 */     this.height[0] = modifiedHeight[0] - 1;
/*     */     
/* 684 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.slope"));
/*     */     
/* 686 */     changed |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.elevation.mode"), this.raiseLowerMode, new String[] {
/* 687 */           AxiomI18n.get("axiom.tool.elevation.raise"), 
/* 688 */           AxiomI18n.get("axiom.tool.elevation.lower"), 
/* 689 */           AxiomI18n.get("axiom.tool.elevation.raise_and_lower")
/*     */         });
/*     */     
/* 692 */     changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.heightmap.smoothing"), this.smoothing, 0.0F, 1.0F);
/*     */     
/* 694 */     int newShape = -1;
/* 695 */     if (this.shape == 0) ImGui.beginDisabled(); 
/* 696 */     if (ImGui.button(AxiomI18n.get("axiom.tool.slope.shape_plane"))) newShape = 0; 
/* 697 */     if (this.shape == 0) ImGui.endDisabled(); 
/* 698 */     ImGui.sameLine();
/* 699 */     if (this.shape == 1) ImGui.beginDisabled(); 
/* 700 */     if (ImGui.button(AxiomI18n.get("axiom.tool.slope.shape_cone"))) newShape = 1; 
/* 701 */     if (this.shape == 1) ImGui.endDisabled(); 
/* 702 */     ImGui.sameLine();
/* 703 */     ImGui.text(AxiomI18n.get("axiom.tool.slope.shape"));
/*     */     
/* 705 */     if (newShape != -1) {
/* 706 */       this.shape = newShape;
/* 707 */       changed = true;
/*     */     } 
/*     */     
/* 710 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.heightmap.falloff"));
/* 711 */     changed |= this.falloffWidget.displayImgui();
/*     */     
/* 713 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/* 714 */     this.presetWidget.displayImgui(changed);
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 719 */     if (this.pendingTargetPos != null || this.usingTool) {
/* 720 */       return AxiomI18n.get("axiom.widget.cancel");
/*     */     }
/* 722 */     return null;
/*     */   }
/*     */   
/* 725 */   private final float[] baseRadiusAdjustment = new float[] { 0.0F };
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 729 */     return SimpleRadiusAdjustment.initiateAdjustment(this.radius, this.baseRadiusAdjustment);
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 734 */     return SimpleRadiusAdjustment.renderAdjustment(mouseX, mouseY, mouseDelta, 32, this.radius, this.baseRadiusAdjustment);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String name() {
/* 740 */     return AxiomI18n.get("axiom.tool.slope");
/*     */   }
/*     */ 
/*     */   
/*     */   public Tutorial getTutorial() {
/* 745 */     return Tutorial.SLOPE_TOOL;
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 750 */     this.falloffWidget.writeSettings(tag);
/* 751 */     tag.method_10569("BrushRadius", this.radius[0]);
/* 752 */     tag.method_10569("Height", this.height[0]);
/* 753 */     tag.method_10548("Smoothing", this.smoothing[0]);
/* 754 */     tag.method_10567("RaiseLowerMode", (byte)this.raiseLowerMode[0]);
/* 755 */     tag.method_10567("Shape", (byte)this.shape);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 760 */     this.falloffWidget.loadSettings(tag);
/* 761 */     this.radius[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "BrushRadius", 8);
/* 762 */     this.height[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Height", 63);
/* 763 */     this.smoothing[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "Smoothing", 1.0F);
/* 764 */     this.raiseLowerMode[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "RaiseLowerMode", 0);
/* 765 */     this.shape = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Shape", 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 770 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 775 */     return "slope";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 780 */     return EnumSet.of(AxiomPermission.TOOL_SLOPE, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\slope\SlopeTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */