/*     */ package com.moulberry.axiom.tools.magic_select;
/*     */ 
/*     */ import com.moulberry.axiom.collections.LevelPredicateSet;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_4970;
/*     */ 
/*     */ public class MagicSelectionSurfaceTask extends MagicSelectionTask {
/*     */   private final LevelPredicateSet airBlockPredicateSet;
/*     */   
/*     */   public MagicSelectionSurfaceTask(PositionSet positionSet, class_1937 world, class_2338 position, int compareMode, MaskElement maskElement, int propagationFlags) {
/*  17 */     super(positionSet, world, position, compareMode, maskElement, propagationFlags);
/*     */     
/*  19 */     if (this.originalBlockState.method_51366()) {
/*  20 */       this.airBlockPredicateSet = new LevelPredicateSet(this.chunkProvider, state -> !state.method_51366());
/*     */     } else {
/*  22 */       this.airBlockPredicateSet = new LevelPredicateSet(this.chunkProvider, class_4970.class_4971::method_26215);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void fill(int until) {
/*  27 */     if (until < 0) throw new IllegalArgumentException();
/*     */     
/*  29 */     IntWrapper count = this.fillCount;
/*  30 */     count.value--;
/*  31 */     LongArrayFIFOQueue toCheck = this.toCheck;
/*     */     
/*  33 */     boolean checkUp = ((this.propagationFlags & PROPAGATION_FLAG_UP) != 0);
/*  34 */     boolean checkDown = ((this.propagationFlags & PROPAGATION_FLAG_DOWN) != 0);
/*  35 */     boolean checkHorz = ((this.propagationFlags & PROPAGATION_FLAG_HORIZONTAL) != 0);
/*  36 */     boolean checkCorners = ((this.propagationFlags & PROPAGATION_FLAG_CORNERS) != 0);
/*     */     
/*  38 */     while (!toCheck.isEmpty() && count.value < until) {
/*  39 */       long pos = toCheck.dequeueLong();
/*     */       
/*  41 */       int x = class_2338.method_10061(pos);
/*  42 */       int y = class_2338.method_10071(pos);
/*  43 */       int z = class_2338.method_10083(pos);
/*     */       
/*  45 */       if (this.airBlockPredicateSet.contains(x + 1, y, z) || this.airBlockPredicateSet
/*  46 */         .contains(x - 1, y, z) || this.airBlockPredicateSet
/*  47 */         .contains(x, y + 1, z) || this.airBlockPredicateSet
/*  48 */         .contains(x, y - 1, z) || this.airBlockPredicateSet
/*  49 */         .contains(x, y, z + 1) || this.airBlockPredicateSet
/*  50 */         .contains(x, y, z - 1)) {
/*  51 */         this.positionSet.add(x, y, z);
/*  52 */         count.value++;
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  57 */         if (!checkHorz) {
/*  58 */           if (checkDown) {
/*  59 */             tryQueue(x, y - 1, z);
/*     */           }
/*  61 */           if (checkUp) {
/*  62 */             tryQueue(x, y + 1, z);
/*     */           }
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/*  68 */         tryQueue(x - 1, y, z);
/*  69 */         tryQueue(x + 1, y, z);
/*  70 */         tryQueue(x, y, z - 1);
/*  71 */         tryQueue(x, y, z + 1);
/*  72 */         if (checkDown) {
/*  73 */           tryQueue(x, y - 1, z);
/*     */         }
/*  75 */         if (checkUp) {
/*  76 */           tryQueue(x, y + 1, z);
/*     */         }
/*     */         
/*  79 */         if (!checkCorners) {
/*     */           continue;
/*     */         }
/*     */ 
/*     */         
/*  84 */         tryQueue(x - 1, y, z - 1);
/*  85 */         tryQueue(x - 1, y, z + 1);
/*  86 */         tryQueue(x + 1, y, z - 1);
/*  87 */         tryQueue(x + 1, y, z + 1);
/*  88 */         if (checkDown) {
/*  89 */           tryQueue(x - 1, y - 1, z);
/*  90 */           tryQueue(x + 1, y - 1, z);
/*     */         } 
/*  92 */         if (checkUp) {
/*  93 */           tryQueue(x - 1, y + 1, z);
/*  94 */           tryQueue(x + 1, y + 1, z);
/*     */         } 
/*  96 */         if (checkDown) {
/*  97 */           tryQueue(x, y - 1, z - 1);
/*  98 */           tryQueue(x, y - 1, z + 1);
/*     */         } 
/* 100 */         if (checkUp) {
/* 101 */           tryQueue(x, y + 1, z - 1);
/* 102 */           tryQueue(x, y + 1, z + 1);
/*     */         } 
/*     */         
/* 105 */         if (checkDown) {
/* 106 */           tryQueue(x - 1, y - 1, z - 1);
/* 107 */           tryQueue(x + 1, y - 1, z - 1);
/* 108 */           tryQueue(x - 1, y - 1, z + 1);
/* 109 */           tryQueue(x + 1, y - 1, z + 1);
/*     */         } 
/* 111 */         if (checkUp) {
/* 112 */           tryQueue(x - 1, y + 1, z - 1);
/* 113 */           tryQueue(x + 1, y + 1, z - 1);
/* 114 */           tryQueue(x - 1, y + 1, z + 1);
/* 115 */           tryQueue(x + 1, y + 1, z + 1);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   private void tryQueue(int x1, int y1, int z1) {
/* 121 */     if (this.alreadyChecked.add(x1, y1, z1)) {
/* 122 */       class_2680 blockState = this.chunkProvider.get(x1, y1, z1);
/*     */       
/* 124 */       if (matches(blockState) && this.maskElement.test(this.maskContext.reset(), x1, y1, z1))
/* 125 */         this.toCheck.enqueue(class_2338.method_10064(x1, y1, z1)); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\magic_select\MagicSelectionSurfaceTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */