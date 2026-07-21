/*     */ package org.spongepowered.configurate.loader;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.util.Arrays;
/*     */ import org.spongepowered.configurate.ConfigurateException;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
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
/*     */ public class ParsingException
/*     */   extends ConfigurateException
/*     */ {
/*     */   public static final int UNKNOWN_POS = -1;
/*     */   private static final char POSITION_MARKER = '^';
/*     */   private static final long serialVersionUID = 8379206111053602577L;
/*     */   private final int line;
/*     */   private final int column;
/*     */   private final String context;
/*     */   
/*     */   public static ParsingException wrap(ConfigurationNode source, IOException ex) {
/*  56 */     if (ex instanceof ParsingException) {
/*  57 */       return (ParsingException)ex;
/*     */     }
/*  59 */     return new ParsingException(source, -1, -1, null, null, ex);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ParsingException(ConfigurationNode position, int line, int column, String context, String message) {
/*  84 */     this(position, line, column, context, message, (Throwable)null);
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
/*     */ 
/*     */   
/*     */   public ParsingException(int line, int column, String context, String message, Throwable cause) {
/* 104 */     super(message, cause);
/* 105 */     this.line = line;
/* 106 */     this.column = column;
/* 107 */     this.context = context;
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ParsingException(ConfigurationNode position, int line, int column, String context, String message, Throwable cause) {
/* 129 */     super(position, message, cause);
/* 130 */     this.line = line;
/* 131 */     this.column = column;
/* 132 */     this.context = context;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int line() {
/* 142 */     return this.line;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int column() {
/* 152 */     return this.column;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String context() {
/* 162 */     return this.context;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMessage() {
/* 167 */     if (this.line == -1 || this.column == -1) {
/* 168 */       return super.getMessage();
/*     */     }
/* 170 */     String rawMessage = rawMessage();
/* 171 */     StringBuilder message = new StringBuilder((rawMessage == null) ? 0 : (rawMessage.length() + 20));
/* 172 */     message.append(path())
/* 173 */       .append("@(line ").append(this.line).append(", col ").append(this.column).append("): ")
/* 174 */       .append(rawMessage);
/*     */     
/* 176 */     if (this.context != null) {
/* 177 */       message.append(System.lineSeparator()).append(this.context);
/* 178 */       if (this.column >= 0 && this.column < this.context.length()) {
/* 179 */         message.append(System.lineSeparator());
/* 180 */         if (this.column > 0) {
/* 181 */           char[] spaces = new char[this.column - 1];
/* 182 */           Arrays.fill(spaces, ' ');
/* 183 */           message.append(spaces);
/*     */         } 
/*     */         
/* 186 */         message.append('^');
/*     */       } 
/*     */     } 
/*     */     
/* 190 */     return message.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\loader\ParsingException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */