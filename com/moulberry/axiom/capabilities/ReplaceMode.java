/*     */ package com.moulberry.axiom.capabilities;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.block_maps.FamilyMap;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.hooks.MinecraftExt;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSetBlock;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.restrictions.ClientRestrictions;
/*     */ import com.moulberry.axiom.utils.AxiomVertexFormats;
/*     */ import com.moulberry.axiom.utils.ItemStackDataHelper;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_1059;
/*     */ import net.minecraft.class_1060;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1269;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_1747;
/*     */ import net.minecraft.class_1750;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1802;
/*     */ import net.minecraft.class_1920;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2464;
/*     */ import net.minecraft.class_247;
/*     */ import net.minecraft.class_2498;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_259;
/*     */ import net.minecraft.class_265;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2682;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3419;
/*     */ import net.minecraft.class_3726;
/*     */ import net.minecraft.class_3959;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4588;
/*     */ import net.minecraft.class_4597;
/*     */ import net.minecraft.class_4608;
/*     */ import net.minecraft.class_5819;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_7202;
/*     */ import net.minecraft.class_746;
/*     */ import net.minecraft.class_776;
/*     */ 
/*     */ public class ReplaceMode {
/*  68 */   public static class_243 lastView = null;
/*     */   
/*     */   public static class_1269 performUseItemOn(class_746 localPlayer, class_1268 interactionHand, class_3965 blockHitResult) {
/*  71 */     class_638 level = (class_310.method_1551()).field_1687;
/*  72 */     if (level == null) return (class_1269)class_1269.field_5811;
/*     */     
/*  74 */     if (AxiomClient.isAxiomActive() && Capability.REPLACE_MODE.isEnabled()) {
/*  75 */       class_1799 itemStack = localPlayer.method_5998(interactionHand);
/*     */       
/*  77 */       boolean isBucket = (itemStack.method_7909() == class_1802.field_8705 || itemStack.method_7909() == class_1802.field_8187);
/*  78 */       if (itemStack.method_7909() instanceof class_1747 || isBucket) {
/*  79 */         class_1269.class_9860 class_9860; float range = (float)localPlayer.method_55754();
/*  80 */         int infiniteReachLimit = ClientRestrictions.getInfiniteReachLimit();
/*  81 */         if (Capability.INFINITE_REACH.isEnabled() && infiniteReachLimit > range) {
/*  82 */           range = infiniteReachLimit;
/*     */         }
/*     */         
/*  85 */         Map<class_2338, class_2680> changedBlocks = new HashMap<>();
/*  86 */         class_1269 highestResult = (blockHitResult.method_17783() == class_239.class_240.field_1332) ? (class_1269)class_1269.field_21466 : (class_1269)class_1269.field_5811;
/*     */         
/*  88 */         for (int i = 0; i < 100; i++) {
/*  89 */           class_3965 hitResult; class_243 eye = localPlayer.method_5836(i / 100.0F);
/*  90 */           class_243 view = lastView.method_35590(localPlayer.method_5828(1.0F), (i / 100.0F));
/*     */ 
/*     */           
/*  93 */           if (Capability.INFINITE_REACH.isEnabled() && infiniteReachLimit < 0) {
/*  94 */             RayCaster.RaycastResult result = RayCaster.raycast((class_1937)level, eye, view, false, isBucket);
/*     */             
/*  96 */             if (result != null) {
/*  97 */               hitResult = new class_3965(result.getLocation(), result.direction(), result.blockPos(), false);
/*     */             } else {
/*     */               continue;
/*     */             } 
/*     */           } else {
/* 102 */             class_243 end = eye.method_1031(view.field_1352 * range, view.field_1351 * range, view.field_1350 * range);
/* 103 */             hitResult = level.method_17742(new class_3959(eye, end, class_3959.class_3960.field_17559, isBucket ? class_3959.class_242.field_1347 : class_3959.class_242.field_1348, (class_1297)localPlayer));
/*     */           } 
/*     */           
/* 106 */           if (hitResult.method_17783() == class_239.class_240.field_1332 && 
/* 107 */             !changedBlocks.containsKey(hitResult.method_17777())) {
/*     */             
/* 109 */             ((MinecraftExt)class_310.method_1551()).axiom$setRightClickDelay(0);
/*     */             
/* 111 */             class_1269 result = performAction(localPlayer, interactionHand, hitResult, level, itemStack, changedBlocks);
/* 112 */             if (highestResult == class_1269.field_5811) {
/* 113 */               highestResult = result;
/* 114 */             } else if (highestResult == class_1269.field_21466 && result == class_1269.field_5812) {
/* 115 */               class_9860 = class_1269.field_5812;
/*     */             } 
/*     */           } 
/*     */           continue;
/*     */         } 
/* 120 */         if (changedBlocks.isEmpty()) return (class_1269)class_9860;
/*     */ 
/*     */         
/* 123 */         changedBlocks = BuildSymmetry.applySymmetry(changedBlocks);
/*     */         
/* 125 */         class_7202 blockStatePredictionHandler = level.method_41925().method_41937(); 
/* 126 */         try { int seq = blockStatePredictionHandler.method_41942();
/*     */           
/* 128 */           for (Map.Entry<class_2338, class_2680> entry : changedBlocks.entrySet()) {
/* 129 */             level.method_8652(entry.getKey(), entry.getValue(), 19);
/*     */           }
/*     */           
/* 132 */           (new AxiomServerboundSetBlock(changedBlocks, false, 1, false, blockHitResult, interactionHand, seq))
/* 133 */             .send();
/* 134 */           if (blockStatePredictionHandler != null) blockStatePredictionHandler.close();  } catch (Throwable throwable) { if (blockStatePredictionHandler != null)
/*     */             try { blockStatePredictionHandler.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/* 136 */          return (class_1269)class_9860;
/*     */       } 
/*     */     } 
/* 139 */     return (class_1269)class_1269.field_5811;
/*     */   }
/*     */   
/*     */   private static class_1269 performAction(class_746 localPlayer, class_1268 interactionHand, class_3965 blockHitResult, class_638 level, class_1799 itemStack, Map<class_2338, class_2680> changedBlocks) {
/*     */     class_2680 blockState;
/* 144 */     class_2338 blockPos = blockHitResult.method_17777();
/*     */     
/* 146 */     ReplacingBlockPlaceContext context = new ReplacingBlockPlaceContext((class_1657)localPlayer, interactionHand, itemStack, blockHitResult);
/* 147 */     class_2680 existingBlock = level.method_8320(blockHitResult.method_17777());
/* 148 */     CustomBlockState customExistingBlock = getCustomState(existingBlock);
/*     */ 
/*     */     
/* 151 */     if (itemStack.method_7909() == class_1802.field_8705) {
/* 152 */       blockState = class_2246.field_10382.method_9564();
/* 153 */     } else if (itemStack.method_7909() == class_1802.field_8187) {
/* 154 */       blockState = class_2246.field_10164.method_9564();
/*     */     } else {
/* 156 */       blockState = getStateForPlacement(context, customExistingBlock);
/* 157 */       if (blockState == null) {
/* 158 */         blockState = ((class_1747)itemStack.method_7909()).method_7711().method_9564();
/*     */         
/* 160 */         for (class_2769<?> property : (Iterable<class_2769<?>>)customExistingBlock.getProperties()) {
/* 161 */           if (!blockState.method_28498(property))
/* 162 */             continue;  blockState = copyProperty(customExistingBlock, blockState, property);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 167 */     if (blockState == existingBlock) {
/* 168 */       return (class_1269)class_1269.field_21466;
/*     */     }
/*     */     
/* 171 */     class_2498 soundType = blockState.method_26231();
/* 172 */     level.method_8396((class_1657)localPlayer, blockPos, soundType.method_10598(), class_3419.field_15245, (soundType
/* 173 */         .method_10597() + 1.0F) / 2.0F, soundType.method_10599() * 0.8F);
/* 174 */     level.method_31595(blockPos, existingBlock);
/*     */     
/* 176 */     changedBlocks.put(blockPos, blockState);
/*     */     
/* 178 */     return (class_1269)class_1269.field_5812;
/*     */   }
/*     */   
/*     */   private static CustomBlockState getCustomState(class_2680 blockState) {
/* 182 */     CustomBlockState custom = ServerCustomBlocks.getCustomStateFor(blockState);
/* 183 */     if (custom != null) return custom; 
/* 184 */     return (CustomBlockState)blockState;
/*     */   }
/*     */   
/*     */   private static class_2680 getStateForPlacement(class_1750 blockPlaceContext, CustomBlockState existingBlockState) {
/* 188 */     class_1799 itemStack = blockPlaceContext.method_8041();
/* 189 */     if (itemStack.method_7960()) return getVanillaStateForPlacement(blockPlaceContext, existingBlockState);
/*     */     
/* 191 */     boolean typeReplace = Axiom.configuration.capabilities.typeReplace;
/* 192 */     class_2248 existingBlock = existingBlockState.getVanillaState().method_26204();
/* 193 */     FamilyMap.AxiomBlockVariant existingVariant = FamilyMap.getVariantFor(existingBlock);
/*     */     
/* 195 */     if (existingVariant != null) {
/* 196 */       class_2248 block = ((class_1747)itemStack.method_7909()).method_7711();
/* 197 */       FamilyMap.AxiomBlockFamily family = FamilyMap.getFamilyFor(block);
/* 198 */       FamilyMap.AxiomBlockVariant heldVariant = FamilyMap.getVariantFor(block);
/* 199 */       boolean doTypeReplace = (heldVariant == null && typeReplace);
/* 200 */       if (family != null) {
/* 201 */         class_2248 newBlock = doTypeReplace ? family.getVariant(existingVariant) : null;
/* 202 */         if (newBlock != null) {
/* 203 */           class_2680 newState = newBlock.method_9564();
/* 204 */           for (class_2769<?> property : (Iterable<class_2769<?>>)existingBlockState.getProperties()) {
/* 205 */             if (!newState.method_28498(property))
/* 206 */               continue;  newState = copyProperty(existingBlockState, newState, property);
/*     */           } 
/* 208 */           return newState;
/*     */         } 
/* 210 */         Map<FamilyMap.AxiomBlockVariant, FamilyMap.VariantConverter> converters = FamilyMap.getVariantConverters(existingVariant);
/* 211 */         if (converters != null) {
/* 212 */           for (Map.Entry<FamilyMap.AxiomBlockVariant, FamilyMap.VariantConverter> entry : converters.entrySet()) {
/* 213 */             newBlock = (doTypeReplace || heldVariant == entry.getKey()) ? family.getVariant(entry.getKey()) : null;
/* 214 */             if (newBlock != null) {
/* 215 */               class_2680 newState = newBlock.method_9564();
/* 216 */               for (class_2769<?> property : (Iterable<class_2769<?>>)existingBlockState.getProperties()) {
/* 217 */                 if (!newState.method_28498(property))
/* 218 */                   continue;  newState = copyProperty(existingBlockState, newState, property);
/*     */               } 
/* 220 */               return ((FamilyMap.VariantConverter)entry.getValue()).convert(existingBlockState.getVanillaState(), newState, blockPlaceContext.method_8037(), (class_1922)blockPlaceContext
/* 221 */                   .method_8045());
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 229 */     String customBlockPlacer = ItemStackDataHelper.getCustomBlockPlacer(itemStack);
/* 230 */     if (customBlockPlacer == null) {
/* 231 */       return getVanillaStateForPlacement(blockPlaceContext, existingBlockState);
/*     */     }
/*     */     
/* 234 */     CustomBlock customBlock = ServerCustomBlocks.getCustomBlock(class_2960.method_60654(customBlockPlacer));
/* 235 */     if (customBlock == null) {
/* 236 */       blockPlaceContext.method_8036().method_7353(
/* 237 */           (class_2561)class_2561.method_43470("(Axiom) Unknown custom block: " + customBlockPlacer).method_27692(class_124.field_1061), false);
/*     */       
/* 239 */       return getVanillaStateForPlacement(blockPlaceContext, existingBlockState);
/*     */     } 
/*     */     
/* 242 */     CustomBlockState placedState = customBlock.getCustomStateForPlacement(blockPlaceContext, Capability.FORCE_PLACE.isEnabled());
/* 243 */     if (placedState == null) return null;
/*     */     
/* 245 */     for (class_2769<?> property : (Iterable<class_2769<?>>)existingBlockState.getProperties()) {
/* 246 */       if (!placedState.axiomHasProperty(property))
/* 247 */         continue;  placedState = placedState.setPropertyUnsafe(property, existingBlockState.getProperty(property));
/*     */     } 
/*     */     
/* 250 */     return placedState.getVanillaState();
/*     */   }
/*     */   
/*     */   private static class_2680 getVanillaStateForPlacement(class_1750 blockPlaceContext, CustomBlockState existingBlock) {
/* 254 */     class_1799 itemStack = blockPlaceContext.method_8041();
/* 255 */     class_1747 blockItem = (class_1747)itemStack.method_7909();
/*     */     
/* 257 */     class_2680 blockState = blockItem.method_7711().method_9605(blockPlaceContext);
/* 258 */     if (blockState == null) return null;
/*     */     
/* 260 */     for (class_2769<?> property : (Iterable<class_2769<?>>)existingBlock.getProperties()) {
/* 261 */       if (!blockState.method_28498(property))
/* 262 */         continue;  blockState = copyProperty(existingBlock, blockState, property);
/*     */     } 
/*     */ 
/*     */     
/* 266 */     blockState = ItemStackDataHelper.updateBlockStateFromTag(blockState, itemStack);
/*     */     
/* 268 */     return blockState;
/*     */   }
/*     */   
/* 271 */   private static class_2338 hiddenBlock = null;
/*     */   
/*     */   private static boolean renderedHitOutlineThisFrame = false;
/*     */   private static boolean acquiredChunkRenderOverrider = false;
/*     */   
/*     */   public static boolean renderHitOutline(class_4587 poseStack, class_4597.class_4598 multiBufferSource, class_1297 entity, double camX, double camY, double camZ, class_2338 blockPos, class_2680 existingState) {
/* 277 */     class_638 level = (class_310.method_1551()).field_1687;
/* 278 */     if (level == null) return false; 
/* 279 */     if (!AxiomClient.isAxiomActive() || EditorUI.isActive() || BuilderToolManager.isToolSlotActive()) return false;
/*     */     
/* 281 */     if (AxiomClient.isAxiomActive() && Capability.REPLACE_MODE.isEnabled()) {
/*     */       class_1799 itemStack; class_1268 interactionHand; class_746 localPlayer;
/*     */       float opacity;
/* 284 */       if (entity instanceof class_746) { localPlayer = (class_746)entity;
/* 285 */         itemStack = localPlayer.method_5998(class_1268.field_5808);
/* 286 */         if (itemStack.method_7909() instanceof class_1747) {
/* 287 */           interactionHand = class_1268.field_5808;
/*     */         } else {
/* 289 */           itemStack = localPlayer.method_5998(class_1268.field_5810);
/* 290 */           if (itemStack.method_7909() instanceof class_1747) {
/* 291 */             interactionHand = class_1268.field_5810;
/*     */           } else {
/* 293 */             return false;
/*     */           } 
/*     */         }  }
/*     */       else
/* 297 */       { return false; }
/*     */ 
/*     */ 
/*     */       
/* 301 */       ReplacingBlockPlaceContext context = new ReplacingBlockPlaceContext((class_1657)localPlayer, interactionHand, itemStack, (class_3965)(class_310.method_1551()).field_1765);
/*     */       
/* 303 */       CustomBlockState customExistingState = getCustomState(existingState);
/* 304 */       class_2680 placeState = getStateForPlacement(context, customExistingState);
/* 305 */       if (placeState == null) {
/* 306 */         placeState = ((class_1747)itemStack.method_7909()).method_7711().method_9564();
/*     */         
/* 308 */         for (class_2769<?> property : (Iterable<class_2769<?>>)customExistingState.getProperties()) {
/* 309 */           if (!placeState.method_28498(property))
/* 310 */             continue;  placeState = copyProperty(customExistingState, placeState, property);
/*     */         } 
/*     */       } 
/*     */       
/* 314 */       if (!acquiredChunkRenderOverrider) {
/* 315 */         acquiredChunkRenderOverrider = true;
/* 316 */         ChunkRenderOverrider.INSTANCE.acquire("replace-mode");
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 321 */       class_265 shape1 = placeState.method_26202((class_1922)class_2682.field_12294, class_2338.field_10980, class_3726.method_16194());
/* 322 */       class_265 shape2 = existingState.method_26202((class_1922)level, blockPos, class_3726.method_16194());
/* 323 */       if (!class_259.method_1074(shape1, shape2, class_247.field_16893)) {
/* 324 */         if (hiddenBlock != null) {
/* 325 */           hiddenBlock = null;
/* 326 */           ChunkRenderOverrider.INSTANCE.clear();
/*     */         } 
/* 328 */         opacity = 0.5F;
/*     */       } else {
/* 330 */         if (!blockPos.equals(hiddenBlock)) {
/* 331 */           hiddenBlock = blockPos.method_10062();
/* 332 */           ChunkRenderOverrider.INSTANCE.clear();
/* 333 */           ChunkRenderOverrider.INSTANCE.setBlock(blockPos.method_10263(), blockPos.method_10264(), blockPos.method_10260(), class_2246.field_10124.method_9564());
/*     */         } 
/* 335 */         opacity = 0.75F;
/*     */       } 
/*     */       
/* 338 */       renderedHitOutlineThisFrame = true;
/*     */       
/* 340 */       poseStack.method_22903();
/* 341 */       poseStack.method_22904(blockPos.method_10263() - camX, blockPos.method_10264() - camY, blockPos.method_10260() - camZ);
/*     */       
/* 343 */       AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, opacity);
/*     */       
/* 345 */       class_776 renderManager = class_310.method_1551().method_1541();
/*     */       
/* 347 */       class_2464 renderShape = placeState.method_26217();
/* 348 */       if (renderShape == class_2464.field_11458) {
/* 349 */         class_1060 textureManager = class_310.method_1551().method_1531();
/* 350 */         textureManager.method_4619(class_1059.field_5275).method_4527(false, true);
/* 351 */         AxiomRenderer.setTexture(0, class_1059.field_5275);
/*     */         
/* 353 */         VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 354 */         class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27382, AxiomVertexFormats.AXIOM_BLOCK);
/*     */         
/* 356 */         class_5819 random = class_5819.method_43049(42L);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 361 */         renderManager.method_3355(placeState, blockPos.method_10062(), (class_1920)level, poseStack, (class_4588)bufferBuilder, true, random);
/*     */ 
/*     */         
/* 364 */         AxiomRenderPipelines.AXIOM_BLOCK_WITH_OFFSET.render(provider.build());
/* 365 */       } else if (renderShape != class_2464.field_11455) {
/* 366 */         renderManager.method_3353(placeState, poseStack, (class_4597)multiBufferSource, 15728880, class_4608.field_21444);
/* 367 */         multiBufferSource.method_22993();
/*     */       } 
/*     */       
/* 370 */       AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */       
/* 372 */       poseStack.method_22909();
/*     */       
/* 374 */       return true;
/*     */     } 
/* 376 */     return false;
/*     */   }
/*     */   
/*     */   public static <T extends Comparable<T>> class_2680 copyProperty(CustomBlockState blockState, class_2680 blockState2, class_2769<T> property) {
/* 380 */     return (class_2680)blockState2.method_11657(property, blockState.getProperty(property));
/*     */   }
/*     */   
/*     */   public static void renderTick() {
/* 384 */     if (!renderedHitOutlineThisFrame) releaseChunkRenderOverrider(); 
/* 385 */     renderedHitOutlineThisFrame = false;
/*     */   }
/*     */   
/*     */   public static void releaseChunkRenderOverrider() {
/* 389 */     if (acquiredChunkRenderOverrider) {
/* 390 */       acquiredChunkRenderOverrider = false;
/* 391 */       hiddenBlock = null;
/* 392 */       ChunkRenderOverrider.INSTANCE.release("replace-mode");
/*     */     } 
/*     */   }
/*     */   
/*     */   public static class ReplacingBlockPlaceContext extends class_1750 {
/*     */     public ReplacingBlockPlaceContext(class_1657 player, class_1268 interactionHand, class_1799 itemStack, class_3965 blockHitResult) {
/* 398 */       super(player, interactionHand, itemStack, blockHitResult);
/* 399 */       this.field_7904 = true;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\capabilities\ReplaceMode.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */