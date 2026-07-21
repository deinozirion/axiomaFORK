/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigSyntax;
/*     */ import com.typesafe.config.ConfigValueType;
/*     */ import java.io.StringReader;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ 
/*     */ final class PathParser
/*     */ {
/*     */   static class Element {
/*     */     StringBuilder sb;
/*     */     boolean canBeEmpty;
/*     */     
/*     */     Element(String initial, boolean canBeEmpty) {
/*  21 */       this.canBeEmpty = canBeEmpty;
/*  22 */       this.sb = new StringBuilder(initial);
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/*  27 */       return "Element(" + this.sb.toString() + "," + this.canBeEmpty + ")";
/*     */     }
/*     */   }
/*     */   
/*  31 */   static ConfigOrigin apiOrigin = SimpleConfigOrigin.newSimple("path parameter");
/*     */   
/*     */   static ConfigNodePath parsePathNode(String path) {
/*  34 */     return parsePathNode(path, ConfigSyntax.CONF);
/*     */   }
/*     */   
/*     */   static ConfigNodePath parsePathNode(String path, ConfigSyntax flavor) {
/*  38 */     StringReader reader = new StringReader(path);
/*     */     
/*     */     try {
/*  41 */       Iterator<Token> tokens = Tokenizer.tokenize(apiOrigin, reader, flavor);
/*     */       
/*  43 */       tokens.next();
/*  44 */       return parsePathNodeExpression(tokens, apiOrigin, path, flavor);
/*     */     } finally {
/*  46 */       reader.close();
/*     */     } 
/*     */   }
/*     */   
/*     */   static Path parsePath(String path) {
/*  51 */     Path speculated = speculativeFastParsePath(path);
/*  52 */     if (speculated != null) {
/*  53 */       return speculated;
/*     */     }
/*  55 */     StringReader reader = new StringReader(path);
/*     */     
/*     */     try {
/*  58 */       Iterator<Token> tokens = Tokenizer.tokenize(apiOrigin, reader, ConfigSyntax.CONF);
/*     */       
/*  60 */       tokens.next();
/*  61 */       return parsePathExpression(tokens, apiOrigin, path);
/*     */     } finally {
/*  63 */       reader.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected static Path parsePathExpression(Iterator<Token> expression, ConfigOrigin origin) {
/*  69 */     return parsePathExpression(expression, origin, null, null, ConfigSyntax.CONF);
/*     */   }
/*     */ 
/*     */   
/*     */   protected static Path parsePathExpression(Iterator<Token> expression, ConfigOrigin origin, String originalText) {
/*  74 */     return parsePathExpression(expression, origin, originalText, null, ConfigSyntax.CONF);
/*     */   }
/*     */ 
/*     */   
/*     */   protected static ConfigNodePath parsePathNodeExpression(Iterator<Token> expression, ConfigOrigin origin) {
/*  79 */     return parsePathNodeExpression(expression, origin, null, ConfigSyntax.CONF);
/*     */   }
/*     */ 
/*     */   
/*     */   protected static ConfigNodePath parsePathNodeExpression(Iterator<Token> expression, ConfigOrigin origin, String originalText, ConfigSyntax flavor) {
/*  84 */     ArrayList<Token> pathTokens = new ArrayList<>();
/*  85 */     Path path = parsePathExpression(expression, origin, originalText, pathTokens, flavor);
/*  86 */     return new ConfigNodePath(path, pathTokens);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static Path parsePathExpression(Iterator<Token> expression, ConfigOrigin origin, String originalText, ArrayList<Token> pathTokens, ConfigSyntax flavor) {
/*  95 */     List<Element> buf = new ArrayList<>();
/*  96 */     buf.add(new Element("", false));
/*     */     
/*  98 */     if (!expression.hasNext()) {
/*  99 */       throw new ConfigException.BadPath(origin, originalText, "Expecting a field name or path here, but got nothing");
/*     */     }
/*     */ 
/*     */     
/* 103 */     while (expression.hasNext()) {
/* 104 */       String text; Token t = expression.next();
/*     */       
/* 106 */       if (pathTokens != null) {
/* 107 */         pathTokens.add(t);
/*     */       }
/*     */       
/* 110 */       if (Tokens.isIgnoredWhitespace(t)) {
/*     */         continue;
/*     */       }
/* 113 */       if (Tokens.isValueWithType(t, ConfigValueType.STRING)) {
/* 114 */         AbstractConfigValue v = Tokens.getValue(t);
/*     */ 
/*     */         
/* 117 */         String s = v.transformToString();
/*     */         
/* 119 */         addPathText(buf, true, s); continue;
/* 120 */       }  if (t == Tokens.END) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 129 */       if (Tokens.isValue(t)) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 137 */         AbstractConfigValue v = Tokens.getValue(t);
/*     */ 
/*     */ 
/*     */         
/* 141 */         if (pathTokens != null) {
/* 142 */           pathTokens.remove(pathTokens.size() - 1);
/* 143 */           pathTokens.addAll(splitTokenOnPeriod(t, flavor));
/*     */         } 
/* 145 */         text = v.transformToString();
/* 146 */       } else if (Tokens.isUnquotedText(t)) {
/*     */ 
/*     */         
/* 149 */         if (pathTokens != null) {
/* 150 */           pathTokens.remove(pathTokens.size() - 1);
/* 151 */           pathTokens.addAll(splitTokenOnPeriod(t, flavor));
/*     */         } 
/* 153 */         text = Tokens.getUnquotedText(t);
/*     */       } else {
/* 155 */         throw new ConfigException.BadPath(origin, originalText, "Token not allowed in path expression: " + t + " (you can double-quote this token if you really want it here)");
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 163 */       addPathText(buf, false, text);
/*     */     } 
/*     */ 
/*     */     
/* 167 */     PathBuilder pb = new PathBuilder();
/* 168 */     for (Element e : buf) {
/* 169 */       if (e.sb.length() == 0 && !e.canBeEmpty) {
/* 170 */         throw new ConfigException.BadPath(origin, originalText, "path has a leading, trailing, or two adjacent period '.' (use quoted \"\" empty string if you want an empty element)");
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 175 */       pb.appendKey(e.sb.toString());
/*     */     } 
/*     */ 
/*     */     
/* 179 */     return pb.result();
/*     */   }
/*     */   
/*     */   private static Collection<Token> splitTokenOnPeriod(Token t, ConfigSyntax flavor) {
/* 183 */     String tokenText = t.tokenText();
/* 184 */     if (tokenText.equals(".")) {
/* 185 */       return Collections.singletonList(t);
/*     */     }
/* 187 */     String[] splitToken = tokenText.split("\\.");
/* 188 */     ArrayList<Token> splitTokens = new ArrayList<>();
/* 189 */     for (String s : splitToken) {
/* 190 */       if (flavor == ConfigSyntax.CONF) {
/* 191 */         splitTokens.add(Tokens.newUnquotedText(t.origin(), s));
/*     */       } else {
/* 193 */         splitTokens.add(Tokens.newString(t.origin(), s, "\"" + s + "\""));
/* 194 */       }  splitTokens.add(Tokens.newUnquotedText(t.origin(), "."));
/*     */     } 
/* 196 */     if (tokenText.charAt(tokenText.length() - 1) != '.')
/* 197 */       splitTokens.remove(splitTokens.size() - 1); 
/* 198 */     return splitTokens;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void addPathText(List<Element> buf, boolean wasQuoted, String newText) {
/* 203 */     int i = wasQuoted ? -1 : newText.indexOf('.');
/* 204 */     Element current = buf.get(buf.size() - 1);
/* 205 */     if (i < 0) {
/*     */       
/* 207 */       current.sb.append(newText);
/*     */ 
/*     */       
/* 210 */       if (wasQuoted && current.sb.length() == 0) {
/* 211 */         current.canBeEmpty = true;
/*     */       }
/*     */     } else {
/* 214 */       current.sb.append(newText.substring(0, i));
/*     */       
/* 216 */       buf.add(new Element("", false));
/*     */       
/* 218 */       addPathText(buf, false, newText.substring(i + 1));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean looksUnsafeForFastParser(String s) {
/* 225 */     boolean lastWasDot = true;
/* 226 */     int len = s.length();
/* 227 */     if (s.isEmpty())
/* 228 */       return true; 
/* 229 */     if (s.charAt(0) == '.')
/* 230 */       return true; 
/* 231 */     if (s.charAt(len - 1) == '.') {
/* 232 */       return true;
/*     */     }
/* 234 */     for (int i = 0; i < len; i++) {
/* 235 */       char c = s.charAt(i);
/* 236 */       if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '_') {
/* 237 */         lastWasDot = false;
/*     */       }
/* 239 */       else if (c == '.') {
/* 240 */         if (lastWasDot)
/* 241 */           return true; 
/* 242 */         lastWasDot = true;
/* 243 */       } else if (c == '-') {
/* 244 */         if (lastWasDot) {
/* 245 */           return true;
/*     */         }
/*     */       } else {
/* 248 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 252 */     if (lastWasDot) {
/* 253 */       return true;
/*     */     }
/* 255 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private static Path fastPathBuild(Path tail, String s, int end) {
/* 260 */     int splitAt = s.lastIndexOf('.', end - 1);
/* 261 */     ArrayList<Token> tokens = new ArrayList<>();
/* 262 */     tokens.add(Tokens.newUnquotedText(null, s));
/*     */     
/* 264 */     Path withOneMoreElement = new Path(s.substring(splitAt + 1, end), tail);
/* 265 */     if (splitAt < 0) {
/* 266 */       return withOneMoreElement;
/*     */     }
/* 268 */     return fastPathBuild(withOneMoreElement, s, splitAt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Path speculativeFastParsePath(String path) {
/* 275 */     String s = ConfigImplUtil.unicodeTrim(path);
/* 276 */     if (looksUnsafeForFastParser(s)) {
/* 277 */       return null;
/*     */     }
/* 279 */     return fastPathBuild(null, s, s.length());
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\PathParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */