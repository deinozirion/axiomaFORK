/*    */ package com.moulberry.axiom.mixin.no_physical_trigger;
/*    */ 
/*    */ import com.moulberry.axiom.AxiomServer;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.class_5801;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_5801.class})
/*    */ public class MixinBigDripleafBlock
/*    */ {
/*    */   @Inject(method = {"canEntityTilt"}, at = {@At("HEAD")}, cancellable = true)
/*    */   private static void canEntityTilt(class_2338 blockPos, class_1297 entity, CallbackInfoReturnable<Boolean> cir) {
/* 18 */     if (entity instanceof class_3222) { class_3222 serverPlayer = (class_3222)entity; if (AxiomServer.isNoPhysicalTrigger(serverPlayer))
/* 19 */         cir.setReturnValue(Boolean.valueOf(false));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\no_physical_trigger\MixinBigDripleafBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */