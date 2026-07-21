/*     */ package com.moulberry.axiom.tools.shatter;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.BrushWidget;
/*     */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.noise.VoronoiEdgesNoise;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPathProvider;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPather;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherUnique;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import imgui.ImGui;
/*     */ import imgui.type.ImString;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.EnumSet;
/*     */ import java.util.concurrent.ThreadLocalRandom;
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
/*     */ 
/*     */ public class ShatterTool
/*     */   implements Tool {
/*  46 */   protected final ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*  47 */   protected final ChunkedBooleanRegion removeRegion = new ChunkedBooleanRegion();
/*     */   
/*     */   private boolean usingTool = false;
/*  50 */   private AsyncToolPathProvider pathProvider = null;
/*     */ 
/*     */   
/*  53 */   private final BrushWidget brushWidget = new BrushWidget();
/*     */ 
/*     */   
/*  56 */   private final int[] scale = new int[] { 8 };
/*  57 */   private final int[] width = new int[] { 1 };
/*     */   private boolean useActiveBlock = false;
/*  59 */   private final int[] axis = new int[] { 0 };
/*  60 */   private final ImString noiseSeed = new ImString();
/*  61 */   private final int defaultRandomValue = ThreadLocalRandom.current().nextInt();
/*     */   
/*  63 */   private final PresetWidget presetWidget = new PresetWidget(this, "shatter");
/*     */   
/*     */   public ShatterTool() {
/*  66 */     this.noiseSeed.set(String.valueOf(this.defaultRandomValue), false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/*  71 */     if (this.usingTool) {
/*  72 */       this.usingTool = false;
/*  73 */       ChunkRenderOverrider.INSTANCE.release("shatter");
/*     */     } 
/*  75 */     this.removeRegion.clear();
/*  76 */     this.chunkedBlockRegion.clear();
/*  77 */     if (this.pathProvider != null) {
/*  78 */       this.pathProvider.close();
/*  79 */       this.pathProvider = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*  85 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  87 */         reset();
/*     */         
/*  89 */         if (!this.usingTool) {
/*  90 */           this.usingTool = true;
/*  91 */           ChunkRenderOverrider.INSTANCE.acquire("shatter");
/*     */         } 
/*     */         
/*  94 */         this.pathProvider = new AsyncToolPathProvider(createToolPather(this.brushWidget.getBrushShape()));
/*     */         
/*  96 */         return UserAction.ActionResult.USED_STOP;
/*     */       case ESCAPE:
/*     */       case DELETE:
/*  99 */         if (this.usingTool) {
/* 100 */           reset();
/* 101 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/* 105 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 110 */     if (!this.usingTool) {
/* 111 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 112 */       if (result == null) {
/* 113 */         Selection.render(camera, time, matrices, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 117 */       Selection.render(camera, time, matrices, projection, 4);
/* 118 */       this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 2);
/* 119 */     } else if (Tool.cancelUsing()) {
/* 120 */       reset();
/* 121 */     } else if (!Tool.isMouseDown(1)) {
/* 122 */       this.pathProvider.finish();
/*     */       
/* 124 */       class_2680 block = this.useActiveBlock ? Tool.getActiveBlock() : class_2246.field_10124.method_9564();
/*     */       
/* 126 */       if (block.method_26215()) {
/* 127 */         String countString = NumberFormat.getInstance().format(this.removeRegion.count());
/* 128 */         String historyDescription = AxiomI18n.get("axiom.history_description.shatter", new Object[] { countString });
/* 129 */         RegionHelper.pushBooleanRegionChange(this.removeRegion, class_2246.field_10124.method_9564(), historyDescription);
/*     */       } else {
/* 131 */         String countString = NumberFormat.getInstance().format(this.chunkedBlockRegion.count());
/* 132 */         String historyDescription = AxiomI18n.get("axiom.history_description.shatter", new Object[] { countString });
/* 133 */         RegionHelper.pushBlockRegionChange(this.chunkedBlockRegion, historyDescription);
/*     */       } 
/*     */       
/* 136 */       reset();
/*     */     } else {
/* 138 */       class_638 level = (class_310.method_1551()).field_1687;
/* 139 */       if (level == null)
/* 140 */         return;  Selection.render(camera, time, matrices, projection, 4);
/*     */       
/* 142 */       this.pathProvider.update();
/*     */       
/* 144 */       this.removeRegion.render(camera, class_243.field_1353, matrices, projection, time, 8);
/*     */       
/* 146 */       float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/* 147 */       this.chunkedBlockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*     */     } 
/*     */   }
/*     */   
/*     */   private AsyncToolPather createToolPather(BrushShape brushShape) {
/*     */     int seed;
/* 153 */     String seedStr = ImGuiHelper.getString(this.noiseSeed).trim();
/* 154 */     if (seedStr.isEmpty()) {
/* 155 */       seed = this.defaultRandomValue;
/*     */     } else {
/*     */       try {
/* 158 */         seed = Integer.parseInt(seedStr);
/* 159 */       } catch (NumberFormatException numberFormatException) {
/* 160 */         seed = 0;
/* 161 */         for (char c : seedStr.toCharArray()) {
/* 162 */           seed = 31 * seed + c;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 167 */     VoronoiEdgesNoise crackNoise = new VoronoiEdgesNoise(seed, 1.0F);
/* 168 */     class_2680 setBlock = this.useActiveBlock ? Tool.getActiveBlock() : class_2246.field_10124.method_9564();
/* 169 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 171 */     int scale = this.scale[0];
/* 172 */     int width = this.width[0];
/* 173 */     int axis = this.axis[0];
/*     */     
/* 175 */     class_638 level = (class_310.method_1551()).field_1687;
/* 176 */     MaskElement maskElement = MaskManager.getSourceMask();
/* 177 */     MaskContext maskContext = new MaskContext((class_1937)level);
/*     */     
/* 179 */     if (setBlock.method_26215())
/* 180 */       return (AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> {
/*     */             class_2680 block = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z)); if (!block.method_26215() && maskElement.test(maskContext.reset(), x, y, z)) {
/*     */               switch (axis) {
/*     */                 default:
/*     */                 
/*     */                 case 1:
/*     */                 
/*     */                 case 2:
/*     */                 
/*     */                 case 3:
/*     */                   break;
/*     */               }  float noise = crackNoise.evaluate((x + 0.5D) / scale, (y + 0.5D) / scale); if (noise < width / scale * 2.0F) {
/*     */                 ChunkRenderOverrider.INSTANCE.setBlock(x, y, z, class_2246.field_10124.method_9564()); this.removeRegion.add(x, y, z);
/*     */               } 
/*     */             } 
/*     */           }); 
/* 196 */     return (AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> {
/*     */           class_2680 block = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */           if (!block.method_26215() && maskElement.test(maskContext.reset(), x, y, z)) {
/*     */             switch (axis) {
/*     */               default:
/*     */               
/*     */               case 1:
/*     */               
/*     */               case 2:
/*     */               
/*     */               case 3:
/*     */                 break;
/*     */             } 
/*     */             float noise = crackNoise.evaluate((x + 0.5D) / scale, (y + 0.5D) / scale);
/*     */             if (noise < width / scale * 2.0F)
/*     */               this.chunkedBlockRegion.addBlock(x, y, z, setBlock); 
/*     */           } 
/*     */         });
/*     */   } public void displayImguiOptions() {
/* 215 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 216 */     boolean changed = this.brushWidget.displayImgui();
/*     */     
/* 218 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shatter"));
/* 219 */     changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.shatter.scale"), this.scale, 0, 50);
/* 220 */     changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.shatter.width"), this.width, 1, 8);
/* 221 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.shatter.use_active_block"), this.useActiveBlock)) {
/* 222 */       this.useActiveBlock = !this.useActiveBlock;
/* 223 */       changed = true;
/*     */     } 
/*     */     
/* 226 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.noise"));
/* 227 */     changed |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.shatter.axis"), this.axis, new String[] {
/* 228 */           AxiomI18n.get("axiom.tool.shatter.axis_3d"), 
/* 229 */           AxiomI18n.get("axiom.tool.shatter.axis_x"), 
/* 230 */           AxiomI18n.get("axiom.tool.shatter.axis_y"), 
/* 231 */           AxiomI18n.get("axiom.tool.shatter.axis_z")
/*     */         });
/* 233 */     changed |= ImGui.inputText(AxiomI18n.get("axiom.tool.generic.noise_seed"), this.noiseSeed);
/* 234 */     if (ImGui.button(AxiomI18n.get("axiom.tool.generic.noise_seed_do_randomize"))) {
/* 235 */       this.noiseSeed.set(String.valueOf(ThreadLocalRandom.current().nextInt()), false);
/* 236 */       changed = true;
/*     */     } 
/*     */     
/* 239 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/* 240 */     this.presetWidget.displayImgui(changed);
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 245 */     if (!this.usingTool) return null; 
/* 246 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 251 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 256 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 261 */     return AxiomI18n.get("axiom.tool.shatter");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 266 */     this.brushWidget.writeSettings(tag);
/* 267 */     tag.method_10569("ShatterScale", this.scale[0]);
/* 268 */     tag.method_10569("ShatterWidth", this.width[0]);
/* 269 */     tag.method_10556("UseActiveBlock", this.useActiveBlock);
/*     */     
/* 271 */     tag.method_10567("Axis", (byte)this.axis[0]);
/* 272 */     tag.method_10582("NoiseSeed", ImGuiHelper.getString(this.noiseSeed));
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 277 */     this.brushWidget.loadSettings(tag);
/*     */     
/* 279 */     this.scale[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "ShatterScale", 8);
/* 280 */     this.width[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "ShatterWidth", 1);
/* 281 */     this.useActiveBlock = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "UseActiveBlock", false);
/*     */     
/* 283 */     this.axis[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Axis", 0);
/* 284 */     this.noiseSeed.set(VersionUtilsNbt.helperCompoundTagGetStringOr(tag, "NoiseSeed", String.valueOf(this.defaultRandomValue)), false);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 289 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 294 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 299 */     return "shatter";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 304 */     return EnumSet.of(AxiomPermission.TOOL_SHATTER, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\shatter\ShatterTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */