/*     */ package com.moulberry.axiom.capabilities;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.VersionUtils;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.hooks.MinecraftExt;
/*     */ import com.moulberry.axiom.restrictions.ClientRestrictions;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1269;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2741;
/*     */ import net.minecraft.class_2756;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3959;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_636;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_746;
/*     */ 
/*     */ public class FastPlace
/*     */ {
/*     */   private static class_243 lastView;
/*  34 */   private static Object2IntMap<class_2338> placedPositions = (Object2IntMap<class_2338>)new Object2IntOpenHashMap();
/*  35 */   private static int fastPlaceDisabledTimer = 0;
/*     */   
/*     */   public static void tick() {
/*  38 */     if (BuilderToolManager.isToolSlotActive())
/*  39 */       return;  if (!Capability.FAST_PLACE.isEnabled() || Capability.REPLACE_MODE.isEnabled()) {
/*  40 */       placedPositions.clear();
/*     */       
/*     */       return;
/*     */     } 
/*  44 */     if (fastPlaceDisabledTimer > 0) {
/*  45 */       fastPlaceDisabledTimer--;
/*     */       
/*     */       return;
/*     */     } 
/*  49 */     class_310 mc = class_310.method_1551();
/*  50 */     MinecraftExt ext = (MinecraftExt)mc;
/*     */     
/*  52 */     if (ext.axiom$getRightClickDelay() > 0) {
/*  53 */       class_239 hitResult = (class_310.method_1551()).field_1765;
/*  54 */       if (hitResult.method_17783() == class_239.class_240.field_1332) {
/*  55 */         class_2338 blockPos = ((class_3965)hitResult).method_17777();
/*  56 */         if (!placedPositions.containsKey(blockPos)) {
/*  57 */           ((MinecraftExt)mc).axiom$setRightClickDelay(0);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  62 */     Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
/*  63 */     for (ObjectIterator<Map.Entry<class_2338, Integer>> objectIterator = placedPositions.entrySet().iterator(); objectIterator.hasNext(); ) { Map.Entry<class_2338, Integer> entry = objectIterator.next();
/*  64 */       if (((Integer)entry.getValue()).intValue() > 0) {
/*  65 */         object2IntOpenHashMap.put(entry.getKey(), ((Integer)entry.getValue()).intValue() - 1);
/*     */       } }
/*     */     
/*  68 */     placedPositions = (Object2IntMap<class_2338>)object2IntOpenHashMap;
/*     */   }
/*     */   
/*     */   public static void afterUseItemOn(class_239 hitResult, boolean angel) {
/*  72 */     if (BuilderToolManager.isToolSlotActive())
/*  73 */       return;  if (!Capability.FAST_PLACE.isEnabled() || (Capability.REPLACE_MODE.isEnabled() && !angel))
/*     */       return; 
/*  75 */     if (hitResult.method_17783() == class_239.class_240.field_1332) {
/*  76 */       class_3965 blockHitResult = (class_3965)hitResult;
/*  77 */       placedPositions.put(blockHitResult.method_17777(), 3);
/*     */       
/*  79 */       class_2338 placedAt = blockHitResult.method_17777().method_10093(blockHitResult.method_17780());
/*  80 */       placedPositions.put(placedAt, 3);
/*     */ 
/*     */       
/*  83 */       class_638 level = (class_310.method_1551()).field_1687;
/*  84 */       if (level != null) {
/*  85 */         class_2680 blockAt = level.method_8320(placedAt);
/*  86 */         if (blockAt.method_28498((class_2769)class_2741.field_12533) && blockAt
/*  87 */           .method_11654((class_2769)class_2741.field_12533) == class_2756.field_12607) {
/*  88 */           placedPositions.put(placedAt.method_10084(), 3);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void disableTemporarily() {
/*  95 */     fastPlaceDisabledTimer = 5;
/*     */   }
/*     */   
/*     */   public static void resetPlacedPositions() {
/*  99 */     placedPositions.clear();
/*     */   }
/*     */   
/*     */   public static void setLastView(class_243 lastView) {
/* 103 */     FastPlace.lastView = lastView;
/*     */   }
/*     */   
/*     */   public static boolean handleFastPlace(class_638 level, class_746 localPlayer, class_636 gameMode) {
/* 107 */     if (fastPlaceDisabledTimer > 0) return false; 
/* 108 */     if (!Capability.FAST_PLACE.isEnabled() || Capability.REPLACE_MODE.isEnabled()) return false;
/*     */     
/* 110 */     class_239 mcHitResult = (class_310.method_1551()).field_1765;
/* 111 */     if (mcHitResult == null || mcHitResult.method_17783() != class_239.class_240.field_1332) {
/* 112 */       return false;
/*     */     }
/*     */     
/* 115 */     float range = (float)localPlayer.method_55754();
/* 116 */     int infiniteReachLimit = ClientRestrictions.getInfiniteReachLimit();
/* 117 */     if (Capability.INFINITE_REACH.isEnabled() && infiniteReachLimit > range) {
/* 118 */       range = infiniteReachLimit;
/*     */     }
/*     */     
/* 121 */     boolean swung = false;
/* 122 */     for (int i = 0; i < 100; i++) {
/* 123 */       class_243 eye = localPlayer.method_5836(i / 100.0F);
/* 124 */       class_243 view = lastView.method_35590(localPlayer.method_5828(1.0F), (i / 100.0F));
/* 125 */       class_243 end = eye.method_1031(view.field_1352 * range, view.field_1351 * range, view.field_1350 * range);
/*     */       
/* 127 */       class_3965 hitResult = level.method_17742(new class_3959(eye, end, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)localPlayer));
/* 128 */       if (hitResult.method_17783() == class_239.class_240.field_1333 && Capability.INFINITE_REACH.isEnabled() && infiniteReachLimit < 0) {
/* 129 */         RayCaster.RaycastResult result = RayCaster.raycast((class_1937)level, eye, view, false, false);
/* 130 */         if (result == null)
/* 131 */           continue;  hitResult = new class_3965(result.getLocation(), result.direction(), result.blockPos(), false);
/*     */       } 
/*     */       
/* 134 */       if (hitResult.method_17783() == class_239.class_240.field_1332 && !placedPositions.containsKey(hitResult.method_17777())) {
/* 135 */         placedPositions.put(hitResult.method_17777(), 3);
/*     */         
/* 137 */         for (class_1268 interactionHand : class_1268.values()) {
/* 138 */           class_1799 itemInHand = localPlayer.method_5998(interactionHand);
/* 139 */           if (!itemInHand.method_7960() && !(itemInHand.method_7909() instanceof net.minecraft.class_1747)) {
/* 140 */             return false;
/*     */           }
/*     */           
/* 143 */           class_1269 interactionResult = gameMode.method_2896(localPlayer, interactionHand, hitResult);
/* 144 */           if (interactionResult.method_23665()) {
/* 145 */             if (!swung && VersionUtils.shouldSwing(interactionResult)) {
/* 146 */               swung = true;
/* 147 */               localPlayer.method_6104(class_1268.field_5808);
/*     */             } 
/* 149 */             if (fastPlaceDisabledTimer > 0) return true; 
/*     */             break;
/*     */           } 
/* 152 */           if (fastPlaceDisabledTimer > 0) return true;
/*     */         
/*     */         } 
/*     */       } 
/*     */       continue;
/*     */     } 
/* 158 */     return true;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\capabilities\FastPlace.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */