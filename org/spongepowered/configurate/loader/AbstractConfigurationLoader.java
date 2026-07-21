/*     */ package org.spongepowered.configurate.loader;
/*     */ 
/*     */ import com.google.errorprone.annotations.ForOverride;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.BufferedWriter;
/*     */ import java.io.File;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.StringReader;
/*     */ import java.io.StringWriter;
/*     */ import java.io.Writer;
/*     */ import java.net.URL;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.Callable;
/*     */ import java.util.function.UnaryOperator;
/*     */ import java.util.regex.Pattern;
/*     */ import org.spongepowered.configurate.ConfigurateException;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.ConfigurationOptions;
/*     */ import org.spongepowered.configurate.ScopedConfigurationNode;
/*     */ import org.spongepowered.configurate.reference.ConfigurationReference;
/*     */ import org.spongepowered.configurate.util.UnmodifiableCollections;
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
/*     */ public abstract class AbstractConfigurationLoader<N extends ScopedConfigurationNode<N>>
/*     */   implements ConfigurationLoader<N>
/*     */ {
/*     */   public static final String CONFIGURATE_LINE_SEPARATOR = "\n";
/*  73 */   public static final Pattern CONFIGURATE_LINE_PATTERN = Pattern.compile("\n");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  80 */   protected static final String SYSTEM_LINE_SEPARATOR = System.lineSeparator();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final Callable<BufferedReader> source;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final Callable<BufferedWriter> sink;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final List<CommentHandler> commentHandlers;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final HeaderMode headerMode;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final ConfigurationOptions defaultOptions;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected AbstractConfigurationLoader(Builder<?, ?> builder, CommentHandler[] commentHandlers) {
/* 120 */     this.source = builder.source();
/* 121 */     this.sink = builder.sink();
/* 122 */     this.headerMode = builder.headerMode();
/* 123 */     this.commentHandlers = UnmodifiableCollections.toList((Object[])commentHandlers);
/* 124 */     this.defaultOptions = builder.defaultOptions();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CommentHandler defaultCommentHandler() {
/* 134 */     return this.commentHandlers.get(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigurationReference<N> loadToReference() throws ConfigurateException {
/* 139 */     return ConfigurationReference.fixed(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public N load(ConfigurationOptions options) throws ParsingException {
/* 144 */     if (this.source == null)
/* 145 */       throw new ParsingException(-1, -1, "", "No source present to read from!", null); 
/*     */     
/* 147 */     try { BufferedReader reader = this.source.call(); 
/* 148 */       try { if (this.headerMode == HeaderMode.PRESERVE || this.headerMode == HeaderMode.NONE) {
/* 149 */           String comment = CommentHandlers.extractComment(reader, this.commentHandlers);
/* 150 */           if (comment != null && comment.length() > 0) {
/* 151 */             options = options.header(comment);
/*     */           }
/*     */         } 
/* 154 */         ScopedConfigurationNode scopedConfigurationNode1 = (ScopedConfigurationNode)createNode(options);
/* 155 */         loadInternal((N)scopedConfigurationNode1, reader);
/* 156 */         ScopedConfigurationNode scopedConfigurationNode2 = scopedConfigurationNode1;
/* 157 */         if (reader != null) reader.close();  return (N)scopedConfigurationNode2; } catch (Throwable throwable) { if (reader != null) try { reader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (ParsingException ex)
/* 158 */     { throw ex; }
/* 159 */     catch (FileNotFoundException|java.nio.file.NoSuchFileException e)
/*     */     
/* 161 */     { return (N)createNode(options); }
/* 162 */     catch (IOException e)
/* 163 */     { throw new ParsingException(-1, -1, options.header(), null, e); }
/* 164 */     catch (Exception e)
/* 165 */     { throw new ParsingException(-1, -1, options.header(), "Unknown error occurred while loading", e); }
/*     */   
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ConfigurationNode node) throws ConfigurateException {
/* 184 */     if (this.sink == null) {
/* 185 */       throw new ConfigurateException(node, "No sink present to write to!");
/*     */     }
/* 187 */     checkCanWrite(node); 
/* 188 */     try { Writer writer = this.sink.call(); 
/* 189 */       try { writeHeaderInternal(writer);
/* 190 */         if (this.headerMode != HeaderMode.NONE) {
/* 191 */           String header = node.options().header();
/* 192 */           if (header != null && !header.isEmpty()) {
/* 193 */             Iterator<String> lines = defaultCommentHandler().toComment(CONFIGURATE_LINE_PATTERN.splitAsStream(header)).iterator();
/* 194 */             while (lines.hasNext()) {
/* 195 */               writer.write(lines.next());
/* 196 */               writer.write(SYSTEM_LINE_SEPARATOR);
/*     */             } 
/* 198 */             writer.write(SYSTEM_LINE_SEPARATOR);
/*     */           } 
/*     */         } 
/* 201 */         saveInternal(node, writer);
/* 202 */         if (writer != null) writer.close();  } catch (Throwable throwable) { if (writer != null) try { writer.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (ConfigurateException ex)
/* 203 */     { throw ex; }
/* 204 */     catch (Exception ex)
/* 205 */     { throw new ConfigurateException(node, ex); }
/*     */   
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
/*     */   @ForOverride
/*     */   protected void checkCanWrite(ConfigurationNode node) throws ConfigurateException {}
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
/*     */   @ForOverride
/*     */   protected void writeHeaderInternal(Writer writer) throws IOException {}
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
/*     */   public ConfigurationOptions defaultOptions() {
/* 246 */     return this.defaultOptions;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean canLoad() {
/* 251 */     return (this.source != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean canSave() {
/* 256 */     return (this.sink != null);
/*     */   }
/*     */   
/*     */   @ForOverride
/*     */   protected abstract void loadInternal(N paramN, BufferedReader paramBufferedReader) throws ParsingException;
/*     */   
/*     */   @ForOverride
/*     */   protected abstract void saveInternal(ConfigurationNode paramConfigurationNode, Writer paramWriter) throws ConfigurateException;
/*     */   
/*     */   public static abstract class Builder<T extends Builder<T, L>, L extends AbstractConfigurationLoader<?>> {
/* 266 */     protected HeaderMode headerMode = HeaderMode.PRESERVE;
/*     */     protected Callable<BufferedReader> source;
/*     */     protected Callable<BufferedWriter> sink;
/* 269 */     protected ConfigurationOptions defaultOptions = ConfigurationOptions.defaults();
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
/*     */     private T self() {
/* 282 */       return (T)this;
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
/*     */     
/*     */     public T file(File file) {
/* 299 */       return path(((File)Objects.<File>requireNonNull(file, "file")).toPath());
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
/*     */     
/*     */     public T path(Path path) {
/* 316 */       Path absPath = ((Path)Objects.<Path>requireNonNull(path, "path")).toAbsolutePath();
/* 317 */       this.source = (() -> Files.newBufferedReader(absPath, StandardCharsets.UTF_8));
/* 318 */       this.sink = AtomicFiles.atomicWriterFactory(absPath, StandardCharsets.UTF_8);
/* 319 */       return self();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public T url(URL url) {
/* 330 */       Objects.requireNonNull(url, "url");
/* 331 */       this.source = (() -> new BufferedReader(new InputStreamReader(url.openConnection().getInputStream(), StandardCharsets.UTF_8)));
/* 332 */       return self();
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
/*     */     public T source(Callable<BufferedReader> source) {
/* 345 */       this.source = source;
/* 346 */       return self();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Callable<BufferedReader> source() {
/* 356 */       return this.source;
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
/*     */     public T sink(Callable<BufferedWriter> sink) {
/* 369 */       this.sink = sink;
/* 370 */       return self();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Callable<BufferedWriter> sink() {
/* 380 */       return this.sink;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public T headerMode(HeaderMode mode) {
/* 391 */       this.headerMode = Objects.<HeaderMode>requireNonNull(mode, "mode");
/* 392 */       return self();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public HeaderMode headerMode() {
/* 402 */       return this.headerMode;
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
/*     */     public T defaultOptions(ConfigurationOptions defaultOptions) {
/* 414 */       this.defaultOptions = Objects.<ConfigurationOptions>requireNonNull(defaultOptions, "defaultOptions");
/* 415 */       return self();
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
/*     */     public T defaultOptions(UnaryOperator<ConfigurationOptions> defaultOptions) {
/* 428 */       this.defaultOptions = Objects.<ConfigurationOptions>requireNonNull(defaultOptions.apply(this.defaultOptions), "defaultOptions (updated)");
/* 429 */       return self();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ConfigurationOptions defaultOptions() {
/* 440 */       return this.defaultOptions;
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
/*     */ 
/*     */ 
/*     */     
/*     */     public ConfigurationNode buildAndLoadString(String input) throws ConfigurateException {
/* 459 */       return source(() -> new BufferedReader(new StringReader(input)))
/* 460 */         .build()
/* 461 */         .load();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String buildAndSaveString(ConfigurationNode output) throws ConfigurateException {
/* 472 */       Objects.requireNonNull(output, "output");
/* 473 */       StringWriter writer = new StringWriter();
/* 474 */       sink(() -> new BufferedWriter(writer))
/* 475 */         .build()
/* 476 */         .save(output);
/* 477 */       return writer.toString();
/*     */     }
/*     */     
/*     */     public abstract L build();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\loader\AbstractConfigurationLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */