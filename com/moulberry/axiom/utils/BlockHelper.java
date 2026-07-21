/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ import com.moulberry.axiom.VersionUtils;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2259;
/*     */ import net.minecraft.class_2281;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2378;
/*     */ import net.minecraft.class_2415;
/*     */ import net.minecraft.class_2470;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2741;
/*     */ import net.minecraft.class_2745;
/*     */ import net.minecraft.class_2756;
/*     */ import net.minecraft.class_2760;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_2771;
/*     */ import net.minecraft.class_7923;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ 
/*     */ public class BlockHelper
/*     */ {
/*  29 */   public static Set<class_2248> ignoreRotation = Set.of();
/*     */   
/*  31 */   public static Map<class_2680, class_2680> customRotateY = new HashMap<>();
/*  32 */   public static Map<class_2680, class_2680> customFlipX = new HashMap<>();
/*  33 */   public static Map<class_2680, class_2680> customFlipY = new HashMap<>();
/*  34 */   public static Map<class_2680, class_2680> customFlipZ = new HashMap<>();
/*     */   
/*     */   public static class_2680 rotate(class_2680 blockState, class_2470 rotation) {
/*  37 */     if (rotation == class_2470.field_11467) {
/*  38 */       return blockState;
/*     */     }
/*  40 */     if (ignoreRotation.contains(blockState.method_26204())) {
/*  41 */       return blockState;
/*     */     }
/*  43 */     if (customRotateY.containsKey(blockState)) {
/*  44 */       switch (rotation) { default: throw new IncompatibleClassChangeError();
/*     */         case field_12569: 
/*     */         case field_12574: 
/*     */         case field_12571: 
/*  48 */         case null: break; }  int rotations = 3;
/*     */       
/*  50 */       while (rotations > 0) {
/*  51 */         class_2680 rotated = customRotateY.get(blockState);
/*  52 */         if (rotated == blockState)
/*  53 */           return blockState; 
/*  54 */         if (rotated == null) {
/*     */           break;
/*     */         }
/*  57 */         blockState = rotated;
/*  58 */         rotations--;
/*     */       } 
/*  60 */       if (rotations > 0) {
/*  61 */         switch (rotations) { case 1: 
/*     */           case 2:
/*     */           
/*     */           case 3:
/*  65 */            }  throw new FaultyImplementationError();
/*     */       } 
/*     */ 
/*     */       
/*  69 */       return blockState;
/*     */     } 
/*     */     
/*  72 */     return blockState.method_26186(rotation);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class_2680 flipX(class_2680 blockState) {
/*  77 */     if (ignoreRotation.contains(blockState.method_26204())) {
/*  78 */       return blockState;
/*     */     }
/*  80 */     class_2680 custom = customFlipX.get(blockState);
/*  81 */     if (custom != null) {
/*  82 */       return custom;
/*     */     }
/*  84 */     if (blockState.method_26204() instanceof class_2281) {
/*     */       try {
/*  86 */         return doFixedChestFlip(blockState, class_2350.class_2351.field_11048, class_2350.class_2351.field_11051);
/*  87 */       } catch (Exception exception) {}
/*     */     }
/*  89 */     return blockState.method_26185(class_2415.field_11301);
/*     */   }
/*     */   @NotNull
/*     */   private static class_2680 doFixedChestFlip(class_2680 blockState, class_2350.class_2351 parallel, class_2350.class_2351 perpendicular) {
/*  93 */     class_2350 direction = (class_2350)blockState.method_11654((class_2769)class_2281.field_10768);
/*  94 */     if (direction.method_10166() == parallel)
/*  95 */       return (class_2680)blockState.method_11657((class_2769)class_2281.field_10768, (Comparable)direction.method_10153()); 
/*  96 */     if (direction.method_10166() == perpendicular) {
/*  97 */       class_2745 chestType = (class_2745)blockState.method_11654((class_2769)class_2281.field_10770);
/*  98 */       switch (chestType) { default: throw new IncompatibleClassChangeError();case field_12569: case field_12574: case field_12571: break; }  return 
/*     */ 
/*     */         
/* 101 */         (class_2680)blockState.method_11657((class_2769)class_2281.field_10770, (Comparable)class_2745.field_12574);
/*     */     } 
/*     */     
/* 104 */     return blockState;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class_2680 flipZ(class_2680 blockState) {
/* 109 */     if (ignoreRotation.contains(blockState.method_26204())) {
/* 110 */       return blockState;
/*     */     }
/* 112 */     class_2680 custom = customFlipZ.get(blockState);
/* 113 */     if (custom != null) {
/* 114 */       return custom;
/*     */     }
/* 116 */     if (blockState.method_26204() instanceof class_2281) {
/*     */       
/*     */       try {
/* 119 */         return doFixedChestFlip(blockState, class_2350.class_2351.field_11051, class_2350.class_2351.field_11048);
/* 120 */       } catch (Exception exception) {}
/*     */     }
/* 122 */     return blockState.method_26185(class_2415.field_11300);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class_2680 flipY(class_2680 blockState) {
/* 127 */     if (ignoreRotation.contains(blockState.method_26204())) {
/* 128 */       return blockState;
/*     */     }
/* 130 */     class_2680 custom = customFlipY.get(blockState);
/* 131 */     if (custom != null) {
/* 132 */       return custom;
/*     */     }
/* 134 */     if (blockState.method_28498((class_2769)class_2741.field_12518)) {
/* 135 */       class_2760 half = (class_2760)blockState.method_11654((class_2769)class_2741.field_12518);
/* 136 */       half = (half == class_2760.field_12619) ? class_2760.field_12617 : class_2760.field_12619;
/* 137 */       return (class_2680)blockState.method_11657((class_2769)class_2741.field_12518, (Comparable)half);
/*     */     } 
/* 139 */     if (blockState.method_28498((class_2769)class_2741.field_12533)) {
/* 140 */       class_2756 half = (class_2756)blockState.method_11654((class_2769)class_2741.field_12533);
/* 141 */       half = (half == class_2756.field_12609) ? class_2756.field_12607 : class_2756.field_12609;
/* 142 */       return (class_2680)blockState.method_11657((class_2769)class_2741.field_12533, (Comparable)half);
/*     */     } 
/* 144 */     if (blockState.method_28498((class_2769)class_2741.field_12485)) {
/* 145 */       class_2771 slabType = (class_2771)blockState.method_11654((class_2769)class_2741.field_12485);
/* 146 */       if (slabType == class_2771.field_12679)
/* 147 */         return (class_2680)blockState.method_11657((class_2769)class_2741.field_12485, (Comparable)class_2771.field_12681); 
/* 148 */       if (slabType == class_2771.field_12681) {
/* 149 */         return (class_2680)blockState.method_11657((class_2769)class_2741.field_12485, (Comparable)class_2771.field_12679);
/*     */       }
/*     */     } 
/* 152 */     if (blockState.method_28498((class_2769)class_2741.field_12525)) {
/* 153 */       class_2350 facing = (class_2350)blockState.method_11654((class_2769)class_2741.field_12525);
/* 154 */       if (facing.method_10166() == class_2350.class_2351.field_11052) {
/* 155 */         return (class_2680)blockState.method_11657((class_2769)class_2741.field_12525, (Comparable)facing.method_10153());
/*     */       }
/*     */     } 
/* 158 */     if (blockState.method_28498((class_2769)class_2741.field_12519) && blockState.method_28498((class_2769)class_2741.field_12546)) {
/* 159 */       boolean up = ((Boolean)blockState.method_11654((class_2769)class_2741.field_12519)).booleanValue();
/* 160 */       boolean down = ((Boolean)blockState.method_11654((class_2769)class_2741.field_12546)).booleanValue();
/* 161 */       return (class_2680)((class_2680)blockState.method_11657((class_2769)class_2741.field_12519, Boolean.valueOf(down))).method_11657((class_2769)class_2741.field_12546, Boolean.valueOf(up));
/*     */     } 
/* 163 */     return blockState;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public static class_2680 readVanillaStateByString(String input) {
/*     */     try {
/* 169 */       class_2259.class_7211 result = class_2259.method_41957(VersionUtils.createLookup((class_2378)class_7923.field_41175), input, false);
/* 170 */       return result.comp_622();
/* 171 */     } catch (Exception e) {
/* 172 */       return class_2246.field_10124.method_9564();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\BlockHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */