/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.utils.BlockHelper;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_2383;
/*    */ import net.minecraft.class_2415;
/*    */ import net.minecraft.class_2470;
/*    */ import net.minecraft.class_2510;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2754;
/*    */ import net.minecraft.class_2769;
/*    */ import net.minecraft.class_2778;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_2510.class})
/*    */ public class MixinStairBlock
/*    */ {
/*    */   @Shadow
/*    */   @Final
/*    */   public static class_2754<class_2778> field_11565;
/*    */   
/*    */   @Inject(method = {"mirror"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void mirror(class_2680 blockState, class_2415 mirror, CallbackInfoReturnable<class_2680> cir) {
/* 32 */     class_2350 direction = (class_2350)blockState.method_11654((class_2769)class_2383.field_11177);
/* 33 */     class_2778 stairsShape = (class_2778)blockState.method_11654((class_2769)field_11565);
/* 34 */     switch (mirror) {
/*    */       case field_11300:
/* 36 */         if (direction.method_10166() == class_2350.class_2351.field_11051) {
/* 37 */           blockState = BlockHelper.rotate(blockState, class_2470.field_11464);
/*    */         }
/* 39 */         switch (stairsShape) { default: throw new IncompatibleClassChangeError();case field_11300: case field_11301: case null: case null: case null: break; }  blockState = (class_2680)blockState.method_11657((class_2769)field_11565, 
/*    */ 
/*    */ 
/*    */ 
/*    */             
/* 44 */             (Comparable)class_2778.field_12710);
/*    */         
/* 46 */         cir.setReturnValue(blockState);
/*    */         break;
/*    */       case field_11301:
/* 49 */         if (direction.method_10166() == class_2350.class_2351.field_11048) {
/* 50 */           blockState = BlockHelper.rotate(blockState, class_2470.field_11464);
/*    */         }
/* 52 */         switch (stairsShape) { default: throw new IncompatibleClassChangeError();case field_11300: case field_11301: case null: case null: case null: break; }  blockState = (class_2680)blockState.method_11657((class_2769)field_11565, 
/*    */ 
/*    */ 
/*    */ 
/*    */             
/* 57 */             (Comparable)class_2778.field_12710);
/*    */         
/* 59 */         cir.setReturnValue(blockState);
/*    */         break;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinStairBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */