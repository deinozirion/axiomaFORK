/*    */ package com.moulberry.axiom.block_maps;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2248;
/*    */ 
/*    */ 
/*    */ public class FlowerPotBlockMap
/*    */ {
/* 11 */   private static final Map<class_2248, class_2248> ASSOCIATED_POT_BLOCK_MAP = new HashMap<>();
/* 12 */   private static final Map<class_2248, class_2248> ASSOCIATED_FLOWER_BLOCK_MAP = new HashMap<>();
/*    */   static {
/* 14 */     process(class_2246.field_42734, class_2246.field_42741);
/* 15 */     process(class_2246.field_10394, class_2246.field_10468);
/* 16 */     process(class_2246.field_10217, class_2246.field_10192);
/* 17 */     process(class_2246.field_10575, class_2246.field_10577);
/* 18 */     process(class_2246.field_10276, class_2246.field_10304);
/* 19 */     process(class_2246.field_10385, class_2246.field_10564);
/* 20 */     process(class_2246.field_42727, class_2246.field_42742);
/* 21 */     process(class_2246.field_10160, class_2246.field_10076);
/* 22 */     process(class_2246.field_37544, class_2246.field_37560);
/* 23 */     process(class_2246.field_10112, class_2246.field_10128);
/* 24 */     process(class_2246.field_10182, class_2246.field_10354);
/* 25 */     process(class_2246.field_10449, class_2246.field_10151);
/* 26 */     process(class_2246.field_10086, class_2246.field_9981);
/* 27 */     process(class_2246.field_10226, class_2246.field_10162);
/* 28 */     process(class_2246.field_10573, class_2246.field_10365);
/* 29 */     process(class_2246.field_10270, class_2246.field_10598);
/* 30 */     process(class_2246.field_10048, class_2246.field_10249);
/* 31 */     process(class_2246.field_10156, class_2246.field_10400);
/* 32 */     process(class_2246.field_10315, class_2246.field_10061);
/* 33 */     process(class_2246.field_10554, class_2246.field_10074);
/* 34 */     process(class_2246.field_9995, class_2246.field_10358);
/* 35 */     process(class_2246.field_10548, class_2246.field_10273);
/* 36 */     process(class_2246.field_10606, class_2246.field_9998);
/* 37 */     process(class_2246.field_10559, class_2246.field_10138);
/* 38 */     process(class_2246.field_10251, class_2246.field_10324);
/* 39 */     process(class_2246.field_10428, class_2246.field_10487);
/* 40 */     process(class_2246.field_10029, class_2246.field_10018);
/* 41 */     process(class_2246.field_10211, class_2246.field_10586);
/* 42 */     process(class_2246.field_22121, class_2246.field_22424);
/* 43 */     process(class_2246.field_22114, class_2246.field_22425);
/* 44 */     process(class_2246.field_22125, class_2246.field_22426);
/* 45 */     process(class_2246.field_22116, class_2246.field_22427);
/* 46 */     process(class_2246.field_28678, class_2246.field_33918);
/* 47 */     process(class_2246.field_28679, class_2246.field_33919);
/*    */   }
/*    */   
/*    */   private static void process(class_2248 flowerBlock, class_2248 flowerPotBlock) {
/* 51 */     ASSOCIATED_POT_BLOCK_MAP.put(flowerBlock, flowerPotBlock);
/* 52 */     ASSOCIATED_FLOWER_BLOCK_MAP.put(flowerPotBlock, flowerBlock);
/*    */   }
/*    */   
/*    */   public static class_2248 getAssociatedPotBlock(class_2248 flowerBlock) {
/* 56 */     return ASSOCIATED_POT_BLOCK_MAP.get(flowerBlock);
/*    */   }
/*    */   
/*    */   public static class_2248 getAssociatedFlowerBlock(class_2248 flowerBlock) {
/* 60 */     return ASSOCIATED_FLOWER_BLOCK_MAP.get(flowerBlock);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\block_maps\FlowerPotBlockMap.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */