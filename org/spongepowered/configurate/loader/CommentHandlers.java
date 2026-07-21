/*     */ package org.spongepowered.configurate.loader;
/*     */ 
/*     */ import com.google.errorprone.annotations.Immutable;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.nio.CharBuffer;
/*     */ import java.util.Iterator;
/*     */ import java.util.stream.Stream;
/*     */ import org.spongepowered.configurate.util.Strings;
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
/*     */ @Immutable
/*     */ public enum CommentHandlers
/*     */   implements CommentHandler
/*     */ {
/*  40 */   HASH(new AbstractPrefixHandler("#")),
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  45 */   DOUBLE_SLASH(new AbstractPrefixHandler("//")),
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  50 */   SLASH_BLOCK(new AbstractDelineatedHandler("/*", "*/", "*")),
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  55 */   XML_STYLE(new AbstractDelineatedHandler("<!--", "-->", "~"));
/*     */ 
/*     */   
/*     */   private static final int READAHEAD_LEN = 4096;
/*     */ 
/*     */   
/*     */   private final CommentHandler delegate;
/*     */ 
/*     */ 
/*     */   
/*     */   CommentHandlers(CommentHandler delegate) {
/*  66 */     this.delegate = delegate;
/*     */   }
/*     */ 
/*     */   
/*     */   public String extractHeader(BufferedReader reader) throws IOException {
/*  71 */     return this.delegate.extractHeader(reader);
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<String> toComment(Stream<String> lines) {
/*  76 */     return this.delegate.toComment(lines);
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
/*     */   public static String extractComment(BufferedReader reader, Iterable<CommentHandler> allowedHeaderTypes) throws IOException {
/*  90 */     reader.mark(4096);
/*  91 */     for (CommentHandler handler : allowedHeaderTypes) {
/*  92 */       String comment = handler.extractHeader(reader);
/*  93 */       if (comment == null) {
/*  94 */         reader.reset(); continue;
/*     */       } 
/*  96 */       return comment;
/*     */     } 
/*     */     
/*  99 */     return null;
/*     */   }
/*     */   
/*     */   @Immutable
/*     */   private static final class AbstractDelineatedHandler implements CommentHandler {
/*     */     private final String startSequence;
/*     */     private final String endSequence;
/*     */     private final String lineIndentSequence;
/*     */     
/*     */     private AbstractDelineatedHandler(String startSequence, String endSequence, String lineIndentSequence) {
/* 109 */       this.startSequence = startSequence;
/* 110 */       this.endSequence = endSequence;
/* 111 */       this.lineIndentSequence = lineIndentSequence;
/*     */     }
/*     */ 
/*     */     
/*     */     public String extractHeader(BufferedReader reader) throws IOException {
/* 116 */       if (!CommentHandlers.beginsWithPrefix(this.startSequence, reader)) {
/* 117 */         return null;
/*     */       }
/*     */       
/* 120 */       StringBuilder build = new StringBuilder();
/* 121 */       String line = reader.readLine();
/* 122 */       if (line == null) {
/* 123 */         return null;
/*     */       }
/* 125 */       if (handleSingleLine(build, line)) {
/* 126 */         for (line = reader.readLine(); line != null && 
/* 127 */           handleSingleLine(build, line); line = reader.readLine());
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 132 */       line = reader.readLine();
/* 133 */       if (line != null && !line.trim().isEmpty()) {
/* 134 */         return null;
/*     */       }
/*     */       
/* 137 */       if (build.length() > 0) {
/* 138 */         return build.toString();
/*     */       }
/* 140 */       return null;
/*     */     }
/*     */ 
/*     */     
/*     */     private boolean handleSingleLine(StringBuilder builder, String line) {
/* 145 */       boolean moreLines = true;
/* 146 */       if (line.trim().endsWith(this.endSequence)) {
/* 147 */         line = line.substring(0, line.lastIndexOf(this.endSequence));
/* 148 */         if (line.endsWith(" ")) {
/* 149 */           line = line.substring(0, line.length() - 1);
/*     */         }
/*     */         
/* 152 */         moreLines = false;
/* 153 */         if (line.isEmpty()) {
/* 154 */           return false;
/*     */         }
/*     */       } 
/* 157 */       if (line.trim().startsWith(this.lineIndentSequence)) {
/* 158 */         line = line.substring(line.indexOf(this.lineIndentSequence) + 1);
/*     */       }
/*     */       
/* 161 */       if (line.length() > 0 && line.charAt(0) == ' ') {
/* 162 */         line = line.substring(1);
/*     */       }
/*     */       
/* 165 */       if (builder.length() > 0) {
/* 166 */         builder.append("\n");
/*     */       }
/* 168 */       builder.append(line.replace("\r", "").replace("\n", "").replace("\r\n", ""));
/* 169 */       return moreLines;
/*     */     }
/*     */ 
/*     */     
/*     */     public Stream<String> toComment(Stream<String> lines) {
/* 174 */       Stream.Builder<String> build = Stream.builder();
/* 175 */       boolean first = true;
/* 176 */       for (Iterator<String> it = lines.iterator(); it.hasNext(); ) {
/* 177 */         String next = it.next();
/* 178 */         if (first) {
/* 179 */           if (!it.hasNext()) {
/* 180 */             build.add(this.startSequence + " " + next + " " + this.endSequence);
/* 181 */             return build.build();
/*     */           } 
/* 183 */           build.add(this.startSequence);
/*     */           
/* 185 */           first = false;
/*     */         } 
/* 187 */         build.add(" " + this.lineIndentSequence + " " + next);
/*     */       } 
/* 189 */       build.add(" " + this.endSequence);
/* 190 */       return build.build();
/*     */     }
/*     */   }
/*     */   
/*     */   @Immutable
/*     */   private static final class AbstractPrefixHandler implements CommentHandler {
/*     */     private final String commentPrefix;
/*     */     
/*     */     AbstractPrefixHandler(String commentPrefix) {
/* 199 */       this.commentPrefix = commentPrefix;
/*     */     }
/*     */ 
/*     */     
/*     */     public String extractHeader(BufferedReader reader) throws IOException {
/* 204 */       if (!CommentHandlers.beginsWithPrefix(this.commentPrefix, reader)) {
/* 205 */         return null;
/*     */       }
/* 207 */       boolean firstLine = true;
/*     */       
/* 209 */       StringBuilder build = new StringBuilder();
/* 210 */       for (String line = reader.readLine(); line != null; line = reader.readLine()) {
/* 211 */         if (firstLine)
/* 212 */         { if (line.length() > 0 && line.charAt(0) == ' ') {
/* 213 */             line = line.substring(1);
/*     */           }
/* 215 */           build.append(line);
/* 216 */           firstLine = false; }
/* 217 */         else if (line.trim().startsWith(this.commentPrefix))
/* 218 */         { line = line.substring(line.indexOf(this.commentPrefix) + 1);
/* 219 */           if (line.length() > 0 && line.charAt(0) == ' ') {
/* 220 */             line = line.substring(1);
/*     */           }
/* 222 */           if (build.length() > 0) {
/* 223 */             build.append("\n");
/*     */           }
/* 225 */           build.append(line); }
/* 226 */         else { if (Strings.isBlank(line)) {
/*     */             break;
/*     */           }
/* 229 */           return null; }
/*     */       
/*     */       } 
/*     */       
/* 233 */       return (build.length() > 0) ? build.toString() : null;
/*     */     }
/*     */ 
/*     */     
/*     */     public Stream<String> toComment(Stream<String> lines) {
/* 238 */       return lines
/* 239 */         .map(s -> 
/* 240 */           (s.length() > 0 && s.charAt(0) == ' ') ? (this.commentPrefix + s) : (this.commentPrefix + " " + s));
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
/*     */   
/*     */   static boolean beginsWithPrefix(String commentPrefix, BufferedReader reader) throws IOException {
/* 254 */     CharBuffer buf = CharBuffer.allocate(commentPrefix.length());
/* 255 */     if (reader.read(buf) != buf.limit()) {
/* 256 */       return false;
/*     */     }
/* 258 */     buf.flip();
/* 259 */     return commentPrefix.contentEquals(buf);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\loader\CommentHandlers.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */