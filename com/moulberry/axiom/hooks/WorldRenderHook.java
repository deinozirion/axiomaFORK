/*     */ package com.moulberry.axiom.hooks;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.capabilities.AngelPlacement;
/*     */ import com.moulberry.axiom.capabilities.ArcballCamera;
/*     */ import com.moulberry.axiom.capabilities.BuildSymmetry;
/*     */ import com.moulberry.axiom.capabilities.ReplaceMode;
/*     */ import com.moulberry.axiom.clipboard.ModifySelection;
/*     */ import com.moulberry.axiom.clipboard.Placement;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.displayentity.DisplayEntityManipulator;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.windows.operations.AutoshadeWindow;
/*     */ import com.moulberry.axiom.marker.MarkerEntityManipulator;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.render.BiomeOverlayRenderer;
/*     */ import com.moulberry.axiom.render.CollisionMeshOverlayRenderer;
/*     */ import com.moulberry.axiom.render.ShaderManager;
/*     */ import com.moulberry.axiom.render.annotations.Annotations;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import com.moulberry.axiom.tools.lasso_select.LassoSelect;
/*     */ import com.moulberry.axiom.tools.lasso_select.PendingLassoSelect;
/*     */ import com.moulberry.axiom.tools.ruler.RulerTool;
/*     */ import com.moulberry.axiom.utils.FramebufferUtils;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3959;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4599;
/*     */ import net.minecraft.class_746;
/*     */ import net.minecraft.class_846;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Matrix4fc;
/*     */ import org.joml.Vector4f;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ 
/*     */ public class WorldRenderHook {
/*  53 */   public static float distance = 0.0F;
/*     */   public static boolean hasDistance = false;
/*     */   
/*     */   private static boolean renderHookOnPost() {
/*  57 */     return (class_310.method_29611() || (ToolManager.isToolActive() && ToolManager.getCurrentTool() instanceof com.moulberry.axiom.tools.fluidball.FluidBall));
/*     */   }
/*     */   
/*     */   public static void renderPre(class_4587 poseStack, float tickDelta, long limitTime, class_4184 camera, Matrix4f projection) {
/*  61 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */ 
/*     */     
/*  64 */     AxiomRenderer.forgetRememberedVertexBuffers();
/*     */ 
/*     */     
/*  67 */     Matrix4f pose = poseStack.method_23760().method_23761();
/*     */     
/*  69 */     class_4599 renderBuffers = class_310.method_1551().method_22940();
/*     */     
/*  71 */     class_746 player = (class_310.method_1551()).field_1724;
/*  72 */     if (player != null) {
/*  73 */       class_243 vec3 = camera.method_19326();
/*  74 */       double camX = vec3.method_10216();
/*  75 */       double camY = vec3.method_10214();
/*  76 */       double camZ = vec3.method_10215();
/*     */       
/*  78 */       for (class_1268 hand : class_1268.values()) {
/*  79 */         class_1799 heldItem = (class_310.method_1551()).field_1724.method_5998(hand);
/*  80 */         if (heldItem.method_7909() instanceof net.minecraft.class_1747) {
/*  81 */           AngelPlacement.render(poseStack, renderBuffers.method_23000(), camX, camY, camZ, tickDelta, hand, heldItem);
/*  82 */           renderBuffers.method_23000().method_37104();
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*  88 */     if (!renderHookOnPost()) {
/*  89 */       renderHook(poseStack, tickDelta, limitTime, camera, projection);
/*     */     }
/*     */     
/*  92 */     renderBuffers.method_23000().method_22993();
/*     */     
/*  94 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */   
/*     */   public static void renderPost(class_4587 poseStack, float tickDelta, long limitTime, class_4184 camera, Matrix4f projection) {
/*  98 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     
/* 100 */     if (renderHookOnPost()) {
/* 101 */       renderHook(poseStack, tickDelta, limitTime, camera, projection);
/*     */     }
/*     */     
/* 104 */     class_310.method_1551().method_22940().method_23000().method_22993();
/* 105 */     BiomeOverlayRenderer.INSTANCE.render(poseStack, projection, camera);
/* 106 */     CollisionMeshOverlayRenderer.INSTANCE.render(poseStack, projection, camera);
/* 107 */     Annotations.renderPost(camera, tickDelta, limitTime, poseStack, projection);
/*     */     
/* 109 */     ShaderManager.blitSelectionOutlineTarget();
/*     */     
/* 111 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */   
/*     */   private static void renderHook(class_4587 poseStack, float tickDelta, long limitTime, class_4184 camera, Matrix4f projection) {
/* 115 */     long oldImGuiContext = EditorUI.pushImGuiContext();
/*     */     try {
/* 117 */       class_310.method_1551().method_22940().method_23000().method_22993();
/*     */       
/* 119 */       MaskContext.frame++;
/*     */       
/* 121 */       Annotations.renderPre(camera, tickDelta, limitTime, poseStack, projection);
/* 122 */       if (Annotations.showAnnotations() && Annotations.hasVisibleOutlineAnnotation) {
/* 123 */         ShaderManager.preCopySelectionOutlineTarget();
/*     */       }
/*     */       
/* 126 */       ReplaceMode.renderTick();
/*     */       
/* 128 */       EditorUI.lastProjectionMatrix = projection;
/* 129 */       EditorUI.lastViewQuaternion = camera.method_23767();
/*     */       
/* 131 */       if (Placement.INSTANCE.isPlacing()) {
/* 132 */         Placement.INSTANCE.render(camera, tickDelta, limitTime, poseStack, projection);
/*     */       }
/*     */       
/* 135 */       if (EditorUI.isActive()) {
/* 136 */         if (ModifySelection.isModifyingSelection()) {
/* 137 */           ModifySelection.render(camera, tickDelta, limitTime, poseStack, projection);
/* 138 */         } else if (ToolManager.isToolActive()) {
/* 139 */           Tool currentTool = ToolManager.getCurrentTool();
/* 140 */           currentTool.render(camera, tickDelta, limitTime, poseStack, projection);
/*     */         } else {
/* 142 */           Selection.render(camera, limitTime, poseStack, projection, 7);
/*     */         } 
/*     */         
/* 145 */         AutoshadeWindow.renderWorld(camera, limitTime, poseStack, projection);
/*     */       } else {
/* 147 */         if (BuilderToolManager.isToolSlotActive()) {
/* 148 */           BuilderToolManager.renderWorld(camera, limitTime, poseStack, projection);
/*     */         }
/* 150 */         BuildSymmetry.renderWorld(camera, limitTime, poseStack, projection);
/* 151 */         DisplayEntityManipulator.render(camera, limitTime, poseStack, projection);
/*     */       } 
/*     */       
/* 154 */       MarkerEntityManipulator.render(camera, limitTime, poseStack, projection);
/*     */       
/* 156 */       handleDepthFeatures(projection, tickDelta);
/*     */       
/* 158 */       if (Axiom.configuration.visuals.showRuler || (ToolManager.isToolActive() && ToolManager.getCurrentTool() instanceof RulerTool)) {
/* 159 */         RulerTool.renderPoints(camera, tickDelta, limitTime, poseStack, projection);
/*     */       }
/*     */       
/* 162 */       Dispatcher.renderTracers(poseStack, camera, tickDelta);
/*     */     } finally {
/* 164 */       EditorUI.popImGuiContext(oldImGuiContext);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void handleDepthFeatures(Matrix4f projection, float tickDelta) {
/* 170 */     if (!LassoSelect.pendingDepthBuffer.isEmpty()) {
/* 171 */       float[] pixels = null;
/*     */       
/* 173 */       class_276 renderTarget = class_310.method_1551().method_1522();
/*     */       
/* 175 */       for (PendingLassoSelect pending : LassoSelect.pendingDepthBuffer) {
/* 176 */         if (pending.width() != renderTarget.field_1482 || pending.height() != renderTarget.field_1481) {
/*     */           continue;
/*     */         }
/*     */         
/* 180 */         if (pixels == null) {
/* 181 */           FramebufferUtils.bindDepth(renderTarget);
/* 182 */           pixels = new float[renderTarget.field_1482 * renderTarget.field_1481];
/* 183 */           GL11.glReadPixels(0, 0, renderTarget.field_1482, renderTarget.field_1481, 6402, 5126, pixels);
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 188 */           renderTarget.method_1235(true);
/*     */         } 
/*     */ 
/*     */         
/* 192 */         pending.handle(pixels, new Matrix4f((Matrix4fc)projection));
/*     */       } 
/* 194 */       LassoSelect.pendingDepthBuffer.clear();
/*     */     } 
/*     */     
/* 197 */     if (EditorUI.pendingDepthActions.isEmpty()) {
/* 198 */       hasDistance = false;
/*     */     } else {
/* 200 */       class_276 renderTarget = class_310.method_1551().method_1522();
/* 201 */       class_241 fraction = EditorUI.getMouseViewportFraction();
/* 202 */       updateDepthDistance(renderTarget, projection, fraction);
/*     */     } 
/*     */     
/* 205 */     if (ClientEvents.waitingForOrbitCameraDepth) {
/* 206 */       ClientEvents.waitingForOrbitCameraDepth = false;
/*     */       
/* 208 */       class_276 renderTarget = class_310.method_1551().method_1522();
/* 209 */       updateDepthDistance(renderTarget, projection, new class_241(0.5F, 0.5F));
/*     */       
/* 211 */       class_746 player = (class_310.method_1551()).field_1724;
/* 212 */       if (hasDistance && player != null) {
/* 213 */         class_243 look = player.method_5720();
/* 214 */         class_243 point = player.method_5836(tickDelta).method_1019(look.method_1021(WorldRenderHook.distance));
/*     */         
/* 216 */         int minBuildHeight = player.method_37908().method_31607();
/* 217 */         if (point.field_1351 < minBuildHeight) {
/* 218 */           double yDelta = minBuildHeight - point.field_1351;
/*     */           
/* 220 */           if (Math.abs(look.field_1351) > 1.0E-4D) {
/* 221 */             double scale = yDelta / look.field_1351;
/* 222 */             point = point.method_1019(look.method_1021(scale));
/*     */           } 
/*     */         } 
/*     */         
/* 226 */         class_243 raycastStart = point.method_1019(look.method_1021(-1.0D));
/* 227 */         class_243 raycastEnd = point.method_1019(look.method_1021(1.0D));
/* 228 */         class_3965 result = player.method_37908().method_17742(new class_3959(raycastStart, raycastEnd, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)player));
/*     */         
/* 230 */         if (!result.method_17781() && result.method_17783() == class_239.class_240.field_1332) {
/* 231 */           point = result.method_17784();
/*     */         }
/*     */         
/* 234 */         float distance = (float)point.method_1022(player.method_33571());
/* 235 */         ArcballCamera.lock(point, distance);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void updateDepthDistance(class_276 renderTarget, Matrix4f projection, class_241 fraction) {
/* 242 */     if (fraction != null && fraction.field_1343 >= 0.0F && fraction.field_1343 <= 1.0F && fraction.field_1342 >= 0.0F && fraction.field_1342 <= 1.0F) {
/* 243 */       float fractionX = fraction.field_1343;
/* 244 */       float fractionY = 1.0F - fraction.field_1342;
/*     */       
/* 246 */       float[] pixel = new float[1];
/*     */       
/* 248 */       int x = Math.round((renderTarget.field_1482 - 1) * fractionX);
/* 249 */       int y = Math.round((renderTarget.field_1481 - 1) * fractionY);
/*     */       
/* 251 */       FramebufferUtils.bindDepth(renderTarget);
/* 252 */       GL11.glReadPixels(x, y, 1, 1, 6402, 5126, pixel);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 257 */       renderTarget.method_1235(true);
/*     */ 
/*     */       
/* 260 */       Matrix4f matrix = new Matrix4f((Matrix4fc)projection);
/* 261 */       matrix.invert();
/*     */       
/* 263 */       Vector4f forwards = new Vector4f(fraction.field_1343 * 2.0F - 1.0F, fraction.field_1342 * 2.0F - 1.0F, pixel[0] * 2.0F - 1.0F, 1.0F);
/* 264 */       forwards.mul((Matrix4fc)matrix);
/*     */       
/* 266 */       float a = forwards.x / forwards.w;
/* 267 */       float b = forwards.y / forwards.w;
/* 268 */       float c = forwards.z / forwards.w;
/*     */       
/* 270 */       distance = (float)Math.sqrt((a * a + b * b + c * c));
/* 271 */       hasDistance = true;
/*     */       
/* 273 */       float depthFar = (class_310.method_1551()).field_1773.method_32796();
/* 274 */       if (distance > depthFar / 2.0F) {
/* 275 */         distance = Math.min(distance, (class_310.method_1551()).field_1773.method_3193());
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 280 */     class_1297 cameraEntity = class_310.method_1551().method_1560();
/* 281 */     if (cameraEntity != null) {
/* 282 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 283 */       if (result != null) {
/* 284 */         double raycastDistance = result.getLocation().method_1022(cameraEntity.method_33571());
/* 285 */         if (hasDistance) {
/* 286 */           distance = Math.min((float)raycastDistance, distance);
/*     */         } else {
/* 288 */           hasDistance = true;
/* 289 */           distance = (float)raycastDistance;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/* 296 */   public static final class_846.class_849 VERY_VISIBLE_CHUNK = new class_846.class_849()
/*     */     {
/*     */       public boolean method_3650(class_2350 direction, class_2350 direction2) {
/* 299 */         return true;
/*     */       }
/*     */     };
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\hooks\WorldRenderHook.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */