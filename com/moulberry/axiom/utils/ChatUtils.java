/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import net.minecraft.class_124;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_746;
/*    */ 
/*    */ public class ChatUtils
/*    */ {
/*    */   public static void sendCommand(String command) {
/* 12 */     class_746 localPlayer = (class_310.method_1551()).field_1724;
/* 13 */     if (localPlayer != null)
/*    */     {
/*    */ 
/*    */       
/* 17 */       localPlayer.field_3944.method_45731(command);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public static void tip(class_2561 tip) {
/* 23 */     class_746 localPlayer = (class_310.method_1551()).field_1724;
/* 24 */     if (localPlayer != null) {
/* 25 */       (class_310.method_1551()).field_1705.method_1743().method_1812((class_2561)class_2561.method_43470("[Axiom] ").method_10852(tip).method_27692(class_124.field_1060));
/*    */     } else {
/* 27 */       Axiom.LOGGER.info(tip.getString());
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void tip(String tip) {
/* 32 */     class_746 localPlayer = (class_310.method_1551()).field_1724;
/* 33 */     if (localPlayer != null) {
/* 34 */       (class_310.method_1551()).field_1705.method_1743().method_1812((class_2561)class_2561.method_43470("[Axiom] " + tip).method_27692(class_124.field_1060));
/*    */     } else {
/* 36 */       Axiom.LOGGER.info(tip);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void warning(class_2561 component) {
/* 41 */     class_746 localPlayer = (class_310.method_1551()).field_1724;
/* 42 */     if (localPlayer != null) {
/* 43 */       (class_310.method_1551()).field_1705.method_1743().method_1812((class_2561)class_2561.method_43470("[Axiom] ").method_10852(component).method_27692(class_124.field_1054));
/*    */     } else {
/* 45 */       Axiom.LOGGER.warn(component.getString());
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void warning(String warning) {
/* 50 */     class_746 localPlayer = (class_310.method_1551()).field_1724;
/* 51 */     if (localPlayer != null) {
/* 52 */       (class_310.method_1551()).field_1705.method_1743().method_1812((class_2561)class_2561.method_43470("[Axiom] " + warning).method_27692(class_124.field_1054));
/*    */     } else {
/* 54 */       Axiom.LOGGER.warn(warning);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void error(class_2561 error) {
/* 59 */     class_746 localPlayer = (class_310.method_1551()).field_1724;
/* 60 */     if (localPlayer != null) {
/* 61 */       (class_310.method_1551()).field_1705.method_1743().method_1812((class_2561)class_2561.method_43470("[Axiom] ").method_10852(error).method_27692(class_124.field_1061));
/*    */     } else {
/* 63 */       Axiom.LOGGER.error(error.getString());
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void error(String error) {
/* 68 */     class_746 localPlayer = (class_310.method_1551()).field_1724;
/* 69 */     if (localPlayer != null) {
/* 70 */       (class_310.method_1551()).field_1705.method_1743().method_1812((class_2561)class_2561.method_43470("[Axiom] " + error).method_27692(class_124.field_1061));
/*    */     } else {
/* 72 */       Axiom.LOGGER.error(error);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\ChatUtils.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */