/*    */ package com.moulberry.axiom.i18n;
/*    */ 
/*    */ import java.util.IllegalFormatException;
/*    */ import net.minecraft.class_2477;
/*    */ 
/*    */ 
/*    */ public class AxiomI18n
/*    */ {
/*  9 */   private static volatile class_2477 language = class_2477.method_10517();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void setLanguage(class_2477 language) {
/* 15 */     AxiomI18n.language = language;
/*    */   }
/*    */   
/*    */   public static String get(String string) {
/* 19 */     return language.method_48307(string);
/*    */   }
/*    */   
/*    */   public static String getOrDefault(String string, String defaultValue) {
/* 23 */     return language.method_4679(string, defaultValue);
/*    */   }
/*    */   
/*    */   public static String get(String string, Object... objects) {
/* 27 */     String string2 = language.method_48307(string);
/*    */     try {
/* 29 */       return String.format(string2, objects);
/*    */     }
/* 31 */     catch (IllegalFormatException illegalFormatException) {
/* 32 */       return "Format error: " + string2;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static boolean exists(String string) {
/* 37 */     return language.method_4678(string);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\i18n\AxiomI18n.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */