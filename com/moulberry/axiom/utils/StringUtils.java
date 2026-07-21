/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.chars.CharOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.chars.CharSet;
/*     */ import java.util.regex.Pattern;
/*     */ import net.minecraft.class_2960;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StringUtils
/*     */ {
/*     */   public static String convertResourceToPretty(class_2960 resource) {
/*  13 */     StringBuilder builder = new StringBuilder();
/*     */     
/*  15 */     if (!resource.method_12836().equals("minecraft")) {
/*  16 */       builder.append('(');
/*  17 */       builder.append(convertSnakeToWords(resource.method_12836()));
/*  18 */       builder.append(") ");
/*     */     } 
/*     */     
/*  21 */     builder.append(convertSnakeToWords(resource.method_12832()));
/*     */     
/*  23 */     return builder.toString().strip();
/*     */   }
/*     */   
/*     */   public static String convertSnakeToWords(String snake) {
/*  27 */     StringBuilder builder = new StringBuilder();
/*  28 */     boolean capitalize = true;
/*     */     
/*  30 */     int length = snake.length();
/*  31 */     for (int i = 0; i < length; i++) {
/*  32 */       char c = snake.charAt(i);
/*  33 */       if (c == '_') {
/*  34 */         builder.append(' ');
/*  35 */         capitalize = true;
/*  36 */       } else if (capitalize) {
/*  37 */         builder.append(Character.toUpperCase(c));
/*  38 */         capitalize = false;
/*     */       } else {
/*  40 */         builder.append(Character.toLowerCase(c));
/*     */       } 
/*     */     } 
/*     */     
/*  44 */     if (capitalize) {
/*  45 */       builder.append('_');
/*     */     }
/*     */     
/*  48 */     return builder.toString().strip();
/*     */   }
/*     */   
/*     */   public static String convertSnakeToCamel(String snake) {
/*  52 */     StringBuilder builder = new StringBuilder();
/*  53 */     boolean capitalize = false;
/*     */     
/*  55 */     int length = snake.length();
/*  56 */     for (int i = 0; i < length; i++) {
/*  57 */       char c = snake.charAt(i);
/*  58 */       if (c == '_') {
/*  59 */         capitalize = true;
/*  60 */       } else if (capitalize) {
/*  61 */         builder.append(Character.toUpperCase(c));
/*  62 */         capitalize = false;
/*     */       } else {
/*  64 */         builder.append(Character.toLowerCase(c));
/*     */       } 
/*     */     } 
/*     */     
/*  68 */     if (capitalize) {
/*  69 */       builder.append('_');
/*     */     }
/*     */     
/*  72 */     return builder.toString();
/*     */   }
/*     */   
/*  75 */   private static final CharSet ILLEGAL_CHARACTERS = (CharSet)new CharOpenHashSet();
/*     */   static {
/*  77 */     ILLEGAL_CHARACTERS.add('/');
/*  78 */     ILLEGAL_CHARACTERS.add('?');
/*  79 */     ILLEGAL_CHARACTERS.add('<');
/*  80 */     ILLEGAL_CHARACTERS.add('>');
/*  81 */     ILLEGAL_CHARACTERS.add('\\');
/*  82 */     ILLEGAL_CHARACTERS.add(':');
/*  83 */     ILLEGAL_CHARACTERS.add('*');
/*  84 */     ILLEGAL_CHARACTERS.add('%');
/*  85 */     ILLEGAL_CHARACTERS.add('|');
/*  86 */     ILLEGAL_CHARACTERS.add('"'); char c;
/*  87 */     for (c = Character.MIN_VALUE; c <= '\037'; c = (char)(c + 1)) {
/*  88 */       ILLEGAL_CHARACTERS.add(c);
/*     */     }
/*  90 */     for (c = ''; c <= ''; c = (char)(c + 1)) {
/*  91 */       ILLEGAL_CHARACTERS.add(c);
/*     */     }
/*     */   }
/*     */   
/*  95 */   private static final Pattern WINDOWS_RESERVED_REGEX = Pattern.compile("(?:con|prn|aux|nul|com[0-9]|lpt[0-9])(?:\\..*)?$", 2);
/*     */   
/*     */   public static String sanitizePath(String string) {
/*  98 */     StringBuilder builder = new StringBuilder();
/*     */     
/* 100 */     for (char c : string.toCharArray()) {
/* 101 */       if (!ILLEGAL_CHARACTERS.contains(c)) {
/* 102 */         builder.append(c);
/*     */       }
/*     */     } 
/*     */     
/* 106 */     string = builder.toString();
/*     */     
/* 108 */     if (WINDOWS_RESERVED_REGEX.matcher(string).matches()) {
/* 109 */       string = "_" + string + "_";
/*     */     }
/*     */     
/* 112 */     string = string.strip();
/*     */     
/* 114 */     while (string.startsWith(".")) {
/* 115 */       string = string.substring(1);
/*     */     }
/*     */     
/* 118 */     if (string.isEmpty()) {
/* 119 */       return "__EMPTY__";
/*     */     }
/*     */     
/* 122 */     return string;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\StringUtils.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */