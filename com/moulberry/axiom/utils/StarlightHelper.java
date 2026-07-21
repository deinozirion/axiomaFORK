/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import ca.spottedleaf.starlight.common.light.StarLightLightingProvider;
/*    */ import java.util.Set;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.IntConsumer;
/*    */ import net.minecraft.class_1923;
/*    */ import net.minecraft.class_3227;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StarlightHelper
/*    */ {
/*    */   public static void relightChunks(class_3227 engine, Set<class_1923> chunks, Consumer<class_1923> chunkLightCallback, IntConsumer onComplete) {
/* 16 */     ((StarLightLightingProvider)engine).getLightEngine().relightChunks(chunks, chunkLightCallback, onComplete);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\StarlightHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */