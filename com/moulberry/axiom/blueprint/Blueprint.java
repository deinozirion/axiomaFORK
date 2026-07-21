/*    */ package com.moulberry.axiom.blueprint;
/*    */ 
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*    */ import com.moulberry.axiom.utils.DynamicTextureSupplier;
/*    */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*    */ import java.util.List;
/*    */ import net.minecraft.class_2487;
/*    */ 
/*    */ 
/*    */ public class Blueprint
/*    */   implements AutoCloseable
/*    */ {
/*    */   private final BlueprintHeader header;
/*    */   private final DynamicTextureSupplier thumbnail;
/*    */   private final ChunkedBlockRegion blockRegion;
/*    */   private final Long2ObjectMap<CompressedBlockEntity> blockEntities;
/*    */   private final List<class_2487> entities;
/*    */   
/*    */   public Blueprint(BlueprintHeader header, DynamicTextureSupplier thumbnail, ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, List<class_2487> entities) {
/* 22 */     this.header = header;
/* 23 */     this.thumbnail = thumbnail;
/* 24 */     this.blockRegion = blockRegion;
/* 25 */     this.blockEntities = blockEntities;
/* 26 */     this.entities = entities;
/*    */   }
/*    */ 
/*    */   
/*    */   public void close() {
/* 31 */     EditorUI.deferredClose((AutoCloseable)this.thumbnail);
/*    */   }
/*    */   
/*    */   public BlueprintHeader header() {
/* 35 */     return this.header;
/*    */   }
/*    */   
/*    */   public DynamicTextureSupplier thumbnail() {
/* 39 */     return this.thumbnail;
/*    */   }
/*    */   
/*    */   public ChunkedBlockRegion blockRegion() {
/* 43 */     return this.blockRegion;
/*    */   }
/*    */   
/*    */   public List<class_2487> entities() {
/* 47 */     return this.entities;
/*    */   }
/*    */   
/*    */   public Long2ObjectMap<CompressedBlockEntity> blockEntities() {
/* 51 */     return this.blockEntities;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\blueprint\Blueprint.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */