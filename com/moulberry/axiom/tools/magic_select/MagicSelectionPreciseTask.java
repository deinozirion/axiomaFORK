/*     */ package com.moulberry.axiom.tools.magic_select;
/*     */ 
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ public class MagicSelectionPreciseTask
/*     */ {
/*  13 */   protected final PositionSet alreadyChecked = new PositionSet();
/*  14 */   protected final LongArrayFIFOQueue toCheck = new LongArrayFIFOQueue();
/*     */   protected final class_1937 world;
/*     */   public PositionSet positionSet;
/*     */   public final int compareMode;
/*     */   public class_2248 originalBlock;
/*     */   public class_2680 originalBlockState;
/*  20 */   public final IntWrapper fillCount = new IntWrapper();
/*  21 */   protected int until = 0;
/*     */   
/*     */   public MagicSelectionPreciseTask(PositionSet positionSet, class_1937 world, class_2338 position, int compareMode) {
/*  24 */     this.originalBlockState = world.method_8320(position);
/*  25 */     this.originalBlock = this.originalBlockState.method_26204();
/*  26 */     this.positionSet = positionSet;
/*  27 */     this.world = world;
/*  28 */     this.compareMode = compareMode;
/*     */     
/*  30 */     if (this.compareMode == 2 && !this.originalBlockState.method_51366()) {
/*     */       return;
/*     */     }
/*     */     
/*  34 */     this.positionSet.add(position.method_10263(), position.method_10264(), position.method_10260());
/*  35 */     this.fillCount.value++;
/*     */     
/*  37 */     this.toCheck.enqueue(class_2338.method_10064(position.method_10263(), position.method_10264(), position.method_10260()));
/*  38 */     this.alreadyChecked.add(position.method_10263(), position.method_10264(), position.method_10260());
/*     */   }
/*     */   
/*     */   public void fill(int until) {
/*  42 */     if (until < 0) throw new IllegalArgumentException(); 
/*  43 */     this.until = until;
/*     */     
/*  45 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/*  47 */     IntWrapper count = this.fillCount;
/*  48 */     LongArrayFIFOQueue toCheck = this.toCheck;
/*     */     
/*  50 */     while (!toCheck.isEmpty() && count.value < until) {
/*  51 */       long pos = toCheck.dequeueLong();
/*     */       
/*  53 */       int x = class_2338.method_10061(pos);
/*  54 */       int y = class_2338.method_10071(pos);
/*  55 */       int z = class_2338.method_10083(pos);
/*     */ 
/*     */       
/*  58 */       tryQueue(mutableBlockPos, x - 1, y, z);
/*  59 */       tryQueue(mutableBlockPos, x + 1, y, z);
/*  60 */       tryQueue(mutableBlockPos, x, y, z - 1);
/*  61 */       tryQueue(mutableBlockPos, x, y, z + 1);
/*  62 */       tryQueue(mutableBlockPos, x, y - 1, z);
/*  63 */       tryQueue(mutableBlockPos, x, y + 1, z);
/*     */ 
/*     */       
/*  66 */       tryQueue(mutableBlockPos, x - 1, y, z - 1);
/*  67 */       tryQueue(mutableBlockPos, x - 1, y, z + 1);
/*  68 */       tryQueue(mutableBlockPos, x - 1, y - 1, z);
/*  69 */       tryQueue(mutableBlockPos, x - 1, y + 1, z);
/*  70 */       tryQueue(mutableBlockPos, x + 1, y, z - 1);
/*  71 */       tryQueue(mutableBlockPos, x + 1, y, z + 1);
/*  72 */       tryQueue(mutableBlockPos, x + 1, y - 1, z);
/*  73 */       tryQueue(mutableBlockPos, x + 1, y + 1, z);
/*  74 */       tryQueue(mutableBlockPos, x, y - 1, z - 1);
/*  75 */       tryQueue(mutableBlockPos, x, y + 1, z - 1);
/*  76 */       tryQueue(mutableBlockPos, x, y - 1, z + 1);
/*  77 */       tryQueue(mutableBlockPos, x, y + 1, z + 1);
/*     */ 
/*     */       
/*  80 */       tryQueue(mutableBlockPos, x - 1, y - 1, z - 1);
/*  81 */       tryQueue(mutableBlockPos, x - 1, y + 1, z - 1);
/*  82 */       tryQueue(mutableBlockPos, x - 1, y - 1, z + 1);
/*  83 */       tryQueue(mutableBlockPos, x - 1, y + 1, z + 1);
/*  84 */       tryQueue(mutableBlockPos, x + 1, y - 1, z - 1);
/*  85 */       tryQueue(mutableBlockPos, x + 1, y + 1, z - 1);
/*  86 */       tryQueue(mutableBlockPos, x + 1, y - 1, z + 1);
/*  87 */       tryQueue(mutableBlockPos, x + 1, y + 1, z + 1);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void tryQueue(class_2338.class_2339 mutableBlockPos, int x1, int y1, int z1) {
/*  92 */     if (this.fillCount.value >= this.until)
/*  93 */       return;  if (this.alreadyChecked.add(x1, y1, z1)) {
/*  94 */       class_2680 blockState = this.world.method_8320((class_2338)mutableBlockPos.method_10103(x1, y1, z1));
/*  95 */       switch (this.compareMode) { default:
/*  96 */           if (blockState.method_26204() == this.originalBlock)
/*  97 */             break;  return;case 1: if (blockState == this.originalBlockState)
/*  98 */             break;  return;case 2: if (blockState.method_51366())
/*     */             break;  return; }
/* 100 */        this.toCheck.enqueue(class_2338.method_10064(x1, y1, z1));
/* 101 */       this.positionSet.add(x1, y1, z1);
/* 102 */       this.fillCount.value++;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\magic_select\MagicSelectionPreciseTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */