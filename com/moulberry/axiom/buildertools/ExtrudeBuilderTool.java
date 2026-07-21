/*    */ package com.moulberry.axiom.buildertools;
/*    */ 
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import com.moulberry.axiom.tools.extrude.ExtrudeExpandTask;
/*    */ import com.moulberry.axiom.tools.extrude.ExtrudeShrinkTask;
/*    */ import com.moulberry.axiom.utils.RegionHelper;
/*    */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*    */ import java.text.NumberFormat;
/*    */ import java.util.EnumSet;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_239;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_332;
/*    */ import net.minecraft.class_3965;
/*    */ import net.minecraft.class_4184;
/*    */ import net.minecraft.class_4587;
/*    */ import org.joml.Matrix4f;
/*    */ 
/*    */ public class ExtrudeBuilderTool
/*    */   implements BuilderTool
/*    */ {
/*    */   public void renderScreen(class_332 guiGraphics, int screenWidth, int screenHeight, float partialTick) {
/* 27 */     BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/* 28 */         AxiomI18n.get("axiom.tool.extrude.mode.expand"), (class_310.method_1551()).field_1690.field_1904, 0);
/* 29 */     BuilderTool.renderKeybindHelp(guiGraphics, screenWidth, screenHeight, 
/* 30 */         AxiomI18n.get("axiom.tool.extrude.mode.shrink"), (class_310.method_1551()).field_1690.field_1886, 1);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void renderWorld(class_4184 camera, long time, class_4587 matrices, Matrix4f projection) {}
/*    */ 
/*    */   
/*    */   public void leftClick(class_239 hitResult) {
/* 39 */     if (hitResult.method_17783() == class_239.class_240.field_1332 && hitResult instanceof class_3965) { class_3965 blockHitResult = (class_3965)hitResult;
/* 40 */       ExtrudeShrinkTask task = new ExtrudeShrinkTask((class_1937)(class_310.method_1551()).field_1687, blockHitResult.method_17777(), blockHitResult.method_17780(), 0, true, false, 1, false);
/*    */       
/* 42 */       task.perform(1000000);
/*    */       
/* 44 */       String description = AxiomI18n.get("axiom.history_description.shrunk", new Object[] { NumberFormat.getInstance().format(task.chunkedBlockRegion.count()) });
/*    */       
/* 46 */       RegionHelper.pushBlockRegionChangeWithNBT(task.chunkedBlockRegion, description, HistoryEntry.MODIFIER_CAN_BE_UNDONE_INGAME, null); }
/*    */   
/*    */   }
/*    */ 
/*    */   
/*    */   public void rightClick(class_239 hitResult) {
/* 52 */     if (hitResult.method_17783() == class_239.class_240.field_1332 && hitResult instanceof class_3965) { class_3965 blockHitResult = (class_3965)hitResult;
/* 53 */       ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*    */       
/* 55 */       ExtrudeExpandTask task = new ExtrudeExpandTask((class_1937)(class_310.method_1551()).field_1687, blockHitResult.method_17777(), blockHitResult.method_17780(), 0, false, 1, false);
/*    */       
/* 57 */       task.perform(1000000);
/* 58 */       Objects.requireNonNull(chunkedBlockRegion); task.expandBlocks.forEachEntry(chunkedBlockRegion::addBlock);
/*    */       
/* 60 */       int xo = -blockHitResult.method_17780().method_10148();
/* 61 */       int yo = -blockHitResult.method_17780().method_10164();
/* 62 */       int zo = -blockHitResult.method_17780().method_10165();
/*    */       
/* 64 */       int flags = HistoryEntry.MODIFIER_CAN_BE_UNDONE_INGAME;
/* 65 */       if (BuilderToolManager.keepExisting) {
/* 66 */         flags |= HistoryEntry.MODIFIER_KEEP_EXISTING;
/*    */       }
/* 68 */       String description = AxiomI18n.get("axiom.history_description.expanded", new Object[] { Integer.toString(chunkedBlockRegion.count()) });
/* 69 */       RegionHelper.pushBlockRegionChangeWithNBT(chunkedBlockRegion, description, flags, pos -> {
/*    */             int x = class_2338.method_10061(pos);
/*    */             int y = class_2338.method_10071(pos);
/*    */             int z = class_2338.method_10083(pos);
/*    */             return class_2338.method_10064(x + xo, y + yo, z + zo);
/*    */           }); }
/*    */   
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean scroll(int scroll) {
/* 80 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldRenderBlockOutline(class_2338 blockPos) {
/* 85 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 90 */     return AxiomI18n.get("axiom.tool.extrude");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void reset(boolean apply) {}
/*    */ 
/*    */   
/*    */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 99 */     return EnumSet.of(AxiomPermission.BUILDERTOOL_EXTRUDE, AxiomPermission.BUILD_SECTION);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\buildertools\ExtrudeBuilderTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */