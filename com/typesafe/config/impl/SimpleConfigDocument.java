/*    */ package com.typesafe.config.impl;
/*    */ import com.typesafe.config.ConfigException;
/*    */ import com.typesafe.config.ConfigParseOptions;
/*    */ import com.typesafe.config.ConfigRenderOptions;
/*    */ import com.typesafe.config.ConfigValue;
/*    */ import com.typesafe.config.parser.ConfigDocument;
/*    */ import java.io.StringReader;
/*    */ import java.util.Iterator;
/*    */ 
/*    */ final class SimpleConfigDocument implements ConfigDocument {
/*    */   private ConfigNodeRoot configNodeTree;
/*    */   
/*    */   SimpleConfigDocument(ConfigNodeRoot parsedNode, ConfigParseOptions parseOptions) {
/* 14 */     this.configNodeTree = parsedNode;
/* 15 */     this.parseOptions = parseOptions;
/*    */   }
/*    */   private ConfigParseOptions parseOptions;
/*    */   
/*    */   public ConfigDocument withValueText(String path, String newValue) {
/* 20 */     if (newValue == null)
/* 21 */       throw new ConfigException.BugOrBroken("null value for " + path + " passed to withValueText"); 
/* 22 */     SimpleConfigOrigin origin = SimpleConfigOrigin.newSimple("single value parsing");
/* 23 */     StringReader reader = new StringReader(newValue);
/* 24 */     Iterator<Token> tokens = Tokenizer.tokenize(origin, reader, this.parseOptions.getSyntax());
/* 25 */     AbstractConfigNodeValue parsedValue = ConfigDocumentParser.parseValue(tokens, origin, this.parseOptions);
/* 26 */     reader.close();
/*    */     
/* 28 */     return new SimpleConfigDocument(this.configNodeTree.setValue(path, parsedValue, this.parseOptions.getSyntax()), this.parseOptions);
/*    */   }
/*    */ 
/*    */   
/*    */   public ConfigDocument withValue(String path, ConfigValue newValue) {
/* 33 */     if (newValue == null)
/* 34 */       throw new ConfigException.BugOrBroken("null value for " + path + " passed to withValue"); 
/* 35 */     ConfigRenderOptions options = ConfigRenderOptions.defaults();
/* 36 */     options = options.setOriginComments(false);
/* 37 */     return withValueText(path, newValue.render(options).trim());
/*    */   }
/*    */ 
/*    */   
/*    */   public ConfigDocument withoutPath(String path) {
/* 42 */     return new SimpleConfigDocument(this.configNodeTree.setValue(path, (AbstractConfigNodeValue)null, this.parseOptions.getSyntax()), this.parseOptions);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean hasPath(String path) {
/* 47 */     return this.configNodeTree.hasValue(path);
/*    */   }
/*    */   
/*    */   public String render() {
/* 51 */     return this.configNodeTree.render();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object other) {
/* 56 */     return (other instanceof ConfigDocument && render().equals(((ConfigDocument)other).render()));
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 61 */     return render().hashCode();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\SimpleConfigDocument.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */