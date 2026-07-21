/*     */ package com.moulberry.axiom.world_modification;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSetBuffer;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import io.netty.buffer.Unpooled;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import it.unimi.dsi.fastutil.shorts.Short2ObjectMap;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Comparator;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_5321;
/*     */ import net.minecraft.class_746;
/*     */ 
/*     */ public interface DispatchTask {
/*     */   int tick(int paramInt);
/*     */   
/*     */   boolean isDone();
/*     */   
/*     */   static DispatchTask blockOrBiome(class_5321<class_1937> dimension, BlockOrBiomeBuffer blockOrBiomeBuffer) {
/*  33 */     if (blockOrBiomeBuffer instanceof BlockBuffer) { BlockBuffer blockBuffer = (BlockBuffer)blockOrBiomeBuffer;
/*  34 */       return new Block(dimension, UUID.randomUUID(), blockBuffer); }
/*  35 */      if (blockOrBiomeBuffer instanceof BiomeBuffer) { BiomeBuffer biomeBuffer = (BiomeBuffer)blockOrBiomeBuffer;
/*  36 */       return new Biome(dimension, UUID.randomUUID(), biomeBuffer); }
/*     */     
/*  38 */     throw new FaultyImplementationError();
/*     */   }
/*     */   public static class Block implements DispatchTask { private final class_5321<class_1937> dimension; private final UUID uuid;
/*     */     private final BlockBuffer blockBuffer;
/*     */     private final List<Long2ObjectMap.Entry<class_2841<class_2680>>> entries;
/*     */     private class_2540 buf;
/*     */     private int pendingSend;
/*     */     
/*     */     public Block(class_5321<class_1937> dimension, UUID uuid, BlockBuffer blockBuffer) {
/*     */       int sortChunkX, sortChunkY, sortChunkZ;
/*  48 */       this.buf = null;
/*  49 */       this.pendingSend = 0;
/*     */ 
/*     */       
/*  52 */       this.dimension = dimension;
/*  53 */       this.uuid = uuid;
/*  54 */       this.blockBuffer = blockBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  59 */       class_746 player = (class_310.method_1551()).field_1724;
/*  60 */       if (player != null) {
/*  61 */         sortChunkX = player.method_31477() >> 4;
/*  62 */         sortChunkY = player.method_31478() >> 4;
/*  63 */         sortChunkZ = player.method_31479() >> 4;
/*     */       } else {
/*  65 */         sortChunkX = 0;
/*  66 */         sortChunkY = 0;
/*  67 */         sortChunkZ = 0;
/*     */       } 
/*     */ 
/*     */       
/*  71 */       this.entries = new ArrayList<>((Collection<? extends Long2ObjectMap.Entry<class_2841<class_2680>>>)blockBuffer.entrySet());
/*  72 */       this.entries.sort(Comparator.comparingLong(entry -> {
/*     */               long pos = entry.getLongKey();
/*     */               int posX = class_2338.method_10061(pos);
/*     */               int posY = class_2338.method_10071(pos);
/*     */               int posZ = class_2338.method_10083(pos);
/*     */               return (Math.abs(posX - sortChunkX) + Math.abs(posY - sortChunkY) + Math.abs(posZ - sortChunkZ));
/*     */             }));
/*     */     }
/*     */ 
/*     */     
/*     */     public int tick(int maxSendable) {
/*  83 */       if (maxSendable <= 0 || isDone()) {
/*  84 */         return 0;
/*     */       }
/*     */       
/*  87 */       int sent = 0;
/*  88 */       int maxSize = (Axiom.getInstance()).serverConfig.setBufferMaxSize() - 64;
/*     */       
/*  90 */       Iterator<Long2ObjectMap.Entry<class_2841<class_2680>>> iterator = this.entries.iterator();
/*  91 */       while (iterator.hasNext() && this.pendingSend < maxSendable) {
/*  92 */         boolean firstChunk; Long2ObjectMap.Entry<class_2841<class_2680>> entry = iterator.next();
/*  93 */         long pos = entry.getLongKey();
/*  94 */         class_2841<class_2680> container = (class_2841<class_2680>)entry.getValue();
/*  95 */         iterator.remove();
/*     */ 
/*     */         
/*  98 */         if (this.buf == null) {
/*  99 */           this.buf = new class_2540(Unpooled.buffer());
/* 100 */           this.buf.method_44116(this.dimension);
/* 101 */           this.buf.method_10797(this.uuid);
/* 102 */           this.buf.method_52997(0);
/* 103 */           firstChunk = true;
/*     */         } else {
/* 105 */           firstChunk = false;
/*     */         } 
/*     */         
/* 108 */         int beforeWriterIndex = this.buf.writerIndex();
/*     */ 
/*     */         
/* 111 */         this.pendingSend++;
/* 112 */         this.buf.method_52974(pos);
/* 113 */         container.method_12325(this.buf);
/*     */ 
/*     */         
/* 116 */         Short2ObjectMap<CompressedBlockEntity> blockEntities = this.blockBuffer.getBlockEntityChunkMap(entry.getLongKey());
/* 117 */         if (blockEntities != null && AxiomClient.hasPermission(AxiomPermission.BUILD_NBT)) {
/* 118 */           this.buf.method_10804(blockEntities.size());
/* 119 */           for (ObjectIterator<Short2ObjectMap.Entry<CompressedBlockEntity>> objectIterator = blockEntities.short2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Short2ObjectMap.Entry<CompressedBlockEntity> blockEntityEntry = objectIterator.next();
/* 120 */             this.buf.method_52998(blockEntityEntry.getShortKey());
/* 121 */             ((CompressedBlockEntity)blockEntityEntry.getValue()).write(this.buf); }
/*     */         
/*     */         } else {
/* 124 */           this.buf.method_10804(0);
/*     */         } 
/*     */ 
/*     */         
/* 128 */         if (this.buf.writerIndex() >= maxSize) {
/* 129 */           if (firstChunk) {
/* 130 */             Axiom.dbg("AxiomServerboundSetBuffer - Warning: More than " + NumberFormat.getInstance().format(maxSize) + " bytes in a single section. Forcing send...");
/*     */ 
/*     */             
/* 133 */             this.buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 134 */             this.buf.method_10804(maxSendable - this.pendingSend);
/* 135 */             (new AxiomServerboundSetBuffer(this.buf)).send();
/* 136 */             this.buf = null;
/* 137 */             sent += this.pendingSend;
/* 138 */             maxSendable -= this.pendingSend;
/* 139 */             this.pendingSend = 0;
/*     */             continue;
/*     */           } 
/* 142 */           int copiedSize = this.buf.writerIndex() - beforeWriterIndex;
/* 143 */           byte[] copied = new byte[copiedSize];
/* 144 */           this.buf.method_52952(beforeWriterIndex, copied);
/*     */ 
/*     */           
/* 147 */           this.buf.method_52990(beforeWriterIndex);
/*     */ 
/*     */           
/* 150 */           this.buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 151 */           this.buf.method_10804(maxSendable - this.pendingSend - 1);
/* 152 */           (new AxiomServerboundSetBuffer(this.buf)).send();
/* 153 */           this.buf = null;
/* 154 */           sent += this.pendingSend - 1;
/* 155 */           maxSendable -= this.pendingSend - 1;
/* 156 */           this.pendingSend = 1;
/*     */ 
/*     */           
/* 159 */           this.buf = new class_2540(Unpooled.buffer());
/* 160 */           this.buf.method_44116(this.dimension);
/* 161 */           this.buf.method_10797(this.uuid);
/* 162 */           this.buf.method_52997(0);
/*     */ 
/*     */           
/* 165 */           this.buf.method_52983(copied);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 170 */       if (this.buf != null && this.pendingSend <= maxSendable) {
/*     */         
/* 172 */         this.buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 173 */         this.buf.method_10804(maxSendable - this.pendingSend);
/* 174 */         (new AxiomServerboundSetBuffer(this.buf)).send();
/* 175 */         this.buf = null;
/* 176 */         sent += this.pendingSend;
/* 177 */         this.pendingSend = 0;
/*     */       } 
/*     */       
/* 180 */       return sent;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isDone() {
/* 185 */       return (this.entries.isEmpty() && this.buf == null);
/*     */     } }
/*     */   
/*     */   public static class Biome implements DispatchTask {
/*     */     private final class_5321<class_1937> dimension;
/*     */     private final UUID uuid;
/*     */     private final BiomeBuffer biomeBuffer;
/*     */     
/*     */     public Biome(class_5321<class_1937> dimension, UUID uuid, BiomeBuffer biomeBuffer) {
/*     */       int sortChunkX, sortChunkY, sortChunkZ;
/* 195 */       this.buf = null;
/* 196 */       this.pendingSend = 0;
/*     */ 
/*     */       
/* 199 */       this.dimension = dimension;
/* 200 */       this.uuid = uuid;
/* 201 */       this.biomeBuffer = biomeBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 206 */       class_746 player = (class_310.method_1551()).field_1724;
/* 207 */       if (player != null) {
/* 208 */         sortChunkX = player.method_31477() >> 4;
/* 209 */         sortChunkY = player.method_31478() >> 4;
/* 210 */         sortChunkZ = player.method_31479() >> 4;
/*     */       } else {
/* 212 */         sortChunkX = 0;
/* 213 */         sortChunkY = 0;
/* 214 */         sortChunkZ = 0;
/*     */       } 
/*     */ 
/*     */       
/* 218 */       this.entries = new ArrayList<>((Collection<? extends Long2ObjectMap.Entry<byte[]>>)biomeBuffer.map.map.long2ObjectEntrySet());
/* 219 */       this.entries.sort(Comparator.comparingLong(entry -> {
/*     */               long pos = entry.getLongKey();
/*     */               int posX = class_2338.method_10061(pos);
/*     */               int posY = class_2338.method_10071(pos);
/*     */               int posZ = class_2338.method_10083(pos);
/*     */               return (Math.abs(posX - sortChunkX) + Math.abs(posY - sortChunkY) + Math.abs(posZ - sortChunkZ));
/*     */             }));
/*     */     }
/*     */     private final List<Long2ObjectMap.Entry<byte[]>> entries; private class_2540 buf; private int pendingSend;
/*     */     
/*     */     public int tick(int maxSendable) {
/* 230 */       if (maxSendable <= 0 || isDone()) {
/* 231 */         return 0;
/*     */       }
/*     */       
/* 234 */       int sent = 0;
/* 235 */       int maxSize = (Axiom.getInstance()).serverConfig.setBufferMaxSize() - 64;
/*     */       
/* 237 */       Iterator<Long2ObjectMap.Entry<byte[]>> iterator = this.entries.iterator();
/* 238 */       while (iterator.hasNext() && this.pendingSend < maxSendable) {
/* 239 */         Long2ObjectMap.Entry<byte[]> entry = iterator.next();
/* 240 */         iterator.remove();
/*     */         
/* 242 */         if (this.buf != null && (this.buf.writerIndex() + 4096) + 8L + 8L >= maxSize) {
/*     */           
/* 244 */           this.buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 245 */           this.buf.method_10804(maxSendable - this.pendingSend);
/* 246 */           (new AxiomServerboundSetBuffer(this.buf)).send();
/* 247 */           this.buf = null;
/* 248 */           sent += this.pendingSend;
/* 249 */           maxSendable -= this.pendingSend;
/* 250 */           this.pendingSend = 0;
/*     */         } 
/*     */         
/* 253 */         if (this.buf == null) {
/* 254 */           this.buf = new class_2540(Unpooled.buffer());
/*     */ 
/*     */           
/* 257 */           this.buf.method_44116(this.dimension);
/* 258 */           this.buf.method_10797(this.uuid);
/* 259 */           this.buf.method_52997(1);
/*     */ 
/*     */           
/* 262 */           this.buf.method_52997(this.biomeBuffer.paletteSize);
/* 263 */           for (int i = 0; i < this.biomeBuffer.paletteSize; i++) {
/* 264 */             this.buf.method_44116(this.biomeBuffer.palette[i]);
/*     */           }
/* 266 */           this.buf.method_52997(this.biomeBuffer.map.getDefaultValue());
/*     */         } 
/*     */         
/* 269 */         this.pendingSend++;
/* 270 */         this.buf.method_52974(entry.getLongKey());
/* 271 */         this.buf.method_52983((byte[])entry.getValue());
/*     */       } 
/*     */       
/* 274 */       if (this.buf != null && this.pendingSend <= maxSendable) {
/*     */         
/* 276 */         this.buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 277 */         this.buf.method_10804(maxSendable - this.pendingSend);
/* 278 */         (new AxiomServerboundSetBuffer(this.buf)).send();
/* 279 */         this.buf = null;
/* 280 */         sent += this.pendingSend;
/* 281 */         this.pendingSend = 0;
/*     */       } 
/*     */       
/* 284 */       return sent;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isDone() {
/* 289 */       return (this.entries.isEmpty() && this.buf == null);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modification\DispatchTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */