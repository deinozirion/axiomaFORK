/*      */ package com.moulberry.axiom.tools.annotation;
/*      */ 
/*      */ import com.moulberry.axiom.AxiomClient;
/*      */ import com.moulberry.axiom.RayCaster;
/*      */ import com.moulberry.axiom.UserAction;
/*      */ import com.moulberry.axiom.annotations.AnnotationHistoryElement;
/*      */ import com.moulberry.axiom.annotations.AnnotationUpdateAction;
/*      */ import com.moulberry.axiom.annotations.data.AnnotationData;
/*      */ import com.moulberry.axiom.annotations.data.BoxOutlineAnnotationData;
/*      */ import com.moulberry.axiom.annotations.data.FreehandOutlineAnnotationData;
/*      */ import com.moulberry.axiom.annotations.data.ImageAnnotationData;
/*      */ import com.moulberry.axiom.annotations.data.LineAnnotationData;
/*      */ import com.moulberry.axiom.annotations.data.LinesOutlineAnnotationData;
/*      */ import com.moulberry.axiom.annotations.data.OutlineAnnotationData;
/*      */ import com.moulberry.axiom.annotations.data.TextAnnotationData;
/*      */ import com.moulberry.axiom.editor.EditorUI;
/*      */ import com.moulberry.axiom.editor.EditorWindowType;
/*      */ import com.moulberry.axiom.editor.ImGuiHelper;
/*      */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*      */ import com.moulberry.axiom.gizmo.Gizmo;
/*      */ import com.moulberry.axiom.i18n.AxiomI18n;
/*      */ import com.moulberry.axiom.packets.AxiomServerboundAnnotationUpdate;
/*      */ import com.moulberry.axiom.pather.ToolPatherPoint;
/*      */ import com.moulberry.axiom.pather.ToolPatherVec3;
/*      */ import com.moulberry.axiom.rasterization.Rasterization2D;
/*      */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*      */ import com.moulberry.axiom.render.annotations.Annotation;
/*      */ import com.moulberry.axiom.render.annotations.Annotations;
/*      */ import com.moulberry.axiom.render.annotations.LineAnnotation;
/*      */ import com.moulberry.axiom.render.annotations.OutlineAnnotation;
/*      */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*      */ import com.moulberry.axiom.tools.Tool;
/*      */ import com.moulberry.axiom.utils.PositionUtils;
/*      */ import imgui.ImGui;
/*      */ import imgui.type.ImString;
/*      */ import it.unimi.dsi.fastutil.bytes.ByteArrayList;
/*      */ import it.unimi.dsi.fastutil.bytes.ByteList;
/*      */ import it.unimi.dsi.fastutil.longs.LongArrayList;
/*      */ import java.util.ArrayList;
/*      */ import java.util.EnumSet;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.UUID;
/*      */ import net.minecraft.class_2338;
/*      */ import net.minecraft.class_2350;
/*      */ import net.minecraft.class_2382;
/*      */ import net.minecraft.class_241;
/*      */ import net.minecraft.class_243;
/*      */ import net.minecraft.class_2487;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_3532;
/*      */ import net.minecraft.class_4184;
/*      */ import net.minecraft.class_4587;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.joml.Matrix4f;
/*      */ import org.joml.Quaternionf;
/*      */ import org.joml.Vector2i;
/*      */ import org.joml.Vector3f;
/*      */ 
/*      */ 
/*      */ 
/*      */ public class AnnotationTool
/*      */   implements Tool
/*      */ {
/*   66 */   public static EnumSet<AnnotationsDisabled> annotationsDisabled = EnumSet.noneOf(AnnotationsDisabled.class);
/*      */   
/*      */   private boolean raycastFluids = true;
/*      */   
/*      */   @Nullable
/*   71 */   private ToolPatherVec3 linePather = null;
/*   72 */   private class_2382 startQuantized = null;
/*   73 */   private class_2382 lastQuantized = null;
/*   74 */   private class_2350 currentDirection = null;
/*   75 */   private class_2350 lastUsedDirection = null;
/*   76 */   private class_243 lastRaycastPosition = null;
/*   77 */   private final List<class_243> raycastPositions = new ArrayList<>();
/*   78 */   private final ByteList quantizedLineOffsets = (ByteList)new ByteArrayList();
/*      */ 
/*      */   
/*   81 */   private final int[] outlineMode = new int[] { 0 };
/*      */   
/*      */   private static final int OUTLINE_MODE_FREEHAND = 0;
/*      */   private static final int OUTLINE_MODE_LINES = 1;
/*      */   private static final int OUTLINE_MODE_BOX = 2;
/*   86 */   private ToolPatherPoint outlinePather = null;
/*   87 */   private class_2338 startOutline = null;
/*   88 */   private final class_2338.class_2339 lastOutlinePos = new class_2338.class_2339();
/*   89 */   private int outlineOffsetIndex = 0;
/*   90 */   private final ByteArrayList outlineOffsets = new ByteArrayList();
/*      */   
/*   92 */   private final LongArrayList outlineLines = new LongArrayList();
/*      */   
/*   94 */   private class_2338 outlineBoxStart = null;
/*      */   
/*      */   private boolean maxBoxSizeReached = false;
/*      */   
/*   98 */   private class_241 deleteMouseDragStart = null;
/*      */ 
/*      */   
/*  101 */   public Gizmo selectedGizmo = null;
/*  102 */   public UUID lastSelectedAnnotation = null;
/*  103 */   public UUID selectedAnnotation = null;
/*  104 */   public UUID justPlacedAnnotation = null;
/*  105 */   private final int[] tool = new int[] { 0 };
/*      */   private static final int TOOL_DRAW = 0;
/*      */   private static final int TOOL_OUTLINE = 1;
/*      */   private static final int TOOL_TEXT = 2;
/*      */   private static final int TOOL_IMAGE = 3;
/*      */   private static final int TOOL_ERASE = 4;
/*      */   private static final int TOOL_MOVE = 5;
/*  112 */   private static final String[] TOOL_NAMES = new String[] { "Draw", "Outline", "Text", "Image", "Erase", "Move" };
/*      */ 
/*      */   
/*  115 */   private static final String[] TOOL_ICONS = new String[] { "", "", "", "", "", "" };
/*      */ 
/*      */   
/*      */   private boolean textShadow = true;
/*      */   
/*  120 */   private final int[] textScale = new int[] { 1 };
/*  121 */   private final int[] billboardMode = new int[] { 0 };
/*  122 */   private final ImString textContent = new ImString();
/*  123 */   private final float[] colour = new float[] { 1.0F, 1.0F, 1.0F };
/*  124 */   private final float[] opacity = new float[] { 1.0F };
/*      */   
/*  126 */   private final float[] lineWidth = new float[] { 2.0F };
/*      */   
/*  128 */   private final int[] imageWidth = new int[] { 8 };
/*  129 */   private final ImString imageUrl = new ImString();
/*      */   
/*      */   public AnnotationTool() {
/*  132 */     this.textContent.inputData.isResizable = true;
/*  133 */     this.imageUrl.inputData.isResizable = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void reset() {
/*  138 */     this.linePather = null;
/*  139 */     this.startQuantized = null;
/*  140 */     this.lastQuantized = null;
/*  141 */     this.currentDirection = null;
/*  142 */     this.lastUsedDirection = null;
/*  143 */     this.lastRaycastPosition = null;
/*  144 */     this.raycastPositions.clear();
/*  145 */     this.quantizedLineOffsets.clear();
/*      */     
/*  147 */     this.outlinePather = null;
/*  148 */     this.startOutline = null;
/*  149 */     this.outlineOffsetIndex = 0;
/*  150 */     this.outlineOffsets.clear();
/*      */     
/*  152 */     this.outlineBoxStart = null;
/*  153 */     this.maxBoxSizeReached = false;
/*      */     
/*  155 */     this.outlineLines.clear();
/*      */     
/*  157 */     this.deleteMouseDragStart = null;
/*  158 */     this.lastRaycastPosition = null;
/*  159 */     this.raycastPositions.clear();
/*      */     
/*  161 */     this.selectedGizmo = null;
/*  162 */     this.selectedAnnotation = null;
/*  163 */     this.lastSelectedAnnotation = null;
/*  164 */     this.justPlacedAnnotation = null;
/*      */   }
/*      */   
/*      */   private static boolean compatibleSign(int a, int b) {
/*  168 */     if (Math.abs(a) <= 1 || Math.abs(b) <= 0) {
/*  169 */       return true;
/*      */     }
/*      */     
/*  172 */     return (((a > 0) ? true : false) == ((b > 0) ? true : false));
/*      */   }
/*      */   
/*      */   public static boolean leftQuantizedCloserToEdge(int a, int b) {
/*  176 */     a %= 16;
/*  177 */     if (a > 8) a -= 16; 
/*  178 */     if (a < -8) a += 16;
/*      */     
/*  180 */     b %= 16;
/*  181 */     if (b > 8) b -= 16; 
/*  182 */     if (b < -8) b += 16;
/*      */     
/*  184 */     return (Math.abs(a) < Math.abs(b));
/*      */   }
/*      */   
/*      */   private static class_2382 quantize(class_243 vec3) {
/*  188 */     return new class_2382((int)Math.round(vec3.field_1352 * 16.0D), (int)Math.round(vec3.field_1351 * 16.0D), (int)Math.round(vec3.field_1350 * 16.0D));
/*      */   }
/*      */   
/*      */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*      */     RayCaster.RaycastResult result;
/*  193 */     if (!annotationsDisabled.isEmpty()) {
/*  194 */       return UserAction.ActionResult.NOT_HANDLED;
/*      */     }
/*      */     
/*  197 */     switch (action) {
/*      */       case field_11048:
/*  199 */         if (this.tool[0] != 1) {
/*  200 */           reset();
/*      */         } else {
/*  202 */           switch (this.outlineMode[0]) {
/*      */             case 0:
/*  204 */               reset();
/*      */               break;
/*      */             case 1:
/*  207 */               if (this.outlineLines.isEmpty()) {
/*  208 */                 reset();
/*      */               }
/*      */               break;
/*      */             case 2:
/*  212 */               if (this.outlineBoxStart == null) {
/*  213 */                 reset();
/*      */               }
/*      */               break;
/*      */           } 
/*      */         } 
/*  218 */         switch (this.tool[0]) {
/*      */           case 0:
/*  220 */             result = Tool.raycastBlock(false, false, this.raycastFluids);
/*  221 */             if (result != null) {
/*  222 */               this.linePather = new ToolPatherVec3();
/*  223 */               this.startQuantized = quantize(result.getLocation());
/*  224 */               this.lastRaycastPosition = result.getLocation();
/*  225 */               this.lastUsedDirection = result.getDirection();
/*  226 */               this.lastQuantized = this.startQuantized;
/*      */             } 
/*      */             break;
/*      */           case 2:
/*  230 */             result = Tool.raycastBlock(false, false, this.raycastFluids);
/*  231 */             if (result != null) {
/*  232 */               TextAnnotationData data = createTextAnnotationData(result.getLocation().method_46409(), calculateFallbackYaw(), result.direction());
/*      */               
/*  234 */               if (data != null) {
/*  235 */                 this.justPlacedAnnotation = Annotations.pushCreateAnnotation((AnnotationData)data);
/*  236 */                 if (this.billboardMode[0] == 0 || (this.billboardMode[0] == 2 && result.direction().method_10166() == class_2350.class_2351.field_11052)) {
/*  237 */                   this.justPlacedAnnotation = null;
/*      */                 }
/*      */               } 
/*      */             } 
/*      */             break;
/*      */           case 1:
/*  243 */             result = Tool.raycastBlock(false, false, this.raycastFluids);
/*  244 */             if (result != null) {
/*  245 */               long lastPos; int minX; int minY; class_2338 from; int minZ; class_2338 to; int maxX; int maxY; int maxZ; int size; switch (this.outlineMode[0]) {
/*      */                 case 0:
/*  247 */                   this.outlinePather = new ToolPatherPoint(false);
/*  248 */                   this.outlinePather.includeFluids = this.raycastFluids;
/*  249 */                   this.outlineOffsetIndex = 0;
/*  250 */                   this.outlineOffsets.clear();
/*      */                   break;
/*      */                 case 1:
/*  253 */                   if (this.outlineLines.isEmpty()) {
/*  254 */                     this.outlineLines.add(result.blockPos().method_10063()); break;
/*      */                   } 
/*  256 */                   lastPos = this.outlineLines.getLong(this.outlineLines.size() - 1);
/*  257 */                   from = class_2338.method_10092(lastPos);
/*  258 */                   to = result.blockPos();
/*      */                   
/*  260 */                   if (!from.equals(to)) {
/*  261 */                     this.outlineLines.add(to.method_10063());
/*      */                   }
/*      */                   break;
/*      */                 
/*      */                 case 2:
/*  266 */                   if (this.outlineBoxStart == null) {
/*  267 */                     this.outlineBoxStart = result.blockPos();
/*  268 */                     this.maxBoxSizeReached = false; break;
/*      */                   } 
/*  270 */                   minX = Math.min(this.outlineBoxStart.method_10263(), result.blockPos().method_10263());
/*  271 */                   minY = Math.min(this.outlineBoxStart.method_10264(), result.blockPos().method_10264());
/*  272 */                   minZ = Math.min(this.outlineBoxStart.method_10260(), result.blockPos().method_10260());
/*  273 */                   maxX = Math.max(this.outlineBoxStart.method_10263(), result.blockPos().method_10263());
/*  274 */                   maxY = Math.max(this.outlineBoxStart.method_10264(), result.blockPos().method_10264());
/*  275 */                   maxZ = Math.max(this.outlineBoxStart.method_10260(), result.blockPos().method_10260());
/*      */                   
/*  277 */                   size = (maxX - minX + 1) * (maxY - minY + 1) * (maxZ - minZ + 1);
/*      */                   
/*  279 */                   if (size <= 1000000) {
/*      */                     
/*  281 */                     BoxOutlineAnnotationData annotation = new BoxOutlineAnnotationData(minX, minY, minZ, maxX, maxY, maxZ, colourFromFloat(this.colour[0], this.colour[1], this.colour[2]));
/*  282 */                     Annotations.pushCreateAnnotation((AnnotationData)annotation);
/*      */                   } 
/*      */                   
/*  285 */                   reset();
/*      */                   break;
/*      */               } 
/*      */             
/*      */             } 
/*      */             break;
/*      */           case 3:
/*  292 */             result = Tool.raycastBlock(false, false, this.raycastFluids);
/*  293 */             if (result != null) {
/*  294 */               ImageAnnotationData annotation = createImageAnnotationData(result.getLocation().method_46409(), calculateFallbackYaw(), result.direction());
/*  295 */               this.justPlacedAnnotation = Annotations.pushCreateAnnotation((AnnotationData)annotation);
/*  296 */               if (this.billboardMode[0] == 0 || (this.billboardMode[0] == 2 && result.direction().method_10166() == class_2350.class_2351.field_11052)) {
/*  297 */                 this.justPlacedAnnotation = null;
/*      */               }
/*      */             } 
/*      */             break;
/*      */           case 4:
/*  302 */             this.deleteMouseDragStart = new class_241(EditorUI.getIO().getMousePosX(), EditorUI.getIO().getMousePosY());
/*      */             break;
/*      */         } 
/*      */         
/*  306 */         return UserAction.ActionResult.USED_STOP;
/*      */       
/*      */       case field_11052:
/*  309 */         if (canBeResetByUndo()) {
/*  310 */           reset();
/*  311 */         } else if (!this.outlineLines.isEmpty()) {
/*  312 */           this.outlineLines.removeLong(this.outlineLines.size() - 1);
/*  313 */           if (this.outlineLines.isEmpty()) {
/*  314 */             reset();
/*      */           }
/*      */         } else {
/*  317 */           Annotations.undo();
/*      */         } 
/*      */         
/*  320 */         return UserAction.ActionResult.USED_STOP;
/*      */       
/*      */       case field_11051:
/*  323 */         if (canBeResetByUndo() || !this.outlineLines.isEmpty()) {
/*  324 */           return UserAction.ActionResult.USED_STOP;
/*      */         }
/*      */         
/*  327 */         Annotations.redo();
/*  328 */         return UserAction.ActionResult.USED_STOP;
/*      */       
/*      */       case null:
/*  331 */         if (this.tool[0] == 5 && !EditorUI.isCtrlOrCmdDown()) {
/*  332 */           for (Map.Entry<UUID, Annotation> entry : (Iterable<Map.Entry<UUID, Annotation>>)Annotations.visibleAnnotations()) {
/*  333 */             Annotation annotation = entry.getValue();
/*      */             
/*  335 */             Gizmo gizmo = annotation.getGizmo();
/*  336 */             if (gizmo != null && gizmo.leftClick()) {
/*  337 */               this.selectedGizmo = gizmo;
/*  338 */               this.selectedAnnotation = entry.getKey();
/*  339 */               this.lastSelectedAnnotation = null;
/*  340 */               return UserAction.ActionResult.USED_STOP;
/*      */             } 
/*      */           } 
/*  343 */         } else if (this.selectedGizmo != null && this.selectedGizmo.leftClick()) {
/*  344 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*      */         
/*  347 */         this.selectedGizmo = null;
/*  348 */         this.selectedAnnotation = null;
/*  349 */         this.lastSelectedAnnotation = null;
/*      */         break;
/*      */       case null:
/*  352 */         if (this.selectedGizmo != null) {
/*  353 */           for (Map.Entry<UUID, Annotation> entry : (Iterable<Map.Entry<UUID, Annotation>>)Annotations.visibleAnnotations()) {
/*  354 */             Annotation annotation = entry.getValue();
/*  355 */             if (this.selectedGizmo == annotation.getGizmo()) {
/*  356 */               Annotations.push(AnnotationHistoryElement.makeDeleteAnnotation(entry.getKey(), ((Annotation)entry.getValue()).getData()));
/*  357 */               return UserAction.ActionResult.USED_STOP;
/*      */             } 
/*      */           } 
/*      */         }
/*  361 */         reset();
/*  362 */         return UserAction.ActionResult.USED_STOP;
/*      */     } 
/*      */     
/*  365 */     return UserAction.ActionResult.NOT_HANDLED;
/*      */   }
/*      */   
/*      */   private static float calculateFallbackYaw() {
/*  369 */     float yaw = (class_310.method_1551()).field_1724.method_36454();
/*  370 */     float roundedYaw = (Math.round(yaw / 90.0F) * 90);
/*  371 */     float difference = Math.abs(class_3532.method_15393(yaw - roundedYaw));
/*      */     
/*  373 */     if (difference < 7.5D) {
/*  374 */       return roundedYaw;
/*      */     }
/*  376 */     return yaw;
/*      */   }
/*      */ 
/*      */   
/*      */   private TextAnnotationData createTextAnnotationData(Vector3f position, float fallbackYaw, class_2350 direction) {
/*  381 */     String textContent = ImGuiHelper.getString(this.textContent);
/*  382 */     if (!textContent.isBlank()) {
/*  383 */       int colour = colourFromFloat(this.colour[0], this.colour[1], this.colour[2]) & 0xFFFFFF;
/*  384 */       colour |= (int)(this.opacity[0] * 255.0F) << 24;
/*  385 */       return new TextAnnotationData(textContent, position, new Quaternionf(), direction, fallbackYaw, this.textScale[0], this.billboardMode[0], colour, this.textShadow);
/*      */     } 
/*      */ 
/*      */     
/*  389 */     return null;
/*      */   }
/*      */   
/*      */   private ImageAnnotationData createImageAnnotationData(Vector3f position, float fallbackYaw, class_2350 direction) {
/*  393 */     return new ImageAnnotationData(ImGuiHelper.getString(this.imageUrl), position, new Quaternionf(), direction, fallbackYaw, this.imageWidth[0], this.opacity[0], this.billboardMode[0]);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean canBeResetByUndo() {
/*  399 */     return (this.deleteMouseDragStart != null || this.outlineBoxStart != null || this.outlinePather != null || this.linePather != null);
/*      */   }
/*      */   
/*      */   private static int colourFromFloat(float red, float green, float blue) {
/*  403 */     int redI = (int)(red * 255.0F);
/*  404 */     int greenI = (int)(green * 255.0F);
/*  405 */     int blueI = (int)(blue * 255.0F);
/*  406 */     return 0xFF000000 | redI << 16 | greenI << 8 | blueI;
/*      */   }
/*      */ 
/*      */   
/*      */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/*  411 */     if (!annotationsDisabled.isEmpty()) {
/*      */       return;
/*      */     }
/*      */     
/*  415 */     update(camera);
/*      */     
/*  417 */     if (this.startQuantized != null && !this.quantizedLineOffsets.isEmpty()) {
/*  418 */       LineAnnotation.drawStatic(camera.method_19326(), matrices, projection, this.startQuantized, this.quantizedLineOffsets, this.lineWidth[0], 
/*  419 */           colourFromFloat(this.colour[0], this.colour[1], this.colour[2]));
/*      */     }
/*      */     
/*  422 */     if (this.startOutline != null) {
/*      */       
/*  424 */       FreehandOutlineAnnotationData data = new FreehandOutlineAnnotationData(this.startOutline, this.outlineOffsets.elements(), this.outlineOffsetIndex, colourFromFloat(this.colour[0], this.colour[1], this.colour[2]));
/*  425 */       OutlineAnnotation.drawStatic(camera, (class_310.method_1551()).field_1687, matrices, projection, (OutlineAnnotationData)data);
/*      */     } 
/*  427 */     if (!this.outlineLines.isEmpty()) {
/*      */       long[] positions;
/*      */       
/*  430 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, false, this.raycastFluids);
/*  431 */       if (result != null) {
/*  432 */         positions = new long[this.outlineLines.size() + 1];
/*  433 */         this.outlineLines.toArray(positions);
/*  434 */         positions[positions.length - 1] = result.blockPos().method_10063();
/*      */       } else {
/*  436 */         positions = this.outlineLines.toLongArray();
/*      */       } 
/*      */       
/*  439 */       LinesOutlineAnnotationData data = new LinesOutlineAnnotationData(positions, colourFromFloat(this.colour[0], this.colour[1], this.colour[2]));
/*  440 */       OutlineAnnotation.drawStatic(camera, (class_310.method_1551()).field_1687, matrices, projection, (OutlineAnnotationData)data);
/*      */     } 
/*  442 */     if (this.outlineBoxStart != null) {
/*  443 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, false, this.raycastFluids);
/*  444 */       if (result != null) {
/*  445 */         int minX = Math.min(this.outlineBoxStart.method_10263(), result.blockPos().method_10263());
/*  446 */         int minY = Math.min(this.outlineBoxStart.method_10264(), result.blockPos().method_10264());
/*  447 */         int minZ = Math.min(this.outlineBoxStart.method_10260(), result.blockPos().method_10260());
/*  448 */         int maxX = Math.max(this.outlineBoxStart.method_10263(), result.blockPos().method_10263());
/*  449 */         int maxY = Math.max(this.outlineBoxStart.method_10264(), result.blockPos().method_10264());
/*  450 */         int maxZ = Math.max(this.outlineBoxStart.method_10260(), result.blockPos().method_10260());
/*      */         
/*  452 */         int size = (maxX - minX + 1) * (maxY - minY + 1) * (maxZ - minZ + 1);
/*  453 */         this.maxBoxSizeReached = (size > 1000000);
/*  454 */         if (!this.maxBoxSizeReached) {
/*      */           
/*  456 */           BoxOutlineAnnotationData data = new BoxOutlineAnnotationData(minX, minY, minZ, maxX, maxY, maxZ, colourFromFloat(this.colour[0], this.colour[1], this.colour[2]));
/*  457 */           OutlineAnnotation.drawStatic(camera, (class_310.method_1551()).field_1687, matrices, projection, (OutlineAnnotationData)data);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  462 */     boolean showedSelectedGizmo = false;
/*      */     
/*  464 */     if (this.tool[0] == 5) {
/*  465 */       class_243 lookDirection = Tool.getLookDirection();
/*  466 */       boolean isLeftDown = Tool.isMouseDown(0);
/*  467 */       boolean isCtrlDown = EditorUI.isCtrlOrCmdDown();
/*  468 */       boolean showGizmos = !isCtrlDown;
/*      */       
/*  470 */       for (Map.Entry<UUID, Annotation> entry : (Iterable<Map.Entry<UUID, Annotation>>)Annotations.visibleAnnotations()) {
/*  471 */         Annotation annotation = entry.getValue();
/*      */         
/*  473 */         Gizmo gizmo = annotation.getGizmo();
/*  474 */         if (gizmo != null) {
/*  475 */           gizmo.enableAxes = (gizmo == this.selectedGizmo);
/*  476 */           if (gizmo == this.selectedGizmo) {
/*  477 */             showedSelectedGizmo = true;
/*      */           }
/*      */           
/*  480 */           boolean wasGrabbed = gizmo.isGrabbed();
/*      */           
/*  482 */           class_243 previousTarget = gizmo.getTargetVec();
/*  483 */           gizmo.update(time, lookDirection, isLeftDown, isCtrlDown, true);
/*  484 */           class_243 currentTarget = gizmo.getTargetVec();
/*      */           
/*  486 */           if (!previousTarget.equals(currentTarget)) {
/*  487 */             Annotations.push(new AnnotationHistoryElement((AnnotationUpdateAction)new AnnotationUpdateAction.MoveAnnotation(entry
/*  488 */                     .getKey(), previousTarget.method_46409()), (AnnotationUpdateAction)new AnnotationUpdateAction.MoveAnnotation(entry
/*  489 */                     .getKey(), currentTarget.method_46409())));
/*      */           }
/*      */ 
/*      */           
/*  493 */           if (wasGrabbed && gizmo.isGrabbed()) {
/*  494 */             gizmo.render(matrices, camera, isCtrlDown);
/*  495 */             showGizmos = false;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  500 */       if (showGizmos) {
/*  501 */         for (Map.Entry<UUID, Annotation> entry : (Iterable<Map.Entry<UUID, Annotation>>)Annotations.visibleAnnotations()) {
/*  502 */           Annotation annotation = entry.getValue();
/*      */           
/*  504 */           Gizmo gizmo = annotation.getGizmo();
/*  505 */           if (gizmo != null) {
/*  506 */             gizmo.render(matrices, camera, false);
/*      */           }
/*      */         } 
/*      */       }
/*  510 */     } else if (this.selectedGizmo != null) {
/*  511 */       boolean isLeftDown = Tool.isMouseDown(0);
/*  512 */       boolean isCtrlDown = EditorUI.isCtrlOrCmdDown();
/*      */       
/*  514 */       for (Map.Entry<UUID, Annotation> entry : (Iterable<Map.Entry<UUID, Annotation>>)Annotations.visibleAnnotations()) {
/*  515 */         Annotation annotation = entry.getValue();
/*      */         
/*  517 */         Gizmo gizmo = annotation.getGizmo();
/*  518 */         if (gizmo != null && gizmo == this.selectedGizmo) {
/*  519 */           gizmo.enableAxes = true;
/*  520 */           showedSelectedGizmo = true;
/*      */           
/*  522 */           boolean wasGrabbed = gizmo.isGrabbed();
/*      */           
/*  524 */           class_243 previousTarget = gizmo.getTargetVec();
/*  525 */           gizmo.update(time, Tool.getLookDirection(), isLeftDown, isCtrlDown, true);
/*  526 */           class_243 currentTarget = gizmo.getTargetVec();
/*      */           
/*  528 */           if (!previousTarget.equals(currentTarget)) {
/*  529 */             Annotations.push(new AnnotationHistoryElement((AnnotationUpdateAction)new AnnotationUpdateAction.MoveAnnotation(entry
/*  530 */                     .getKey(), previousTarget.method_46409()), (AnnotationUpdateAction)new AnnotationUpdateAction.MoveAnnotation(entry
/*  531 */                     .getKey(), currentTarget.method_46409())));
/*      */           }
/*      */ 
/*      */           
/*  535 */           if (wasGrabbed && gizmo.isGrabbed()) {
/*  536 */             gizmo.render(matrices, camera, isCtrlDown); continue;
/*  537 */           }  if (!isCtrlDown) {
/*  538 */             gizmo.render(matrices, camera, false);
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  544 */     if (!showedSelectedGizmo) {
/*  545 */       this.selectedGizmo = null;
/*  546 */       this.selectedAnnotation = null;
/*  547 */       this.lastSelectedAnnotation = null;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void update(class_4184 camera) {
/*  552 */     if (Tool.cancelUsing()) {
/*  553 */       reset();
/*      */     }
/*  555 */     updateErase();
/*  556 */     updateOutline();
/*  557 */     updateDraw(camera);
/*      */   }
/*      */   
/*      */   private void updateErase() {
/*  561 */     if (this.deleteMouseDragStart != null && !Tool.isMouseDown(1)) {
/*  562 */       class_241 end = new class_241(ImGui.getMousePosX(), ImGui.getMousePosY());
/*  563 */       Annotations.erase(this.deleteMouseDragStart, end);
/*  564 */       reset();
/*      */     } 
/*      */   }
/*      */   
/*      */   private void updateOutline() {
/*  569 */     if (this.outlinePather != null) {
/*  570 */       this.outlinePather.update((x, y, z) -> {
/*      */             if (this.startOutline == null) {
/*      */               this.startOutline = new class_2338(x, y, z);
/*      */               
/*      */               this.lastOutlinePos.method_10103(x, y, z);
/*      */               
/*      */               return;
/*      */             } 
/*      */             
/*      */             int dx = x - this.lastOutlinePos.method_10263();
/*      */             
/*      */             int dy = y - this.lastOutlinePos.method_10264();
/*      */             
/*      */             int dz = z - this.lastOutlinePos.method_10260();
/*      */             
/*      */             if (dx == 0 && dy == 0 && dz == 0) {
/*      */               return;
/*      */             }
/*      */             class_2350 direction = PositionUtils.directionFromDelta(dx, dy, dz);
/*      */             Objects.requireNonNull(direction);
/*      */             byte directionValue = (byte)direction.method_10146();
/*      */             int indexModulo = this.outlineOffsetIndex % 3;
/*      */             if (indexModulo == 0) {
/*      */               this.outlineOffsets.add(directionValue);
/*      */             } else {
/*      */               byte last = this.outlineOffsets.getByte(this.outlineOffsets.size() - 1);
/*      */               if (indexModulo == 1) {
/*      */                 this.outlineOffsets.set(this.outlineOffsets.size() - 1, (byte)(last + directionValue * 6));
/*      */               } else {
/*      */                 this.outlineOffsets.set(this.outlineOffsets.size() - 1, (byte)(last + directionValue * 6 * 6));
/*      */               } 
/*      */             } 
/*      */             this.outlineOffsetIndex++;
/*      */             this.lastOutlinePos.method_10103(x, y, z);
/*      */           });
/*  605 */       if (!Tool.isMouseDown(1)) {
/*      */         
/*  607 */         FreehandOutlineAnnotationData annotation = new FreehandOutlineAnnotationData(this.startOutline, this.outlineOffsets.toByteArray(), this.outlineOffsetIndex, colourFromFloat(this.colour[0], this.colour[1], this.colour[2]));
/*  608 */         Annotations.pushCreateAnnotation((AnnotationData)annotation);
/*      */         
/*  610 */         reset();
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private void updateDraw(class_4184 camera) {
/*  616 */     if (this.linePather != null) {
/*  617 */       class_2382 cameraPosition = quantize(camera.method_19326());
/*      */       
/*  619 */       double distanceSq = camera.method_19326().method_1025(this.lastRaycastPosition);
/*  620 */       double distance = Math.sqrt(distanceSq);
/*  621 */       int levelOfDetail = (int)Math.max(1.0D, Math.ceil(distance / 16.0D));
/*  622 */       double threshold = levelOfDetail / 16.0D;
/*  623 */       double thresholdSq = threshold * threshold;
/*      */       
/*  625 */       this.linePather.update(raycastResult -> {
/*      */             boolean emitPoint = (this.lastRaycastPosition.method_1025(raycastResult.getLocation()) > thresholdSq);
/*  627 */             int i = emitPoint | ((this.currentDirection == null || this.currentDirection != raycastResult.direction()) ? 1 : 0);
/*      */             
/*      */             if (i != 0 && !this.raycastPositions.isEmpty()) {
/*      */               double sumX = 0.0D;
/*      */               
/*      */               double sumY = 0.0D;
/*      */               
/*      */               double sumZ = 0.0D;
/*      */               
/*      */               int sumCount = 0;
/*      */               
/*      */               for (class_243 raycastPosition : this.raycastPositions) {
/*      */                 sumX += raycastPosition.field_1352;
/*      */                 
/*      */                 sumY += raycastPosition.field_1351;
/*      */                 
/*      */                 sumZ += raycastPosition.field_1350;
/*      */                 
/*      */                 sumCount++;
/*      */               } 
/*      */               class_243 position = new class_243(sumX / sumCount, sumY / sumCount, sumZ / sumCount);
/*      */               class_2382 quantized = quantize(position);
/*      */               if (!quantized.equals(this.lastQuantized)) {
/*      */                 handleDrawFromTo(cameraPosition, this.lastQuantized, quantized, this.lastUsedDirection.method_10166(), this.currentDirection.method_10166());
/*      */                 this.lastQuantized = quantized;
/*      */                 this.lastUsedDirection = this.currentDirection;
/*      */                 this.lastRaycastPosition = position;
/*      */               } 
/*      */               this.raycastPositions.clear();
/*      */             } 
/*      */             this.currentDirection = raycastResult.direction();
/*      */             this.raycastPositions.add(raycastResult.getLocation());
/*      */           });
/*  660 */       if (!Tool.isMouseDown(1)) {
/*  661 */         if (!this.quantizedLineOffsets.isEmpty()) {
/*      */           
/*  663 */           LineAnnotationData annotation = new LineAnnotationData(this.startQuantized, this.quantizedLineOffsets.toByteArray(), this.lineWidth[0], colourFromFloat(this.colour[0], this.colour[1], this.colour[2]));
/*  664 */           Annotations.pushCreateAnnotation((AnnotationData)annotation);
/*      */         } 
/*      */         
/*  667 */         reset();
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private void handleDrawFromTo(class_2382 cameraPosition, class_2382 from, class_2382 to, class_2350.class_2351 fromAxis, class_2350.class_2351 toAxis) {
/*  673 */     if (from.equals(to)) {
/*      */       return;
/*      */     }
/*      */     
/*  677 */     if (fromAxis != toAxis) {
/*  678 */       switch (fromAxis) { default: throw new IncompatibleClassChangeError();
/*      */         case field_11048: 
/*      */         case field_11052: 
/*  681 */         case field_11051: break; }  class_2382 middle = new class_2382(to.method_10263(), to.method_10264(), from.method_10260());
/*      */       
/*  683 */       handleDrawFromTo(cameraPosition, from, middle, fromAxis, fromAxis);
/*  684 */       handleDrawFromTo(cameraPosition, middle, to, toAxis, toAxis); return;
/*      */     } 
/*  686 */     if (fromAxis.method_10173(from.method_10263(), from.method_10264(), from.method_10260()) != fromAxis.method_10173(to.method_10263(), to.method_10264(), to.method_10260())) {
/*  687 */       Vector2i from2d; Vector2i to2d; Vector2i middle; class_2350.class_2351 axis; switch (fromAxis) {
/*      */         case field_11048:
/*  689 */           from2d = new Vector2i(from.method_10264(), from.method_10260());
/*  690 */           to2d = new Vector2i(to.method_10264(), to.method_10260());
/*      */           
/*  692 */           if (cameraPosition.method_10262(from) > cameraPosition.method_10262(to)) {
/*  693 */             Vector2i temp = from2d;
/*  694 */             from2d = to2d;
/*  695 */             to2d = temp;
/*      */           } 
/*      */           
/*  698 */           middle = (Vector2i)Rasterization2D.bresenhamReturn(from2d, to2d, (y, z) -> 
/*  699 */               (y % 16 == 0 || z % 16 == 0) ? new Vector2i(y, z) : null);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  706 */           if (middle == null) {
/*  707 */             middle = new Vector2i((to.method_10264() + from.method_10264()) / 2, (to.method_10260() + from.method_10260()) / 2);
/*      */           }
/*      */           
/*  710 */           axis = leftQuantizedCloserToEdge(middle.x, middle.y) ? class_2350.class_2351.field_11052 : class_2350.class_2351.field_11051;
/*      */           
/*  712 */           handleDrawFromTo(cameraPosition, from, new class_2382(from.method_10263(), middle.x, middle.y), fromAxis, fromAxis);
/*  713 */           handleDrawFromTo(cameraPosition, new class_2382(from.method_10263(), middle.x, middle.y), new class_2382(to.method_10263(), middle.x, middle.y), axis, axis);
/*  714 */           handleDrawFromTo(cameraPosition, new class_2382(to.method_10263(), middle.x, middle.y), to, toAxis, toAxis);
/*      */           return;
/*      */         
/*      */         case field_11052:
/*  718 */           from2d = new Vector2i(from.method_10263(), from.method_10260());
/*  719 */           to2d = new Vector2i(to.method_10263(), to.method_10260());
/*      */           
/*  721 */           if (cameraPosition.method_10262(from) > cameraPosition.method_10262(to)) {
/*  722 */             Vector2i temp = from2d;
/*  723 */             from2d = to2d;
/*  724 */             to2d = temp;
/*      */           } 
/*      */           
/*  727 */           middle = (Vector2i)Rasterization2D.bresenhamReturn(from2d, to2d, (x, z) -> 
/*  728 */               (x % 16 == 0 || z % 16 == 0) ? new Vector2i(x, z) : null);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  735 */           if (middle == null) {
/*  736 */             middle = new Vector2i((to.method_10263() + from.method_10263()) / 2, (to.method_10260() + from.method_10260()) / 2);
/*      */           }
/*      */           
/*  739 */           axis = leftQuantizedCloserToEdge(middle.x, middle.y) ? class_2350.class_2351.field_11048 : class_2350.class_2351.field_11051;
/*      */           
/*  741 */           handleDrawFromTo(cameraPosition, from, new class_2382(middle.x, from.method_10264(), middle.y), fromAxis, fromAxis);
/*  742 */           handleDrawFromTo(cameraPosition, new class_2382(middle.x, from.method_10264(), middle.y), new class_2382(middle.x, to.method_10264(), middle.y), axis, axis);
/*  743 */           handleDrawFromTo(cameraPosition, new class_2382(middle.x, to.method_10264(), middle.y), to, toAxis, toAxis);
/*      */           return;
/*      */         
/*      */         case field_11051:
/*  747 */           from2d = new Vector2i(from.method_10263(), from.method_10264());
/*  748 */           to2d = new Vector2i(to.method_10263(), to.method_10264());
/*      */           
/*  750 */           if (cameraPosition.method_10262(from) > cameraPosition.method_10262(to)) {
/*  751 */             Vector2i temp = from2d;
/*  752 */             from2d = to2d;
/*  753 */             to2d = temp;
/*      */           } 
/*      */           
/*  756 */           middle = (Vector2i)Rasterization2D.bresenhamReturn(from2d, to2d, (x, y) -> 
/*  757 */               (x % 16 == 0 || y % 16 == 0) ? new Vector2i(x, y) : null);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  764 */           if (middle == null) {
/*  765 */             middle = new Vector2i((to.method_10263() + from.method_10263()) / 2, (to.method_10264() + from.method_10264()) / 2);
/*      */           }
/*      */           
/*  768 */           axis = leftQuantizedCloserToEdge(middle.x, middle.y) ? class_2350.class_2351.field_11048 : class_2350.class_2351.field_11052;
/*      */           
/*  770 */           handleDrawFromTo(cameraPosition, from, new class_2382(middle.x, middle.y, from.method_10260()), fromAxis, fromAxis);
/*  771 */           handleDrawFromTo(cameraPosition, new class_2382(middle.x, middle.y, from.method_10260()), new class_2382(middle.x, middle.y, to.method_10260()), axis, axis);
/*  772 */           handleDrawFromTo(cameraPosition, new class_2382(middle.x, middle.y, to.method_10260()), to, toAxis, toAxis);
/*      */           return;
/*      */       } 
/*      */ 
/*      */     
/*      */     } 
/*  778 */     class_2338.class_2339 last = new class_2338.class_2339(from.method_10263(), from.method_10264(), from.method_10260());
/*  779 */     Rasterization3D.bresenhamSkipFrom(from, to, (x1, y1, z1) -> {
/*      */           int dx = x1 - last.method_10263();
/*      */           int dy = y1 - last.method_10264();
/*      */           int dz = z1 - last.method_10260();
/*      */           while (!this.quantizedLineOffsets.isEmpty()) {
/*      */             byte lastOffsetId = this.quantizedLineOffsets.getByte(this.quantizedLineOffsets.size() - 1);
/*      */             AnnotationByteOffset lastOffset = AnnotationByteOffset.idToOffset(lastOffsetId);
/*      */             if (lastOffset.axis() != fromAxis || !compatibleSign(lastOffset.dx(), dx) || !compatibleSign(lastOffset.dy(), dy) || !compatibleSign(lastOffset.dz(), dz)) {
/*      */               break;
/*      */             }
/*      */             int combinedOffsetId = AnnotationByteOffset.offsetToId(lastOffset.dx() + dx, lastOffset.dy() + dy, lastOffset.dz() + dz, lastOffset.axis());
/*      */             if (combinedOffsetId >= 0) {
/*      */               this.quantizedLineOffsets.removeByte(this.quantizedLineOffsets.size() - 1);
/*      */               dx += lastOffset.dx();
/*      */               dy += lastOffset.dy();
/*      */               dz += lastOffset.dz();
/*      */             } 
/*      */           } 
/*      */           if (dx != 0 || dy != 0 || dz != 0) {
/*      */             int offset = AnnotationByteOffset.offsetToId(dx, dy, dz, fromAxis);
/*      */             if (offset == -1) {
/*      */               throw new FaultyImplementationError();
/*      */             }
/*      */             this.quantizedLineOffsets.add((byte)offset);
/*      */           } 
/*      */           last.method_10103(x1, y1, z1);
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void displayImguiOptions() {
/*  817 */     if (!AxiomClient.hasPermission(AxiomPermission.ANNOTATION_CREATE)) {
/*  818 */       ImGui.textWrapped("⚠ The server does not allow creating annotations"); return;
/*      */     } 
/*  820 */     if (annotationsDisabled.contains(AnnotationsDisabled.UNAVAILABLE)) {
/*  821 */       ImGui.textWrapped("⚠ Annotations in Multiplayer is a Commercial License feature. Click for more information");
/*  822 */       ImGuiHelper.openCommercialLicenseOnClick();
/*      */       
/*      */       return;
/*      */     } 
/*  826 */     if (!this.outlineLines.isEmpty()) {
/*  827 */       if (ImGui.button("Finish Lines")) {
/*      */         
/*  829 */         LinesOutlineAnnotationData annotation = new LinesOutlineAnnotationData(this.outlineLines.toLongArray(), colourFromFloat(this.colour[0], this.colour[1], this.colour[2]));
/*  830 */         Annotations.pushCreateAnnotation((AnnotationData)annotation);
/*  831 */         reset();
/*      */       } 
/*      */       
/*      */       return;
/*      */     } 
/*  836 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.annotation"));
/*      */     
/*  838 */     float toolButtonSizeX = (32.0F + ImGui.getStyle().getFramePaddingX() * 2.0F) * EditorUI.getUiScale();
/*  839 */     float toolButtonSizeY = (32.0F + ImGui.getStyle().getFramePaddingY() * 2.0F) * EditorUI.getUiScale();
/*  840 */     float strideX = toolButtonSizeX + ImGui.getStyle().getItemInnerSpacingX();
/*  841 */     float strideY = toolButtonSizeY + ImGui.getStyle().getItemInnerSpacingY();
/*      */     
/*  843 */     int rows = Math.max(1, (int)Math.ceil((strideX * TOOL_NAMES.length / (ImGui.getContentRegionAvailX() + toolButtonSizeX / 3.0F))));
/*  844 */     int buttonsPerRow = (int)Math.ceil((TOOL_NAMES.length / rows));
/*      */     
/*  846 */     float currentX = ImGui.getCursorPosX();
/*  847 */     float currentY = ImGui.getCursorPosY();
/*  848 */     float originalX = currentX;
/*      */     
/*  850 */     int buttonActiveCol = ImGui.getColorU32(23);
/*      */     
/*  852 */     ImGui.pushFont(EditorUI.icons);
/*      */     
/*  854 */     int activeTool = this.tool[0];
/*      */     
/*  856 */     for (int i = 0; i <= 5; i++) {
/*  857 */       if (i > 0 && i % buttonsPerRow == 0) {
/*  858 */         currentX = originalX;
/*  859 */         currentY += strideY;
/*      */       } 
/*      */       
/*  862 */       ImGui.setCursorPos(currentX, currentY);
/*      */       
/*  864 */       if (i == activeTool) {
/*  865 */         ImGuiHelper.pushStyleColor(21, buttonActiveCol);
/*      */       }
/*      */       
/*  868 */       ImGui.pushID(i);
/*  869 */       if (ImGui.button(TOOL_ICONS[i], toolButtonSizeX, toolButtonSizeY) && 
/*  870 */         i != activeTool) {
/*  871 */         this.tool[0] = i;
/*  872 */         reset();
/*      */       } 
/*      */       
/*  875 */       ImGui.popID();
/*      */       
/*  877 */       if (i == activeTool) {
/*  878 */         ImGuiHelper.popStyleColor();
/*      */       }
/*      */       
/*  881 */       if (ImGui.isItemHovered()) {
/*  882 */         ImGui.popFont();
/*      */         
/*  884 */         ImGui.beginTooltip();
/*  885 */         ImGui.text(TOOL_NAMES[i]);
/*  886 */         ImGui.endTooltip();
/*      */         
/*  888 */         ImGui.pushFont(EditorUI.icons);
/*      */       } 
/*      */       
/*  891 */       currentX += strideX;
/*      */     } 
/*  893 */     ImGui.popFont();
/*      */     
/*  895 */     if (this.deleteMouseDragStart != null) {
/*  896 */       float mouseX = ImGui.getMousePosX();
/*  897 */       float mouseY = ImGui.getMousePosY();
/*  898 */       float minX = Math.min(this.deleteMouseDragStart.field_1343, mouseX);
/*  899 */       float maxX = Math.max(this.deleteMouseDragStart.field_1343, mouseX);
/*  900 */       float minY = Math.min(this.deleteMouseDragStart.field_1342, mouseY);
/*  901 */       float maxY = Math.max(this.deleteMouseDragStart.field_1342, mouseY);
/*      */       
/*  903 */       ImGui.getForegroundDrawList().addRectFilled(minX, minY, maxX, maxY, -2147483393, 4.0F);
/*  904 */       ImGui.getForegroundDrawList().addRect(minX, minY, maxX, maxY, -16776961);
/*      */     } 
/*      */     
/*  907 */     if (this.tool[0] == 0) {
/*  908 */       ImGuiHelper.separatorWithText("Options");
/*  909 */       ImGui.sliderFloat("Line Width", this.lineWidth, 1.0F, 8.0F);
/*  910 */       ImGuiHelper.colorPicker3WithBlockDrop("Color", this.colour);
/*  911 */     } else if (this.tool[0] == 1) {
/*  912 */       ImGuiHelper.separatorWithText("Options");
/*  913 */       ImGuiHelper.combo("Mode", this.outlineMode, new String[] { "Freehand", "Lines", "Box" });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  919 */       if (this.outlineMode[0] == 2 && this.maxBoxSizeReached) {
/*  920 */         ImGui.textWrapped("⚠ Maximum outline box size reached. Boxes with a volume of >1,000,000 are disallowed for performance reasons");
/*      */       } else {
/*  922 */         ImGuiHelper.colorPicker3WithBlockDrop("Color", this.colour);
/*      */       } 
/*  924 */     } else if (this.tool[0] == 2) {
/*  925 */       ImGuiHelper.separatorWithText("Options");
/*  926 */       renderTextOptions();
/*  927 */     } else if (this.tool[0] == 3) {
/*  928 */       ImGuiHelper.separatorWithText("Options");
/*  929 */       renderImageOptions();
/*  930 */     } else if (this.tool[0] == 5 && this.selectedAnnotation != null) {
/*  931 */       AnnotationData annotationData = Annotations.getData(this.selectedAnnotation);
/*  932 */       if (!Objects.equals(this.lastSelectedAnnotation, this.selectedAnnotation)) {
/*  933 */         this.lastSelectedAnnotation = this.selectedAnnotation;
/*      */         
/*  935 */         if (annotationData instanceof TextAnnotationData) { TextAnnotationData textAnnotationData = (TextAnnotationData)annotationData;
/*  936 */           this.textShadow = textAnnotationData.shadow();
/*  937 */           this.textScale[0] = Math.round(textAnnotationData.scale());
/*  938 */           this.billboardMode[0] = textAnnotationData.billboardMode();
/*  939 */           this.textContent.set(textAnnotationData.text());
/*  940 */           this.colour[0] = (textAnnotationData.colour() >> 16 & 0xFF) / 255.0F;
/*  941 */           this.colour[1] = (textAnnotationData.colour() >> 8 & 0xFF) / 255.0F;
/*  942 */           this.colour[2] = (textAnnotationData.colour() & 0xFF) / 255.0F;
/*  943 */           this.opacity[0] = (textAnnotationData.colour() >> 24 & 0xFF) / 255.0F; }
/*  944 */         else if (annotationData instanceof ImageAnnotationData) { ImageAnnotationData imageAnnotationData = (ImageAnnotationData)annotationData;
/*  945 */           this.imageWidth[0] = Math.round(imageAnnotationData.width());
/*  946 */           this.billboardMode[0] = imageAnnotationData.billboardMode();
/*  947 */           this.imageUrl.set(imageAnnotationData.imageUrl());
/*  948 */           this.opacity[0] = imageAnnotationData.opacity(); }
/*      */       
/*      */       } 
/*      */       
/*  952 */       if (annotationData instanceof TextAnnotationData) { TextAnnotationData oldData = (TextAnnotationData)annotationData;
/*  953 */         ImGuiHelper.separatorWithText("Options");
/*  954 */         renderTextOptions();
/*  955 */         if (ImGui.button("Update")) {
/*  956 */           TextAnnotationData newData = createTextAnnotationData(oldData.position(), oldData.fallbackYaw(), oldData.direction());
/*  957 */           if (!Objects.equals(newData, oldData)) {
/*  958 */             Annotations.pushUpdateAnnotation(this.selectedAnnotation, (AnnotationData)oldData, (AnnotationData)newData);
/*  959 */             this.justPlacedAnnotation = this.selectedAnnotation;
/*      */           } 
/*      */         }  }
/*  962 */       else if (annotationData instanceof ImageAnnotationData) { ImageAnnotationData oldData = (ImageAnnotationData)annotationData;
/*  963 */         ImGuiHelper.separatorWithText("Options");
/*  964 */         renderImageOptions();
/*  965 */         if (ImGui.button("Update")) {
/*  966 */           ImageAnnotationData newData = createImageAnnotationData(oldData.position(), oldData.fallbackYaw(), oldData.direction());
/*  967 */           if (!Objects.equals(newData, oldData)) {
/*  968 */             Annotations.pushUpdateAnnotation(this.selectedAnnotation, (AnnotationData)oldData, (AnnotationData)newData);
/*  969 */             this.justPlacedAnnotation = this.selectedAnnotation;
/*      */           } 
/*      */         }  }
/*      */     
/*      */     } 
/*      */     
/*  975 */     if (this.tool[0] != 5 && this.tool[0] != 4) {
/*  976 */       ImGui.separator();
/*      */       
/*  978 */       if (ImGui.checkbox("Raycast Fluids", this.raycastFluids)) {
/*  979 */         this.raycastFluids = !this.raycastFluids;
/*      */       }
/*      */     } 
/*      */     
/*  983 */     ImGui.separator();
/*      */     
/*  985 */     int annotationCount = Annotations.totalCount();
/*  986 */     int visibleAnnotationCount = Annotations.visibleAnnotations().size();
/*  987 */     ImGui.text("Total Annotations: " + annotationCount);
/*  988 */     ImGui.text("Annotations in range: " + visibleAnnotationCount);
/*      */     
/*  990 */     if (this.tool[0] == 2 && 
/*  991 */       ImGui.button("View All Text Annotations")) {
/*  992 */       EditorWindowType.TEXT_ANNOTATIONS.setOpen(true);
/*      */     }
/*      */ 
/*      */     
/*  996 */     if (this.tool[0] == 4 && annotationCount > 0) {
/*  997 */       boolean allowedToClearAll = AxiomClient.hasPermission(AxiomPermission.ANNOTATION_CLEARALL);
/*      */       
/*  999 */       if (!allowedToClearAll) ImGui.beginDisabled(); 
/* 1000 */       if (ImGui.button("Clear ALL Annotations") && allowedToClearAll) {
/* 1001 */         ImGui.openPopup("##ConfirmClear");
/*      */       }
/* 1003 */       if (!allowedToClearAll) {
/* 1004 */         ImGui.endDisabled();
/* 1005 */         ImGuiHelper.tooltip("Server has not given you permission to clear all annotations", 512);
/*      */       } 
/*      */       
/* 1008 */       if (ImGui.beginPopup("##ConfirmClear") && allowedToClearAll) {
/* 1009 */         ImGui.pushTextWrapPos(300.0F);
/* 1010 */         ImGui.textWrapped("Are you sure? If you clear all annotations in this world, it won't be possible to recover them!");
/* 1011 */         ImGui.popTextWrapPos();
/* 1012 */         if (ImGui.button("I'm sure! Delete them")) {
/* 1013 */           (new AxiomServerboundAnnotationUpdate(List.of(new AnnotationUpdateAction.ClearAllAnnotations()))).send();
/* 1014 */           Annotations.clear();
/* 1015 */           ImGui.closeCurrentPopup();
/*      */         } 
/* 1017 */         ImGui.sameLine();
/* 1018 */         if (ImGui.button("Cancel")) {
/* 1019 */           ImGui.closeCurrentPopup();
/*      */         }
/* 1021 */         ImGui.endPopup();
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private void renderImageOptions() {
/* 1027 */     ImGui.sliderInt("Width", this.imageWidth, 1, 64);
/* 1028 */     ImGuiHelper.combo("Billboard", this.billboardMode, new String[] { "Fixed", "Horizontal", "Vertical", "Center" });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1034 */     ImGui.inputText("Image URL", this.imageUrl);
/* 1035 */     ImGui.sliderFloat("Opacity", this.opacity, 0.2F, 1.0F);
/*      */   }
/*      */   
/*      */   private void renderTextOptions() {
/* 1039 */     if (ImGui.checkbox("Shadow", this.textShadow)) {
/* 1040 */       this.textShadow = !this.textShadow;
/*      */     }
/* 1042 */     ImGui.sliderInt("Scale", this.textScale, 1, 32);
/* 1043 */     ImGuiHelper.combo("Billboard", this.billboardMode, new String[] { "Fixed", "Horizontal", "Vertical", "Center" });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1049 */     ImGui.inputTextMultiline("Text", this.textContent);
/*      */     
/* 1051 */     char[] charPresets = { '✔', '✖', '☠', '☢', '❤', '⬆', '⬇', '➡', '⬅', '✏' };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1064 */     for (int i = 0; i < charPresets.length; i++) {
/* 1065 */       if (i > 0 && i % 5 != 0) {
/* 1066 */         ImGui.sameLine();
/*      */       }
/* 1068 */       if (ImGui.button(String.valueOf(charPresets[i]))) {
/* 1069 */         this.textContent.set(String.valueOf(charPresets[i]));
/*      */       }
/*      */     } 
/*      */     
/* 1073 */     ImGuiHelper.colorPicker3WithBlockDrop("Color", this.colour);
/* 1074 */     ImGui.sliderFloat("Opacity", this.opacity, 0.2F, 1.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public String name() {
/* 1079 */     return AxiomI18n.get("axiom.tool.annotation");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeSettings(class_2487 tag) {}
/*      */ 
/*      */ 
/*      */   
/*      */   public void loadSettings(class_2487 tag) {}
/*      */ 
/*      */   
/*      */   public char iconChar() {
/* 1092 */     return '';
/*      */   }
/*      */ 
/*      */   
/*      */   public String keybindId() {
/* 1097 */     return "annotation";
/*      */   }
/*      */ 
/*      */   
/*      */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 1102 */     return EnumSet.of(AxiomPermission.TOOL_ANNOTATION);
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\annotation\AnnotationTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */