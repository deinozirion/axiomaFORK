/*     */ package com.moulberry.axiom.editor.windows.clipboard;
/*     */ 
/*     */ import com.moulberry.axiom.editor.BlueprintPreview;
/*     */ import com.moulberry.axiom.editor.widgets.TagListWidget;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.DynamicTextureSupplier;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import imgui.type.ImString;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import java.nio.file.Path;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_2487;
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
/*     */ public class EditBlueprintData
/*     */ {
/*     */   Path path;
/*     */   ChunkedBlockRegion blockRegion;
/*     */   Long2ObjectMap<CompressedBlockEntity> blockEntities;
/*     */   List<class_2487> entities;
/*     */   boolean isRotating = false;
/*  83 */   float lastMouseX = 0.0F;
/*  84 */   float lastMouseY = 0.0F;
/*     */   
/*     */   boolean previewLocked = false;
/*     */   DynamicTextureSupplier fallbackPreview;
/*  88 */   BlueprintPreview blueprintPreview = new BlueprintPreview();
/*  89 */   ImString blueprintName = new ImString();
/*  90 */   ImString authorName = new ImString();
/*     */   
/*  92 */   TagListWidget tagListWidget = new TagListWidget();
/*     */   
/*  94 */   CompletableFuture<class_1011> previewImageFuture = null;
/*     */   
/*     */   boolean containsAir;
/*     */ 
/*     */   
/*     */   public EditBlueprintData(Path path, DynamicTextureSupplier fallbackPreview, ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, List<class_2487> entities, boolean containsAir) {
/* 100 */     this.path = path;
/* 101 */     this.blockRegion = blockRegion;
/* 102 */     this.blockEntities = blockEntities;
/* 103 */     this.entities = entities;
/* 104 */     this.fallbackPreview = fallbackPreview;
/* 105 */     this.blueprintPreview.setBlockRegion(blockRegion);
/* 106 */     this.containsAir = containsAir;
/*     */   }
/*     */   
/*     */   public void close() {
/* 110 */     this.fallbackPreview.close();
/* 111 */     if (this.previewImageFuture != null) {
/* 112 */       this.previewImageFuture.thenAccept(class_1011::close);
/* 113 */       this.previewImageFuture = null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\clipboard\BlueprintBrowserWindow$EditBlueprintData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */