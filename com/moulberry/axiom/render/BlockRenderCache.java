/*     */ package com.moulberry.axiom.render;
/*     */ 
/*     */ import com.mojang.blaze3d.platform.GlStateManager;
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.hooks.LevelRendererExt;
/*     */ import com.moulberry.axiom.hooks.MinecraftExt;
/*     */ import com.moulberry.axiom.utils.EmptyBlockAndTintGetter;
/*     */ import com.moulberry.axiom.utils.FramebufferUtils;
/*     */ import com.moulberry.axiom.utils.ProjectionMatrixBackup;
/*     */ import com.moulberry.axiom.utils.RenderHelper;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import net.minecraft.class_1059;
/*     */ import net.minecraft.class_1087;
/*     */ import net.minecraft.class_1091;
/*     */ import net.minecraft.class_1792;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1802;
/*     */ import net.minecraft.class_1921;
/*     */ import net.minecraft.class_1935;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2464;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_3610;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4588;
/*     */ import net.minecraft.class_4597;
/*     */ import net.minecraft.class_4608;
/*     */ import net.minecraft.class_4696;
/*     */ import net.minecraft.class_5819;
/*     */ import net.minecraft.class_6367;
/*     */ import net.minecraft.class_773;
/*     */ import net.minecraft.class_777;
/*     */ import net.minecraft.class_804;
/*     */ import net.minecraft.class_809;
/*     */ import net.minecraft.class_811;
/*     */ import org.joml.Matrix4fStack;
/*     */ import org.joml.Quaternionf;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ 
/*     */ public class BlockRenderCache {
/*     */   private static final int MIN_CAPACITY = 32;
/*     */   private static final int MIN_AGE = 16;
/*     */   private static final int INFLOW_PER_TICK = 8;
/*     */   private static final int OUTFLOW_PER_TICK = 8;
/*     */   
/*     */   private static final class SizedBlock extends Record {
/*     */     private final class_2680 state;
/*     */     private final boolean forceAsBlock;
/*     */     private final int width;
/*     */     private final int height;
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/render/BlockRenderCache$SizedBlock;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #74	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/render/BlockRenderCache$SizedBlock;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/render/BlockRenderCache$SizedBlock;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #74	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/render/BlockRenderCache$SizedBlock;
/*     */     }
/*     */     
/*  74 */     private SizedBlock(class_2680 state, boolean forceAsBlock, int width, int height) { this.state = state; this.forceAsBlock = forceAsBlock; this.width = width; this.height = height; } public class_2680 state() { return this.state; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/render/BlockRenderCache$SizedBlock;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #74	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/render/BlockRenderCache$SizedBlock;
/*  74 */       //   0	8	1	o	Ljava/lang/Object; } public boolean forceAsBlock() { return this.forceAsBlock; } public int width() { return this.width; } public int height() { return this.height; }
/*     */      }
/*     */   
/*     */   private static class RenderSlot {
/*     */     private RenderSlot previous;
/*     */     private RenderSlot next;
/*     */     private final BlockRenderCache.SizedBlock key;
/*     */     private final class_6367 textureId;
/*     */     private long lastRequestedTick;
/*     */     
/*     */     public RenderSlot(BlockRenderCache.SizedBlock key, class_6367 textureId, long lastRequestedTick) {
/*  85 */       this.key = key;
/*  86 */       this.textureId = textureId;
/*  87 */       this.lastRequestedTick = lastRequestedTick;
/*     */     }
/*     */     
/*     */     private void unlink() {
/*  91 */       if (this == BlockRenderCache.head && this == BlockRenderCache.tail) {
/*  92 */         BlockRenderCache.head = null;
/*  93 */         BlockRenderCache.tail = null;
/*  94 */       } else if (this == BlockRenderCache.head) {
/*  95 */         this.next.previous = null;
/*  96 */         BlockRenderCache.head = this.next;
/*  97 */       } else if (this == BlockRenderCache.tail) {
/*  98 */         this.previous.next = null;
/*  99 */         BlockRenderCache.tail = this.previous;
/*     */       } else {
/* 101 */         this.next.previous = this.previous;
/* 102 */         this.previous.next = this.next;
/*     */       } 
/*     */       
/* 105 */       this.previous = null;
/* 106 */       this.next = null;
/*     */     }
/*     */   }
/*     */   
/* 110 */   private static final List<class_6367> textureIdPool = new ArrayList<>();
/* 111 */   private static final Map<SizedBlock, RenderSlot> blockToRenderSlot = new HashMap<>();
/*     */   
/*     */   private static RenderSlot head;
/*     */   private static RenderSlot tail;
/* 115 */   private static long currentTick = 0L;
/* 116 */   private static long nextTick = 0L;
/*     */   
/* 118 */   private static final Set<SizedBlock> desired = new HashSet<>();
/* 119 */   private static final Set<SizedBlock> desiredPriority = new HashSet<>();
/*     */   
/*     */   public static int request(CustomBlockState blockState, int width, int height, boolean priority) {
/* 122 */     AxiomGpuTexture texture = requestTexture(blockState, width, height, priority);
/* 123 */     return (texture == null) ? -1 : texture.glId();
/*     */   }
/*     */   
/*     */   public static AxiomGpuTexture requestTexture(CustomBlockState blockState, int width, int height, boolean priority) {
/* 127 */     SizedBlock sizedBlock = new SizedBlock(blockState.getVanillaState(), !(blockState instanceof class_2680), width, height);
/* 128 */     RenderSlot slot = blockToRenderSlot.get(sizedBlock);
/* 129 */     if (slot == null) {
/* 130 */       if (priority) {
/* 131 */         if (desiredPriority.size() >= 8) return null; 
/* 132 */         desiredPriority.add(sizedBlock);
/* 133 */         if (desiredPriority.size() + desired.size() > 8) {
/* 134 */           Iterator<SizedBlock> iterator = desired.iterator();
/* 135 */           iterator.next();
/* 136 */           iterator.remove();
/*     */         } 
/*     */       } else {
/* 139 */         if (desiredPriority.size() + desired.size() >= 8) return null; 
/* 140 */         desired.add(sizedBlock);
/*     */       } 
/* 142 */       return null;
/*     */     } 
/* 144 */     slot.lastRequestedTick = currentTick;
/*     */ 
/*     */     
/* 147 */     if (slot != head) {
/* 148 */       slot.unlink();
/* 149 */       slot.next = head;
/* 150 */       head.previous = slot;
/* 151 */       head = slot;
/*     */     } 
/*     */     
/* 154 */     return new AxiomGpuTexture(slot.textureId.method_30277());
/*     */   }
/*     */ 
/*     */   
/*     */   public static void tick() {
/* 159 */     nextTick++;
/*     */   }
/*     */   
/*     */   public static void renderTick(class_332 guiGraphics) {
/* 163 */     if (currentTick == nextTick)
/* 164 */       return;  currentTick = nextTick;
/*     */     
/* 166 */     RenderSystem.assertOnRenderThread();
/*     */     
/* 168 */     int oldReadFbo = GL11.glGetInteger(36010);
/* 169 */     int oldDrawFbo = GL11.glGetInteger(36006);
/*     */     
/* 171 */     desired.forEach(sizedBlock -> renderSizedBlock(sizedBlock, guiGraphics));
/* 172 */     desiredPriority.forEach(sizedBlock -> renderSizedBlock(sizedBlock, guiGraphics));
/*     */     
/* 174 */     desired.clear();
/* 175 */     desiredPriority.clear();
/*     */     
/* 177 */     int outflow = 0;
/* 178 */     while (outflow < 8 && blockToRenderSlot.size() > 32) {
/* 179 */       RenderSlot toRemove = tail;
/* 180 */       long age = currentTick - toRemove.lastRequestedTick;
/* 181 */       if (age < -10L || age > 16L) {
/* 182 */         toRemove.unlink();
/*     */         
/* 184 */         RenderSlot removedSlot = blockToRenderSlot.remove(toRemove.key);
/* 185 */         if (removedSlot != toRemove) throw new FaultyImplementationError();
/*     */         
/* 187 */         textureIdPool.add(toRemove.textureId);
/* 188 */         outflow++;
/*     */ 
/*     */         
/* 191 */         int textureIdPoolSize = textureIdPool.size();
/* 192 */         if (textureIdPoolSize > Math.max(32, blockToRenderSlot.size())) {
/* 193 */           for (int i = textureIdPoolSize - 1; i >= textureIdPoolSize / 2; i--) {
/* 194 */             class_6367 id = textureIdPool.remove(i);
/* 195 */             id.method_1238();
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 203 */     GlStateManager._glBindFramebuffer(36008, oldReadFbo);
/* 204 */     GlStateManager._glBindFramebuffer(36009, oldDrawFbo);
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
/*     */ 
/*     */   
/*     */   private static void renderItem(class_332 guiGraphics, class_1799 itemStack, class_4597 multiBufferSource) {
/* 225 */     guiGraphics.method_51445(itemStack, 0, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void renderSizedBlock(SizedBlock sizedBlock, class_332 guiGraphics) {
/*     */     class_6367 target;
/* 231 */     if (textureIdPool.isEmpty()) {
/* 232 */       int w = sizedBlock.width;
/* 233 */       int h = sizedBlock.height;
/* 234 */       target = VersionUtilsClient.helperCreateNewTextureTarget(null, w, h, true);
/*     */     } else {
/* 236 */       target = textureIdPool.remove(textureIdPool.size() - 1);
/*     */     } 
/*     */     
/* 239 */     class_4597.class_4598 bufferSource = class_310.method_1551().method_22940().method_23000();
/* 240 */     bufferSource.method_22993();
/* 241 */     RenderHelper.tryFlush(guiGraphics);
/*     */ 
/*     */     
/* 244 */     if (target.field_1482 != sizedBlock.width || target.field_1481 != sizedBlock.height) {
/* 245 */       int w = sizedBlock.width;
/* 246 */       int h = sizedBlock.height;
/* 247 */       target.method_1234(w, h);
/*     */     } 
/* 249 */     FramebufferUtils.clear((class_276)target, 0);
/*     */     
/* 251 */     ((MinecraftExt)class_310.method_1551()).axiom$pushMainRenderTarget((class_276)target);
/* 252 */     ((LevelRendererExt)(class_310.method_1551()).field_1769).axiom$pushTranslucentRenderTarget((class_276)target);
/*     */     
/* 254 */     target.method_1235(true);
/*     */ 
/*     */     
/* 257 */     class_1799 itemStack = new class_1799((class_1935)sizedBlock.state.method_26204().method_8389());
/*     */     
/* 259 */     ProjectionMatrixBackup projectionMatrixBackup = ProjectionMatrixBackup.create();
/* 260 */     RenderHelper.setOrthoProjectionMatrix(sizedBlock.width, sizedBlock.height);
/*     */     
/* 262 */     Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
/* 263 */     RenderHelper.pushModelViewStackWithIdentity();
/* 264 */     modelViewStack.translate(0.0F, 0.0F, -2000.0F);
/* 265 */     modelViewStack.scale(sizedBlock.width / 16.0F, sizedBlock.height / 16.0F, 1.0F);
/* 266 */     RenderHelper.tryApplyModelViewMatrix();
/*     */     
/* 268 */     if (!sizedBlock.forceAsBlock && shouldRenderAsItem(sizedBlock.state, itemStack)) {
/* 269 */       renderItem(guiGraphics, itemStack, (class_4597)bufferSource);
/*     */     } else {
/*     */       try {
/* 272 */         renderAsBlock(sizedBlock, bufferSource, modelViewStack);
/* 273 */       } catch (Exception e) {
/* 274 */         renderItem(guiGraphics, itemStack, (class_4597)bufferSource);
/*     */       } 
/*     */     } 
/*     */     
/* 278 */     bufferSource.method_22993();
/* 279 */     RenderHelper.tryFlush(guiGraphics);
/*     */     
/* 281 */     RenderHelper.popModelViewStack();
/*     */     
/* 283 */     projectionMatrixBackup.restore();
/*     */     
/* 285 */     ((MinecraftExt)class_310.method_1551()).axiom$popMainRenderTarget();
/* 286 */     ((LevelRendererExt)(class_310.method_1551()).field_1769).axiom$popTranslucentRenderTarget();
/*     */     
/* 288 */     class_310.method_1551().method_1522().method_1235(true);
/*     */ 
/*     */     
/* 291 */     RenderSlot slot = new RenderSlot(sizedBlock, target, currentTick);
/* 292 */     if (head == null) {
/* 293 */       head = slot;
/* 294 */       tail = slot;
/*     */     } else {
/* 296 */       head.previous = slot;
/* 297 */       slot.next = head;
/* 298 */       head = slot;
/*     */     } 
/* 300 */     blockToRenderSlot.put(sizedBlock, slot);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void renderAsBlock(SizedBlock sizedBlock, class_4597.class_4598 bufferSource, Matrix4fStack modelViewStack) {
/* 308 */     class_1087 model = class_310.method_1551().method_1541().method_3349(sizedBlock.state);
/*     */     
/* 310 */     class_310.method_1551().method_1531().method_4619(class_1059.field_5275).method_4527(false, false);
/* 311 */     AxiomRenderer.setTexture(0, class_1059.field_5275);
/*     */     
/* 313 */     RenderSystem.enableBlend();
/* 314 */     RenderSystem.enableDepthTest();
/* 315 */     RenderSystem.defaultBlendFunc();
/*     */     
/* 317 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/* 318 */     modelViewStack.translate(0.0F, 0.0F, 100.0F);
/* 319 */     modelViewStack.translate(8.0F, 8.0F, 0.0F);
/*     */     
/* 321 */     modelViewStack.scale(16.0F, 16.0F, 16.0F);
/*     */ 
/*     */ 
/*     */     
/* 325 */     RenderHelper.tryApplyModelViewMatrix();
/* 326 */     class_4587 poseStack2 = new class_4587();
/*     */ 
/*     */     
/* 329 */     poseStack2.method_22905(1.0F, -1.0F, 1.0F);
/*     */ 
/*     */ 
/*     */     
/* 333 */     boolean useFlatLight = !model.method_24304();
/* 334 */     if (useFlatLight) {
/* 335 */       class_308.method_24210();
/*     */     }
/*     */ 
/*     */     
/* 339 */     class_804 transform = getTransformsForBlock(sizedBlock.state);
/* 340 */     if (transform != class_804.field_4284) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 345 */       transform.method_23075(false, poseStack2);
/*     */     } else {
/*     */       
/* 348 */       poseStack2.method_22907((new Quaternionf()).rotationXYZ((float)Math.toRadians(30.0D), (float)Math.toRadians(225.0D), 0.0F));
/* 349 */       poseStack2.method_22905(0.625F, 0.625F, 0.625F);
/*     */     } 
/*     */     
/* 352 */     if (sizedBlock.state.method_26204() instanceof net.minecraft.class_2510) {
/* 353 */       poseStack2.method_22907((new Quaternionf()).rotateY(-1.5707964F));
/*     */     }
/*     */     
/* 356 */     poseStack2.method_46416(-0.5F, -0.5F, -0.5F);
/*     */     
/* 358 */     if (!shouldShade(model, sizedBlock.state)) {
/* 359 */       RenderHelper.setupFlatLighting();
/*     */     }
/*     */     
/* 362 */     class_310.method_1551().method_1541().method_3353(sizedBlock.state, poseStack2, (class_4597)bufferSource, 15728880, class_4608.field_21444);
/*     */ 
/*     */     
/* 365 */     bufferSource.method_22993();
/*     */     
/* 367 */     class_3610 fluid = sizedBlock.state.method_26227();
/* 368 */     if (!fluid.method_15769()) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 373 */       class_1921 renderType = class_4696.method_23680(fluid);
/*     */       
/* 375 */       class_4588 consumer = bufferSource.getBuffer(renderType);
/* 376 */       class_310.method_1551().method_1541().method_3352(class_2338.field_10980, (class_1920)EmptyBlockAndTintGetter.INSTANCE, new InjectPoseVertexConsumer(poseStack2, consumer), sizedBlock.state, fluid);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 383 */     bufferSource.method_22993();
/*     */     
/* 385 */     RenderHelper.setup3DLighting();
/*     */ 
/*     */     
/* 388 */     RenderSystem.enableDepthTest();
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
/*     */   
/*     */   public static class_804 getTransformsForBlock(class_2680 blockState) {
/* 408 */     class_1792 item = blockState.method_26204().method_8389();
/* 409 */     if (item == class_1802.field_8162 || !(item instanceof net.minecraft.class_1747)) {
/* 410 */       return class_804.field_4284;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 420 */     class_1091 modelResourceLocation = class_773.method_3340(blockState);
/* 421 */     class_1087 bakedModel = class_310.method_1551().method_1554().method_4742(modelResourceLocation);
/* 422 */     class_809 transforms = bakedModel.method_4709();
/* 423 */     return (transforms == null) ? class_804.field_4284 : transforms.method_3503(class_811.field_4317);
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean shouldRenderAsItem(class_2680 state, class_1799 itemStack) {
/* 428 */     if (itemStack.method_7960()) return false;
/*     */     
/* 430 */     if (state.method_31709() || state.method_26217() != class_2464.field_11458) {
/* 431 */       return true;
/*     */     }
/*     */     
/* 434 */     class_1792 item = itemStack.method_7909();
/* 435 */     if (item == class_1802.field_8638) return false;
/*     */     
/* 437 */     return (state.method_28501().isEmpty() && state.method_26227().method_15769());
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean shouldShade(class_1087 bakedModel, class_2680 blockState) {
/* 459 */     class_5819 randomSource = class_5819.method_43047();
/* 460 */     for (class_2350 direction : class_2350.values()) {
/* 461 */       randomSource.method_43052(42L);
/* 462 */       for (class_777 quad : bakedModel.method_4707(blockState, direction, randomSource)) {
/* 463 */         if (quad.method_24874()) return true; 
/*     */       } 
/*     */     } 
/* 466 */     randomSource.method_43052(42L);
/* 467 */     for (class_777 quad : bakedModel.method_4707(blockState, null, randomSource)) {
/* 468 */       if (quad.method_24874()) return true; 
/*     */     } 
/* 470 */     return false;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\BlockRenderCache.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */