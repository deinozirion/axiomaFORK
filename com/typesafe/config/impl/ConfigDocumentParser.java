/*     */ package com.typesafe.config.impl;
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigParseOptions;
/*     */ import com.typesafe.config.ConfigSyntax;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ 
/*     */ final class ConfigDocumentParser {
/*     */   static ConfigNodeRoot parse(Iterator<Token> tokens, ConfigOrigin origin, ConfigParseOptions options) {
/*  12 */     ConfigSyntax syntax = (options.getSyntax() == null) ? ConfigSyntax.CONF : options.getSyntax();
/*  13 */     ParseContext context = new ParseContext(syntax, origin, tokens);
/*  14 */     return context.parse();
/*     */   }
/*     */   
/*     */   static AbstractConfigNodeValue parseValue(Iterator<Token> tokens, ConfigOrigin origin, ConfigParseOptions options) {
/*  18 */     ConfigSyntax syntax = (options.getSyntax() == null) ? ConfigSyntax.CONF : options.getSyntax();
/*  19 */     ParseContext context = new ParseContext(syntax, origin, tokens);
/*  20 */     return context.parseSingleValue();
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
/*     */ 
/*     */ 
/*     */   
/*     */   private static final class ParseContext
/*     */   {
/*     */     private int lineNumber;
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
/*     */     private final Stack<Token> buffer;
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
/*     */     private final Iterator<Token> tokens;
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
/*     */     private final ConfigSyntax flavor;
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
/*     */     private final ConfigOrigin baseOrigin;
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
/*     */     int equalsCount;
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
/*     */     private final String ExpectingClosingParenthesisError = "expecting a close parentheses ')' here, not: ";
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
/*     */     private Token popToken() {
/*     */       if (this.buffer.isEmpty()) {
/*     */         return this.tokens.next();
/*     */       }
/*     */       return this.buffer.pop();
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
/*     */     private Token nextToken() {
/*     */       Token t = popToken();
/*     */       if (this.flavor == ConfigSyntax.JSON) {
/*     */         if (Tokens.isUnquotedText(t) && !isUnquotedWhitespace(t)) {
/*     */           throw parseError("Token not allowed in valid JSON: '" + Tokens.getUnquotedText(t) + "'");
/*     */         }
/*     */         if (Tokens.isSubstitution(t)) {
/*     */           throw parseError("Substitutions (${} syntax) not allowed in JSON");
/*     */         }
/*     */       } 
/*     */       return t;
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
/*     */     private Token nextTokenCollectingWhitespace(Collection<AbstractConfigNode> nodes) {
/*     */       Token t;
/*     */       while (true) {
/*     */         t = nextToken();
/*     */         if (Tokens.isIgnoredWhitespace(t) || Tokens.isNewline(t) || isUnquotedWhitespace(t)) {
/*     */           nodes.add(new ConfigNodeSingleToken(t));
/*     */           if (Tokens.isNewline(t)) {
/*     */             this.lineNumber = t.lineNumber() + 1;
/*     */           }
/*     */           continue;
/*     */         } 
/*     */         if (Tokens.isComment(t)) {
/*     */           nodes.add(new ConfigNodeComment(t));
/*     */           continue;
/*     */         } 
/*     */         break;
/*     */       } 
/*     */       int newNumber = t.lineNumber();
/*     */       if (newNumber >= 0) {
/*     */         this.lineNumber = newNumber;
/*     */       }
/*     */       return t;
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
/*     */     private void putBack(Token token) {
/*     */       this.buffer.push(token);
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
/*     */     private boolean checkElementSeparator(Collection<AbstractConfigNode> nodes) {
/*     */       if (this.flavor == ConfigSyntax.JSON) {
/*     */         Token token = nextTokenCollectingWhitespace(nodes);
/*     */         if (token == Tokens.COMMA) {
/*     */           nodes.add(new ConfigNodeSingleToken(token));
/*     */           return true;
/*     */         } 
/*     */         putBack(token);
/*     */         return false;
/*     */       } 
/*     */       boolean sawSeparatorOrNewline = false;
/*     */       Token t = nextToken();
/*     */       while (true) {
/*     */         if (Tokens.isIgnoredWhitespace(t) || isUnquotedWhitespace(t)) {
/*     */           nodes.add(new ConfigNodeSingleToken(t));
/*     */         } else if (Tokens.isComment(t)) {
/*     */           nodes.add(new ConfigNodeComment(t));
/*     */         } else if (Tokens.isNewline(t)) {
/*     */           sawSeparatorOrNewline = true;
/*     */           this.lineNumber++;
/*     */           nodes.add(new ConfigNodeSingleToken(t));
/*     */         } else {
/*     */           if (t == Tokens.COMMA) {
/*     */             nodes.add(new ConfigNodeSingleToken(t));
/*     */             return true;
/*     */           } 
/*     */           putBack(t);
/*     */           return sawSeparatorOrNewline;
/*     */         } 
/*     */         t = nextToken();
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
/*     */     private AbstractConfigNodeValue consolidateValues(Collection<AbstractConfigNode> nodes) {
/*     */       if (this.flavor == ConfigSyntax.JSON) {
/*     */         return null;
/*     */       }
/*     */       ArrayList<AbstractConfigNode> values = new ArrayList<>();
/*     */       int valueCount = 0;
/*     */       Token t = nextTokenCollectingWhitespace(nodes);
/*     */       while (true) {
/*     */         AbstractConfigNodeValue v = null;
/*     */         if (Tokens.isIgnoredWhitespace(t)) {
/*     */           values.add(new ConfigNodeSingleToken(t));
/*     */           t = nextToken();
/*     */           continue;
/*     */         } 
/*     */         if (Tokens.isValue(t) || Tokens.isUnquotedText(t) || Tokens.isSubstitution(t) || t == Tokens.OPEN_CURLY || t == Tokens.OPEN_SQUARE) {
/*     */           v = parseValue(t);
/*     */           valueCount++;
/*     */           if (v == null) {
/*     */             throw new ConfigException.BugOrBroken("no value");
/*     */           }
/*     */           values.add(v);
/*     */           t = nextToken();
/*     */           continue;
/*     */         } 
/*     */         break;
/*     */       } 
/*     */       putBack(t);
/*     */       if (valueCount < 2) {
/*     */         AbstractConfigNodeValue value = null;
/*     */         for (AbstractConfigNode node : values) {
/*     */           if (node instanceof AbstractConfigNodeValue) {
/*     */             value = (AbstractConfigNodeValue)node;
/*     */             continue;
/*     */           } 
/*     */           if (value == null) {
/*     */             nodes.add(node);
/*     */             continue;
/*     */           } 
/*     */           putBack((new ArrayList<>(node.tokens())).get(0));
/*     */         } 
/*     */         return value;
/*     */       } 
/*     */       for (int i = values.size() - 1; i >= 0 && values.get(i) instanceof ConfigNodeSingleToken; i--) {
/*     */         putBack(((ConfigNodeSingleToken)values.get(i)).token());
/*     */         values.remove(i);
/*     */       } 
/*     */       return new ConfigNodeConcatenation(values);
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
/*     */     ParseContext(ConfigSyntax flavor, ConfigOrigin origin, Iterator<Token> tokens) {
/* 315 */       this.ExpectingClosingParenthesisError = "expecting a close parentheses ')' here, not: "; this.lineNumber = 1; this.buffer = new Stack<>(); this.tokens = tokens; this.flavor = flavor; this.equalsCount = 0;
/*     */       this.baseOrigin = origin;
/*     */     }
/*     */     private ConfigException parseError(String message) { return parseError(message, null); }
/* 319 */     private ConfigException parseError(String message, Throwable cause) { return (ConfigException)new ConfigException.Parse(this.baseOrigin.withLineNumber(this.lineNumber), message, cause); } private String addQuoteSuggestion(String badToken, String message) { return addQuoteSuggestion(null, (this.equalsCount > 0), badToken, message); } private ConfigNodeInclude parseInclude(ArrayList<AbstractConfigNode> children) { Token t = nextTokenCollectingWhitespace(children);
/*     */ 
/*     */       
/* 322 */       if (Tokens.isUnquotedText(t)) {
/* 323 */         String kindText = Tokens.getUnquotedText(t);
/*     */         
/* 325 */         if (kindText.startsWith("required(")) {
/* 326 */           String r = kindText.replaceFirst("required\\(", "");
/* 327 */           if (r.length() > 0) {
/* 328 */             putBack(Tokens.newUnquotedText(t.origin(), r));
/*     */           }
/*     */           
/* 331 */           children.add(new ConfigNodeSingleToken(t));
/*     */ 
/*     */           
/* 334 */           ConfigNodeInclude res = parseIncludeResource(children, true);
/*     */           
/* 336 */           t = nextTokenCollectingWhitespace(children);
/*     */           
/* 338 */           if (Tokens.isUnquotedText(t) && Tokens.getUnquotedText(t).equals(")"))
/*     */           {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 344 */             return res; }  throw parseError("expecting a close parentheses ')' here, not: " + t);
/*     */         } 
/* 346 */         putBack(t);
/* 347 */         return parseIncludeResource(children, false);
/*     */       } 
/*     */ 
/*     */       
/* 351 */       putBack(t);
/* 352 */       return parseIncludeResource(children, false); }
/*     */     private String addQuoteSuggestion(Path lastPath, boolean insideEquals, String badToken, String message) { String part, previousFieldName = (lastPath != null) ? lastPath.render() : null; if (badToken.equals(Tokens.END.toString())) { if (previousFieldName != null) { part = message + " (if you intended '" + previousFieldName + "' to be part of a value, instead of a key, try adding double quotes around the whole value"; } else { return message; }  } else if (previousFieldName != null) { part = message + " (if you intended " + badToken + " to be part of the value for '" + previousFieldName + "', try enclosing the value in double quotes"; } else { part = message + " (if you intended " + badToken + " to be part of a key or string value, try enclosing the key or value in double quotes"; }  if (insideEquals)
/*     */         return part + ", or you may be able to rename the file .properties rather than .conf)";  return part + ")"; }
/*     */     private AbstractConfigNodeValue parseValue(Token t) { AbstractConfigNodeValue v = null; int startingEqualsCount = this.equalsCount; if (Tokens.isValue(t) || Tokens.isUnquotedText(t) || Tokens.isSubstitution(t)) { v = new ConfigNodeSimpleValue(t); } else if (t == Tokens.OPEN_CURLY) { v = parseObject(true); } else if (t == Tokens.OPEN_SQUARE) { v = parseArray(); } else { throw parseError(addQuoteSuggestion(t.toString(), "Expecting a value but got wrong token: " + t)); }
/*     */        if (this.equalsCount != startingEqualsCount)
/* 357 */         throw new ConfigException.BugOrBroken("Bug in config parser: unbalanced equals count");  return v; } private ConfigNodeInclude parseIncludeResource(ArrayList<AbstractConfigNode> children, boolean isRequired) { Token t = nextTokenCollectingWhitespace(children);
/*     */ 
/*     */       
/* 360 */       if (Tokens.isUnquotedText(t)) {
/*     */         ConfigIncludeKind kind;
/* 362 */         String prefix, kindText = Tokens.getUnquotedText(t);
/*     */ 
/*     */ 
/*     */         
/* 366 */         if (kindText.startsWith("url(")) {
/* 367 */           kind = ConfigIncludeKind.URL;
/* 368 */           prefix = "url(";
/* 369 */         } else if (kindText.startsWith("file(")) {
/* 370 */           kind = ConfigIncludeKind.FILE;
/* 371 */           prefix = "file(";
/* 372 */         } else if (kindText.startsWith("classpath(")) {
/* 373 */           kind = ConfigIncludeKind.CLASSPATH;
/* 374 */           prefix = "classpath(";
/*     */         } else {
/* 376 */           throw parseError("expecting include parameter to be quoted filename, file(), classpath(), or url(). No spaces are allowed before the open paren. Not expecting: " + t);
/*     */         } 
/*     */         
/* 379 */         String r = kindText.replaceFirst("[^(]*\\(", "");
/* 380 */         if (r.length() > 0) {
/* 381 */           putBack(Tokens.newUnquotedText(t.origin(), r));
/*     */         }
/*     */         
/* 384 */         children.add(new ConfigNodeSingleToken(t));
/*     */ 
/*     */         
/* 387 */         t = nextTokenCollectingWhitespace(children);
/*     */ 
/*     */         
/* 390 */         if (!Tokens.isValueWithType(t, ConfigValueType.STRING)) {
/* 391 */           throw parseError("expecting include " + prefix + ") parameter to be a quoted string, rather than: " + t);
/*     */         }
/* 393 */         children.add(new ConfigNodeSimpleValue(t));
/*     */         
/* 395 */         t = nextTokenCollectingWhitespace(children);
/*     */         
/* 397 */         if (Tokens.isUnquotedText(t) && Tokens.getUnquotedText(t).startsWith(")")) {
/* 398 */           String rest = Tokens.getUnquotedText(t).substring(1);
/* 399 */           if (rest.length() > 0) {
/* 400 */             putBack(Tokens.newUnquotedText(t.origin(), rest));
/*     */           }
/*     */         } else {
/*     */           
/* 404 */           throw parseError("expecting a close parentheses ')' here, not: " + t);
/*     */         } 
/*     */         
/* 407 */         return new ConfigNodeInclude(children, kind, isRequired);
/* 408 */       }  if (Tokens.isValueWithType(t, ConfigValueType.STRING)) {
/* 409 */         children.add(new ConfigNodeSimpleValue(t));
/* 410 */         return new ConfigNodeInclude(children, ConfigIncludeKind.HEURISTIC, isRequired);
/*     */       } 
/* 412 */       throw parseError("include keyword is not followed by a quoted string, but by: " + t); } private ConfigNodePath parseKey(Token token) { if (this.flavor == ConfigSyntax.JSON) { if (Tokens.isValueWithType(token, ConfigValueType.STRING)) return PathParser.parsePathNodeExpression(Collections.<Token>singletonList(token).iterator(), this.baseOrigin.withLineNumber(this.lineNumber));  throw parseError("Expecting close brace } or a field name here, got " + token); }  List<Token> expression = new ArrayList<>(); Token t = token; while (Tokens.isValue(t) || Tokens.isUnquotedText(t)) { expression.add(t); t = nextToken(); }  if (expression.isEmpty()) throw parseError("expecting a close parentheses ')' here, not: " + t);  putBack(t); return PathParser.parsePathNodeExpression(expression.iterator(), this.baseOrigin.withLineNumber(this.lineNumber)); }
/*     */     private static boolean isIncludeKeyword(Token t) { return (Tokens.isUnquotedText(t) && Tokens.getUnquotedText(t).equals("include")); }
/*     */     private static boolean isUnquotedWhitespace(Token t) { if (!Tokens.isUnquotedText(t)) return false;  String s = Tokens.getUnquotedText(t); for (int i = 0; i < s.length(); i++) { char c = s.charAt(i); if (!ConfigImplUtil.isWhitespace(c))
/*     */           return false;  }  return true; }
/*     */     private boolean isKeyValueSeparatorToken(Token t) { if (this.flavor == ConfigSyntax.JSON)
/*     */         return (t == Tokens.COLON);  return (t == Tokens.COLON || t == Tokens.EQUALS || t == Tokens.PLUS_EQUALS); }
/* 418 */     private ConfigNodeComplexValue parseObject(boolean hadOpenCurly) { boolean afterComma = false;
/* 419 */       Path lastPath = null;
/* 420 */       boolean lastInsideEquals = false;
/* 421 */       ArrayList<AbstractConfigNode> objectNodes = new ArrayList<>();
/*     */       
/* 423 */       HashMap<String, Boolean> keys = new HashMap<>();
/* 424 */       if (hadOpenCurly) {
/* 425 */         objectNodes.add(new ConfigNodeSingleToken(Tokens.OPEN_CURLY));
/*     */       }
/*     */       while (true) {
/* 428 */         Token t = nextTokenCollectingWhitespace(objectNodes);
/* 429 */         if (t == Tokens.CLOSE_CURLY) {
/* 430 */           if (this.flavor == ConfigSyntax.JSON && afterComma) {
/* 431 */             throw parseError(addQuoteSuggestion(t.toString(), "expecting a field name after a comma, got a close brace } instead"));
/*     */           }
/* 433 */           if (!hadOpenCurly) {
/* 434 */             throw parseError(addQuoteSuggestion(t.toString(), "unbalanced close brace '}' with no open brace"));
/*     */           }
/*     */           
/* 437 */           objectNodes.add(new ConfigNodeSingleToken(Tokens.CLOSE_CURLY)); break;
/*     */         } 
/* 439 */         if (t == Tokens.END && !hadOpenCurly) {
/* 440 */           putBack(t); break;
/*     */         } 
/* 442 */         if (this.flavor != ConfigSyntax.JSON && isIncludeKeyword(t)) {
/* 443 */           ArrayList<AbstractConfigNode> includeNodes = new ArrayList<>();
/* 444 */           includeNodes.add(new ConfigNodeSingleToken(t));
/* 445 */           objectNodes.add(parseInclude(includeNodes));
/* 446 */           afterComma = false;
/*     */         } else {
/* 448 */           AbstractConfigNodeValue nextValue; ArrayList<AbstractConfigNode> keyValueNodes = new ArrayList<>();
/* 449 */           Token keyToken = t;
/* 450 */           ConfigNodePath path = parseKey(keyToken);
/* 451 */           keyValueNodes.add(path);
/* 452 */           Token afterKey = nextTokenCollectingWhitespace(keyValueNodes);
/* 453 */           boolean insideEquals = false;
/*     */ 
/*     */           
/* 456 */           if (this.flavor == ConfigSyntax.CONF && afterKey == Tokens.OPEN_CURLY) {
/*     */             
/* 458 */             nextValue = parseValue(afterKey);
/*     */           } else {
/* 460 */             if (!isKeyValueSeparatorToken(afterKey)) {
/* 461 */               throw parseError(addQuoteSuggestion(afterKey.toString(), "Key '" + path
/* 462 */                     .render() + "' may not be followed by token: " + afterKey));
/*     */             }
/*     */ 
/*     */             
/* 466 */             keyValueNodes.add(new ConfigNodeSingleToken(afterKey));
/*     */             
/* 468 */             if (afterKey == Tokens.EQUALS) {
/* 469 */               insideEquals = true;
/* 470 */               this.equalsCount++;
/*     */             } 
/*     */             
/* 473 */             nextValue = consolidateValues(keyValueNodes);
/* 474 */             if (nextValue == null) {
/* 475 */               nextValue = parseValue(nextTokenCollectingWhitespace(keyValueNodes));
/*     */             }
/*     */           } 
/*     */           
/* 479 */           keyValueNodes.add(nextValue);
/* 480 */           if (insideEquals) {
/* 481 */             this.equalsCount--;
/*     */           }
/* 483 */           lastInsideEquals = insideEquals;
/*     */           
/* 485 */           String key = path.value().first();
/* 486 */           Path remaining = path.value().remainder();
/*     */           
/* 488 */           if (remaining == null) {
/* 489 */             Boolean existing = keys.get(key);
/* 490 */             if (existing != null)
/*     */             {
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 496 */               if (this.flavor == ConfigSyntax.JSON) {
/* 497 */                 throw parseError("JSON does not allow duplicate fields: '" + key + "' was already seen");
/*     */               }
/*     */             }
/*     */ 
/*     */             
/* 502 */             keys.put(key, Boolean.valueOf(true));
/*     */           } else {
/* 504 */             if (this.flavor == ConfigSyntax.JSON) {
/* 505 */               throw new ConfigException.BugOrBroken("somehow got multi-element path in JSON mode");
/*     */             }
/*     */             
/* 508 */             keys.put(key, Boolean.valueOf(true));
/*     */           } 
/*     */           
/* 511 */           afterComma = false;
/* 512 */           objectNodes.add(new ConfigNodeField(keyValueNodes));
/*     */         } 
/*     */         
/* 515 */         if (checkElementSeparator(objectNodes)) {
/*     */           
/* 517 */           afterComma = true; continue;
/*     */         } 
/* 519 */         t = nextTokenCollectingWhitespace(objectNodes);
/* 520 */         if (t == Tokens.CLOSE_CURLY) {
/* 521 */           if (!hadOpenCurly) {
/* 522 */             throw parseError(addQuoteSuggestion(lastPath, lastInsideEquals, t
/* 523 */                   .toString(), "unbalanced close brace '}' with no open brace"));
/*     */           }
/* 525 */           objectNodes.add(new ConfigNodeSingleToken(t)); break;
/*     */         } 
/* 527 */         if (hadOpenCurly) {
/* 528 */           throw parseError(addQuoteSuggestion(lastPath, lastInsideEquals, t
/* 529 */                 .toString(), "Expecting close brace } or a comma, got " + t));
/*     */         }
/* 531 */         if (t == Tokens.END) {
/* 532 */           putBack(t);
/*     */           break;
/*     */         } 
/* 535 */         throw parseError(addQuoteSuggestion(lastPath, lastInsideEquals, t
/* 536 */               .toString(), "Expecting end of input or a comma, got " + t));
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 542 */       return new ConfigNodeObject(objectNodes); }
/*     */     
/*     */     private ConfigNodeComplexValue parseArray() {
/*     */       Token t;
/* 546 */       ArrayList<AbstractConfigNode> children = new ArrayList<>();
/* 547 */       children.add(new ConfigNodeSingleToken(Tokens.OPEN_SQUARE));
/*     */ 
/*     */ 
/*     */       
/* 551 */       AbstractConfigNodeValue nextValue = consolidateValues(children);
/* 552 */       if (nextValue != null) {
/* 553 */         children.add(nextValue);
/*     */       } else {
/* 555 */         t = nextTokenCollectingWhitespace(children);
/*     */ 
/*     */         
/* 558 */         if (t == Tokens.CLOSE_SQUARE) {
/* 559 */           children.add(new ConfigNodeSingleToken(t));
/* 560 */           return new ConfigNodeArray(children);
/* 561 */         }  if (Tokens.isValue(t) || t == Tokens.OPEN_CURLY || t == Tokens.OPEN_SQUARE || 
/* 562 */           Tokens.isUnquotedText(t) || 
/* 563 */           Tokens.isSubstitution(t)) {
/* 564 */           nextValue = parseValue(t);
/* 565 */           children.add(nextValue);
/*     */         } else {
/* 567 */           throw parseError("List should have ] or a first element after the open [, instead had token: " + t + " (if you want " + t + " to be part of a string value, then double-quote it)");
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       while (true) {
/* 578 */         if (checkElementSeparator(children))
/*     */         
/*     */         { 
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
/* 595 */           nextValue = consolidateValues(children);
/* 596 */           if (nextValue != null) {
/* 597 */             children.add(nextValue); continue;
/*     */           } 
/* 599 */           Token token = nextTokenCollectingWhitespace(children);
/* 600 */           if (Tokens.isValue(token) || token == Tokens.OPEN_CURLY || token == Tokens.OPEN_SQUARE || 
/* 601 */             Tokens.isUnquotedText(token) || 
/* 602 */             Tokens.isSubstitution(token)) {
/* 603 */             nextValue = parseValue(token);
/* 604 */             children.add(nextValue); continue;
/* 605 */           }  if (this.flavor != ConfigSyntax.JSON && token == Tokens.CLOSE_SQUARE)
/*     */           
/* 607 */           { putBack(token); continue; }  break; }  t = nextTokenCollectingWhitespace(children); if (t == Tokens.CLOSE_SQUARE) { children.add(new ConfigNodeSingleToken(t)); return new ConfigNodeArray(children); }
/*     */          throw parseError("List should have ended with ] or had a comma, instead had token: " + t + " (if you want " + t + " to be part of a string value, then double-quote it)");
/* 609 */       }  throw parseError("List should have had new element after a comma, instead had token: " + t + " (if you want the comma or " + t + " to be part of a string value, then double-quote it)");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     ConfigNodeRoot parse() {
/* 620 */       ArrayList<AbstractConfigNode> children = new ArrayList<>();
/* 621 */       Token t = nextToken();
/* 622 */       if (t == Tokens.START) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 629 */         t = nextTokenCollectingWhitespace(children);
/* 630 */         AbstractConfigNode result = null;
/* 631 */         boolean missingCurly = false;
/* 632 */         if (t == Tokens.OPEN_CURLY || t == Tokens.OPEN_SQUARE) {
/* 633 */           result = parseValue(t);
/*     */         } else {
/* 635 */           if (this.flavor == ConfigSyntax.JSON) {
/* 636 */             if (t == Tokens.END) {
/* 637 */               throw parseError("Empty document");
/*     */             }
/* 639 */             throw parseError("Document must have an object or array at root, unexpected token: " + t);
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 646 */           putBack(t);
/* 647 */           missingCurly = true;
/* 648 */           result = parseObject(false);
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 654 */         if (result instanceof ConfigNodeObject && missingCurly) {
/* 655 */           children.addAll(((ConfigNodeComplexValue)result).children());
/*     */         } else {
/* 657 */           children.add(result);
/*     */         } 
/* 659 */         t = nextTokenCollectingWhitespace(children);
/* 660 */         if (t == Tokens.END) {
/* 661 */           if (missingCurly)
/*     */           {
/* 663 */             return new ConfigNodeRoot(Collections.singletonList(new ConfigNodeObject(children)), this.baseOrigin);
/*     */           }
/* 665 */           return new ConfigNodeRoot(children, this.baseOrigin);
/*     */         } 
/*     */         
/* 668 */         throw parseError("Document has trailing tokens after first object or array: " + t);
/*     */       } 
/*     */       throw new ConfigException.BugOrBroken("token stream did not begin with START, had " + t);
/*     */     }
/*     */ 
/*     */     
/*     */     AbstractConfigNodeValue parseSingleValue() {
/* 675 */       Token t = nextToken();
/* 676 */       if (t == Tokens.START) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 683 */         t = nextToken();
/* 684 */         if (Tokens.isIgnoredWhitespace(t) || Tokens.isNewline(t) || isUnquotedWhitespace(t) || Tokens.isComment(t)) {
/* 685 */           throw parseError("The value from withValueText cannot have leading or trailing newlines, whitespace, or comments");
/*     */         }
/* 687 */         if (t == Tokens.END) {
/* 688 */           throw parseError("Empty value");
/*     */         }
/* 690 */         if (this.flavor == ConfigSyntax.JSON) {
/* 691 */           AbstractConfigNodeValue abstractConfigNodeValue = parseValue(t);
/* 692 */           t = nextToken();
/* 693 */           if (t == Tokens.END) {
/* 694 */             return abstractConfigNodeValue;
/*     */           }
/* 696 */           throw parseError("Parsing JSON and the value set in withValueText was either a concatenation or had trailing whitespace, newlines, or comments");
/*     */         } 
/*     */ 
/*     */         
/* 700 */         putBack(t);
/* 701 */         ArrayList<AbstractConfigNode> nodes = new ArrayList<>();
/* 702 */         AbstractConfigNodeValue node = consolidateValues(nodes);
/* 703 */         t = nextToken();
/* 704 */         if (t == Tokens.END) {
/* 705 */           return node;
/*     */         }
/* 707 */         throw parseError("The value from withValueText cannot have leading or trailing newlines, whitespace, or comments");
/*     */       } 
/*     */       throw new ConfigException.BugOrBroken("token stream did not begin with START, had " + t);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigDocumentParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */