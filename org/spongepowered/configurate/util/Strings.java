/*    */ package org.spongepowered.configurate.util;
/*    */ 
/*    */ import java.util.Objects;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Strings
/*    */ {
/*    */   public static String repeat(String content, int times) {
/* 42 */     Objects.requireNonNull(content, "content");
/*    */     
/* 44 */     switch (times) { case 0:
/* 45 */         return "";
/* 46 */       case 1: return content; }
/*    */     
/* 48 */     StringBuilder ret = new StringBuilder(content.length() * times);
/* 49 */     for (int i = 0; i < times; i++) {
/* 50 */       ret.append(content);
/*    */     }
/* 52 */     return ret.toString();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean isBlank(String test) {
/* 67 */     for (int i = 0, len = test.length(); i < len; i++) {
/* 68 */       if (!Character.isWhitespace(test.charAt(i))) {
/* 69 */         return false;
/*    */       }
/*    */     } 
/* 72 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurat\\util\Strings.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */