/*     */ package com.moulberry.axiom.capabilities;
/*     */ 
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.hooks.MinecraftExt;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSetBlock;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.utils.AxiomVertexFormats;
/*     */ import com.moulberry.axiom.utils.ChatUtils;
/*     */ import com.moulberry.axiom.utils.ItemStackDataHelper;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_1059;
/*     */ import net.minecraft.class_1060;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_1747;
/*     */ import net.minecraft.class_1750;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1920;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2374;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2464;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3532;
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
/*     */ 
/*     */ 
/*     */ public class AngelPlacement
/*     */ {
/*  57 */   public static class_243 lastView = null;
/*  58 */   private static class_2338 lastPos = null;
/*  59 */   private static class_2338 nextPos = null;
/*  60 */   private static int zeroDelayTicks = 0;
/*     */   
/*     */   public static void tick() {
/*  63 */     lastPos = nextPos;
/*  64 */     nextPos = null;
/*     */     
/*  66 */     if (Capability.FAST_PLACE.isEnabled()) {
/*  67 */       class_239 hitResult = (class_310.method_1551()).field_1765;
/*  68 */       boolean reset = false;
/*     */       
/*  70 */       if (zeroDelayTicks > 0) {
/*  71 */         zeroDelayTicks--;
/*  72 */         reset = true;
/*  73 */       } else if (hitResult != null && hitResult.method_17783() == class_239.class_240.field_1333) {
/*  74 */         reset = true;
/*     */       } 
/*     */       
/*  77 */       if (reset) {
/*  78 */         class_310 mc = class_310.method_1551();
/*  79 */         MinecraftExt ext = (MinecraftExt)mc;
/*  80 */         ext.axiom$setRightClickDelay(0);
/*     */       } 
/*     */     } else {
/*  83 */       zeroDelayTicks = 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean handlePlace(class_638 level, class_746 player, class_1268 hand, class_1799 itemStack) {
/*     */     class_3965 blockHitResult;
/*  89 */     if (!AxiomClient.isAxiomActive() || EditorUI.isActive() || BuilderToolManager.isToolSlotActive()) return false; 
/*  90 */     if (!Capability.ANGEL_PLACEMENT.isEnabled()) return false;
/*     */     
/*  92 */     double range = 5.0D;
/*  93 */     class_243 viewVec = player.method_5828(1.0F);
/*  94 */     class_243 targetVec = player.method_33571().method_1019(viewVec.method_1021(range));
/*  95 */     class_2338 target = class_2338.method_49638((class_2374)targetVec);
/*     */     
/*  97 */     class_239 hitResult = (class_310.method_1551()).field_1765;
/*  98 */     if (hitResult.method_17783() == class_239.class_240.field_1331) return false;
/*     */     
/* 100 */     Map<class_2338, class_2680> changedBlocks = new HashMap<>();
/*     */     
/* 102 */     if (Capability.FAST_PLACE.isEnabled() && lastView != null) {
/* 103 */       for (int i = 0; i < 100; i++) {
/* 104 */         class_243 eye = player.method_5836(i / 100.0F);
/* 105 */         class_243 view = lastView.method_35590(player.method_5828(1.0F), (i / 100.0F));
/*     */         
/* 107 */         class_243 end = eye.method_1031(view.field_1352 * range, view.field_1351 * range, view.field_1350 * range);
/* 108 */         class_3965 newHitResult = level.method_17742(new class_3959(eye, end, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)player));
/* 109 */         if (newHitResult.method_17783() == class_239.class_240.field_1333) {
/*     */           
/* 111 */           class_2338 targetEnd = class_2338.method_49638((class_2374)end);
/* 112 */           if (!changedBlocks.containsKey(targetEnd)) {
/* 113 */             class_3965 fakeBlockHitResult = new class_3965(end, PositionUtils.getNearestDirection(view.field_1352, view.field_1351, view.field_1350).method_10153(), targetEnd, false);
/*     */ 
/*     */ 
/*     */             
/* 117 */             ReplaceMode.ReplacingBlockPlaceContext context = new ReplaceMode.ReplacingBlockPlaceContext((class_1657)player, hand, itemStack, fakeBlockHitResult);
/*     */             
/* 119 */             class_2680 blockState = getStateForPlacement(context);
/*     */ 
/*     */             
/* 122 */             if (blockState != null) {
/* 123 */               changedBlocks.put(targetEnd, blockState);
/* 124 */               FastPlace.afterUseItemOn((class_239)fakeBlockHitResult, true);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 132 */     if (hitResult.method_17783() == class_239.class_240.field_1332) {
/* 133 */       blockHitResult = (class_3965)hitResult;
/*     */     } else {
/* 135 */       blockHitResult = new class_3965(targetVec, PositionUtils.getNearestDirection(viewVec.field_1352, viewVec.field_1351, viewVec.field_1350).method_10153(), target, false);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 140 */     if (hitResult.method_17783() == class_239.class_240.field_1333 && !changedBlocks.containsKey(target)) {
/*     */       
/* 142 */       ReplaceMode.ReplacingBlockPlaceContext context = new ReplaceMode.ReplacingBlockPlaceContext((class_1657)player, hand, itemStack, blockHitResult);
/*     */       
/* 144 */       class_2680 blockState = getStateForPlacement(context);
/*     */ 
/*     */       
/* 147 */       if (blockState != null) {
/* 148 */         changedBlocks.put(target, blockState);
/* 149 */         FastPlace.afterUseItemOn((class_239)blockHitResult, true);
/*     */       } 
/*     */     } 
/*     */     
/* 153 */     if (changedBlocks.isEmpty()) return false;
/*     */     
/* 155 */     boolean updateNeighbors = !Capability.NO_UPDATES.isEnabled();
/* 156 */     class_7202 blockStatePredictionHandler = level.method_41925().method_41937(); 
/* 157 */     try { int seq = blockStatePredictionHandler.method_41942();
/*     */       
/* 159 */       for (Map.Entry<class_2338, class_2680> entry : changedBlocks.entrySet()) {
/* 160 */         level.method_8652(entry.getKey(), entry.getValue(), 19);
/*     */       }
/*     */       
/* 163 */       (new AxiomServerboundSetBlock(changedBlocks, updateNeighbors, 128, false, blockHitResult, hand, seq))
/* 164 */         .send();
/* 165 */       if (blockStatePredictionHandler != null) blockStatePredictionHandler.close();  } catch (Throwable throwable) { if (blockStatePredictionHandler != null)
/*     */         try { blockStatePredictionHandler.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/* 167 */      player.method_6104(hand);
/* 168 */     (class_310.method_1551()).field_1773.field_4012.method_3215(hand);
/*     */     
/* 170 */     zeroDelayTicks = 5;
/* 171 */     return true;
/*     */   }
/*     */   
/*     */   private static class_2680 getStateForPlacement(class_1750 blockPlaceContext) {
/* 175 */     class_1799 itemStack = blockPlaceContext.method_8041();
/* 176 */     if (itemStack.method_7960()) return getVanillaStateForPlacement(blockPlaceContext);
/*     */     
/* 178 */     String customBlockPlacer = ItemStackDataHelper.getCustomBlockPlacer(itemStack);
/* 179 */     if (customBlockPlacer == null) return getVanillaStateForPlacement(blockPlaceContext);
/*     */     
/* 181 */     CustomBlock customBlock = ServerCustomBlocks.getCustomBlock(class_2960.method_60654(customBlockPlacer));
/* 182 */     if (customBlock == null) {
/* 183 */       ChatUtils.error("Unknown custom block: " + customBlockPlacer);
/* 184 */       return getVanillaStateForPlacement(blockPlaceContext);
/*     */     } 
/*     */     
/* 187 */     CustomBlockState placedState = customBlock.getCustomStateForPlacement(blockPlaceContext, Capability.FORCE_PLACE.isEnabled());
/* 188 */     if (placedState == null) return null; 
/* 189 */     return placedState.getVanillaState();
/*     */   }
/*     */   
/*     */   private static class_2680 getVanillaStateForPlacement(class_1750 blockPlaceContext) {
/* 193 */     class_1799 itemStack = blockPlaceContext.method_8041();
/* 194 */     class_1747 blockItem = (class_1747)itemStack.method_7909();
/*     */     
/* 196 */     class_2680 blockState = blockItem.method_7711().method_9605(blockPlaceContext);
/* 197 */     if (blockState == null) return null;
/*     */ 
/*     */     
/* 200 */     blockState = ItemStackDataHelper.updateBlockStateFromTag(blockState, itemStack);
/*     */     
/* 202 */     return blockState;
/*     */   }
/*     */   
/*     */   private static <T extends Comparable<T>> class_2680 updateStateString(class_2680 blockState, class_2769<T> property, String string) {
/* 206 */     return property.method_11900(string).map(comparable -> (class_2680)blockState.method_11657(property, comparable)).orElse(blockState);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void render(class_4587 poseStack, class_4597.class_4598 multiBufferSource, double camX, double camY, double camZ, float partial, class_1268 hand, class_1799 itemStack) {
/* 211 */     if (!AxiomClient.isAxiomActive() || EditorUI.isActive() || BuilderToolManager.isToolSlotActive())
/* 212 */       return;  if (!Capability.ANGEL_PLACEMENT.isEnabled())
/*     */       return; 
/* 214 */     class_746 player = (class_310.method_1551()).field_1724;
/* 215 */     if (player == null)
/*     */       return; 
/* 217 */     class_638 level = (class_310.method_1551()).field_1687;
/* 218 */     if (level == null)
/*     */       return; 
/* 220 */     class_239 hitResult = (class_310.method_1551()).field_1765;
/* 221 */     if (hitResult != null && hitResult.method_17783() != class_239.class_240.field_1333)
/*     */       return; 
/* 223 */     double pickRange = 5.0D;
/* 224 */     class_243 viewVec = player.method_5828(partial);
/* 225 */     class_243 targetVec = player.method_33571().method_1019(viewVec.method_1021(pickRange));
/* 226 */     class_2338 target = class_2338.method_49638((class_2374)targetVec);
/* 227 */     nextPos = target;
/*     */ 
/*     */     
/* 230 */     class_3965 blockHitResult = new class_3965(targetVec, PositionUtils.getNearestDirection(viewVec.field_1352, viewVec.field_1351, viewVec.field_1350).method_10153(), target, false);
/*     */     
/* 232 */     ReplaceMode.ReplacingBlockPlaceContext context = new ReplaceMode.ReplacingBlockPlaceContext((class_1657)player, hand, itemStack, blockHitResult);
/*     */     
/* 234 */     class_2680 placeState = getStateForPlacement(context);
/* 235 */     if (placeState == null)
/*     */       return; 
/* 237 */     float x = target.method_10263();
/* 238 */     float y = target.method_10264();
/* 239 */     float z = target.method_10260();
/* 240 */     if (lastPos != null) {
/* 241 */       x = class_3532.method_16439(partial, lastPos.method_10263(), x);
/* 242 */       y = class_3532.method_16439(partial, lastPos.method_10264(), y);
/* 243 */       z = class_3532.method_16439(partial, lastPos.method_10260(), z);
/*     */     } 
/*     */     
/* 246 */     poseStack.method_22903();
/* 247 */     poseStack.method_22904(x - camX, y - camY, z - camZ);
/*     */     
/* 249 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 0.75F);
/*     */     
/* 251 */     class_776 renderManager = class_310.method_1551().method_1541();
/*     */     
/* 253 */     class_2464 renderShape = placeState.method_26217();
/* 254 */     if (renderShape == class_2464.field_11458) {
/* 255 */       class_1060 textureManager = class_310.method_1551().method_1531();
/* 256 */       textureManager.method_4619(class_1059.field_5275).method_4527(false, true);
/* 257 */       AxiomRenderer.setTexture(0, class_1059.field_5275);
/*     */       
/* 259 */       VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 260 */       class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27382, AxiomVertexFormats.AXIOM_BLOCK);
/*     */       
/* 262 */       class_5819 random = class_5819.method_43049(42L);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 267 */       renderManager.method_3355(placeState, target.method_10062(), (class_1920)level, poseStack, (class_4588)bufferBuilder, true, random);
/*     */ 
/*     */       
/* 270 */       AxiomRenderPipelines.AXIOM_BLOCK_WITH_OFFSET.render(provider.build());
/* 271 */     } else if (renderShape != class_2464.field_11455) {
/* 272 */       renderManager.method_3353(placeState, poseStack, (class_4597)multiBufferSource, 15728880, class_4608.field_21444);
/* 273 */       multiBufferSource.method_22993();
/*     */     } 
/*     */     
/* 276 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     
/* 278 */     poseStack.method_22909();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\capabilities\AngelPlacement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */