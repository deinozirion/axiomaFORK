/*    */ package com.moulberry.axiom.mixin.fluid_opacity;
/*    */ 
/*    */ import com.moulberry.axiom.hooks.SpriteContentsExt;
/*    */ import java.util.function.IntUnaryOperator;
/*    */ import net.minecraft.class_1011;
/*    */ import net.minecraft.class_4725;
/*    */ import net.minecraft.class_7764;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.Unique;
/*    */ 
/*    */ @Mixin({class_7764.class})
/*    */ public abstract class MixinSpriteContents
/*    */   implements SpriteContentsExt
/*    */ {
/*    */   @Shadow
/*    */   private class_1011[] field_40540;
/*    */   @Unique
/* 20 */   private int opacity = 255; @Shadow
/*    */   @Final
/*    */   private class_1011 field_40539;
/*    */   public void axiom$setOpacity(int opacity, int x, int y) {
/* 24 */     if (this.opacity != opacity) {
/* 25 */       class_1011 newImage; this.opacity = opacity;
/*    */       
/* 27 */       int originalMipLevels = this.field_40540.length;
/*    */ 
/*    */       
/* 30 */       if (opacity >= 255) {
/* 31 */         newImage = this.field_40539;
/* 32 */       } else if (opacity <= 0) {
/* 33 */         newImage = new class_1011(this.field_40539.method_4307(), this.field_40539.method_4323(), true);
/*    */       } else {
/* 35 */         IntUnaryOperator operator = rgba -> {
/*    */             int alpha = rgba >> 24 & 0xFF;
/*    */             
/*    */             alpha = alpha * opacity / 255;
/*    */             
/*    */             return rgba & 0xFFFFFF | alpha << 24;
/*    */           };
/*    */         
/* 43 */         newImage = new class_1011(this.field_40539.method_4307(), this.field_40539.method_4323(), false);
/* 44 */         newImage.method_4317(this.field_40539);
/* 45 */         newImage.method_51596(operator);
/*    */       } 
/*    */ 
/*    */       
/* 49 */       this.field_40540 = class_4725.method_24102(new class_1011[] { newImage }, originalMipLevels - 1);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\fluid_opacity\MixinSpriteContents.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */