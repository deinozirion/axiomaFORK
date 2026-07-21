/*     */ package com.moulberry.axiom.clipboard;
/*     */ import com.moulberry.axiom.blueprint.Blueprint;
/*     */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*     */ import com.moulberry.axiom.editor.BlueprintPreview;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.DynamicTextureSupplier;
/*     */ import com.moulberry.axiom.utils.IntMatrix;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_1043;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2487;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public interface ClipboardObject {
/*     */   ChunkedBlockRegion blockRegion();
/*     */   
/*     */   Long2ObjectMap<CompressedBlockEntity> blockEntities();
/*     */   
/*     */   List<class_2487> entities();
/*     */   
/*     */   String name();
/*     */   
/*     */   float preferredYaw();
/*     */   
/*     */   boolean containsAir();
/*     */   
/*     */   String placementDescription();
/*     */   
/*     */   int thumbnailTextureId();
/*     */   
/*     */   static ClipboardObject rotate(ClipboardObject clipboardObject, class_2350.class_2351 axis, int amount) {
/*  39 */     if (clipboardObject == null) {
/*  40 */       return null;
/*     */     }
/*     */     
/*  43 */     ChunkedBlockRegion chunkedBlockRegion = clipboardObject.blockRegion().rotate(axis, amount);
/*     */     
/*  45 */     IntMatrix matrix = new IntMatrix();
/*  46 */     matrix.rotate(axis, amount);
/*     */     
/*  48 */     Long2ObjectMap<CompressedBlockEntity> blockEntities = applyMatrixToBlockEntities(matrix, clipboardObject.blockEntities());
/*  49 */     List<class_2487> entities = applyMatrixToEntities(matrix, clipboardObject.entities());
/*     */     
/*  51 */     return new Anonymous(chunkedBlockRegion, blockEntities, entities, clipboardObject.name(), clipboardObject
/*  52 */         .preferredYaw(), clipboardObject.containsAir());
/*     */   }
/*     */   
/*     */   static ClipboardObject flip(ClipboardObject clipboardObject, class_2350.class_2351 axis) {
/*  56 */     if (clipboardObject == null) {
/*  57 */       return null;
/*     */     }
/*     */     
/*  60 */     ChunkedBlockRegion chunkedBlockRegion = clipboardObject.blockRegion().flip(axis);
/*     */     
/*  62 */     IntMatrix matrix = new IntMatrix();
/*  63 */     matrix.flip(axis);
/*     */     
/*  65 */     Long2ObjectMap<CompressedBlockEntity> blockEntities = applyMatrixToBlockEntities(matrix, clipboardObject.blockEntities());
/*  66 */     List<class_2487> entities = applyMatrixToEntities(matrix, clipboardObject.entities());
/*     */     
/*  68 */     return new Anonymous(chunkedBlockRegion, blockEntities, entities, clipboardObject.name(), clipboardObject
/*  69 */         .preferredYaw(), clipboardObject.containsAir());
/*     */   }
/*     */   
/*     */   private static Long2ObjectMap<CompressedBlockEntity> applyMatrixToBlockEntities(IntMatrix matrix, Long2ObjectMap<CompressedBlockEntity> blockEntities) {
/*  73 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*  74 */     if (blockEntities == null || blockEntities.isEmpty()) {
/*  75 */       return (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap;
/*     */     }
/*  77 */     for (ObjectIterator<Long2ObjectMap.Entry<CompressedBlockEntity>> objectIterator = blockEntities.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<CompressedBlockEntity> entry = objectIterator.next();
/*  78 */       long pos = entry.getLongKey();
/*  79 */       int x = class_2338.method_10061(pos);
/*  80 */       int y = class_2338.method_10071(pos);
/*  81 */       int z = class_2338.method_10083(pos);
/*     */       
/*  83 */       int nx = matrix.transformX(x, y, z);
/*  84 */       int ny = matrix.transformY(x, y, z);
/*  85 */       int nz = matrix.transformZ(x, y, z);
/*     */       
/*  87 */       long newPos = class_2338.method_10064(nx, ny, nz);
/*  88 */       long2ObjectOpenHashMap.put(newPos, entry.getValue()); }
/*     */     
/*  90 */     return (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap;
/*     */   }
/*     */   
/*     */   private static List<class_2487> applyMatrixToEntities(IntMatrix matrix, List<class_2487> entities) {
/*  94 */     List<class_2487> rotatedEntities = new ArrayList<>();
/*  95 */     if (entities == null || entities.isEmpty()) {
/*  96 */       return rotatedEntities;
/*     */     }
/*  98 */     for (class_2487 entity : entities) {
/*  99 */       class_2487 copied = entity.method_10553();
/* 100 */       EntityDataUtils.applyMatrixToEntity(copied, matrix);
/* 101 */       rotatedEntities.add(copied);
/*     */     } 
/* 103 */     return rotatedEntities;
/*     */   }
/*     */   
/*     */   public static class Anonymous implements ClipboardObject {
/*     */     private final ChunkedBlockRegion blockRegion;
/*     */     private final Long2ObjectMap<CompressedBlockEntity> blockEntities;
/*     */     private final List<class_2487> entities;
/*     */     private final String name;
/*     */     private final float preferredYaw;
/*     */     private final boolean containsAir;
/* 113 */     private CompletableFuture<class_1011> future = null;
/* 114 */     public AutoCleaningDynamicTexture texture = null; @Nullable
/*     */     private final class_2487 additionalSchematicData;
/*     */     
/*     */     public Anonymous(ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, List<class_2487> entities, String name, float preferredYaw, boolean containsAir) {
/* 118 */       this(blockRegion, blockEntities, entities, name, preferredYaw, containsAir, null);
/*     */     }
/*     */ 
/*     */     
/*     */     public Anonymous(ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, List<class_2487> entities, String name, float preferredYaw, boolean containsAir, @Nullable class_2487 additionalSchematicData) {
/* 123 */       this.blockRegion = blockRegion;
/* 124 */       this.blockEntities = blockEntities;
/* 125 */       this.entities = entities;
/* 126 */       this.name = name;
/* 127 */       this.preferredYaw = preferredYaw;
/* 128 */       this.additionalSchematicData = additionalSchematicData;
/* 129 */       this.containsAir = containsAir;
/*     */     }
/*     */ 
/*     */     
/*     */     public ChunkedBlockRegion blockRegion() {
/* 134 */       return this.blockRegion;
/*     */     }
/*     */     
/*     */     public Long2ObjectMap<CompressedBlockEntity> blockEntities() {
/* 138 */       return this.blockEntities;
/*     */     }
/*     */     
/*     */     public List<class_2487> entities() {
/* 142 */       return this.entities;
/*     */     }
/*     */ 
/*     */     
/*     */     public String name() {
/* 147 */       return this.name;
/*     */     }
/*     */ 
/*     */     
/*     */     public float preferredYaw() {
/* 152 */       return this.preferredYaw;
/*     */     }
/*     */     
/*     */     public boolean containsAir() {
/* 156 */       return this.containsAir;
/*     */     }
/*     */     @Nullable
/*     */     public class_2487 additionalSchematicData() {
/* 160 */       return this.additionalSchematicData;
/*     */     }
/*     */ 
/*     */     
/*     */     public String placementDescription() {
/* 165 */       String formattedCount = NumberFormat.getInstance().format(this.blockRegion.count());
/* 166 */       return AxiomI18n.get("axiom.history_description.placed", new Object[] { formattedCount });
/*     */     }
/*     */ 
/*     */     
/*     */     public int thumbnailTextureId() {
/* 171 */       if (this.blockRegion.count() >= 16777216) {
/* 172 */         return -1;
/*     */       }
/* 174 */       if (this.texture == null && this.future == null) {
/* 175 */         BlueprintPreview blueprintPreview = new BlueprintPreview();
/* 176 */         blueprintPreview.setBlockRegion(this.blockRegion);
/* 177 */         blueprintPreview.setYaw(this.preferredYaw, true);
/* 178 */         blueprintPreview.render(960, false, false);
/* 179 */         this.future = blueprintPreview.toNativeImage(96, true);
/*     */       } 
/* 181 */       if (this.future != null) {
/* 182 */         if (this.future.isDone()) {
/* 183 */           class_1011 nativeImage = this.future.join();
/* 184 */           this.future = null;
/* 185 */           this.texture = new AutoCleaningDynamicTexture(nativeImage);
/* 186 */           return (new AxiomGpuTexture(this.texture.method_4624())).glId();
/*     */         } 
/* 188 */         return -1;
/*     */       } 
/* 190 */       return (new AxiomGpuTexture(this.texture.method_4624())).glId();
/*     */     } }
/*     */   public static final class FromBlueprint extends Record implements ClipboardObject { private final Blueprint blueprint;
/*     */     
/* 194 */     public FromBlueprint(Blueprint blueprint) { this.blueprint = blueprint; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/clipboard/ClipboardObject$FromBlueprint;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #194	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 194 */       //   0	7	0	this	Lcom/moulberry/axiom/clipboard/ClipboardObject$FromBlueprint; } public Blueprint blueprint() { return this.blueprint; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/clipboard/ClipboardObject$FromBlueprint;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #194	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/clipboard/ClipboardObject$FromBlueprint; }
/*     */     public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/clipboard/ClipboardObject$FromBlueprint;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #194	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/clipboard/ClipboardObject$FromBlueprint;
/*     */       //   0	8	1	o	Ljava/lang/Object; } public ChunkedBlockRegion blockRegion() {
/* 197 */       return this.blueprint.blockRegion();
/*     */     }
/*     */ 
/*     */     
/*     */     public Long2ObjectMap<CompressedBlockEntity> blockEntities() {
/* 202 */       return this.blueprint.blockEntities();
/*     */     }
/*     */ 
/*     */     
/*     */     public List<class_2487> entities() {
/* 207 */       return this.blueprint.entities();
/*     */     }
/*     */ 
/*     */     
/*     */     public String name() {
/* 212 */       return this.blueprint.header().name();
/*     */     }
/*     */ 
/*     */     
/*     */     public float preferredYaw() {
/* 217 */       return this.blueprint.header().thumbnailYaw();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean containsAir() {
/* 222 */       return this.blueprint.header().containsAir();
/*     */     }
/*     */ 
/*     */     
/*     */     public String placementDescription() {
/* 227 */       return AxiomI18n.get("axiom.history_description.placed_blueprint", new Object[] { name() });
/*     */     }
/*     */ 
/*     */     
/*     */     public int thumbnailTextureId() {
/* 232 */       DynamicTextureSupplier supplier = this.blueprint.thumbnail();
/* 233 */       if (supplier == null) return 0; 
/* 234 */       class_1043 texture = supplier.get();
/* 235 */       if (texture == null) return 0; 
/* 236 */       return (new AxiomGpuTexture(texture.method_4624())).glId();
/*     */     } }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\clipboard\ClipboardObject.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */