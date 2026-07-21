/*     */ package com.moulberry.axiom.packets;
/*     */ import com.moulberry.axiom.VersionUtils;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.utils.NetworkHelper;
/*     */ import java.util.HashSet;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
/*     */ import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
/*     */ import net.fabricmc.fabric.api.event.player.UseBlockCallback;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1269;
/*     */ import net.minecraft.class_1309;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_1747;
/*     */ import net.minecraft.class_1750;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2343;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2586;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2902;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3218;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_4076;
/*     */ import net.minecraft.class_4158;
/*     */ import net.minecraft.class_6880;
/*     */ import net.minecraft.class_7477;
/*     */ import net.minecraft.class_8528;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ 
/*     */ public class AxiomServerboundSetBlock implements AxiomServerboundPacket {
/*  46 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:set_block");
/*     */   
/*     */   private final Map<class_2338, class_2680> blocks;
/*     */   
/*     */   private final boolean updateNeighbors;
/*     */   
/*     */   private final Set<class_2338> preventUpdatesAt;
/*     */   private final int reason;
/*     */   private final boolean breaking;
/*     */   private final class_3965 blockHit;
/*     */   private final class_1268 hand;
/*     */   private final int sequenceId;
/*     */   public static final int REASON_REPLACEMODE = 1;
/*     */   public static final int REASON_TINKER = 2;
/*     */   public static final int REASON_FORCEPLACE = 4;
/*     */   public static final int REASON_NOUPDATES = 8;
/*     */   public static final int REASON_CUSTOMSHAPEUPDATE = 16;
/*     */   public static final int REASON_CUSTOMPLACEMENT = 32;
/*     */   public static final int REASON_INFINITEREACH = 64;
/*     */   public static final int REASON_ANGEL = 128;
/*     */   public static final int REASON_SYMMETRY = 256;
/*     */   public static final int REASON_LIQUIDPLACE = 512;
/*     */   public static final int REASON_SKIPINTERACTION = 1024;
/*     */   
/*     */   public AxiomServerboundSetBlock(Map<class_2338, class_2680> blocks, boolean updateNeighbors, int reason, boolean breaking, class_3965 blockHitResult, class_1268 interactionHand, int sequenceId) {
/*  71 */     this(blocks, updateNeighbors, Set.of(), reason, breaking, blockHitResult, interactionHand, sequenceId);
/*     */   }
/*     */ 
/*     */   
/*     */   public AxiomServerboundSetBlock(Map<class_2338, class_2680> blocks, boolean updateNeighbors, Set<class_2338> preventUpdatesAt, int reason, boolean breaking, class_3965 blockHitResult, class_1268 interactionHand, int sequenceId) {
/*  76 */     this.blocks = new LinkedHashMap<>(blocks);
/*  77 */     this.updateNeighbors = updateNeighbors;
/*  78 */     this.preventUpdatesAt = updateNeighbors ? new HashSet<>(preventUpdatesAt) : Set.of();
/*     */     
/*  80 */     this.reason = reason;
/*  81 */     this.breaking = breaking;
/*  82 */     this.blockHit = blockHitResult;
/*  83 */     this.hand = interactionHand;
/*  84 */     this.sequenceId = sequenceId;
/*     */   }
/*     */   
/*     */   public AxiomServerboundSetBlock(class_2540 friendlyByteBuf) {
/*  88 */     this.blocks = friendlyByteBuf.method_34069(AxiomServerboundSetBlock::createMap, buf -> buf.method_10811(), NetworkHelper::readBlockState);
/*  89 */     this.updateNeighbors = friendlyByteBuf.readBoolean();
/*  90 */     if (this.updateNeighbors) {
/*  91 */       this.preventUpdatesAt = (Set<class_2338>)friendlyByteBuf.method_34068(AxiomServerboundSetBlock::createSet, buf -> buf.method_10811());
/*     */     } else {
/*  93 */       this.preventUpdatesAt = Set.of();
/*     */     } 
/*     */     
/*  96 */     this.reason = friendlyByteBuf.method_10816();
/*  97 */     this.breaking = friendlyByteBuf.readBoolean();
/*  98 */     this.blockHit = friendlyByteBuf.method_17814();
/*  99 */     this.hand = (class_1268)friendlyByteBuf.method_10818(class_1268.class);
/* 100 */     this.sequenceId = friendlyByteBuf.method_10816();
/*     */   }
/*     */   
/*     */   public static <K, V> LinkedHashMap<K, V> createMap(int expectedSize) {
/* 104 */     if (expectedSize < 0 || expectedSize > 4096) {
/* 105 */       throw new RuntimeException("Invalid size: " + expectedSize);
/*     */     }
/* 107 */     return new LinkedHashMap<>(expectedSize);
/*     */   }
/*     */   
/*     */   public static <V> HashSet<V> createSet(int expectedSize) {
/* 111 */     if (expectedSize < 0 || expectedSize > 4096) {
/* 112 */       throw new RuntimeException("Invalid size: " + expectedSize);
/*     */     }
/* 114 */     return new HashSet<>(expectedSize);
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2960 id() {
/* 119 */     return IDENTIFIER;
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(class_2540 friendlyByteBuf) {
/* 124 */     friendlyByteBuf.method_34063(this.blocks, (buf, pos) -> buf.method_10807(pos), NetworkHelper::writeBlockState);
/* 125 */     friendlyByteBuf.method_52964(this.updateNeighbors);
/* 126 */     if (this.updateNeighbors) {
/* 127 */       friendlyByteBuf.method_34062(this.preventUpdatesAt, (buf, pos) -> buf.method_10807(pos));
/*     */     }
/*     */     
/* 130 */     friendlyByteBuf.method_10804(this.reason);
/* 131 */     friendlyByteBuf.method_52964(this.breaking);
/* 132 */     friendlyByteBuf.method_17813(this.blockHit);
/* 133 */     friendlyByteBuf.method_10817((Enum)this.hand);
/* 134 */     friendlyByteBuf.method_10804(this.sequenceId);
/*     */   }
/*     */ 
/*     */   
/*     */   public void handle(MinecraftServer server, class_3222 player) {
/* 139 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.BUILD_PLACE)) {
/*     */       return;
/*     */     }
/*     */     
/* 143 */     if (this.sequenceId >= 0) {
/* 144 */       player.field_13987.method_41255(this.sequenceId);
/*     */     }
/*     */     
/* 147 */     if (this.breaking) {
/* 148 */       class_3218 serverLevel = player.method_51469();
/* 149 */       class_2680 block = serverLevel.method_8320(this.blockHit.method_17777());
/* 150 */       class_2586 blockEntity = serverLevel.method_8321(this.blockHit.method_17777());
/*     */ 
/*     */       
/* 153 */       class_1269 attackResult = ((AttackBlockCallback)AttackBlockCallback.EVENT.invoker()).interact((class_1657)player, (class_1937)serverLevel, class_1268.field_5808, this.blockHit
/* 154 */           .method_17777(), this.blockHit.method_17780());
/* 155 */       if (attackResult != class_1269.field_5811) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/* 160 */       boolean breakBlockResult = ((PlayerBlockBreakEvents.Before)PlayerBlockBreakEvents.BEFORE.invoker()).beforeBlockBreak((class_1937)serverLevel, (class_1657)player, this.blockHit
/* 161 */           .method_17777(), block, blockEntity);
/* 162 */       if (!breakBlockResult) {
/*     */         return;
/*     */       }
/*     */     } else {
/*     */       
/* 167 */       class_1269 result = ((UseBlockCallback)UseBlockCallback.EVENT.invoker()).interact((class_1657)player, (class_1937)player.method_51469(), this.hand, this.blockHit);
/*     */ 
/*     */       
/* 170 */       if (result != class_1269.field_5811) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 175 */     class_1750 blockPlaceContext = new class_1750((class_1657)player, this.hand, player.method_5998(this.hand), this.blockHit);
/*     */     
/* 177 */     class_3218 level = player.method_51469();
/*     */     
/* 179 */     if (this.updateNeighbors) {
/* 180 */       if (this.preventUpdatesAt.isEmpty()) {
/* 181 */         for (Map.Entry<class_2338, class_2680> entry : this.blocks.entrySet()) {
/* 182 */           level.method_8652(entry.getKey(), entry.getValue(), 3);
/*     */         }
/*     */       } else {
/* 185 */         class_2350[] directions = class_2350.values();
/* 186 */         class_2338.class_2339 mutable = new class_2338.class_2339();
/* 187 */         Map<class_2338, class_2680> delayedSetWithoutUpdates = new LinkedHashMap<>(Math.min(this.blocks.size(), this.preventUpdatesAt.size()));
/* 188 */         for (Map.Entry<class_2338, class_2680> entry : this.blocks.entrySet()) {
/*     */ 
/*     */ 
/*     */           
/* 192 */           boolean updateNeighborsForThisBlock = true;
/* 193 */           for (class_2350 direction : directions) {
/* 194 */             if (this.preventUpdatesAt.contains(mutable.method_25505((class_2382)entry.getKey(), direction))) {
/* 195 */               updateNeighborsForThisBlock = false;
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/* 200 */           if (this.preventUpdatesAt.contains(entry.getKey())) {
/* 201 */             delayedSetWithoutUpdates.put(entry.getKey(), entry.getValue());
/* 202 */             if (!updateNeighborsForThisBlock) {
/*     */               continue;
/*     */             }
/*     */           } 
/*     */           
/* 207 */           level.method_8652(entry.getKey(), entry.getValue(), updateNeighborsForThisBlock ? 3 : 18);
/*     */         } 
/* 209 */         for (Map.Entry<class_2338, class_2680> entry : delayedSetWithoutUpdates.entrySet()) {
/* 210 */           setWithoutUpdates(level, entry.getKey(), entry.getValue());
/*     */         }
/*     */       } 
/*     */     } else {
/* 214 */       for (Map.Entry<class_2338, class_2680> entry : this.blocks.entrySet()) {
/* 215 */         setWithoutUpdates(level, entry.getKey(), entry.getValue());
/*     */       }
/*     */     } 
/*     */     
/* 219 */     if (!this.breaking) {
/* 220 */       class_2338 clickedPos = blockPlaceContext.method_8037();
/*     */       
/* 222 */       if (this.blocks.containsKey(clickedPos)) {
/* 223 */         class_1799 inHand = player.method_5998(this.hand);
/* 224 */         class_2680 blockState = player.method_51469().method_8320(clickedPos);
/*     */         
/* 226 */         class_1747.method_7714((class_1937)player.method_51469(), (class_1657)player, clickedPos, inHand);
/*     */ 
/*     */         
/* 229 */         class_2586 blockEntity = player.method_51469().method_8321(clickedPos);
/* 230 */         if (blockEntity != null) {
/* 231 */           blockEntity.method_58683(inHand);
/*     */         }
/*     */ 
/*     */         
/* 235 */         class_2248 block = blockState.method_26204();
/* 236 */         if (!(block instanceof net.minecraft.class_2244) && !(block instanceof net.minecraft.class_2320) && !(block instanceof net.minecraft.class_2323)) {
/* 237 */           blockState.method_26204().method_9567((class_1937)player.method_51469(), clickedPos, blockState, (class_1309)player, inHand);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void setWithoutUpdates(class_3218 level, class_2338 blockPos, class_2680 blockState) {
/* 244 */     int bx = blockPos.method_10263();
/* 245 */     int by = blockPos.method_10264();
/* 246 */     int bz = blockPos.method_10260();
/* 247 */     int x = bx & 0xF;
/* 248 */     int y = by & 0xF;
/* 249 */     int z = bz & 0xF;
/* 250 */     int cx = bx >> 4;
/* 251 */     int cy = by >> 4;
/* 252 */     int cz = bz >> 4;
/*     */     
/* 254 */     class_2818 chunk = level.method_8497(cx, cz);
/* 255 */     chunk.method_65063();
/*     */     
/* 257 */     int sectionIndex = level.method_31603(cy);
/* 258 */     if (sectionIndex < 0 || sectionIndex >= level.method_32890())
/*     */       return; 
/* 260 */     class_2826 section = chunk.method_38259(sectionIndex);
/* 261 */     boolean hasOnlyAir = section.method_38292();
/*     */     
/* 263 */     class_2902 worldSurface = null;
/* 264 */     class_2902 oceanFloor = null;
/* 265 */     class_2902 motionBlocking = null;
/* 266 */     class_2902 motionBlockingNoLeaves = null;
/* 267 */     for (Map.Entry<class_2902.class_2903, class_2902> heightmap : (Iterable<Map.Entry<class_2902.class_2903, class_2902>>)chunk.method_12011()) {
/* 268 */       switch ((class_2902.class_2903)heightmap.getKey()) { case field_13202:
/* 269 */           worldSurface = heightmap.getValue();
/* 270 */         case field_13200: oceanFloor = heightmap.getValue();
/* 271 */         case field_13197: motionBlocking = heightmap.getValue();
/* 272 */         case field_13203: motionBlockingNoLeaves = heightmap.getValue(); }
/*     */ 
/*     */ 
/*     */     
/*     */     } 
/* 277 */     class_2680 old = section.method_12256(x, y, z, blockState, true);
/* 278 */     if (blockState != old) {
/* 279 */       class_2248 block = blockState.method_26204();
/* 280 */       motionBlocking.method_12597(x, by, z, blockState);
/* 281 */       motionBlockingNoLeaves.method_12597(x, by, z, blockState);
/* 282 */       oceanFloor.method_12597(x, by, z, blockState);
/* 283 */       worldSurface.method_12597(x, by, z, blockState);
/*     */       
/* 285 */       if (blockState.method_31709()) {
/* 286 */         class_2586 blockEntity = chunk.method_12201(blockPos, class_2818.class_2819.field_12859);
/*     */         
/* 288 */         if (blockEntity == null) {
/*     */           
/* 290 */           blockEntity = ((class_2343)block).method_10123(blockPos, blockState);
/* 291 */           if (blockEntity != null) {
/* 292 */             chunk.method_12216(blockEntity);
/*     */           }
/* 294 */         } else if (blockEntity.method_11017().method_20526(blockState)) {
/*     */ 
/*     */           
/* 297 */           blockEntity.method_31664(blockState);
/* 298 */           chunk.method_31723(blockEntity);
/*     */         } else {
/*     */           
/* 301 */           chunk.method_12041(blockPos);
/*     */           
/* 303 */           blockEntity = ((class_2343)block).method_10123(blockPos, blockState);
/* 304 */           if (blockEntity != null) {
/* 305 */             chunk.method_12216(blockEntity);
/*     */           }
/*     */         } 
/* 308 */       } else if (old.method_31709()) {
/* 309 */         chunk.method_12041(blockPos);
/*     */       } 
/*     */ 
/*     */       
/* 313 */       level.method_14178().method_14128(blockPos);
/*     */ 
/*     */       
/* 316 */       if (VersionUtils.hasDifferentLightProperties((class_1922)chunk, blockPos, old, blockState)) {
/* 317 */         class_8528 sources = chunk.method_12018();
/* 318 */         if (sources != null) {
/* 319 */           sources.method_51536((class_1922)chunk, x, by, z);
/*     */         }
/* 321 */         level.method_14178().method_17293().method_15513(blockPos);
/*     */       } 
/*     */ 
/*     */       
/* 325 */       Optional<class_6880<class_4158>> newPoi = class_7477.method_43989(blockState);
/* 326 */       Optional<class_6880<class_4158>> oldPoi = class_7477.method_43989(old);
/* 327 */       if (!Objects.equals(oldPoi, newPoi)) {
/* 328 */         if (oldPoi.isPresent()) level.method_19494().method_19112(blockPos); 
/* 329 */         newPoi.ifPresent(holder -> level.method_19494().method_19115(blockPos, holder));
/*     */       } 
/*     */     } 
/*     */     
/* 333 */     boolean nowHasOnlyAir = section.method_38292();
/* 334 */     if (hasOnlyAir != nowHasOnlyAir) {
/* 335 */       level.method_14178().method_17293().method_15551(class_4076.method_18676(cx, cy, cz), nowHasOnlyAir);
/*     */       
/* 337 */       level.method_14178().method_62872(cx, cy, cz, nowHasOnlyAir);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void register() {
/* 343 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundSetBlock::new);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundSetBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */