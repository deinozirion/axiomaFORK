/*     */ package com.moulberry.axiom.tools.modify;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.funcinterfaces.TriIntPredicate;
/*     */ import com.moulberry.axiom.rasterization.Rasterization2D;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.BlockHelper;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2470;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ public class ModifyRevolve
/*     */ {
/*     */   public static ChunkedBlockRegion revolve(class_1937 level, SelectionBuffer selectionBuffer, class_2338 point, double angle, int axis, class_2338 translation, TriIntPredicate mask) {
/*  16 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  17 */       return revolveAABB(level, aabb, point, angle, axis, translation, mask); }
/*  18 */      if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  19 */       return revolveSet(level, set, point, angle, axis, translation, mask); }
/*     */     
/*  21 */     return new ChunkedBlockRegion();
/*     */   }
/*     */   
/*     */   private static ChunkedBlockRegion revolveAABB(class_1937 level, SelectionBuffer.AABB aabb, class_2338 point, double angle, int axis, class_2338 translation, TriIntPredicate mask) {
/*  25 */     int minX = aabb.min().method_10263();
/*  26 */     int minY = aabb.min().method_10264();
/*  27 */     int minZ = aabb.min().method_10260();
/*  28 */     int maxX = aabb.max().method_10263();
/*  29 */     int maxY = aabb.max().method_10264();
/*  30 */     int maxZ = aabb.max().method_10260();
/*     */     
/*  32 */     int revolveX = point.method_10263();
/*  33 */     int revolveY = point.method_10264();
/*  34 */     int revolveZ = point.method_10260();
/*     */     
/*  36 */     ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*     */     
/*  38 */     int negativeMult = (angle < 0.0D) ? -1 : 1;
/*  39 */     angle = Math.abs(angle);
/*     */     
/*  41 */     boolean translate = !translation.equals(class_2338.field_10980);
/*     */     
/*  43 */     int duplicates = 0;
/*     */     
/*  45 */     while (Math.toDegrees(angle) > 360.5D) {
/*  46 */       angle -= 6.283185307179586D;
/*  47 */       duplicates++;
/*     */     } 
/*  49 */     int duplicatesF = translate ? duplicates : 0;
/*     */     
/*  51 */     class_2470[] rotations = class_2470.values();
/*     */     
/*  53 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*  54 */     for (int x = minX; x <= maxX; x++) {
/*  55 */       for (int y = minY; y <= maxY; y++) {
/*  56 */         for (int z = minZ; z <= maxZ; z++) {
/*  57 */           class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*  58 */           if (!blockState.method_26215())
/*     */           {
/*     */ 
/*     */             
/*  62 */             if (axis == 0) {
/*  63 */               int dy = y - revolveY;
/*  64 */               int dz = z - revolveZ;
/*  65 */               int finalX = x;
/*     */               
/*  67 */               int radius = (int)Math.round(Math.sqrt((dy * dy + dz * dz)));
/*  68 */               double fromAngle = negativeMult * Math.atan2(dy, dz);
/*  69 */               double toAngle = fromAngle + angle;
/*     */               
/*  71 */               Rasterization2D.ddaCircle(radius, (y1, z1) -> {
/*     */                     double blockAngle = negativeMult * Math.atan2(y1, z1);
/*     */                     
/*     */                     if (blockAngle <= fromAngle) {
/*     */                       blockAngle += 6.283185307179586D;
/*     */                     }
/*     */                     for (int i = 0; i <= duplicatesF; i++) {
/*     */                       if (i == duplicatesF && blockAngle > toAngle + 1.0E-5D) {
/*     */                         return;
/*     */                       }
/*     */                       int x1 = 0;
/*     */                       if (translate) {
/*     */                         double percentage = (blockAngle + i * Math.PI * 2.0D - fromAngle) / (toAngle + duplicatesF * Math.PI * 2.0D - fromAngle);
/*     */                         x1 += (int)Math.round(translation.method_10263() * percentage);
/*     */                         y1 += (int)Math.round(translation.method_10264() * percentage);
/*     */                         z1 += (int)Math.round(translation.method_10260() * percentage);
/*     */                       } 
/*     */                       if (mask.test(finalX + x1, revolveY + y1, revolveZ + z1)) {
/*     */                         chunkedBlockRegion.addBlockWithoutDirty(finalX + x1, revolveY + y1, revolveZ + z1, blockState);
/*     */                       }
/*     */                     } 
/*     */                   });
/*  93 */             } else if (axis == 1) {
/*  94 */               int dx = x - revolveX;
/*  95 */               int dz = z - revolveZ;
/*  96 */               int finalY = y;
/*     */               
/*  98 */               int radius = (int)Math.round(Math.sqrt((dx * dx + dz * dz)));
/*  99 */               double fromAngle = negativeMult * Math.atan2(dx, -dz);
/* 100 */               double toAngle = fromAngle + angle;
/*     */               
/* 102 */               Rasterization2D.ddaCircle(radius, (x1, z1) -> {
/*     */                     double blockAngle = negativeMult * Math.atan2(x1, -z1);
/*     */                     
/*     */                     if (blockAngle <= fromAngle) {
/*     */                       blockAngle += 6.283185307179586D;
/*     */                     }
/*     */                     
/*     */                     int rotationCount = (int)Math.round((blockAngle - fromAngle) / 1.5707963267948966D);
/*     */                     rotationCount %= 4;
/*     */                     if (rotationCount < 0) {
/*     */                       rotationCount += 4;
/*     */                     }
/*     */                     class_2680 rotated = BlockHelper.rotate(blockState, rotations[rotationCount]);
/*     */                     for (int i = 0; i <= duplicatesF; i++) {
/*     */                       if (i == duplicatesF && blockAngle > toAngle + 1.0E-5D) {
/*     */                         return;
/*     */                       }
/*     */                       int y1 = 0;
/*     */                       if (translate) {
/*     */                         double percentage = (blockAngle + i * Math.PI * 2.0D - fromAngle) / (toAngle + duplicatesF * Math.PI * 2.0D - fromAngle);
/*     */                         x1 += (int)Math.round(translation.method_10263() * percentage);
/*     */                         y1 += (int)Math.round(translation.method_10264() * percentage);
/*     */                         z1 += (int)Math.round(translation.method_10260() * percentage);
/*     */                       } 
/*     */                       if (mask.test(revolveX + x1, finalY + y1, revolveZ + z1)) {
/*     */                         chunkedBlockRegion.addBlockWithoutDirty(revolveX + x1, finalY + y1, revolveZ + z1, rotated);
/*     */                       }
/*     */                     } 
/*     */                   });
/* 131 */             } else if (axis == 2) {
/* 132 */               int dx = x - revolveX;
/* 133 */               int dy = y - revolveY;
/* 134 */               int finalZ = z;
/*     */               
/* 136 */               int radius = (int)Math.round(Math.sqrt((dx * dx + dy * dy)));
/* 137 */               double fromAngle = negativeMult * Math.atan2(dx, dy);
/* 138 */               double toAngle = fromAngle + angle;
/*     */               
/* 140 */               Rasterization2D.ddaCircle(radius, (x1, y1) -> {
/*     */                     double blockAngle = negativeMult * Math.atan2(x1, y1);
/*     */                     
/*     */                     if (blockAngle <= fromAngle) {
/*     */                       blockAngle += 6.283185307179586D;
/*     */                     }
/*     */                     for (int i = 0; i <= duplicatesF; i++) {
/*     */                       if (i == duplicatesF && blockAngle > toAngle + 1.0E-5D) {
/*     */                         return;
/*     */                       }
/*     */                       int z1 = 0;
/*     */                       if (translate) {
/*     */                         double percentage = (blockAngle + i * Math.PI * 2.0D - fromAngle) / (toAngle + duplicatesF * Math.PI * 2.0D - fromAngle);
/*     */                         x1 += (int)Math.round(translation.method_10263() * percentage);
/*     */                         y1 += (int)Math.round(translation.method_10264() * percentage);
/*     */                         z1 += (int)Math.round(translation.method_10260() * percentage);
/*     */                       } 
/*     */                       if (mask.test(revolveX + x1, revolveY + y1, finalZ + z1)) {
/*     */                         chunkedBlockRegion.addBlockWithoutDirty(revolveX + x1, revolveY + y1, finalZ + z1, blockState);
/*     */                       }
/*     */                     } 
/*     */                   });
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/* 167 */     return chunkedBlockRegion;
/*     */   }
/*     */   
/*     */   private static ChunkedBlockRegion revolveSet(class_1937 level, SelectionBuffer.Set set, class_2338 point, double angle, int axis, class_2338 translation, TriIntPredicate mask) {
/* 171 */     int revolveX = point.method_10263();
/* 172 */     int revolveY = point.method_10264();
/* 173 */     int revolveZ = point.method_10260();
/*     */     
/* 175 */     ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*     */     
/* 177 */     angle = Math.abs(angle);
/*     */     
/* 179 */     boolean translate = !translation.equals(class_2338.field_10980);
/*     */     
/* 181 */     int duplicates = 0;
/*     */     
/* 183 */     while (Math.toDegrees(angle) > 360.5D) {
/* 184 */       angle -= 6.283185307179586D;
/* 185 */       duplicates++;
/*     */     } 
/* 187 */     double angleF = angle;
/* 188 */     int duplicatesF = translate ? duplicates : 0;
/*     */     
/* 190 */     class_2470[] rotations = class_2470.values();
/*     */     
/* 192 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 194 */     set.forEach((x, y, z) -> {
/*     */           class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           if (blockState.method_26215()) {
/*     */             return;
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           if (axis == 0) {
/*     */             int dy = y - revolveY;
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             int dz = z - revolveZ;
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             int finalX = x;
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             int radius = (int)Math.round(Math.sqrt((dy * dy + dz * dz)));
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             double fromAngle = Math.atan2(dy, dz);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             double toAngle = fromAngle + angleF;
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             Rasterization2D.ddaCircle(radius, ());
/*     */           } else if (axis == 1) {
/*     */             int dx = x - revolveX;
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             int dz = z - revolveZ;
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             int finalY = y;
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             int radius = (int)Math.round(Math.sqrt((dx * dx + dz * dz)));
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             double fromAngle = Math.atan2(dx, -dz);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             double toAngle = fromAngle + angleF;
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             Rasterization2D.ddaCircle(radius, ());
/*     */           } else if (axis == 2) {
/*     */             int dx = x - revolveX;
/*     */ 
/*     */ 
/*     */             
/*     */             int dy = y - revolveY;
/*     */ 
/*     */ 
/*     */             
/*     */             int finalZ = z;
/*     */ 
/*     */ 
/*     */             
/*     */             int radius = (int)Math.round(Math.sqrt((dx * dx + dy * dy)));
/*     */ 
/*     */ 
/*     */             
/*     */             double fromAngle = Math.atan2(dx, dy);
/*     */ 
/*     */ 
/*     */             
/*     */             double toAngle = fromAngle + angleF;
/*     */ 
/*     */ 
/*     */             
/*     */             Rasterization2D.ddaCircle(radius, ());
/*     */           } 
/*     */         });
/*     */ 
/*     */ 
/*     */     
/* 302 */     return chunkedBlockRegion;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\modify\ModifyRevolve.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */