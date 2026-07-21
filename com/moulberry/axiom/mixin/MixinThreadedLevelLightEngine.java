/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.hooks.ThreadedLevelLightEngineExt;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2791;
/*    */ import net.minecraft.class_2823;
/*    */ import net.minecraft.class_3227;
/*    */ import net.minecraft.class_3568;
/*    */ import net.minecraft.class_4076;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ 
/*    */ @Mixin({class_3227.class})
/*    */ public abstract class MixinThreadedLevelLightEngine
/*    */   extends class_3568
/*    */   implements ThreadedLevelLightEngineExt {
/*    */   public MixinThreadedLevelLightEngine(class_2823 lightChunkGetter, boolean bl, boolean bl2) {
/* 19 */     super(lightChunkGetter, bl, bl2);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void axiom$checkSectionBlocks(int cx, int cy, int cz, short[] array) {
/* 36 */     method_17308(cx, cz, class_3227.class_3901.field_17261, () -> {
/*    */           class_2338.class_2339 mutable = new class_2338.class_2339();
/*    */           int baseX = cx * 16;
/*    */           int baseY = cy * 16;
/*    */           int baseZ = cz * 16;
/*    */           int index = 0;
/*    */           for (int z = 0; z < 16; z++) {
/*    */             for (int y = 0; y < 16; y++) {
/*    */               short v = array[index++];
/*    */               if (v != 0) {
/*    */                 for (int x = 0; x < 16; x++) {
/*    */                   if ((v & 1 << x) != 0) {
/*    */                     method_15513((class_2338)mutable.method_10103(baseX + x, baseY + y, baseZ + z));
/*    */                   }
/*    */                 } 
/*    */               }
/*    */             } 
/*    */           } 
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public CompletableFuture<?> axiom$waitForPendingTasks(int cx, int cz) {
/* 60 */     return CompletableFuture.runAsync(() -> {
/*    */         
/*    */         }runnable -> method_17308(cx, cz, class_3227.class_3901.field_17262, runnable));
/*    */   }
/*    */   
/*    */   @Shadow
/*    */   protected abstract void method_17308(int paramInt1, int paramInt2, class_3227.class_3901 paramclass_3901, Runnable paramRunnable);
/*    */   
/*    */   @Shadow
/*    */   public abstract void method_15551(class_4076 paramclass_4076, boolean paramBoolean);
/*    */   
/*    */   @Shadow
/*    */   public abstract CompletableFuture<class_2791> method_17310(class_2791 paramclass_2791, boolean paramBoolean);
/*    */   
/*    */   @Shadow
/*    */   protected abstract void method_14277();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinThreadedLevelLightEngine.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */