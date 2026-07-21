/*     */ package com.moulberry.axiom.render.annotations;
/*     */ 
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.annotations.AnnotationHistoryElement;
/*     */ import com.moulberry.axiom.annotations.AnnotationUpdateAction;
/*     */ import com.moulberry.axiom.annotations.data.AnnotationData;
/*     */ import com.moulberry.axiom.core_rendering.AxiomBlending;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.windows.TextAnnotationListWindow;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundAnnotationUpdate;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import com.moulberry.axiom.tools.annotation.AnnotationTool;
/*     */ import com.moulberry.axiom.utils.FramebufferUtils;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1041;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4076;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4597;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector4f;
/*     */ import org.lwjgl.opengl.GL31C;
/*     */ 
/*     */ public class Annotations
/*     */ {
/*  42 */   private static final Map<UUID, Annotation> annotationsByUUID = new LinkedHashMap<>();
/*  43 */   private static final Map<UUID, Annotation> visibleAnnotationsByUUID = new LinkedHashMap<>();
/*  44 */   private static class_4076 lastSectionPos = null;
/*  45 */   private static Vector4f pendingErase = null;
/*     */   
/*  47 */   private static final List<AnnotationHistoryElement> history = new ArrayList<>();
/*  48 */   private static int historyPosition = 0;
/*     */   
/*     */   public static Collection<Map.Entry<UUID, Annotation>> allAnnotations() {
/*  51 */     return annotationsByUUID.entrySet();
/*     */   }
/*     */   
/*     */   public static Set<Map.Entry<UUID, Annotation>> visibleAnnotations() {
/*  55 */     return visibleAnnotationsByUUID.entrySet();
/*     */   }
/*     */   
/*     */   public static boolean hasVisibleOutlineAnnotation = false;
/*     */   
/*     */   public static int totalCount() {
/*  61 */     return annotationsByUUID.size();
/*     */   }
/*     */   
/*     */   public static void push(AnnotationHistoryElement annotationHistoryElement) {
/*  65 */     while (history.size() > historyPosition) {
/*  66 */       history.remove(history.size() - 1);
/*     */     }
/*     */     
/*  69 */     (new AxiomServerboundAnnotationUpdate(annotationHistoryElement.redo())).send();
/*     */ 
/*     */     
/*  72 */     if (!history.isEmpty()) { AnnotationUpdateAction annotationUpdateAction = annotationHistoryElement.singleUndo(); if (annotationUpdateAction instanceof AnnotationUpdateAction.MoveAnnotation) { AnnotationUpdateAction.MoveAnnotation undoMove = (AnnotationUpdateAction.MoveAnnotation)annotationUpdateAction;
/*  73 */         AnnotationHistoryElement last = history.get(history.size() - 1);
/*  74 */         AnnotationUpdateAction annotationUpdateAction1 = last.singleRedo(); if (annotationUpdateAction1 instanceof AnnotationUpdateAction.MoveAnnotation) { AnnotationUpdateAction.MoveAnnotation redoMove = (AnnotationUpdateAction.MoveAnnotation)annotationUpdateAction1;
/*  75 */           if (undoMove.uuid().equals(redoMove.uuid()) && undoMove.to().equals(redoMove.to())) {
/*  76 */             history.remove(history.size() - 1);
/*  77 */             history.add(new AnnotationHistoryElement(last
/*  78 */                   .undo(), annotationHistoryElement
/*  79 */                   .redo()));
/*     */             
/*  81 */             historyPosition = history.size();
/*     */             return;
/*     */           }  }
/*     */          }
/*     */        }
/*     */     
/*  87 */     history.add(annotationHistoryElement);
/*  88 */     historyPosition = history.size();
/*     */   }
/*     */   
/*     */   public static UUID pushCreateAnnotation(AnnotationData annotation) {
/*  92 */     UUID uuid = UUID.randomUUID();
/*  93 */     push(new AnnotationHistoryElement(
/*  94 */           List.of(new AnnotationUpdateAction.DeleteAnnotation(uuid)), 
/*  95 */           List.of(new AnnotationUpdateAction.CreateAnnotation(uuid, annotation))));
/*     */     
/*  97 */     return uuid;
/*     */   }
/*     */   
/*     */   public static void pushUpdateAnnotation(UUID uuid, AnnotationData oldData, AnnotationData newData) {
/* 101 */     push(new AnnotationHistoryElement(
/* 102 */           List.of(new AnnotationUpdateAction.CreateAnnotation(uuid, oldData)), 
/* 103 */           List.of(new AnnotationUpdateAction.CreateAnnotation(uuid, newData))));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void undo() {
/* 108 */     if (historyPosition == 0) {
/*     */       return;
/*     */     }
/*     */     
/* 112 */     historyPosition--;
/* 113 */     AnnotationHistoryElement element = history.get(historyPosition);
/* 114 */     (new AxiomServerboundAnnotationUpdate(element.undo())).send();
/*     */   }
/*     */   
/*     */   public static void redo() {
/* 118 */     if (historyPosition == history.size()) {
/*     */       return;
/*     */     }
/*     */     
/* 122 */     AnnotationHistoryElement element = history.get(historyPosition);
/* 123 */     (new AxiomServerboundAnnotationUpdate(element.redo())).send();
/* 124 */     historyPosition++;
/*     */   }
/*     */   
/*     */   public static void add(UUID uuid, AnnotationData annotationData) {
/* 128 */     Annotation annotation = Annotation.fromData(annotationData);
/* 129 */     if (annotation == null) {
/*     */       return;
/*     */     }
/*     */     
/* 133 */     if (ToolManager.isToolActive()) { Tool tool = ToolManager.getCurrentTool(); if (tool instanceof AnnotationTool) { AnnotationTool annotationTool = (AnnotationTool)tool;
/* 134 */         if (uuid.equals(annotationTool.justPlacedAnnotation)) {
/* 135 */           annotationTool.selectedGizmo = annotation.getGizmo();
/* 136 */           annotationTool.selectedAnnotation = uuid;
/* 137 */           annotationTool.lastSelectedAnnotation = null;
/* 138 */           annotationTool.justPlacedAnnotation = null;
/*     */         }  }
/*     */        }
/*     */     
/* 142 */     Annotation oldAnnotation = annotationsByUUID.put(uuid, annotation);
/* 143 */     if (oldAnnotation != null) {
/* 144 */       oldAnnotation.close();
/*     */     }
/* 146 */     if (annotation instanceof TextAnnotation) {
/* 147 */       TextAnnotationListWindow.invalidateTextAnnotations();
/*     */     }
/* 149 */     lastSectionPos = null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static AnnotationData getData(UUID uuid) {
/* 154 */     Annotation annotation = annotationsByUUID.get(uuid);
/* 155 */     if (annotation != null) {
/* 156 */       return annotation.getData();
/*     */     }
/* 158 */     return null;
/*     */   }
/*     */   
/*     */   public static void remove(UUID uuid) {
/* 162 */     Annotation removed = annotationsByUUID.remove(uuid);
/* 163 */     if (removed != null) {
/* 164 */       removed.close();
/*     */       
/* 166 */       if (removed instanceof TextAnnotation) {
/* 167 */         TextAnnotationListWindow.invalidateTextAnnotations();
/*     */       }
/*     */     } 
/*     */     
/* 171 */     removed = visibleAnnotationsByUUID.remove(uuid);
/* 172 */     if (removed != null) {
/* 173 */       removed.close();
/*     */     }
/*     */   }
/*     */   
/*     */   public static void move(UUID uuid, Vector3f location) {
/* 178 */     Annotation annotation = annotationsByUUID.get(uuid);
/* 179 */     if (annotation != null) {
/* 180 */       annotation.getData().setPosition(location);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void rotate(UUID uuid, Quaternionf rotation) {
/* 185 */     Annotation annotation = annotationsByUUID.get(uuid);
/* 186 */     if (annotation != null) {
/* 187 */       annotation.getData().setRotation(rotation);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void clear() {
/* 192 */     for (Annotation value : annotationsByUUID.values()) {
/* 193 */       value.close();
/*     */     }
/* 195 */     for (Annotation value : visibleAnnotationsByUUID.values()) {
/* 196 */       value.close();
/*     */     }
/*     */     
/* 199 */     annotationsByUUID.clear();
/* 200 */     visibleAnnotationsByUUID.clear();
/* 201 */     history.clear();
/* 202 */     historyPosition = 0;
/*     */   }
/*     */   
/*     */   public static void erase(class_241 pos1, class_241 pos2) {
/* 206 */     pendingErase = new Vector4f(pos1.field_1343, pos1.field_1342, pos2.field_1343, pos2.field_1342);
/*     */   }
/*     */   
/*     */   public static boolean showAnnotations() {
/* 210 */     return (Axiom.configuration.visuals.showAnnotations || (ToolManager.isToolActive() && ToolManager.getCurrentTool() instanceof AnnotationTool));
/*     */   }
/*     */   
/* 213 */   private static class_276 renderTarget = null;
/*     */   
/*     */   public static void renderPre(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 216 */     if (!showAnnotations() || annotationsByUUID.isEmpty()) {
/* 217 */       pendingErase = null;
/*     */       
/*     */       return;
/*     */     } 
/* 221 */     RenderSystem.assertOnRenderThread();
/*     */     
/* 223 */     class_4076 sectionPos = class_4076.method_18682(camera.method_19328());
/* 224 */     if (!Objects.equals(lastSectionPos, sectionPos)) {
/* 225 */       lastSectionPos = sectionPos;
/* 226 */       calculateVisibleAnnotations();
/*     */     } 
/*     */     
/* 229 */     if (visibleAnnotationsByUUID.isEmpty()) {
/* 230 */       pendingErase = null;
/*     */       
/*     */       return;
/*     */     } 
/* 234 */     class_4597.class_4598 bufferSource = class_310.method_1551().method_22940().method_23000();
/* 235 */     bufferSource.method_22993();
/*     */     
/* 237 */     for (Map.Entry<UUID, Annotation> entry : visibleAnnotationsByUUID.entrySet()) {
/* 238 */       if (!((Annotation)entry.getValue()).renderPost()) {
/* 239 */         ((Annotation)entry.getValue()).render(entry.getKey(), camera, tickDelta, time, matrices, projection, 
/* 240 */             class_310.method_1551().method_1522());
/*     */       }
/*     */     } 
/* 243 */     bufferSource.method_22993();
/*     */     
/* 245 */     if (pendingErase != null) {
/* 246 */       eraseVisibleAnnotations(camera, tickDelta, time, matrices, projection);
/* 247 */       pendingErase = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void renderPost(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 252 */     if (!showAnnotations() || visibleAnnotationsByUUID.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/* 256 */     RenderSystem.assertOnRenderThread();
/*     */     
/* 258 */     class_4597.class_4598 bufferSource = class_310.method_1551().method_22940().method_23000();
/* 259 */     bufferSource.method_22993();
/*     */     
/* 261 */     boolean renderedAnything = false;
/*     */     
/* 263 */     int mainWidth = (class_310.method_1551().method_1522()).field_1482;
/* 264 */     int mainHeight = (class_310.method_1551().method_1522()).field_1481;
/*     */     
/* 266 */     for (Map.Entry<UUID, Annotation> entry : visibleAnnotationsByUUID.entrySet()) {
/* 267 */       if (((Annotation)entry.getValue()).renderPost()) {
/* 268 */         if (!renderedAnything) {
/* 269 */           renderedAnything = true;
/*     */           
/* 271 */           renderTarget = FramebufferUtils.resizeOrCreateFramebuffer(renderTarget, mainWidth, mainHeight);
/* 272 */           FramebufferUtils.clear(renderTarget, 0);
/* 273 */           FramebufferUtils.copyDepth(class_310.method_1551().method_1522(), renderTarget);
/*     */         } 
/*     */         
/* 276 */         ((Annotation)entry.getValue()).render(entry.getKey(), camera, tickDelta, time, matrices, projection, renderTarget);
/*     */       } 
/*     */     } 
/* 279 */     bufferSource.method_22993();
/*     */     
/* 281 */     if (renderedAnything) {
/*     */       
/* 283 */       class_310.method_1551().method_1522().method_1235(true);
/*     */       
/* 285 */       FramebufferUtils.blitToMainBlend(renderTarget, mainWidth, mainHeight, AxiomBlending.ONE_ONE_MINUS_SRC_ALPHA);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void calculateVisibleAnnotations() {
/* 291 */     for (Annotation value : visibleAnnotationsByUUID.values()) {
/* 292 */       value.sectionChanged();
/*     */     }
/* 294 */     visibleAnnotationsByUUID.clear();
/* 295 */     hasVisibleOutlineAnnotation = false;
/*     */     
/* 297 */     int renderDistance = (class_310.method_1551()).field_1690.method_38521();
/*     */     
/* 299 */     for (Map.Entry<UUID, Annotation> entry : annotationsByUUID.entrySet()) {
/* 300 */       class_4076 minSectionPos = ((Annotation)entry.getValue()).getMinSectionY();
/* 301 */       class_4076 maxSectionPos = ((Annotation)entry.getValue()).getMaxSection();
/*     */       
/* 303 */       int deltaSectionX = Math.abs(Math.max(minSectionPos.method_18674(), Math.min(maxSectionPos.method_18674(), lastSectionPos.method_18674())) - lastSectionPos.method_18674());
/* 304 */       int deltaSectionY = Math.abs(Math.max(minSectionPos.method_18683(), Math.min(maxSectionPos.method_18683(), lastSectionPos.method_18683())) - lastSectionPos.method_18683());
/* 305 */       int deltaSectionZ = Math.abs(Math.max(minSectionPos.method_18687(), Math.min(maxSectionPos.method_18687(), lastSectionPos.method_18687())) - lastSectionPos.method_18687());
/*     */       
/* 307 */       if (deltaSectionX * deltaSectionX + deltaSectionZ * deltaSectionZ > renderDistance * renderDistance || deltaSectionY > renderDistance) {
/*     */         continue;
/*     */       }
/*     */       
/* 311 */       visibleAnnotationsByUUID.put(entry.getKey(), entry.getValue());
/* 312 */       if (entry.getValue() instanceof OutlineAnnotation) {
/* 313 */         hasVisibleOutlineAnnotation = true;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void eraseVisibleAnnotations(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 319 */     class_1041 window = class_310.method_1551().method_22683();
/*     */     
/* 321 */     float minX = (Math.min(pendingErase.x, pendingErase.z) - EditorUI.frameX) / EditorUI.frameWidth;
/* 322 */     float maxX = (Math.max(pendingErase.x, pendingErase.z) - EditorUI.frameX) / EditorUI.frameWidth;
/* 323 */     float minY = (Math.min(pendingErase.y, pendingErase.w) - EditorUI.frameY) / EditorUI.frameHeight;
/* 324 */     float maxY = (Math.max(pendingErase.y, pendingErase.w) - EditorUI.frameY) / EditorUI.frameHeight;
/* 325 */     minX = Math.max(0.0F, Math.min(1.0F, minX));
/* 326 */     maxX = Math.max(0.0F, Math.min(1.0F, maxX));
/* 327 */     minY = Math.max(0.0F, Math.min(1.0F, minY));
/* 328 */     maxY = Math.max(0.0F, Math.min(1.0F, maxY));
/*     */     
/* 330 */     float left = window.method_4489() * minX;
/* 331 */     float bottom = window.method_4506() - window.method_4506() * maxY;
/* 332 */     float width = window.method_4489() * (maxX - minX);
/* 333 */     float height = window.method_4506() * (maxY - minY);
/*     */     
/* 335 */     AxiomRenderer.enableScissor((int)left, (int)bottom, (int)width, (int)height);
/*     */     
/* 337 */     List<AnnotationUpdateAction> undo = new ArrayList<>();
/* 338 */     List<AnnotationUpdateAction> redo = new ArrayList<>();
/*     */     
/* 340 */     class_4597.class_4598 bufferSource = class_310.method_1551().method_22940().method_23000();
/* 341 */     bufferSource.method_22993();
/*     */     
/* 343 */     for (Map.Entry<UUID, Annotation> entry : visibleAnnotationsByUUID.entrySet()) {
/* 344 */       Annotation annotation = entry.getValue();
/*     */       
/* 346 */       int query = GL31C.glGenQueries();
/* 347 */       GL31C.glBeginQuery(35092, query);
/*     */       
/* 349 */       annotation.render(entry.getKey(), camera, tickDelta, time, matrices, projection, class_310.method_1551().method_1522());
/* 350 */       bufferSource.method_22993();
/*     */       
/* 352 */       GL31C.glEndQuery(35092);
/* 353 */       if (GL31C.glGetQueryObjecti(query, 34918) > 0) {
/* 354 */         undo.add(new AnnotationUpdateAction.CreateAnnotation(entry.getKey(), annotation.getData()));
/* 355 */         redo.add(new AnnotationUpdateAction.DeleteAnnotation(entry.getKey()));
/*     */       } 
/*     */       
/* 358 */       GL31C.glDeleteQueries(query);
/*     */     } 
/*     */     
/* 361 */     push(new AnnotationHistoryElement(undo, redo));
/*     */     
/* 363 */     AxiomRenderer.disableScissor();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\annotations\Annotations.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */