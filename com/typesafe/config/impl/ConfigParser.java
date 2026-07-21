/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigIncludeContext;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigParseOptions;
/*     */ import com.typesafe.config.ConfigSyntax;
/*     */ import java.io.File;
/*     */ import java.net.MalformedURLException;
/*     */ import java.net.URL;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.ListIterator;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ final class ConfigParser
/*     */ {
/*     */   static AbstractConfigValue parse(ConfigNodeRoot document, ConfigOrigin origin, ConfigParseOptions options, ConfigIncludeContext includeContext) {
/*  24 */     ParseContext context = new ParseContext(options.getSyntax(), origin, document, SimpleIncluder.makeFull(options.getIncluder()), includeContext);
/*  25 */     return context.parse();
/*     */   }
/*     */ 
/*     */   
/*     */   private static final class ParseContext
/*     */   {
/*     */     private int lineNumber;
/*     */     
/*     */     private final ConfigNodeRoot document;
/*     */     
/*     */     private final FullIncluder includer;
/*     */     
/*     */     private final ConfigIncludeContext includeContext;
/*     */     private final ConfigSyntax flavor;
/*     */     private final ConfigOrigin baseOrigin;
/*     */     private final LinkedList<Path> pathStack;
/*     */     int arrayCount;
/*     */     
/*     */     ParseContext(ConfigSyntax flavor, ConfigOrigin origin, ConfigNodeRoot document, FullIncluder includer, ConfigIncludeContext includeContext) {
/*  44 */       this.lineNumber = 1;
/*  45 */       this.document = document;
/*  46 */       this.flavor = flavor;
/*  47 */       this.baseOrigin = origin;
/*  48 */       this.includer = includer;
/*  49 */       this.includeContext = includeContext;
/*  50 */       this.pathStack = new LinkedList<>();
/*  51 */       this.arrayCount = 0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private AbstractConfigValue parseConcatenation(ConfigNodeConcatenation n) {
/*  59 */       if (this.flavor == ConfigSyntax.JSON) {
/*  60 */         throw new ConfigException.BugOrBroken("Found a concatenation node in JSON");
/*     */       }
/*  62 */       List<AbstractConfigValue> values = new ArrayList<>(n.children().size());
/*     */       
/*  64 */       for (AbstractConfigNode node : n.children()) {
/*  65 */         AbstractConfigValue v = null;
/*  66 */         if (node instanceof AbstractConfigNodeValue) {
/*  67 */           v = parseValue((AbstractConfigNodeValue)node, null);
/*  68 */           values.add(v);
/*     */         } 
/*     */       } 
/*     */       
/*  72 */       return ConfigConcatenation.concatenate(values);
/*     */     }
/*     */     
/*     */     private SimpleConfigOrigin lineOrigin() {
/*  76 */       return ((SimpleConfigOrigin)this.baseOrigin).withLineNumber(this.lineNumber);
/*     */     }
/*     */     
/*     */     private ConfigException parseError(String message) {
/*  80 */       return parseError(message, null);
/*     */     }
/*     */     
/*     */     private ConfigException parseError(String message, Throwable cause) {
/*  84 */       return (ConfigException)new ConfigException.Parse(lineOrigin(), message, cause);
/*     */     }
/*     */ 
/*     */     
/*     */     private Path fullCurrentPath() {
/*  89 */       if (this.pathStack.isEmpty()) {
/*  90 */         throw new ConfigException.BugOrBroken("Bug in parser; tried to get current path when at root");
/*     */       }
/*  92 */       return new Path(this.pathStack.descendingIterator());
/*     */     }
/*     */ 
/*     */     
/*     */     private AbstractConfigValue parseValue(AbstractConfigNodeValue n, List<String> comments) {
/*     */       AbstractConfigValue v;
/*  98 */       int startingArrayCount = this.arrayCount;
/*     */       
/* 100 */       if (n instanceof ConfigNodeSimpleValue) {
/* 101 */         v = ((ConfigNodeSimpleValue)n).value();
/* 102 */       } else if (n instanceof ConfigNodeObject) {
/* 103 */         v = parseObject((ConfigNodeObject)n);
/* 104 */       } else if (n instanceof ConfigNodeArray) {
/* 105 */         v = parseArray((ConfigNodeArray)n);
/* 106 */       } else if (n instanceof ConfigNodeConcatenation) {
/* 107 */         v = parseConcatenation((ConfigNodeConcatenation)n);
/*     */       } else {
/* 109 */         throw parseError("Expecting a value but got wrong node type: " + n.getClass());
/*     */       } 
/*     */       
/* 112 */       if (comments != null && !comments.isEmpty()) {
/* 113 */         v = v.withOrigin(v.origin().prependComments(new ArrayList<>(comments)));
/* 114 */         comments.clear();
/*     */       } 
/*     */       
/* 117 */       if (this.arrayCount != startingArrayCount) {
/* 118 */         throw new ConfigException.BugOrBroken("Bug in config parser: unbalanced array count");
/*     */       }
/* 120 */       return v;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private static AbstractConfigObject createValueUnderPath(Path path, AbstractConfigValue value) {
/* 127 */       List<String> keys = new ArrayList<>();
/*     */       
/* 129 */       String key = path.first();
/* 130 */       Path remaining = path.remainder();
/* 131 */       while (key != null) {
/* 132 */         keys.add(key);
/* 133 */         if (remaining == null) {
/*     */           break;
/*     */         }
/* 136 */         key = remaining.first();
/* 137 */         remaining = remaining.remainder();
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 145 */       ListIterator<String> i = keys.listIterator(keys.size());
/* 146 */       String deepest = i.previous();
/*     */       
/* 148 */       AbstractConfigObject o = new SimpleConfigObject(value.origin().withComments((List<String>)null), Collections.singletonMap(deepest, value));
/*     */       
/* 150 */       while (i.hasPrevious()) {
/* 151 */         Map<String, AbstractConfigValue> m = Collections.singletonMap(i
/* 152 */             .previous(), o);
/* 153 */         o = new SimpleConfigObject(value.origin().withComments((List<String>)null), m);
/*     */       } 
/*     */       
/* 156 */       return o;
/*     */     } private void parseInclude(Map<String, AbstractConfigValue> values, ConfigNodeInclude n) {
/*     */       AbstractConfigObject obj;
/*     */       URL url;
/* 160 */       boolean isRequired = n.isRequired();
/* 161 */       ConfigIncludeContext cic = this.includeContext.setParseOptions(this.includeContext.parseOptions().setAllowMissing(!isRequired));
/*     */ 
/*     */       
/* 164 */       switch (n.kind()) {
/*     */         
/*     */         case URL:
/*     */           try {
/* 168 */             url = new URL(n.name());
/* 169 */           } catch (MalformedURLException e) {
/* 170 */             throw parseError("include url() specifies an invalid URL: " + n.name(), e);
/*     */           } 
/* 172 */           obj = (AbstractConfigObject)this.includer.includeURL(cic, url);
/*     */           break;
/*     */         
/*     */         case FILE:
/* 176 */           obj = (AbstractConfigObject)this.includer.includeFile(cic, new File(n
/* 177 */                 .name()));
/*     */           break;
/*     */         
/*     */         case CLASSPATH:
/* 181 */           obj = (AbstractConfigObject)this.includer.includeResources(cic, n.name());
/*     */           break;
/*     */ 
/*     */         
/*     */         case HEURISTIC:
/* 186 */           obj = (AbstractConfigObject)this.includer.include(cic, n.name());
/*     */           break;
/*     */         
/*     */         default:
/* 190 */           throw new ConfigException.BugOrBroken("should not be reached");
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 196 */       if (this.arrayCount > 0 && obj.resolveStatus() != ResolveStatus.RESOLVED) {
/* 197 */         throw parseError("Due to current limitations of the config parser, when an include statement is nested inside a list value, ${} substitutions inside the included file cannot be resolved correctly. Either move the include outside of the list value or remove the ${} statements from the included file.");
/*     */       }
/*     */ 
/*     */       
/* 201 */       if (!this.pathStack.isEmpty()) {
/* 202 */         Path prefix = fullCurrentPath();
/* 203 */         obj = obj.relativized(prefix);
/*     */       } 
/*     */       
/* 206 */       for (String key : obj.keySet()) {
/* 207 */         AbstractConfigValue v = obj.get(key);
/* 208 */         AbstractConfigValue existing = values.get(key);
/* 209 */         if (existing != null) {
/* 210 */           values.put(key, v.withFallback(existing)); continue;
/*     */         } 
/* 212 */         values.put(key, v);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     private AbstractConfigObject parseObject(ConfigNodeObject n) {
/* 218 */       Map<String, AbstractConfigValue> values = new HashMap<>();
/* 219 */       SimpleConfigOrigin objectOrigin = lineOrigin();
/* 220 */       boolean lastWasNewline = false;
/*     */       
/* 222 */       ArrayList<AbstractConfigNode> nodes = new ArrayList<>(n.children());
/* 223 */       List<String> comments = new ArrayList<>();
/* 224 */       for (int i = 0; i < nodes.size(); i++) {
/* 225 */         AbstractConfigNode node = nodes.get(i);
/* 226 */         if (node instanceof ConfigNodeComment) {
/* 227 */           lastWasNewline = false;
/* 228 */           comments.add(((ConfigNodeComment)node).commentText());
/* 229 */         } else if (node instanceof ConfigNodeSingleToken && Tokens.isNewline(((ConfigNodeSingleToken)node).token())) {
/* 230 */           this.lineNumber++;
/* 231 */           if (lastWasNewline)
/*     */           {
/* 233 */             comments.clear();
/*     */           }
/* 235 */           lastWasNewline = true;
/* 236 */         } else if (this.flavor != ConfigSyntax.JSON && node instanceof ConfigNodeInclude) {
/* 237 */           parseInclude(values, (ConfigNodeInclude)node);
/* 238 */           lastWasNewline = false;
/* 239 */         } else if (node instanceof ConfigNodeField) {
/* 240 */           lastWasNewline = false;
/* 241 */           Path path = ((ConfigNodeField)node).path().value();
/* 242 */           comments.addAll(((ConfigNodeField)node).comments());
/*     */ 
/*     */           
/* 245 */           this.pathStack.push(path);
/* 246 */           if (((ConfigNodeField)node).separator() == Tokens.PLUS_EQUALS) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 251 */             if (this.arrayCount > 0) {
/* 252 */               throw parseError("Due to current limitations of the config parser, += does not work nested inside a list. += expands to a ${} substitution and the path in ${} cannot currently refer to list elements. You might be able to move the += outside of the list and then refer to it from inside the list with ${}.");
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 259 */             this.arrayCount++;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 265 */           AbstractConfigNodeValue valueNode = ((ConfigNodeField)node).value();
/*     */ 
/*     */           
/* 268 */           AbstractConfigValue newValue = parseValue(valueNode, comments);
/*     */           
/* 270 */           if (((ConfigNodeField)node).separator() == Tokens.PLUS_EQUALS) {
/* 271 */             this.arrayCount--;
/*     */             
/* 273 */             List<AbstractConfigValue> concat = new ArrayList<>(2);
/*     */             
/* 275 */             AbstractConfigValue previousRef = new ConfigReference(newValue.origin(), new SubstitutionExpression(fullCurrentPath(), true));
/*     */             
/* 277 */             AbstractConfigValue list = new SimpleConfigList(newValue.origin(), Collections.singletonList(newValue));
/* 278 */             concat.add(previousRef);
/* 279 */             concat.add(list);
/* 280 */             newValue = ConfigConcatenation.concatenate(concat);
/*     */           } 
/*     */ 
/*     */           
/* 284 */           if (i < nodes.size() - 1) {
/* 285 */             i++;
/* 286 */             while (i < nodes.size()) {
/* 287 */               if (nodes.get(i) instanceof ConfigNodeComment) {
/* 288 */                 ConfigNodeComment comment = (ConfigNodeComment)nodes.get(i);
/* 289 */                 newValue = newValue.withOrigin(newValue.origin().appendComments(
/* 290 */                       Collections.singletonList(comment.commentText()))); break;
/*     */               } 
/* 292 */               if (nodes.get(i) instanceof ConfigNodeSingleToken) {
/* 293 */                 ConfigNodeSingleToken curr = (ConfigNodeSingleToken)nodes.get(i);
/* 294 */                 if (curr.token() == Tokens.COMMA || Tokens.isIgnoredWhitespace(curr.token())) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 304 */                   i++; continue;
/*     */                 }  i--; break;
/*     */               }  i--;
/*     */             } 
/* 308 */           }  this.pathStack.pop();
/*     */           
/* 310 */           String key = path.first();
/* 311 */           Path remaining = path.remainder();
/*     */           
/* 313 */           if (remaining == null) {
/* 314 */             AbstractConfigValue existing = values.get(key);
/* 315 */             if (existing != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 321 */               if (this.flavor == ConfigSyntax.JSON) {
/* 322 */                 throw parseError("JSON does not allow duplicate fields: '" + key + "' was already seen at " + existing
/*     */ 
/*     */                     
/* 325 */                     .origin().description());
/*     */               }
/* 327 */               newValue = newValue.withFallback(existing);
/*     */             } 
/*     */             
/* 330 */             values.put(key, newValue);
/*     */           } else {
/* 332 */             if (this.flavor == ConfigSyntax.JSON) {
/* 333 */               throw new ConfigException.BugOrBroken("somehow got multi-element path in JSON mode");
/*     */             }
/*     */ 
/*     */             
/* 337 */             AbstractConfigObject obj = createValueUnderPath(remaining, newValue);
/*     */             
/* 339 */             AbstractConfigValue existing = values.get(key);
/* 340 */             if (existing != null) {
/* 341 */               obj = obj.withFallback(existing);
/*     */             }
/* 343 */             values.put(key, obj);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 348 */       return new SimpleConfigObject(objectOrigin, values);
/*     */     }
/*     */     
/*     */     private SimpleConfigList parseArray(ConfigNodeArray n) {
/* 352 */       this.arrayCount++;
/*     */       
/* 354 */       SimpleConfigOrigin arrayOrigin = lineOrigin();
/* 355 */       List<AbstractConfigValue> values = new ArrayList<>();
/*     */       
/* 357 */       boolean lastWasNewLine = false;
/* 358 */       List<String> comments = new ArrayList<>();
/*     */       
/* 360 */       AbstractConfigValue v = null;
/*     */       
/* 362 */       for (AbstractConfigNode node : n.children()) {
/* 363 */         if (node instanceof ConfigNodeComment) {
/* 364 */           comments.add(((ConfigNodeComment)node).commentText());
/* 365 */           lastWasNewLine = false; continue;
/* 366 */         }  if (node instanceof ConfigNodeSingleToken && Tokens.isNewline(((ConfigNodeSingleToken)node).token())) {
/* 367 */           this.lineNumber++;
/* 368 */           if (lastWasNewLine && v == null) {
/* 369 */             comments.clear();
/* 370 */           } else if (v != null) {
/* 371 */             values.add(v.withOrigin(v.origin().appendComments(new ArrayList<>(comments))));
/* 372 */             comments.clear();
/* 373 */             v = null;
/*     */           } 
/* 375 */           lastWasNewLine = true; continue;
/* 376 */         }  if (node instanceof AbstractConfigNodeValue) {
/* 377 */           lastWasNewLine = false;
/* 378 */           if (v != null) {
/* 379 */             values.add(v.withOrigin(v.origin().appendComments(new ArrayList<>(comments))));
/* 380 */             comments.clear();
/*     */           } 
/* 382 */           v = parseValue((AbstractConfigNodeValue)node, comments);
/*     */         } 
/*     */       } 
/*     */       
/* 386 */       if (v != null) {
/* 387 */         values.add(v.withOrigin(v.origin().appendComments(new ArrayList<>(comments))));
/*     */       }
/* 389 */       this.arrayCount--;
/* 390 */       return new SimpleConfigList(arrayOrigin, values);
/*     */     }
/*     */     
/*     */     AbstractConfigValue parse() {
/* 394 */       AbstractConfigValue result = null;
/* 395 */       ArrayList<String> comments = new ArrayList<>();
/* 396 */       boolean lastWasNewLine = false;
/* 397 */       for (AbstractConfigNode node : this.document.children()) {
/* 398 */         if (node instanceof ConfigNodeComment) {
/* 399 */           comments.add(((ConfigNodeComment)node).commentText());
/* 400 */           lastWasNewLine = false; continue;
/* 401 */         }  if (node instanceof ConfigNodeSingleToken) {
/* 402 */           Token t = ((ConfigNodeSingleToken)node).token();
/* 403 */           if (Tokens.isNewline(t)) {
/* 404 */             this.lineNumber++;
/* 405 */             if (lastWasNewLine && result == null) {
/* 406 */               comments.clear();
/* 407 */             } else if (result != null) {
/* 408 */               result = result.withOrigin(result.origin().appendComments(new ArrayList<>(comments)));
/* 409 */               comments.clear();
/*     */               break;
/*     */             } 
/* 412 */             lastWasNewLine = true;
/*     */           }  continue;
/* 414 */         }  if (node instanceof ConfigNodeComplexValue) {
/* 415 */           result = parseValue((ConfigNodeComplexValue)node, comments);
/* 416 */           lastWasNewLine = false;
/*     */         } 
/*     */       } 
/* 419 */       return result;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */