/*     */ package com.moulberry.axiom.mixin;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.capabilities.NoClip;
/*     */ import com.moulberry.axiom.displayentity.DisplayEntityManipulator;
/*     */ import com.moulberry.axiom.integration.ServerIntegration;
/*     */ import com.moulberry.axiom.marker.MarkerEntityManipulator;
/*     */ import com.moulberry.axiom.render.BiomeOverlayRenderer;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.render.CollisionMeshOverlayRenderer;
/*     */ import net.minecraft.class_1923;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2535;
/*     */ import net.minecraft.class_2626;
/*     */ import net.minecraft.class_2637;
/*     */ import net.minecraft.class_2666;
/*     */ import net.minecraft.class_2672;
/*     */ import net.minecraft.class_2678;
/*     */ import net.minecraft.class_2724;
/*     */ import net.minecraft.class_2735;
/*     */ import net.minecraft.class_2739;
/*     */ import net.minecraft.class_2761;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4050;
/*     */ import net.minecraft.class_5321;
/*     */ import net.minecraft.class_634;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_746;
/*     */ import net.minecraft.class_8212;
/*     */ import net.minecraft.class_8673;
/*     */ import net.minecraft.class_8675;
/*     */ import org.spongepowered.asm.mixin.Mixin;
/*     */ import org.spongepowered.asm.mixin.Shadow;
/*     */ import org.spongepowered.asm.mixin.injection.At;
/*     */ import org.spongepowered.asm.mixin.injection.Inject;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*     */ 
/*     */ @Mixin({class_634.class})
/*     */ public abstract class MixinClientPacketListener extends class_8673 {
/*     */   @Shadow
/*     */   private class_638 field_3699;
/*     */   
/*     */   protected MixinClientPacketListener(class_310 minecraft, class_2535 connection, class_8675 commonListenerCookie) {
/*  45 */     super(minecraft, connection, commonListenerCookie);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"handleSetHeldSlot"}, at = {@At("RETURN")})
/*     */   public void handleSetHeldSlot(class_2735 clientboundSetHeldSlotPacket, CallbackInfo ci) {
/*  52 */     BuilderToolManager.setToolSlotActive(false);
/*  53 */     DisplayEntityManipulator.disableActive();
/*  54 */     MarkerEntityManipulator.disableActive();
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
/*     */   @Inject(method = {"handleSetTime"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void handleSetTime(class_2761 clientboundSetTimePacket, CallbackInfo ci) {
/*  67 */     if (ServerIntegration.shouldSuppressTimeUpdates()) {
/*  68 */       ci.cancel();
/*     */     }
/*     */   }
/*     */   
/*     */   @Inject(method = {"handleSetEntityData"}, at = {@At("RETURN")})
/*     */   public void handleSetEntityData(class_2739 clientboundSetEntityDataPacket, CallbackInfo ci) {
/*  74 */     class_746 player = this.field_45588.field_1724;
/*  75 */     if (player.method_5628() == clientboundSetEntityDataPacket.comp_1127() && 
/*  76 */       NoClip.canNoClip(player) && player.method_18376() != class_4050.field_18076) {
/*  77 */       player.method_18380(class_4050.field_18076);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"handleRespawn"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;setLevel(Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/client/gui/screens/ReceivingLevelScreen$Reason;)V", shift = At.Shift.AFTER)})
/*     */   public void handleRespawn(class_2724 clientboundRespawnPacket, CallbackInfo ci) {
/*  89 */     class_5321<class_1937> resourceKey = clientboundRespawnPacket.comp_1728().comp_1554();
/*     */ 
/*     */ 
/*     */     
/*  93 */     Axiom.getInstance().dimensionChanged(resourceKey);
/*     */   }
/*     */ 
/*     */   
/*     */   @Inject(method = {"handleLogin"}, at = {@At("RETURN")})
/*     */   public void handleLogin(class_2678 clientboundLoginPacket, CallbackInfo ci) {
/*  99 */     class_5321<class_1937> resourceKey = clientboundLoginPacket.comp_1727().comp_1554();
/*     */ 
/*     */ 
/*     */     
/* 103 */     Axiom.getInstance().dimensionChanged(resourceKey);
/*     */   }
/*     */   
/*     */   @Inject(method = {"handleLevelChunkWithLight"}, at = {@At("RETURN")})
/*     */   public void handleLevelChunkWithLight(class_2672 packet, CallbackInfo ci) {
/* 108 */     int minSection = this.field_3699.method_32891();
/* 109 */     int maxSection = this.field_3699.method_31597();
/* 110 */     for (int y = minSection; y <= maxSection; y++) {
/* 111 */       ChunkRenderOverrider.INSTANCE.invalidateChunkSection(packet.method_11523(), y, packet.method_11524());
/*     */     }
/*     */     
/* 114 */     BiomeOverlayRenderer.INSTANCE.markDirty(packet.method_11523(), packet.method_11524());
/* 115 */     BiomeOverlayRenderer.INSTANCE.markDirty(packet.method_11523() + 1, packet.method_11524());
/* 116 */     BiomeOverlayRenderer.INSTANCE.markDirty(packet.method_11523() - 1, packet.method_11524());
/* 117 */     BiomeOverlayRenderer.INSTANCE.markDirty(packet.method_11523(), packet.method_11524() + 1);
/* 118 */     BiomeOverlayRenderer.INSTANCE.markDirty(packet.method_11523(), packet.method_11524() - 1);
/*     */     
/* 120 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(packet.method_11523(), packet.method_11524());
/* 121 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(packet.method_11523() + 1, packet.method_11524());
/* 122 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(packet.method_11523() - 1, packet.method_11524());
/* 123 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(packet.method_11523(), packet.method_11524() + 1);
/* 124 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(packet.method_11523(), packet.method_11524() - 1);
/*     */   }
/*     */   
/*     */   @Inject(method = {"handleChunksBiomes"}, at = {@At("RETURN")})
/*     */   public void handleChunksBiomes(class_8212 packet, CallbackInfo ci) {
/* 129 */     for (class_8212.class_8213 chunkBiomeDatum : packet.comp_1313()) {
/* 130 */       class_1923 pos = chunkBiomeDatum.comp_1314();
/* 131 */       BiomeOverlayRenderer.INSTANCE.markDirty(pos.field_9181, pos.field_9180);
/* 132 */       BiomeOverlayRenderer.INSTANCE.markDirty(pos.field_9181 + 1, pos.field_9180);
/* 133 */       BiomeOverlayRenderer.INSTANCE.markDirty(pos.field_9181 - 1, pos.field_9180);
/* 134 */       BiomeOverlayRenderer.INSTANCE.markDirty(pos.field_9181, pos.field_9180 + 1);
/* 135 */       BiomeOverlayRenderer.INSTANCE.markDirty(pos.field_9181, pos.field_9180 - 1);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @Inject(method = {"handleForgetLevelChunk"}, at = {@At("RETURN")})
/*     */   public void handleForgetLevelChunk(class_2666 packet, CallbackInfo ci) {
/* 142 */     BiomeOverlayRenderer.INSTANCE.forgetChunk((packet.comp_1726()).field_9181, (packet.comp_1726()).field_9180);
/* 143 */     CollisionMeshOverlayRenderer.INSTANCE.forgetChunk((packet.comp_1726()).field_9181, (packet.comp_1726()).field_9180);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"handleBlockUpdate"}, at = {@At("RETURN")})
/*     */   public void handleBlockUpdate(class_2626 packet, CallbackInfo ci) {
/* 152 */     ChunkRenderOverrider.INSTANCE.invalidateChunkSection(packet.method_11309().method_10263() >> 4, packet.method_11309().method_10264() >> 4, packet.method_11309().method_10260() >> 4);
/*     */     
/* 154 */     int chunkX = packet.method_11309().method_10263() >> 4;
/* 155 */     int chunkZ = packet.method_11309().method_10260() >> 4;
/* 156 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(chunkX, chunkZ);
/* 157 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(chunkX + 1, chunkZ);
/* 158 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(chunkX - 1, chunkZ);
/* 159 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(chunkX, chunkZ + 1);
/* 160 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(chunkX, chunkZ - 1);
/*     */   }
/*     */   
/*     */   @Inject(method = {"handleChunkBlocksUpdate"}, at = {@At("RETURN")})
/*     */   public void handleChunkBlocksUpdate(class_2637 packet, CallbackInfo ci) {
/* 165 */     ChunkRenderOverrider.INSTANCE.invalidateChunkSection(packet.field_26345.method_18674(), packet.field_26345.method_18683(), packet.field_26345.method_18687());
/*     */     
/* 167 */     int chunkX = packet.field_26345.method_18674();
/* 168 */     int chunkZ = packet.field_26345.method_18687();
/* 169 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(chunkX, chunkZ);
/* 170 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(chunkX + 1, chunkZ);
/* 171 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(chunkX - 1, chunkZ);
/* 172 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(chunkX, chunkZ + 1);
/* 173 */     CollisionMeshOverlayRenderer.INSTANCE.markDirty(chunkX, chunkZ - 1);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinClientPacketListener.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */