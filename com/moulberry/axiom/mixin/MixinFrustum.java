/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import net.minecraft.class_4604;
/*    */ import org.joml.FrustumIntersection;
/*    */ import org.joml.Vector4f;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ 
/*    */ @Mixin({class_4604.class})
/*    */ public class MixinFrustum
/*    */ {
/*    */   @Shadow
/*    */   private double field_20995;
/*    */   @Shadow
/*    */   private double field_20996;
/*    */   
/*    */   @Inject(method = {"offsetToFullyIncludeCameraCube"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void offsetToFullyIncludeCameraCube(int i, CallbackInfoReturnable<class_4604> cir) {
/* 24 */     double d = Math.floor(this.field_20995 / i) * i;
/* 25 */     double e = Math.floor(this.field_20996 / i) * i;
/* 26 */     double f = Math.floor(this.field_20997 / i) * i;
/* 27 */     double g = Math.ceil(this.field_20995 / i) * i;
/* 28 */     double h = Math.ceil(this.field_20996 / i) * i;
/* 29 */     double j = Math.ceil(this.field_20997 / i) * i;
/*    */     
/* 31 */     int count = 0;
/* 32 */     while (this.field_40823.intersectAab((float)(d - this.field_20995), (float)(e - this.field_20996), (float)(f - this.field_20997), (float)(g - this.field_20995), (float)(h - this.field_20996), (float)(j - this.field_20997)) != -2) {
/* 33 */       this.field_20995 -= (this.field_34821.x() * 4.0F);
/* 34 */       this.field_20996 -= (this.field_34821.y() * 4.0F);
/* 35 */       this.field_20997 -= (this.field_34821.z() * 4.0F);
/* 36 */       if (count++ > 64) {
/* 37 */         cir.setReturnValue(this);
/*    */         
/*    */         return;
/*    */       } 
/*    */     } 
/* 42 */     cir.setReturnValue(this);
/*    */   }
/*    */   
/*    */   @Shadow
/*    */   private double field_20997;
/*    */   @Shadow
/*    */   @Final
/*    */   private FrustumIntersection field_40823;
/*    */   @Shadow
/*    */   private Vector4f field_34821;
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinFrustum.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */