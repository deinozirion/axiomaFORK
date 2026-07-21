/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigValueType;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class Tokens
/*     */ {
/*     */   private static class Value
/*     */     extends Token
/*     */   {
/*     */     private final AbstractConfigValue value;
/*     */     
/*     */     Value(AbstractConfigValue value) {
/*  19 */       this(value, null);
/*     */     }
/*     */     
/*     */     Value(AbstractConfigValue value, String origText) {
/*  23 */       super(TokenType.VALUE, value.origin(), origText);
/*  24 */       this.value = value;
/*     */     }
/*     */     
/*     */     AbstractConfigValue value() {
/*  28 */       return this.value;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/*  33 */       if (value().resolveStatus() == ResolveStatus.RESOLVED) {
/*  34 */         return "'" + value().unwrapped() + "' (" + this.value.valueType().name() + ")";
/*     */       }
/*  36 */       return "'<unresolved value>' (" + this.value.valueType().name() + ")";
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean canEqual(Object other) {
/*  41 */       return other instanceof Value;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object other) {
/*  46 */       return (super.equals(other) && ((Value)other).value.equals(this.value));
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/*  51 */       return 41 * (41 + super.hashCode()) + this.value.hashCode();
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Line extends Token {
/*     */     Line(ConfigOrigin origin) {
/*  57 */       super(TokenType.NEWLINE, origin);
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/*  62 */       return "'\\n'@" + lineNumber();
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean canEqual(Object other) {
/*  67 */       return other instanceof Line;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object other) {
/*  72 */       return (super.equals(other) && ((Line)other).lineNumber() == lineNumber());
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/*  77 */       return 41 * (41 + super.hashCode()) + lineNumber();
/*     */     }
/*     */ 
/*     */     
/*     */     public String tokenText() {
/*  82 */       return "\n";
/*     */     }
/*     */   }
/*     */   
/*     */   private static class UnquotedText
/*     */     extends Token {
/*     */     private final String value;
/*     */     
/*     */     UnquotedText(ConfigOrigin origin, String s) {
/*  91 */       super(TokenType.UNQUOTED_TEXT, origin);
/*  92 */       this.value = s;
/*     */     }
/*     */     
/*     */     String value() {
/*  96 */       return this.value;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 101 */       return "'" + this.value + "'";
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean canEqual(Object other) {
/* 106 */       return other instanceof UnquotedText;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object other) {
/* 111 */       return (super.equals(other) && ((UnquotedText)other).value
/* 112 */         .equals(this.value));
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 117 */       return 41 * (41 + super.hashCode()) + this.value.hashCode();
/*     */     }
/*     */ 
/*     */     
/*     */     public String tokenText() {
/* 122 */       return this.value;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class IgnoredWhitespace extends Token {
/*     */     private final String value;
/*     */     
/*     */     IgnoredWhitespace(ConfigOrigin origin, String s) {
/* 130 */       super(TokenType.IGNORED_WHITESPACE, origin);
/* 131 */       this.value = s;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 135 */       return "'" + this.value + "' (WHITESPACE)";
/*     */     }
/*     */     
/*     */     protected boolean canEqual(Object other) {
/* 139 */       return other instanceof IgnoredWhitespace;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object other) {
/* 144 */       return (super.equals(other) && ((IgnoredWhitespace)other).value
/* 145 */         .equals(this.value));
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 150 */       return 41 * (41 + super.hashCode()) + this.value.hashCode();
/*     */     }
/*     */ 
/*     */     
/*     */     public String tokenText() {
/* 155 */       return this.value;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Problem
/*     */     extends Token {
/*     */     private final String what;
/*     */     private final String message;
/*     */     private final boolean suggestQuotes;
/*     */     private final Throwable cause;
/*     */     
/*     */     Problem(ConfigOrigin origin, String what, String message, boolean suggestQuotes, Throwable cause) {
/* 167 */       super(TokenType.PROBLEM, origin);
/* 168 */       this.what = what;
/* 169 */       this.message = message;
/* 170 */       this.suggestQuotes = suggestQuotes;
/* 171 */       this.cause = cause;
/*     */     }
/*     */     
/*     */     String what() {
/* 175 */       return this.what;
/*     */     }
/*     */     
/*     */     String message() {
/* 179 */       return this.message;
/*     */     }
/*     */     
/*     */     boolean suggestQuotes() {
/* 183 */       return this.suggestQuotes;
/*     */     }
/*     */     
/*     */     Throwable cause() {
/* 187 */       return this.cause;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 192 */       StringBuilder sb = new StringBuilder();
/* 193 */       sb.append('\'');
/* 194 */       sb.append(this.what);
/* 195 */       sb.append('\'');
/* 196 */       sb.append(" (");
/* 197 */       sb.append(this.message);
/* 198 */       sb.append(")");
/* 199 */       return sb.toString();
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean canEqual(Object other) {
/* 204 */       return other instanceof Problem;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object other) {
/* 209 */       return (super.equals(other) && ((Problem)other).what.equals(this.what) && ((Problem)other).message
/* 210 */         .equals(this.message) && ((Problem)other).suggestQuotes == this.suggestQuotes && 
/*     */         
/* 212 */         ConfigImplUtil.equalsHandlingNull(((Problem)other).cause, this.cause));
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 217 */       int h = 41 * (41 + super.hashCode());
/* 218 */       h = 41 * (h + this.what.hashCode());
/* 219 */       h = 41 * (h + this.message.hashCode());
/* 220 */       h = 41 * (h + Boolean.valueOf(this.suggestQuotes).hashCode());
/* 221 */       if (this.cause != null)
/* 222 */         h = 41 * (h + this.cause.hashCode()); 
/* 223 */       return h;
/*     */     }
/*     */   }
/*     */   
/*     */   private static abstract class Comment extends Token {
/*     */     private final String text;
/*     */     
/*     */     Comment(ConfigOrigin origin, String text) {
/* 231 */       super(TokenType.COMMENT, origin);
/* 232 */       this.text = text;
/*     */     }
/*     */     
/*     */     static final class DoubleSlashComment extends Comment {
/*     */       DoubleSlashComment(ConfigOrigin origin, String text) {
/* 237 */         super(origin, text);
/*     */       }
/*     */ 
/*     */       
/*     */       public String tokenText() {
/* 242 */         return "//" + this.text;
/*     */       }
/*     */     }
/*     */     
/*     */     static final class HashComment extends Comment {
/*     */       HashComment(ConfigOrigin origin, String text) {
/* 248 */         super(origin, text);
/*     */       }
/*     */ 
/*     */       
/*     */       public String tokenText() {
/* 253 */         return "#" + this.text;
/*     */       }
/*     */     }
/*     */     
/*     */     String text() {
/* 258 */       return this.text;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 263 */       StringBuilder sb = new StringBuilder();
/* 264 */       sb.append("'#");
/* 265 */       sb.append(this.text);
/* 266 */       sb.append("' (COMMENT)");
/* 267 */       return sb.toString();
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean canEqual(Object other) {
/* 272 */       return other instanceof Comment;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object other) {
/* 277 */       return (super.equals(other) && ((Comment)other).text.equals(this.text));
/*     */     }
/*     */     
/*     */     public int hashCode()
/*     */     {
/* 282 */       int h = 41 * (41 + super.hashCode());
/* 283 */       h = 41 * (h + this.text.hashCode());
/* 284 */       return h; }
/*     */   } static final class DoubleSlashComment extends Comment { DoubleSlashComment(ConfigOrigin origin, String text) { super(origin, text); } public String tokenText() {
/*     */       return "//" + this.text;
/*     */     } } static final class HashComment extends Comment {
/*     */     HashComment(ConfigOrigin origin, String text) {
/*     */       super(origin, text);
/*     */     } public String tokenText() {
/*     */       return "#" + this.text;
/*     */     }
/*     */   } private static class Substitution extends Token { private final boolean optional; Substitution(ConfigOrigin origin, boolean optional, List<Token> expression) {
/* 294 */       super(TokenType.SUBSTITUTION, origin);
/* 295 */       this.optional = optional;
/* 296 */       this.value = expression;
/*     */     }
/*     */     private final List<Token> value;
/*     */     boolean optional() {
/* 300 */       return this.optional;
/*     */     }
/*     */     
/*     */     List<Token> value() {
/* 304 */       return this.value;
/*     */     }
/*     */ 
/*     */     
/*     */     public String tokenText() {
/* 309 */       return "${" + (this.optional ? "?" : "") + Tokenizer.render(this.value.iterator()) + "}";
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 314 */       StringBuilder sb = new StringBuilder();
/* 315 */       for (Token t : this.value) {
/* 316 */         sb.append(t.toString());
/*     */       }
/* 318 */       return "'${" + sb.toString() + "}'";
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean canEqual(Object other) {
/* 323 */       return other instanceof Substitution;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object other) {
/* 328 */       return (super.equals(other) && ((Substitution)other).value
/* 329 */         .equals(this.value));
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 334 */       return 41 * (41 + super.hashCode()) + this.value.hashCode();
/*     */     } }
/*     */ 
/*     */   
/*     */   static boolean isValue(Token token) {
/* 339 */     return token instanceof Value;
/*     */   }
/*     */   
/*     */   static AbstractConfigValue getValue(Token token) {
/* 343 */     if (token instanceof Value) {
/* 344 */       return ((Value)token).value();
/*     */     }
/* 346 */     throw new ConfigException.BugOrBroken("tried to get value of non-value token " + token);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static boolean isValueWithType(Token t, ConfigValueType valueType) {
/* 352 */     return (isValue(t) && getValue(t).valueType() == valueType);
/*     */   }
/*     */   
/*     */   static boolean isNewline(Token token) {
/* 356 */     return token instanceof Line;
/*     */   }
/*     */   
/*     */   static boolean isProblem(Token token) {
/* 360 */     return token instanceof Problem;
/*     */   }
/*     */   
/*     */   static String getProblemWhat(Token token) {
/* 364 */     if (token instanceof Problem) {
/* 365 */       return ((Problem)token).what();
/*     */     }
/* 367 */     throw new ConfigException.BugOrBroken("tried to get problem what from " + token);
/*     */   }
/*     */ 
/*     */   
/*     */   static String getProblemMessage(Token token) {
/* 372 */     if (token instanceof Problem) {
/* 373 */       return ((Problem)token).message();
/*     */     }
/* 375 */     throw new ConfigException.BugOrBroken("tried to get problem message from " + token);
/*     */   }
/*     */ 
/*     */   
/*     */   static boolean getProblemSuggestQuotes(Token token) {
/* 380 */     if (token instanceof Problem) {
/* 381 */       return ((Problem)token).suggestQuotes();
/*     */     }
/* 383 */     throw new ConfigException.BugOrBroken("tried to get problem suggestQuotes from " + token);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static Throwable getProblemCause(Token token) {
/* 389 */     if (token instanceof Problem) {
/* 390 */       return ((Problem)token).cause();
/*     */     }
/* 392 */     throw new ConfigException.BugOrBroken("tried to get problem cause from " + token);
/*     */   }
/*     */ 
/*     */   
/*     */   static boolean isComment(Token token) {
/* 397 */     return token instanceof Comment;
/*     */   }
/*     */   
/*     */   static String getCommentText(Token token) {
/* 401 */     if (token instanceof Comment) {
/* 402 */       return ((Comment)token).text();
/*     */     }
/* 404 */     throw new ConfigException.BugOrBroken("tried to get comment text from " + token);
/*     */   }
/*     */ 
/*     */   
/*     */   static boolean isUnquotedText(Token token) {
/* 409 */     return token instanceof UnquotedText;
/*     */   }
/*     */   
/*     */   static String getUnquotedText(Token token) {
/* 413 */     if (token instanceof UnquotedText) {
/* 414 */       return ((UnquotedText)token).value();
/*     */     }
/* 416 */     throw new ConfigException.BugOrBroken("tried to get unquoted text from " + token);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static boolean isIgnoredWhitespace(Token token) {
/* 422 */     return token instanceof IgnoredWhitespace;
/*     */   }
/*     */   
/*     */   static boolean isSubstitution(Token token) {
/* 426 */     return token instanceof Substitution;
/*     */   }
/*     */   
/*     */   static List<Token> getSubstitutionPathExpression(Token token) {
/* 430 */     if (token instanceof Substitution) {
/* 431 */       return ((Substitution)token).value();
/*     */     }
/* 433 */     throw new ConfigException.BugOrBroken("tried to get substitution from " + token);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static boolean getSubstitutionOptional(Token token) {
/* 439 */     if (token instanceof Substitution) {
/* 440 */       return ((Substitution)token).optional();
/*     */     }
/* 442 */     throw new ConfigException.BugOrBroken("tried to get substitution optionality from " + token);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 447 */   static final Token START = Token.newWithoutOrigin(TokenType.START, "start of file", "");
/* 448 */   static final Token END = Token.newWithoutOrigin(TokenType.END, "end of file", "");
/* 449 */   static final Token COMMA = Token.newWithoutOrigin(TokenType.COMMA, "','", ",");
/* 450 */   static final Token EQUALS = Token.newWithoutOrigin(TokenType.EQUALS, "'='", "=");
/* 451 */   static final Token COLON = Token.newWithoutOrigin(TokenType.COLON, "':'", ":");
/* 452 */   static final Token OPEN_CURLY = Token.newWithoutOrigin(TokenType.OPEN_CURLY, "'{'", "{");
/* 453 */   static final Token CLOSE_CURLY = Token.newWithoutOrigin(TokenType.CLOSE_CURLY, "'}'", "}");
/* 454 */   static final Token OPEN_SQUARE = Token.newWithoutOrigin(TokenType.OPEN_SQUARE, "'['", "[");
/* 455 */   static final Token CLOSE_SQUARE = Token.newWithoutOrigin(TokenType.CLOSE_SQUARE, "']'", "]");
/* 456 */   static final Token PLUS_EQUALS = Token.newWithoutOrigin(TokenType.PLUS_EQUALS, "'+='", "+=");
/*     */   
/*     */   static Token newLine(ConfigOrigin origin) {
/* 459 */     return new Line(origin);
/*     */   }
/*     */ 
/*     */   
/*     */   static Token newProblem(ConfigOrigin origin, String what, String message, boolean suggestQuotes, Throwable cause) {
/* 464 */     return new Problem(origin, what, message, suggestQuotes, cause);
/*     */   }
/*     */   
/*     */   static Token newCommentDoubleSlash(ConfigOrigin origin, String text) {
/* 468 */     return new Comment.DoubleSlashComment(origin, text);
/*     */   }
/*     */   
/*     */   static Token newCommentHash(ConfigOrigin origin, String text) {
/* 472 */     return new Comment.HashComment(origin, text);
/*     */   }
/*     */   
/*     */   static Token newUnquotedText(ConfigOrigin origin, String s) {
/* 476 */     return new UnquotedText(origin, s);
/*     */   }
/*     */   
/*     */   static Token newIgnoredWhitespace(ConfigOrigin origin, String s) {
/* 480 */     return new IgnoredWhitespace(origin, s);
/*     */   }
/*     */   
/*     */   static Token newSubstitution(ConfigOrigin origin, boolean optional, List<Token> expression) {
/* 484 */     return new Substitution(origin, optional, expression);
/*     */   }
/*     */   
/*     */   static Token newValue(AbstractConfigValue value) {
/* 488 */     return new Value(value);
/*     */   }
/*     */   static Token newValue(AbstractConfigValue value, String origText) {
/* 491 */     return new Value(value, origText);
/*     */   }
/*     */   
/*     */   static Token newString(ConfigOrigin origin, String value, String origText) {
/* 495 */     return newValue(new ConfigString.Quoted(origin, value), origText);
/*     */   }
/*     */   
/*     */   static Token newInt(ConfigOrigin origin, int value, String origText) {
/* 499 */     return newValue(ConfigNumber.newNumber(origin, value, origText), origText);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static Token newDouble(ConfigOrigin origin, double value, String origText) {
/* 505 */     return newValue(ConfigNumber.newNumber(origin, value, origText), origText);
/*     */   }
/*     */ 
/*     */   
/*     */   static Token newLong(ConfigOrigin origin, long value, String origText) {
/* 510 */     return newValue(ConfigNumber.newNumber(origin, value, origText), origText);
/*     */   }
/*     */ 
/*     */   
/*     */   static Token newNull(ConfigOrigin origin) {
/* 515 */     return newValue(new ConfigNull(origin), "null");
/*     */   }
/*     */   
/*     */   static Token newBoolean(ConfigOrigin origin, boolean value) {
/* 519 */     return newValue(new ConfigBoolean(origin, value), "" + value);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\Tokens.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */