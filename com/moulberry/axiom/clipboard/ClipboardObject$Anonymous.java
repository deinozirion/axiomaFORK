/*     */ package com.moulberry.axiom.clipboard;
/*     */ 
/*     */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*     */ import com.moulberry.axiom.editor.BlueprintPreview;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.AutoCleaningDynamicTexture;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_2487;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Anonymous
/*     */   implements ClipboardObject
/*     */ {
/*     */   private final ChunkedBlockRegion blockRegion;
/*     */   private final Long2ObjectMap<CompressedBlockEntity> blockEntities;
/*     */   private final List<class_2487> entities;
/*     */   private final String name;
/*     */   private final float preferredYaw;
/*     */   private final boolean containsAir;
/* 113 */   private CompletableFuture<class_1011> future = null;
/* 114 */   public AutoCleaningDynamicTexture texture = null;
/*     */ 
/*     */   
/*     */   public Anonymous(ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, List<class_2487> entities, String name, float preferredYaw, boolean containsAir) {
/* 118 */     this(blockRegion, blockEntities, entities, name, preferredYaw, containsAir, null);
/*     */   }
/*     */   @Nullable
/*     */   private final class_2487 additionalSchematicData;
/*     */   public Anonymous(ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, List<class_2487> entities, String name, float preferredYaw, boolean containsAir, @Nullable class_2487 additionalSchematicData) {
/* 123 */     this.blockRegion = blockRegion;
/* 124 */     this.blockEntities = blockEntities;
/* 125 */     this.entities = entities;
/* 126 */     this.name = name;
/* 127 */     this.preferredYaw = preferredYaw;
/* 128 */     this.additionalSchematicData = additionalSchematicData;
/* 129 */     this.containsAir = containsAir;
/*     */   }
/*     */ 
/*     */   
/*     */   public ChunkedBlockRegion blockRegion() {
/* 134 */     return this.blockRegion;
/*     */   }
/*     */   
/*     */   public Long2ObjectMap<CompressedBlockEntity> blockEntities() {
/* 138 */     return this.blockEntities;
/*     */   }
/*     */   
/*     */   public List<class_2487> entities() {
/* 142 */     return this.entities;
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 147 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public float preferredYaw() {
/* 152 */     return this.preferredYaw;
/*     */   }
/*     */   
/*     */   public boolean containsAir() {
/* 156 */     return this.containsAir;
/*     */   }
/*     */   @Nullable
/*     */   public class_2487 additionalSchematicData() {
/* 160 */     return this.additionalSchematicData;
/*     */   }
/*     */ 
/*     */   
/*     */   public String placementDescription() {
/* 165 */     String formattedCount = NumberFormat.getInstance().format(this.blockRegion.count());
/* 166 */     return AxiomI18n.get("axiom.history_description.placed", new Object[] { formattedCount });
/*     */   }
/*     */ 
/*     */   
/*     */   public int thumbnailTextureId() {
/* 171 */     if (this.blockRegion.count() >= 16777216) {
/* 172 */       return -1;
/*     */     }
/* 174 */     if (this.texture == null && this.future == null) {
/* 175 */       BlueprintPreview blueprintPreview = new BlueprintPreview();
/* 176 */       blueprintPreview.setBlockRegion(this.blockRegion);
/* 177 */       blueprintPreview.setYaw(this.preferredYaw, true);
/* 178 */       blueprintPreview.render(960, false, false);
/* 179 */       this.future = blueprintPreview.toNativeImage(96, true);
/*     */     } 
/* 181 */     if (this.future != null) {
/* 182 */       if (this.future.isDone()) {
/* 183 */         class_1011 nativeImage = this.future.join();
/* 184 */         this.future = null;
/* 185 */         this.texture = new AutoCleaningDynamicTexture(nativeImage);
/* 186 */         return (new AxiomGpuTexture(this.texture.method_4624())).glId();
/*     */       } 
/* 188 */       return -1;
/*     */     } 
/* 190 */     return (new AxiomGpuTexture(this.texture.method_4624())).glId();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\clipboard\ClipboardObject$Anonymous.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */