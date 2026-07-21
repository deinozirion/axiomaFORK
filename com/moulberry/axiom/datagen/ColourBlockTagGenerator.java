/*    */ package com.moulberry.axiom.datagen;
/*    */ 
/*    */ import java.util.LinkedHashMap;
/*    */ import java.util.LinkedHashSet;
/*    */ import java.util.Map;
/*    */ import net.minecraft.class_1767;
/*    */ import net.minecraft.class_2215;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_6862;
/*    */ import net.minecraft.class_6880;
/*    */ import net.minecraft.class_7225;
/*    */ import net.minecraft.class_7923;
/*    */ import net.minecraft.class_7924;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ColourBlockTagGenerator
/*    */ {
/*    */   private static class_2248 get(class_2960 resourceLocation) {
/* 22 */     return (class_2248)((class_6880.class_6883)class_7923.field_41175.method_10223(resourceLocation).get()).comp_349();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void addTags(class_7225.class_7874 arg, AxiomTagCreator<class_2248> builderFunction) {
/* 29 */     Map<class_1767, LinkedHashSet<class_2248>> map = new LinkedHashMap<>();
/*    */     
/* 31 */     for (class_1767 dyeColor : class_1767.values()) {
/* 32 */       LinkedHashSet<class_2248> set = map.computeIfAbsent(dyeColor, k -> new LinkedHashSet());
/* 33 */       set.add(class_2215.method_9398(dyeColor));
/* 34 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_concrete_powder")));
/* 35 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_concrete")));
/* 36 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_bed")));
/* 37 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_stained_glass")));
/* 38 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_stained_glass_pane")));
/* 39 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_wool")));
/* 40 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_carpet")));
/* 41 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_terracotta")));
/* 42 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_banner")));
/* 43 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_wall_banner")));
/* 44 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_shulker_box")));
/* 45 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_glazed_terracotta")));
/* 46 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_candle")));
/* 47 */       set.add(get(class_2960.method_60655("minecraft", String.valueOf(dyeColor) + "_candle_cake")));
/*    */     } 
/*    */ 
/*    */     
/* 51 */     label70: for (class_2248 block : class_7923.field_41175) {
/* 52 */       for (LinkedHashSet<class_2248> value : map.values()) {
/* 53 */         if (value.contains(block))
/*    */           continue label70; 
/*    */       } 
/* 56 */       String path = block.method_40142().method_40237().method_29177().method_12832();
/* 57 */       if (path.contains("red_sand") || 
/* 58 */         path.contains("red_nether") || 
/* 59 */         path.equals("blue_ice") || 
/* 60 */         path.equals("pink_petals") || 
/* 61 */         block instanceof net.minecraft.class_2356 || 
/* 62 */         block instanceof net.minecraft.class_2362 || 
/* 63 */         block instanceof net.minecraft.class_2420 || 
/* 64 */         block instanceof net.minecraft.class_2381)
/* 65 */         continue;  for (class_1767 dyeColor : class_1767.values()) {
/* 66 */         String color = dyeColor.method_7792();
/* 67 */         if ((!color.equals("red") || !path.contains("powered")) && (
/* 68 */           !color.equals("red") || !path.contains("redstone")) && (
/* 69 */           !color.equals("lime") || !path.contains("slime")) && (
/* 70 */           !color.equals("black") || !path.contains("blackstone")) && (
/* 71 */           !color.equals("red") || !path.contains("weathered")) && 
/* 72 */           path.contains(color)) {
/* 73 */           throw new RuntimeException(String.valueOf(block) + " contains '" + String.valueOf(block) + "' are you sure it's not part of the color:" + String.valueOf(dyeColor) + " tag?");
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 78 */     AxiomTagAppender<class_2248> coloredBlocksBuilder = builderFunction.create(
/* 79 */         class_6862.method_40092(class_7924.field_41254, class_2960.method_60655("axiom", "colored_blocks")));
/*    */     
/* 81 */     for (Map.Entry<class_1767, LinkedHashSet<class_2248>> entry : map.entrySet()) {
/* 82 */       class_6862<class_2248> key = class_6862.method_40092(class_7924.field_41254, class_2960.method_60655("color", ((class_1767)entry.getKey()).method_7792()));
/* 83 */       AxiomTagAppender<class_2248> builder = builderFunction.create(key);
/* 84 */       for (class_2248 block : entry.getValue()) {
/* 85 */         builder.add(block);
/*    */       }
/*    */       
/* 88 */       coloredBlocksBuilder.addTag(key);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\datagen\ColourBlockTagGenerator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */