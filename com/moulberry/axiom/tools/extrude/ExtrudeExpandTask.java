/*     */ package com.moulberry.axiom.tools.extrude;
/*     */ 
/*     */ import com.moulberry.axiom.AsyncChunkProvider;
/*     */ import com.moulberry.axiom.collections.Position2ObjectMap;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ public class ExtrudeExpandTask
/*     */ {
/*  18 */   public Position2ObjectMap<class_2680> expandBlocks = new Position2ObjectMap(k -> new class_2680[4096]);
/*     */   public final class_2338 initialPosition;
/*     */   public final class_2350 direction;
/*     */   public final AsyncChunkProvider chunkProvider;
/*     */   public final class_2680 initialBlockState;
/*     */   public final int includeMode;
/*     */   private final boolean displace;
/*     */   private final int count;
/*     */   private final boolean corners;
/*     */   
/*     */   public ExtrudeExpandTask(class_1937 world, class_2338 initialPosition, class_2350 direction, int includeMode, boolean displace, int count, boolean corners) {
/*  29 */     this.chunkProvider = new AsyncChunkProvider(world);
/*  30 */     this.initialPosition = initialPosition;
/*  31 */     this.initialBlockState = this.chunkProvider.getBlockState(initialPosition);
/*  32 */     this.direction = direction;
/*  33 */     this.includeMode = includeMode;
/*  34 */     this.displace = displace;
/*  35 */     this.count = Math.max(1, count);
/*  36 */     this.corners = corners;
/*     */   }
/*     */   
/*     */   public static int[] calculatePerpendicularFaces(class_2350 direction, boolean corners) {
/*  40 */     int[] perpendicular = corners ? new int[24] : new int[12];
/*  41 */     int perpendicularIndex = 0;
/*  42 */     for (class_2350 face : class_2350.values()) {
/*  43 */       if (face.method_10166() != direction.method_10166()) {
/*  44 */         perpendicular[perpendicularIndex++] = face.method_10148();
/*  45 */         perpendicular[perpendicularIndex++] = face.method_10164();
/*  46 */         perpendicular[perpendicularIndex++] = face.method_10165();
/*     */         
/*  48 */         if (corners)
/*  49 */           for (class_2350 corner : class_2350.values()) {
/*  50 */             if (corner.ordinal() > face.ordinal())
/*     */             {
/*     */ 
/*     */               
/*  54 */               if (corner.method_10166() != direction.method_10166() && corner.method_10166() != face.method_10166()) {
/*  55 */                 perpendicular[perpendicularIndex++] = face.method_10148() + corner.method_10148();
/*  56 */                 perpendicular[perpendicularIndex++] = face.method_10164() + corner.method_10164();
/*  57 */                 perpendicular[perpendicularIndex++] = face.method_10165() + corner.method_10165();
/*     */               } 
/*     */             }
/*     */           }  
/*     */       } 
/*     */     } 
/*  63 */     return perpendicular;
/*     */   }
/*     */   
/*     */   public void perform(int until) {
/*  67 */     int[] perpendicular = calculatePerpendicularFaces(this.direction, this.corners);
/*     */     
/*  69 */     switch (this.includeMode) {
/*     */       case 2:
/*  71 */         if (!this.initialBlockState.method_51366())
/*  72 */           return;  break;case 3: if (this.initialBlockState.method_26215()) {
/*     */           return;
/*     */         }
/*     */         break;
/*     */     } 
/*  77 */     int hoverDirX = this.direction.method_10148();
/*  78 */     int hoverDirY = this.direction.method_10164();
/*  79 */     int hoverDirZ = this.direction.method_10165();
/*  80 */     PositionSet checked = new PositionSet();
/*     */     
/*  82 */     MaskElement sourceMaskElement = MaskManager.getSourceMask();
/*  83 */     MaskContext maskContext = new MaskContext(this.chunkProvider);
/*     */     
/*  85 */     if (!sourceMaskElement.test(maskContext.reset(), this.initialPosition.method_10263(), this.initialPosition
/*  86 */         .method_10264(), this.initialPosition.method_10260())) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/*  91 */     class_2338 offset = this.initialPosition.method_10093(this.direction);
/*  92 */     class_2680 offsetBlock = this.chunkProvider.getBlockState(offset);
/*  93 */     if (!offsetBlock.method_51366()) {
/*  94 */       int xo = offset.method_10263();
/*  95 */       int yo = offset.method_10264();
/*  96 */       int zo = offset.method_10260();
/*  97 */       this.expandBlocks.put(xo, yo, zo, this.initialBlockState);
/*  98 */       if (this.displace) {
/*  99 */         int xn = xo - hoverDirX;
/* 100 */         int yn = yo - hoverDirY;
/* 101 */         int zn = zo - hoverDirZ;
/* 102 */         class_2680 negativeBlock = this.chunkProvider.get(xn, yn, zn);
/* 103 */         if (!negativeBlock.method_51366()) {
/* 104 */           this.expandBlocks.put(xo, yo, zo, negativeBlock);
/*     */         }
/*     */       } else {
/* 107 */         for (int i = 1; i < this.count; i++) {
/* 108 */           int xn = xo + hoverDirX * i;
/* 109 */           int yn = yo + hoverDirY * i;
/* 110 */           int zn = zo + hoverDirZ * i;
/* 111 */           class_2680 blockState = this.chunkProvider.get(xn, yn, zn);
/* 112 */           if (blockState.method_51366()) {
/*     */             break;
/*     */           }
/* 115 */           this.expandBlocks.put(xn, yn, zn, this.initialBlockState);
/*     */         } 
/*     */       } 
/*     */       
/* 119 */       checked.add(xo, yo, zo);
/*     */     } else {
/*     */       return;
/*     */     } 
/* 123 */     int fillCount = 1;
/*     */     
/* 125 */     LongArrayFIFOQueue checkQueue = new LongArrayFIFOQueue();
/* 126 */     checkQueue.enqueue(this.initialPosition.method_10063());
/*     */     
/* 128 */     int effectiveMode = this.includeMode;
/*     */ 
/*     */     
/* 131 */     if (effectiveMode == 0 && this.initialBlockState.method_26204().method_9595().method_11662().size() == 1) {
/* 132 */       effectiveMode = 1;
/*     */     }
/*     */     
/* 135 */     class_2248 initialBlock = this.initialBlockState.method_26204();
/*     */     
/* 137 */     while (!checkQueue.isEmpty() && fillCount < until) {
/* 138 */       long pos = checkQueue.dequeueLong();
/* 139 */       int x = class_2338.method_10061(pos);
/* 140 */       int y = class_2338.method_10071(pos);
/* 141 */       int z = class_2338.method_10083(pos);
/*     */       
/* 143 */       for (int index = 0; index < perpendicular.length; index += 3) {
/* 144 */         int xo = x + perpendicular[index];
/* 145 */         int yo = y + perpendicular[index + 1];
/* 146 */         int zo = z + perpendicular[index + 2];
/*     */         
/* 148 */         if (checked.add(xo, yo, zo)) {
/* 149 */           class_2680 block = this.chunkProvider.get(xo, yo, zo);
/* 150 */           switch (effectiveMode) {
/*     */             default:
/*     */             
/*     */             case 1:
/*     */             
/*     */             case 2:
/*     */             
/*     */             case 3:
/*     */             
/*     */           } 
/*     */         } 
/*     */         continue;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\extrude\ExtrudeExpandTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */