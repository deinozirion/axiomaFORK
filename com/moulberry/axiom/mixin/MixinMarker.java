/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.hooks.MarkerEntityExt;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_6335;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ 
/*    */ @Mixin({class_6335.class})
/*    */ public abstract class MixinMarker
/*    */   extends class_1297
/*    */   implements MarkerEntityExt {
/*    */   public MixinMarker() {
/* 15 */     super(null, null);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Shadow
/*    */   private class_2487 field_33458;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public class_2487 axiom$getData() {
/* 29 */     return this.field_33458;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinMarker.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */