/*    */ package com.moulberry.axiom.mixin.vanilla_structure;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.ClipboardObject;
/*    */ import com.moulberry.axiom.hooks.StructureTemplateExt;
/*    */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2382;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_2591;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3499;
/*    */ import net.minecraft.class_7923;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ 
/*    */ @Mixin({class_3499.class})
/*    */ public abstract class MixinStructureTemplate implements StructureTemplateExt {
/*    */   @Shadow
/*    */   @Final
/*    */   private List<class_3499.class_5162> field_15586;
/*    */   
/*    */   @Shadow
/*    */   private static List<class_3499.class_3501> method_28055(List<class_3499.class_3501> list, List<class_3499.class_3501> list2, List<class_3499.class_3501> list3) {
/* 28 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   @Shadow
/*    */   @Final
/*    */   private List<class_3499.class_3502> field_15589;
/*    */   
/*    */   @Shadow
/*    */   private class_2382 field_15587;
/*    */ 
/*    */   
/*    */   @Shadow
/*    */   private static void method_28054(class_3499.class_3501 structureBlockInfo, List<class_3499.class_3501> list, List<class_3499.class_3501> list2, List<class_3499.class_3501> list3) {}
/*    */   
/*    */   public void axiom$fillFromClipboard(ClipboardObject clipboardObject) {
/* 44 */     ArrayList<class_3499.class_3501> list1 = new ArrayList<>();
/* 45 */     ArrayList<class_3499.class_3501> list2 = new ArrayList<>();
/* 46 */     ArrayList<class_3499.class_3501> list3 = new ArrayList<>();
/*    */     
/* 48 */     class_2338 min = clipboardObject.blockRegion().min();
/* 49 */     class_2338 max = clipboardObject.blockRegion().max();
/* 50 */     if (min != null && max != null) {
/* 51 */       this
/*    */ 
/*    */         
/* 54 */         .field_15587 = new class_2382(max.method_10263() - min.method_10263() + 1, max.method_10264() - min.method_10264() + 1, max.method_10260() - min.method_10260() + 1);
/*    */ 
/*    */       
/* 57 */       clipboardObject.blockRegion().forEachEntry((x, y, z, blockState) -> {
/*    */             class_3499.class_3501 structureBlockInfo;
/*    */             
/*    */             class_2338 relative = new class_2338(x - min.method_10263(), y - min.method_10264(), z - min.method_10260());
/*    */             
/*    */             CompressedBlockEntity compressedBlockEntity = (CompressedBlockEntity)clipboardObject.blockEntities().get(class_2338.method_10064(x, y, z));
/*    */             
/*    */             if (compressedBlockEntity != null) {
/*    */               class_2487 blockEntityTag = compressedBlockEntity.decompress();
/*    */               
/*    */               for (class_2591<?> blockEntityType : (Iterable<class_2591<?>>)class_7923.field_41181) {
/*    */                 if (blockEntityType.field_19315.contains(blockState.method_26204())) {
/*    */                   class_2960 resourceLocation = class_2591.method_11033(blockEntityType);
/*    */                   
/*    */                   blockEntityTag.method_10582("id", resourceLocation.toString());
/*    */                   
/*    */                   break;
/*    */                 } 
/*    */               } 
/*    */               structureBlockInfo = new class_3499.class_3501(relative, blockState, blockEntityTag);
/*    */             } else {
/*    */               structureBlockInfo = new class_3499.class_3501(relative, blockState, null);
/*    */             } 
/*    */             method_28054(structureBlockInfo, list1, list2, list3);
/*    */           });
/*    */     } 
/* 83 */     List<class_3499.class_3501> combined = method_28055(list1, list2, list3);
/* 84 */     this.field_15586.clear();
/* 85 */     this.field_15586.add(new class_3499.class_5162(combined));
/* 86 */     this.field_15589.clear();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\vanilla_structure\MixinStructureTemplate.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */