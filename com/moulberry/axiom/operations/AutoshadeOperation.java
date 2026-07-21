/*     */ package com.moulberry.axiom.operations;
/*     */ 
/*     */ import com.moulberry.axiom.BlueNoiseArray;
/*     */ import com.moulberry.axiom.block_maps.BlockColourMap;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.BlockWithFloat;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AutoshadeOperation
/*     */ {
/*     */   public static void autoshade(boolean sunShade, boolean ambientShade, AutoshadeShading shading, float globalIllumination, float dither, List<BlockWithFloat> customPalette, int paletteFlags) {
/*  25 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*     */     
/*  27 */     globalIllumination = Math.max(0.0F, Math.min(1.0F, globalIllumination));
/*  28 */     dither = Math.max(0.0F, Math.min(1.0F, dither));
/*     */     
/*  30 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  31 */       autoshadeAABB(aabb, sunShade, ambientShade, shading, globalIllumination, dither, customPalette, paletteFlags); }
/*  32 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  33 */       autoshadeSet(set, sunShade, ambientShade, shading, globalIllumination, dither, customPalette, paletteFlags); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   private static void autoshadeSet(SelectionBuffer.Set set, boolean sunShade, boolean ambientShade, AutoshadeShading shading, float globalIllumination, float dither, List<BlockWithFloat> customPalette, int paletteFlags) {
/*  39 */     class_638 world = (class_310.method_1551()).field_1687;
/*  40 */     if (world == null)
/*  41 */       return;  if (!sunShade && !ambientShade)
/*     */       return; 
/*  43 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/*  45 */     ChunkedBlockRegion blockRegion = new ChunkedBlockRegion();
/*     */     
/*  47 */     float customPaletteTotal = 0.0F;
/*  48 */     if (customPalette != null) {
/*  49 */       for (BlockWithFloat blockWithFloat : customPalette) {
/*  50 */         customPaletteTotal += blockWithFloat.percentage()[0];
/*     */       }
/*     */     }
/*  53 */     float customPaletteTotalF = customPaletteTotal;
/*     */     
/*  55 */     set.selectionRegion.forEach((x, y, z) -> {
/*     */           class_2680 shadedBlock = getShadedBlock((class_1937)world, x, y, z, mutableBlockPos, sunShade, ambientShade, shading, globalIllumination, dither, customPalette, customPaletteTotalF, paletteFlags);
/*     */           
/*     */           if (shadedBlock != null) {
/*     */             blockRegion.addBlock(x, y, z, shadedBlock);
/*     */           }
/*     */         });
/*     */     
/*  63 */     String blockCountString = NumberFormat.getNumberInstance().format(blockRegion.count());
/*  64 */     RegionHelper.pushBlockRegionChange(blockRegion, "Autoshade (" + blockCountString + " blocks)", HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void autoshadeAABB(SelectionBuffer.AABB aabb, boolean sunShade, boolean ambientShade, AutoshadeShading shading, float globalIllumination, float dither, List<BlockWithFloat> customPalette, int paletteFlags) {
/*  70 */     class_638 world = (class_310.method_1551()).field_1687;
/*  71 */     if (world == null)
/*  72 */       return;  if (!sunShade && !ambientShade)
/*     */       return; 
/*  74 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/*  76 */     ChunkedBlockRegion blockRegion = new ChunkedBlockRegion();
/*     */     
/*  78 */     float customPaletteTotal = 0.0F;
/*  79 */     if (customPalette != null) {
/*  80 */       for (BlockWithFloat blockWithFloat : customPalette) {
/*  81 */         customPaletteTotal += blockWithFloat.percentage()[0];
/*     */       }
/*     */     }
/*     */     
/*  85 */     int minX = aabb.min().method_10263();
/*  86 */     int minY = aabb.min().method_10264();
/*  87 */     int minZ = aabb.min().method_10260();
/*  88 */     int maxX = aabb.max().method_10263();
/*  89 */     int maxY = aabb.max().method_10264();
/*  90 */     int maxZ = aabb.max().method_10260();
/*     */     
/*  92 */     for (int x = minX; x <= maxX; x++) {
/*  93 */       for (int y = minY; y <= maxY; y++) {
/*  94 */         for (int z = minZ; z <= maxZ; z++) {
/*  95 */           class_2680 shadedBlock = getShadedBlock((class_1937)world, x, y, z, mutableBlockPos, sunShade, ambientShade, shading, globalIllumination, dither, customPalette, customPaletteTotal, paletteFlags);
/*     */           
/*  97 */           if (shadedBlock != null) {
/*  98 */             blockRegion.addBlock(x, y, z, shadedBlock);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 104 */     String blockCountString = NumberFormat.getNumberInstance().format(blockRegion.count());
/* 105 */     RegionHelper.pushBlockRegionChange(blockRegion, "Autoshade (" + blockCountString + " blocks)", HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_2680 getShadedBlock(class_1937 world, int x, int y, int z, class_2338.class_2339 mutableBlockPos, boolean sunShade, boolean ambientShade, AutoshadeShading shading, float globalIllumination, float dither, List<BlockWithFloat> customPalette, float customPaletteTotal, int paletteFlags) {
/* 111 */     class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/* 112 */     if (!block.method_51366()) return null;
/*     */     
/* 114 */     double[] lab = BlockColourMap.getLab(block.method_26204());
/* 115 */     if (lab == null) {
/* 116 */       return block;
/*     */     }
/*     */     
/* 119 */     if (world.method_8320((class_2338)mutableBlockPos.method_10103(x + 1, y, z)).method_51366() && world
/* 120 */       .method_8320((class_2338)mutableBlockPos.method_10103(x - 1, y, z)).method_51366() && world
/* 121 */       .method_8320((class_2338)mutableBlockPos.method_10103(x, y + 1, z)).method_51366() && world
/* 122 */       .method_8320((class_2338)mutableBlockPos.method_10103(x, y - 1, z)).method_51366() && world
/* 123 */       .method_8320((class_2338)mutableBlockPos.method_10103(x, y, z + 1)).method_51366() && world
/* 124 */       .method_8320((class_2338)mutableBlockPos.method_10103(x, y, z - 1)).method_51366()) {
/* 125 */       return block;
/*     */     }
/*     */     
/* 128 */     float offsetX = 0.0F;
/* 129 */     float offsetY = 0.0F;
/* 130 */     float offsetZ = 0.0F;
/*     */     
/* 132 */     float filled = 0.0F;
/* 133 */     float total = 0.0F;
/*     */     
/* 135 */     for (int xo = -8; xo <= 8; xo++) {
/* 136 */       for (int yo = -8; yo <= 8; yo++) {
/* 137 */         for (int zo = -8; zo <= 8; zo++) {
/* 138 */           int distSq = xo * xo + yo * yo + zo * zo;
/* 139 */           if (distSq <= 72) {
/*     */             
/* 141 */             total++;
/*     */             
/* 143 */             class_2680 neighbor = world.method_8320((class_2338)mutableBlockPos.method_10103(x + xo, y + yo, z + zo));
/* 144 */             if (neighbor.method_51366()) {
/* 145 */               float factor = 1.0F / (float)Math.max(1.0D, Math.sqrt(distSq));
/*     */               
/* 147 */               filled++;
/*     */               
/* 149 */               offsetX -= xo * factor;
/* 150 */               offsetY -= yo * factor;
/* 151 */               offsetZ -= zo * factor;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 157 */     float shade = 1.0F;
/*     */     
/* 159 */     if (ambientShade) {
/* 160 */       float ambientFactor = Math.min(1.0F, Math.max(0.0F, 2.0F * (1.0F - filled / total)));
/* 161 */       shade *= Math.max(globalIllumination, ambientFactor * ambientFactor);
/*     */     } 
/*     */     
/* 164 */     if (sunShade && (offsetX != 0.0F || offsetY != 0.0F || offsetZ != 0.0F)) {
/* 165 */       float invNormalLength = 1.0F / (float)Math.sqrt((offsetX * offsetX + offsetY * offsetY + offsetZ * offsetZ));
/* 166 */       float normalX = offsetX * invNormalLength;
/* 167 */       float normalY = offsetY * invNormalLength;
/* 168 */       float normalZ = offsetZ * invNormalLength;
/*     */       
/* 170 */       float sunDot = 0.0F;
/* 171 */       for (class_243 vector : shading.vectors) {
/* 172 */         float newSunDot = (float)vector.field_1352 * normalX + (float)vector.field_1351 * normalY + (float)vector.field_1350 * normalZ;
/* 173 */         sunDot = Math.max(sunDot, newSunDot * 0.5F + 0.5F);
/*     */       } 
/* 175 */       for (AutoshadeShading.PositionWithIntensity position : shading.positions) {
/* 176 */         float deltaX = position.x() - x + 0.5F;
/* 177 */         float deltaY = position.y() - y + 0.5F;
/* 178 */         float deltaZ = position.z() - z + 0.5F;
/* 179 */         float deltaDist = (float)Math.sqrt((deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ));
/* 180 */         float newSunDot = deltaX / deltaDist * normalX + deltaY / deltaDist * normalY + deltaZ / deltaDist * normalZ;
/* 181 */         sunDot = Math.max(sunDot, (newSunDot * 0.5F + 0.5F) * (float)Math.sqrt(position.intensity()));
/*     */       } 
/*     */       
/* 184 */       shade *= Math.max(globalIllumination, sunDot);
/*     */     } 
/*     */     
/* 187 */     if (shade < 0.0F) shade = 0.0F; 
/* 188 */     if (shade > 1.0F) shade = 1.0F;
/*     */     
/* 190 */     if (dither > 0.01D) {
/* 191 */       float noise = BlueNoiseArray.NOISE[(x & 0x1F) + (y & 0x1F) * 32 + (z & 0x1F) * 32 * 32];
/* 192 */       shade += noise * dither - dither / 2.0F;
/* 193 */       if (shade < 0.0F) shade = 0.0F; 
/* 194 */       if (shade > 1.0F) shade = 1.0F;
/*     */     
/*     */     } 
/* 197 */     if (customPalette != null) {
/* 198 */       float shadeTimesTotal = shade * customPaletteTotal;
/* 199 */       class_2680 shadedBlock = null;
/* 200 */       for (BlockWithFloat blockWithFloat : customPalette) {
/* 201 */         shadeTimesTotal -= blockWithFloat.percentage()[0];
/* 202 */         if (shadeTimesTotal <= 0.0F) {
/* 203 */           shadedBlock = blockWithFloat.blockState().getVanillaState();
/*     */           break;
/*     */         } 
/*     */       } 
/* 207 */       if (shadedBlock == null) shadedBlock = ((BlockWithFloat)customPalette.get(customPalette.size() - 1)).blockState().getVanillaState(); 
/* 208 */       return shadedBlock;
/*     */     } 
/* 210 */     double lightness = lab[0] * shade;
/* 211 */     return BlockColourMap.getNearestLab(lightness, lab[1], lab[2], paletteFlags);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\AutoshadeOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */