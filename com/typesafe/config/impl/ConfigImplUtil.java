/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigSyntax;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.ObjectInputStream;
/*     */ import java.io.ObjectOutputStream;
/*     */ import java.net.URISyntaxException;
/*     */ import java.net.URL;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ConfigImplUtil
/*     */ {
/*     */   static boolean equalsHandlingNull(Object a, Object b) {
/*  26 */     if (a == null && b != null)
/*  27 */       return false; 
/*  28 */     if (a != null && b == null)
/*  29 */       return false; 
/*  30 */     if (a == b) {
/*  31 */       return true;
/*     */     }
/*  33 */     return a.equals(b);
/*     */   }
/*     */   
/*     */   static boolean isC0Control(int codepoint) {
/*  37 */     return (codepoint >= 0 && codepoint <= 31);
/*     */   }
/*     */   
/*     */   public static String renderJsonString(String s) {
/*  41 */     StringBuilder sb = new StringBuilder();
/*  42 */     sb.append('"');
/*  43 */     for (int i = 0; i < s.length(); i++) {
/*  44 */       char c = s.charAt(i);
/*  45 */       switch (c) {
/*     */         case '"':
/*  47 */           sb.append("\\\"");
/*     */           break;
/*     */         case '\\':
/*  50 */           sb.append("\\\\");
/*     */           break;
/*     */         case '\n':
/*  53 */           sb.append("\\n");
/*     */           break;
/*     */         case '\b':
/*  56 */           sb.append("\\b");
/*     */           break;
/*     */         case '\f':
/*  59 */           sb.append("\\f");
/*     */           break;
/*     */         case '\r':
/*  62 */           sb.append("\\r");
/*     */           break;
/*     */         case '\t':
/*  65 */           sb.append("\\t");
/*     */           break;
/*     */         default:
/*  68 */           if (isC0Control(c)) {
/*  69 */             sb.append(String.format("\\u%04x", new Object[] { Integer.valueOf(c) })); break;
/*     */           } 
/*  71 */           sb.append(c); break;
/*     */       } 
/*     */     } 
/*  74 */     sb.append('"');
/*  75 */     return sb.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static String renderStringUnquotedIfPossible(String s) {
/*  81 */     if (s.length() == 0) {
/*  82 */       return renderJsonString(s);
/*     */     }
/*     */ 
/*     */     
/*  86 */     int first = s.codePointAt(0);
/*  87 */     if (Character.isDigit(first) || first == 45) {
/*  88 */       return renderJsonString(s);
/*     */     }
/*  90 */     if (s.startsWith("include") || s.startsWith("true") || s.startsWith("false") || s
/*  91 */       .startsWith("null") || s.contains("//")) {
/*  92 */       return renderJsonString(s);
/*     */     }
/*     */     
/*  95 */     for (int i = 0; i < s.length(); i++) {
/*  96 */       char c = s.charAt(i);
/*  97 */       if (!Character.isLetter(c) && !Character.isDigit(c) && c != '-') {
/*  98 */         return renderJsonString(s);
/*     */       }
/*     */     } 
/* 101 */     return s;
/*     */   }
/*     */   
/*     */   static boolean isWhitespace(int codepoint) {
/* 105 */     switch (codepoint) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       case 10:
/*     */       case 32:
/*     */       case 160:
/*     */       case 8199:
/*     */       case 8239:
/*     */       case 65279:
/* 117 */         return true;
/*     */     } 
/* 119 */     return Character.isWhitespace(codepoint);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String unicodeTrim(String s) {
/* 129 */     int length = s.length();
/* 130 */     if (length == 0) {
/* 131 */       return s;
/*     */     }
/* 133 */     int start = 0;
/* 134 */     while (start < length) {
/* 135 */       char c = s.charAt(start);
/* 136 */       if (c == ' ' || c == '\n') {
/* 137 */         start++; continue;
/*     */       } 
/* 139 */       int cp = s.codePointAt(start);
/* 140 */       if (isWhitespace(cp)) {
/* 141 */         start += Character.charCount(cp);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 147 */     int end = length;
/* 148 */     while (end > start) {
/* 149 */       int cp, delta; char c = s.charAt(end - 1);
/* 150 */       if (c == ' ' || c == '\n') {
/* 151 */         end--;
/*     */         
/*     */         continue;
/*     */       } 
/* 155 */       if (Character.isLowSurrogate(c)) {
/* 156 */         cp = s.codePointAt(end - 2);
/* 157 */         delta = 2;
/*     */       } else {
/* 159 */         cp = s.codePointAt(end - 1);
/* 160 */         delta = 1;
/*     */       } 
/* 162 */       if (isWhitespace(cp)) {
/* 163 */         end -= delta;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 168 */     return s.substring(start, end);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ConfigException extractInitializerError(ExceptionInInitializerError e) {
/* 173 */     Throwable cause = e.getCause();
/* 174 */     if (cause != null && cause instanceof ConfigException) {
/* 175 */       return (ConfigException)cause;
/*     */     }
/* 177 */     throw e;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static File urlToFile(URL url) {
/*     */     try {
/* 185 */       return new File(url.toURI());
/* 186 */     } catch (URISyntaxException e) {
/*     */ 
/*     */       
/* 189 */       return new File(url.getPath());
/* 190 */     } catch (IllegalArgumentException e) {
/*     */ 
/*     */       
/* 193 */       return new File(url.getPath());
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String joinPath(String... elements) {
/* 198 */     return (new Path(elements)).render();
/*     */   }
/*     */   
/*     */   public static String joinPath(List<String> elements) {
/* 202 */     return joinPath(elements.<String>toArray(new String[0]));
/*     */   }
/*     */   
/*     */   public static List<String> splitPath(String path) {
/* 206 */     Path p = Path.newPath(path);
/* 207 */     List<String> elements = new ArrayList<>();
/* 208 */     while (p != null) {
/* 209 */       elements.add(p.first());
/* 210 */       p = p.remainder();
/*     */     } 
/* 212 */     return elements;
/*     */   }
/*     */   
/*     */   public static ConfigOrigin readOrigin(ObjectInputStream in) throws IOException {
/* 216 */     return SerializedConfigValue.readOrigin(in, null);
/*     */   }
/*     */   
/*     */   public static void writeOrigin(ObjectOutputStream out, ConfigOrigin origin) throws IOException {
/* 220 */     SerializedConfigValue.writeOrigin(new DataOutputStream(out), (SimpleConfigOrigin)origin, null);
/*     */   }
/*     */ 
/*     */   
/*     */   static String toCamelCase(String originalName) {
/* 225 */     String[] words = originalName.split("-+");
/* 226 */     StringBuilder nameBuilder = new StringBuilder(originalName.length());
/* 227 */     for (String word : words) {
/* 228 */       if (nameBuilder.length() == 0) {
/* 229 */         nameBuilder.append(word);
/*     */       } else {
/* 231 */         nameBuilder.append(word.substring(0, 1).toUpperCase());
/* 232 */         nameBuilder.append(word.substring(1));
/*     */       } 
/*     */     } 
/* 235 */     return nameBuilder.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static char underscoreMappings(int num) {
/* 247 */     switch (num) { case 1:
/* 248 */         return '.';
/* 249 */       case 2: return '-';
/* 250 */       case 3: return '_'; }
/* 251 */      return Character.MIN_VALUE;
/*     */   }
/*     */ 
/*     */   
/*     */   static String envVariableAsProperty(String variable, String prefix) throws ConfigException {
/* 256 */     StringBuilder builder = new StringBuilder();
/*     */     
/* 258 */     String strippedPrefix = variable.substring(prefix.length(), variable.length());
/*     */     
/* 260 */     int underscores = 0;
/* 261 */     for (char c : strippedPrefix.toCharArray()) {
/* 262 */       if (c == '_') {
/* 263 */         underscores++;
/*     */       } else {
/* 265 */         if (underscores > 0 && underscores < 4) {
/* 266 */           builder.append(underscoreMappings(underscores));
/* 267 */         } else if (underscores > 3) {
/* 268 */           throw new ConfigException.BadPath(variable, "Environment variable contains an un-mapped number of underscores.");
/*     */         } 
/* 270 */         underscores = 0;
/* 271 */         builder.append(c);
/*     */       } 
/*     */     } 
/*     */     
/* 275 */     if (underscores > 0 && underscores < 4) {
/* 276 */       builder.append(underscoreMappings(underscores));
/* 277 */     } else if (underscores > 3) {
/* 278 */       throw new ConfigException.BadPath(variable, "Environment variable contains an un-mapped number of underscores.");
/*     */     } 
/*     */     
/* 281 */     return builder.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ConfigSyntax syntaxFromExtension(String filename) {
/* 291 */     if (filename == null)
/* 292 */       return null; 
/* 293 */     if (filename.endsWith(".json"))
/* 294 */       return ConfigSyntax.JSON; 
/* 295 */     if (filename.endsWith(".conf"))
/* 296 */       return ConfigSyntax.CONF; 
/* 297 */     if (filename.endsWith(".properties")) {
/* 298 */       return ConfigSyntax.PROPERTIES;
/*     */     }
/* 300 */     return null;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigImplUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */