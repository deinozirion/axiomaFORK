/*     */ package org.spongepowered.configurate.util;
/*     */ 
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum NamingSchemes
/*     */   implements NamingScheme
/*     */ {
/*  34 */   PASSTHROUGH
/*     */   {
/*     */     public String coerce(String input) {
/*  37 */       return input;
/*     */     }
/*     */   },
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  46 */   CAMEL_CASE
/*     */   {
/*     */     public String coerce(String input)
/*     */     {
/*  50 */       Matcher match = NamingSchemes.DASH_UNDERSCORE.matcher(input);
/*  51 */       if (!match.find()) {
/*  52 */         return input;
/*     */       }
/*  54 */       StringBuffer ret = new StringBuffer(input.length());
/*     */       while (true) {
/*  56 */         match.appendReplacement(ret, "");
/*  57 */         ret.appendCodePoint(input.codePointAt(match.start()));
/*  58 */         ret.appendCodePoint(Character.toUpperCase(input.codePointBefore(match.end())));
/*  59 */         if (!match.find()) {
/*  60 */           match.appendTail(ret);
/*  61 */           return ret.toString();
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/*     */     
/*     */     }
/*     */   },
/*  70 */   SNAKE_CASE
/*     */   {
/*     */     public String coerce(String input) {
/*  73 */       return enforceLowerCaseSeparatorChar(input, '_', '-');
/*     */     }
/*     */   },
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  82 */   LOWER_CASE_DASHED
/*     */   {
/*     */     public String coerce(String input) {
/*  85 */       return enforceLowerCaseSeparatorChar(input, '-', '_');
/*     */     } };
/*     */   
/*     */   static {
/*  89 */     DASH_UNDERSCORE = Pattern.compile(".[-_].");
/*     */   }
/*     */   
/*     */   private static final Pattern DASH_UNDERSCORE;
/*     */   
/*     */   private static String enforceLowerCaseSeparatorChar(String input, char preferredDelimiter, char convertDelimiter) {
/*  95 */     StringBuilder build = new StringBuilder(input);
/*  96 */     for (int i = 0; i < build.length(); i++) {
/*  97 */       int ch = build.codePointAt(i);
/*  98 */       if (ch == convertDelimiter) {
/*  99 */         if (i != 0 && i != build.length() - 1) {
/* 100 */           build.setCharAt(i, preferredDelimiter);
/*     */         }
/* 102 */       } else if (Character.isUpperCase(ch)) {
/* 103 */         build.insert(i++, preferredDelimiter);
/* 104 */         int lower = Character.toLowerCase(ch);
/* 105 */         if (Character.isBmpCodePoint(lower)) {
/* 106 */           build.setCharAt(i, (char)lower);
/*     */         } else {
/* 108 */           build.setCharAt(i++, Character.highSurrogate(lower));
/* 109 */           build.setCharAt(i, Character.lowSurrogate(lower));
/*     */         } 
/*     */       } 
/*     */     } 
/* 113 */     return build.toString();
/*     */   }
/*     */   
/*     */   private static final char UNDERSCORE = '_';
/*     */   private static final char DASH = '-';
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurat\\util\NamingSchemes.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */