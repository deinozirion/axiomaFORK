/*    */ package com.moulberry.axiom.mixin.render;
/*    */ 
/*    */ import com.moulberry.axiom.hooks.BufferBuilderExt;
/*    */ import net.minecraft.class_287;
/*    */ import net.minecraft.class_9799;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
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
/*    */ @Mixin({class_287.class})
/*    */ public abstract class MixinBufferBuilder
/*    */   implements BufferBuilderExt
/*    */ {
/*    */   @Shadow
/*    */   private long field_52072;
/*    */   @Shadow
/*    */   @Final
/*    */   private class_9799 field_52071;
/*    */   
/*    */   public long axiom$getVertexPointer() {
/* 36 */     return this.field_52072;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public long axiom$reserve(int bytes) {
/* 45 */     this.field_52072 = this.field_52071.method_60808(bytes);
/* 46 */     return this.field_52072;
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
/*    */   public class_9799 axiom$getByteBufferBuilder() {
/* 58 */     return this.field_52071;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\render\MixinBufferBuilder.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */