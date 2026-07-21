/*    */ package org.luaj.vm2.ast;
/*    */ 
/*    */ import java.nio.charset.StandardCharsets;
/*    */ import org.luaj.vm2.LuaString;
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
/*    */ public class Str
/*    */ {
/*    */   public static LuaString quoteString(String image) {
/* 33 */     String s = image.substring(1, image.length() - 1);
/* 34 */     byte[] bytes = unquote(s);
/* 35 */     return LuaString.valueUsing(bytes);
/*    */   }
/*    */   
/*    */   public static LuaString charString(String image) {
/* 39 */     String s = image.substring(1, image.length() - 1);
/* 40 */     byte[] bytes = unquote(s);
/* 41 */     return LuaString.valueUsing(bytes);
/*    */   }
/*    */   
/*    */   public static LuaString longString(String image) {
/* 45 */     int i = image.indexOf('[', image.indexOf('[') + 1) + 1;
/* 46 */     String[] s = image.substring(i, image.length() - i).split("^\\r?\\n?", 2);
/* 47 */     byte[] b = s[s.length - 1].getBytes(StandardCharsets.UTF_8);
/* 48 */     return LuaString.valueUsing(b);
/*    */   }
/*    */   
/*    */   public static byte[] unquote(String s) {
/* 52 */     StringBuilder builder = new StringBuilder();
/* 53 */     char[] c = s.toCharArray();
/* 54 */     for (int i = 0, n = c.length; i < n; i++) {
/* 55 */       if (c[i] == '\\' && i < n - 1) {
/* 56 */         int d; int j; switch (c[++i]) { case '0': case '1': case '2': case '3': case '4': case '5': case '6': case '7': case '8':
/*    */           case '9':
/* 58 */             d = c[i++] - 48;
/* 59 */             for (j = 0; i < n && j < 2 && c[i] >= '0' && c[i] <= '9'; i++, j++)
/* 60 */               d = d * 10 + c[i] - 48; 
/* 61 */             builder.append((char)d);
/* 62 */             i--; break;
/*    */           case 'a':
/* 64 */             builder.append('\007'); break;
/* 65 */           case 'b': builder.append('\b'); break;
/* 66 */           case 'f': builder.append('\f'); break;
/* 67 */           case 'n': builder.append('\n'); break;
/* 68 */           case 'r': builder.append('\r'); break;
/* 69 */           case 't': builder.append('\t'); break;
/* 70 */           case 'v': builder.append('\013'); break;
/* 71 */           case '"': builder.append('"'); break;
/* 72 */           case '\'': builder.append('\''); break;
/* 73 */           case '\\': builder.append('\\'); break;
/* 74 */           default: builder.append(c[i]); break; }
/*    */       
/*    */       } else {
/* 77 */         builder.append(c[i]);
/*    */       } 
/*    */     } 
/* 80 */     return builder.toString().getBytes(StandardCharsets.UTF_8);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\ast\Str.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */