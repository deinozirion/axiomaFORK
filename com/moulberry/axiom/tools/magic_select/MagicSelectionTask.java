/*     */ package com.moulberry.axiom.tools.magic_select;
/*     */ 
/*     */ import com.moulberry.axiom.AsyncChunkProvider;
/*     */ import com.moulberry.axiom.block_maps.FamilyMap;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ 
/*     */ public class MagicSelectionTask
/*     */ {
/*  18 */   public static int PROPAGATION_FLAG_UP = 1;
/*  19 */   public static int PROPAGATION_FLAG_DOWN = 2;
/*  20 */   public static int PROPAGATION_FLAG_HORIZONTAL = 4;
/*  21 */   public static int PROPAGATION_FLAG_CORNERS = 8;
/*     */   
/*  23 */   protected final PositionSet alreadyChecked = new PositionSet();
/*  24 */   protected final LongArrayFIFOQueue toCheck = new LongArrayFIFOQueue();
/*     */   protected final AsyncChunkProvider chunkProvider;
/*     */   public PositionSet positionSet;
/*     */   private final int compareMode;
/*     */   private class_2248 originalBlock;
/*     */   protected class_2680 originalBlockState;
/*     */   private FamilyMap.AxiomBlockFamily originalBlockFamily;
/*     */   protected MaskContext maskContext;
/*     */   protected MaskElement maskElement;
/*  33 */   protected int propagationFlags = 0;
/*     */   
/*  35 */   public final IntWrapper fillCount = new IntWrapper();
/*  36 */   protected int until = 0;
/*     */   
/*     */   public MagicSelectionTask(PositionSet positionSet, class_1937 world, class_2338 position, int compareMode, MaskElement maskElement, int propagationFlags) {
/*  39 */     this.originalBlockState = world.method_8320(position);
/*  40 */     this.originalBlock = this.originalBlockState.method_26204();
/*  41 */     this.originalBlockFamily = FamilyMap.getFamilyFor(this.originalBlockState.method_26204());
/*  42 */     this.positionSet = positionSet;
/*  43 */     this.chunkProvider = new AsyncChunkProvider(world);
/*  44 */     this.compareMode = compareMode;
/*  45 */     this.propagationFlags = propagationFlags;
/*     */     
/*  47 */     if (this.compareMode == 2 && !this.originalBlockState.method_51366()) {
/*     */       return;
/*     */     }
/*     */     
/*  51 */     this.maskContext = new MaskContext(this.chunkProvider);
/*  52 */     this.maskElement = maskElement;
/*     */     
/*  54 */     if (this.maskElement.test(this.maskContext.reset(), position.method_10263(), position.method_10264(), position.method_10260())) {
/*  55 */       this.positionSet.add(position.method_10263(), position.method_10264(), position.method_10260());
/*  56 */       this.fillCount.value++;
/*     */       
/*  58 */       this.toCheck.enqueue(class_2338.method_10064(position.method_10263(), position.method_10264(), position.method_10260()));
/*  59 */       this.alreadyChecked.add(position.method_10263(), position.method_10264(), position.method_10260());
/*     */     } 
/*     */   }
/*     */   
/*     */   protected boolean matches(class_2680 blockState) {
/*  64 */     switch (this.compareMode) { default: return 
/*  65 */           (blockState.method_26204() == this.originalBlock);
/*  66 */       case 1: return (blockState == this.originalBlockState);
/*     */       case 2: 
/*     */       case 3:
/*  69 */         return (blockState.method_26204() == this.originalBlock) ? true : (
/*     */           
/*  71 */           (this.originalBlockFamily != null) ? (
/*  72 */           (FamilyMap.getFamilyFor(blockState.method_26204()) == this.originalBlockFamily)) : false);
/*     */       
/*     */       case 4:
/*     */         break; }
/*     */     
/*  77 */     return !blockState.method_26215();
/*     */   }
/*     */ 
/*     */   
/*     */   public void fill(int until) {
/*  82 */     if (until < 0) throw new IllegalArgumentException(); 
/*  83 */     this.until = until;
/*     */     
/*  85 */     IntWrapper count = this.fillCount;
/*  86 */     LongArrayFIFOQueue toCheck = this.toCheck;
/*     */     
/*  88 */     boolean checkUp = ((this.propagationFlags & PROPAGATION_FLAG_UP) != 0);
/*  89 */     boolean checkDown = ((this.propagationFlags & PROPAGATION_FLAG_DOWN) != 0);
/*     */ 
/*     */     
/*  92 */     if ((this.propagationFlags & PROPAGATION_FLAG_HORIZONTAL) == 0) {
/*  93 */       if (!checkUp && !checkDown) {
/*     */         return;
/*     */       }
/*     */       
/*  97 */       while (!toCheck.isEmpty() && count.value < until) {
/*  98 */         long pos = toCheck.dequeueLong();
/*     */         
/* 100 */         int x = class_2338.method_10061(pos);
/* 101 */         int y = class_2338.method_10071(pos);
/* 102 */         int z = class_2338.method_10083(pos);
/*     */         
/* 104 */         if (checkDown) {
/* 105 */           tryQueueCautious(x, y - 1, z);
/*     */         }
/* 107 */         if (checkUp) {
/* 108 */           tryQueueCautious(x, y + 1, z);
/*     */         }
/*     */       } 
/*     */       
/*     */       return;
/*     */     } 
/* 114 */     boolean checkCorner = ((this.propagationFlags & PROPAGATION_FLAG_CORNERS) != 0);
/*     */     
/* 116 */     while (!toCheck.isEmpty() && count.value < until - 27) {
/* 117 */       long pos = toCheck.dequeueLong();
/*     */       
/* 119 */       int x = class_2338.method_10061(pos);
/* 120 */       int y = class_2338.method_10071(pos);
/* 121 */       int z = class_2338.method_10083(pos);
/*     */ 
/*     */       
/* 124 */       boolean hasMinusX = tryQueueContains(x - 1, y, z);
/* 125 */       boolean hasPlusX = tryQueueContains(x + 1, y, z);
/* 126 */       boolean hasMinusZ = tryQueueContains(x, y, z - 1);
/* 127 */       boolean hasPlusZ = tryQueueContains(x, y, z + 1);
/* 128 */       boolean hasMinusY = checkDown ? tryQueueContains(x, y - 1, z) : true;
/* 129 */       boolean hasPlusY = checkUp ? tryQueueContains(x, y + 1, z) : true;
/*     */ 
/*     */       
/* 132 */       if (!checkCorner) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */       
/* 137 */       if (hasMinusX && hasPlusX && hasMinusZ && hasPlusZ && hasMinusY && hasPlusY) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */       
/* 142 */       if (!hasMinusX) {
/* 143 */         if (!hasMinusZ && 
/* 144 */           !tryQueueContains(x - 1, y, z - 1)) {
/* 145 */           if (!hasMinusY) {
/* 146 */             tryQueue(x - 1, y - 1, z - 1);
/*     */           }
/* 148 */           if (!hasPlusY) {
/* 149 */             tryQueue(x - 1, y + 1, z - 1);
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/* 154 */         if (!hasPlusZ && 
/* 155 */           !tryQueueContains(x - 1, y, z + 1)) {
/* 156 */           if (!hasMinusY) {
/* 157 */             tryQueue(x - 1, y - 1, z + 1);
/*     */           }
/* 159 */           if (!hasPlusY) {
/* 160 */             tryQueue(x - 1, y + 1, z + 1);
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/* 165 */         if (!hasMinusY) {
/* 166 */           tryQueue(x - 1, y - 1, z);
/*     */         }
/* 168 */         if (!hasPlusY) {
/* 169 */           tryQueue(x - 1, y + 1, z);
/*     */         }
/*     */       } 
/* 172 */       if (!hasPlusX) {
/* 173 */         if (!hasMinusZ && 
/* 174 */           !tryQueueContains(x + 1, y, z - 1)) {
/* 175 */           if (!hasMinusY) {
/* 176 */             tryQueue(x + 1, y - 1, z - 1);
/*     */           }
/* 178 */           if (!hasPlusY) {
/* 179 */             tryQueue(x + 1, y + 1, z - 1);
/*     */           }
/*     */         } 
/*     */         
/* 183 */         if (!hasPlusZ && 
/* 184 */           !tryQueueContains(x + 1, y, z + 1)) {
/* 185 */           if (!hasMinusY) {
/* 186 */             tryQueue(x + 1, y - 1, z + 1);
/*     */           }
/* 188 */           if (!hasPlusY) {
/* 189 */             tryQueue(x + 1, y + 1, z + 1);
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/* 194 */         if (!hasMinusY) {
/* 195 */           tryQueue(x + 1, y - 1, z);
/*     */         }
/* 197 */         if (!hasPlusY) {
/* 198 */           tryQueue(x + 1, y + 1, z);
/*     */         }
/*     */       } 
/*     */       
/* 202 */       if (!hasMinusZ) {
/* 203 */         if (!hasMinusY) {
/* 204 */           tryQueue(x, y - 1, z - 1);
/*     */         }
/* 206 */         if (!hasPlusY) {
/* 207 */           tryQueue(x, y + 1, z - 1);
/*     */         }
/*     */       } 
/* 210 */       if (!hasPlusZ) {
/* 211 */         if (!hasMinusY) {
/* 212 */           tryQueue(x, y - 1, z + 1);
/*     */         }
/* 214 */         if (!hasPlusY) {
/* 215 */           tryQueue(x, y + 1, z + 1);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 220 */     while (!toCheck.isEmpty() && count.value < until) {
/* 221 */       long pos = toCheck.dequeueLong();
/*     */       
/* 223 */       int x = class_2338.method_10061(pos);
/* 224 */       int y = class_2338.method_10071(pos);
/* 225 */       int z = class_2338.method_10083(pos);
/*     */ 
/*     */       
/* 228 */       tryQueueCautious(x - 1, y, z);
/* 229 */       tryQueueCautious(x + 1, y, z);
/* 230 */       tryQueueCautious(x, y, z - 1);
/* 231 */       tryQueueCautious(x, y, z + 1);
/* 232 */       if (checkDown) {
/* 233 */         tryQueueCautious(x, y - 1, z);
/*     */       }
/* 235 */       if (checkUp) {
/* 236 */         tryQueueCautious(x, y + 1, z);
/*     */       }
/*     */       
/* 239 */       if (checkCorner) {
/*     */         
/* 241 */         tryQueueCautious(x - 1, y, z - 1);
/* 242 */         tryQueueCautious(x - 1, y, z + 1);
/* 243 */         tryQueueCautious(x + 1, y, z - 1);
/* 244 */         tryQueueCautious(x + 1, y, z + 1);
/* 245 */         if (checkDown) {
/* 246 */           tryQueueCautious(x - 1, y - 1, z);
/* 247 */           tryQueueCautious(x + 1, y - 1, z);
/*     */         } 
/* 249 */         if (checkUp) {
/* 250 */           tryQueueCautious(x - 1, y + 1, z);
/* 251 */           tryQueueCautious(x + 1, y + 1, z);
/*     */         } 
/* 253 */         if (checkDown) {
/* 254 */           tryQueueCautious(x, y - 1, z - 1);
/* 255 */           tryQueueCautious(x, y - 1, z + 1);
/*     */         } 
/* 257 */         if (checkUp) {
/* 258 */           tryQueueCautious(x, y + 1, z - 1);
/* 259 */           tryQueueCautious(x, y + 1, z + 1);
/*     */         } 
/*     */         
/* 262 */         if (checkDown) {
/* 263 */           tryQueueCautious(x - 1, y - 1, z - 1);
/* 264 */           tryQueueCautious(x + 1, y - 1, z - 1);
/* 265 */           tryQueueCautious(x - 1, y - 1, z + 1);
/* 266 */           tryQueueCautious(x + 1, y - 1, z + 1);
/*     */         } 
/* 268 */         if (checkUp) {
/* 269 */           tryQueueCautious(x - 1, y + 1, z - 1);
/* 270 */           tryQueueCautious(x + 1, y + 1, z - 1);
/* 271 */           tryQueueCautious(x - 1, y + 1, z + 1);
/* 272 */           tryQueueCautious(x + 1, y + 1, z + 1);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void tryQueue(int x1, int y1, int z1) {
/* 279 */     if (this.alreadyChecked.add(x1, y1, z1)) {
/* 280 */       class_2680 blockState = this.chunkProvider.get(x1, y1, z1);
/* 281 */       if (matches(blockState) && this.maskElement.test(this.maskContext.reset(), x1, y1, z1)) {
/* 282 */         this.toCheck.enqueue(class_2338.method_10064(x1, y1, z1));
/* 283 */         this.positionSet.add(x1, y1, z1);
/* 284 */         this.fillCount.value++;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void tryQueueCautious(int x1, int y1, int z1) {
/* 290 */     if (this.fillCount.value >= this.until)
/* 291 */       return;  if (this.alreadyChecked.add(x1, y1, z1)) {
/* 292 */       class_2680 blockState = this.chunkProvider.get(x1, y1, z1);
/* 293 */       if (matches(blockState) && this.maskElement.test(this.maskContext.reset(), x1, y1, z1)) {
/* 294 */         this.toCheck.enqueue(class_2338.method_10064(x1, y1, z1));
/* 295 */         this.positionSet.add(x1, y1, z1);
/* 296 */         this.fillCount.value++;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean tryQueueContains(int x1, int y1, int z1) {
/* 302 */     if (this.alreadyChecked.add(x1, y1, z1)) {
/* 303 */       class_2680 blockState = this.chunkProvider.get(x1, y1, z1);
/* 304 */       if (matches(blockState) && this.maskElement.test(this.maskContext.reset(), x1, y1, z1)) {
/* 305 */         this.toCheck.enqueue(class_2338.method_10064(x1, y1, z1));
/* 306 */         this.positionSet.add(x1, y1, z1);
/* 307 */         this.fillCount.value++;
/* 308 */         return true;
/*     */       } 
/* 310 */       return false;
/*     */     } 
/*     */     
/* 313 */     return this.positionSet.contains(x1, y1, z1);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\magic_select\MagicSelectionTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */