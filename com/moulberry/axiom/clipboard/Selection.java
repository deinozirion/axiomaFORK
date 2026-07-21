/*     */ package com.moulberry.axiom.clipboard;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.packets.SupportedProtocol;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.ClientRestrictions;
/*     */ import com.moulberry.axiom.utils.EntityDataUtils;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.UUID;
/*     */ import java.util.function.UnaryOperator;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class Selection
/*     */ {
/*  34 */   private static SelectionBuffer buffer = SelectionBuffer.EMPTY;
/*     */   
/*     */   private static boolean renderSelection = true;
/*     */   
/*     */   public static boolean copyWithAir = false;
/*     */   
/*     */   public static boolean copyWithEntities = false;
/*     */   public static boolean makeNextCopyIncludeAir = false;
/*     */   
/*     */   public static void render(class_4184 camera, long time, class_4587 matrices, Matrix4f projection, int effects) {
/*  44 */     if (!renderSelection)
/*  45 */       return;  buffer.render(camera, time, matrices, projection, effects);
/*     */   }
/*     */   
/*     */   public static SelectionBuffer getSelectionBuffer() {
/*  49 */     return buffer;
/*     */   }
/*     */   
/*     */   public static boolean shouldRenderSelection() {
/*  53 */     return renderSelection;
/*     */   }
/*     */   
/*     */   public static void setShouldRenderSelection(boolean renderSelection) {
/*  57 */     Selection.renderSelection = renderSelection;
/*     */   }
/*     */   
/*     */   public static int selectedBlockCount() {
/*  61 */     return buffer.size();
/*     */   }
/*     */   
/*     */   public static boolean contains(int x, int y, int z) {
/*  65 */     if (!EditorUI.isActive()) return true; 
/*  66 */     return buffer.contains(x, y, z);
/*     */   }
/*     */   
/*     */   public static void setBuffer(SelectionBuffer selectionBuffer) {
/*  70 */     selectionBuffer = selectionBuffer.optimize();
/*     */ 
/*     */     
/*  73 */     selectionBuffer = ClientRestrictions.constrainSelection(selectionBuffer);
/*     */     
/*  75 */     if (buffer == selectionBuffer)
/*  76 */       return;  buffer.close();
/*  77 */     buffer = selectionBuffer;
/*     */   }
/*     */   
/*     */   public static void set(ChunkedBooleanRegion booleanRegion) {
/*  81 */     if (booleanRegion.count() <= 0) {
/*  82 */       clearSelection();
/*     */       
/*     */       return;
/*     */     } 
/*  86 */     class_2338 oldCenter = buffer.center();
/*  87 */     int oldCount = buffer.size();
/*  88 */     SelectionHistoryElement oldElement = buffer.createHistoryElement();
/*     */     
/*  90 */     setBuffer(new SelectionBuffer.Set(booleanRegion));
/*  91 */     buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement);
/*     */   }
/*     */   
/*     */   public static void modify(UnaryOperator<ChunkedBooleanRegion> consumer) {
/*  95 */     setBuffer(buffer.modify(consumer, true));
/*     */   }
/*     */   
/*     */   public static void modifyWithHistory(UnaryOperator<ChunkedBooleanRegion> consumer, boolean history) {
/*  99 */     setBuffer(buffer.modify(consumer, history));
/*     */   }
/*     */   
/*     */   public static void move(int x, int y, int z, boolean history) {
/* 103 */     setBuffer(buffer.move(x, y, z, history));
/*     */   }
/*     */   
/*     */   public static void addAABB(class_2338 min, class_2338 max) {
/* 107 */     setBuffer(buffer.addAABB(min, max, true));
/*     */   }
/*     */   
/*     */   public static void subtractAABB(class_2338 min, class_2338 max) {
/* 111 */     setBuffer(buffer.subtractAABB(min, max, true));
/*     */   }
/*     */   
/*     */   public static void intersectAABB(class_2338 min, class_2338 max) {
/* 115 */     setBuffer(buffer.intersectAABB(min, max, true));
/*     */   }
/*     */   
/*     */   public static void addAABBWithHistory(class_2338 min, class_2338 max, boolean history) {
/* 119 */     setBuffer(buffer.addAABB(min, max, history));
/*     */   }
/*     */   
/*     */   public static void addSet(PositionSet positionSet) {
/* 123 */     if (positionSet.isEmpty()) {
/*     */       return;
/*     */     }
/* 126 */     setBuffer(buffer.addSet(positionSet, true));
/*     */   }
/*     */   
/*     */   public static void subtractSet(PositionSet positionSet) {
/* 130 */     if (positionSet.isEmpty()) {
/*     */       return;
/*     */     }
/* 133 */     setBuffer(buffer.subtractSet(positionSet, true));
/*     */   }
/*     */   
/*     */   public static void intersectSet(PositionSet positionSet) {
/* 137 */     setBuffer(buffer.intersectSet(positionSet, true));
/*     */   }
/*     */   
/*     */   public static void clearSelection() {
/* 141 */     Dispatcher.clearActiveSelectionHistory();
/* 142 */     setBuffer(SelectionBuffer.EMPTY);
/*     */   }
/*     */   
/*     */   public static void clearSelectionNoHistory() {
/* 146 */     setBuffer(SelectionBuffer.EMPTY);
/*     */   }
/*     */   
/*     */   public static UserAction.ActionResult callAction(UserAction action, Object object) {
/* 150 */     if (!EditorUI.isActive()) return UserAction.ActionResult.NOT_HANDLED;
/*     */     
/* 152 */     switch (action) {
/*     */       case COPY:
/* 154 */         callCopy((makeNextCopyIncludeAir || copyWithAir), copyWithEntities);
/* 155 */         makeNextCopyIncludeAir = false;
/* 156 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case DELETE:
/* 159 */         callDelete();
/* 160 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case CUT:
/* 163 */         callCut(copyWithAir, copyWithEntities);
/* 164 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case DUPLICATE:
/* 167 */         callDuplicate(copyWithAir, copyWithEntities);
/* 168 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ENTER:
/* 171 */         clearSelection();
/* 172 */         return UserAction.ActionResult.USED_STOP;
/*     */     } 
/*     */     
/* 175 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void callDelete() {
/* 181 */     buffer.callDelete();
/* 182 */     clearSelection();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void performCopyLikeAction(boolean copyAir, boolean copyEntities, boolean cut, boolean putInClipboard, boolean startPlacement) {
/* 190 */     copyEntities &= ClientEvents.serverSupportsProtocol(SupportedProtocol.REQUEST_ENTITY);
/*     */     
/* 192 */     class_2338 center = buffer.center();
/* 193 */     if (center != null) {
/* 194 */       if (Placement.INSTANCE.isPlacing()) Placement.INSTANCE.stopPlacement();
/*     */       
/* 196 */       float preferredYaw = 135.0F;
/* 197 */       class_1297 cameraEntity = (class_310.method_1551()).field_1719;
/* 198 */       if (cameraEntity != null) {
/* 199 */         double dx = cameraEntity.method_23317() - center.method_10263();
/* 200 */         double dz = cameraEntity.method_23321() - center.method_10260();
/* 201 */         preferredYaw = (float)-Math.toDegrees(Math.atan2(dx, dz));
/*     */       } 
/* 203 */       float preferredYawFinal = preferredYaw;
/*     */       
/* 205 */       List<UUID> requestedEntities = new ArrayList<>();
/*     */       
/* 207 */       if (copyEntities) {
/* 208 */         class_638 level = (class_310.method_1551()).field_1687;
/* 209 */         if (level != null) {
/* 210 */           for (class_1297 entity : level.method_18112()) {
/* 211 */             if (entity == null || entity.method_31481() || !entity.method_5864().method_5893() || 
/* 212 */               !buffer.contains(entity.method_31477(), entity.method_31478(), entity.method_31479())) {
/*     */               continue;
/*     */             }
/*     */             
/* 216 */             requestedEntities.add(entity.method_5667());
/*     */           } 
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 222 */       buffer.callCopy(cut, copyAir).thenAccept(copyResult -> {
/*     */             if (copyResult != null && !copyResult.chunkedBlockRegion().isEmpty()) {
/*     */               if (requestedEntities.isEmpty()) {
/*     */                 finalizeCopyLikeAction(copyResult, List.of(), copyAir, putInClipboard, startPlacement, preferredYawFinal, center);
/*     */               } else {
/*     */                 Dispatcher.requestEntityData(requestedEntities, ());
/*     */               } 
/*     */             }
/*     */           });
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 239 */     clearSelection();
/*     */   }
/*     */   
/*     */   private static void finalizeCopyLikeAction(SelectionBuffer.CopyResult copyResult, List<class_2487> entities, boolean includesAir, boolean putInClipboard, boolean startPlacement, float preferredYaw, class_2338 center) {
/* 243 */     if (putInClipboard) {
/* 244 */       Clipboard.INSTANCE.setClipboard(copyResult.chunkedBlockRegion(), copyResult.blockEntities(), entities, "", preferredYaw, includesAir);
/*     */     }
/* 246 */     if (startPlacement) {
/* 247 */       ChunkedBlockRegion blockBuffer = copyResult.chunkedBlockRegion();
/* 248 */       class_2338 newCenter = center.method_10069((blockBuffer
/* 249 */           .max().method_10263() + blockBuffer.min().method_10263()) / 2, (blockBuffer
/* 250 */           .max().method_10264() + blockBuffer.min().method_10264()) / 2, (blockBuffer
/* 251 */           .max().method_10260() + blockBuffer.min().method_10260()) / 2);
/*     */       
/* 253 */       String formattedCount = NumberFormat.getInstance().format(blockBuffer.count());
/* 254 */       String description = AxiomI18n.get("axiom.history_description.placed", new Object[] { formattedCount });
/* 255 */       Placement.INSTANCE.startPlacement(newCenter, blockBuffer, copyResult.blockEntities(), entities, includesAir, description);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void callCut(boolean copyAir, boolean copyEntities) {
/* 260 */     performCopyLikeAction(copyAir, copyEntities, true, Axiom.configuration.internal.cutAlsoCopiesToClipboard, true);
/*     */   }
/*     */   
/*     */   public static void callCopy(boolean copyAir, boolean copyEntities) {
/* 264 */     performCopyLikeAction(copyAir, copyEntities, false, true, false);
/*     */   }
/*     */   
/*     */   private static void callDuplicate(boolean copyAir, boolean copyEntities) {
/* 268 */     performCopyLikeAction(copyAir, copyEntities, false, false, true);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\clipboard\Selection.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */