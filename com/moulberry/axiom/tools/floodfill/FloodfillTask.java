/*     */ package com.moulberry.axiom.tools.floodfill;
/*     */ 
/*     */ import com.moulberry.axiom.AsyncChunkProvider;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.tools.magic_select.MagicSelectionTask;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ public class FloodfillTask
/*     */ {
/*  18 */   protected final PositionSet alreadyChecked = new PositionSet();
/*  19 */   protected final LongArrayFIFOQueue toCheck = new LongArrayFIFOQueue();
/*     */   protected final AsyncChunkProvider chunkProvider;
/*     */   public PositionSet positionSet;
/*     */   private final int propagationFlags;
/*  23 */   public final IntWrapper fillCount = new IntWrapper();
/*  24 */   protected int until = 0;
/*     */   
/*     */   public FloodfillTask(PositionSet positionSet, class_1937 world, class_2338 position, int propagationFlags) {
/*  27 */     this.positionSet = positionSet;
/*  28 */     this.chunkProvider = new AsyncChunkProvider(world);
/*  29 */     this.propagationFlags = propagationFlags;
/*     */     
/*  31 */     tryQueue(position.method_10263(), position.method_10264(), position.method_10260(), 
/*  32 */         MaskManager.getDestMask(), new MaskContext(world));
/*     */   }
/*     */   
/*     */   public void fill(int until) {
/*  36 */     if (until < 0) throw new IllegalArgumentException(); 
/*  37 */     this.until = until;
/*     */     
/*  39 */     IntWrapper count = this.fillCount;
/*  40 */     LongArrayFIFOQueue toCheck = this.toCheck;
/*     */     
/*  42 */     MaskElement maskElement = MaskManager.getDestMask();
/*  43 */     MaskContext maskContext = new MaskContext(this.chunkProvider);
/*     */     
/*  45 */     boolean checkUp = ((this.propagationFlags & MagicSelectionTask.PROPAGATION_FLAG_UP) != 0);
/*  46 */     boolean checkDown = ((this.propagationFlags & MagicSelectionTask.PROPAGATION_FLAG_DOWN) != 0);
/*  47 */     boolean checkHorizontal = ((this.propagationFlags & MagicSelectionTask.PROPAGATION_FLAG_HORIZONTAL) != 0);
/*  48 */     boolean checkCorners = ((this.propagationFlags & MagicSelectionTask.PROPAGATION_FLAG_CORNERS) != 0);
/*     */     
/*  50 */     while (!toCheck.isEmpty() && count.value < until - 8) {
/*  51 */       long pos = toCheck.dequeueLong();
/*     */       
/*  53 */       int x = class_2338.method_10061(pos);
/*  54 */       int y = class_2338.method_10071(pos);
/*  55 */       int z = class_2338.method_10083(pos);
/*     */       
/*  57 */       if (checkDown) {
/*  58 */         tryQueue(x, y - 1, z, maskElement, maskContext);
/*     */       }
/*  60 */       if (checkUp) {
/*  61 */         tryQueue(x, y + 1, z, maskElement, maskContext);
/*     */       }
/*  63 */       if (checkHorizontal) {
/*  64 */         tryQueue(x - 1, y, z, maskElement, maskContext);
/*  65 */         tryQueue(x + 1, y, z, maskElement, maskContext);
/*  66 */         tryQueue(x, y, z - 1, maskElement, maskContext);
/*  67 */         tryQueue(x, y, z + 1, maskElement, maskContext);
/*     */         
/*  69 */         if (checkCorners) {
/*     */           
/*  71 */           tryQueue(x - 1, y, z - 1, maskElement, maskContext);
/*  72 */           tryQueue(x - 1, y, z + 1, maskElement, maskContext);
/*  73 */           tryQueue(x + 1, y, z - 1, maskElement, maskContext);
/*  74 */           tryQueue(x + 1, y, z + 1, maskElement, maskContext);
/*  75 */           if (checkDown) {
/*  76 */             tryQueue(x - 1, y - 1, z, maskElement, maskContext);
/*  77 */             tryQueue(x + 1, y - 1, z, maskElement, maskContext);
/*     */           } 
/*  79 */           if (checkUp) {
/*  80 */             tryQueue(x - 1, y + 1, z, maskElement, maskContext);
/*  81 */             tryQueue(x + 1, y + 1, z, maskElement, maskContext);
/*     */           } 
/*  83 */           if (checkDown) {
/*  84 */             tryQueue(x, y - 1, z - 1, maskElement, maskContext);
/*  85 */             tryQueue(x, y - 1, z + 1, maskElement, maskContext);
/*     */           } 
/*  87 */           if (checkUp) {
/*  88 */             tryQueue(x, y + 1, z - 1, maskElement, maskContext);
/*  89 */             tryQueue(x, y + 1, z + 1, maskElement, maskContext);
/*     */           } 
/*     */           
/*  92 */           if (checkDown) {
/*  93 */             tryQueue(x - 1, y - 1, z - 1, maskElement, maskContext);
/*  94 */             tryQueue(x + 1, y - 1, z - 1, maskElement, maskContext);
/*  95 */             tryQueue(x - 1, y - 1, z + 1, maskElement, maskContext);
/*  96 */             tryQueue(x + 1, y - 1, z + 1, maskElement, maskContext);
/*     */           } 
/*  98 */           if (checkUp) {
/*  99 */             tryQueue(x - 1, y + 1, z - 1, maskElement, maskContext);
/* 100 */             tryQueue(x + 1, y + 1, z - 1, maskElement, maskContext);
/* 101 */             tryQueue(x - 1, y + 1, z + 1, maskElement, maskContext);
/* 102 */             tryQueue(x + 1, y + 1, z + 1, maskElement, maskContext);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 108 */     while (!toCheck.isEmpty() && count.value < until) {
/* 109 */       long pos = toCheck.dequeueLong();
/*     */       
/* 111 */       int x = class_2338.method_10061(pos);
/* 112 */       int y = class_2338.method_10071(pos);
/* 113 */       int z = class_2338.method_10083(pos);
/*     */       
/* 115 */       tryQueue(x, y - 1, z, maskElement, maskContext);
/* 116 */       if (count.value >= until)
/* 117 */         break;  tryQueue(x - 1, y, z, maskElement, maskContext);
/* 118 */       if (count.value >= until)
/* 119 */         break;  tryQueue(x + 1, y, z, maskElement, maskContext);
/* 120 */       if (count.value >= until)
/* 121 */         break;  tryQueue(x, y, z - 1, maskElement, maskContext);
/* 122 */       if (count.value >= until)
/* 123 */         break;  tryQueue(x, y, z + 1, maskElement, maskContext);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void tryQueue(int x1, int y1, int z1, MaskElement maskElement, MaskContext maskContext) {
/* 129 */     if (this.alreadyChecked.add(x1, y1, z1)) {
/* 130 */       class_2680 blockState = this.chunkProvider.get(x1, y1, z1);
/* 131 */       if (blockState.method_26204() == class_2246.field_10243)
/* 132 */         return;  if (!blockState.method_51366()) {
/* 133 */         if (!maskElement.test(maskContext.reset(), x1, y1, z1))
/* 134 */           return;  this.toCheck.enqueue(class_2338.method_10064(x1, y1, z1));
/* 135 */         this.positionSet.add(x1, y1, z1);
/* 136 */         this.fillCount.value++;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\floodfill\FloodfillTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */