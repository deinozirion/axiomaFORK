/*     */ package com.moulberry.axiom.scaling;
/*     */ 
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ public class Scale2x {
/*     */   private static boolean isSolid(class_2680 blockState) {
/*  10 */     return !blockState.method_45474();
/*     */   }
/*     */   
/*     */   private static boolean isSolidOrNonSolid(class_2680 blockState, boolean solid) {
/*  14 */     return (!blockState.method_26215() && blockState.method_45474() != solid);
/*     */   }
/*     */   
/*     */   public static ChunkedBlockRegion scale2x(ChunkedBlockRegion in, boolean postProcessing) {
/*  18 */     PositionSet solid = new PositionSet();
/*  19 */     PositionSet nonSolid = new PositionSet();
/*     */     
/*  21 */     in.forEachEntry((x, y, z, block) -> {
/*     */           if (block.method_26215()) {
/*     */             return;
/*     */           }
/*     */           
/*     */           boolean isSolid = isSolid(block);
/*     */           
/*     */           PositionSet set = isSolid ? solid : nonSolid;
/*     */           
/*     */           boolean plusXAir = !isSolidOrNonSolid(in.getBlockStateOrAir(x + 1, y, z), isSolid);
/*     */           
/*     */           boolean plusYAir = !isSolidOrNonSolid(in.getBlockStateOrAir(x, y + 1, z), isSolid);
/*     */           
/*     */           boolean plusZAir = !isSolidOrNonSolid(in.getBlockStateOrAir(x, y, z + 1), isSolid);
/*     */           
/*     */           boolean minusXAir = !isSolidOrNonSolid(in.getBlockStateOrAir(x - 1, y, z), isSolid);
/*     */           
/*     */           boolean minusYAir = !isSolidOrNonSolid(in.getBlockStateOrAir(x, y - 1, z), isSolid);
/*     */           
/*     */           boolean minusZAir = !isSolidOrNonSolid(in.getBlockStateOrAir(x, y, z - 1), isSolid);
/*     */           
/*     */           set.add(x * 2, y * 2, z * 2);
/*     */           
/*     */           set.add(x * 2 + 1, y * 2, z * 2);
/*     */           
/*     */           set.add(x * 2, y * 2 + 1, z * 2);
/*     */           set.add(x * 2 + 1, y * 2 + 1, z * 2);
/*     */           set.add(x * 2, y * 2, z * 2 + 1);
/*     */           set.add(x * 2 + 1, y * 2, z * 2 + 1);
/*     */           set.add(x * 2, y * 2 + 1, z * 2 + 1);
/*     */           set.add(x * 2 + 1, y * 2 + 1, z * 2 + 1);
/*     */           if (!plusXAir && !plusYAir && !plusZAir && !minusXAir && !minusYAir && !minusZAir) {
/*     */             return;
/*     */           }
/*     */           for (int i = 0; i <= 8; i++) {
/*     */             int xo = i & 0x1;
/*     */             int yo = (i & 0x2) >> 1;
/*     */             int zo = (i & 0x4) >> 2;
/*     */             int bxo = xo * 2 - 1;
/*     */             int byo = yo * 2 - 1;
/*     */             int bzo = zo * 2 - 1;
/*     */             boolean xAir = (xo == 0) ? minusXAir : plusXAir;
/*     */             boolean yAir = (yo == 0) ? minusYAir : plusYAir;
/*     */             boolean zAir = (zo == 0) ? minusZAir : plusZAir;
/*     */             if (xAir && yAir && zAir && isSolidOrNonSolid(in.getBlockStateOrAir(x + bxo, y + byo, z + bzo), isSolid) && !isSolidOrNonSolid(in.getBlockStateOrAir(x, y + byo, z + bzo), isSolid) && !isSolidOrNonSolid(in.getBlockStateOrAir(x + bxo, y, z + bzo), isSolid) && !isSolidOrNonSolid(in.getBlockStateOrAir(x + bxo, y + byo, z), isSolid)) {
/*     */               set.add(x * 2 + xo + bxo, y * 2 + yo, z * 2 + zo);
/*     */               set.add(x * 2 + xo, y * 2 + yo + byo, z * 2 + zo);
/*     */               set.add(x * 2 + xo, y * 2 + yo, z * 2 + zo + bzo);
/*     */               set.add(x * 2 + xo + bxo, y * 2 + yo + byo, z * 2 + zo);
/*     */               set.add(x * 2 + xo + bxo, y * 2 + yo, z * 2 + zo + bzo);
/*     */               set.add(x * 2 + xo, y * 2 + yo + byo, z * 2 + zo + bzo);
/*     */             } 
/*     */           } 
/*     */         });
/*  75 */     PositionSet newSolid = new PositionSet();
/*  76 */     PositionSet newNonSolid = new PositionSet();
/*     */     
/*  78 */     in.forEachChunk((cx, cy, cz, blocks) -> {
/*     */           cx <<= 4;
/*     */           
/*     */           cy <<= 4;
/*     */           
/*     */           cz <<= 4;
/*     */           int index = 0;
/*     */           for (int z = 0; z < 16; z++) {
/*     */             for (int y = 0; y < 16; y++) {
/*     */               for (int x = 0; x < 16; x++) {
/*     */                 class_2680 t = blocks[index++];
/*     */                 if (t == null || t.method_26215()) {
/*     */                   processOutside(solid, newSolid, cx + x, cy + y, cz + z);
/*     */                   processOutside(nonSolid, newNonSolid, cx + x, cy + y, cz + z);
/*     */                 } else if (!isSolid(t)) {
/*     */                   processOutside(solid, newSolid, cx + x, cy + y, cz + z);
/*     */                 } else {
/*     */                   processOutside(nonSolid, newNonSolid, cx + x, cy + y, cz + z);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         });
/* 101 */     Objects.requireNonNull(solid); newSolid.forEach(solid::add);
/* 102 */     Objects.requireNonNull(nonSolid); newNonSolid.forEach(nonSolid::add);
/*     */     
/* 104 */     ChunkedBlockRegion out = new ChunkedBlockRegion();
/*     */     
/* 106 */     if (!nonSolid.isEmpty()) applyToRegion(in, nonSolid, out, false); 
/* 107 */     if (!solid.isEmpty()) applyToRegion(in, solid, out, true);
/*     */     
/* 109 */     out.dirtyAll();
/* 110 */     return out;
/*     */   }
/*     */   
/*     */   private static void processOutside(PositionSet set, PositionSet newSet, int nx, int ny, int nz) {
/* 114 */     for (int i = 0; i <= 8; i++) {
/* 115 */       int xo = i & 0x1;
/* 116 */       int yo = (i & 0x2) >> 1;
/* 117 */       int zo = (i & 0x4) >> 2;
/*     */       
/* 119 */       boolean neighborXIsSolid = set.contains(nx * 2 + xo * 3 - 1, ny * 2 + yo, nz * 2 + zo);
/* 120 */       boolean neighborYIsSolid = set.contains(nx * 2 + xo, ny * 2 + yo * 3 - 1, nz * 2 + zo);
/* 121 */       boolean neighborZIsSolid = set.contains(nx * 2 + xo, ny * 2 + yo, nz * 2 + zo * 3 - 1);
/*     */       
/* 123 */       boolean oppositeXIsAir = !set.contains(nx * 2 - xo * 3 + 2, ny * 2 + yo, nz * 2 + zo);
/* 124 */       boolean oppositeYIsAir = !set.contains(nx * 2 + xo, ny * 2 - yo * 3 + 2, nz * 2 + zo);
/* 125 */       boolean oppositeZIsAir = !set.contains(nx * 2 + xo, ny * 2 + yo, nz * 2 - zo * 3 + 2);
/*     */       
/* 127 */       int oppositeAirCount = 0;
/* 128 */       if (oppositeXIsAir) oppositeAirCount++; 
/* 129 */       if (oppositeYIsAir) oppositeAirCount++; 
/* 130 */       if (oppositeZIsAir) oppositeAirCount++;
/*     */       
/* 132 */       if (neighborXIsSolid && neighborYIsSolid && neighborZIsSolid && oppositeAirCount >= 2) {
/* 133 */         newSet.add(nx * 2 + xo, ny * 2 + yo, nz * 2 + zo);
/*     */ 
/*     */       
/*     */       }
/* 137 */       else if (neighborYIsSolid && neighborZIsSolid && oppositeYIsAir && oppositeZIsAir && 
/* 138 */         set.contains(nx * 2 + xo, ny * 2 + yo * 3 - 1, nz * 2 + 1 - zo) && set
/* 139 */         .contains(nx * 2 + xo, ny * 2 + 1 - yo, nz * 2 + zo * 3 - 1) && set
/* 140 */         .contains(nx * 2 + 1 - xo, ny * 2 + yo * 3 - 1, nz * 2 + zo) && set
/* 141 */         .contains(nx * 2 + 1 - xo, ny * 2, nz * 2 + zo * 3 - 1)) {
/* 142 */         if (set.contains(nx * 2 + xo * 3 - 1, ny * 2 + yo * 3 - 1, nz * 2 + zo) && set
/* 143 */           .contains(nx * 2 + xo * 3 - 1, ny * 2 + yo, nz * 2 + zo * 3 - 1)) {
/* 144 */           newSet.add(nx * 2 + xo, ny * 2 + yo, nz * 2 + zo);
/* 145 */         } else if (!set.contains(nx * 2 - xo * 3 + 2, ny * 2 + yo * 3 - 1, nz * 2 + zo) || 
/* 146 */           !set.contains(nx * 2 - xo * 3 + 2, ny * 2 + yo, nz * 2 + zo * 3 - 1)) {
/* 147 */           newSet.add(nx * 2 + xo, ny * 2 + yo, nz * 2 + zo);
/* 148 */           newSet.add(nx * 2 + xo, ny * 2 + yo * 3 - 1, nz * 2 + zo * 3 - 1);
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/* 154 */       else if (neighborXIsSolid && neighborZIsSolid && oppositeXIsAir && oppositeZIsAir && 
/* 155 */         set.contains(nx * 2 + xo * 3 - 1, ny * 2 + yo, nz * 2 + 1 - zo) && set
/* 156 */         .contains(nx * 2 + 1 - xo, ny * 2 + yo, nz * 2 + zo * 3 - 1) && set
/* 157 */         .contains(nx * 2 + xo * 3 - 1, ny * 2 + 1 - yo, nz * 2 + zo) && set
/* 158 */         .contains(nx * 2 + xo, ny * 2 + 1 - yo, nz * 2 + zo * 3 - 1)) {
/* 159 */         if (set.contains(nx * 2 + xo * 3 - 1, ny * 2 + yo * 3 - 1, nz * 2 + zo) && set
/* 160 */           .contains(nx * 2 + xo, ny * 2 + yo * 3 - 1, nz * 2 + zo * 3 - 1)) {
/* 161 */           newSet.add(nx * 2 + xo, ny * 2 + yo, nz * 2 + zo);
/* 162 */         } else if (!set.contains(nx * 2 + xo * 3 - 1, ny * 2 - yo * 3 + 2, nz * 2 + zo) || 
/* 163 */           !set.contains(nx * 2 + xo, ny * 2 - yo * 3 + 2, nz * 2 + zo * 3 - 1)) {
/* 164 */           newSet.add(nx * 2 + xo, ny * 2 + yo, nz * 2 + zo);
/* 165 */           newSet.add(nx * 2 + xo * 3 - 1, ny * 2 + yo, nz * 2 + zo * 3 - 1);
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/* 171 */       else if (neighborXIsSolid && neighborYIsSolid && oppositeXIsAir && oppositeYIsAir && 
/* 172 */         set.contains(nx * 2 + xo * 3 - 1, ny * 2 + 1 - yo, nz * 2 + zo) && set
/* 173 */         .contains(nx * 2 + 1 - xo, ny * 2 + yo * 3 - 1, nz * 2 + zo) && set
/* 174 */         .contains(nx * 2 + xo * 3 - 1, ny * 2 + yo, nz * 2 + 1 - zo) && set
/* 175 */         .contains(nx * 2 + xo, ny * 2 + yo * 3 - 1, nz * 2 + 1 - zo)) {
/* 176 */         if (set.contains(nx * 2 + xo * 3 - 1, ny * 2 + yo, nz * 2 + zo * 3 - 1) && set
/* 177 */           .contains(nx * 2 + xo, ny * 2 + yo * 3 - 1, nz * 2 + zo * 3 - 1)) {
/* 178 */           newSet.add(nx * 2 + xo, ny * 2 + yo, nz * 2 + zo);
/* 179 */         } else if (!set.contains(nx * 2 + xo * 3 - 1, ny * 2 + yo, nz * 2 - zo * 3 + 2) || 
/* 180 */           !set.contains(nx * 2 + xo, ny * 2 + yo * 3 - 1, nz * 2 - zo * 3 + 2)) {
/* 181 */           newSet.add(nx * 2 + xo, ny * 2 + yo, nz * 2 + zo);
/* 182 */           newSet.add(nx * 2 + xo * 3 - 1, ny * 2 + yo * 3 - 1, nz * 2 + zo);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void applyToRegion(ChunkedBlockRegion in, PositionSet set, ChunkedBlockRegion out, boolean solid) {
/* 190 */     PositionSet ignore = new PositionSet();
/* 191 */     PositionSet tooMuchIgnore = new PositionSet();
/*     */     
/* 193 */     set.forEach((x, y, z) -> {
/*     */           int xo = (x & 0x1) * 2 - 1; int yo = (y & 0x1) * 2 - 1; int zo = (z & 0x1) * 2 - 1; if (set.contains(x + xo, y + yo, z + zo))
/*     */             return;  if (set.contains(x, y + yo, z + zo))
/*     */             return;  if (set.contains(x + xo, y, z + zo))
/*     */             return;  if (set.contains(x + xo, y + yo, z))
/*     */             return;  if (set.contains(x + xo, y, z))
/*     */             return;  if (set.contains(x, y + yo, z))
/*     */             return;  if (set.contains(x, y, z + zo))
/*     */             return;  if (!set.contains(x - xo, y, z))
/*     */             return;  if (!set.contains(x, y - yo, z))
/*     */             return;  if (!set.contains(x, y, z - zo))
/*     */             return;  if (set.contains(x + xo, y - yo, z))
/*     */             return;  if (set.contains(x + xo, y, z - zo))
/*     */             return;  if (set.contains(x - xo, y + yo, z))
/*     */             return;  if (set.contains(x, y + yo, z - zo))
/*     */             return; 
/*     */           if (set.contains(x - xo, y, z + zo))
/*     */             return; 
/*     */           if (set.contains(x, y - yo, z + zo))
/*     */             return; 
/*     */           if (set.contains(x - xo, y + yo, z + zo))
/*     */             return; 
/*     */           if (set.contains(x + xo, y - yo, z + zo))
/*     */             return; 
/*     */           if (set.contains(x + xo, y + yo, z - zo))
/*     */             return; 
/*     */           ignore.add(x, y, z);
/*     */         });
/* 221 */     ignore.forEach((x, y, z) -> {
/*     */           int neighbors = 0; if (ignore.contains(x + 1, y, z))
/*     */             neighbors++;  if (ignore.contains(x - 1, y, z))
/*     */             neighbors++;  if (ignore.contains(x, y + 1, z))
/*     */             neighbors++;  if (ignore.contains(x, y - 1, z))
/*     */             neighbors++; 
/*     */           if (ignore.contains(x, y, z + 1))
/*     */             neighbors++; 
/*     */           if (ignore.contains(x, y, z - 1))
/*     */             neighbors++; 
/*     */           if (neighbors >= 2)
/*     */             tooMuchIgnore.add(x, y, z); 
/*     */         });
/* 234 */     set.forEach((x, y, z) -> {
/*     */           if (ignore.contains(x, y, z) && !tooMuchIgnore.contains(x + 1, y, z) && !tooMuchIgnore.contains(x - 1, y, z) && !tooMuchIgnore.contains(x, y + 1, z) && !tooMuchIgnore.contains(x, y - 1, z) && !tooMuchIgnore.contains(x, y, z + 1) && !tooMuchIgnore.contains(x, y, z - 1))
/*     */             return; 
/*     */           int bx = x >> 1;
/*     */           int by = y >> 1;
/*     */           int bz = z >> 1;
/*     */           class_2680 center = in.getBlockStateOrAir(bx, by, bz);
/*     */           class_2680 neighborX = in.getBlockStateOrAir(bx + (x & 0x1) * 2 - 1, by, bz);
/*     */           class_2680 neighborY = in.getBlockStateOrAir(bx, by + (y & 0x1) * 2 - 1, bz);
/*     */           class_2680 neighborZ = in.getBlockStateOrAir(bx, by, bz + (z & 0x1) * 2 - 1);
/*     */           if (isSolidOrNonSolid(center, solid)) {
/*     */             int ring;
/*     */             if (center == in.getBlockStateOrAir(bx + (x & 0x1) * 2 - 1, by + (y & 0x1) * 2 - 1, bz + (z & 0x1) * 2 - 1)) {
/*     */               out.addBlockWithoutDirty(x, y, z, center);
/*     */               return;
/*     */             } 
/*     */             if (center == in.getBlockStateOrAir(bx, by + (y & 0x1) * 2 - 1, bz + (z & 0x1) * 2 - 1)) {
/*     */               out.addBlockWithoutDirty(x, y, z, center);
/*     */               return;
/*     */             } 
/*     */             if (center == in.getBlockStateOrAir(bx + (x & 0x1) * 2 - 1, by, bz + (z & 0x1) * 2 - 1)) {
/*     */               out.addBlockWithoutDirty(x, y, z, center);
/*     */               return;
/*     */             } 
/*     */             if (center == in.getBlockStateOrAir(bx + (x & 0x1) * 2 - 1, by + (y & 0x1) * 2 - 1, bz)) {
/*     */               out.addBlockWithoutDirty(x, y, z, center);
/*     */               return;
/*     */             } 
/*     */             int x1 = (x <= 0) ? (x - 1) : x;
/*     */             int y1 = (y <= 0) ? (y - 1) : y;
/*     */             int z1 = (z <= 0) ? (z - 1) : z;
/*     */             if (!isSolidOrNonSolid(neighborY, solid)) {
/*     */               ring = Math.max(Math.abs(x1), Math.abs(z1));
/*     */             } else if (!isSolidOrNonSolid(neighborX, solid)) {
/*     */               ring = Math.max(Math.abs(y1), Math.abs(z1));
/*     */             } else if (!isSolidOrNonSolid(neighborZ, solid)) {
/*     */               ring = Math.max(Math.abs(x1), Math.abs(y1));
/*     */             } else {
/*     */               ring = 0;
/*     */             } 
/*     */             if ((ring & 0x1) == 1) {
/*     */               out.addBlockWithoutDirty(x, y, z, center);
/*     */               return;
/*     */             } 
/*     */           } 
/*     */           if (isSolidOrNonSolid(center, solid)) {
/*     */             if (center == neighborY || center == neighborX || center == neighborZ) {
/*     */               out.addBlockWithoutDirty(x, y, z, center);
/*     */             } else if (isSolidOrNonSolid(neighborY, solid)) {
/*     */               if (isSolidOrNonSolid(neighborX, solid) && neighborX == neighborZ) {
/*     */                 out.addBlockWithoutDirty(x, y, z, neighborX);
/*     */               } else if (neighborY == neighborX || neighborY == neighborZ) {
/*     */                 out.addBlockWithoutDirty(x, y, z, neighborY);
/*     */               } else {
/*     */                 out.addBlockWithoutDirty(x, y, z, center);
/*     */               } 
/*     */             } else if (isSolidOrNonSolid(neighborX, solid)) {
/*     */               if (neighborX == neighborZ) {
/*     */                 out.addBlockWithoutDirty(x, y, z, neighborX);
/*     */               } else {
/*     */                 out.addBlockWithoutDirty(x, y, z, center);
/*     */               } 
/*     */             } else {
/*     */               out.addBlockWithoutDirty(x, y, z, center);
/*     */             } 
/*     */           } else if (isSolidOrNonSolid(neighborY, solid)) {
/*     */             if (isSolidOrNonSolid(neighborX, solid) && neighborX == neighborZ) {
/*     */               out.addBlockWithoutDirty(x, y, z, neighborX);
/*     */             } else {
/*     */               out.addBlockWithoutDirty(x, y, z, neighborY);
/*     */             } 
/*     */           } else if (isSolidOrNonSolid(neighborX, solid)) {
/*     */             out.addBlockWithoutDirty(x, y, z, neighborX);
/*     */           } else if (isSolidOrNonSolid(neighborZ, solid)) {
/*     */             out.addBlockWithoutDirty(x, y, z, neighborZ);
/*     */           } 
/*     */         });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\scaling\Scale2x.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */