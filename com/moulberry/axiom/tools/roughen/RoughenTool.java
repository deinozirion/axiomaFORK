/*     */ package com.moulberry.axiom.tools.roughen;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.BrushWidget;
/*     */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPathProvider;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPather;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherUnique;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import imgui.ImGui;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayList;
/*     */ import it.unimi.dsi.fastutil.longs.LongList;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Random;
/*     */ import java.util.concurrent.ThreadLocalRandom;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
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
/*     */ public class RoughenTool
/*     */   implements Tool
/*     */ {
/*  50 */   private final ChunkedBooleanRegion surfaceBlockHighlight = new ChunkedBooleanRegion();
/*     */   
/*  52 */   private AsyncToolPathProvider pathProvider = null;
/*     */   
/*     */   private boolean usingTool = false;
/*     */   
/*  56 */   private final BrushWidget brushWidget = new BrushWidget();
/*  57 */   private final int[] minFaces = new int[] { 1 };
/*  58 */   private final float[] ratio = new float[] { 0.2F };
/*     */   
/*     */   private boolean addBlocks = true;
/*     */   private boolean removeBlocks = true;
/*  62 */   private final LongList surfaceBlocks = (LongList)new LongArrayList();
/*     */   
/*  64 */   private final PresetWidget presetWidget = new PresetWidget(this, "roughen");
/*     */   
/*  66 */   private static final class_2680 AIR = class_2246.field_10124.method_9564();
/*     */ 
/*     */   
/*     */   public void reset() {
/*  70 */     this.usingTool = false;
/*  71 */     this.surfaceBlocks.clear();
/*  72 */     this.surfaceBlockHighlight.clear();
/*     */     
/*  74 */     if (this.pathProvider != null) {
/*  75 */       this.pathProvider.close();
/*  76 */       this.pathProvider = null;
/*     */     }  } public UserAction.ActionResult callAction(UserAction action, Object object) {
/*     */     class_638 level;
/*     */     class_2338.class_2339 mutableBlockPos;
/*     */     MaskElement maskElement;
/*     */     MaskContext maskContext;
/*  82 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  84 */         level = (class_310.method_1551()).field_1687;
/*  85 */         if (level == null) return UserAction.ActionResult.NOT_HANDLED;
/*     */         
/*  87 */         reset();
/*  88 */         if (!this.addBlocks && !this.removeBlocks) return UserAction.ActionResult.USED_STOP;
/*     */         
/*  90 */         this.usingTool = true;
/*     */         
/*  92 */         mutableBlockPos = new class_2338.class_2339();
/*     */         
/*  94 */         maskElement = MaskManager.getSourceMask();
/*  95 */         maskContext = new MaskContext((class_1937)level);
/*     */         
/*  97 */         this
/*  98 */           .pathProvider = new AsyncToolPathProvider((AsyncToolPather)new AsyncToolPatherUnique(this.brushWidget.getBrushShape(), (x, y, z) -> {
/*     */                 if (isOnSurface(x, y, z, mutableBlockPos, level) && maskElement.test(maskContext.reset(), x, y, z)) {
/*     */                   this.surfaceBlocks.add(class_2338.method_10064(x, y, z));
/*     */                   
/*     */                   this.surfaceBlockHighlight.add(x, y, z);
/*     */                 } 
/*     */               }));
/*     */         
/* 106 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/* 109 */         if (this.usingTool) {
/* 110 */           reset();
/* 111 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/* 115 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrix, Matrix4f projection) {
/* 120 */     if (!this.usingTool) {
/* 121 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 122 */       if (result == null) {
/* 123 */         Selection.render(camera, time, matrix, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 127 */       Selection.render(camera, time, matrix, projection, 4);
/* 128 */       this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrix, projection, time, 3);
/*     */     }
/* 130 */     else if (Tool.cancelUsing()) {
/* 131 */       reset();
/* 132 */     } else if (!Tool.isMouseDown(1)) {
/* 133 */       boolean finished; class_638 level = (class_310.method_1551()).field_1687;
/* 134 */       if (level == null) {
/* 135 */         reset();
/*     */         
/*     */         return;
/*     */       } 
/* 139 */       this.pathProvider.finish();
/*     */       
/* 141 */       Selection.render(camera, time, matrix, projection, 4);
/*     */       
/* 143 */       LongArrayList longArrayList = new LongArrayList();
/* 144 */       PositionSet airBlockSet = new PositionSet();
/* 145 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */       
/* 147 */       int surfaceBlocksSize = this.surfaceBlocks.size();
/* 148 */       for (int i = 0; i < surfaceBlocksSize; i++) {
/* 149 */         long position = this.surfaceBlocks.getLong(i);
/* 150 */         int x = class_2338.method_10061(position);
/* 151 */         int y = class_2338.method_10071(position);
/* 152 */         int z = class_2338.method_10083(position);
/* 153 */         for (class_2350 direction : class_2350.values()) {
/* 154 */           mutableBlockPos.method_10103(x + direction.method_10148(), y + direction.method_10164(), z + direction.method_10165());
/* 155 */           class_2680 blockState = level.method_8320((class_2338)mutableBlockPos);
/* 156 */           if (!blockState.method_51366() && 
/* 157 */             airBlockSet.add(mutableBlockPos.method_10263(), mutableBlockPos.method_10264(), mutableBlockPos.method_10260())) {
/* 158 */             longArrayList.add(mutableBlockPos.method_10063());
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 164 */       int totalSolidBlocks = this.surfaceBlocks.size();
/* 165 */       int totalAirBlocks = longArrayList.size();
/*     */       
/* 167 */       float solidRatio = 1.0F - this.ratio[0] * (this.addBlocks ? 0.5F : 1.0F);
/* 168 */       float airRatio = 1.0F - this.ratio[0] * (this.removeBlocks ? 0.5F : 1.0F);
/*     */       
/* 170 */       int solidBlocksDesiredCount = (int)(totalSolidBlocks * solidRatio);
/* 171 */       int airBlocksDesiredCount = (int)(totalAirBlocks * airRatio);
/*     */       
/* 173 */       ChunkedBlockRegion blockRegion = new ChunkedBlockRegion();
/*     */       
/* 175 */       int minFaces = Math.max(0, this.minFaces[0] - 1);
/*     */       
/* 177 */       Random random = ThreadLocalRandom.current(); do {
/*     */         long position;
/* 179 */         finished = true;
/* 180 */         if (this.removeBlocks && solidBlocksDesiredCount < this.surfaceBlocks.size()) {
/* 181 */           finished = false;
/* 182 */           int j = this.surfaceBlocks.size();
/*     */           
/* 184 */           int k = random.nextInt(j);
/*     */           
/* 186 */           if (k < j - 1) {
/*     */             
/* 188 */             long tail = this.surfaceBlocks.removeLong(j - 1);
/* 189 */             position = this.surfaceBlocks.set(k, tail);
/*     */           } else {
/* 191 */             position = this.surfaceBlocks.removeLong(j - 1);
/*     */           } 
/*     */           
/* 194 */           int m = class_2338.method_10061(position);
/* 195 */           int n = class_2338.method_10071(position);
/* 196 */           int i1 = class_2338.method_10083(position);
/*     */           
/* 198 */           int airNeighborCount = airNeighborCount(m, n, i1, blockRegion, mutableBlockPos, level);
/*     */           
/* 200 */           if (airNeighborCount <= minFaces) {
/*     */             
/* 202 */             totalSolidBlocks--;
/* 203 */             solidBlocksDesiredCount = (int)(totalSolidBlocks * solidRatio);
/* 204 */           } else if (airNeighborCount * airNeighborCount <= random.nextInt(36)) {
/*     */             
/* 206 */             this.surfaceBlocks.add(position);
/*     */           } else {
/* 208 */             blockRegion.addBlock(m, n, i1, AIR);
/*     */           } 
/*     */         } 
/* 211 */         if (!this.addBlocks || airBlocksDesiredCount >= longArrayList.size())
/* 212 */           continue;  finished = false;
/* 213 */         int size = longArrayList.size();
/*     */         
/* 215 */         int index = random.nextInt(size);
/*     */         
/* 217 */         if (index < size - 1) {
/*     */           
/* 219 */           long tail = longArrayList.removeLong(size - 1);
/* 220 */           position = longArrayList.set(index, tail);
/*     */         } else {
/* 222 */           position = longArrayList.removeLong(size - 1);
/*     */         } 
/*     */         
/* 225 */         int x = class_2338.method_10061(position);
/* 226 */         int y = class_2338.method_10071(position);
/* 227 */         int z = class_2338.method_10083(position);
/*     */         
/* 229 */         int solidNeighborCount = solidNeighborCount(x, y, z, blockRegion, mutableBlockPos, level);
/*     */         
/* 231 */         if (solidNeighborCount <= minFaces) {
/*     */           
/* 233 */           totalAirBlocks--;
/* 234 */           airBlocksDesiredCount = (int)(totalAirBlocks * airRatio);
/* 235 */         } else if (solidNeighborCount * solidNeighborCount <= random.nextInt(36)) {
/*     */           
/* 237 */           longArrayList.add(position);
/*     */         } else {
/* 239 */           List<class_2680> possibleBlocks = new ArrayList<>();
/*     */           
/* 241 */           for (class_2350 direction : class_2350.values()) {
/* 242 */             mutableBlockPos.method_10103(x + direction.method_10148(), y + direction.method_10164(), z + direction.method_10165());
/* 243 */             class_2680 class_26801 = blockRegion.getBlockStateOrDelegate((class_2338)mutableBlockPos, (class_1937)level);
/* 244 */             if (class_26801.method_51366()) {
/* 245 */               possibleBlocks.add(class_26801);
/*     */             }
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 251 */           class_2680 blockState = possibleBlocks.get(random.nextInt(possibleBlocks.size()));
/* 252 */           blockRegion.addBlock(x, y, z, blockState);
/*     */         }
/*     */       
/* 255 */       } while (!finished);
/*     */ 
/*     */       
/* 258 */       String countString = NumberFormat.getInstance().format(blockRegion.count());
/* 259 */       String historyDescription = AxiomI18n.get("axiom.history_description.roughen_tool", new Object[] { countString });
/* 260 */       RegionHelper.pushBlockRegionChange(blockRegion, historyDescription);
/* 261 */       reset();
/*     */     } else {
/* 263 */       class_638 level = (class_310.method_1551()).field_1687;
/* 264 */       if (level == null)
/*     */         return; 
/* 266 */       this.pathProvider.update();
/*     */       
/* 268 */       this.surfaceBlockHighlight.render(camera, class_243.field_1353, matrix, projection, time, 3);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean isOnSurface(int x, int y, int z, class_2338.class_2339 mutableBlockPos, class_638 level) {
/* 273 */     mutableBlockPos.method_10103(x, y, z);
/* 274 */     class_2680 blockState = level.method_8320((class_2338)mutableBlockPos);
/* 275 */     if (!blockState.method_51366()) return false;
/*     */     
/* 277 */     for (class_2350 direction : class_2350.values()) {
/* 278 */       mutableBlockPos.method_10103(x + direction.method_10148(), y + direction.method_10164(), z + direction.method_10165());
/* 279 */       blockState = level.method_8320((class_2338)mutableBlockPos);
/* 280 */       if (!blockState.method_51366()) {
/* 281 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 285 */     return false;
/*     */   }
/*     */   
/*     */   private int airNeighborCount(int x, int y, int z, ChunkedBlockRegion blockRegion, class_2338.class_2339 mutableBlockPos, class_638 level) {
/* 289 */     int adjacent = 0;
/* 290 */     for (class_2350 direction : class_2350.values()) {
/* 291 */       mutableBlockPos.method_10103(x + direction.method_10148(), y + direction.method_10164(), z + direction.method_10165());
/* 292 */       class_2680 blockState = blockRegion.getBlockStateOrDelegate((class_2338)mutableBlockPos, (class_1937)level);
/* 293 */       if (!blockState.method_51366()) {
/* 294 */         adjacent++;
/*     */       }
/*     */     } 
/* 297 */     return adjacent;
/*     */   }
/*     */   
/*     */   private int solidNeighborCount(int x, int y, int z, ChunkedBlockRegion blockRegion, class_2338.class_2339 mutableBlockPos, class_638 level) {
/* 301 */     int adjacent = 0;
/* 302 */     for (class_2350 direction : class_2350.values()) {
/* 303 */       mutableBlockPos.method_10103(x + direction.method_10148(), y + direction.method_10164(), z + direction.method_10165());
/* 304 */       class_2680 blockState = blockRegion.getBlockStateOrDelegate((class_2338)mutableBlockPos, (class_1937)level);
/* 305 */       if (blockState.method_51366()) {
/* 306 */         adjacent++;
/*     */       }
/*     */     } 
/* 309 */     return adjacent;
/*     */   }
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 314 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 315 */     boolean changed = this.brushWidget.displayImgui();
/*     */     
/* 317 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.roughen"));
/* 318 */     changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.roughen.ratio"), this.ratio, 0.0F, 1.0F);
/* 319 */     changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.roughen.min_faces"), this.minFaces, 1, 4);
/*     */     
/* 321 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.roughen.mode_add"), this.addBlocks)) {
/* 322 */       this.addBlocks = !this.addBlocks;
/* 323 */       changed = true;
/*     */     } 
/*     */     
/* 326 */     ImGui.sameLine();
/*     */     
/* 328 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.roughen.mode_remove"), this.removeBlocks)) {
/* 329 */       this.removeBlocks = !this.removeBlocks;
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
/* 345 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 350 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 355 */     return AxiomI18n.get("axiom.tool.roughen");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 360 */     this.brushWidget.writeSettings(tag);
/* 361 */     tag.method_10569("MinFaces", this.minFaces[0]);
/* 362 */     tag.method_10548("Ratio", this.ratio[0]);
/* 363 */     tag.method_10556("AddBlocks", this.addBlocks);
/* 364 */     tag.method_10556("RemoveBlocks", this.removeBlocks);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 369 */     this.brushWidget.loadSettings(tag);
/* 370 */     this.minFaces[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "MinFaces", 1);
/* 371 */     this.ratio[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "Ratio", 0.2F);
/* 372 */     this.addBlocks = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "AddBlocks", true);
/* 373 */     this.removeBlocks = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "RemoveBlocks", true);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 378 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 383 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 388 */     return "roughen";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 393 */     return EnumSet.of(AxiomPermission.TOOL_ROUGHEN, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\roughen\RoughenTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */