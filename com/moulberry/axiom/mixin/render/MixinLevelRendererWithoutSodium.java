/*    */ package com.moulberry.axiom.mixin.render;
/*    */ 
/*    */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*    */ import com.moulberry.mixinconstraints.annotations.IfModAbsent;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_761;
/*    */ import net.minecraft.class_846;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Redirect;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ @IfModAbsent(value = "sodium", aliases = {"embeddium"})
/*    */ @Mixin({class_761.class})
/*    */ public class MixinLevelRendererWithoutSodium
/*    */ {
/*    */   @Redirect(method = {"renderSectionLayer"}, require = 1, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/chunk/SectionRenderDispatcher$RenderSection;getCompiled()Lnet/minecraft/client/renderer/chunk/SectionRenderDispatcher$CompiledSection;"))
/*    */   public class_846.class_849 renderChunkLayer_checkEmpty(class_846.class_851 instance) {
/* 34 */     class_2338 origin = instance.method_3670();
/*    */     
/* 36 */     if (ChunkRenderOverrider.INSTANCE.isOverridingSection(origin.method_10263() >> 4, origin.method_10264() >> 4, origin.method_10260() >> 4)) {
/* 37 */       return class_846.class_849.field_4451;
/*    */     }
/*    */     
/* 40 */     return instance.method_3677();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\render\MixinLevelRendererWithoutSodium.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */