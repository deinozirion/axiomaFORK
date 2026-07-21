/*     */ package com.moulberry.axiom.packets;
/*     */ 
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2359;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_5455;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class AxiomClientboundResponseChunkData implements AxiomClientboundPacket {
/*  23 */   public static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:response_chunk_data");
/*     */   
/*     */   private final long id;
/*     */   
/*     */   private final boolean finished;
/*     */   private final Long2ObjectMap<CompressedBlockEntity> compressedBlockEntities;
/*     */   private final Long2ObjectMap<class_2841<class_2680>> chunkSections;
/*     */   @Nullable
/*     */   private final class_2540 rawByteBuf;
/*     */   
/*     */   public AxiomClientboundResponseChunkData(long id, boolean finished, Long2ObjectMap<CompressedBlockEntity> compressedBlockEntities, Long2ObjectMap<class_2841<class_2680>> chunkSections) {
/*  34 */     this.id = id;
/*  35 */     this.finished = finished;
/*  36 */     this.compressedBlockEntities = compressedBlockEntities;
/*  37 */     this.chunkSections = chunkSections;
/*  38 */     this.rawByteBuf = null;
/*     */   }
/*     */   
/*     */   public AxiomClientboundResponseChunkData(@NotNull class_2540 rawByteBuf) {
/*  42 */     this.id = 0L;
/*  43 */     this.finished = false;
/*  44 */     this.compressedBlockEntities = null;
/*  45 */     this.chunkSections = null;
/*  46 */     this.rawByteBuf = rawByteBuf;
/*     */   }
/*     */   
/*     */   public static AxiomClientboundResponseChunkData read(class_2540 friendlyByteBuf) {
/*  50 */     long id = friendlyByteBuf.readLong();
/*     */     
/*  52 */     Long2ObjectOpenHashMap<CompressedBlockEntity> compressedBlockEntities = new Long2ObjectOpenHashMap();
/*     */     while (true) {
/*  54 */       long pos = friendlyByteBuf.readLong();
/*  55 */       if (pos == PositionUtils.MIN_POSITION_LONG)
/*  56 */         break;  compressedBlockEntities.put(pos, CompressedBlockEntity.read(friendlyByteBuf));
/*     */     } 
/*     */     
/*  59 */     Long2ObjectOpenHashMap<class_2841<class_2680>> chunkSections = new Long2ObjectOpenHashMap();
/*     */     while (true) {
/*  61 */       long pos = friendlyByteBuf.readLong();
/*  62 */       if (pos == PositionUtils.MIN_POSITION_LONG)
/*     */         break; 
/*  64 */       if (friendlyByteBuf.readBoolean()) {
/*     */         
/*  66 */         class_2841<class_2680> container = new class_2841((class_2359)class_2248.field_10651, class_2246.field_10124.method_9564(), class_2841.class_6563.field_34569);
/*  67 */         container.method_12326(friendlyByteBuf);
/*  68 */         chunkSections.put(pos, container); continue;
/*     */       } 
/*  70 */       chunkSections.put(pos, null);
/*     */     } 
/*     */ 
/*     */     
/*  74 */     boolean finished = friendlyByteBuf.readBoolean();
/*  75 */     return new AxiomClientboundResponseChunkData(id, finished, (Long2ObjectMap<CompressedBlockEntity>)compressedBlockEntities, (Long2ObjectMap<class_2841<class_2680>>)chunkSections);
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2960 packetIdentifier() {
/*  80 */     return IDENTIFIER;
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(class_2540 friendlyByteBuf) {
/*  85 */     if (this.rawByteBuf != null) {
/*  86 */       friendlyByteBuf.method_52975((ByteBuf)this.rawByteBuf);
/*     */       
/*     */       return;
/*     */     } 
/*  90 */     friendlyByteBuf.method_52974(this.id);
/*     */     ObjectIterator<Long2ObjectMap.Entry<CompressedBlockEntity>> objectIterator;
/*  92 */     for (objectIterator = this.compressedBlockEntities.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<CompressedBlockEntity> entry = objectIterator.next();
/*  93 */       friendlyByteBuf.method_52974(entry.getLongKey());
/*  94 */       ((CompressedBlockEntity)entry.getValue()).write(friendlyByteBuf); }
/*     */     
/*  96 */     friendlyByteBuf.method_52974(PositionUtils.MIN_POSITION_LONG);
/*     */     
/*  98 */     for (objectIterator = this.chunkSections.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<class_2841<class_2680>> entry = (Long2ObjectMap.Entry<class_2841<class_2680>>)objectIterator.next();
/*  99 */       friendlyByteBuf.method_52974(entry.getLongKey());
/*     */       
/* 101 */       class_2841<class_2680> container = (class_2841<class_2680>)entry.getValue();
/* 102 */       if (container == null) {
/* 103 */         friendlyByteBuf.method_52964(false); continue;
/*     */       } 
/* 105 */       friendlyByteBuf.method_52964(true);
/* 106 */       ((class_2841)entry.getValue()).method_12325(friendlyByteBuf); }
/*     */ 
/*     */     
/* 109 */     friendlyByteBuf.method_52974(PositionUtils.MIN_POSITION_LONG);
/*     */     
/* 111 */     friendlyByteBuf.method_52964(this.finished);
/*     */   }
/*     */ 
/*     */   
/*     */   public void handle(class_310 client, class_5455 registryAccess) {
/* 116 */     Dispatcher.finishRequestChunkData(this.id, this.finished, this.compressedBlockEntities, this.chunkSections);
/*     */   }
/*     */   
/*     */   public static void register() {
/* 120 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundResponseChunkData::read);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundResponseChunkData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */