/*     */ package com.moulberry.axiom;
/*     */ 
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.hooks.MinecraftExt;
/*     */ import com.moulberry.axiom.hooks.ScreenRenderHook;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSpawnEntity;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.utils.ItemStackDataHelper;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1269;
/*     */ import net.minecraft.class_1661;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2586;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_4538;
/*     */ import net.minecraft.class_746;
/*     */ import net.minecraft.class_9334;
/*     */ 
/*     */ public class GeneralGameFeatures {
/*     */   public static final int CUSTOM_CREATIVE_TAB_COLOUR = 0;
/*     */   public static final int CUSTOM_CREATIVE_TAB_GRADIENT = 1;
/*  39 */   public static int lastOpenedCustomCreativeTab = -1;
/*     */   
/*     */   public static UserAction.ActionResult callAction(UserAction userAction, Object object) {
/*  42 */     if (EditorUI.isActive() || !AxiomClient.isAxiomActive()) {
/*  43 */       return UserAction.ActionResult.NOT_HANDLED;
/*     */     }
/*  45 */     if (userAction == UserAction.COPY) {
/*  46 */       class_239 hitResult = (class_310.method_1551()).field_1765;
/*  47 */       if (hitResult != null && hitResult.method_17783() == class_239.class_240.field_1332 && hitResult instanceof class_3965) { class_3965 blockHitResult = (class_3965)hitResult;
/*  48 */         if (tryAxiomPickBlock((class_310.method_1551()).field_1724, (class_1937)(class_310.method_1551()).field_1687, blockHitResult.method_17777(), true, true, true)) {
/*  49 */           return UserAction.ActionResult.USED_STOP;
/*     */         } }
/*     */     
/*     */     } 
/*  53 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */   public static class_1269 handleUseCustomItemOn(class_746 localPlayer, class_1268 interactionHand, class_3965 blockHitResult) {
/*     */     float yaw;
/*  57 */     class_1799 heldItem = localPlayer.method_5998(interactionHand);
/*     */     
/*  59 */     class_2487 entityPlacer = ItemStackDataHelper.getEntityPlacer(heldItem);
/*  60 */     if (entityPlacer == null) {
/*  61 */       return (class_1269)class_1269.field_5811;
/*     */     }
/*     */     
/*  64 */     class_2338 blockPos = blockHitResult.method_17777();
/*  65 */     class_2338 offset = blockPos.method_10093(blockHitResult.method_17780());
/*  66 */     class_243 spawnPosition = class_243.method_24953((class_2382)offset);
/*     */     
/*  68 */     class_243 eyePosition = localPlayer.method_33571();
/*  69 */     double dx = eyePosition.field_1352 - spawnPosition.field_1352;
/*  70 */     double dz = eyePosition.field_1350 - spawnPosition.field_1350;
/*     */ 
/*     */     
/*  73 */     if (dx * dx + dz * dz < 0.25D) {
/*  74 */       yaw = localPlayer.method_36454() + 180.0F;
/*     */     } else {
/*  76 */       yaw = (float)class_3532.method_15338(Math.toDegrees(Math.atan2(dz, dx)) - 90.0D);
/*     */     } 
/*     */     
/*  79 */     if (localPlayer.method_5715()) {
/*  80 */       yaw = Math.round(yaw);
/*     */     } else {
/*  82 */       yaw = (Math.round(yaw / 90.0F) * 90);
/*     */     } 
/*     */     
/*  85 */     (new AxiomServerboundSpawnEntity(List.of(new AxiomServerboundSpawnEntity.SpawnEntry(
/*  86 */             UUID.randomUUID(), spawnPosition, yaw, 0.0F, null, entityPlacer)))).send();
/*  87 */     return (class_1269)class_1269.field_5812;
/*     */   }
/*     */   
/*     */   public static boolean tryAxiomPickBlock(class_746 player, class_1937 level, class_2338 blockPos, boolean force, boolean includeData, boolean exactState) {
/*  91 */     if (!AxiomClient.isAxiomActive() || player == null || level == null) {
/*  92 */       return false;
/*     */     }
/*     */     
/*  95 */     if (!player.method_56992()) {
/*  96 */       return false;
/*     */     }
/*     */     
/*  99 */     class_2680 blockState = level.method_8320(blockPos);
/* 100 */     if (blockState.method_26215()) {
/* 101 */       return false;
/*     */     }
/*     */     
/* 104 */     CustomBlockState customBlockState = ServerCustomBlocks.getCustomStateFor(blockState);
/* 105 */     class_1799 customPickBlockState = (customBlockState == null) ? null : customBlockState.getCustomBlock().axiom$customPickBlockStack();
/*     */     
/* 107 */     boolean autoSwapToOtherHotbarWithItem = Axiom.configuration.contextMenu.autoSwapToOtherHotbarWithItem;
/* 108 */     boolean shouldCustomPickBecauseOfCustomBlock = (customPickBlockState != null && !customBlockState.getCustomBlock().sendServerPickBlockIfPossible());
/* 109 */     boolean shouldCustomPick = (force || shouldCustomPickBecauseOfCustomBlock || (!player.method_56093(blockPos, 0.5D) && Axiom.configuration.capabilities.infiniteReach));
/*     */     
/* 111 */     if (!autoSwapToOtherHotbarWithItem && !shouldCustomPick) {
/* 112 */       return false;
/*     */     }
/*     */     
/* 115 */     class_1799 itemStack = customPickBlockState;
/* 116 */     if (itemStack == null) {
/*     */       
/* 118 */       itemStack = blockState.method_65171((class_4538)level, blockPos, true);
/*     */ 
/*     */ 
/*     */       
/* 122 */       if (customBlockState != null) {
/* 123 */         ItemStackDataHelper.setCustomBlockPlacer(itemStack, customBlockState.getCustomBlock().axiom$getResourceLocation().toString());
/*     */       }
/*     */     } 
/*     */     
/* 127 */     if (itemStack.method_7960()) {
/* 128 */       return true;
/*     */     }
/*     */ 
/*     */     
/* 132 */     if (includeData && blockState.method_31709()) {
/* 133 */       class_2586 blockEntity = level.method_8321(blockPos);
/* 134 */       if (blockEntity != null) {
/* 135 */         ((MinecraftExt)class_310.method_1551()).axiom$addCustomNbtData(itemStack, blockEntity, level.method_30349());
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 140 */     if (exactState && !blockState.method_28501().isEmpty()) {
/* 141 */       Map<String, String> properties = new HashMap<>();
/*     */       
/* 143 */       for (class_2769<?> property : (Iterable<class_2769<?>>)blockState.method_28501()) {
/* 144 */         properties.put(property.method_11899(), serialize(blockState, property));
/*     */       }
/*     */       
/* 147 */       ItemStackDataHelper.setBlockStateTag(itemStack, properties);
/*     */ 
/*     */       
/* 150 */       itemStack.method_57379(class_9334.field_49641, Boolean.valueOf(true));
/*     */     } 
/*     */ 
/*     */     
/* 154 */     if (autoSwapToOtherHotbarWithItem && AxiomClient.hasPermission(AxiomPermission.PLAYER_HOTBAR)) {
/* 155 */       int matchingHotbar = HotbarManager.findHotbarWithMatchingItem(itemStack);
/* 156 */       if (matchingHotbar >= 0) {
/* 157 */         ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Switched to hotbar " + matchingHotbar + 1));
/* 158 */         HotbarManager.setActiveHotbarIndex(matchingHotbar);
/*     */         
/* 160 */         class_1661 class_1661 = player.method_31548();
/* 161 */         int i = class_1661.method_7395(itemStack);
/* 162 */         if (i != -1 && class_1661.method_7380(i)) {
/* 163 */           class_1661.method_61496(i);
/*     */         }
/* 165 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 169 */     if (!shouldCustomPick) {
/* 170 */       return false;
/*     */     }
/*     */     
/* 173 */     class_1661 inventory = player.method_31548();
/* 174 */     int matching = inventory.method_7395(itemStack);
/* 175 */     if (matching != -1) {
/* 176 */       if (class_1661.method_7380(matching)) {
/* 177 */         inventory.method_61496(matching);
/*     */       } else {
/* 179 */         inventory.method_7365(matching);
/* 180 */         (class_310.method_1551()).field_1761.method_2909(inventory.method_5438(matching), 9 + matching);
/* 181 */         (class_310.method_1551()).field_1761.method_2909(player.method_5998(class_1268.field_5808), 36 + inventory.field_7545);
/*     */       } 
/*     */     } else {
/*     */       
/* 185 */       inventory.method_65126(itemStack);
/* 186 */       (class_310.method_1551()).field_1761.method_2909(player.method_5998(class_1268.field_5808), 36 + inventory.field_7545);
/*     */     } 
/*     */     
/* 189 */     return true;
/*     */   }
/*     */   
/*     */   private static <T extends Comparable<T>> String serialize(class_2680 blockState, class_2769<T> property) {
/* 193 */     Comparable comparable = blockState.method_11654(property);
/* 194 */     return property.method_11901(comparable);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\GeneralGameFeatures.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */