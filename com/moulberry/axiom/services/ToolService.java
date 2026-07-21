/*    */ package com.moulberry.axiom.services;
/*    */ 
/*    */ import com.moulberry.axiom.RayCaster;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*    */ import com.moulberry.axiom.tools.Tool;
/*    */ import com.moulberry.axiom.utils.RegionHelper;
/*    */ import com.moulberry.axiomclientapi.regions.BlockRegion;
/*    */ import com.moulberry.axiomclientapi.service.ToolService;
/*    */ import java.text.NumberFormat;
/*    */ import java.util.concurrent.ExecutorService;
/*    */ import java.util.concurrent.ForkJoinPool;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_3965;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class ToolService
/*    */   implements ToolService
/*    */ {
/*    */   public void pushBlockRegionChange(BlockRegion blockRegion) {
/* 24 */     ChunkedBlockRegion chunkedBlockRegion = (ChunkedBlockRegion)blockRegion;
/* 25 */     String changeCount = NumberFormat.getInstance().format(chunkedBlockRegion.count());
/* 26 */     String historyDescription = AxiomI18n.get("axiom.history_description.modified", new Object[] { changeCount });
/* 27 */     RegionHelper.pushBlockRegionChange((ChunkedBlockRegion)blockRegion, historyDescription);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public class_3965 raycastBlock() {
/* 32 */     RayCaster.RaycastResult raycastResult = Tool.raycastBlock();
/* 33 */     if (raycastResult != null) {
/* 34 */       return new class_3965(raycastResult.getLocation(), raycastResult.direction(), raycastResult.blockPos(), false);
/*    */     }
/* 36 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2680 getActiveBlock() {
/* 41 */     return Tool.getActiveBlock();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_243 getLookDirection() {
/* 46 */     return Tool.getLookDirection();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isMouseDown(int button) {
/* 51 */     return Tool.isMouseDown(button);
/*    */   }
/*    */ 
/*    */   
/*    */   public ForkJoinPool getSharedPoolThreadExecutor() {
/* 56 */     return Tool.sharedPoolThreadExecutor;
/*    */   }
/*    */ 
/*    */   
/*    */   public ExecutorService getSharedSingleThreadExecutor() {
/* 61 */     return Tool.sharedSingleThreadExecutor;
/*    */   }
/*    */ 
/*    */   
/*    */   public void acquireChunkRenderOverrider(String id) {
/* 66 */     ChunkRenderOverrider.INSTANCE.acquire(id);
/*    */   }
/*    */ 
/*    */   
/*    */   public void releaseChunkRenderOverrider(String id) {
/* 71 */     ChunkRenderOverrider.INSTANCE.release(id);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setBlockRenderOverride(int x, int y, int z, class_2680 blockState) {
/* 76 */     ChunkRenderOverrider.INSTANCE.setBlock(x, y, z, blockState);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\services\ToolService.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */