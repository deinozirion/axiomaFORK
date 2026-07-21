/*     */ package com.moulberry.axiom.tools.extrude;
/*     */ 
/*     */ import com.moulberry.axiom.AsyncChunkProvider;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ public class ExtrudeShrinkTask
/*     */ {
/*  19 */   public ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*  20 */   public PositionSet shrinkBlocks = new PositionSet();
/*     */   
/*     */   public final class_2338 initialPosition;
/*     */   public final class_2350 direction;
/*     */   public final AsyncChunkProvider chunkProvider;
/*     */   public final class_2680 initialBlockState;
/*     */   public final int includeMode;
/*     */   private final boolean useChunkedBlockRegion;
/*     */   private final boolean displace;
/*     */   private final int count;
/*     */   private final boolean corners;
/*     */   
/*     */   public ExtrudeShrinkTask(class_1937 world, class_2338 initialPosition, class_2350 direction, int includeMode, boolean useChunkedBlockRegion, boolean displace, int count, boolean corners) {
/*  33 */     this.chunkProvider = new AsyncChunkProvider(world);
/*  34 */     this.initialPosition = initialPosition;
/*  35 */     this.initialBlockState = this.chunkProvider.getBlockState(initialPosition);
/*  36 */     this.direction = direction;
/*  37 */     this.includeMode = includeMode;
/*  38 */     this.useChunkedBlockRegion = useChunkedBlockRegion;
/*  39 */     this.displace = displace;
/*  40 */     this.count = Math.max(1, count);
/*  41 */     this.corners = corners;
/*     */   }
/*     */ 
/*     */   
/*     */   public void perform(int until) {
/*  46 */     int[] perpendicular = ExtrudeExpandTask.calculatePerpendicularFaces(this.direction, this.corners);
/*     */     
/*  48 */     switch (this.includeMode) {
/*     */       case 2:
/*  50 */         if (!this.initialBlockState.method_51366())
/*  51 */           return;  break;case 3: if (this.initialBlockState.method_26215()) {
/*     */           return;
/*     */         }
/*     */         break;
/*     */     } 
/*  56 */     int hoverDirX = this.direction.method_10148();
/*  57 */     int hoverDirY = this.direction.method_10164();
/*  58 */     int hoverDirZ = this.direction.method_10165();
/*  59 */     PositionSet checked = new PositionSet();
/*     */     
/*  61 */     MaskElement sourceMaskElement = MaskManager.getSourceMask();
/*  62 */     MaskContext maskContext = new MaskContext(this.chunkProvider);
/*     */     
/*  64 */     int effectiveMode = this.includeMode;
/*     */ 
/*     */     
/*  67 */     if (effectiveMode == 0 && this.initialBlockState.method_26204().method_9595().method_11662().size() == 1) {
/*  68 */       effectiveMode = 1;
/*     */     }
/*     */     
/*  71 */     class_2248 initialBlock = this.initialBlockState.method_26204();
/*     */ 
/*     */     
/*  74 */     class_2338 offset = this.initialPosition.method_10093(this.direction);
/*  75 */     class_2680 offsetBlock = this.chunkProvider.getBlockState(offset);
/*  76 */     if (!offsetBlock.method_51366() && sourceMaskElement.test(maskContext.reset(), this.initialPosition.method_10263(), this.initialPosition
/*  77 */         .method_10264(), this.initialPosition.method_10260())) {
/*  78 */       int xo = this.initialPosition.method_10263();
/*  79 */       int yo = this.initialPosition.method_10264();
/*  80 */       int zo = this.initialPosition.method_10260();
/*  81 */       if (this.useChunkedBlockRegion) {
/*  82 */         this.chunkedBlockRegion.addBlock(xo, yo, zo, class_2246.field_10124.method_9564());
/*     */         
/*  84 */         if (this.displace) {
/*  85 */           int xn = xo - hoverDirX;
/*  86 */           int yn = yo - hoverDirY;
/*  87 */           int zn = zo - hoverDirZ;
/*  88 */           class_2680 negativeBlock = this.chunkProvider.get(xn, yn, zn);
/*  89 */           if (!negativeBlock.method_51366()) {
/*  90 */             class_2680 block = this.chunkProvider.get(xo, yo, zo);
/*  91 */             this.chunkedBlockRegion.addBlock(xn, yn, zn, block);
/*     */           } 
/*     */         } else {
/*  94 */           for (int i = 1; i < this.count; ) {
/*  95 */             int xn = xo - hoverDirX * i;
/*  96 */             int yn = yo - hoverDirY * i;
/*  97 */             int zn = zo - hoverDirZ * i;
/*     */             
/*  99 */             class_2680 blockState = this.chunkProvider.get(xn, yn, zn);
/* 100 */             if (matches(effectiveMode, blockState, initialBlock) && sourceMaskElement.test(maskContext.reset(), xn, yn, zn)) {
/* 101 */               this.chunkedBlockRegion.addBlock(xn, yn, zn, class_2246.field_10124.method_9564());
/*     */               
/*     */               i++;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } else {
/* 108 */         this.shrinkBlocks.add(xo, yo, zo);
/*     */         
/* 110 */         for (int i = 1; i < this.count; ) {
/* 111 */           int xn = xo - hoverDirX * i;
/* 112 */           int yn = yo - hoverDirY * i;
/* 113 */           int zn = zo - hoverDirZ * i;
/*     */           
/* 115 */           class_2680 blockState = this.chunkProvider.get(xn, yn, zn);
/* 116 */           if (matches(effectiveMode, blockState, initialBlock) && sourceMaskElement.test(maskContext.reset(), xn, yn, zn)) {
/* 117 */             this.shrinkBlocks.add(xn, yn, zn);
/*     */             
/*     */             i++;
/*     */           } 
/*     */         } 
/*     */       } 
/* 123 */       checked.add(xo, yo, zo);
/*     */     } else {
/*     */       return;
/*     */     } 
/* 127 */     int fillCount = 1;
/*     */     
/* 129 */     LongArrayFIFOQueue checkQueue = new LongArrayFIFOQueue();
/* 130 */     checkQueue.enqueue(this.initialPosition.method_10063());
/*     */     
/* 132 */     while (!checkQueue.isEmpty() && fillCount < until) {
/* 133 */       long pos = checkQueue.dequeueLong();
/* 134 */       int x = class_2338.method_10061(pos);
/* 135 */       int y = class_2338.method_10071(pos);
/* 136 */       int z = class_2338.method_10083(pos);
/*     */       
/* 138 */       for (int index = 0; index < 12; index += 3) {
/* 139 */         int xo = x + perpendicular[index];
/* 140 */         int yo = y + perpendicular[index + 1];
/* 141 */         int zo = z + perpendicular[index + 2];
/*     */         
/* 143 */         if (checked.add(xo, yo, zo)) {
/* 144 */           class_2680 block = this.chunkProvider.get(xo, yo, zo);
/* 145 */           if (matches(effectiveMode, block, initialBlock) && sourceMaskElement.test(maskContext.reset(), xo, yo, zo)) {
/* 146 */             int xr = xo + hoverDirX;
/* 147 */             int yr = yo + hoverDirY;
/* 148 */             int zr = zo + hoverDirZ;
/*     */             
/* 150 */             offsetBlock = this.chunkProvider.get(xr, yr, zr);
/* 151 */             if (!offsetBlock.method_51366()) {
/* 152 */               if (this.useChunkedBlockRegion) {
/* 153 */                 this.chunkedBlockRegion.addBlock(xo, yo, zo, class_2246.field_10124.method_9564());
/*     */                 
/* 155 */                 if (this.displace) {
/* 156 */                   int xn = xo - hoverDirX;
/* 157 */                   int yn = yo - hoverDirY;
/* 158 */                   int zn = zo - hoverDirZ;
/* 159 */                   class_2680 negativeBlock = this.chunkProvider.get(xn, yn, zn);
/* 160 */                   if (!negativeBlock.method_51366()) {
/* 161 */                     this.chunkedBlockRegion.addBlock(xn, yn, zn, block);
/*     */                   }
/*     */                 } else {
/* 164 */                   for (int i = 1; i < this.count; ) {
/* 165 */                     int xn = xo - hoverDirX * i;
/* 166 */                     int yn = yo - hoverDirY * i;
/* 167 */                     int zn = zo - hoverDirZ * i;
/*     */                     
/* 169 */                     class_2680 blockState = this.chunkProvider.get(xn, yn, zn);
/* 170 */                     if (matches(effectiveMode, blockState, initialBlock) && sourceMaskElement.test(maskContext.reset(), xn, yn, zn)) {
/* 171 */                       this.chunkedBlockRegion.addBlock(xn, yn, zn, class_2246.field_10124.method_9564());
/*     */                       
/*     */                       i++;
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } else {
/* 178 */                 this.shrinkBlocks.add(xo, yo, zo);
/*     */                 
/* 180 */                 for (int i = 1; i < this.count; ) {
/* 181 */                   int xn = xo - hoverDirX * i;
/* 182 */                   int yn = yo - hoverDirY * i;
/* 183 */                   int zn = zo - hoverDirZ * i;
/*     */                   
/* 185 */                   class_2680 blockState = this.chunkProvider.get(xn, yn, zn);
/* 186 */                   if (matches(effectiveMode, blockState, initialBlock) && sourceMaskElement.test(maskContext.reset(), xn, yn, zn)) {
/* 187 */                     this.shrinkBlocks.add(xn, yn, zn);
/*     */                     
/*     */                     i++;
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */               
/* 194 */               checkQueue.enqueue(class_2338.method_10064(xo, yo, zo));
/* 195 */               fillCount++;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean matches(int effectiveMode, class_2680 block, class_2248 initialBlock) {
/* 204 */     switch (effectiveMode) { default: return 
/* 205 */           (block.method_26204() == initialBlock);
/* 206 */       case 1: return (block == this.initialBlockState);
/*     */       case 2: 
/* 208 */       case 3: break; }  return !block.method_26215();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\extrude\ExtrudeShrinkTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */