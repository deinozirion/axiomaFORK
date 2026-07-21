/*     */ package com.moulberry.axiom.world_modification;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSetBuffer;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import io.netty.buffer.Unpooled;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Comparator;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_5321;
/*     */ import net.minecraft.class_746;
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
/*     */ public class Biome
/*     */   implements DispatchTask
/*     */ {
/*     */   private final class_5321<class_1937> dimension;
/*     */   private final UUID uuid;
/*     */   private final BiomeBuffer biomeBuffer;
/*     */   private final List<Long2ObjectMap.Entry<byte[]>> entries;
/*     */   private class_2540 buf;
/*     */   private int pendingSend;
/*     */   
/*     */   public Biome(class_5321<class_1937> dimension, UUID uuid, BiomeBuffer biomeBuffer) {
/*     */     int sortChunkX, sortChunkY, sortChunkZ;
/* 195 */     this.buf = null;
/* 196 */     this.pendingSend = 0;
/*     */ 
/*     */     
/* 199 */     this.dimension = dimension;
/* 200 */     this.uuid = uuid;
/* 201 */     this.biomeBuffer = biomeBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 206 */     class_746 player = (class_310.method_1551()).field_1724;
/* 207 */     if (player != null) {
/* 208 */       sortChunkX = player.method_31477() >> 4;
/* 209 */       sortChunkY = player.method_31478() >> 4;
/* 210 */       sortChunkZ = player.method_31479() >> 4;
/*     */     } else {
/* 212 */       sortChunkX = 0;
/* 213 */       sortChunkY = 0;
/* 214 */       sortChunkZ = 0;
/*     */     } 
/*     */ 
/*     */     
/* 218 */     this.entries = new ArrayList<>((Collection<? extends Long2ObjectMap.Entry<byte[]>>)biomeBuffer.map.map.long2ObjectEntrySet());
/* 219 */     this.entries.sort(Comparator.comparingLong(entry -> {
/*     */             long pos = entry.getLongKey();
/*     */             int posX = class_2338.method_10061(pos);
/*     */             int posY = class_2338.method_10071(pos);
/*     */             int posZ = class_2338.method_10083(pos);
/*     */             return (Math.abs(posX - sortChunkX) + Math.abs(posY - sortChunkY) + Math.abs(posZ - sortChunkZ));
/*     */           }));
/*     */   }
/*     */ 
/*     */   
/*     */   public int tick(int maxSendable) {
/* 230 */     if (maxSendable <= 0 || isDone()) {
/* 231 */       return 0;
/*     */     }
/*     */     
/* 234 */     int sent = 0;
/* 235 */     int maxSize = (Axiom.getInstance()).serverConfig.setBufferMaxSize() - 64;
/*     */     
/* 237 */     Iterator<Long2ObjectMap.Entry<byte[]>> iterator = this.entries.iterator();
/* 238 */     while (iterator.hasNext() && this.pendingSend < maxSendable) {
/* 239 */       Long2ObjectMap.Entry<byte[]> entry = iterator.next();
/* 240 */       iterator.remove();
/*     */       
/* 242 */       if (this.buf != null && (this.buf.writerIndex() + 4096) + 8L + 8L >= maxSize) {
/*     */         
/* 244 */         this.buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 245 */         this.buf.method_10804(maxSendable - this.pendingSend);
/* 246 */         (new AxiomServerboundSetBuffer(this.buf)).send();
/* 247 */         this.buf = null;
/* 248 */         sent += this.pendingSend;
/* 249 */         maxSendable -= this.pendingSend;
/* 250 */         this.pendingSend = 0;
/*     */       } 
/*     */       
/* 253 */       if (this.buf == null) {
/* 254 */         this.buf = new class_2540(Unpooled.buffer());
/*     */ 
/*     */         
/* 257 */         this.buf.method_44116(this.dimension);
/* 258 */         this.buf.method_10797(this.uuid);
/* 259 */         this.buf.method_52997(1);
/*     */ 
/*     */         
/* 262 */         this.buf.method_52997(this.biomeBuffer.paletteSize);
/* 263 */         for (int i = 0; i < this.biomeBuffer.paletteSize; i++) {
/* 264 */           this.buf.method_44116(this.biomeBuffer.palette[i]);
/*     */         }
/* 266 */         this.buf.method_52997(this.biomeBuffer.map.getDefaultValue());
/*     */       } 
/*     */       
/* 269 */       this.pendingSend++;
/* 270 */       this.buf.method_52974(entry.getLongKey());
/* 271 */       this.buf.method_52983((byte[])entry.getValue());
/*     */     } 
/*     */     
/* 274 */     if (this.buf != null && this.pendingSend <= maxSendable) {
/*     */       
/* 276 */       this.buf.method_52974(PositionUtils.MIN_POSITION_LONG);
/* 277 */       this.buf.method_10804(maxSendable - this.pendingSend);
/* 278 */       (new AxiomServerboundSetBuffer(this.buf)).send();
/* 279 */       this.buf = null;
/* 280 */       sent += this.pendingSend;
/* 281 */       this.pendingSend = 0;
/*     */     } 
/*     */     
/* 284 */     return sent;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDone() {
/* 289 */     return (this.entries.isEmpty() && this.buf == null);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modification\DispatchTask$Biome.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */