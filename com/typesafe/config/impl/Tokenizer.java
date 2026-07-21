/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigSyntax;
/*     */ import java.io.IOException;
/*     */ import java.io.Reader;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Queue;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class Tokenizer
/*     */ {
/*     */   private static class ProblemException
/*     */     extends Exception
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */     private final Token problem;
/*     */     
/*     */     ProblemException(Token problem) {
/*  26 */       this.problem = problem;
/*     */     }
/*     */     
/*     */     Token problem() {
/*  30 */       return this.problem;
/*     */     }
/*     */   }
/*     */   
/*     */   private static String asString(int codepoint) {
/*  35 */     if (codepoint == 10)
/*  36 */       return "newline"; 
/*  37 */     if (codepoint == 9)
/*  38 */       return "tab"; 
/*  39 */     if (codepoint == -1)
/*  40 */       return "end of file"; 
/*  41 */     if (ConfigImplUtil.isC0Control(codepoint)) {
/*  42 */       return String.format("control character 0x%x", new Object[] { Integer.valueOf(codepoint) });
/*     */     }
/*  44 */     return String.format("%c", new Object[] { Integer.valueOf(codepoint) });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Iterator<Token> tokenize(ConfigOrigin origin, Reader input, ConfigSyntax flavor) {
/*  52 */     return new TokenIterator(origin, input, (flavor != ConfigSyntax.JSON));
/*     */   }
/*     */   
/*     */   static String render(Iterator<Token> tokens) {
/*  56 */     StringBuilder renderedText = new StringBuilder();
/*  57 */     while (tokens.hasNext()) {
/*  58 */       renderedText.append(((Token)tokens.next()).tokenText());
/*     */     }
/*  60 */     return renderedText.toString();
/*     */   }
/*     */   private static class TokenIterator implements Iterator<Token> { private final SimpleConfigOrigin origin; private final Reader input; private final LinkedList<Integer> buffer;
/*     */     private int lineNumber;
/*     */     private ConfigOrigin lineOrigin;
/*     */     private final Queue<Token> tokens;
/*     */     private final WhitespaceSaver whitespaceSaver;
/*     */     private final boolean allowComments;
/*     */     static final String firstNumberChars = "0123456789-";
/*     */     static final String numberChars = "0123456789eE+-.";
/*     */     static final String notInUnquotedText = "$\"{}[]:=,+#`^?!@*&\\";
/*     */     
/*  72 */     private static class WhitespaceSaver { private StringBuilder whitespace = new StringBuilder();
/*     */       
/*     */       private boolean lastTokenWasSimpleValue = false;
/*     */       
/*     */       void add(int c) {
/*  77 */         this.whitespace.appendCodePoint(c);
/*     */       }
/*     */       
/*     */       Token check(Token t, ConfigOrigin baseOrigin, int lineNumber) {
/*  81 */         if (Tokenizer.TokenIterator.isSimpleValue(t)) {
/*  82 */           return nextIsASimpleValue(baseOrigin, lineNumber);
/*     */         }
/*  84 */         return nextIsNotASimpleValue(baseOrigin, lineNumber);
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       private Token nextIsNotASimpleValue(ConfigOrigin baseOrigin, int lineNumber) {
/*  92 */         this.lastTokenWasSimpleValue = false;
/*  93 */         return createWhitespaceTokenFromSaver(baseOrigin, lineNumber);
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       private Token nextIsASimpleValue(ConfigOrigin baseOrigin, int lineNumber) {
/* 101 */         Token t = createWhitespaceTokenFromSaver(baseOrigin, lineNumber);
/* 102 */         if (!this.lastTokenWasSimpleValue) {
/* 103 */           this.lastTokenWasSimpleValue = true;
/*     */         }
/* 105 */         return t;
/*     */       }
/*     */ 
/*     */       
/*     */       private Token createWhitespaceTokenFromSaver(ConfigOrigin baseOrigin, int lineNumber) {
/* 110 */         if (this.whitespace.length() > 0) {
/*     */           Token t;
/* 112 */           if (this.lastTokenWasSimpleValue) {
/* 113 */             t = Tokens.newUnquotedText(Tokenizer.TokenIterator
/* 114 */                 .lineOrigin(baseOrigin, lineNumber), this.whitespace
/* 115 */                 .toString());
/*     */           } else {
/* 117 */             t = Tokens.newIgnoredWhitespace(Tokenizer.TokenIterator.lineOrigin(baseOrigin, lineNumber), this.whitespace
/* 118 */                 .toString());
/*     */           } 
/* 120 */           this.whitespace.setLength(0);
/* 121 */           return t;
/*     */         } 
/* 123 */         return null;
/*     */       } }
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
/*     */     TokenIterator(ConfigOrigin origin, Reader input, boolean allowComments) {
/* 137 */       this.origin = (SimpleConfigOrigin)origin;
/* 138 */       this.input = input;
/* 139 */       this.allowComments = allowComments;
/* 140 */       this.buffer = new LinkedList<>();
/* 141 */       this.lineNumber = 1;
/* 142 */       this.lineOrigin = this.origin.withLineNumber(this.lineNumber);
/* 143 */       this.tokens = new LinkedList<>();
/* 144 */       this.tokens.add(Tokens.START);
/* 145 */       this.whitespaceSaver = new WhitespaceSaver();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private int nextCharRaw() {
/* 154 */       if (this.buffer.isEmpty()) {
/*     */         try {
/* 156 */           return this.input.read();
/* 157 */         } catch (IOException e) {
/* 158 */           throw new ConfigException.IO(this.origin, "read error: " + e
/* 159 */               .getMessage(), e);
/*     */         } 
/*     */       }
/* 162 */       int c = ((Integer)this.buffer.pop()).intValue();
/* 163 */       return c;
/*     */     }
/*     */ 
/*     */     
/*     */     private void putBack(int c) {
/* 168 */       if (this.buffer.size() > 2) {
/* 169 */         throw new ConfigException.BugOrBroken("bug: putBack() three times, undesirable look-ahead");
/*     */       }
/*     */       
/* 172 */       this.buffer.push(Integer.valueOf(c));
/*     */     }
/*     */     
/*     */     static boolean isWhitespace(int c) {
/* 176 */       return ConfigImplUtil.isWhitespace(c);
/*     */     }
/*     */     
/*     */     static boolean isWhitespaceNotNewline(int c) {
/* 180 */       return (c != 10 && ConfigImplUtil.isWhitespace(c));
/*     */     }
/*     */     
/*     */     private boolean startOfComment(int c) {
/* 184 */       if (c == -1) {
/* 185 */         return false;
/*     */       }
/* 187 */       if (this.allowComments) {
/* 188 */         if (c == 35)
/* 189 */           return true; 
/* 190 */         if (c == 47) {
/* 191 */           int maybeSecondSlash = nextCharRaw();
/*     */           
/* 193 */           putBack(maybeSecondSlash);
/* 194 */           if (maybeSecondSlash == 47) {
/* 195 */             return true;
/*     */           }
/* 197 */           return false;
/*     */         } 
/*     */         
/* 200 */         return false;
/*     */       } 
/*     */       
/* 203 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private int nextCharAfterWhitespace(WhitespaceSaver saver) {
/*     */       int c;
/*     */       while (true) {
/* 211 */         c = nextCharRaw();
/*     */         
/* 213 */         if (c == -1) {
/* 214 */           return -1;
/*     */         }
/* 216 */         if (isWhitespaceNotNewline(c)) {
/* 217 */           saver.add(c); continue;
/*     */         }  break;
/*     */       } 
/* 220 */       return c;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private Tokenizer.ProblemException problem(String message) {
/* 227 */       return problem("", message, (Throwable)null);
/*     */     }
/*     */     
/*     */     private Tokenizer.ProblemException problem(String what, String message) {
/* 231 */       return problem(what, message, (Throwable)null);
/*     */     }
/*     */     
/*     */     private Tokenizer.ProblemException problem(String what, String message, boolean suggestQuotes) {
/* 235 */       return problem(what, message, suggestQuotes, (Throwable)null);
/*     */     }
/*     */     
/*     */     private Tokenizer.ProblemException problem(String what, String message, Throwable cause) {
/* 239 */       return problem(this.lineOrigin, what, message, cause);
/*     */     }
/*     */ 
/*     */     
/*     */     private Tokenizer.ProblemException problem(String what, String message, boolean suggestQuotes, Throwable cause) {
/* 244 */       return problem(this.lineOrigin, what, message, suggestQuotes, cause);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static Tokenizer.ProblemException problem(ConfigOrigin origin, String what, String message, Throwable cause) {
/* 250 */       return problem(origin, what, message, false, cause);
/*     */     }
/*     */ 
/*     */     
/*     */     private static Tokenizer.ProblemException problem(ConfigOrigin origin, String what, String message, boolean suggestQuotes, Throwable cause) {
/* 255 */       if (what == null || message == null) {
/* 256 */         throw new ConfigException.BugOrBroken("internal error, creating bad ProblemException");
/*     */       }
/* 258 */       return new Tokenizer.ProblemException(Tokens.newProblem(origin, what, message, suggestQuotes, cause));
/*     */     }
/*     */ 
/*     */     
/*     */     private static Tokenizer.ProblemException problem(ConfigOrigin origin, String message) {
/* 263 */       return problem(origin, "", message, (Throwable)null);
/*     */     }
/*     */ 
/*     */     
/*     */     private static ConfigOrigin lineOrigin(ConfigOrigin baseOrigin, int lineNumber) {
/* 268 */       return ((SimpleConfigOrigin)baseOrigin).withLineNumber(lineNumber);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private Token pullComment(int firstChar) {
/* 274 */       boolean doubleSlash = false;
/* 275 */       if (firstChar == 47) {
/* 276 */         int discard = nextCharRaw();
/* 277 */         if (discard != 47)
/* 278 */           throw new ConfigException.BugOrBroken("called pullComment but // not seen"); 
/* 279 */         doubleSlash = true;
/*     */       } 
/*     */       
/* 282 */       StringBuilder sb = new StringBuilder();
/*     */       while (true) {
/* 284 */         int c = nextCharRaw();
/* 285 */         if (c == -1 || c == 10) {
/* 286 */           putBack(c);
/* 287 */           if (doubleSlash) {
/* 288 */             return Tokens.newCommentDoubleSlash(this.lineOrigin, sb.toString());
/*     */           }
/* 290 */           return Tokens.newCommentHash(this.lineOrigin, sb.toString());
/*     */         } 
/* 292 */         sb.appendCodePoint(c);
/*     */       } 
/*     */     }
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
/*     */     private Token pullUnquotedText() {
/* 309 */       ConfigOrigin origin = this.lineOrigin;
/* 310 */       StringBuilder sb = new StringBuilder();
/* 311 */       int c = nextCharRaw();
/*     */       
/* 313 */       while (c != -1) {
/*     */         
/* 315 */         if ("$\"{}[]:=,+#`^?!@*&\\".indexOf(c) >= 0)
/*     */           break; 
/* 317 */         if (isWhitespace(c))
/*     */           break; 
/* 319 */         if (startOfComment(c)) {
/*     */           break;
/*     */         }
/* 322 */         sb.appendCodePoint(c);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 328 */         if (sb.length() == 4) {
/* 329 */           String str = sb.toString();
/* 330 */           if (str.equals("true"))
/* 331 */             return Tokens.newBoolean(origin, true); 
/* 332 */           if (str.equals("null"))
/* 333 */             return Tokens.newNull(origin); 
/* 334 */         } else if (sb.length() == 5) {
/* 335 */           String str = sb.toString();
/* 336 */           if (str.equals("false")) {
/* 337 */             return Tokens.newBoolean(origin, false);
/*     */           }
/*     */         } 
/* 340 */         c = nextCharRaw();
/*     */       } 
/*     */ 
/*     */       
/* 344 */       putBack(c);
/*     */       
/* 346 */       String s = sb.toString();
/* 347 */       return Tokens.newUnquotedText(origin, s);
/*     */     }
/*     */     
/*     */     private Token pullNumber(int firstChar) throws Tokenizer.ProblemException {
/* 351 */       StringBuilder sb = new StringBuilder();
/* 352 */       sb.appendCodePoint(firstChar);
/* 353 */       boolean containedDecimalOrE = false;
/* 354 */       int c = nextCharRaw();
/* 355 */       while (c != -1 && "0123456789eE+-.".indexOf(c) >= 0) {
/* 356 */         if (c == 46 || c == 101 || c == 69)
/* 357 */           containedDecimalOrE = true; 
/* 358 */         sb.appendCodePoint(c);
/* 359 */         c = nextCharRaw();
/*     */       } 
/*     */ 
/*     */       
/* 363 */       putBack(c);
/* 364 */       String s = sb.toString();
/*     */       try {
/* 366 */         if (containedDecimalOrE)
/*     */         {
/* 368 */           return Tokens.newDouble(this.lineOrigin, Double.parseDouble(s), s);
/*     */         }
/*     */         
/* 371 */         return Tokens.newLong(this.lineOrigin, Long.parseLong(s), s);
/*     */       }
/* 373 */       catch (NumberFormatException e) {
/*     */         
/* 375 */         for (char u : s.toCharArray()) {
/* 376 */           if ("$\"{}[]:=,+#`^?!@*&\\".indexOf(u) >= 0) {
/* 377 */             throw problem(Tokenizer.asString(u), "Reserved character '" + Tokenizer.asString(u) + "' is not allowed outside quotes", true);
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/* 382 */         return Tokens.newUnquotedText(this.lineOrigin, s);
/*     */       }  } private void pullEscapeSequence(StringBuilder sb, StringBuilder sbOrig) throws Tokenizer.ProblemException {
/*     */       char[] a;
/*     */       int i;
/*     */       String digits;
/* 387 */       int escaped = nextCharRaw();
/* 388 */       if (escaped == -1) {
/* 389 */         throw problem("End of input but backslash in string had nothing after it");
/*     */       }
/*     */ 
/*     */       
/* 393 */       sbOrig.appendCodePoint(92);
/* 394 */       sbOrig.appendCodePoint(escaped);
/*     */       
/* 396 */       switch (escaped) {
/*     */         case 34:
/* 398 */           sb.append('"');
/*     */           return;
/*     */         case 92:
/* 401 */           sb.append('\\');
/*     */           return;
/*     */         case 47:
/* 404 */           sb.append('/');
/*     */           return;
/*     */         case 98:
/* 407 */           sb.append('\b');
/*     */           return;
/*     */         case 102:
/* 410 */           sb.append('\f');
/*     */           return;
/*     */         case 110:
/* 413 */           sb.append('\n');
/*     */           return;
/*     */         case 114:
/* 416 */           sb.append('\r');
/*     */           return;
/*     */         case 116:
/* 419 */           sb.append('\t');
/*     */           return;
/*     */         
/*     */         case 117:
/* 423 */           a = new char[4];
/* 424 */           for (i = 0; i < 4; i++) {
/* 425 */             int c = nextCharRaw();
/* 426 */             if (c == -1)
/* 427 */               throw problem("End of input but expecting 4 hex digits for \\uXXXX escape"); 
/* 428 */             a[i] = (char)c;
/*     */           } 
/* 430 */           digits = new String(a);
/* 431 */           sbOrig.append(a);
/*     */           try {
/* 433 */             sb.appendCodePoint(Integer.parseInt(digits, 16));
/* 434 */           } catch (NumberFormatException e) {
/* 435 */             throw problem(digits, String.format("Malformed hex digits after \\u escape in string: '%s'", new Object[] { digits }), e);
/*     */           } 
/*     */           return;
/*     */       } 
/*     */ 
/*     */       
/* 441 */       throw problem(Tokenizer
/* 442 */           .asString(escaped), 
/* 443 */           String.format("backslash followed by '%s', this is not a valid escape sequence (quoted strings use JSON escaping, so use double-backslash \\\\ for literal backslash)", new Object[] {
/*     */               
/* 445 */               Tokenizer.access$200(escaped)
/*     */             }));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private void appendTripleQuotedString(StringBuilder sb, StringBuilder sbOrig) throws Tokenizer.ProblemException {
/* 452 */       int consecutiveQuotes = 0;
/*     */       while (true) {
/* 454 */         int c = nextCharRaw();
/*     */         
/* 456 */         if (c == 34)
/* 457 */         { consecutiveQuotes++; }
/* 458 */         else { if (consecutiveQuotes >= 3) {
/*     */ 
/*     */             
/* 461 */             sb.setLength(sb.length() - 3);
/* 462 */             putBack(c);
/*     */             break;
/*     */           } 
/* 465 */           consecutiveQuotes = 0;
/* 466 */           if (c == -1)
/* 467 */             throw problem("End of input but triple-quoted string was still open"); 
/* 468 */           if (c == 10) {
/*     */             
/* 470 */             this.lineNumber++;
/* 471 */             this.lineOrigin = this.origin.withLineNumber(this.lineNumber);
/*     */           }  }
/*     */ 
/*     */         
/* 475 */         sb.appendCodePoint(c);
/* 476 */         sbOrig.appendCodePoint(c);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     private Token pullQuotedString() throws Tokenizer.ProblemException {
/* 482 */       StringBuilder sb = new StringBuilder();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 488 */       StringBuilder sbOrig = new StringBuilder();
/* 489 */       sbOrig.appendCodePoint(34);
/*     */       
/*     */       while (true) {
/* 492 */         int c = nextCharRaw();
/* 493 */         if (c == -1) {
/* 494 */           throw problem("End of input but string quote was still open");
/*     */         }
/* 496 */         if (c == 92) {
/* 497 */           pullEscapeSequence(sb, sbOrig); continue;
/* 498 */         }  if (c == 34) {
/* 499 */           sbOrig.appendCodePoint(c); break;
/*     */         } 
/* 501 */         if (ConfigImplUtil.isC0Control(c)) {
/* 502 */           throw problem(Tokenizer.asString(c), "JSON does not allow unescaped " + Tokenizer.asString(c) + " in quoted strings, use a backslash escape");
/*     */         }
/*     */         
/* 505 */         sb.appendCodePoint(c);
/* 506 */         sbOrig.appendCodePoint(c);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 511 */       if (sb.length() == 0) {
/* 512 */         int third = nextCharRaw();
/* 513 */         if (third == 34) {
/* 514 */           sbOrig.appendCodePoint(third);
/* 515 */           appendTripleQuotedString(sb, sbOrig);
/*     */         } else {
/* 517 */           putBack(third);
/*     */         } 
/*     */       } 
/*     */       
/* 521 */       return Tokens.newString(this.lineOrigin, sb.toString(), sbOrig.toString());
/*     */     }
/*     */ 
/*     */     
/*     */     private Token pullPlusEquals() throws Tokenizer.ProblemException {
/* 526 */       int c = nextCharRaw();
/* 527 */       if (c != 61) {
/* 528 */         throw problem(Tokenizer.asString(c), "'+' not followed by =, '" + Tokenizer.asString(c) + "' not allowed after '+'", true);
/*     */       }
/*     */       
/* 531 */       return Tokens.PLUS_EQUALS;
/*     */     }
/*     */ 
/*     */     
/*     */     private Token pullSubstitution() throws Tokenizer.ProblemException {
/* 536 */       ConfigOrigin origin = this.lineOrigin;
/* 537 */       int c = nextCharRaw();
/* 538 */       if (c != 123) {
/* 539 */         throw problem(Tokenizer.asString(c), "'$' not followed by {, '" + Tokenizer.asString(c) + "' not allowed after '$'", true);
/*     */       }
/*     */ 
/*     */       
/* 543 */       boolean optional = false;
/* 544 */       c = nextCharRaw();
/* 545 */       if (c == 63) {
/* 546 */         optional = true;
/*     */       } else {
/* 548 */         putBack(c);
/*     */       } 
/*     */       
/* 551 */       WhitespaceSaver saver = new WhitespaceSaver();
/* 552 */       List<Token> expression = new ArrayList<>();
/*     */ 
/*     */       
/*     */       while (true) {
/* 556 */         Token t = pullNextToken(saver);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 561 */         if (t == Tokens.CLOSE_CURLY) {
/*     */           break;
/*     */         }
/* 564 */         if (t == Tokens.END) {
/* 565 */           throw problem(origin, "Substitution ${ was not closed with a }");
/*     */         }
/*     */         
/* 568 */         Token whitespace = saver.check(t, origin, this.lineNumber);
/* 569 */         if (whitespace != null)
/* 570 */           expression.add(whitespace); 
/* 571 */         expression.add(t);
/*     */       } 
/*     */ 
/*     */       
/* 575 */       return Tokens.newSubstitution(origin, optional, expression);
/*     */     }
/*     */     private Token pullNextToken(WhitespaceSaver saver) throws Tokenizer.ProblemException {
/*     */       Token t;
/* 579 */       int c = nextCharAfterWhitespace(saver);
/* 580 */       if (c == -1)
/* 581 */         return Tokens.END; 
/* 582 */       if (c == 10) {
/*     */         
/* 584 */         Token line = Tokens.newLine(this.lineOrigin);
/* 585 */         this.lineNumber++;
/* 586 */         this.lineOrigin = this.origin.withLineNumber(this.lineNumber);
/* 587 */         return line;
/*     */       } 
/*     */       
/* 590 */       if (startOfComment(c)) {
/* 591 */         t = pullComment(c);
/*     */       } else {
/* 593 */         switch (c) {
/*     */           case 34:
/* 595 */             t = pullQuotedString();
/*     */             break;
/*     */           case 36:
/* 598 */             t = pullSubstitution();
/*     */             break;
/*     */           case 58:
/* 601 */             t = Tokens.COLON;
/*     */             break;
/*     */           case 44:
/* 604 */             t = Tokens.COMMA;
/*     */             break;
/*     */           case 61:
/* 607 */             t = Tokens.EQUALS;
/*     */             break;
/*     */           case 123:
/* 610 */             t = Tokens.OPEN_CURLY;
/*     */             break;
/*     */           case 125:
/* 613 */             t = Tokens.CLOSE_CURLY;
/*     */             break;
/*     */           case 91:
/* 616 */             t = Tokens.OPEN_SQUARE;
/*     */             break;
/*     */           case 93:
/* 619 */             t = Tokens.CLOSE_SQUARE;
/*     */             break;
/*     */           case 43:
/* 622 */             t = pullPlusEquals();
/*     */             break;
/*     */           default:
/* 625 */             t = null;
/*     */             break;
/*     */         } 
/*     */         
/* 629 */         if (t == null) {
/* 630 */           if ("0123456789-".indexOf(c) >= 0)
/* 631 */           { t = pullNumber(c); }
/* 632 */           else { if ("$\"{}[]:=,+#`^?!@*&\\".indexOf(c) >= 0) {
/* 633 */               throw problem(Tokenizer.asString(c), "Reserved character '" + Tokenizer.asString(c) + "' is not allowed outside quotes", true);
/*     */             }
/*     */             
/* 636 */             putBack(c);
/* 637 */             t = pullUnquotedText(); }
/*     */         
/*     */         }
/*     */       } 
/*     */       
/* 642 */       if (t == null) {
/* 643 */         throw new ConfigException.BugOrBroken("bug: failed to generate next token");
/*     */       }
/*     */       
/* 646 */       return t;
/*     */     }
/*     */ 
/*     */     
/*     */     private static boolean isSimpleValue(Token t) {
/* 651 */       if (Tokens.isSubstitution(t) || Tokens.isUnquotedText(t) || 
/* 652 */         Tokens.isValue(t)) {
/* 653 */         return true;
/*     */       }
/* 655 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     private void queueNextToken() throws Tokenizer.ProblemException {
/* 660 */       Token t = pullNextToken(this.whitespaceSaver);
/* 661 */       Token whitespace = this.whitespaceSaver.check(t, this.origin, this.lineNumber);
/* 662 */       if (whitespace != null) {
/* 663 */         this.tokens.add(whitespace);
/*     */       }
/* 665 */       this.tokens.add(t);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean hasNext() {
/* 670 */       return !this.tokens.isEmpty();
/*     */     }
/*     */ 
/*     */     
/*     */     public Token next() {
/* 675 */       Token t = this.tokens.remove();
/* 676 */       if (this.tokens.isEmpty() && t != Tokens.END) {
/*     */         try {
/* 678 */           queueNextToken();
/* 679 */         } catch (ProblemException e) {
/* 680 */           this.tokens.add(e.problem());
/*     */         } 
/* 682 */         if (this.tokens.isEmpty()) {
/* 683 */           throw new ConfigException.BugOrBroken("bug: tokens queue should not be empty here");
/*     */         }
/*     */       } 
/* 686 */       return t;
/*     */     }
/*     */ 
/*     */     
/*     */     public void remove() {
/* 691 */       throw new UnsupportedOperationException("Does not make sense to remove items from token stream");
/*     */     } }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\Tokenizer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */