/*    */ package com.moulberry.axiom.tools.terraform.decoration;
/*    */ 
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ import com.moulberry.axiom.noise.SimplexNoise;
/*    */ import com.moulberry.axiom.noise.WhiteNoise;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*    */ import com.moulberry.axiom.tools.terraform.ClentaminatorDecorationPlacer;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2246;
/*    */ 
/*    */ public class FlowerDecorationPlacer
/*    */   implements ClentaminatorDecorationPlacer {
/* 14 */   private final WhiteNoise whiteNoise = new WhiteNoise(1705875030L);
/* 15 */   private final SimplexNoise simplexNoise = new SimplexNoise(-523106418L);
/* 16 */   private final SimplexNoise simplexNoise2 = new SimplexNoise(918563837L);
/* 17 */   private final WhiteNoise flowerNoise = new WhiteNoise(-1413739262L);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void place(class_1922 blockGetter, ChunkedBlockRegion blockRegion, MaskElement element, MaskContext maskContext, int x, int y, int z) {
/* 27 */     float whiteBase = this.whiteNoise.evaluate(x, z);
/* 28 */     if (whiteBase > 0.4D)
/*    */       return; 
/* 30 */     float simplex = this.simplexNoise.evaluate((x / 12.0F), (z / 12.0F));
/* 31 */     float simplex2 = this.simplexNoise2.evaluate((x / 12.0F), (z / 12.0F));
/* 32 */     if (simplex >= 0.6D || simplex2 >= 0.6D)
/*    */       return; 
/* 34 */     float flower = this.flowerNoise.evaluate(x, z);
/*    */     
/* 36 */     if (flower < 0.333D) {
/* 37 */       blockRegion.addBlock(x, y, z, class_2246.field_10182.method_9564());
/* 38 */     } else if (flower < 0.666D) {
/* 39 */       blockRegion.addBlock(x, y, z, class_2246.field_10449.method_9564());
/*    */     } else {
/* 41 */       blockRegion.addBlock(x, y, z, class_2246.field_10086.method_9564());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\decoration\FlowerDecorationPlacer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */