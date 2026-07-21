/*     */ package com.moulberry.axiom.tools.freehand;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.BrushWidget;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPathProvider;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPather;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherUnique;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class FreehandSelect
/*     */   implements Tool {
/*  36 */   private ChunkedBooleanRegion chunkedBooleanRegion = new ChunkedBooleanRegion();
/*     */   
/*     */   private boolean usingTool = false;
/*  39 */   private AsyncToolPathProvider pathProvider = null;
/*     */ 
/*     */   
/*  42 */   private final BrushWidget brushWidget = new BrushWidget();
/*  43 */   private final int[] mode = new int[] { 1 };
/*     */   
/*     */   private static final int MODE_REPLACE = 0;
/*     */   private static final int MODE_ADD = 1;
/*     */   private static final int MODE_SUBTRACT = 2;
/*     */   private static final int MODE_INTERSECT = 3;
/*     */   
/*     */   public void reset() {
/*  51 */     this.usingTool = false;
/*  52 */     this.chunkedBooleanRegion.clear();
/*  53 */     if (this.pathProvider != null) {
/*  54 */       this.pathProvider.close();
/*  55 */       this.pathProvider = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*  61 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  63 */         reset();
/*     */         
/*  65 */         this.usingTool = true;
/*  66 */         this.pathProvider = new AsyncToolPathProvider(createToolPather(this.brushWidget.getBrushShape()));
/*     */         
/*  68 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/*  71 */         if (this.usingTool) {
/*  72 */           reset();
/*  73 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/*  77 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/*  82 */     if (!this.usingTool) {
/*  83 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, true, Tool.defaultIncludeFluids());
/*  84 */       if (result == null) {
/*  85 */         Selection.render(camera, time, matrices, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/*  89 */       Selection.render(camera, time, matrices, projection, 4);
/*     */       
/*  91 */       this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 3);
/*     */     }
/*  93 */     else if (Tool.cancelUsing()) {
/*  94 */       reset();
/*  95 */     } else if (!Tool.isMouseDown(1)) {
/*  96 */       this.pathProvider.finish();
/*     */       
/*  98 */       PositionSet positionSet = this.chunkedBooleanRegion.unsafeGetPositionSet();
/*  99 */       switch (this.mode[0]) { default:
/* 100 */           throw new FaultyImplementationError();
/*     */         case 0:
/* 102 */           Selection.clearSelection();
/* 103 */           Selection.addSet(positionSet); break;
/*     */         case 1:
/* 105 */           Selection.addSet(positionSet); break;
/* 106 */         case 2: Selection.subtractSet(positionSet); break;
/* 107 */         case 3: Selection.intersectSet(positionSet); break; }
/*     */       
/* 109 */       reset();
/*     */     } else {
/* 111 */       class_638 level = (class_310.method_1551()).field_1687;
/* 112 */       if (level == null)
/*     */         return; 
/* 114 */       this.pathProvider.update();
/* 115 */       Selection.render(camera, time, matrices, projection, 4);
/* 116 */       this.chunkedBooleanRegion.render(camera, class_243.field_1353, matrices, projection, time, 3);
/*     */     } 
/*     */   }
/*     */   
/*     */   private AsyncToolPather createToolPather(BrushShape brushShape) {
/* 121 */     MaskContext maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/* 122 */     MaskElement destMask = MaskManager.getSelectionMask();
/*     */     
/* 124 */     return (AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> {
/*     */           if (destMask.test(maskContext.reset(), x, y, z)) {
/*     */             this.chunkedBooleanRegion.add(x, y, z);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 133 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 134 */     this.brushWidget.displayImgui();
/*     */     
/* 136 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.selection"));
/* 137 */     ImGuiHelper.combo(AxiomI18n.get("axiom.tool.selection.mode"), this.mode, new String[] {
/* 138 */           AxiomI18n.get("axiom.tool.selection.replace"), 
/* 139 */           AxiomI18n.get("axiom.tool.selection.add"), 
/* 140 */           AxiomI18n.get("axiom.tool.selection.subtract"), 
/* 141 */           AxiomI18n.get("axiom.tool.selection.intersect")
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 147 */     if (!this.usingTool) return null; 
/* 148 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 153 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 158 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 163 */     return AxiomI18n.get("axiom.tool.freehand_select");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 168 */     this.brushWidget.writeSettings(tag);
/* 169 */     tag.method_10567("Mode", (byte)this.mode[0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 174 */     this.brushWidget.loadSettings(tag);
/* 175 */     this.mode[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Mode", 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 180 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 185 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 190 */     return "freehand_select";
/*     */   }
/*     */ 
/*     */   
/*     */   public int defaultKeybind() {
/* 195 */     return 78;
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 200 */     return EnumSet.of(AxiomPermission.TOOL_FREEHANDSELECT);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\freehand\FreehandSelect.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */