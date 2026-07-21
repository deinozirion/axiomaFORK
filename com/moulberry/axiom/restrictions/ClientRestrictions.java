/*     */ package com.moulberry.axiom.restrictions;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.clipboard.Clipboard;
/*     */ import com.moulberry.axiom.clipboard.Placement;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.displayentity.DisplayEntityManipulator;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import com.moulberry.axiom.tools.stamp.StampTool;
/*     */ import com.moulberry.axiom.utils.Box;
/*     */ import com.moulberry.axiom.utils.ChatUtils;
/*     */ import java.util.EnumSet;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ClientRestrictions
/*     */ {
/*  23 */   public static Restrictions restrictions = new Restrictions();
/*  24 */   public static AxiomPermissionSet permissions = AxiomPermissionSet.DEFAULT;
/*     */   
/*     */   private static boolean warnedAboutNonDefaultPermissions = false;
/*     */   private static boolean warnedAboutNoChunkRequestPermissions = false;
/*     */   private static boolean warnedAboutNoMovementBypassPermissions = false;
/*  29 */   private static final EnumSet<AxiomPermission> IGNORE_FOR_WARNING = EnumSet.of(AxiomPermission.ALLOW_COPYING_OTHER_PLOTS, AxiomPermission.CAN_IMPORT_BLOCKS, AxiomPermission.CAN_EXPORT_BLOCKS, AxiomPermission.PLAYER_GAMEMODE_SURVIVAL, AxiomPermission.PLAYER_GAMEMODE_ADVENTURE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void update(Restrictions newRestrictions) {
/*  38 */     AxiomPermissionSet newPermissions = new AxiomPermissionSet(newRestrictions.allowedPermissions, newRestrictions.deniedPermissions);
/*     */     
/*  40 */     boolean gaveWarning = false;
/*  41 */     if (!warnedAboutNonDefaultPermissions && !newPermissions.containsAllButIgnore(AxiomPermissionSet.DEFAULT, IGNORE_FOR_WARNING)) {
/*  42 */       ChatUtils.warning("Server is using non-default permissions. Some features in Axiom may be unavailable or broken!");
/*  43 */       warnedAboutNonDefaultPermissions = true;
/*  44 */       gaveWarning = true;
/*     */     } 
/*  46 */     if (!warnedAboutNoChunkRequestPermissions) {
/*  47 */       if (!newPermissions.contains(AxiomPermission.CHUNK_REQUEST)) {
/*  48 */         ChatUtils.warning("Server does not allow requesting chunk data. Editing outside render distance will not work and some block entities might not be copyable!");
/*  49 */         warnedAboutNoChunkRequestPermissions = true;
/*  50 */         gaveWarning = true;
/*  51 */       } else if (!newPermissions.contains(AxiomPermission.CHUNK_REQUESTBLOCKENTITY)) {
/*  52 */         ChatUtils.warning("Server does not allow requesting block entity data. Some block entities might not be copyable!");
/*  53 */         warnedAboutNoChunkRequestPermissions = true;
/*  54 */         gaveWarning = true;
/*     */       } 
/*     */     }
/*  57 */     if (!warnedAboutNoMovementBypassPermissions && !newPermissions.contains(AxiomPermission.PLAYER_BYPASS_MOVEMENT_RESTRICTIONS)) {
/*  58 */       ChatUtils.warning("Server does not allow for noclip or fast movement. You might get lagged back!");
/*  59 */       warnedAboutNoMovementBypassPermissions = true;
/*  60 */       gaveWarning = true;
/*     */     } 
/*  62 */     if (gaveWarning) {
/*  63 */       ChatUtils.warning("If you encounter any issues related to the above, please contact your server administrator");
/*     */     }
/*     */     
/*  66 */     if (permissions.contains(AxiomPermission.CAN_IMPORT_BLOCKS) && !newPermissions.contains(AxiomPermission.CAN_IMPORT_BLOCKS)) {
/*  67 */       clearCrossWorldBlockInformation();
/*     */     }
/*     */     
/*  70 */     if (EditorUI.isActive() && !newPermissions.contains(AxiomPermission.EDITOR_USE)) {
/*  71 */       EditorUI.disable();
/*     */     }
/*     */     
/*  74 */     if (ToolManager.isToolActive() && !newPermissions.containsAll(ToolManager.getCurrentTool().requiredPermissions())) {
/*  75 */       ToolManager.setToolSelected(false);
/*     */     }
/*     */     
/*  78 */     BuilderToolManager.ensureSelectedToolIsUsable();
/*     */     
/*  80 */     if (DisplayEntityManipulator.hasActiveGizmo() && !newPermissions.contains(AxiomPermission.ENTITY_MANIPULATE)) {
/*  81 */       DisplayEntityManipulator.disableActive();
/*     */     }
/*     */     
/*  84 */     permissions = newPermissions;
/*  85 */     restrictions = newRestrictions;
/*     */   }
/*     */   public static SelectionBuffer constrainSelection(SelectionBuffer selectionBuffer) {
/*     */     SelectionBuffer.Set set;
/*  89 */     if (!restrictions.bounds.isEmpty()) {
/*  90 */       if (restrictions.bounds.size() == 1) {
/*  91 */         Box bounds = restrictions.bounds.get(0);
/*  92 */         selectionBuffer = selectionBuffer.intersectAABB(bounds.pos1(), bounds.pos2(), false);
/*     */       } else {
/*  94 */         ChunkedBooleanRegion chunkedBooleanRegion = new ChunkedBooleanRegion();
/*  95 */         selectionBuffer.forEach((x, y, z) -> {
/*     */               for (Box bound : restrictions.bounds) {
/*     */                 if (bound.pos1().method_10263() <= x && bound.pos2().method_10263() >= x && bound.pos1().method_10264() <= y && bound.pos2().method_10264() >= y && bound.pos1().method_10260() <= z && bound.pos2().method_10260() >= z) {
/*     */                   chunkedBooleanRegion.add(x, y, z);
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             });
/*     */         
/* 105 */         selectionBuffer.close();
/* 106 */         set = new SelectionBuffer.Set(chunkedBooleanRegion);
/*     */       } 
/* 108 */       return set.optimize();
/*     */     } 
/* 110 */     return (SelectionBuffer)set;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void clearCrossWorldBlockInformation() {
/* 115 */     Clipboard.INSTANCE.clearClipboard();
/* 116 */     Placement.INSTANCE.stopPlacement();
/* 117 */     for (Tool tool : ToolManager.getTools()) {
/* 118 */       if (tool instanceof StampTool) { StampTool stampTool = (StampTool)tool;
/* 119 */         stampTool.clearBlueprints(); }
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void reset() {
/* 125 */     if (!permissions.contains(AxiomPermission.CAN_EXPORT_BLOCKS)) {
/* 126 */       clearCrossWorldBlockInformation();
/*     */     }
/*     */     
/* 129 */     restrictions = new Restrictions();
/* 130 */     permissions = AxiomPermissionSet.DEFAULT;
/* 131 */     warnedAboutNonDefaultPermissions = false;
/* 132 */     warnedAboutNoChunkRequestPermissions = false;
/* 133 */     warnedAboutNoMovementBypassPermissions = false;
/*     */   }
/*     */   
/*     */   public static int getInfiniteReachLimit() {
/* 137 */     int infiniteReachLimit = Axiom.configuration.capabilities.infiniteReachLimit;
/* 138 */     if (infiniteReachLimit < 5 || infiniteReachLimit > 100) {
/* 139 */       infiniteReachLimit = -1;
/*     */     }
/* 141 */     if (restrictions.infiniteReachLimit > 0 && (infiniteReachLimit <= 0 || restrictions.infiniteReachLimit < infiniteReachLimit)) {
/* 142 */       return restrictions.infiniteReachLimit;
/*     */     }
/* 144 */     return infiniteReachLimit;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\restrictions\ClientRestrictions.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */