/*    */ package com.moulberry.axiom.tools.floodfill;
/*    */ 
/*    */ import com.moulberry.axiom.collections.PositionSet;
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2741;
/*    */ import net.minecraft.class_2769;
/*    */ 
/*    */ public class FloodfillWaterTask extends FloodfillTask {
/* 14 */   private static final class_2680 FULL_WATER_STATE = class_2246.field_10382.method_9564();
/*    */   
/*    */   public FloodfillWaterTask(PositionSet positionSet, class_1937 world, class_2338 position, int propagationFlags) {
/* 17 */     super(positionSet, world, position, propagationFlags);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void tryQueue(int x1, int y1, int z1, MaskElement maskElement, MaskContext maskContext) {
/* 23 */     if (this.alreadyChecked.add(x1, y1, z1)) {
/* 24 */       class_2680 blockState = this.chunkProvider.get(x1, y1, z1);
/* 25 */       if (blockState.method_26204() == class_2246.field_10243)
/* 26 */         return;  if (blockState == FULL_WATER_STATE)
/*    */         return; 
/* 28 */       if (blockState.method_28498((class_2769)class_2741.field_12508)) {
/* 29 */         if (!((Boolean)blockState.method_11654((class_2769)class_2741.field_12508)).booleanValue()) {
/* 30 */           if (!maskElement.test(maskContext.reset(), x1, y1, z1))
/* 31 */             return;  this.toCheck.enqueue(class_2338.method_10064(x1, y1, z1));
/* 32 */           this.positionSet.add(x1, y1, z1);
/* 33 */           this.fillCount.value++;
/*    */         } 
/* 35 */       } else if (!blockState.method_51366()) {
/* 36 */         if (!maskElement.test(maskContext.reset(), x1, y1, z1))
/* 37 */           return;  this.toCheck.enqueue(class_2338.method_10064(x1, y1, z1));
/* 38 */         this.positionSet.add(x1, y1, z1);
/* 39 */         this.fillCount.value++;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\floodfill\FloodfillWaterTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */