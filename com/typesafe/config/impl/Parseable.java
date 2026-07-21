/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigIncludeContext;
/*     */ import com.typesafe.config.ConfigObject;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigParseOptions;
/*     */ import com.typesafe.config.ConfigParseable;
/*     */ import com.typesafe.config.ConfigSyntax;
/*     */ import com.typesafe.config.ConfigValue;
/*     */ import com.typesafe.config.parser.ConfigDocument;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.FilterReader;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.Reader;
/*     */ import java.io.StringReader;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.net.MalformedURLException;
/*     */ import java.net.URI;
/*     */ import java.net.URISyntaxException;
/*     */ import java.net.URL;
/*     */ import java.net.URLConnection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Enumeration;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.Properties;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class Parseable
/*     */   implements ConfigParseable
/*     */ {
/*     */   private ConfigIncludeContext includeContext;
/*     */   private ConfigParseOptions initialOptions;
/*     */   private ConfigOrigin initialOrigin;
/*     */   
/*  48 */   private static final ThreadLocal<LinkedList<Parseable>> parseStack = new ThreadLocal<LinkedList<Parseable>>()
/*     */     {
/*     */       protected LinkedList<Parseable> initialValue() {
/*  51 */         return new LinkedList<>();
/*     */       }
/*     */     };
/*     */   
/*     */   private static final int MAX_INCLUDE_DEPTH = 50;
/*     */   private static final String jsonContentType = "application/json";
/*     */   private static final String propertiesContentType = "text/x-java-properties";
/*     */   private static final String hoconContentType = "application/hocon";
/*     */   
/*     */   private ConfigParseOptions fixupOptions(ConfigParseOptions baseOptions) {
/*  61 */     ConfigSyntax syntax = baseOptions.getSyntax();
/*  62 */     if (syntax == null) {
/*  63 */       syntax = guessSyntax();
/*     */     }
/*  65 */     if (syntax == null) {
/*  66 */       syntax = ConfigSyntax.CONF;
/*     */     }
/*  68 */     ConfigParseOptions modified = baseOptions.setSyntax(syntax);
/*     */ 
/*     */     
/*  71 */     modified = modified.appendIncluder(ConfigImpl.defaultIncluder());
/*     */     
/*  73 */     modified = modified.setIncluder(SimpleIncluder.makeFull(modified.getIncluder()));
/*     */     
/*  75 */     return modified;
/*     */   }
/*     */   
/*     */   protected void postConstruct(ConfigParseOptions baseOptions) {
/*  79 */     this.initialOptions = fixupOptions(baseOptions);
/*     */     
/*  81 */     this.includeContext = new SimpleIncludeContext(this);
/*     */     
/*  83 */     if (this.initialOptions.getOriginDescription() != null) {
/*  84 */       this.initialOrigin = SimpleConfigOrigin.newSimple(this.initialOptions.getOriginDescription());
/*     */     } else {
/*  86 */       this.initialOrigin = createOrigin();
/*     */     } 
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
/*     */   protected Reader reader(ConfigParseOptions options) throws IOException {
/*  99 */     return reader();
/*     */   }
/*     */   
/*     */   protected static void trace(String message) {
/* 103 */     if (ConfigImpl.traceLoadsEnabled()) {
/* 104 */       ConfigImpl.trace(message);
/*     */     }
/*     */   }
/*     */   
/*     */   ConfigSyntax guessSyntax() {
/* 109 */     return null;
/*     */   }
/*     */   
/*     */   ConfigSyntax contentType() {
/* 113 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ConfigParseable relativeTo(String filename) {
/* 121 */     String resource = filename;
/* 122 */     if (filename.startsWith("/"))
/* 123 */       resource = filename.substring(1); 
/* 124 */     return newResources(resource, options().setOriginDescription(null));
/*     */   }
/*     */   
/*     */   ConfigIncludeContext includeContext() {
/* 128 */     return this.includeContext;
/*     */   }
/*     */   
/*     */   static AbstractConfigObject forceParsedToObject(ConfigValue value) {
/* 132 */     if (value instanceof AbstractConfigObject) {
/* 133 */       return (AbstractConfigObject)value;
/*     */     }
/* 135 */     throw new ConfigException.WrongType(value.origin(), "", "object at file root", value
/* 136 */         .valueType().name());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigObject parse(ConfigParseOptions baseOptions) {
/* 143 */     LinkedList<Parseable> stack = parseStack.get();
/* 144 */     if (stack.size() >= 50) {
/* 145 */       throw new ConfigException.Parse(this.initialOrigin, "include statements nested more than 50 times, you probably have a cycle in your includes. Trace: " + stack);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 150 */     stack.addFirst(this);
/*     */     try {
/* 152 */       return forceParsedToObject(parseValue(baseOptions));
/*     */     } finally {
/* 154 */       stack.removeFirst();
/* 155 */       if (stack.isEmpty()) {
/* 156 */         parseStack.remove();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final AbstractConfigValue parseValue(ConfigParseOptions baseOptions) {
/*     */     ConfigOrigin origin;
/* 166 */     ConfigParseOptions options = fixupOptions(baseOptions);
/*     */ 
/*     */ 
/*     */     
/* 170 */     if (options.getOriginDescription() != null) {
/* 171 */       origin = SimpleConfigOrigin.newSimple(options.getOriginDescription());
/*     */     } else {
/* 173 */       origin = this.initialOrigin;
/* 174 */     }  return parseValue(origin, options);
/*     */   }
/*     */ 
/*     */   
/*     */   private final AbstractConfigValue parseValue(ConfigOrigin origin, ConfigParseOptions finalOptions) {
/*     */     try {
/* 180 */       return rawParseValue(origin, finalOptions);
/* 181 */     } catch (IOException e) {
/* 182 */       if (finalOptions.getAllowMissing()) {
/* 183 */         trace(e.getMessage() + ". Allowing Missing File, this can be turned off by setting ConfigParseOptions.allowMissing = false");
/*     */         
/* 185 */         return SimpleConfigObject.emptyMissing(origin);
/*     */       } 
/* 187 */       trace("exception loading " + origin.description() + ": " + e.getClass().getName() + ": " + e
/* 188 */           .getMessage());
/* 189 */       throw new ConfigException.IO(origin, e
/* 190 */           .getClass().getName() + ": " + e.getMessage(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final ConfigDocument parseDocument(ConfigParseOptions baseOptions) {
/*     */     ConfigOrigin origin;
/* 200 */     ConfigParseOptions options = fixupOptions(baseOptions);
/*     */ 
/*     */ 
/*     */     
/* 204 */     if (options.getOriginDescription() != null) {
/* 205 */       origin = SimpleConfigOrigin.newSimple(options.getOriginDescription());
/*     */     } else {
/* 207 */       origin = this.initialOrigin;
/* 208 */     }  return parseDocument(origin, options);
/*     */   }
/*     */ 
/*     */   
/*     */   private final ConfigDocument parseDocument(ConfigOrigin origin, ConfigParseOptions finalOptions) {
/*     */     try {
/* 214 */       return rawParseDocument(origin, finalOptions);
/* 215 */     } catch (IOException e) {
/* 216 */       if (finalOptions.getAllowMissing()) {
/* 217 */         ArrayList<AbstractConfigNode> children = new ArrayList<>();
/* 218 */         children.add(new ConfigNodeObject(new ArrayList<>()));
/* 219 */         return new SimpleConfigDocument(new ConfigNodeRoot(children, origin), finalOptions);
/*     */       } 
/* 221 */       trace("exception loading " + origin.description() + ": " + e.getClass().getName() + ": " + e
/* 222 */           .getMessage());
/* 223 */       throw new ConfigException.IO(origin, e
/* 224 */           .getClass().getName() + ": " + e.getMessage(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected AbstractConfigValue rawParseValue(ConfigOrigin origin, ConfigParseOptions finalOptions) throws IOException {
/*     */     ConfigParseOptions optionsWithContentType;
/* 233 */     Reader reader = reader(finalOptions);
/*     */ 
/*     */     
/* 236 */     ConfigSyntax contentType = contentType();
/*     */ 
/*     */     
/* 239 */     if (contentType != null) {
/* 240 */       if (ConfigImpl.traceLoadsEnabled() && finalOptions.getSyntax() != null) {
/* 241 */         trace("Overriding syntax " + finalOptions.getSyntax() + " with Content-Type which specified " + contentType);
/*     */       }
/*     */       
/* 244 */       optionsWithContentType = finalOptions.setSyntax(contentType);
/*     */     } else {
/* 246 */       optionsWithContentType = finalOptions;
/*     */     } 
/*     */     
/*     */     try {
/* 250 */       return rawParseValue(reader, origin, optionsWithContentType);
/*     */     } finally {
/* 252 */       reader.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private AbstractConfigValue rawParseValue(Reader reader, ConfigOrigin origin, ConfigParseOptions finalOptions) throws IOException {
/* 258 */     if (finalOptions.getSyntax() == ConfigSyntax.PROPERTIES) {
/* 259 */       return PropertiesParser.parse(reader, origin);
/*     */     }
/* 261 */     Iterator<Token> tokens = Tokenizer.tokenize(origin, reader, finalOptions.getSyntax());
/* 262 */     ConfigNodeRoot document = ConfigDocumentParser.parse(tokens, origin, finalOptions);
/* 263 */     return ConfigParser.parse(document, origin, finalOptions, includeContext());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ConfigDocument rawParseDocument(ConfigOrigin origin, ConfigParseOptions finalOptions) throws IOException {
/*     */     ConfigParseOptions optionsWithContentType;
/* 271 */     Reader reader = reader(finalOptions);
/*     */ 
/*     */     
/* 274 */     ConfigSyntax contentType = contentType();
/*     */ 
/*     */     
/* 277 */     if (contentType != null) {
/* 278 */       if (ConfigImpl.traceLoadsEnabled() && finalOptions.getSyntax() != null) {
/* 279 */         trace("Overriding syntax " + finalOptions.getSyntax() + " with Content-Type which specified " + contentType);
/*     */       }
/*     */       
/* 282 */       optionsWithContentType = finalOptions.setSyntax(contentType);
/*     */     } else {
/* 284 */       optionsWithContentType = finalOptions;
/*     */     } 
/*     */     
/*     */     try {
/* 288 */       return rawParseDocument(reader, origin, optionsWithContentType);
/*     */     } finally {
/* 290 */       reader.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private ConfigDocument rawParseDocument(Reader reader, ConfigOrigin origin, ConfigParseOptions finalOptions) throws IOException {
/* 296 */     Iterator<Token> tokens = Tokenizer.tokenize(origin, reader, finalOptions.getSyntax());
/* 297 */     return new SimpleConfigDocument(ConfigDocumentParser.parse(tokens, origin, finalOptions), finalOptions);
/*     */   }
/*     */   
/*     */   public ConfigObject parse() {
/* 301 */     return forceParsedToObject(parseValue(options()));
/*     */   }
/*     */   
/*     */   public ConfigDocument parseConfigDocument() {
/* 305 */     return parseDocument(options());
/*     */   }
/*     */   
/*     */   AbstractConfigValue parseValue() {
/* 309 */     return parseValue(options());
/*     */   }
/*     */ 
/*     */   
/*     */   public final ConfigOrigin origin() {
/* 314 */     return this.initialOrigin;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigParseOptions options() {
/* 321 */     return this.initialOptions;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 326 */     return getClass().getSimpleName();
/*     */   }
/*     */   
/*     */   private static Reader readerFromStream(InputStream input) {
/* 330 */     return readerFromStream(input, "UTF-8");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Reader readerFromStream(InputStream input, String encoding) {
/*     */     try {
/* 339 */       Reader reader = new InputStreamReader(input, encoding);
/* 340 */       return new BufferedReader(reader);
/* 341 */     } catch (UnsupportedEncodingException e) {
/* 342 */       throw new ConfigException.BugOrBroken("Java runtime does not support UTF-8", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Reader doNotClose(Reader input) {
/* 347 */     return new FilterReader(input)
/*     */       {
/*     */         public void close() {}
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static URL relativeTo(URL url, String filename) {
/* 357 */     if ((new File(filename)).isAbsolute()) {
/* 358 */       return null;
/*     */     }
/*     */     try {
/* 361 */       URI siblingURI = url.toURI();
/* 362 */       URI relative = new URI(filename);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 368 */       URL resolved = siblingURI.resolve(relative).toURL();
/*     */       
/* 370 */       return resolved;
/* 371 */     } catch (MalformedURLException e) {
/* 372 */       return null;
/* 373 */     } catch (URISyntaxException e) {
/* 374 */       return null;
/* 375 */     } catch (IllegalArgumentException e) {
/* 376 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   static File relativeTo(File file, String filename) {
/* 381 */     File child = new File(filename);
/*     */     
/* 383 */     if (child.isAbsolute()) {
/* 384 */       return null;
/*     */     }
/* 386 */     File parent = file.getParentFile();
/*     */     
/* 388 */     if (parent == null) {
/* 389 */       return null;
/*     */     }
/* 391 */     return new File(parent, filename);
/*     */   }
/*     */   
/*     */   private static final class ParseableNotFound
/*     */     extends Parseable
/*     */   {
/*     */     private final String what;
/*     */     private final String message;
/*     */     
/*     */     ParseableNotFound(String what, String message, ConfigParseOptions options) {
/* 401 */       this.what = what;
/* 402 */       this.message = message;
/* 403 */       postConstruct(options);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Reader reader() throws IOException {
/* 408 */       throw new FileNotFoundException(this.message);
/*     */     }
/*     */ 
/*     */     
/*     */     protected ConfigOrigin createOrigin() {
/* 413 */       return SimpleConfigOrigin.newSimple(this.what);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static Parseable newNotFound(String whatNotFound, String message, ConfigParseOptions options) {
/* 419 */     return new ParseableNotFound(whatNotFound, message, options);
/*     */   }
/*     */   
/*     */   private static final class ParseableReader extends Parseable {
/*     */     private final Reader reader;
/*     */     
/*     */     ParseableReader(Reader reader, ConfigParseOptions options) {
/* 426 */       this.reader = reader;
/* 427 */       postConstruct(options);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Reader reader() {
/* 432 */       if (ConfigImpl.traceLoadsEnabled())
/* 433 */         trace("Loading config from reader " + this.reader); 
/* 434 */       return this.reader;
/*     */     }
/*     */ 
/*     */     
/*     */     protected ConfigOrigin createOrigin() {
/* 439 */       return SimpleConfigOrigin.newSimple("Reader");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Parseable newReader(Reader reader, ConfigParseOptions options) {
/* 447 */     return new ParseableReader(doNotClose(reader), options);
/*     */   }
/*     */   
/*     */   private static final class ParseableString extends Parseable {
/*     */     private final String input;
/*     */     
/*     */     ParseableString(String input, ConfigParseOptions options) {
/* 454 */       this.input = input;
/* 455 */       postConstruct(options);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Reader reader() {
/* 460 */       if (ConfigImpl.traceLoadsEnabled())
/* 461 */         trace("Loading config from a String " + this.input); 
/* 462 */       return new StringReader(this.input);
/*     */     }
/*     */ 
/*     */     
/*     */     protected ConfigOrigin createOrigin() {
/* 467 */       return SimpleConfigOrigin.newSimple("String");
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 472 */       return getClass().getSimpleName() + "(" + this.input + ")";
/*     */     }
/*     */   }
/*     */   
/*     */   public static Parseable newString(String input, ConfigParseOptions options) {
/* 477 */     return new ParseableString(input, options);
/*     */   }
/*     */ 
/*     */   
/*     */   private static class ParseableURL
/*     */     extends Parseable
/*     */   {
/*     */     protected final URL input;
/*     */     
/* 486 */     private String contentType = null;
/*     */     
/*     */     protected ParseableURL(URL input) {
/* 489 */       this.input = input;
/*     */     }
/*     */ 
/*     */     
/*     */     ParseableURL(URL input, ConfigParseOptions options) {
/* 494 */       this(input);
/* 495 */       postConstruct(options);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Reader reader() throws IOException {
/* 500 */       throw new ConfigException.BugOrBroken("reader() without options should not be called on ParseableURL");
/*     */     }
/*     */     
/*     */     private static String acceptContentType(ConfigParseOptions options) {
/* 504 */       if (options.getSyntax() == null) {
/* 505 */         return null;
/*     */       }
/* 507 */       switch (options.getSyntax()) {
/*     */         case JSON:
/* 509 */           return "application/json";
/*     */         case CONF:
/* 511 */           return "application/hocon";
/*     */         case PROPERTIES:
/* 513 */           return "text/x-java-properties";
/*     */       } 
/*     */ 
/*     */       
/* 517 */       return null;
/*     */     }
/*     */ 
/*     */     
/*     */     protected Reader reader(ConfigParseOptions options) throws IOException {
/*     */       try {
/* 523 */         if (ConfigImpl.traceLoadsEnabled())
/* 524 */           trace("Loading config from a URL: " + this.input.toExternalForm()); 
/* 525 */         URLConnection connection = this.input.openConnection();
/*     */ 
/*     */         
/* 528 */         String acceptContent = acceptContentType(options);
/* 529 */         if (acceptContent != null) {
/* 530 */           connection.setRequestProperty("Accept", acceptContent);
/*     */         }
/*     */         
/* 533 */         connection.connect();
/*     */ 
/*     */         
/* 536 */         this.contentType = connection.getContentType();
/* 537 */         if (this.contentType != null) {
/* 538 */           if (ConfigImpl.traceLoadsEnabled())
/* 539 */             trace("URL sets Content-Type: '" + this.contentType + "'"); 
/* 540 */           this.contentType = this.contentType.trim();
/* 541 */           int semi = this.contentType.indexOf(';');
/* 542 */           if (semi >= 0) {
/* 543 */             this.contentType = this.contentType.substring(0, semi);
/*     */           }
/*     */         } 
/* 546 */         InputStream stream = connection.getInputStream();
/*     */         
/* 548 */         return Parseable.readerFromStream(stream);
/* 549 */       } catch (FileNotFoundException fnf) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 558 */         throw fnf;
/* 559 */       } catch (IOException e) {
/* 560 */         throw new ConfigException.BugOrBroken("Cannot load config from URL: " + this.input.toExternalForm(), e);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     ConfigSyntax guessSyntax() {
/* 566 */       return ConfigImplUtil.syntaxFromExtension(this.input.getPath());
/*     */     }
/*     */ 
/*     */     
/*     */     ConfigSyntax contentType() {
/* 571 */       if (this.contentType != null) {
/* 572 */         if (this.contentType.equals("application/json"))
/* 573 */           return ConfigSyntax.JSON; 
/* 574 */         if (this.contentType.equals("text/x-java-properties"))
/* 575 */           return ConfigSyntax.PROPERTIES; 
/* 576 */         if (this.contentType.equals("application/hocon")) {
/* 577 */           return ConfigSyntax.CONF;
/*     */         }
/* 579 */         if (ConfigImpl.traceLoadsEnabled())
/* 580 */           trace("'" + this.contentType + "' isn't a known content type"); 
/* 581 */         return null;
/*     */       } 
/*     */       
/* 584 */       return null;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     ConfigParseable relativeTo(String filename) {
/* 590 */       URL url = relativeTo(this.input, filename);
/* 591 */       if (url == null)
/* 592 */         return null; 
/* 593 */       return newURL(url, options().setOriginDescription(null));
/*     */     }
/*     */ 
/*     */     
/*     */     protected ConfigOrigin createOrigin() {
/* 598 */       return SimpleConfigOrigin.newURL(this.input);
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 603 */       return getClass().getSimpleName() + "(" + this.input.toExternalForm() + ")";
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Parseable newURL(URL input, ConfigParseOptions options) {
/* 610 */     if (input.getProtocol().equals("file")) {
/* 611 */       return newFile(ConfigImplUtil.urlToFile(input), options);
/*     */     }
/* 613 */     return new ParseableURL(input, options);
/*     */   }
/*     */   
/*     */   private static final class ParseableFile
/*     */     extends Parseable {
/*     */     private final File input;
/*     */     
/*     */     ParseableFile(File input, ConfigParseOptions options) {
/* 621 */       this.input = input;
/* 622 */       postConstruct(options);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Reader reader() throws IOException {
/* 627 */       if (ConfigImpl.traceLoadsEnabled())
/* 628 */         trace("Loading config from a file: " + this.input); 
/* 629 */       InputStream stream = new FileInputStream(this.input);
/* 630 */       return Parseable.readerFromStream(stream);
/*     */     }
/*     */ 
/*     */     
/*     */     ConfigSyntax guessSyntax() {
/* 635 */       return ConfigImplUtil.syntaxFromExtension(this.input.getName());
/*     */     }
/*     */ 
/*     */     
/*     */     ConfigParseable relativeTo(String filename) {
/*     */       File sibling;
/* 641 */       if ((new File(filename)).isAbsolute()) {
/* 642 */         sibling = new File(filename);
/*     */       } else {
/*     */         
/* 645 */         sibling = relativeTo(this.input, filename);
/*     */       } 
/* 647 */       if (sibling == null)
/* 648 */         return null; 
/* 649 */       if (sibling.exists()) {
/* 650 */         trace(sibling + " exists, so loading it as a file");
/* 651 */         return newFile(sibling, options().setOriginDescription(null));
/*     */       } 
/* 653 */       trace(sibling + " does not exist, so trying it as a classpath resource");
/* 654 */       return super.relativeTo(filename);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected ConfigOrigin createOrigin() {
/* 660 */       return SimpleConfigOrigin.newFile(this.input.getPath());
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 665 */       return getClass().getSimpleName() + "(" + this.input.getPath() + ")";
/*     */     }
/*     */   }
/*     */   
/*     */   public static Parseable newFile(File input, ConfigParseOptions options) {
/* 670 */     return new ParseableFile(input, options);
/*     */   }
/*     */   
/*     */   private static final class ParseableResourceURL
/*     */     extends ParseableURL
/*     */   {
/*     */     private final Parseable.Relativizer relativizer;
/*     */     private final String resource;
/*     */     
/*     */     ParseableResourceURL(URL input, ConfigParseOptions options, String resource, Parseable.Relativizer relativizer) {
/* 680 */       super(input);
/* 681 */       this.relativizer = relativizer;
/* 682 */       this.resource = resource;
/* 683 */       postConstruct(options);
/*     */     }
/*     */ 
/*     */     
/*     */     protected ConfigOrigin createOrigin() {
/* 688 */       return SimpleConfigOrigin.newResource(this.resource, this.input);
/*     */     }
/*     */ 
/*     */     
/*     */     ConfigParseable relativeTo(String filename) {
/* 693 */       return this.relativizer.relativeTo(filename);
/*     */     }
/*     */   }
/*     */   
/*     */   private static Parseable newResourceURL(URL input, ConfigParseOptions options, String resource, Relativizer relativizer) {
/* 698 */     return new ParseableResourceURL(input, options, resource, relativizer);
/*     */   }
/*     */   
/*     */   private static final class ParseableResources extends Parseable implements Relativizer {
/*     */     private final String resource;
/*     */     
/*     */     ParseableResources(String resource, ConfigParseOptions options) {
/* 705 */       this.resource = resource;
/* 706 */       postConstruct(options);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Reader reader() throws IOException {
/* 711 */       throw new ConfigException.BugOrBroken("reader() should not be called on resources");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected AbstractConfigObject rawParseValue(ConfigOrigin origin, ConfigParseOptions finalOptions) throws IOException {
/* 717 */       ClassLoader loader = finalOptions.getClassLoader();
/* 718 */       if (loader == null) {
/* 719 */         throw new ConfigException.BugOrBroken("null class loader; pass in a class loader or use Thread.currentThread().setContextClassLoader()");
/*     */       }
/* 721 */       Enumeration<URL> e = loader.getResources(this.resource);
/* 722 */       if (!e.hasMoreElements()) {
/* 723 */         if (ConfigImpl.traceLoadsEnabled()) {
/* 724 */           trace("Loading config from class loader " + loader + " but there were no resources called " + this.resource);
/*     */         }
/* 726 */         throw new IOException("resource not found on classpath: " + this.resource);
/*     */       } 
/* 728 */       AbstractConfigObject merged = SimpleConfigObject.empty(origin);
/* 729 */       while (e.hasMoreElements()) {
/* 730 */         URL url = e.nextElement();
/*     */         
/* 732 */         if (ConfigImpl.traceLoadsEnabled()) {
/* 733 */           trace("Loading config from resource '" + this.resource + "' URL " + url.toExternalForm() + " from class loader " + loader);
/*     */         }
/*     */         
/* 736 */         Parseable element = Parseable.newResourceURL(url, finalOptions, this.resource, this);
/*     */         
/* 738 */         AbstractConfigValue v = element.parseValue();
/*     */         
/* 740 */         merged = merged.withFallback(v);
/*     */       } 
/*     */       
/* 743 */       return merged;
/*     */     }
/*     */ 
/*     */     
/*     */     ConfigSyntax guessSyntax() {
/* 748 */       return ConfigImplUtil.syntaxFromExtension(this.resource);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     static String parent(String resource) {
/* 756 */       int i = resource.lastIndexOf('/');
/* 757 */       if (i < 0) {
/* 758 */         return null;
/*     */       }
/* 760 */       return resource.substring(0, i);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public ConfigParseable relativeTo(String sibling) {
/* 766 */       if (sibling.startsWith("/"))
/*     */       {
/*     */         
/* 769 */         return newResources(sibling.substring(1), options().setOriginDescription(null));
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 776 */       String parent = parent(this.resource);
/* 777 */       if (parent == null) {
/* 778 */         return newResources(sibling, options().setOriginDescription(null));
/*     */       }
/* 780 */       return newResources(parent + "/" + sibling, options()
/* 781 */           .setOriginDescription(null));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected ConfigOrigin createOrigin() {
/* 787 */       return SimpleConfigOrigin.newResource(this.resource);
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 792 */       return getClass().getSimpleName() + "(" + this.resource + ")";
/*     */     }
/*     */   }
/*     */   
/*     */   public static Parseable newResources(Class<?> klass, String resource, ConfigParseOptions options) {
/* 797 */     return newResources(convertResourceName(klass, resource), options
/* 798 */         .setClassLoader(klass.getClassLoader()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String convertResourceName(Class<?> klass, String resource) {
/* 808 */     if (resource.startsWith("/"))
/*     */     {
/* 810 */       return resource.substring(1);
/*     */     }
/* 812 */     String className = klass.getName();
/* 813 */     int i = className.lastIndexOf('.');
/* 814 */     if (i < 0)
/*     */     {
/* 816 */       return resource;
/*     */     }
/*     */     
/* 819 */     String packageName = className.substring(0, i);
/* 820 */     String packagePath = packageName.replace('.', '/');
/* 821 */     return packagePath + "/" + resource;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Parseable newResources(String resource, ConfigParseOptions options) {
/* 827 */     if (options.getClassLoader() == null) {
/* 828 */       throw new ConfigException.BugOrBroken("null class loader; pass in a class loader or use Thread.currentThread().setContextClassLoader()");
/*     */     }
/* 830 */     return new ParseableResources(resource, options);
/*     */   }
/*     */   
/*     */   private static final class ParseableProperties extends Parseable {
/*     */     private final Properties props;
/*     */     
/*     */     ParseableProperties(Properties props, ConfigParseOptions options) {
/* 837 */       this.props = props;
/* 838 */       postConstruct(options);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Reader reader() throws IOException {
/* 843 */       throw new ConfigException.BugOrBroken("reader() should not be called on props");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected AbstractConfigObject rawParseValue(ConfigOrigin origin, ConfigParseOptions finalOptions) {
/* 849 */       if (ConfigImpl.traceLoadsEnabled())
/* 850 */         trace("Loading config from properties " + this.props); 
/* 851 */       return PropertiesParser.fromProperties(origin, this.props);
/*     */     }
/*     */ 
/*     */     
/*     */     ConfigSyntax guessSyntax() {
/* 856 */       return ConfigSyntax.PROPERTIES;
/*     */     }
/*     */ 
/*     */     
/*     */     protected ConfigOrigin createOrigin() {
/* 861 */       return SimpleConfigOrigin.newSimple("properties");
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 866 */       return getClass().getSimpleName() + "(" + this.props.size() + " props)";
/*     */     }
/*     */   }
/*     */   
/*     */   public static Parseable newProperties(Properties properties, ConfigParseOptions options) {
/* 871 */     return new ParseableProperties(properties, options);
/*     */   }
/*     */   
/*     */   protected abstract Reader reader() throws IOException;
/*     */   
/*     */   protected abstract ConfigOrigin createOrigin();
/*     */   
/*     */   protected static interface Relativizer {
/*     */     ConfigParseable relativeTo(String param1String);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\Parseable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */