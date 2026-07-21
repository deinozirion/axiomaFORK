/*    */ package com.typesafe.config.parser;
/*    */ 
/*    */ import com.typesafe.config.ConfigParseOptions;
/*    */ import com.typesafe.config.impl.Parseable;
/*    */ import java.io.File;
/*    */ import java.io.Reader;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ConfigDocumentFactory
/*    */ {
/*    */   public static ConfigDocument parseReader(Reader reader, ConfigParseOptions options) {
/* 27 */     return Parseable.newReader(reader, options).parseConfigDocument();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ConfigDocument parseReader(Reader reader) {
/* 41 */     return parseReader(reader, ConfigParseOptions.defaults());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ConfigDocument parseFile(File file, ConfigParseOptions options) {
/* 55 */     return Parseable.newFile(file, options).parseConfigDocument();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ConfigDocument parseFile(File file) {
/* 69 */     return parseFile(file, ConfigParseOptions.defaults());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ConfigDocument parseString(String s, ConfigParseOptions options) {
/* 80 */     return Parseable.newString(s, options).parseConfigDocument();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ConfigDocument parseString(String s) {
/* 91 */     return parseString(s, ConfigParseOptions.defaults());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\parser\ConfigDocumentFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */