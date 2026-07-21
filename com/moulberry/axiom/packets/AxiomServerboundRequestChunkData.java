/*     */ package com.moulberry.axiom.packets;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import io.netty.buffer.Unpooled;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.text.NumberFormat;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2586;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3218;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.class_4970;
/*     */ import net.minecraft.class_5321;
/*     */ import net.minecraft.class_7225;
/*     */ import net.minecraft.class_7924;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ 
/*     */ public class AxiomServerboundRequestChunkData implements AxiomServerboundPacket {
/*  34 */   public static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:request_chunk_data");
/*     */   
/*     */   private final long id;
/*     */   private final class_5321<class_1937> world;
/*     */   private final LongSet blockEntities;
/*     */   private final LongSet chunkSections;
/*     */   private final boolean sendBlockEntitiesInChunks;
/*     */   
/*     */   public AxiomServerboundRequestChunkData(long id, class_5321<class_1937> world, LongSet blockEntities, LongSet chunkSections, boolean sendBlockEntitiesInChunks) {
/*  43 */     this.id = id;
/*  44 */     this.world = world;
/*  45 */     this.blockEntities = blockEntities;
/*  46 */     this.chunkSections = chunkSections;
/*  47 */     this.sendBlockEntitiesInChunks = sendBlockEntitiesInChunks;
/*     */   }
/*     */   
/*     */   public static AxiomServerboundRequestChunkData read(class_2540 friendlyByteBuf) {
/*  51 */     long id = friendlyByteBuf.readLong();
/*  52 */     class_5321<class_1937> world = friendlyByteBuf.method_44112(class_7924.field_41223);
/*  53 */     boolean sendBlockEntitiesInChunks = friendlyByteBuf.readBoolean();
/*     */     
/*  55 */     LongOpenHashSet longOpenHashSet1 = new LongOpenHashSet();
/*  56 */     int count = friendlyByteBuf.method_10816();
/*  57 */     for (int i = 0; i < count; i++) {
/*  58 */       longOpenHashSet1.add(friendlyByteBuf.readLong());
/*     */     }
/*     */     
/*  61 */     LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
/*  62 */     count = friendlyByteBuf.method_10816();
/*  63 */     for (int j = 0; j < count; j++) {
/*  64 */       longOpenHashSet2.add(friendlyByteBuf.readLong());
/*     */     }
/*     */     
/*  67 */     return new AxiomServerboundRequestChunkData(id, world, (LongSet)longOpenHashSet1, (LongSet)longOpenHashSet2, sendBlockEntitiesInChunks);
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2960 id() {
/*  72 */     return IDENTIFIER;
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(class_2540 friendlyByteBuf) {
/*  77 */     friendlyByteBuf.method_52974(this.id);
/*  78 */     friendlyByteBuf.method_44116(this.world);
/*  79 */     friendlyByteBuf.method_52964(this.sendBlockEntitiesInChunks);
/*     */     
/*  81 */     if (this.blockEntities == null) {
/*  82 */       friendlyByteBuf.method_10804(0);
/*     */     } else {
/*  84 */       friendlyByteBuf.method_10804(this.blockEntities.size());
/*  85 */       LongIterator iterator = this.blockEntities.longIterator();
/*  86 */       while (iterator.hasNext()) {
/*  87 */         friendlyByteBuf.method_52974(iterator.nextLong());
/*     */       }
/*     */     } 
/*     */     
/*  91 */     if (this.chunkSections == null) {
/*  92 */       friendlyByteBuf.method_10804(0);
/*     */     } else {
/*  94 */       friendlyByteBuf.method_10804(this.chunkSections.size());
/*  95 */       LongIterator iterator = this.chunkSections.longIterator();
/*  96 */       while (iterator.hasNext()) {
/*  97 */         friendlyByteBuf.method_52974(iterator.nextLong());
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void handle(MinecraftServer server, class_3222 player) {
/* 104 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.CHUNK_REQUEST)) {
/* 105 */       (new AxiomClientboundResponseChunkData(this.id, true, (Long2ObjectMap<CompressedBlockEntity>)new Long2ObjectOpenHashMap(), (Long2ObjectMap<class_2841<class_2680>>)new Long2ObjectOpenHashMap())).send(player);
/*     */       
/*     */       return;
/*     */     } 
/* 109 */     class_3218 level = server.method_3847(this.world);
/* 110 */     if (level == null || level != player.method_51469()) {
/* 111 */       (new AxiomClientboundResponseChunkData(this.id, true, (Long2ObjectMap<CompressedBlockEntity>)new Long2ObjectOpenHashMap(), (Long2ObjectMap<class_2841<class_2680>>)new Long2ObjectOpenHashMap())).send(player);
/*     */       
/*     */       return;
/*     */     } 
/* 115 */     boolean shouldSendBlockEntities = AxiomServer.hasPermission(player, AxiomPermission.CHUNK_REQUESTBLOCKENTITY);
/* 116 */     boolean warnedAboutNonExistant = false;
/*     */     
/* 118 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 119 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */ 
/*     */     
/* 122 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap1 = new Long2ObjectOpenHashMap();
/* 123 */     if (shouldSendBlockEntities) {
/* 124 */       LongIterator longIterator = this.blockEntities.iterator();
/* 125 */       while (longIterator.hasNext()) {
/* 126 */         long pos = longIterator.nextLong();
/* 127 */         class_2586 blockEntity = level.method_8321((class_2338)mutableBlockPos.method_16363(pos));
/* 128 */         if (blockEntity != null) {
/* 129 */           class_2487 tag = blockEntity.method_38244((class_7225.class_7874)server.method_30611());
/* 130 */           long2ObjectOpenHashMap1.put(pos, CompressedBlockEntity.compress(tag, baos)); continue;
/* 131 */         }  if (!warnedAboutNonExistant) {
/* 132 */           warnedAboutNonExistant = true;
/* 133 */           Axiom.LOGGER.warn("Client requested block entity data at {}, but block was {}", class_2338.method_10092(pos), level.method_8320((class_2338)mutableBlockPos.method_16363(pos)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 138 */     int playerSectionX = player.method_31477() >> 4;
/* 139 */     int playerSectionZ = player.method_31479() >> 4;
/*     */ 
/*     */     
/* 142 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = new Long2ObjectOpenHashMap();
/* 143 */     LongIterator iterator = this.chunkSections.iterator();
/* 144 */     while (iterator.hasNext()) {
/* 145 */       long pos = iterator.nextLong();
/* 146 */       int sx = class_2338.method_10061(pos);
/* 147 */       int sy = class_2338.method_10071(pos);
/* 148 */       int sz = class_2338.method_10083(pos);
/*     */       
/* 150 */       int distance = Math.abs(playerSectionX - sx) + Math.abs(playerSectionZ - sz);
/* 151 */       if (distance > 128)
/*     */         continue; 
/* 153 */       class_2818 chunk = level.method_8497(sx, sz);
/* 154 */       int sectionIndex = chunk.method_31603(sy);
/* 155 */       if (sectionIndex < 0 || sectionIndex >= chunk.method_32890())
/* 156 */         continue;  class_2826 section = chunk.method_38259(sectionIndex);
/*     */       
/* 158 */       if (section.method_38292()) {
/* 159 */         long2ObjectOpenHashMap2.put(pos, null); continue;
/*     */       } 
/* 161 */       class_2841<class_2680> container = section.method_12265();
/* 162 */       long2ObjectOpenHashMap2.put(pos, container);
/*     */       
/* 164 */       if (this.sendBlockEntitiesInChunks && shouldSendBlockEntities && section.method_19523(class_4970.class_4971::method_31709)) {
/* 165 */         for (int x = 0; x < 16; x++) {
/* 166 */           for (int y = 0; y < 16; y++) {
/* 167 */             for (int z = 0; z < 16; z++) {
/* 168 */               class_2680 blockState = (class_2680)container.method_12321(x, y, z);
/* 169 */               if (blockState.method_31709()) {
/* 170 */                 mutableBlockPos.method_10103(sx * 16 + x, sy * 16 + y, sz * 16 + z);
/* 171 */                 class_2586 blockEntity = chunk.method_12201((class_2338)mutableBlockPos, class_2818.class_2819.field_12859);
/* 172 */                 if (blockEntity != null) {
/* 173 */                   class_2487 tag = blockEntity.method_38244((class_7225.class_7874)server.method_30611());
/* 174 */                   long2ObjectOpenHashMap1.put(mutableBlockPos.method_10063(), CompressedBlockEntity.compress(tag, baos));
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 184 */     boolean firstPart = true;
/* 185 */     int maxSize = 1048512;
/*     */     
/* 187 */     class_2540 buf = new class_2540(Unpooled.buffer());
/* 188 */     buf.method_52974(this.id);
/*     */     ObjectIterator<Long2ObjectMap.Entry<CompressedBlockEntity>> objectIterator;
/* 190 */     for (objectIterator = long2ObjectOpenHashMap1.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<CompressedBlockEntity> entry = objectIterator.next();
/* 191 */       int beforeWriterIndex = buf.writerIndex();
/*     */       
/* 193 */       buf.method_52974(entry.getLongKey());
/* 194 */       ((CompressedBlockEntity)entry.getValue()).write(buf);
/*     */       
/* 196 */       if (buf.writerIndex() >= maxSize) {
/* 197 */         if (firstPart) {
/* 198 */           Axiom.dbg("AxiomServerboundRequestChunkData - Warning: More than " + NumberFormat.getInstance().format(maxSize) + " bytes in a single part. Forcing send...");
/*     */ 
/*     */           
/* 201 */           buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 202 */           buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 203 */           buf.method_52964(false);
/* 204 */           (new AxiomClientboundResponseChunkData(buf)).send(player);
/*     */ 
/*     */           
/* 207 */           buf = new class_2540(Unpooled.buffer());
/* 208 */           buf.method_52974(this.id);
/*     */           continue;
/*     */         } 
/* 211 */         int copiedSize = buf.writerIndex() - beforeWriterIndex;
/* 212 */         byte[] copied = new byte[copiedSize];
/* 213 */         buf.method_52952(beforeWriterIndex, copied);
/*     */ 
/*     */         
/* 216 */         buf.method_52990(beforeWriterIndex);
/*     */ 
/*     */         
/* 219 */         buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 220 */         buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 221 */         buf.method_52964(false);
/* 222 */         (new AxiomClientboundResponseChunkData(buf)).send(player);
/*     */ 
/*     */         
/* 225 */         buf = new class_2540(Unpooled.buffer());
/* 226 */         buf.method_52974(this.id);
/*     */ 
/*     */         
/* 229 */         buf.method_52983(copied);
/* 230 */         firstPart = true;
/*     */         continue;
/*     */       } 
/* 233 */       firstPart = false; }
/*     */ 
/*     */ 
/*     */     
/* 237 */     buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/*     */     
/* 239 */     for (objectIterator = long2ObjectOpenHashMap2.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<class_2841<class_2680>> entry = (Long2ObjectMap.Entry<class_2841<class_2680>>)objectIterator.next();
/* 240 */       int beforeWriterIndex = buf.writerIndex();
/*     */       
/* 242 */       buf.method_52974(entry.getLongKey());
/* 243 */       class_2841<class_2680> container = (class_2841<class_2680>)entry.getValue();
/* 244 */       if (container == null) {
/* 245 */         buf.method_52964(false);
/*     */       } else {
/* 247 */         buf.method_52964(true);
/* 248 */         ((class_2841)entry.getValue()).method_12325(buf);
/*     */       } 
/*     */       
/* 251 */       if (buf.writerIndex() >= maxSize) {
/* 252 */         if (firstPart) {
/* 253 */           Axiom.dbg("AxiomServerboundRequestChunkData - Warning: More than " + NumberFormat.getInstance().format(maxSize) + " bytes in a single part. Forcing send...");
/*     */ 
/*     */           
/* 256 */           buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 257 */           buf.method_52964(false);
/* 258 */           (new AxiomClientboundResponseChunkData(buf)).send(player);
/*     */ 
/*     */           
/* 261 */           buf = new class_2540(Unpooled.buffer());
/* 262 */           buf.method_52974(this.id);
/* 263 */           buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/*     */           continue;
/*     */         } 
/* 266 */         int copiedSize = buf.writerIndex() - beforeWriterIndex;
/* 267 */         byte[] copied = new byte[copiedSize];
/* 268 */         buf.method_52952(beforeWriterIndex, copied);
/*     */ 
/*     */         
/* 271 */         buf.method_52990(beforeWriterIndex);
/*     */ 
/*     */         
/* 274 */         buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 275 */         buf.method_52964(false);
/* 276 */         (new AxiomClientboundResponseChunkData(buf)).send(player);
/*     */ 
/*     */         
/* 279 */         buf = new class_2540(Unpooled.buffer());
/* 280 */         buf.method_52974(this.id);
/* 281 */         buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/*     */ 
/*     */         
/* 284 */         buf.method_52983(copied);
/* 285 */         firstPart = true;
/*     */         continue;
/*     */       } 
/* 288 */       firstPart = false; }
/*     */ 
/*     */ 
/*     */     
/* 292 */     buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 293 */     buf.method_52964(true);
/* 294 */     (new AxiomClientboundResponseChunkData(buf)).send(player);
/*     */   }
/*     */   
/*     */   public static void register() {
/* 298 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundRequestChunkData::read);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundRequestChunkData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */