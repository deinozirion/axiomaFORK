/*     */ package com.moulberry.axiom.block_maps;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ForkJoinTask;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_5819;
/*     */ import net.minecraft.class_776;
/*     */ import net.minecraft.class_7764;
/*     */ import net.minecraft.class_777;
/*     */ 
/*     */ public class BlockColourComputation {
/*     */   public static final class BlockColourResult extends Record {
/*     */     private final class_2680 blockState;
/*     */     private final double l;
/*     */     
/*  25 */     public BlockColourResult(class_2680 blockState, double l, double a, double b, int numTextures) { this.blockState = blockState; this.l = l; this.a = a; this.b = b; this.numTextures = numTextures; } private final double a; private final double b; private final int numTextures; public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/block_maps/BlockColourComputation$BlockColourResult;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #25	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/block_maps/BlockColourComputation$BlockColourResult; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/block_maps/BlockColourComputation$BlockColourResult;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #25	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/block_maps/BlockColourComputation$BlockColourResult; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/block_maps/BlockColourComputation$BlockColourResult;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #25	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/block_maps/BlockColourComputation$BlockColourResult;
/*  25 */       //   0	8	1	o	Ljava/lang/Object; } public class_2680 blockState() { return this.blockState; } public double l() { return this.l; } public double a() { return this.a; } public double b() { return this.b; } public int numTextures() { return this.numTextures; }
/*     */      }
/*  27 */   private static final Set<String> ERRORED_MODS = new HashSet<>();
/*  28 */   private static final class_2350[] MODEL_DIRECTIONS = new class_2350[] { class_2350.field_11043, class_2350.field_11034, class_2350.field_11035, class_2350.field_11039, class_2350.field_11036, class_2350.field_11033, null };
/*     */   
/*     */   private static final class SpriteWithTint
/*     */     extends Record
/*     */   {
/*     */     private final class_7764 spriteContents;
/*     */     private final int tint;
/*     */     
/*     */     private SpriteWithTint(class_7764 spriteContents, int tint)
/*     */     {
/*  38 */       this.spriteContents = spriteContents; this.tint = tint; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/block_maps/BlockColourComputation$SpriteWithTint;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #38	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/block_maps/BlockColourComputation$SpriteWithTint; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/block_maps/BlockColourComputation$SpriteWithTint;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #38	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/block_maps/BlockColourComputation$SpriteWithTint; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/block_maps/BlockColourComputation$SpriteWithTint;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #38	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/block_maps/BlockColourComputation$SpriteWithTint;
/*  38 */       //   0	8	1	o	Ljava/lang/Object; } public class_7764 spriteContents() { return this.spriteContents; } public int tint() { return this.tint; }
/*     */      }
/*     */   
/*  41 */   private static final class BlockInformation { private double l = 0.0D;
/*  42 */     private double a = 0.0D;
/*  43 */     private double b = 0.0D;
/*  44 */     private double alpha = 0.0D;
/*  45 */     private final Set<class_7764> sprites = new HashSet<>(); }
/*     */ 
/*     */   
/*     */   public static List<BlockColourResult> calculateColours(Collection<class_2680> blockStates) {
/*  49 */     class_776 renderManager = class_310.method_1551().method_1541();
/*  50 */     Map<Object, Object2IntOpenHashMap<class_2680>> spriteTargetMap = new LinkedHashMap<>();
/*  51 */     Map<Object, ForkJoinTask<double[]>> calculateLabTasks = new LinkedHashMap<>();
/*  52 */     Set<class_2680> ignore = new HashSet<>();
/*     */     
/*  54 */     for (class_2680 blockState : blockStates) {
/*  55 */       extractSpriteTargets(blockState, renderManager, spriteTargetMap, calculateLabTasks, ignore);
/*     */     }
/*     */     
/*  58 */     Map<class_2680, BlockInformation> infoForBlockState = new LinkedHashMap<>();
/*     */     
/*  60 */     for (Map.Entry<Object, ForkJoinTask<double[]>> taskEntry : calculateLabTasks.entrySet()) {
/*  61 */       Object sprite = taskEntry.getKey();
/*  62 */       double[] lab = ((ForkJoinTask<double[]>)taskEntry.getValue()).join();
/*     */       
/*  64 */       if (lab == null || lab[3] <= 0.0D) {
/*     */         continue;
/*     */       }
/*     */       
/*  68 */       for (ObjectIterator<Object2IntMap.Entry<class_2680>> objectIterator = ((Object2IntOpenHashMap)spriteTargetMap.get(sprite)).object2IntEntrySet().iterator(); objectIterator.hasNext(); ) { Object2IntMap.Entry<class_2680> spriteEntry = objectIterator.next();
/*  69 */         class_2680 blockState = (class_2680)spriteEntry.getKey();
/*  70 */         int countMultiplier = spriteEntry.getIntValue();
/*     */         
/*  72 */         BlockInformation info = infoForBlockState.computeIfAbsent(blockState, k -> new BlockInformation());
/*  73 */         info.l += lab[0] * countMultiplier;
/*  74 */         info.a += lab[1] * countMultiplier;
/*  75 */         info.b += lab[2] * countMultiplier;
/*  76 */         info.alpha += lab[3] * countMultiplier;
/*     */         
/*  78 */         if (sprite instanceof class_7764) { class_7764 spriteContents = (class_7764)sprite;
/*  79 */           info.sprites.add(spriteContents); continue; }
/*  80 */          if (sprite instanceof SpriteWithTint) { SpriteWithTint spriteWithTint = (SpriteWithTint)sprite;
/*  81 */           info.sprites.add(spriteWithTint.spriteContents()); continue; }
/*     */         
/*  83 */         throw new FaultyImplementationError(); }
/*     */     
/*     */     } 
/*     */ 
/*     */     
/*  88 */     List<BlockColourResult> results = new ArrayList<>();
/*  89 */     for (Map.Entry<class_2680, BlockInformation> entry : infoForBlockState.entrySet()) {
/*  90 */       class_2680 blockState = entry.getKey();
/*  91 */       BlockInformation information = entry.getValue();
/*     */       
/*  93 */       if (ignore.contains(blockState) || information.alpha < 1.0D) {
/*     */         continue;
/*     */       }
/*     */       
/*  97 */       results.add(new BlockColourResult(blockState, information.l / information.alpha, information.a / information.alpha, information.b / information.alpha, information.sprites
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 102 */             .size()));
/*     */     } 
/*     */     
/* 105 */     return results;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void extractSpriteTargets(class_2680 blockState, class_776 renderManager, Map<Object, Object2IntOpenHashMap<class_2680>> spriteTargetMap, Map<Object, ForkJoinTask<double[]>> calculateLabTasks, Set<class_2680> ignore) {
/*     */     try {
/* 112 */       class_5819 rand = class_5819.method_43049(42L);
/*     */       
/* 114 */       class_1087 bakedModel = renderManager.method_3349(blockState);
/*     */       
/* 116 */       List<class_777> quads = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 125 */       for (class_2350 direction : MODEL_DIRECTIONS) {
/* 126 */         quads.addAll(bakedModel.method_4707(blockState, direction, rand));
/*     */       }
/*     */ 
/*     */       
/* 130 */       Int2IntOpenHashMap cachedTints = new Int2IntOpenHashMap();
/*     */       
/* 132 */       for (class_777 quad : quads)
/*     */       {
/* 134 */         if (quad == null) {
/*     */           continue;
/*     */         }
/*     */         
/* 138 */         class_1058 sprite = quad.method_35788();
/*     */         
/* 140 */         if (sprite == null)
/*     */           continue; 
/* 142 */         int tintColour = 16777215;
/*     */         
/* 144 */         if (quad.method_3360()) {
/*     */           
/*     */           try {
/*     */ 
/*     */             
/* 149 */             int tintIndex = quad.method_3359();
/*     */ 
/*     */             
/* 152 */             if (cachedTints.containsKey(tintIndex)) {
/* 153 */               tintColour = cachedTints.get(tintIndex);
/*     */             } else {
/* 155 */               tintColour = class_310.method_1551().method_1505().method_1697(blockState, null, null, tintIndex);
/* 156 */               cachedTints.put(tintIndex, tintColour);
/*     */             } 
/* 158 */           } catch (Exception e) {
/* 159 */             class_2960 location = blockState.method_26204().method_40142().method_40237().method_29177();
/* 160 */             String mod = location.method_12836();
/* 161 */             if (!mod.equals("minecraft") && ERRORED_MODS.add(mod)) {
/* 162 */               Axiom.LOGGER.warn("Mod {} threw an exception when asked for the color of {}. This is usually because the mod doesn't correctly handle null values for BlockAndTintGetter/BlockPos. The block has been excluded from the colour-related features of Axiom", new Object[] { mod, location, e });
/*     */             }
/* 164 */             ignore.add(blockState);
/*     */             
/*     */             return;
/*     */           } 
/*     */         }
/* 169 */         tintColour &= 0xFFFFFF;
/*     */         
/* 171 */         class_7764 spriteContents = sprite.method_45851();
/* 172 */         class_1011 image = spriteContents.field_40540[0];
/* 173 */         if (tintColour == 16777215) {
/* 174 */           calculateLabTasks.put(spriteContents, (ForkJoinTask)ForkJoinPool.commonPool().submit(new CalculateLabTask(image)));
/* 175 */           Object2IntOpenHashMap<class_2680> object2IntOpenHashMap = spriteTargetMap.computeIfAbsent(spriteContents, k -> new Object2IntOpenHashMap());
/* 176 */           object2IntOpenHashMap.put(blockState, object2IntOpenHashMap.getOrDefault(blockState, 0) + 1); continue;
/*     */         } 
/* 178 */         SpriteWithTint spriteWithTint = new SpriteWithTint(spriteContents, tintColour);
/* 179 */         calculateLabTasks.put(spriteWithTint, (ForkJoinTask)ForkJoinPool.commonPool().submit(new CalculateLabWithTintTask(image, tintColour)));
/* 180 */         Object2IntOpenHashMap<class_2680> count = spriteTargetMap.computeIfAbsent(spriteWithTint, k -> new Object2IntOpenHashMap());
/* 181 */         count.put(blockState, count.getOrDefault(blockState, 0) + 1);
/*     */       }
/*     */     
/* 184 */     } catch (Exception exception) {
/* 185 */       class_2960 location = blockState.method_26204().method_40142().method_40237().method_29177();
/* 186 */       String mod = location.method_12836();
/* 187 */       if (!mod.equals("minecraft") && ERRORED_MODS.add(mod)) {
/* 188 */         Axiom.LOGGER.warn("Mod {} threw an exception when trying to calculate the colour of {}. The block has been excluded from the colour-related features of Axiom", new Object[] { mod, location, exception });
/*     */       }
/* 190 */       ignore.add(blockState);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final class CalculateLabTask implements Callable<double[]> {
/*     */     private final class_1011 image;
/*     */     
/*     */     private CalculateLabTask(class_1011 image) {
/* 198 */       this.image = image;
/*     */     }
/*     */ 
/*     */     
/*     */     public double[] call() {
/* 203 */       double[] lab = new double[4];
/*     */       
/* 205 */       double totalL = 0.0D;
/* 206 */       double totalA = 0.0D;
/* 207 */       double totalB = 0.0D;
/* 208 */       double totalAlpha = 0.0D;
/*     */       
/* 210 */       int width = this.image.method_4307();
/* 211 */       int height = this.image.method_4323();
/*     */       
/* 213 */       int lastArgb = 0;
/*     */       
/* 215 */       for (int u = 0; u < width; u++) {
/* 216 */         for (int v = 0; v < height; v++) {
/* 217 */           int argb = this.image.method_61940(u, v);
/*     */           
/* 219 */           int alpha = argb >> 24 & 0xFF;
/* 220 */           if (alpha != 0) {
/*     */             
/* 222 */             if (argb != lastArgb) {
/* 223 */               lastArgb = argb;
/*     */               
/* 225 */               int red = argb >> 16 & 0xFF;
/* 226 */               int green = argb >> 8 & 0xFF;
/* 227 */               int blue = argb & 0xFF;
/*     */               
/* 229 */               OkLabColourUtils.rgb2lab(red, green, blue, lab);
/*     */             } 
/*     */             
/* 232 */             float scale = alpha / 255.0F;
/* 233 */             totalL += lab[0] * scale;
/* 234 */             totalA += lab[1] * scale;
/* 235 */             totalB += lab[2] * scale;
/* 236 */             totalAlpha += scale;
/*     */           } 
/*     */         } 
/*     */       } 
/* 240 */       lab[0] = totalL;
/* 241 */       lab[1] = totalA;
/* 242 */       lab[2] = totalB;
/* 243 */       lab[3] = totalAlpha;
/* 244 */       return lab;
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class CalculateLabWithTintTask implements Callable<double[]> {
/*     */     private final class_1011 image;
/*     */     private final int tint;
/*     */     
/*     */     private CalculateLabWithTintTask(class_1011 image, int tint) {
/* 253 */       this.image = image;
/* 254 */       this.tint = tint;
/*     */     }
/*     */ 
/*     */     
/*     */     public double[] call() {
/* 259 */       double[] lab = new double[4];
/*     */       
/* 261 */       float redMult = (this.tint >> 16 & 0xFF) / 255.0F;
/* 262 */       float greenMult = (this.tint >> 8 & 0xFF) / 255.0F;
/* 263 */       float blueMult = (this.tint & 0xFF) / 255.0F;
/*     */       
/* 265 */       double totalL = 0.0D;
/* 266 */       double totalA = 0.0D;
/* 267 */       double totalB = 0.0D;
/* 268 */       double totalAlpha = 0.0D;
/*     */       
/* 270 */       int width = this.image.method_4307();
/* 271 */       int height = this.image.method_4323();
/*     */       
/* 273 */       int lastArgb = 0;
/*     */       
/* 275 */       for (int u = 0; u < width; u++) {
/* 276 */         for (int v = 0; v < height; v++) {
/* 277 */           int argb = this.image.method_61940(u, v);
/*     */           
/* 279 */           int alpha = argb >> 24 & 0xFF;
/* 280 */           if (alpha != 0) {
/*     */             
/* 282 */             if (argb != lastArgb) {
/* 283 */               lastArgb = argb;
/*     */               
/* 285 */               int red = (int)((argb >> 16 & 0xFF) * redMult);
/* 286 */               int green = (int)((argb >> 8 & 0xFF) * greenMult);
/* 287 */               int blue = (int)((argb & 0xFF) * blueMult);
/*     */               
/* 289 */               OkLabColourUtils.rgb2lab(red, green, blue, lab);
/*     */             } 
/*     */             
/* 292 */             float scale = alpha / 255.0F;
/* 293 */             totalL += lab[0] * scale;
/* 294 */             totalA += lab[1] * scale;
/* 295 */             totalB += lab[2] * scale;
/* 296 */             totalAlpha += scale;
/*     */           } 
/*     */         } 
/*     */       } 
/* 300 */       lab[0] = totalL;
/* 301 */       lab[1] = totalA;
/* 302 */       lab[2] = totalB;
/* 303 */       lab[3] = totalAlpha;
/* 304 */       return lab;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\block_maps\BlockColourComputation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */