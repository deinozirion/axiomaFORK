/*     */ package com.moulberry.axiom.clipboard;
/*     */ 
/*     */ import com.moulberry.axiom.blueprint.Blueprint;
/*     */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.DynamicTextureSupplier;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_1043;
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
/*     */ public final class FromBlueprint
/*     */   extends Record
/*     */   implements ClipboardObject
/*     */ {
/*     */   private final Blueprint blueprint;
/*     */   
/*     */   public FromBlueprint(Blueprint blueprint) {
/* 194 */     this.blueprint = blueprint; } public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/clipboard/ClipboardObject$FromBlueprint;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #194	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/* 194 */     //   0	7	0	this	Lcom/moulberry/axiom/clipboard/ClipboardObject$FromBlueprint; } public Blueprint blueprint() { return this.blueprint; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/clipboard/ClipboardObject$FromBlueprint;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #194	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/clipboard/ClipboardObject$FromBlueprint; }
/*     */   public final boolean equals(Object o) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/clipboard/ClipboardObject$FromBlueprint;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #194	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/clipboard/ClipboardObject$FromBlueprint;
/*     */     //   0	8	1	o	Ljava/lang/Object; } public ChunkedBlockRegion blockRegion() {
/* 197 */     return this.blueprint.blockRegion();
/*     */   }
/*     */ 
/*     */   
/*     */   public Long2ObjectMap<CompressedBlockEntity> blockEntities() {
/* 202 */     return this.blueprint.blockEntities();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<class_2487> entities() {
/* 207 */     return this.blueprint.entities();
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 212 */     return this.blueprint.header().name();
/*     */   }
/*     */ 
/*     */   
/*     */   public float preferredYaw() {
/* 217 */     return this.blueprint.header().thumbnailYaw();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsAir() {
/* 222 */     return this.blueprint.header().containsAir();
/*     */   }
/*     */ 
/*     */   
/*     */   public String placementDescription() {
/* 227 */     return AxiomI18n.get("axiom.history_description.placed_blueprint", new Object[] { name() });
/*     */   }
/*     */ 
/*     */   
/*     */   public int thumbnailTextureId() {
/* 232 */     DynamicTextureSupplier supplier = this.blueprint.thumbnail();
/* 233 */     if (supplier == null) return 0; 
/* 234 */     class_1043 texture = supplier.get();
/* 235 */     if (texture == null) return 0; 
/* 236 */     return (new AxiomGpuTexture(texture.method_4624())).glId();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\clipboard\ClipboardObject$FromBlueprint.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */