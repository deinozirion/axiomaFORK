/*     */ package com.moulberry.axiom.tools.freehand;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.BrushWidget;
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
/*     */ import java.text.NumberFormat;
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class FreehandDraw
/*     */   implements Tool {
/*  36 */   private final ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*  37 */   private final ChunkedBooleanRegion airRegion = new ChunkedBooleanRegion();
/*     */   
/*     */   private boolean paintingAir = false;
/*     */   private boolean usingTool = false;
/*  41 */   private AsyncToolPathProvider pathProvider = null;
/*     */ 
/*     */   
/*  44 */   private final BrushWidget brushWidget = new BrushWidget();
/*     */ 
/*     */   
/*     */   public void reset() {
/*  48 */     this.usingTool = false;
/*     */     
/*  50 */     if (this.pathProvider != null) {
/*  51 */       this.pathProvider.close();
/*  52 */       this.pathProvider = null;
/*     */     } 
/*     */     
/*  55 */     this.chunkedBlockRegion.clear();
/*  56 */     this.airRegion.clear(); } public UserAction.ActionResult callAction(UserAction action, Object object) {
/*     */     BrushShape brushShape;
/*     */     MaskElement maskElement;
/*     */     MaskContext maskContext;
/*     */     class_2680 blockState;
/*  61 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  63 */         brushShape = this.brushWidget.getBrushShape();
/*     */         
/*  65 */         maskElement = MaskManager.getDestMask();
/*  66 */         maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/*  67 */         blockState = Tool.getActiveBlock();
/*     */         
/*  69 */         reset();
/*  70 */         this.usingTool = true;
/*     */         
/*  72 */         if (blockState.method_26215()) {
/*  73 */           this.paintingAir = true;
/*  74 */           this.pathProvider = new AsyncToolPathProvider((AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> {
/*     */                   maskContext.reset();
/*     */                   class_2680 existing = maskContext.getBlockState(x, y, z);
/*     */                   if (!existing.method_26215() && maskElement.test(maskContext, x, y, z)) {
/*     */                     this.chunkedBlockRegion.addBlock(x, y, z, blockState);
/*     */                     this.airRegion.add(x, y, z);
/*     */                   } 
/*     */                 }));
/*     */         } else {
/*  83 */           this.paintingAir = false;
/*  84 */           this.pathProvider = new AsyncToolPathProvider((AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> {
/*     */                   if (maskElement.test(maskContext.reset(), x, y, z)) {
/*     */                     this.chunkedBlockRegion.addBlock(x, y, z, blockState);
/*     */                   }
/*     */                 }));
/*     */         } 
/*     */         
/*  91 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/*  94 */         if (this.usingTool) {
/*  95 */           reset();
/*  96 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/* 100 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 105 */     if (!this.usingTool) {
/* 106 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 107 */       if (result == null) {
/* 108 */         Selection.render(camera, time, matrices, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 112 */       Selection.render(camera, time, matrices, projection, 4);
/* 113 */       this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 1);
/* 114 */     } else if (Tool.cancelUsing()) {
/* 115 */       reset();
/* 116 */     } else if (!Tool.isMouseDown(1)) {
/* 117 */       this.pathProvider.finish();
/*     */       
/* 119 */       String countString = NumberFormat.getInstance().format(this.chunkedBlockRegion.count());
/* 120 */       String historyDescription = AxiomI18n.get("axiom.history_description.drew", new Object[] { countString });
/* 121 */       RegionHelper.pushBlockRegionChange(this.chunkedBlockRegion, historyDescription);
/* 122 */       reset();
/*     */     } else {
/* 124 */       Selection.render(camera, time, matrices, projection, 4);
/*     */       
/* 126 */       this.pathProvider.update();
/*     */       
/* 128 */       if (this.paintingAir) {
/* 129 */         this.airRegion.render(camera, class_243.field_1353, matrices, projection, time, 8);
/*     */       } else {
/* 131 */         float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/* 132 */         this.chunkedBlockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 140 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 141 */     this.brushWidget.displayImgui();
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 146 */     if (!this.usingTool) return null; 
/* 147 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 152 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 157 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 162 */     return AxiomI18n.get("axiom.tool.freehand_draw");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 167 */     this.brushWidget.writeSettings(tag);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 172 */     this.brushWidget.loadSettings(tag);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 177 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 182 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 187 */     return "freehand_draw";
/*     */   }
/*     */ 
/*     */   
/*     */   public int defaultKeybind() {
/* 192 */     return 71;
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 197 */     return EnumSet.of(AxiomPermission.TOOL_FREEHANDDRAW, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\freehand\FreehandDraw.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */