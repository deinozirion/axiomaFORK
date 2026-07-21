/*     */ package com.moulberry.axiom.tools.sculpt_draw;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.collections.Position2FloatMap;
/*     */ import com.moulberry.axiom.collections.Position2ObjectMap;
/*     */ import com.moulberry.axiom.collections.SimpleBlockWeightTracker;
/*     */ import com.moulberry.axiom.editor.GenericRadiusAdjustment;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.tutorial.Tutorial;
/*     */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.pather.ToolPatherPoint;
/*     */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.GaussianBlurTable;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import com.moulberry.axiomclientapi.pathers.BallShape;
/*     */ import com.moulberry.axiomclientapi.regions.BooleanRegion;
/*     */ import imgui.ImGui;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ public class SculptDrawTool
/*     */   implements Tool
/*     */ {
/*  53 */   private final ChunkedBooleanRegion removeRegion = new ChunkedBooleanRegion();
/*  54 */   private final ChunkedBlockRegion blockRegion = new ChunkedBlockRegion();
/*  55 */   private final ChunkedBooleanRegion previewSphere = new ChunkedBooleanRegion();
/*  56 */   private final Position2ObjectMap<SimpleBlockWeightTracker> influenceMap = SimpleBlockWeightTracker.createMap();
/*  57 */   private final Position2FloatMap floatInfluenceMap = new Position2FloatMap();
/*  58 */   private int oldRadius = -1;
/*  59 */   private int oldBrushShape = -1;
/*     */   
/*  61 */   private ToolPatherPoint toolPather = null;
/*  62 */   private int[] offsets = null;
/*     */   
/*     */   private boolean usingTool = false;
/*  65 */   private final int[] radius = new int[] { 5 };
/*  66 */   private final GenericRadiusAdjustment radiusAdjustment = new GenericRadiusAdjustment(32);
/*  67 */   private final float[] strength = new float[] { 0.5F };
/*     */   
/*     */   private boolean invert = false;
/*     */   private boolean maskY = false;
/*     */   private boolean denoise = true;
/*  72 */   private final PresetWidget presetWidget = new PresetWidget(this, "sculpt_draw");
/*     */ 
/*     */   
/*     */   public void reset() {
/*  76 */     if (this.usingTool) {
/*  77 */       ChunkRenderOverrider.INSTANCE.release("Sculpt Draw Tool");
/*  78 */       this.usingTool = false;
/*     */     } 
/*     */     
/*  81 */     this.previewSphere.clear();
/*  82 */     this.removeRegion.clear();
/*  83 */     this.blockRegion.clear();
/*  84 */     this.influenceMap.clear();
/*  85 */     this.floatInfluenceMap.clear();
/*  86 */     this.toolPather = null;
/*  87 */     this.oldRadius = -1; } public UserAction.ActionResult callAction(UserAction action, Object object) { BallShape shape;
/*     */     int radius;
/*     */     IntArrayList intArrayList;
/*     */     float maxRadiusSq;
/*     */     int x;
/*  92 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  94 */         reset();
/*     */         
/*  96 */         if (!this.usingTool) {
/*  97 */           ChunkRenderOverrider.INSTANCE.acquire("Sculpt Draw Tool");
/*  98 */           this.usingTool = true;
/*     */         } 
/* 100 */         shape = BallShape.SPHERE;
/* 101 */         this.toolPather = new ToolPatherPoint();
/*     */         
/* 103 */         radius = this.radius[0];
/* 104 */         intArrayList = new IntArrayList();
/* 105 */         maxRadiusSq = (radius + 0.5F) * (radius + 0.5F);
/* 106 */         for (x = -radius; x <= radius; x++) {
/* 107 */           for (int y = -radius; y <= radius; y++) {
/* 108 */             for (int z = -radius; z <= radius; z++) {
/* 109 */               float radiusSq = shape.distanceSq(x, y, z);
/* 110 */               if (radiusSq < maxRadiusSq) {
/* 111 */                 intArrayList.add(x);
/* 112 */                 intArrayList.add(y);
/* 113 */                 intArrayList.add(z);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 118 */         this.offsets = intArrayList.toIntArray();
/*     */         
/* 120 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/* 123 */         if (this.usingTool) {
/* 124 */           reset();
/* 125 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/* 129 */     return UserAction.ActionResult.NOT_HANDLED; }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 134 */     if (!this.usingTool) {
/* 135 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 136 */       if (result == null) {
/* 137 */         Selection.render(camera, time, matrices, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 141 */       int radius = this.radius[0];
/* 142 */       int brushShape = 0;
/* 143 */       if (this.oldRadius != radius || this.oldBrushShape != brushShape) {
/* 144 */         this.oldRadius = radius;
/* 145 */         this.oldBrushShape = brushShape;
/* 146 */         this.previewSphere.clear();
/* 147 */         BallShape.getByIndex(brushShape).fillRegion((BooleanRegion)this.previewSphere, radius);
/*     */       } 
/*     */       
/* 150 */       Selection.render(camera, time, matrices, projection, 4);
/* 151 */       this.previewSphere.render(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 3);
/* 152 */     } else if (Tool.cancelUsing()) {
/* 153 */       reset();
/* 154 */     } else if (!Tool.isMouseDown(1)) {
/* 155 */       if (this.invert) {
/* 156 */         String countString = NumberFormat.getInstance().format(this.removeRegion.count());
/* 157 */         String historyDescription = AxiomI18n.get("axiom.history_description.sculpt_draw_tool", new Object[] { countString });
/* 158 */         RegionHelper.pushBooleanRegionChange(this.removeRegion, class_2246.field_10124.method_9564(), historyDescription);
/*     */       } else {
/* 160 */         String countString = NumberFormat.getInstance().format(this.blockRegion.count());
/* 161 */         String historyDescription = AxiomI18n.get("axiom.history_description.sculpt_draw_tool", new Object[] { countString });
/* 162 */         RegionHelper.pushBlockRegionChange(this.blockRegion, historyDescription);
/*     */       } 
/* 164 */       reset();
/*     */     } else {
/* 166 */       int radius = this.radius[0];
/* 167 */       float maxRadius = radius + 0.5F;
/* 168 */       float maxRadiusSq = maxRadius * maxRadius;
/* 169 */       GaussianBlurTable gaussianBlur = new GaussianBlurTable(this.denoise ? 0.5F : 0.0F, 0.1F);
/*     */       
/* 171 */       class_638 level = (class_310.method_1551()).field_1687;
/* 172 */       if (level == null)
/* 173 */         return;  Selection.render(camera, time, matrices, projection, 4);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 179 */       MaskElement sourceMaskElement = MaskManager.getSourceMask();
/* 180 */       MaskElement destMaskElement = MaskManager.getDestMask();
/* 181 */       MaskContext maskContext = new MaskContext((class_1937)level);
/* 182 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */       
/* 184 */       if (!this.invert) {
/*     */ 
/*     */         
/* 187 */         Position2ObjectMap<SimpleBlockWeightTracker> map = SimpleBlockWeightTracker.createMap();
/*     */         
/* 189 */         this.toolPather.update((x, y, z) -> {
/*     */               class Normals {
/*     */                 long totalX = 0L;
/*     */                 long totalY = 0L;
/*     */                 long totalZ = 0L; };
/*     */               Normals normal = new Normals();
/*     */               List<PositionDistanceBlock> list = new ArrayList<>();
/*     */               for (int i = 0; i < this.offsets.length; i += 3) {
/*     */                 int xo = this.offsets[i];
/*     */                 int yo = this.offsets[i + 1];
/*     */                 int zo = this.offsets[i + 2];
/*     */                 if (!sourceMaskElement.test(maskContext.reset(), x + xo, y + yo, z + zo)) {
/*     */                   normal.totalX -= xo;
/*     */                   normal.totalY -= yo;
/*     */                   normal.totalZ -= zo;
/*     */                 } else {
/*     */                   class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(x + xo, y + yo, z + zo));
/*     */                   if (blockState.method_51366()) {
/*     */                     static final class PositionDistanceBlock extends Record {
/*     */                       private final int x;
/*     */                       private final int y;
/*     */                       private final int z;
/*     */                       private final float distanceSq;
/*     */                       private final class_2680 blockState;
/*     */                       PositionDistanceBlock(int x, int y, int z, float distanceSq, class_2680 blockState) { this.x = x;
/*     */                         this.y = y;
/*     */                         this.z = z;
/*     */                         this.distanceSq = distanceSq;
/*     */                         this.blockState = blockState; }
/*     */                       public final String toString() { // Byte code:
/*     */                         //   0: aload_0
/*     */                         //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/sculpt_draw/SculptDrawTool$1PositionDistanceBlock;)Ljava/lang/String;
/*     */                         //   6: areturn
/*     */                         // Line number table:
/*     */                         //   Java source line number -> byte code offset
/*     */                         //   #185	-> 0
/*     */                         // Local variable table:
/*     */                         //   start	length	slot	name	descriptor
/*     */                         //   0	7	0	this	Lcom/moulberry/axiom/tools/sculpt_draw/SculptDrawTool$1PositionDistanceBlock; }
/*     */                       public final int hashCode() { // Byte code:
/*     */                         //   0: aload_0
/*     */                         //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/sculpt_draw/SculptDrawTool$1PositionDistanceBlock;)I
/*     */                         //   6: ireturn
/*     */                         // Line number table:
/*     */                         //   Java source line number -> byte code offset
/*     */                         //   #185	-> 0
/*     */                         // Local variable table:
/*     */                         //   start	length	slot	name	descriptor
/*     */                         //   0	7	0	this	Lcom/moulberry/axiom/tools/sculpt_draw/SculptDrawTool$1PositionDistanceBlock; } public final boolean equals(Object o) { // Byte code:
/*     */                         //   0: aload_0
/*     */                         //   1: aload_1
/*     */                         //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/sculpt_draw/SculptDrawTool$1PositionDistanceBlock;Ljava/lang/Object;)Z
/*     */                         //   7: ireturn
/*     */                         // Line number table:
/*     */                         //   Java source line number -> byte code offset
/*     */                         //   #185	-> 0
/*     */                         // Local variable table:
/*     */                         //   start	length	slot	name	descriptor
/*     */                         //   0	8	0	this	Lcom/moulberry/axiom/tools/sculpt_draw/SculptDrawTool$1PositionDistanceBlock;
/*     */                         //   0	8	1	o	Ljava/lang/Object; } public int x() { return this.x; } public int y() { return this.y; } public int z() { return this.z; } public float distanceSq() { return this.distanceSq; } public class_2680 blockState() { return this.blockState; } };
/*     */                     list.add(new PositionDistanceBlock(x + xo, y + yo, z + zo, (xo * xo + yo * yo + zo * zo), blockState));
/*     */                     normal.totalX -= xo;
/*     */                     normal.totalY -= yo;
/*     */                     normal.totalZ -= zo;
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */               if (!list.isEmpty()) {
/*     */                 double totalLength = Math.sqrt((normal.totalX * normal.totalX + normal.totalY * normal.totalY + normal.totalZ * normal.totalZ));
/*     */                 float normalY = (float)(normal.totalY / totalLength);
/*     */                 float normalX = this.maskY ? 0.0F : (float)(normal.totalX / totalLength);
/*     */                 float normalZ = this.maskY ? 0.0F : (float)(normal.totalZ / totalLength);
/*     */                 for (PositionDistanceBlock positionDistanceBlock : list) {
/*     */                   float inverseDistance = (float)Math.sqrt((maxRadiusSq - positionDistanceBlock.distanceSq));
/*     */                   inverseDistance *= this.strength[0];
/*     */                   Vector3f from = new Vector3f(positionDistanceBlock.x + 0.5F, positionDistanceBlock.y + 0.5F, positionDistanceBlock.z + 0.5F);
/*     */                   Vector3f to = from.add(normalX * inverseDistance, normalY * inverseDistance, normalZ * inverseDistance, new Vector3f());
/*     */                   Rasterization3D.xiaolinWu(from, to, ());
/*     */                 } 
/*     */               } 
/*     */             });
/* 241 */         float[] table = gaussianBlur.getTable();
/* 242 */         float threshold = 0.08F + table[table.length / 2] * 0.87F;
/*     */         
/* 244 */         gaussianBlur.applyBlurCheckThreshold(map, this.influenceMap, threshold, (pos, block) -> {
/*     */               maskContext.reset();
/*     */               if (!destMaskElement.test(maskContext, pos.method_10263(), pos.method_10264(), pos.method_10260()))
/*     */                 return; 
/*     */               this.blockRegion.addBlock(pos, block);
/*     */             });
/* 250 */         float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/* 251 */         this.blockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*     */       } else {
/*     */         
/* 254 */         this.toolPather.update((x, y, z) -> {
/*     */               Normals normal = new Normals(this);
/*     */               List<PositionDistance> list = new ArrayList<>();
/*     */               for (int i = 0; i < this.offsets.length; i += 3) {
/*     */                 int xo = this.offsets[i];
/*     */                 int yo = this.offsets[i + 1];
/*     */                 int zo = this.offsets[i + 2];
/*     */                 if (!sourceMaskElement.test(maskContext.reset(), x + xo, y + yo, z + zo) || !level.method_8320((class_2338)mutableBlockPos.method_10103(x + xo, y + yo, z + zo)).method_51366()) {
/*     */                   static final class PositionDistance extends Record {
/*     */                     private final int x;
/*     */                     private final int y; private final int z; private final float distanceSq; PositionDistance(int x, int y, int z, float distanceSq) { this.x = x;
/*     */                       this.y = y;
/*     */                       this.z = z;
/*     */                       this.distanceSq = distanceSq; } public final String toString() {
/*     */                       // Byte code:
/*     */                       //   0: aload_0
/*     */                       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/sculpt_draw/SculptDrawTool$1PositionDistance;)Ljava/lang/String;
/*     */                       //   6: areturn
/*     */                       // Line number table:
/*     */                       //   Java source line number -> byte code offset
/*     */                       //   #253	-> 0
/*     */                       // Local variable table:
/*     */                       //   start	length	slot	name	descriptor
/*     */                       //   0	7	0	this	Lcom/moulberry/axiom/tools/sculpt_draw/SculptDrawTool$1PositionDistance;
/*     */                     } public final int hashCode() {
/*     */                       // Byte code:
/*     */                       //   0: aload_0
/*     */                       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/sculpt_draw/SculptDrawTool$1PositionDistance;)I
/*     */                       //   6: ireturn
/*     */                       // Line number table:
/*     */                       //   Java source line number -> byte code offset
/*     */                       //   #253	-> 0
/*     */                       // Local variable table:
/*     */                       //   start	length	slot	name	descriptor
/*     */                       //   0	7	0	this	Lcom/moulberry/axiom/tools/sculpt_draw/SculptDrawTool$1PositionDistance;
/*     */                     } public final boolean equals(Object o) {
/*     */                       // Byte code:
/*     */                       //   0: aload_0
/*     */                       //   1: aload_1
/*     */                       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/sculpt_draw/SculptDrawTool$1PositionDistance;Ljava/lang/Object;)Z
/*     */                       //   7: ireturn
/*     */                       // Line number table:
/*     */                       //   Java source line number -> byte code offset
/*     */                       //   #253	-> 0
/*     */                       // Local variable table:
/*     */                       //   start	length	slot	name	descriptor
/*     */                       //   0	8	0	this	Lcom/moulberry/axiom/tools/sculpt_draw/SculptDrawTool$1PositionDistance;
/*     */                       //   0	8	1	o	Ljava/lang/Object;
/*     */                     } public int x() {
/*     */                       return this.x;
/*     */                     } public int y() {
/*     */                       return this.y;
/*     */                     } public int z() {
/*     */                       return this.z;
/*     */                     } public float distanceSq() {
/*     */                       return this.distanceSq;
/*     */                     } };
/*     */                   list.add(new PositionDistance(x + xo, y + yo, z + zo, (xo * xo + yo * yo + zo * zo)));
/*     */                   normal.totalX -= xo;
/*     */                   normal.totalY -= yo;
/*     */                   normal.totalZ -= zo;
/*     */                 } 
/*     */               } 
/*     */               if (!list.isEmpty()) {
/*     */                 double totalLength = Math.sqrt((normal.totalX * normal.totalX + normal.totalY * normal.totalY + normal.totalZ * normal.totalZ));
/*     */                 float normalY = (float)(normal.totalY / totalLength);
/*     */                 float normalX = this.maskY ? 0.0F : (float)(normal.totalX / totalLength);
/*     */                 float normalZ = this.maskY ? 0.0F : (float)(normal.totalZ / totalLength);
/*     */                 Position2FloatMap position2FloatMap = new Position2FloatMap();
/*     */                 for (PositionDistance positionDistanceBlock : list) {
/*     */                   float inverseDistance = (float)Math.sqrt((maxRadiusSq - positionDistanceBlock.distanceSq));
/*     */                   inverseDistance *= this.strength[0];
/*     */                   Vector3f from = new Vector3f(positionDistanceBlock.x + 0.5F, positionDistanceBlock.y + 0.5F, positionDistanceBlock.z + 0.5F);
/*     */                   Vector3f to = from.add(normalX * inverseDistance, normalY * inverseDistance, normalZ * inverseDistance, new Vector3f());
/*     */                   Rasterization3D.xiaolinWu(from, to, ());
/*     */                 } 
/*     */                 float[] table = gaussianBlur.getTable();
/*     */                 float threshold = 0.08F + table[table.length / 2] * 0.87F;
/*     */                 gaussianBlur.applyBlurCheckThreshold(position2FloatMap, this.floatInfluenceMap, threshold, ());
/*     */               } 
/*     */             });
/* 306 */         this.removeRegion.render(camera, class_243.field_1353, matrices, projection, time, 8);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 314 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 315 */     boolean changed = ImGui.sliderInt(AxiomI18n.get("axiom.tool.generic.brush_radius"), this.radius, 1, 32);
/*     */     
/* 317 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.sculpt_draw"));
/*     */     
/* 319 */     changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.sculpt_draw.strength"), this.strength, 0.1F, 5.0F, "%.3f", 32);
/* 320 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.sculpt_draw.invert"), this.invert)) {
/* 321 */       this.invert = !this.invert;
/* 322 */       changed = true;
/*     */     } 
/* 324 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.sculpt_draw.mask_y"), this.maskY)) {
/* 325 */       this.maskY = !this.maskY;
/* 326 */       changed = true;
/*     */     } 
/* 328 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.sculpt_draw.denoise"), this.denoise)) {
/* 329 */       this.denoise = !this.denoise;
/* 330 */       changed = true;
/*     */     } 
/*     */     
/* 333 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/* 334 */     this.presetWidget.displayImgui(changed);
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 339 */     if (!this.usingTool) return null; 
/* 340 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 345 */     return this.radiusAdjustment.initiateAdjustment(this.radius[0], -1);
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 350 */     GenericRadiusAdjustment.Result result = this.radiusAdjustment.renderAdjustment(mouseX, mouseY, mouseDelta);
/* 351 */     this.radius[0] = result.radius();
/* 352 */     return result.mouseDelta();
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 357 */     return AxiomI18n.get("axiom.tool.sculpt_draw");
/*     */   }
/*     */ 
/*     */   
/*     */   public Tutorial getTutorial() {
/* 362 */     return Tutorial.SCULPT_DRAW_TOOL;
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 367 */     tag.method_10569("BrushRadius", this.radius[0]);
/* 368 */     tag.method_10548("Strength", this.strength[0]);
/* 369 */     tag.method_10556("Invert", this.invert);
/* 370 */     tag.method_10556("MaskY", this.maskY);
/* 371 */     tag.method_10556("Denoise", this.denoise);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 376 */     this.radius[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "BrushRadius", 5);
/* 377 */     this.strength[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "Strength", 0.5F);
/* 378 */     this.invert = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "Invert", false);
/* 379 */     this.maskY = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "MaskY", false);
/* 380 */     this.denoise = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "Denoise", true);
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 385 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 390 */     return "sculpt_draw";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 395 */     return EnumSet.of(AxiomPermission.TOOL_SCULPTDRAW, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\sculpt_draw\SculptDrawTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */