/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ import net.minecraft.class_1959;
/*    */ import net.minecraft.class_5321;
/*    */ import net.minecraft.class_6880;
/*    */ 
/*    */ public class BiomeConditionMaskElement
/*    */   implements MaskElement {
/*    */   private final class_5321<class_1959> matchBiome;
/*    */   
/*    */   public BiomeConditionMaskElement(class_5321<class_1959> matchBiome) {
/* 14 */     this.matchBiome = matchBiome;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 19 */     class_6880<class_1959> biome = context.getBiomeAt(x, y, z);
/* 20 */     if (biome == null) return false; 
/* 21 */     return (biome.method_40230().get() == this.matchBiome);
/*    */   }
/*    */   
/*    */   public class_5321<class_1959> getMatchBiome() {
/* 25 */     return this.matchBiome;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\BiomeConditionMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */