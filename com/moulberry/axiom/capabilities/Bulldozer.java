/*    */ package com.moulberry.axiom.capabilities;
/*    */ 
/*    */ import com.moulberry.axiom.mixin.MultiPlayerGameModeAccessor;
/*    */ import com.moulberry.axiom.restrictions.ClientRestrictions;
/*    */ import net.minecraft.class_1268;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_239;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_3959;
/*    */ import net.minecraft.class_3965;
/*    */ import net.minecraft.class_636;
/*    */ import net.minecraft.class_638;
/*    */ import net.minecraft.class_746;
/*    */ 
/*    */ public class Bulldozer
/*    */ {
/*    */   private static int instabreakCountdown;
/*    */   private static class_243 lastView;
/*    */   
/*    */   public static void resetInstabreakCountdown() {
/* 21 */     instabreakCountdown = 10;
/*    */   }
/*    */   
/*    */   public static void increaseInstabreakCountdown() {
/* 25 */     if (instabreakCountdown < 10) {
/* 26 */       instabreakCountdown++;
/*    */     }
/*    */   }
/*    */   
/*    */   public static void setLastView(class_243 lastView) {
/* 31 */     Bulldozer.lastView = lastView;
/*    */   }
/*    */   
/*    */   public static boolean handleInstabreak(class_638 level, class_746 localPlayer, class_636 gameMode) {
/* 35 */     int infiniteReachLimit = ClientRestrictions.getInfiniteReachLimit();
/* 36 */     if (instabreakCountdown > 0 || lastView == null || (Capability.INFINITE_REACH.isEnabled() && (infiniteReachLimit < 0 || infiniteReachLimit > 16))) {
/* 37 */       int delay = ((MultiPlayerGameModeAccessor)gameMode).getDestroyDelay();
/* 38 */       int newDelay = Math.max(0, delay - 5 + instabreakCountdown / 2);
/* 39 */       ((MultiPlayerGameModeAccessor)gameMode).setDestroyDelay(newDelay);
/*    */       
/* 41 */       if (instabreakCountdown > 0) instabreakCountdown--; 
/* 42 */       return false;
/*    */     } 
/*    */     
/* 45 */     float range = (float)localPlayer.method_55754();
/* 46 */     if (Capability.INFINITE_REACH.isEnabled() && infiniteReachLimit > range) {
/* 47 */       range = infiniteReachLimit;
/*    */     }
/*    */     
/* 50 */     boolean swung = false;
/* 51 */     for (int i = 0; i < 100; i++) {
/* 52 */       class_243 eye = localPlayer.method_5836(i / 100.0F);
/* 53 */       class_243 view = lastView.method_35590(localPlayer.method_5828(1.0F), (i / 100.0F));
/* 54 */       class_243 end = eye.method_1031(view.field_1352 * range, view.field_1351 * range, view.field_1350 * range);
/*    */       
/* 56 */       class_3965 hitResult = level.method_17742(new class_3959(eye, end, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)localPlayer));
/*    */       
/* 58 */       if (hitResult.method_17783() == class_239.class_240.field_1332) {
/* 59 */         ((MultiPlayerGameModeAccessor)gameMode).setDestroyDelay(0);
/* 60 */         gameMode.method_2902(hitResult.method_17777(), hitResult.method_17780());
/*    */         
/* 62 */         if (!swung) {
/* 63 */           swung = true;
/* 64 */           localPlayer.method_6104(class_1268.field_5808);
/*    */         } 
/*    */       } 
/*    */     } 
/* 68 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\capabilities\Bulldozer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */