/*     */ package com.moulberry.axiom.integration;
/*     */ 
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.hooks.ClientLevelExt;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSetFlySpeed;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSetGameMode;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSetTime;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_1656;
/*     */ import net.minecraft.class_1934;
/*     */ import net.minecraft.class_2596;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_636;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_746;
/*     */ 
/*     */ public class ServerIntegration {
/*  20 */   private static Float pendingFlySpeed = null;
/*  21 */   private static class_1934 pendingGameType = null;
/*  22 */   private static Integer pendingTime = null;
/*  23 */   private static Boolean pendingTimeFrozen = null;
/*  24 */   private static List<class_2596<?>> pendingPackets = new ArrayList<>();
/*     */   
/*  26 */   private static int suppressTimeUpdateTicks = 0;
/*     */   
/*     */   public static void changeFlySpeed(float flySpeed) {
/*  29 */     if (!AxiomClient.hasPermission(AxiomPermission.PLAYER_SPEED)) {
/*     */       return;
/*     */     }
/*     */     
/*  33 */     flySpeed = Math.max(-1.0F, Math.min(1.0F, flySpeed));
/*     */     
/*  35 */     class_746 player = (class_310.method_1551()).field_1724;
/*  36 */     if (player == null)
/*  37 */       return;  class_1656 abilities = player.method_31549();
/*  38 */     abilities.method_7248(flySpeed);
/*  39 */     pendingFlySpeed = Float.valueOf(flySpeed);
/*     */   }
/*     */   
/*     */   public static void syncFlySpeed() {
/*  43 */     class_746 player = (class_310.method_1551()).field_1724;
/*  44 */     if (player == null)
/*  45 */       return;  class_1656 abilities = player.method_31549();
/*  46 */     pendingFlySpeed = Float.valueOf(abilities.method_7252());
/*     */   }
/*     */   
/*     */   public static void changeGameMode(class_1934 gameType) {
/*  50 */     switch (gameType) { case field_9215: 
/*     */       case field_9220: 
/*     */       case field_9216: 
/*     */       case field_9219: 
/*     */       default:
/*  55 */         break; }  AxiomPermission permission = AxiomPermission.PLAYER_GAMEMODE;
/*     */     
/*  57 */     if (!AxiomClient.hasPermission(permission)) {
/*     */       return;
/*     */     }
/*     */     
/*  61 */     class_636 gameMode = (class_310.method_1551()).field_1761;
/*  62 */     if (gameMode != null) gameMode.method_2907(gameType); 
/*  63 */     pendingGameType = gameType;
/*     */   }
/*     */   
/*     */   public static void sendPacketAfterUpdates(class_2596<?> packet) {
/*  67 */     pendingPackets.add(packet);
/*     */   }
/*     */   
/*     */   public static class_1934 getGameType() {
/*  71 */     class_636 gameMode = (class_310.method_1551()).field_1761;
/*  72 */     if (gameMode != null) {
/*  73 */       return gameMode.method_2920();
/*     */     }
/*  75 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void changeTime(int time) {
/*  80 */     if (!AxiomClient.hasPermission(AxiomPermission.WORLD_TIME)) {
/*     */       return;
/*     */     }
/*     */     
/*  84 */     class_638 level = (class_310.method_1551()).field_1687;
/*  85 */     if (level != null) level.method_28104().method_165(time); 
/*  86 */     suppressTimeUpdateTicks = 20;
/*  87 */     pendingTime = Integer.valueOf(time);
/*     */   }
/*     */   
/*     */   public static void changeTimeFrozen(boolean frozen) {
/*  91 */     if (!AxiomClient.hasPermission(AxiomPermission.WORLD_TIME)) {
/*     */       return;
/*     */     }
/*     */     
/*  95 */     class_638 level = (class_310.method_1551()).field_1687;
/*  96 */     if (level != null) {
/*  97 */       ((ClientLevelExt)level).axiom$setTimeFrozen(frozen);
/*     */     }
/*  99 */     suppressTimeUpdateTicks = 20;
/* 100 */     pendingTimeFrozen = Boolean.valueOf(frozen);
/*     */   }
/*     */   
/*     */   public static boolean shouldSuppressTimeUpdates() {
/* 104 */     return (suppressTimeUpdateTicks > 0);
/*     */   }
/*     */   
/*     */   public static void sendPendingUpdates() {
/* 108 */     if (suppressTimeUpdateTicks > 0) suppressTimeUpdateTicks--;
/*     */     
/* 110 */     class_746 player = (class_310.method_1551()).field_1724;
/* 111 */     class_638 level = (class_310.method_1551()).field_1687;
/* 112 */     if (player == null || level == null) {
/* 113 */       pendingGameType = null;
/* 114 */       pendingFlySpeed = null;
/* 115 */       pendingTime = null;
/* 116 */       pendingTimeFrozen = null;
/* 117 */       pendingPackets.clear();
/*     */       
/*     */       return;
/*     */     } 
/* 121 */     if (pendingGameType != null) {
/* 122 */       (new AxiomServerboundSetGameMode(pendingGameType)).send();
/*     */     }
/*     */     
/* 125 */     if (pendingFlySpeed != null) {
/* 126 */       (new AxiomServerboundSetFlySpeed(pendingFlySpeed.floatValue())).send();
/*     */     }
/*     */     
/* 129 */     if (pendingTime != null) {
/* 130 */       (new AxiomServerboundSetTime(level.method_27983(), pendingTime, pendingTimeFrozen)).send();
/* 131 */     } else if (pendingTimeFrozen != null && pendingTimeFrozen.booleanValue()) {
/*     */       
/* 133 */       (new AxiomServerboundSetTime(level.method_27983(), Integer.valueOf((int)(level.method_8532() % 24000L)), pendingTimeFrozen)).send();
/* 134 */     } else if (pendingTimeFrozen != null && !pendingTimeFrozen.booleanValue()) {
/* 135 */       (new AxiomServerboundSetTime(level.method_27983(), null, pendingTimeFrozen)).send();
/*     */     } 
/*     */     
/* 138 */     for (class_2596<?> packet : pendingPackets) {
/* 139 */       player.field_3944.method_52787(packet);
/*     */     }
/*     */     
/* 142 */     pendingGameType = null;
/* 143 */     pendingFlySpeed = null;
/* 144 */     pendingTime = null;
/* 145 */     pendingTimeFrozen = null;
/* 146 */     pendingPackets.clear();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\integration\ServerIntegration.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */