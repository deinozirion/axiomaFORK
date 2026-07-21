/*     */ package com.moulberry.axiom.render.cache;
/*     */ 
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.hooks.BufferBuilderExt;
/*     */ import com.moulberry.axiom.render.BlockTessellator;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.AxiomVertexFormats;
/*     */ import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_1920;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_296;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_3610;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4588;
/*     */ import net.minecraft.class_5819;
/*     */ import net.minecraft.class_776;
/*     */ import net.minecraft.class_9801;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ 
/*     */ public class TessellatedBlockCache
/*     */ {
/*  30 */   private static final MemoryUtil.MemoryAllocator ALLOCATOR = MemoryUtil.getAllocator(false);
/*     */   
/*  32 */   private class_2680 blockState = class_2246.field_10124.method_9564();
/*  33 */   private final class_5819 rand = class_5819.method_43047();
/*  34 */   private final class_4587 emptyPoseStack = new class_4587();
/*  35 */   private final VertexConsumerProvider provider = VertexConsumerProvider.owned(1024);
/*  36 */   private final BlockTessellator blockTessellator = new BlockTessellator();
/*     */   
/*  38 */   private final Int2LongOpenHashMap offsets = new Int2LongOpenHashMap();
/*  39 */   private final Int2LongOpenHashMap liquidPositionDelta = new Int2LongOpenHashMap();
/*     */   
/*     */   private ByteBuffer vertexInformation;
/*  42 */   private class_293 format = null;
/*  43 */   private int formatStride = 0;
/*  44 */   private int formatPositionOffset = 0;
/*     */   
/*     */   private List<Object> reusableList;
/*     */   
/*     */   public TessellatedBlockCache() {
/*  49 */     long pointer = ALLOCATOR.malloc(1024L);
/*  50 */     if (pointer == 0L) {
/*  51 */       throw new OutOfMemoryError("Failed to allocate 1024 bytes");
/*     */     }
/*  53 */     this.vertexInformation = MemoryUtil.memByteBuffer(pointer, 1024);
/*     */   }
/*     */   
/*     */   public void clear() {
/*  57 */     this.offsets.clear();
/*  58 */     this.liquidPositionDelta.clear();
/*  59 */     this.vertexInformation.clear();
/*     */     
/*  61 */     this.format = null;
/*  62 */     this.formatStride = 0;
/*  63 */     this.formatPositionOffset = 0;
/*     */   }
/*     */   
/*     */   public void setBlockState(class_2680 blockState) {
/*  67 */     if (this.blockState != blockState) {
/*  68 */       this.blockState = blockState;
/*  69 */       clear();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void close() {
/*  74 */     long address = MemoryUtil.memAddress0(this.vertexInformation);
/*  75 */     this.vertexInformation = null;
/*  76 */     if (address != 0L) ALLOCATOR.free(address);
/*     */     
/*  78 */     this.provider.close();
/*     */   }
/*     */   
/*     */   public void setVertexFormat(class_293 vertexFormat) {
/*  82 */     if (this.format == vertexFormat) {
/*     */       return;
/*     */     }
/*  85 */     clear();
/*     */     
/*  87 */     this.format = vertexFormat;
/*  88 */     this.formatStride = this.format.method_1362();
/*     */     
/*  90 */     this.formatPositionOffset = 0;
/*  91 */     for (class_296 element : this.format.method_1357()) {
/*     */       
/*  93 */       if (element.comp_2845() == class_296.class_298.field_1633 && element.comp_2844() == class_296.class_297.field_1623 && element.comp_2846() == 3) {
/*     */         break;
/*     */       }
/*  96 */       this.formatPositionOffset += element.method_60847();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 107 */     if (this.formatPositionOffset >= this.formatStride) {
/* 108 */       this.formatPositionOffset = -1;
/*     */     }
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
/*     */   public void renderBlock(class_287 blockBuilder, class_776 renderManager, ChunkedBlockRegion region, class_2338 blockPos, int x, int y, int z) {
/* 121 */     int position, vertexCount, wx = blockPos.method_10263();
/* 122 */     int wy = blockPos.method_10264();
/* 123 */     int wz = blockPos.method_10260();
/*     */     
/* 125 */     int neighborInfo = 0;
/*     */     
/* 127 */     if (region.getBlockStateOrNull(wx, wy, wz - 1) != null) neighborInfo |= 0x20; 
/* 128 */     if (region.getBlockStateOrNull(wx, wy - 1, wz) != null) neighborInfo |= 0x800; 
/* 129 */     if (region.getBlockStateOrNull(wx - 1, wy, wz) != null) neighborInfo |= 0x2000; 
/* 130 */     if (region.getBlockStateOrNull(wx + 1, wy, wz) != null) neighborInfo |= 0x8000; 
/* 131 */     if (region.getBlockStateOrNull(wx, wy + 1, wz) != null) neighborInfo |= 0x20000; 
/* 132 */     if (region.getBlockStateOrNull(wx, wy, wz + 1) != null) neighborInfo |= 0x800000;
/*     */ 
/*     */     
/* 135 */     if (neighborInfo != 8562720) {
/* 136 */       if (region.getBlockStateOrNull(wx - 1, wy - 1, wz - 1) != null) neighborInfo |= 0x2; 
/* 137 */       if (region.getBlockStateOrNull(wx, wy - 1, wz - 1) != null) neighborInfo |= 0x4; 
/* 138 */       if (region.getBlockStateOrNull(wx + 1, wy - 1, wz - 1) != null) neighborInfo |= 0x8; 
/* 139 */       if (region.getBlockStateOrNull(wx - 1, wy, wz - 1) != null) neighborInfo |= 0x10; 
/* 140 */       if (region.getBlockStateOrNull(wx + 1, wy, wz - 1) != null) neighborInfo |= 0x40; 
/* 141 */       if (region.getBlockStateOrNull(wx - 1, wy + 1, wz - 1) != null) neighborInfo |= 0x80; 
/* 142 */       if (region.getBlockStateOrNull(wx, wy + 1, wz - 1) != null) neighborInfo |= 0x100; 
/* 143 */       if (region.getBlockStateOrNull(wx + 1, wy + 1, wz - 1) != null) neighborInfo |= 0x200;
/*     */       
/* 145 */       if (region.getBlockStateOrNull(wx - 1, wy - 1, wz) != null) neighborInfo |= 0x400; 
/* 146 */       if (region.getBlockStateOrNull(wx + 1, wy - 1, wz) != null) neighborInfo |= 0x1000; 
/* 147 */       if (region.getBlockStateOrNull(wx - 1, wy + 1, wz) != null) neighborInfo |= 0x10000; 
/* 148 */       if (region.getBlockStateOrNull(wx + 1, wy + 1, wz) != null) neighborInfo |= 0x40000;
/*     */       
/* 150 */       if (region.getBlockStateOrNull(wx - 1, wy - 1, wz + 1) != null) neighborInfo |= 0x80000; 
/* 151 */       if (region.getBlockStateOrNull(wx, wy - 1, wz + 1) != null) neighborInfo |= 0x100000; 
/* 152 */       if (region.getBlockStateOrNull(wx + 1, wy - 1, wz + 1) != null) neighborInfo |= 0x200000; 
/* 153 */       if (region.getBlockStateOrNull(wx - 1, wy, wz + 1) != null) neighborInfo |= 0x400000; 
/* 154 */       if (region.getBlockStateOrNull(wx + 1, wy, wz + 1) != null) neighborInfo |= 0x1000000; 
/* 155 */       if (region.getBlockStateOrNull(wx - 1, wy + 1, wz + 1) != null) neighborInfo |= 0x2000000; 
/* 156 */       if (region.getBlockStateOrNull(wx, wy + 1, wz + 1) != null) neighborInfo |= 0x4000000; 
/* 157 */       if (region.getBlockStateOrNull(wx + 1, wy + 1, wz + 1) != null) neighborInfo |= 0x8000000;
/*     */     
/*     */     } 
/* 160 */     if (!this.offsets.containsKey(neighborInfo)) {
/* 161 */       class_287 builder = this.provider.begin(class_293.class_5596.field_27382, AxiomVertexFormats.AXIOM_BLOCK);
/*     */       
/* 163 */       this.blockTessellator.tessellateBlock(renderManager, this.blockState, (class_1920)region, blockPos, builder, this.rand, this.emptyPoseStack);
/*     */       
/* 165 */       class_3610 fluid = this.blockState.method_26227();
/* 166 */       if (!fluid.method_15769()) {
/* 167 */         renderManager.method_3352(blockPos, (class_1920)region, (class_4588)builder, this.blockState, fluid);
/* 168 */         this.liquidPositionDelta.put(neighborInfo, class_2338.method_10064(blockPos.method_10263() & 0xF, blockPos.method_10264() & 0xF, blockPos.method_10260() & 0xF));
/*     */       } 
/*     */       
/* 171 */       class_9801 buffer = this.provider.build();
/*     */       
/* 173 */       if (buffer == null) {
/* 174 */         this.offsets.put(neighborInfo, 0L);
/* 175 */         position = 0;
/* 176 */         vertexCount = 0;
/*     */       } else {
/* 178 */         ByteBuffer data = buffer.method_60818();
/*     */         
/* 180 */         if (data.limit() % this.formatStride != 0) {
/* 181 */           throw new FaultyImplementationError();
/*     */         }
/*     */         
/* 184 */         int needed = this.vertexInformation.position() + data.limit() + this.formatStride;
/* 185 */         if (needed >= this.vertexInformation.capacity()) {
/* 186 */           int newCapacity = class_3532.method_15339(needed);
/*     */           
/* 188 */           long l = ALLOCATOR.realloc(MemoryUtil.memAddress0(this.vertexInformation), newCapacity);
/* 189 */           if (l == 0L) {
/* 190 */             throw new OutOfMemoryError("Failed to resize buffer from " + this.vertexInformation.capacity() + " bytes to " + newCapacity + " bytes");
/*     */           }
/* 192 */           ByteBuffer newBuffer = MemoryUtil.memByteBuffer(l, newCapacity);
/* 193 */           newBuffer.position(this.vertexInformation.position());
/* 194 */           this.vertexInformation = newBuffer;
/*     */         } 
/*     */         
/* 197 */         MemoryUtil.memCopy(
/* 198 */             MemoryUtil.memAddress(data), 
/* 199 */             MemoryUtil.memAddress(this.vertexInformation), data
/* 200 */             .limit());
/*     */ 
/*     */         
/* 203 */         position = this.vertexInformation.position();
/* 204 */         vertexCount = data.limit() / this.formatStride;
/*     */         
/* 206 */         long info = position & 0xFFFFFFFFL | (vertexCount & 0xFFFFFFFFL) << 32L;
/*     */         
/* 208 */         this.offsets.put(neighborInfo, info);
/* 209 */         this.vertexInformation.position(this.vertexInformation.position() + data.limit());
/*     */         
/* 211 */         buffer.close();
/*     */       } 
/*     */       
/* 214 */       this.provider.clear();
/*     */     } else {
/* 216 */       long info = this.offsets.get(neighborInfo);
/* 217 */       position = (int)(info & 0xFFFFFFFFL);
/* 218 */       vertexCount = (int)(info >>> 32L & 0xFFFFFFFFL);
/*     */     } 
/*     */     
/* 221 */     if (vertexCount > 0) {
/* 222 */       int numBytes = vertexCount * this.formatStride;
/*     */       
/* 224 */       long ptr = ((BufferBuilderExt)blockBuilder).axiom$reserve(numBytes);
/* 225 */       MemoryUtil.memCopy(
/* 226 */           MemoryUtil.memAddress(this.vertexInformation, position), ptr, numBytes);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 231 */       if (this.formatPositionOffset >= 0) {
/* 232 */         long liquidPositionDelta = this.liquidPositionDelta.getOrDefault(neighborInfo, 0L);
/* 233 */         x -= class_2338.method_10061(liquidPositionDelta);
/* 234 */         y -= class_2338.method_10071(liquidPositionDelta);
/* 235 */         z -= class_2338.method_10083(liquidPositionDelta);
/*     */         
/* 237 */         long addr = ptr + this.formatPositionOffset;
/* 238 */         for (int i = 0; i < vertexCount; i++) {
/* 239 */           MemoryUtil.memPutFloat(addr, MemoryUtil.memGetFloat(addr) + x);
/* 240 */           MemoryUtil.memPutFloat(addr + 4L, MemoryUtil.memGetFloat(addr + 4L) + y);
/* 241 */           MemoryUtil.memPutFloat(addr + 8L, MemoryUtil.memGetFloat(addr + 8L) + z);
/*     */           
/* 243 */           addr += this.formatStride;
/*     */         } 
/*     */       } 
/*     */       
/* 247 */       blockBuilder.field_1554 += vertexCount;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\cache\TessellatedBlockCache.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */