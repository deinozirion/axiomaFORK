/*     */ package com.moulberry.axiom.packets;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.utils.NetworkHelper;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.fabricmc.loader.api.FabricLoader;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_5455;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class AxiomClientboundRegisterCustomBlockV2
/*     */   implements AxiomClientboundPacket {
/*  21 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:register_custom_block_v2");
/*     */   
/*     */   private final class_2960 id;
/*     */   
/*     */   private final String translationKey;
/*     */   
/*     */   private final List<class_2769<?>> properties;
/*     */   
/*     */   private final List<class_2680> blockStates;
/*     */   
/*     */   @Nullable
/*     */   private final class_1799 pickBlockItemStack;
/*     */   
/*     */   private final boolean sendServerPickBlockIfPossible;
/*     */   private final boolean preventRightClickInteraction;
/*     */   private final boolean preventShapeUpdates;
/*     */   private final List<class_2960> placementLogics;
/*     */   private final boolean automaticRotationAndMirroring;
/*     */   private final Map<class_2680, class_2680> rotateYMappings;
/*     */   private final Map<class_2680, class_2680> flipXMappings;
/*     */   private final Map<class_2680, class_2680> flipYMappings;
/*     */   private final Map<class_2680, class_2680> flipZMappings;
/*     */   
/*     */   public AxiomClientboundRegisterCustomBlockV2(class_2960 id, String translationKey, List<class_2769<?>> properties, List<class_2680> blockStates, @Nullable class_1799 pickBlockItemStack, boolean sendServerPickBlockIfPossible, boolean preventRightClickInteraction, boolean preventShapeUpdates, List<class_2960> placementLogics, boolean automaticRotationAndMirroring, Map<class_2680, class_2680> rotateYMappings, Map<class_2680, class_2680> flipXMappings, Map<class_2680, class_2680> flipYMappings, Map<class_2680, class_2680> flipZMappings) {
/*  45 */     this.id = id;
/*  46 */     this.translationKey = translationKey;
/*  47 */     this.properties = properties;
/*  48 */     this.blockStates = blockStates;
/*  49 */     this.pickBlockItemStack = pickBlockItemStack;
/*  50 */     this.sendServerPickBlockIfPossible = sendServerPickBlockIfPossible;
/*  51 */     this.preventRightClickInteraction = preventRightClickInteraction;
/*  52 */     this.preventShapeUpdates = preventShapeUpdates;
/*  53 */     this.placementLogics = placementLogics;
/*  54 */     this.automaticRotationAndMirroring = automaticRotationAndMirroring;
/*  55 */     this.rotateYMappings = rotateYMappings;
/*  56 */     this.flipXMappings = flipXMappings;
/*  57 */     this.flipYMappings = flipYMappings;
/*  58 */     this.flipZMappings = flipZMappings;
/*     */   }
/*     */   
/*     */   public AxiomClientboundRegisterCustomBlockV2(class_2540 friendlyByteBuf) {
/*  62 */     this.id = friendlyByteBuf.method_10810();
/*  63 */     this.translationKey = friendlyByteBuf.method_19772();
/*  64 */     this.properties = friendlyByteBuf.method_34066(AxiomClientboundCustomBlocks::readProperty);
/*  65 */     this.blockStates = friendlyByteBuf.method_34066(NetworkHelper::readBlockStateByIdOrString);
/*     */     
/*  67 */     if (friendlyByteBuf.readBoolean()) {
/*  68 */       this.pickBlockItemStack = NetworkHelper.readItemStack(friendlyByteBuf);
/*     */     } else {
/*  70 */       this.pickBlockItemStack = null;
/*     */     } 
/*  72 */     this.sendServerPickBlockIfPossible = friendlyByteBuf.readBoolean();
/*  73 */     this.preventRightClickInteraction = friendlyByteBuf.readBoolean();
/*  74 */     this.preventShapeUpdates = friendlyByteBuf.readBoolean();
/*     */     
/*  76 */     this.placementLogics = friendlyByteBuf.method_34066(class_2540::method_10810);
/*     */     
/*  78 */     this.automaticRotationAndMirroring = friendlyByteBuf.readBoolean();
/*  79 */     this.rotateYMappings = friendlyByteBuf.method_34067(NetworkHelper::readBlockStateByIdOrString, NetworkHelper::readBlockStateByIdOrString);
/*  80 */     this.flipXMappings = friendlyByteBuf.method_34067(NetworkHelper::readBlockStateByIdOrString, NetworkHelper::readBlockStateByIdOrString);
/*  81 */     this.flipYMappings = friendlyByteBuf.method_34067(NetworkHelper::readBlockStateByIdOrString, NetworkHelper::readBlockStateByIdOrString);
/*  82 */     this.flipZMappings = friendlyByteBuf.method_34067(NetworkHelper::readBlockStateByIdOrString, NetworkHelper::readBlockStateByIdOrString);
/*     */     
/*  84 */     int version = friendlyByteBuf.method_10816();
/*  85 */     if (version > 0) {
/*  86 */       friendlyByteBuf.method_52988(friendlyByteBuf.writerIndex());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2960 packetIdentifier() {
/*  92 */     return IDENTIFIER;
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(class_2540 friendlyByteBuf) {
/*  97 */     friendlyByteBuf.method_10812(this.id);
/*  98 */     friendlyByteBuf.method_10814(this.translationKey);
/*  99 */     friendlyByteBuf.method_34062(this.properties, AxiomClientboundCustomBlocks::writeProperty);
/* 100 */     friendlyByteBuf.method_34062(this.blockStates, NetworkHelper::writeBlockState);
/*     */     
/* 102 */     if (this.pickBlockItemStack != null) {
/* 103 */       friendlyByteBuf.method_52964(true);
/* 104 */       NetworkHelper.writeItemStack(friendlyByteBuf, this.pickBlockItemStack);
/*     */     } else {
/* 106 */       friendlyByteBuf.method_52964(false);
/*     */     } 
/*     */     
/* 109 */     friendlyByteBuf.method_52964(this.sendServerPickBlockIfPossible);
/* 110 */     friendlyByteBuf.method_52964(this.preventRightClickInteraction);
/* 111 */     friendlyByteBuf.method_52964(this.preventShapeUpdates);
/*     */     
/* 113 */     friendlyByteBuf.method_34062(this.placementLogics, class_2540::method_10812);
/*     */     
/* 115 */     friendlyByteBuf.method_52964(this.automaticRotationAndMirroring);
/* 116 */     friendlyByteBuf.method_34063(this.rotateYMappings, NetworkHelper::writeBlockState, NetworkHelper::writeBlockState);
/* 117 */     friendlyByteBuf.method_34063(this.flipXMappings, NetworkHelper::writeBlockState, NetworkHelper::writeBlockState);
/* 118 */     friendlyByteBuf.method_34063(this.flipYMappings, NetworkHelper::writeBlockState, NetworkHelper::writeBlockState);
/* 119 */     friendlyByteBuf.method_34063(this.flipZMappings, NetworkHelper::writeBlockState, NetworkHelper::writeBlockState);
/*     */     
/* 121 */     friendlyByteBuf.method_10804(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void handle(class_310 client, class_5455 registryAccess) {
/*     */     try {
/* 127 */       ServerCustomBlocks.registerCustomBlock(this.id, this.translationKey, this.properties, this.blockStates, this.pickBlockItemStack, this.sendServerPickBlockIfPossible, this.preventRightClickInteraction, this.preventShapeUpdates, this.placementLogics, this.automaticRotationAndMirroring, this.rotateYMappings, this.flipXMappings, this.flipYMappings, this.flipZMappings);
/*     */     
/*     */     }
/* 130 */     catch (Exception e) {
/* 131 */       if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
/* 132 */         throw e;
/*     */       }
/* 134 */       Axiom.LOGGER.error("Failed to register custom block", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void register() {
/* 140 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundRegisterCustomBlockV2::new);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundRegisterCustomBlockV2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */