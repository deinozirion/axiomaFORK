/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3489;
/*     */ import net.minecraft.class_5455;
/*     */ import net.minecraft.class_7225;
/*     */ import net.minecraft.class_9275;
/*     */ import net.minecraft.class_9279;
/*     */ import net.minecraft.class_9280;
/*     */ import net.minecraft.class_9282;
/*     */ import net.minecraft.class_9290;
/*     */ import net.minecraft.class_9334;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ItemStackDataHelper
/*     */ {
/*     */   public static class_2520 save(class_1799 itemStack) {
/*  37 */     class_5455 class_5455 = (class_310.method_1551()).field_1724.method_56673();
/*  38 */     return itemStack.method_57375((class_7225.class_7874)class_5455);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public static class_1799 loadOrEmpty(class_2487 tag) {
/*  58 */     class_5455 class_5455 = (class_310.method_1551()).field_1724.method_56673();
/*  59 */     return (class_1799)Objects.requireNonNullElse(class_1799.method_57359((class_7225.class_7874)class_5455, tag), class_1799.field_8037);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setName(class_1799 itemStack, class_2561 name) {
/*  67 */     itemStack.method_57379(class_9334.field_50239, name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setLore(class_1799 itemStack, List<class_2561> lore) {
/*  75 */     itemStack.method_57379(class_9334.field_49632, new class_9290(lore));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean hasBlockStateTag(class_1799 itemStack) {
/*  87 */     if (itemStack.method_7960() || !(itemStack.method_7909() instanceof net.minecraft.class_1747)) {
/*  88 */       return false;
/*     */     }
/*     */ 
/*     */     
/*  92 */     return itemStack.method_57826(class_9334.field_49623);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_2680 updateBlockStateFromTag(class_2680 blockState, class_1799 itemStack) {
/* 100 */     if (itemStack.method_7960() || !(itemStack.method_7909() instanceof net.minecraft.class_1747)) {
/* 101 */       return blockState;
/*     */     }
/*     */ 
/*     */     
/* 105 */     class_9275 properties = (class_9275)itemStack.method_57824(class_9334.field_49623);
/* 106 */     if (properties == null) return blockState; 
/* 107 */     return properties.method_57415(blockState);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends Comparable<T>> class_2680 updateStateString(class_2680 blockState, class_2769<T> property, String string) {
/* 126 */     return property.method_11900(string).map(comparable -> (class_2680)blockState.method_11657(property, comparable)).orElse(blockState);
/*     */   }
/*     */   
/*     */   public static void setBlockStateTag(class_1799 itemStack, Map<String, String> map) {
/* 130 */     if (itemStack.method_7960() || !(itemStack.method_7909() instanceof net.minecraft.class_1747)) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 135 */     itemStack.method_57379(class_9334.field_49623, new class_9275(map));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static String getCustomBlockPlacer(class_1799 itemStack) {
/* 147 */     if (itemStack.method_7960()) {
/* 148 */       return null;
/*     */     }
/*     */ 
/*     */     
/* 152 */     class_9279 customData = (class_9279)itemStack.method_57824(class_9334.field_49628);
/* 153 */     if (customData == null) return null;
/*     */     
/* 155 */     class_2487 tag = customData.method_57463();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 161 */     class_2487 axiom = tag.method_10562("Axiom");
/* 162 */     if (axiom.method_33133()) return null;
/*     */     
/* 164 */     String customBlockPlacer = VersionUtilsNbt.helperCompoundTagGetStringOr(axiom, "CustomBlockPlacer", "");
/* 165 */     if (customBlockPlacer.isEmpty()) return null;
/*     */     
/* 167 */     return customBlockPlacer;
/*     */   }
/*     */   
/*     */   public static void setCustomBlockPlacer(@NotNull class_1799 itemStack, String customBlockPlacer) {
/* 171 */     if (itemStack.method_7960()) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 176 */     class_9279.method_57452(class_9334.field_49628, itemStack, tag -> {
/*     */           class_2487 axiom = new class_2487();
/*     */           axiom.method_10582("CustomBlockPlacer", customBlockPlacer);
/*     */           tag.method_10566("Axiom", (class_2520)axiom);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static class_2487 getEntityPlacer(class_1799 itemStack) {
/* 191 */     if (itemStack.method_7960()) {
/* 192 */       return null;
/*     */     }
/*     */ 
/*     */     
/* 196 */     class_9279 customData = (class_9279)itemStack.method_57824(class_9334.field_49628);
/* 197 */     if (customData == null) return null;
/*     */     
/* 199 */     class_2487 tag = customData.method_57463();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 205 */     class_2487 axiom = tag.method_10562("Axiom");
/* 206 */     if (axiom.method_33133()) return null;
/*     */     
/* 208 */     class_2487 entityPlacer = axiom.method_10562("EntityPlacer");
/* 209 */     if (entityPlacer.method_33133()) return null;
/*     */     
/* 211 */     return entityPlacer;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setEntityPlacer(class_1799 itemStack, class_2487 entityPlacer) {
/* 216 */     class_9279.method_57452(class_9334.field_49628, itemStack, tag -> {
/*     */           class_2487 axiom = new class_2487();
/*     */           axiom.method_10566("EntityPlacer", (class_2520)entityPlacer);
/*     */           tag.method_10566("Axiom", (class_2520)axiom);
/*     */         });
/* 221 */     itemStack.method_57379(class_9334.field_49641, Boolean.valueOf(true));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setCustomModelData(class_1799 itemStack, int customModelData) {
/* 232 */     itemStack.method_57379(class_9334.field_49637, new class_9280(List.of(Float.valueOf(customModelData)), List.of(), List.of(), List.of()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setHoverName(class_1799 itemStack, class_2561 component) {
/* 243 */     itemStack.method_57379(class_9334.field_49631, component);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean canBeDyed(class_1799 itemStack) {
/* 251 */     return (itemStack.method_57826(class_9334.field_49644) || itemStack.method_31573(class_3489.field_48803));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getDyeColor(class_1799 itemStack) {
/* 259 */     return class_9282.method_57470(itemStack, -6265536) & 0xFFFFFF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setDyeColor(class_1799 itemStack, int rgb) {
/* 269 */     boolean showInTooltip = true;
/* 270 */     class_9282 dyedColor = (class_9282)itemStack.method_57824(class_9334.field_49644);
/* 271 */     if (dyedColor != null) {
/* 272 */       showInTooltip = dyedColor.comp_2385();
/*     */     }
/* 274 */     itemStack.method_57379(class_9334.field_49644, new class_9282(rgb & 0xFFFFFF, showInTooltip));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\ItemStackDataHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */