/*     */ package com.moulberry.axiom.tools.terraform;
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.BrushWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.mask.elements.BothMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.NotMaskElement;
/*     */ import com.moulberry.axiom.mask.elements.SolidMaskElement;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPathProvider;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPather;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherUnique;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.tools.terraform.decoration.CropsDecorationPlacer;
/*     */ import com.moulberry.axiom.tools.terraform.decoration.FlowerDecorationPlacer;
/*     */ import com.moulberry.axiom.tools.terraform.decoration.GrassyDecorationPlacer;
/*     */ import com.moulberry.axiom.tools.terraform.terrain.FarmlandTerrainPaintjob;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import imgui.ImGui;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_247;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_259;
/*     */ import net.minecraft.class_265;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2682;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3481;
/*     */ import net.minecraft.class_3726;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class ClentaminatorTool implements Tool {
/*  54 */   private final ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*     */   
/*     */   private boolean painting = false;
/*  57 */   private AsyncToolPathProvider pathProvider = null;
/*  58 */   private ClentaminatorPaintjob terrainPaintjob = null;
/*  59 */   private ClentaminatorDecorationPlacer decorationPlacer = null;
/*     */ 
/*     */   
/*  62 */   private final BrushWidget brushWidget = new BrushWidget();
/*     */   
/*     */   private boolean doTerrain = true;
/*  65 */   private final int[] terrainType = new int[] { 0 };
/*     */   
/*     */   private boolean doDecoration = true;
/*  68 */   private final int[] decorationType = new int[] { 0 };
/*     */   
/*  70 */   private final FarmlandTerrainPaintjob.Settings farmlandSettings = new FarmlandTerrainPaintjob.Settings();
/*  71 */   private final GrassyDecorationPlacer.Settings grassySettings = new GrassyDecorationPlacer.Settings();
/*  72 */   private final CropsDecorationPlacer.Settings cropsSettings = new CropsDecorationPlacer.Settings();
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset() {
/*  77 */     if (this.painting) {
/*  78 */       this.painting = false;
/*  79 */       ChunkRenderOverrider.INSTANCE.release("clentaminator");
/*     */     } 
/*     */     
/*  82 */     this.terrainPaintjob = null;
/*  83 */     this.decorationPlacer = null;
/*  84 */     this.chunkedBlockRegion.clear();
/*     */     
/*  86 */     if (this.pathProvider != null) {
/*  87 */       this.pathProvider.close();
/*  88 */       this.pathProvider = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*  94 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  96 */         reset();
/*     */         
/*  98 */         if (!this.painting) {
/*  99 */           this.painting = true;
/* 100 */           ChunkRenderOverrider.INSTANCE.acquire("clentaminator");
/*     */         } 
/*     */         
/* 103 */         this.pathProvider = new AsyncToolPathProvider(createToolPather(this.brushWidget.getBrushShape()));
/*     */         
/* 105 */         if (this.doTerrain) {
/* 106 */           switch (this.terrainType[0]) { default: case 1: case 2: case 3: case 4: case 5: case 6: break; }  this
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 113 */             .terrainPaintjob = (ClentaminatorPaintjob)new FarmlandTerrainPaintjob(this.farmlandSettings);
/*     */         } 
/*     */         
/* 116 */         if (this.doDecoration) {
/* 117 */           switch (this.decorationType[0]) { default: case 1: case 2: case 3: break; }  this
/*     */ 
/*     */ 
/*     */             
/* 121 */             .decorationPlacer = (ClentaminatorDecorationPlacer)new FlowerDecorationPlacer();
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 126 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/* 129 */         if (this.painting) {
/* 130 */           reset();
/* 131 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/* 135 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 140 */     if (!this.painting) {
/* 141 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 142 */       if (result == null) {
/* 143 */         Selection.render(camera, time, matrices, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 147 */       Selection.render(camera, time, matrices, projection, 4);
/* 148 */       this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 3);
/*     */     }
/* 150 */     else if (Tool.cancelUsing()) {
/* 151 */       reset();
/* 152 */     } else if (!Tool.isMouseDown(1)) {
/* 153 */       this.pathProvider.finish();
/*     */       
/* 155 */       String countString = NumberFormat.getInstance().format(this.chunkedBlockRegion.count());
/* 156 */       String historyDescription = AxiomI18n.get("axiom.history_description.painted", new Object[] { countString });
/* 157 */       RegionHelper.pushBlockRegionChange(this.chunkedBlockRegion, historyDescription);
/* 158 */       reset();
/*     */     } else {
/* 160 */       class_638 level = (class_310.method_1551()).field_1687;
/* 161 */       if (level == null)
/* 162 */         return;  Selection.render(camera, time, matrices, projection, 4);
/*     */       
/* 164 */       this.pathProvider.update();
/*     */       
/* 166 */       float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/* 167 */       this.chunkedBlockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*     */     } 
/*     */   }
/*     */   
/*     */   private AsyncToolPather createToolPather(BrushShape brushShape) {
/* 172 */     class_638 level = (class_310.method_1551()).field_1687;
/*     */     
/* 174 */     MaskElement destMask = MaskManager.getDestMask();
/* 175 */     BothMaskElement bothMaskElement = new BothMaskElement(destMask, (MaskElement)new NotMaskElement((MaskElement)new SolidMaskElement()));
/* 176 */     MaskElement sourceMask = MaskManager.getSourceMask();
/* 177 */     MaskContext maskContext = new MaskContext((class_1937)level);
/*     */     
/* 179 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 181 */     return (AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> {
/*     */           if (!destMask.test(maskContext.reset(), x, y, z)) {
/*     */             return;
/*     */           }
/*     */           class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */           if (blockState.method_26204() == class_2246.field_10243) {
/*     */             return;
/*     */           }
/*     */           if (isDecorationBlock(blockState)) {
/*     */             if (this.decorationPlacer != null) {
/*     */               if (this.decorationPlacer instanceof com.moulberry.axiom.tools.terraform.decoration.ClearDecorationPlacer) {
/*     */                 class_2680 clear = blockState.method_26227().method_15759();
/*     */                 this.chunkedBlockRegion.addBlockIfNotPresent(x, y, z, clear);
/*     */                 ChunkRenderOverrider.INSTANCE.setBlock(x, y, z, class_2246.field_10124.method_9564());
/*     */               } else if (blockState.method_45474() && sourceMask.test(maskContext.reset(), x, y - 1, z)) {
/*     */                 class_2680 below = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y - 1, z));
/*     */                 if (!isDecorationBlock(below)) {
/*     */                   this.decorationPlacer.place((class_1922)level, this.chunkedBlockRegion, placeableMask, maskContext, x, y, z);
/*     */                 }
/*     */               } 
/*     */             }
/*     */           } else if (this.terrainPaintjob != null) {
/*     */             class_2680 newState = this.terrainPaintjob.paint((class_1922)level, blockState, x, y, z);
/*     */             if (newState != null) {
/*     */               this.chunkedBlockRegion.addBlock(x, y, z, newState);
/*     */               class_265 shape1 = newState.method_26202((class_1922)class_2682.field_12294, class_2338.field_10980, class_3726.method_16194());
/*     */               class_265 shape2 = blockState.method_26202((class_1922)level, (class_2338)mutableBlockPos, class_3726.method_16194());
/*     */               if (class_259.method_1074(shape1, shape2, class_247.field_16893)) {
/*     */                 ChunkRenderOverrider.INSTANCE.setBlock(x, y, z, newState);
/*     */               }
/*     */             } 
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isDecorationBlock(class_2680 blockState) {
/* 220 */     class_2248 block = blockState.method_26204();
/* 221 */     return (!blockState.method_51366() || blockState.method_26164(class_3481.field_15475) || blockState.method_26164(class_3481.field_20340) || blockState
/* 222 */       .method_26164(class_3481.field_20340) || block instanceof net.minecraft.class_2397 || block instanceof net.minecraft.class_2211 || block instanceof net.minecraft.class_2202);
/*     */   }
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 227 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 228 */     this.brushWidget.displayImgui();
/*     */     
/* 230 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.clentaminator.terrain"));
/*     */     
/* 232 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.clentaminator.terrain"), this.doTerrain)) {
/* 233 */       this.doTerrain = !this.doTerrain;
/*     */     }
/* 235 */     if (this.doTerrain) {
/* 236 */       ImGuiHelper.combo("##TerrainCombo", this.terrainType, new String[] {
/* 237 */             AxiomI18n.get("axiom.tool.clentaminator.stone"), 
/* 238 */             AxiomI18n.get("axiom.tool.clentaminator.grass"), 
/* 239 */             AxiomI18n.get("axiom.tool.clentaminator.sand"), 
/* 240 */             AxiomI18n.get("axiom.tool.clentaminator.dirt_ground"), 
/* 241 */             AxiomI18n.get("axiom.tool.clentaminator.gravel_ground"), 
/* 242 */             AxiomI18n.get("axiom.tool.clentaminator.fertile_ocean_floor"), 
/* 243 */             AxiomI18n.get("axiom.tool.clentaminator.farmland")
/*     */           });
/*     */       
/* 246 */       switch (this.terrainType[0]) { case 6:
/* 247 */           this.farmlandSettings.displayImGuiOptionsWithBorder();
/*     */           break; }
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
/*     */     } 
/* 260 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.clentaminator.decorations"));
/*     */     
/* 262 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.clentaminator.decorations"), this.doDecoration)) {
/* 263 */       this.doDecoration = !this.doDecoration;
/*     */     }
/* 265 */     if (this.doDecoration) {
/* 266 */       ImGuiHelper.combo("##DecorationsCombo", this.decorationType, new String[] {
/* 267 */             AxiomI18n.get("axiom.tool.clentaminator.clear"), 
/* 268 */             AxiomI18n.get("axiom.tool.clentaminator.grass"), 
/* 269 */             AxiomI18n.get("axiom.tool.clentaminator.crops")
/*     */           });
/*     */ 
/*     */ 
/*     */       
/* 274 */       switch (this.decorationType[0]) { case 1:
/* 275 */           this.grassySettings.displayImGuiOptionsWithBorder(); break;
/* 276 */         case 2: this.cropsSettings.displayImGuiOptionsWithBorder();
/*     */           break; }
/*     */     
/*     */     } 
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
/*     */   public String listenForEsc() {
/* 298 */     if (!this.painting) return null; 
/* 299 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 304 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 309 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 314 */     return AxiomI18n.get("axiom.tool.clentaminator");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 319 */     tag.method_10556("DoTerrain", this.doTerrain);
/* 320 */     tag.method_10569("TerrainType", this.terrainType[0]);
/*     */     
/* 322 */     tag.method_10556("DoDecoration", this.doDecoration);
/* 323 */     tag.method_10569("DecorationType", this.decorationType[0]);
/*     */     
/* 325 */     this.farmlandSettings.writeSettings(tag);
/* 326 */     this.grassySettings.writeSettings(tag);
/* 327 */     this.cropsSettings.writeSettings(tag);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 333 */     this.doTerrain = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "DoTerrain", true);
/* 334 */     this.terrainType[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "TerrainType", 0);
/*     */     
/* 336 */     this.doDecoration = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "DoDecoration", true);
/* 337 */     this.decorationType[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "DecorationType", 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 343 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 348 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 353 */     return "clentaminator";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 358 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\ClentaminatorTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */