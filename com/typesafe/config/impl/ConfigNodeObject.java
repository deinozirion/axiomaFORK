/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigSyntax;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ 
/*     */ final class ConfigNodeObject
/*     */   extends ConfigNodeComplexValue {
/*     */   ConfigNodeObject(Collection<AbstractConfigNode> children) {
/*  10 */     super(children);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ConfigNodeObject newNode(Collection<AbstractConfigNode> nodes) {
/*  15 */     return new ConfigNodeObject(nodes);
/*     */   }
/*     */   
/*     */   public boolean hasValue(Path desiredPath) {
/*  19 */     for (AbstractConfigNode node : this.children) {
/*  20 */       if (node instanceof ConfigNodeField) {
/*  21 */         ConfigNodeField field = (ConfigNodeField)node;
/*  22 */         Path key = field.path().value();
/*  23 */         if (key.equals(desiredPath) || key.startsWith(desiredPath))
/*  24 */           return true; 
/*  25 */         if (desiredPath.startsWith(key) && 
/*  26 */           field.value() instanceof ConfigNodeObject) {
/*  27 */           ConfigNodeObject obj = (ConfigNodeObject)field.value();
/*  28 */           Path remainingPath = desiredPath.subPath(key.length());
/*  29 */           if (obj.hasValue(remainingPath)) {
/*  30 */             return true;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  36 */     return false;
/*     */   }
/*     */   
/*     */   protected ConfigNodeObject changeValueOnPath(Path desiredPath, AbstractConfigNodeValue value, ConfigSyntax flavor) {
/*  40 */     ArrayList<AbstractConfigNode> childrenCopy = new ArrayList<>(this.children);
/*  41 */     boolean seenNonMatching = false;
/*     */     
/*  43 */     AbstractConfigNodeValue valueCopy = value;
/*  44 */     for (int i = childrenCopy.size() - 1; i >= 0; i--) {
/*  45 */       if (childrenCopy.get(i) instanceof ConfigNodeSingleToken) {
/*  46 */         Token t = ((ConfigNodeSingleToken)childrenCopy.get(i)).token();
/*     */         
/*  48 */         if (flavor == ConfigSyntax.JSON && !seenNonMatching && t == Tokens.COMMA) {
/*  49 */           childrenCopy.remove(i);
/*     */         }
/*     */       }
/*  52 */       else if (childrenCopy.get(i) instanceof ConfigNodeField) {
/*     */ 
/*     */         
/*  55 */         ConfigNodeField node = (ConfigNodeField)childrenCopy.get(i);
/*  56 */         Path key = node.path().value();
/*     */ 
/*     */         
/*  59 */         if ((valueCopy == null && key.equals(desiredPath)) || (key.startsWith(desiredPath) && !key.equals(desiredPath))) {
/*  60 */           childrenCopy.remove(i);
/*     */           
/*  62 */           for (int j = i; j < childrenCopy.size() && 
/*  63 */             childrenCopy.get(j) instanceof ConfigNodeSingleToken; ) {
/*  64 */             Token t = ((ConfigNodeSingleToken)childrenCopy.get(j)).token();
/*  65 */             if (Tokens.isIgnoredWhitespace(t) || t == Tokens.COMMA) {
/*  66 */               childrenCopy.remove(j);
/*  67 */               j--;
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               j++;
/*     */             } 
/*     */           } 
/*  75 */         } else if (key.equals(desiredPath)) {
/*  76 */           AbstractConfigNodeValue indentedValue; seenNonMatching = true;
/*     */           
/*  78 */           AbstractConfigNode before = (i - 1 > 0) ? childrenCopy.get(i - 1) : null;
/*  79 */           if (value instanceof ConfigNodeComplexValue && before instanceof ConfigNodeSingleToken && 
/*     */             
/*  81 */             Tokens.isIgnoredWhitespace(((ConfigNodeSingleToken)before).token())) {
/*  82 */             indentedValue = ((ConfigNodeComplexValue)value).indentText(before);
/*     */           } else {
/*  84 */             indentedValue = value;
/*  85 */           }  childrenCopy.set(i, node.replaceValue(indentedValue));
/*  86 */           valueCopy = null;
/*  87 */         } else if (desiredPath.startsWith(key)) {
/*  88 */           seenNonMatching = true;
/*  89 */           if (node.value() instanceof ConfigNodeObject) {
/*  90 */             Path remainingPath = desiredPath.subPath(key.length());
/*  91 */             childrenCopy.set(i, node.replaceValue(((ConfigNodeObject)node.value()).changeValueOnPath(remainingPath, valueCopy, flavor)));
/*  92 */             if (valueCopy != null && !node.equals(this.children.get(i)))
/*  93 */               valueCopy = null; 
/*     */           } 
/*     */         } else {
/*  96 */           seenNonMatching = true;
/*     */         } 
/*     */       } 
/*  99 */     }  return new ConfigNodeObject(childrenCopy);
/*     */   }
/*     */   
/*     */   public ConfigNodeObject setValueOnPath(String desiredPath, AbstractConfigNodeValue value) {
/* 103 */     return setValueOnPath(desiredPath, value, ConfigSyntax.CONF);
/*     */   }
/*     */   
/*     */   public ConfigNodeObject setValueOnPath(String desiredPath, AbstractConfigNodeValue value, ConfigSyntax flavor) {
/* 107 */     ConfigNodePath path = PathParser.parsePathNode(desiredPath, flavor);
/* 108 */     return setValueOnPath(path, value, flavor);
/*     */   }
/*     */   
/*     */   private ConfigNodeObject setValueOnPath(ConfigNodePath desiredPath, AbstractConfigNodeValue value, ConfigSyntax flavor) {
/* 112 */     ConfigNodeObject node = changeValueOnPath(desiredPath.value(), value, flavor);
/*     */ 
/*     */     
/* 115 */     if (!node.hasValue(desiredPath.value())) {
/* 116 */       return node.addValueOnPath(desiredPath, value, flavor);
/*     */     }
/* 118 */     return node;
/*     */   }
/*     */   
/*     */   private Collection<AbstractConfigNode> indentation() {
/* 122 */     boolean seenNewLine = false;
/* 123 */     ArrayList<AbstractConfigNode> indentation = new ArrayList<>();
/* 124 */     if (this.children.isEmpty()) {
/* 125 */       return indentation;
/*     */     }
/* 127 */     for (int i = 0; i < this.children.size(); i++) {
/* 128 */       if (!seenNewLine) {
/* 129 */         if (this.children.get(i) instanceof ConfigNodeSingleToken && 
/* 130 */           Tokens.isNewline(((ConfigNodeSingleToken)this.children.get(i)).token())) {
/* 131 */           seenNewLine = true;
/* 132 */           indentation.add(new ConfigNodeSingleToken(Tokens.newLine(null)));
/*     */         }
/*     */       
/* 135 */       } else if (this.children.get(i) instanceof ConfigNodeSingleToken && 
/* 136 */         Tokens.isIgnoredWhitespace(((ConfigNodeSingleToken)this.children.get(i)).token()) && i + 1 < this.children
/* 137 */         .size() && (this.children.get(i + 1) instanceof ConfigNodeField || this.children
/* 138 */         .get(i + 1) instanceof ConfigNodeInclude)) {
/*     */         
/* 140 */         indentation.add(this.children.get(i));
/* 141 */         return indentation;
/*     */       } 
/*     */     } 
/*     */     
/* 145 */     if (indentation.isEmpty()) {
/* 146 */       indentation.add(new ConfigNodeSingleToken(Tokens.newIgnoredWhitespace(null, " ")));
/*     */     } else {
/*     */       
/* 149 */       AbstractConfigNode last = this.children.get(this.children.size() - 1);
/* 150 */       if (last instanceof ConfigNodeSingleToken && ((ConfigNodeSingleToken)last).token() == Tokens.CLOSE_CURLY) {
/* 151 */         AbstractConfigNode beforeLast = this.children.get(this.children.size() - 2);
/* 152 */         String indent = "";
/* 153 */         if (beforeLast instanceof ConfigNodeSingleToken && 
/* 154 */           Tokens.isIgnoredWhitespace(((ConfigNodeSingleToken)beforeLast).token()))
/* 155 */           indent = ((ConfigNodeSingleToken)beforeLast).token().tokenText(); 
/* 156 */         indent = indent + "  ";
/* 157 */         indentation.add(new ConfigNodeSingleToken(Tokens.newIgnoredWhitespace(null, indent)));
/* 158 */         return indentation;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 163 */     return indentation;
/*     */   }
/*     */   protected ConfigNodeObject addValueOnPath(ConfigNodePath desiredPath, AbstractConfigNodeValue value, ConfigSyntax flavor) {
/*     */     AbstractConfigNodeValue indentedValue;
/* 167 */     Path path = desiredPath.value();
/* 168 */     ArrayList<AbstractConfigNode> childrenCopy = new ArrayList<>(this.children);
/* 169 */     ArrayList<AbstractConfigNode> indentation = new ArrayList<>(indentation());
/*     */ 
/*     */ 
/*     */     
/* 173 */     if (value instanceof ConfigNodeComplexValue && !indentation.isEmpty()) {
/* 174 */       indentedValue = ((ConfigNodeComplexValue)value).indentText(indentation.get(indentation.size() - 1));
/*     */     } else {
/* 176 */       indentedValue = value;
/*     */     } 
/*     */     
/* 179 */     boolean sameLine = (indentation.size() <= 0 || !(indentation.get(0) instanceof ConfigNodeSingleToken) || !Tokens.isNewline(((ConfigNodeSingleToken)indentation.get(0)).token()));
/*     */ 
/*     */     
/* 182 */     if (path.length() > 1) {
/* 183 */       for (int i = this.children.size() - 1; i >= 0; i--) {
/* 184 */         if (this.children.get(i) instanceof ConfigNodeField) {
/*     */ 
/*     */           
/* 187 */           ConfigNodeField node = (ConfigNodeField)this.children.get(i);
/* 188 */           Path key = node.path().value();
/* 189 */           if (path.startsWith(key) && node.value() instanceof ConfigNodeObject) {
/* 190 */             ConfigNodePath remainingPath = desiredPath.subPath(key.length());
/* 191 */             ConfigNodeObject newValue = (ConfigNodeObject)node.value();
/* 192 */             childrenCopy.set(i, node.replaceValue(newValue.addValueOnPath(remainingPath, value, flavor)));
/* 193 */             return new ConfigNodeObject(childrenCopy);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 200 */     boolean startsWithBrace = (!this.children.isEmpty() && this.children.get(0) instanceof ConfigNodeSingleToken && ((ConfigNodeSingleToken)this.children.get(0)).token() == Tokens.OPEN_CURLY);
/* 201 */     ArrayList<AbstractConfigNode> newNodes = new ArrayList<>();
/* 202 */     newNodes.addAll(indentation);
/* 203 */     newNodes.add(desiredPath.first());
/* 204 */     newNodes.add(new ConfigNodeSingleToken(Tokens.newIgnoredWhitespace(null, " ")));
/* 205 */     newNodes.add(new ConfigNodeSingleToken(Tokens.COLON));
/* 206 */     newNodes.add(new ConfigNodeSingleToken(Tokens.newIgnoredWhitespace(null, " ")));
/*     */     
/* 208 */     if (path.length() == 1) {
/* 209 */       newNodes.add(indentedValue);
/*     */     } else {
/*     */       
/* 212 */       ArrayList<AbstractConfigNode> newObjectNodes = new ArrayList<>();
/* 213 */       newObjectNodes.add(new ConfigNodeSingleToken(Tokens.OPEN_CURLY));
/* 214 */       if (indentation.isEmpty()) {
/* 215 */         newObjectNodes.add(new ConfigNodeSingleToken(Tokens.newLine(null)));
/*     */       }
/* 217 */       newObjectNodes.addAll(indentation);
/* 218 */       newObjectNodes.add(new ConfigNodeSingleToken(Tokens.CLOSE_CURLY));
/* 219 */       ConfigNodeObject newObject = new ConfigNodeObject(newObjectNodes);
/* 220 */       newNodes.add(newObject.addValueOnPath(desiredPath.subPath(1), indentedValue, flavor));
/*     */     } 
/*     */ 
/*     */     
/* 224 */     if (flavor == ConfigSyntax.JSON || startsWithBrace || sameLine)
/* 225 */       for (int i = childrenCopy.size() - 1; i >= 0; i--) {
/*     */ 
/*     */ 
/*     */         
/* 229 */         if ((flavor == ConfigSyntax.JSON || sameLine) && childrenCopy.get(i) instanceof ConfigNodeField) {
/* 230 */           if (i + 1 >= childrenCopy.size() || 
/* 231 */             !(childrenCopy.get(i + 1) instanceof ConfigNodeSingleToken) || ((ConfigNodeSingleToken)childrenCopy
/* 232 */             .get(i + 1)).token() != Tokens.COMMA) {
/* 233 */             childrenCopy.add(i + 1, new ConfigNodeSingleToken(Tokens.COMMA));
/*     */           }
/*     */           
/*     */           break;
/*     */         } 
/*     */         
/* 239 */         if (startsWithBrace && childrenCopy.get(i) instanceof ConfigNodeSingleToken && ((ConfigNodeSingleToken)childrenCopy
/* 240 */           .get(i)).token == Tokens.CLOSE_CURLY) {
/* 241 */           AbstractConfigNode previous = childrenCopy.get(i - 1);
/* 242 */           if (previous instanceof ConfigNodeSingleToken && 
/* 243 */             Tokens.isNewline(((ConfigNodeSingleToken)previous).token())) {
/* 244 */             childrenCopy.add(i - 1, new ConfigNodeField(newNodes));
/* 245 */             i--;
/* 246 */           } else if (previous instanceof ConfigNodeSingleToken && 
/* 247 */             Tokens.isIgnoredWhitespace(((ConfigNodeSingleToken)previous).token())) {
/* 248 */             AbstractConfigNode beforePrevious = childrenCopy.get(i - 2);
/* 249 */             if (sameLine) {
/* 250 */               childrenCopy.add(i - 1, new ConfigNodeField(newNodes));
/* 251 */               i--;
/*     */             }
/* 253 */             else if (beforePrevious instanceof ConfigNodeSingleToken && 
/* 254 */               Tokens.isNewline(((ConfigNodeSingleToken)beforePrevious).token())) {
/* 255 */               childrenCopy.add(i - 2, new ConfigNodeField(newNodes));
/* 256 */               i -= 2;
/*     */             } else {
/* 258 */               childrenCopy.add(i, new ConfigNodeField(newNodes));
/*     */             }
/*     */           
/*     */           } else {
/*     */             
/* 263 */             childrenCopy.add(i, new ConfigNodeField(newNodes));
/*     */           } 
/*     */         } 
/*     */       }  
/* 267 */     if (!startsWithBrace)
/* 268 */       if (!childrenCopy.isEmpty() && childrenCopy.get(childrenCopy.size() - 1) instanceof ConfigNodeSingleToken && 
/* 269 */         Tokens.isNewline(((ConfigNodeSingleToken)childrenCopy.get(childrenCopy.size() - 1)).token())) {
/* 270 */         childrenCopy.add(childrenCopy.size() - 1, new ConfigNodeField(newNodes));
/*     */       } else {
/* 272 */         childrenCopy.add(new ConfigNodeField(newNodes));
/*     */       }  
/* 274 */     return new ConfigNodeObject(childrenCopy);
/*     */   }
/*     */   
/*     */   public ConfigNodeObject removeValueOnPath(String desiredPath, ConfigSyntax flavor) {
/* 278 */     Path path = PathParser.parsePathNode(desiredPath, flavor).value();
/* 279 */     return changeValueOnPath(path, null, flavor);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigNodeObject.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */