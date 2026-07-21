/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.net.MalformedURLException;
/*     */ import java.net.URL;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.EnumMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class SimpleConfigOrigin
/*     */   implements ConfigOrigin
/*     */ {
/*     */   private final String description;
/*     */   private final int lineNumber;
/*     */   private final int endLineNumber;
/*     */   private final OriginType originType;
/*     */   private final String urlOrNull;
/*     */   private final String resourceOrNull;
/*     */   private final List<String> commentsOrNull;
/*     */   static final String MERGE_OF_PREFIX = "merge of ";
/*     */   
/*     */   protected SimpleConfigOrigin(String description, int lineNumber, int endLineNumber, OriginType originType, String urlOrNull, String resourceOrNull, List<String> commentsOrNull) {
/*  36 */     if (description == null)
/*  37 */       throw new ConfigException.BugOrBroken("description may not be null"); 
/*  38 */     this.description = description;
/*  39 */     this.lineNumber = lineNumber;
/*  40 */     this.endLineNumber = endLineNumber;
/*  41 */     this.originType = originType;
/*  42 */     this.urlOrNull = urlOrNull;
/*  43 */     this.resourceOrNull = resourceOrNull;
/*  44 */     this.commentsOrNull = commentsOrNull;
/*     */   }
/*     */   
/*     */   static SimpleConfigOrigin newSimple(String description) {
/*  48 */     return new SimpleConfigOrigin(description, -1, -1, OriginType.GENERIC, null, null, null);
/*     */   }
/*     */   
/*     */   static SimpleConfigOrigin newFile(String filename) {
/*     */     String url;
/*     */     try {
/*  54 */       url = (new File(filename)).toURI().toURL().toExternalForm();
/*  55 */     } catch (MalformedURLException e) {
/*  56 */       url = null;
/*     */     } 
/*  58 */     return new SimpleConfigOrigin(filename, -1, -1, OriginType.FILE, url, null, null);
/*     */   }
/*     */   
/*     */   static SimpleConfigOrigin newURL(URL url) {
/*  62 */     String u = url.toExternalForm();
/*  63 */     return new SimpleConfigOrigin(u, -1, -1, OriginType.URL, u, null, null);
/*     */   }
/*     */   
/*     */   static SimpleConfigOrigin newResource(String resource, URL url) {
/*     */     String desc;
/*  68 */     if (url != null) {
/*  69 */       desc = resource + " @ " + url.toExternalForm();
/*     */     } else {
/*  71 */       desc = resource;
/*  72 */     }  return new SimpleConfigOrigin(desc, -1, -1, OriginType.RESOURCE, (url != null) ? url.toExternalForm() : null, resource, null);
/*     */   }
/*     */ 
/*     */   
/*     */   static SimpleConfigOrigin newResource(String resource) {
/*  77 */     return newResource(resource, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleConfigOrigin withLineNumber(int lineNumber) {
/*  82 */     if (lineNumber == this.lineNumber && lineNumber == this.endLineNumber) {
/*  83 */       return this;
/*     */     }
/*  85 */     return new SimpleConfigOrigin(this.description, lineNumber, lineNumber, this.originType, this.urlOrNull, this.resourceOrNull, this.commentsOrNull);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   SimpleConfigOrigin addURL(URL url) {
/*  91 */     return new SimpleConfigOrigin(this.description, this.lineNumber, this.endLineNumber, this.originType, (url != null) ? url
/*  92 */         .toExternalForm() : null, this.resourceOrNull, this.commentsOrNull);
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleConfigOrigin withComments(List<String> comments) {
/*  97 */     if (ConfigImplUtil.equalsHandlingNull(comments, this.commentsOrNull)) {
/*  98 */       return this;
/*     */     }
/* 100 */     return new SimpleConfigOrigin(this.description, this.lineNumber, this.endLineNumber, this.originType, this.urlOrNull, this.resourceOrNull, comments);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   SimpleConfigOrigin prependComments(List<String> comments) {
/* 106 */     if (ConfigImplUtil.equalsHandlingNull(comments, this.commentsOrNull) || comments == null)
/* 107 */       return this; 
/* 108 */     if (this.commentsOrNull == null) {
/* 109 */       return withComments(comments);
/*     */     }
/* 111 */     List<String> merged = new ArrayList<>(comments.size() + this.commentsOrNull.size());
/* 112 */     merged.addAll(comments);
/* 113 */     merged.addAll(this.commentsOrNull);
/* 114 */     return withComments(merged);
/*     */   }
/*     */ 
/*     */   
/*     */   SimpleConfigOrigin appendComments(List<String> comments) {
/* 119 */     if (ConfigImplUtil.equalsHandlingNull(comments, this.commentsOrNull) || comments == null)
/* 120 */       return this; 
/* 121 */     if (this.commentsOrNull == null) {
/* 122 */       return withComments(comments);
/*     */     }
/* 124 */     List<String> merged = new ArrayList<>(comments.size() + this.commentsOrNull.size());
/* 125 */     merged.addAll(this.commentsOrNull);
/* 126 */     merged.addAll(comments);
/* 127 */     return withComments(merged);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String description() {
/* 133 */     if (this.lineNumber < 0)
/* 134 */       return this.description; 
/* 135 */     if (this.endLineNumber == this.lineNumber) {
/* 136 */       return this.description + ": " + this.lineNumber;
/*     */     }
/* 138 */     return this.description + ": " + this.lineNumber + "-" + this.endLineNumber;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 144 */     if (other instanceof SimpleConfigOrigin) {
/* 145 */       SimpleConfigOrigin otherOrigin = (SimpleConfigOrigin)other;
/*     */       
/* 147 */       return (this.description.equals(otherOrigin.description) && this.lineNumber == otherOrigin.lineNumber && this.endLineNumber == otherOrigin.endLineNumber && this.originType == otherOrigin.originType && 
/*     */         
/* 149 */         ConfigImplUtil.equalsHandlingNull(this.urlOrNull, otherOrigin.urlOrNull) && 
/* 150 */         ConfigImplUtil.equalsHandlingNull(this.resourceOrNull, otherOrigin.resourceOrNull));
/*     */     } 
/* 152 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 158 */     int h = 41 * (41 + this.description.hashCode());
/* 159 */     h = 41 * (h + this.lineNumber);
/* 160 */     h = 41 * (h + this.endLineNumber);
/* 161 */     h = 41 * (h + this.originType.hashCode());
/* 162 */     if (this.urlOrNull != null)
/* 163 */       h = 41 * (h + this.urlOrNull.hashCode()); 
/* 164 */     if (this.resourceOrNull != null)
/* 165 */       h = 41 * (h + this.resourceOrNull.hashCode()); 
/* 166 */     return h;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 171 */     return "ConfigOrigin(" + this.description + ")";
/*     */   }
/*     */ 
/*     */   
/*     */   public String filename() {
/* 176 */     if (this.originType == OriginType.FILE)
/* 177 */       return this.description; 
/* 178 */     if (this.urlOrNull != null) {
/*     */       URL url;
/*     */       try {
/* 181 */         url = new URL(this.urlOrNull);
/* 182 */       } catch (MalformedURLException e) {
/* 183 */         return null;
/*     */       } 
/* 185 */       if (url.getProtocol().equals("file")) {
/* 186 */         return url.getFile();
/*     */       }
/* 188 */       return null;
/*     */     } 
/*     */     
/* 191 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public URL url() {
/* 197 */     if (this.urlOrNull == null) {
/* 198 */       return null;
/*     */     }
/*     */     try {
/* 201 */       return new URL(this.urlOrNull);
/* 202 */     } catch (MalformedURLException e) {
/* 203 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String resource() {
/* 210 */     return this.resourceOrNull;
/*     */   }
/*     */ 
/*     */   
/*     */   public int lineNumber() {
/* 215 */     return this.lineNumber;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<String> comments() {
/* 220 */     if (this.commentsOrNull != null) {
/* 221 */       return Collections.unmodifiableList(this.commentsOrNull);
/*     */     }
/* 223 */     return Collections.emptyList();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static SimpleConfigOrigin mergeTwo(SimpleConfigOrigin a, SimpleConfigOrigin b) {
/*     */     String mergedDesc;
/*     */     int mergedStartLine, mergedEndLine;
/*     */     List<String> mergedComments;
/*     */     OriginType mergedType;
/*     */     String mergedURL, mergedResource;
/* 236 */     if (a.originType == b.originType) {
/* 237 */       mergedType = a.originType;
/*     */     } else {
/* 239 */       mergedType = OriginType.GENERIC;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 244 */     String aDesc = a.description;
/* 245 */     String bDesc = b.description;
/* 246 */     if (aDesc.startsWith("merge of "))
/* 247 */       aDesc = aDesc.substring("merge of ".length()); 
/* 248 */     if (bDesc.startsWith("merge of ")) {
/* 249 */       bDesc = bDesc.substring("merge of ".length());
/*     */     }
/* 251 */     if (aDesc.equals(bDesc)) {
/* 252 */       mergedDesc = aDesc;
/*     */       
/* 254 */       if (a.lineNumber < 0) {
/* 255 */         mergedStartLine = b.lineNumber;
/* 256 */       } else if (b.lineNumber < 0) {
/* 257 */         mergedStartLine = a.lineNumber;
/*     */       } else {
/* 259 */         mergedStartLine = Math.min(a.lineNumber, b.lineNumber);
/*     */       } 
/* 261 */       mergedEndLine = Math.max(a.endLineNumber, b.endLineNumber);
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */       
/* 269 */       String aFull = a.description();
/* 270 */       String bFull = b.description();
/* 271 */       if (aFull.startsWith("merge of "))
/* 272 */         aFull = aFull.substring("merge of ".length()); 
/* 273 */       if (bFull.startsWith("merge of ")) {
/* 274 */         bFull = bFull.substring("merge of ".length());
/*     */       }
/* 276 */       mergedDesc = "merge of " + aFull + "," + bFull;
/*     */       
/* 278 */       mergedStartLine = -1;
/* 279 */       mergedEndLine = -1;
/*     */     } 
/*     */ 
/*     */     
/* 283 */     if (ConfigImplUtil.equalsHandlingNull(a.urlOrNull, b.urlOrNull)) {
/* 284 */       mergedURL = a.urlOrNull;
/*     */     } else {
/* 286 */       mergedURL = null;
/*     */     } 
/*     */ 
/*     */     
/* 290 */     if (ConfigImplUtil.equalsHandlingNull(a.resourceOrNull, b.resourceOrNull)) {
/* 291 */       mergedResource = a.resourceOrNull;
/*     */     } else {
/* 293 */       mergedResource = null;
/*     */     } 
/*     */     
/* 296 */     if (ConfigImplUtil.equalsHandlingNull(a.commentsOrNull, b.commentsOrNull)) {
/* 297 */       mergedComments = a.commentsOrNull;
/*     */     } else {
/* 299 */       mergedComments = new ArrayList<>();
/* 300 */       if (a.commentsOrNull != null)
/* 301 */         mergedComments.addAll(a.commentsOrNull); 
/* 302 */       if (b.commentsOrNull != null) {
/* 303 */         mergedComments.addAll(b.commentsOrNull);
/*     */       }
/*     */     } 
/* 306 */     return new SimpleConfigOrigin(mergedDesc, mergedStartLine, mergedEndLine, mergedType, mergedURL, mergedResource, mergedComments);
/*     */   }
/*     */ 
/*     */   
/*     */   private static int similarity(SimpleConfigOrigin a, SimpleConfigOrigin b) {
/* 311 */     int count = 0;
/*     */     
/* 313 */     if (a.originType == b.originType) {
/* 314 */       count++;
/*     */     }
/* 316 */     if (a.description.equals(b.description)) {
/* 317 */       count++;
/*     */ 
/*     */ 
/*     */       
/* 321 */       if (a.lineNumber == b.lineNumber)
/* 322 */         count++; 
/* 323 */       if (a.endLineNumber == b.endLineNumber)
/* 324 */         count++; 
/* 325 */       if (ConfigImplUtil.equalsHandlingNull(a.urlOrNull, b.urlOrNull))
/* 326 */         count++; 
/* 327 */       if (ConfigImplUtil.equalsHandlingNull(a.resourceOrNull, b.resourceOrNull)) {
/* 328 */         count++;
/*     */       }
/*     */     } 
/* 331 */     return count;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static SimpleConfigOrigin mergeThree(SimpleConfigOrigin a, SimpleConfigOrigin b, SimpleConfigOrigin c) {
/* 339 */     if (similarity(a, b) >= similarity(b, c)) {
/* 340 */       return mergeTwo(mergeTwo(a, b), c);
/*     */     }
/* 342 */     return mergeTwo(a, mergeTwo(b, c));
/*     */   }
/*     */ 
/*     */   
/*     */   static ConfigOrigin mergeOrigins(ConfigOrigin a, ConfigOrigin b) {
/* 347 */     return mergeTwo((SimpleConfigOrigin)a, (SimpleConfigOrigin)b);
/*     */   }
/*     */   
/*     */   static ConfigOrigin mergeOrigins(List<? extends AbstractConfigValue> stack) {
/* 351 */     List<ConfigOrigin> origins = new ArrayList<>(stack.size());
/* 352 */     for (AbstractConfigValue v : stack) {
/* 353 */       origins.add(v.origin());
/*     */     }
/* 355 */     return mergeOrigins(origins);
/*     */   }
/*     */   
/*     */   static ConfigOrigin mergeOrigins(Collection<? extends ConfigOrigin> stack) {
/* 359 */     if (stack.isEmpty())
/* 360 */       throw new ConfigException.BugOrBroken("can't merge empty list of origins"); 
/* 361 */     if (stack.size() == 1)
/* 362 */       return stack.iterator().next(); 
/* 363 */     if (stack.size() == 2) {
/* 364 */       Iterator<? extends ConfigOrigin> i = stack.iterator();
/* 365 */       return mergeTwo((SimpleConfigOrigin)i.next(), (SimpleConfigOrigin)i.next());
/*     */     } 
/* 367 */     List<SimpleConfigOrigin> remaining = new ArrayList<>(stack.size());
/* 368 */     for (ConfigOrigin o : stack) {
/* 369 */       remaining.add((SimpleConfigOrigin)o);
/*     */     }
/* 371 */     while (remaining.size() > 2) {
/* 372 */       SimpleConfigOrigin c = remaining.get(remaining.size() - 1);
/* 373 */       remaining.remove(remaining.size() - 1);
/* 374 */       SimpleConfigOrigin b = remaining.get(remaining.size() - 1);
/* 375 */       remaining.remove(remaining.size() - 1);
/* 376 */       SimpleConfigOrigin a = remaining.get(remaining.size() - 1);
/* 377 */       remaining.remove(remaining.size() - 1);
/*     */       
/* 379 */       SimpleConfigOrigin merged = mergeThree(a, b, c);
/*     */       
/* 381 */       remaining.add(merged);
/*     */     } 
/*     */ 
/*     */     
/* 385 */     return mergeOrigins((Collection)remaining);
/*     */   }
/*     */ 
/*     */   
/*     */   Map<SerializedConfigValue.SerializedField, Object> toFields() {
/* 390 */     Map<SerializedConfigValue.SerializedField, Object> m = new EnumMap<>(SerializedConfigValue.SerializedField.class);
/*     */     
/* 392 */     m.put(SerializedConfigValue.SerializedField.ORIGIN_DESCRIPTION, this.description);
/*     */     
/* 394 */     if (this.lineNumber >= 0)
/* 395 */       m.put(SerializedConfigValue.SerializedField.ORIGIN_LINE_NUMBER, Integer.valueOf(this.lineNumber)); 
/* 396 */     if (this.endLineNumber >= 0) {
/* 397 */       m.put(SerializedConfigValue.SerializedField.ORIGIN_END_LINE_NUMBER, Integer.valueOf(this.endLineNumber));
/*     */     }
/* 399 */     m.put(SerializedConfigValue.SerializedField.ORIGIN_TYPE, Integer.valueOf(this.originType.ordinal()));
/*     */     
/* 401 */     if (this.urlOrNull != null)
/* 402 */       m.put(SerializedConfigValue.SerializedField.ORIGIN_URL, this.urlOrNull); 
/* 403 */     if (this.resourceOrNull != null)
/* 404 */       m.put(SerializedConfigValue.SerializedField.ORIGIN_RESOURCE, this.resourceOrNull); 
/* 405 */     if (this.commentsOrNull != null) {
/* 406 */       m.put(SerializedConfigValue.SerializedField.ORIGIN_COMMENTS, this.commentsOrNull);
/*     */     }
/* 408 */     return m;
/*     */   }
/*     */   
/*     */   Map<SerializedConfigValue.SerializedField, Object> toFieldsDelta(SimpleConfigOrigin baseOrigin) {
/*     */     Map<SerializedConfigValue.SerializedField, Object> baseFields;
/* 413 */     if (baseOrigin != null) {
/* 414 */       baseFields = baseOrigin.toFields();
/*     */     } else {
/* 416 */       baseFields = Collections.emptyMap();
/* 417 */     }  return fieldsDelta(baseFields, toFields());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Map<SerializedConfigValue.SerializedField, Object> fieldsDelta(Map<SerializedConfigValue.SerializedField, Object> base, Map<SerializedConfigValue.SerializedField, Object> child) {
/* 426 */     Map<SerializedConfigValue.SerializedField, Object> m = new EnumMap<>(child);
/*     */     
/* 428 */     for (Map.Entry<SerializedConfigValue.SerializedField, Object> baseEntry : base.entrySet()) {
/* 429 */       SerializedConfigValue.SerializedField f = baseEntry.getKey();
/* 430 */       if (m.containsKey(f) && ConfigImplUtil.equalsHandlingNull(baseEntry.getValue(), m.get(f))) {
/*     */         
/* 432 */         m.remove(f); continue;
/* 433 */       }  if (!m.containsKey(f))
/*     */       {
/* 435 */         switch (f) {
/*     */           case ORIGIN_DESCRIPTION:
/* 437 */             throw new ConfigException.BugOrBroken("origin missing description field? " + child);
/*     */           case ORIGIN_LINE_NUMBER:
/* 439 */             m.put(SerializedConfigValue.SerializedField.ORIGIN_LINE_NUMBER, Integer.valueOf(-1));
/*     */           
/*     */           case ORIGIN_END_LINE_NUMBER:
/* 442 */             m.put(SerializedConfigValue.SerializedField.ORIGIN_END_LINE_NUMBER, Integer.valueOf(-1));
/*     */           
/*     */           case ORIGIN_TYPE:
/* 445 */             throw new ConfigException.BugOrBroken("should always be an ORIGIN_TYPE field");
/*     */           case ORIGIN_URL:
/* 447 */             m.put(SerializedConfigValue.SerializedField.ORIGIN_NULL_URL, "");
/*     */           
/*     */           case ORIGIN_RESOURCE:
/* 450 */             m.put(SerializedConfigValue.SerializedField.ORIGIN_NULL_RESOURCE, "");
/*     */           
/*     */           case ORIGIN_COMMENTS:
/* 453 */             m.put(SerializedConfigValue.SerializedField.ORIGIN_NULL_COMMENTS, "");
/*     */           
/*     */           case ORIGIN_NULL_URL:
/*     */           case ORIGIN_NULL_RESOURCE:
/*     */           case ORIGIN_NULL_COMMENTS:
/* 458 */             throw new ConfigException.BugOrBroken("computing delta, base object should not contain " + f + " " + base);
/*     */           
/*     */           case END_MARKER:
/*     */           case ROOT_VALUE:
/*     */           case ROOT_WAS_CONFIG:
/*     */           case UNKNOWN:
/*     */           case VALUE_DATA:
/*     */           case VALUE_ORIGIN:
/* 466 */             throw new ConfigException.BugOrBroken("should not appear here: " + f);
/*     */         } 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */     } 
/* 473 */     return m;
/*     */   }
/*     */ 
/*     */   
/*     */   static SimpleConfigOrigin fromFields(Map<SerializedConfigValue.SerializedField, Object> m) throws IOException {
/* 478 */     if (m.isEmpty()) {
/* 479 */       return null;
/*     */     }
/* 481 */     String description = (String)m.get(SerializedConfigValue.SerializedField.ORIGIN_DESCRIPTION);
/* 482 */     Integer lineNumber = (Integer)m.get(SerializedConfigValue.SerializedField.ORIGIN_LINE_NUMBER);
/* 483 */     Integer endLineNumber = (Integer)m.get(SerializedConfigValue.SerializedField.ORIGIN_END_LINE_NUMBER);
/* 484 */     Number originTypeOrdinal = (Number)m.get(SerializedConfigValue.SerializedField.ORIGIN_TYPE);
/* 485 */     if (originTypeOrdinal == null)
/* 486 */       throw new IOException("Missing ORIGIN_TYPE field"); 
/* 487 */     OriginType originType = OriginType.values()[originTypeOrdinal.byteValue()];
/* 488 */     String urlOrNull = (String)m.get(SerializedConfigValue.SerializedField.ORIGIN_URL);
/* 489 */     String resourceOrNull = (String)m.get(SerializedConfigValue.SerializedField.ORIGIN_RESOURCE);
/*     */     
/* 491 */     List<String> commentsOrNull = (List<String>)m.get(SerializedConfigValue.SerializedField.ORIGIN_COMMENTS);
/*     */ 
/*     */     
/* 494 */     if (originType == OriginType.RESOURCE && resourceOrNull == null) {
/* 495 */       resourceOrNull = description;
/*     */     }
/* 497 */     return new SimpleConfigOrigin(description, (lineNumber != null) ? lineNumber.intValue() : -1, (endLineNumber != null) ? endLineNumber
/* 498 */         .intValue() : -1, originType, urlOrNull, resourceOrNull, commentsOrNull);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static Map<SerializedConfigValue.SerializedField, Object> applyFieldsDelta(Map<SerializedConfigValue.SerializedField, Object> base, Map<SerializedConfigValue.SerializedField, Object> delta) throws IOException {
/* 504 */     Map<SerializedConfigValue.SerializedField, Object> m = new EnumMap<>(delta);
/*     */     
/* 506 */     for (Map.Entry<SerializedConfigValue.SerializedField, Object> baseEntry : base.entrySet()) {
/* 507 */       SerializedConfigValue.SerializedField f = baseEntry.getKey();
/* 508 */       if (delta.containsKey(f)) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 514 */       switch (f) {
/*     */         case ORIGIN_DESCRIPTION:
/* 516 */           m.put(f, base.get(f));
/*     */         
/*     */         case ORIGIN_URL:
/* 519 */           if (delta.containsKey(SerializedConfigValue.SerializedField.ORIGIN_NULL_URL)) {
/* 520 */             m.remove(SerializedConfigValue.SerializedField.ORIGIN_NULL_URL); continue;
/*     */           } 
/* 522 */           m.put(f, base.get(f));
/*     */ 
/*     */         
/*     */         case ORIGIN_RESOURCE:
/* 526 */           if (delta.containsKey(SerializedConfigValue.SerializedField.ORIGIN_NULL_RESOURCE)) {
/* 527 */             m.remove(SerializedConfigValue.SerializedField.ORIGIN_NULL_RESOURCE); continue;
/*     */           } 
/* 529 */           m.put(f, base.get(f));
/*     */ 
/*     */         
/*     */         case ORIGIN_COMMENTS:
/* 533 */           if (delta.containsKey(SerializedConfigValue.SerializedField.ORIGIN_NULL_COMMENTS)) {
/* 534 */             m.remove(SerializedConfigValue.SerializedField.ORIGIN_NULL_COMMENTS); continue;
/*     */           } 
/* 536 */           m.put(f, base.get(f));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         case ORIGIN_NULL_URL:
/*     */         case ORIGIN_NULL_RESOURCE:
/*     */         case ORIGIN_NULL_COMMENTS:
/* 544 */           throw new ConfigException.BugOrBroken("applying fields, base object should not contain " + f + " " + base);
/*     */         
/*     */         case ORIGIN_LINE_NUMBER:
/*     */         case ORIGIN_END_LINE_NUMBER:
/*     */         case ORIGIN_TYPE:
/* 549 */           m.put(f, base.get(f));
/*     */ 
/*     */         
/*     */         case END_MARKER:
/*     */         case ROOT_VALUE:
/*     */         case ROOT_WAS_CONFIG:
/*     */         case UNKNOWN:
/*     */         case VALUE_DATA:
/*     */         case VALUE_ORIGIN:
/* 558 */           throw new ConfigException.BugOrBroken("should not appear here: " + f);
/*     */       } 
/*     */     
/*     */     } 
/* 562 */     return m;
/*     */   }
/*     */ 
/*     */   
/*     */   static SimpleConfigOrigin fromBase(SimpleConfigOrigin baseOrigin, Map<SerializedConfigValue.SerializedField, Object> delta) throws IOException {
/*     */     Map<SerializedConfigValue.SerializedField, Object> baseFields;
/* 568 */     if (baseOrigin != null) {
/* 569 */       baseFields = baseOrigin.toFields();
/*     */     } else {
/* 571 */       baseFields = Collections.emptyMap();
/* 572 */     }  Map<SerializedConfigValue.SerializedField, Object> fields = applyFieldsDelta(baseFields, delta);
/* 573 */     return fromFields(fields);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\SimpleConfigOrigin.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */