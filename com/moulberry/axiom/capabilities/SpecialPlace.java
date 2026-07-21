/*     */ package com.moulberry.axiom.capabilities;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSetBlock;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.utils.ChatUtils;
/*     */ import com.moulberry.axiom.utils.ItemStackDataHelper;
/*     */ import java.util.HashSet;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1269;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_1747;
/*     */ import net.minecraft.class_1750;
/*     */ import net.minecraft.class_1792;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1802;
/*     */ import net.minecraft.class_1838;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2498;
/*     */ import net.minecraft.class_2596;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2846;
/*     */ import net.minecraft.class_2885;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3419;
/*     */ import net.minecraft.class_3726;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_7202;
/*     */ import net.minecraft.class_746;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SpecialPlace
/*     */ {
/*     */   private static boolean usedForcePlace = false;
/*     */   private static boolean usedCustomShapeUpdate = false;
/*     */   private static boolean usedCustomPlacement = false;
/*     */   private static boolean usedSkipInteraction = false;
/*     */   private static boolean isCollectingBlockChanges = false;
/*     */   private static boolean isDoingUseWithoutItemChanges = false;
/*     */   private static boolean hadPredictedBlockChanges = false;
/*  66 */   private static final Map<class_2338, class_2680> collectedBlockChanges = new LinkedHashMap<>();
/*  67 */   private static final Map<class_2338, class_2680> collectedBlockChangesUseWithoutItem = new LinkedHashMap<>();
/*  68 */   private static final Set<class_2338> preventUpdatesAt = new HashSet<>();
/*     */   
/*     */   private static void reset() {
/*  71 */     usedForcePlace = false;
/*  72 */     usedCustomShapeUpdate = false;
/*  73 */     usedCustomPlacement = false;
/*  74 */     usedSkipInteraction = false;
/*  75 */     isCollectingBlockChanges = false;
/*  76 */     isDoingUseWithoutItemChanges = false;
/*  77 */     hadPredictedBlockChanges = false;
/*  78 */     collectedBlockChanges.clear();
/*  79 */     collectedBlockChangesUseWithoutItem.clear();
/*  80 */     preventUpdatesAt.clear();
/*     */   } public static class_1269 performUseItemOn(class_746 localPlayer, class_1268 interactionHand, class_3965 blockHitResult, NormalUseItemOn normalUseItemOn) {
/*     */     class_1269 normalResult;
/*     */     class_1269.class_9860 class_9860;
/*     */     int sequence;
/*  85 */     class_638 level = (class_310.method_1551()).field_1687;
/*  86 */     if (level == null) return (class_1269)class_1269.field_5811; 
/*  87 */     if (!AxiomClient.isAxiomActive()) return (class_1269)class_1269.field_5811; 
/*  88 */     if (!AxiomClient.hasPermission(AxiomPermission.BUILD_PLACE)) return (class_1269)class_1269.field_5811;
/*     */     
/*  90 */     boolean forceBecauseOfInfiniteReach = false;
/*  91 */     if (Capability.INFINITE_REACH.isEnabled()) {
/*  92 */       double hitDistance = blockHitResult.method_17784().method_1022(localPlayer.method_33571());
/*  93 */       forceBecauseOfInfiniteReach = (hitDistance > localPlayer.method_55754());
/*     */     } 
/*     */     
/*  96 */     boolean noUpdates = Capability.NO_UPDATES.isEnabled();
/*  97 */     boolean forcePlace = Capability.FORCE_PLACE.isEnabled();
/*  98 */     boolean forceBecauseOfSymmetry = BuildSymmetry.isActive();
/*     */     
/* 100 */     class_2680 placingOnBlockState = level.method_8320(blockHitResult.method_17777());
/*     */     
/* 102 */     boolean forceBecauseOfLiquidPlace = false;
/*     */     
/* 104 */     boolean replaceClickedBlockState = placingOnBlockState.method_45474();
/*     */     
/* 106 */     if (Axiom.configuration.blockAttributes.makeFluidHitboxesSolid && placingOnBlockState.method_26204() instanceof net.minecraft.class_2404) {
/* 107 */       forceBecauseOfLiquidPlace = true;
/* 108 */       replaceClickedBlockState = false;
/*     */     } 
/*     */     
/* 111 */     class_2338 clickedPos = null;
/* 112 */     if (replaceClickedBlockState) {
/* 113 */       clickedPos = blockHitResult.method_17777();
/* 114 */     } else if (level.method_8320(blockHitResult.method_17777().method_10093(blockHitResult.method_17780())).method_45474()) {
/* 115 */       clickedPos = blockHitResult.method_17777().method_10093(blockHitResult.method_17780());
/*     */     } 
/*     */     
/* 118 */     if (noUpdates || forceBecauseOfInfiniteReach || forceBecauseOfLiquidPlace) {
/* 119 */       class_1792 inHand = localPlayer.method_5998(interactionHand).method_7909();
/* 120 */       if (inHand == class_1802.field_8705 || inHand == class_1802.field_8187) {
/* 121 */         if (clickedPos == null) return (class_1269)class_1269.field_5814;
/*     */         
/* 123 */         int reasons = 0;
/* 124 */         if (noUpdates) reasons |= 0x8; 
/* 125 */         if (forceBecauseOfInfiniteReach) reasons |= 0x40; 
/* 126 */         if (forceBecauseOfLiquidPlace) reasons |= 0x200;
/*     */         
/* 128 */         class_2248 placedBlock = (inHand == class_1802.field_8705) ? class_2246.field_10382 : class_2246.field_10164;
/* 129 */         Map<class_2338, class_2680> changes = Map.of(clickedPos, placedBlock.method_9564());
/* 130 */         (new AxiomServerboundSetBlock(changes, !noUpdates, reasons, false, blockHitResult, interactionHand, -1)).send();
/* 131 */         localPlayer.method_6104(interactionHand);
/* 132 */         return (class_1269)class_1269.field_21466;
/*     */       } 
/*     */     } 
/*     */     
/* 136 */     if (!noUpdates && !forceBecauseOfSymmetry && !forcePlace && !forceBecauseOfLiquidPlace && !forceBecauseOfInfiniteReach && !Axiom.configuration.blockAttributes.preventInteractions && ServerCustomBlocks.customBlockMap
/*     */ 
/*     */       
/* 139 */       .isEmpty()) {
/* 140 */       return (class_1269)class_1269.field_5811;
/*     */     }
/*     */     
/* 143 */     if (forceBecauseOfLiquidPlace) {
/* 144 */       if (clickedPos == null) {
/* 145 */         return (class_1269)class_1269.field_5814;
/*     */       }
/* 147 */       class_2350 dir = blockHitResult.method_17780();
/* 148 */       blockHitResult = new class_3965(class_243.method_24953((class_2382)clickedPos), dir, clickedPos, true);
/*     */     } 
/*     */     
/* 151 */     if (isCollectingBlockChanges) throw new FaultyImplementationError("Already collecting block changes - was something called async?");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 156 */     reset();
/*     */     
/* 158 */     class_1799 itemStack = localPlayer.method_5998(interactionHand);
/* 159 */     class_7202 blockStatePredictionHandler = level.method_41925().method_41937(); 
/* 160 */     try { isCollectingBlockChanges = true;
/* 161 */       normalResult = performUseItemOn(localPlayer, interactionHand, blockHitResult, normalUseItemOn, forcePlace, itemStack, clickedPos, level);
/* 162 */       if (isDoingUseWithoutItemChanges) {
/* 163 */         Axiom.LOGGER.warn("isDoingUseWithoutItemChanges was true after processing. Bug with MixinBlockStateBase#useWithoutItemXYZ?");
/* 164 */         finishDoingUseWithoutItem((class_1937)level);
/*     */       } 
/* 166 */       isCollectingBlockChanges = false;
/*     */       
/* 168 */       sequence = blockStatePredictionHandler.method_41942();
/* 169 */       if (blockStatePredictionHandler != null) blockStatePredictionHandler.close();  } catch (Throwable throwable) { if (blockStatePredictionHandler != null)
/*     */         try { blockStatePredictionHandler.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/* 171 */      if (!normalResult.method_23665()) {
/* 172 */       if (normalResult == class_1269.field_5811 && (
/* 173 */         usedSkipInteraction || usedCustomShapeUpdate || usedCustomPlacement || ItemStackDataHelper.getCustomBlockPlacer(itemStack) != null)) {
/* 174 */         class_9860 = class_1269.field_21466;
/*     */       }
/*     */       
/* 177 */       if (hadPredictedBlockChanges) {
/* 178 */         level.method_41925().method_41938(sequence, level);
/*     */       }
/* 180 */       reset();
/* 181 */       return (class_1269)class_9860;
/*     */     } 
/*     */     
/* 184 */     if (usedForcePlace || usedCustomShapeUpdate || usedCustomPlacement || usedSkipInteraction || (noUpdates && 
/* 185 */       !collectedBlockChanges.isEmpty()) || forceBecauseOfInfiniteReach || forceBecauseOfSymmetry || forceBecauseOfLiquidPlace) {
/*     */       
/* 187 */       if (!collectedBlockChanges.isEmpty()) {
/* 188 */         int reasons = calculateReason(noUpdates, forceBecauseOfInfiniteReach, forceBecauseOfSymmetry, forceBecauseOfLiquidPlace);
/*     */         
/* 190 */         sendCollectedBlockChanges(reasons, false, blockHitResult, interactionHand, sequence);
/*     */         
/* 192 */         reset();
/* 193 */         return (class_1269)class_9860;
/*     */       } 
/* 195 */       if (hadPredictedBlockChanges) {
/* 196 */         level.method_41925().method_41938(sequence, level);
/*     */       }
/* 198 */       return (class_1269)class_1269.field_21466;
/*     */     } 
/* 200 */     reset();
/* 201 */     class_310.method_1551().method_1562().method_52787((class_2596)new class_2885(interactionHand, blockHitResult, sequence));
/* 202 */     return (class_1269)class_9860;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int calculateReason(boolean noUpdates, boolean forceBecauseOfInfiniteReach, boolean forceBecauseOfSymmetry, boolean forceBecauseOfLiquidPlace) {
/* 207 */     int reasons = 0;
/* 208 */     if (usedForcePlace) reasons |= 0x4; 
/* 209 */     if (usedCustomShapeUpdate) reasons |= 0x10; 
/* 210 */     if (usedCustomPlacement) reasons |= 0x20; 
/* 211 */     if (noUpdates) reasons |= 0x8; 
/* 212 */     if (forceBecauseOfInfiniteReach) reasons |= 0x40; 
/* 213 */     if (forceBecauseOfSymmetry) reasons |= 0x100; 
/* 214 */     if (forceBecauseOfLiquidPlace) reasons |= 0x200; 
/* 215 */     if (usedSkipInteraction) reasons |= 0x400; 
/* 216 */     return reasons;
/*     */   }
/*     */   
/*     */   private static class_1269 performUseItemOn(class_746 localPlayer, class_1268 interactionHand, class_3965 blockHitResult, NormalUseItemOn normalUseItemOn, boolean forcePlace, class_1799 itemStack, class_2338 clickedPos, class_638 level) {
/* 220 */     if (forcePlace) { class_1792 class_1792 = itemStack.method_7909(); if (class_1792 instanceof class_1747) { class_1747 blockItem = (class_1747)class_1792; if (ItemStackDataHelper.hasBlockStateTag(itemStack)) {
/* 221 */           if (clickedPos == null) {
/* 222 */             return (class_1269)class_1269.field_5814;
/*     */           }
/* 224 */           usedForcePlace = true;
/*     */           
/* 226 */           class_2680 blockState = blockItem.method_7711().method_9564();
/* 227 */           blockState = ItemStackDataHelper.updateBlockStateFromTag(blockState, itemStack);
/*     */           
/* 229 */           class_2498 soundType = blockState.method_26231();
/* 230 */           level.method_45446(clickedPos, soundType.method_10598(), class_3419.field_15245, (soundType
/* 231 */               .method_10597() + 1.0F) / 2.0F, soundType.method_10599() * 0.8F, false);
/* 232 */           level.method_8652(clickedPos, blockState, 2);
/* 233 */           localPlayer.method_6104(interactionHand);
/* 234 */           return (class_1269)class_1269.field_21466;
/*     */         }  }
/*     */        }
/* 237 */      if (!(itemStack.method_7909() instanceof class_1747)) {
/* 238 */       String customBlockPlacer = ItemStackDataHelper.getCustomBlockPlacer(itemStack);
/* 239 */       if (customBlockPlacer != null) {
/* 240 */         if (clickedPos == null) {
/* 241 */           return (class_1269)class_1269.field_5814;
/*     */         }
/* 243 */         usedCustomPlacement = true;
/*     */         
/* 245 */         class_1750 blockPlaceContext = new class_1750(new class_1838((class_1657)localPlayer, interactionHand, blockHitResult));
/* 246 */         class_2680 placed = doCustomPlacement(customBlockPlacer, blockPlaceContext);
/*     */         
/* 248 */         if (placed == null) {
/* 249 */           return (class_1269)class_1269.field_5814;
/*     */         }
/*     */         
/* 252 */         blockPlaceContext.method_8045().method_8652(clickedPos, placed, 11);
/* 253 */         class_2498 soundType = placed.method_26231();
/* 254 */         level.method_45446(clickedPos, soundType.method_10598(), class_3419.field_15245, (soundType
/* 255 */             .method_10597() + 1.0F) / 2.0F, soundType.method_10599() * 0.8F, false);
/* 256 */         localPlayer.method_6104(interactionHand);
/* 257 */         return (class_1269)class_1269.field_21466;
/*     */       } 
/*     */     } 
/*     */     
/* 261 */     return normalUseItemOn.performUseItemOn(localPlayer, interactionHand, blockHitResult);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static class_2680 doCustomPlacement(String customBlockPlacer, class_1750 blockPlaceContext) {
/* 266 */     CustomBlock customBlock = ServerCustomBlocks.getCustomBlock(class_2960.method_60654(customBlockPlacer));
/* 267 */     if (customBlock == null) {
/* 268 */       ChatUtils.error("Unknown custom block: " + customBlockPlacer);
/* 269 */       return null;
/*     */     } 
/*     */     
/* 272 */     CustomBlockState placedState = customBlock.getCustomStateForPlacement(blockPlaceContext, Capability.FORCE_PLACE.isEnabled());
/* 273 */     class_2680 vanillaState = (placedState == null) ? null : placedState.getVanillaState();
/*     */     
/* 275 */     if (vanillaState == null) {
/* 276 */       return null;
/*     */     }
/*     */     
/* 279 */     if (!Capability.FORCE_PLACE.isEnabled()) {
/* 280 */       class_3726 collisionContext = (blockPlaceContext.method_8036() == null) ? class_3726.method_16194() : class_3726.method_16195((class_1297)blockPlaceContext.method_8036());
/* 281 */       if (!blockPlaceContext.method_8045().method_8628(vanillaState, blockPlaceContext.method_8037(), collisionContext)) {
/* 282 */         return null;
/*     */       }
/*     */     } 
/*     */     
/* 286 */     return vanillaState;
/*     */   } public static boolean destroyBlock(class_638 level, class_2338 blockPos, class_2350 direction, NormalDestroyBlock normalDestroyBlock) {
/*     */     boolean normalResult;
/*     */     int sequence;
/* 290 */     if (!AxiomClient.isAxiomActive()) return false;
/*     */     
/* 292 */     class_2680 destroyedBlockState = level.method_8320(blockPos);
/* 293 */     if (destroyedBlockState.method_26204() instanceof net.minecraft.class_2404) {
/* 294 */       reset();
/* 295 */       collectedBlockChanges.put(blockPos, class_2246.field_10124.method_9564());
/*     */       
/* 297 */       class_3965 blockHitResult = (class_3965)(class_310.method_1551()).field_1765;
/* 298 */       sendCollectedBlockChanges(512, true, blockHitResult, class_1268.field_5808, -1);
/*     */ 
/*     */       
/* 301 */       level.method_31595(blockPos, destroyedBlockState);
/*     */       
/* 303 */       reset();
/* 304 */       return true;
/*     */     } 
/*     */     
/* 307 */     boolean forceBecauseOfInfiniteReach = false;
/* 308 */     if (Capability.INFINITE_REACH.isEnabled()) {
/* 309 */       class_239 hitResult = (class_310.method_1551()).field_1765;
/* 310 */       class_746 localPlayer = (class_310.method_1551()).field_1724;
/* 311 */       double hitDistance = hitResult.method_17784().method_1022(localPlayer.method_33571());
/* 312 */       forceBecauseOfInfiniteReach = (hitDistance > localPlayer.method_55754());
/*     */     } 
/*     */     
/* 315 */     boolean noUpdates = Capability.NO_UPDATES.isEnabled();
/* 316 */     boolean forceBecauseOfSymmetry = BuildSymmetry.isActive();
/*     */     
/* 318 */     if (!noUpdates && !forceBecauseOfSymmetry && !forceBecauseOfInfiniteReach && ServerCustomBlocks.customBlockMap
/* 319 */       .isEmpty()) {
/* 320 */       return false;
/*     */     }
/*     */     
/* 323 */     if (isCollectingBlockChanges) throw new FaultyImplementationError("Already collecting block changes - was something called async?");
/*     */ 
/*     */ 
/*     */     
/* 327 */     reset();
/*     */ 
/*     */     
/* 330 */     class_7202 blockStatePredictionHandler = level.method_41925().method_41937(); 
/* 331 */     try { isCollectingBlockChanges = true;
/* 332 */       normalResult = normalDestroyBlock.destroyBlock(blockPos);
/* 333 */       isCollectingBlockChanges = false;
/*     */       
/* 335 */       sequence = blockStatePredictionHandler.method_41942();
/* 336 */       if (blockStatePredictionHandler != null) blockStatePredictionHandler.close();  } catch (Throwable throwable) { if (blockStatePredictionHandler != null)
/*     */         try { blockStatePredictionHandler.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/* 338 */      if (!normalResult) {
/* 339 */       if (usedSkipInteraction || usedCustomShapeUpdate || usedCustomPlacement) {
/* 340 */         normalResult = true;
/*     */       }
/* 342 */       if (hadPredictedBlockChanges) {
/* 343 */         level.method_41925().method_41938(sequence, level);
/*     */       }
/* 345 */       reset();
/* 346 */       return normalResult;
/*     */     } 
/*     */     
/* 349 */     collectedBlockChanges.entrySet().removeIf(entry -> ((class_2338)entry.getKey()).equals(blockPos) ? false : (
/*     */         
/* 351 */         (!((class_2680)entry.getValue()).method_26215() && !((class_2680)entry.getValue()).method_51176())));
/*     */ 
/*     */     
/* 354 */     if (usedCustomShapeUpdate || (noUpdates && !collectedBlockChanges.isEmpty()) || forceBecauseOfInfiniteReach || forceBecauseOfSymmetry) {
/* 355 */       if (!collectedBlockChanges.isEmpty()) {
/* 356 */         class_3965 blockHitResult = (class_3965)(class_310.method_1551()).field_1765;
/*     */         
/* 358 */         int reasons = calculateReason(noUpdates, forceBecauseOfInfiniteReach, forceBecauseOfSymmetry, false);
/* 359 */         sendCollectedBlockChanges(reasons, true, blockHitResult, class_1268.field_5808, sequence);
/*     */         
/* 361 */         reset();
/* 362 */         return true;
/*     */       } 
/* 364 */       if (hadPredictedBlockChanges) {
/* 365 */         level.method_41925().method_41938(sequence, level);
/*     */       }
/* 367 */       reset();
/* 368 */       return true;
/*     */     } 
/* 370 */     reset();
/* 371 */     class_310.method_1551().method_1562().method_52787((class_2596)new class_2846(class_2846.class_2847.field_12968, blockPos, direction, sequence));
/*     */     
/* 373 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void sendCollectedBlockChanges(int reasons, boolean breaking, class_3965 blockHitResult, class_1268 hand, int sequence) {
/* 379 */     Map<class_2338, class_2680> changes = BuildSymmetry.applySymmetry(collectedBlockChanges);
/*     */     
/* 381 */     boolean updateNeighbors = !Capability.NO_UPDATES.isEnabled();
/* 382 */     (new AxiomServerboundSetBlock(changes, updateNeighbors, preventUpdatesAt, reasons, breaking, blockHitResult, hand, sequence))
/* 383 */       .send();
/*     */   }
/*     */   
/*     */   public static boolean isSpecialPlacing(class_1922 blockGetter) {
/* 387 */     return (AxiomClient.isAxiomActive() && isCollectingBlockChanges && blockGetter instanceof class_638);
/*     */   }
/*     */   
/*     */   public static boolean isForcePlacing(class_1922 blockGetter) {
/* 391 */     if (isSpecialPlacing(blockGetter) && Capability.FORCE_PLACE.isEnabled()) {
/* 392 */       usedForcePlace = true;
/* 393 */       return true;
/*     */     } 
/* 395 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean isCancellingUpdates(class_1922 blockGetter) {
/* 399 */     return (isSpecialPlacing(blockGetter) && Capability.NO_UPDATES.isEnabled());
/*     */   }
/*     */   
/*     */   public static void markCustomShapeUpdated(class_1922 blockGetter, class_2338 blockPos) {
/* 403 */     if (isSpecialPlacing(blockGetter)) {
/* 404 */       usedCustomShapeUpdate = true;
/* 405 */       preventUpdatesAt.add(blockPos);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void markCustomPlacement(class_1922 blockGetter) {
/* 410 */     if (isSpecialPlacing(blockGetter)) {
/* 411 */       usedCustomPlacement = true;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void markPreventedDefaultInteraction(class_1922 blockGetter) {
/* 416 */     if (isSpecialPlacing(blockGetter)) {
/* 417 */       usedSkipInteraction = true;
/*     */     }
/* 419 */     collectedBlockChangesUseWithoutItem.clear();
/*     */   }
/*     */   
/*     */   public static boolean isUseWithoutItemCancellable(class_1922 blockGetter) {
/* 423 */     return (isSpecialPlacing(blockGetter) && (Axiom.configuration.blockAttributes.preventInteractions || !ServerCustomBlocks.customBlockMap.isEmpty()));
/*     */   }
/*     */   
/*     */   public static boolean isDoingUseWithoutItemChanges(class_1922 blockGetter) {
/* 427 */     return (isDoingUseWithoutItemChanges && isSpecialPlacing(blockGetter));
/*     */   }
/*     */   
/*     */   public static void startDoingUseWithoutItem() {
/* 431 */     if (isDoingUseWithoutItemChanges) {
/* 432 */       Axiom.LOGGER.warn("startDoingUseWithoutItem() called when isDoingUseWithoutItemChanges was already true. Bug with MixinBlockStateBase#useWithoutItemXYZ?");
/*     */     }
/* 434 */     isDoingUseWithoutItemChanges = true;
/*     */   }
/*     */   
/*     */   public static void finishDoingUseWithoutItem(class_1937 level) {
/* 438 */     if (isDoingUseWithoutItemChanges) {
/* 439 */       isDoingUseWithoutItemChanges = false;
/* 440 */       for (Map.Entry<class_2338, class_2680> entry : collectedBlockChangesUseWithoutItem.entrySet()) {
/* 441 */         tryCollectBlockChange(level, entry.getKey(), entry.getValue());
/*     */       }
/* 443 */       collectedBlockChangesUseWithoutItem.clear();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void tryCollectBlockChange(class_1937 level, class_2338 blockPos, class_2680 blockState) {
/* 448 */     if (!isCollectingBlockChanges)
/* 449 */       return;  if (level.method_31606(blockPos))
/* 450 */       return;  if (level.method_8320(blockPos) == blockState)
/* 451 */       return;  hadPredictedBlockChanges = true;
/* 452 */     if (isDoingUseWithoutItemChanges) {
/* 453 */       collectedBlockChangesUseWithoutItem.put(blockPos, blockState);
/*     */     } else {
/* 455 */       collectedBlockChanges.put(blockPos, blockState);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static interface NormalUseItemOn {
/*     */     class_1269 performUseItemOn(class_746 param1class_746, class_1268 param1class_1268, class_3965 param1class_3965);
/*     */   }
/*     */   
/*     */   public static interface NormalDestroyBlock {
/*     */     boolean destroyBlock(class_2338 param1class_2338);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\capabilities\SpecialPlace.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */