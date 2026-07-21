/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collection;
/*    */ 
/*    */ abstract class ConfigNodeComplexValue
/*    */   extends AbstractConfigNodeValue
/*    */ {
/*    */   protected final ArrayList<AbstractConfigNode> children;
/*    */   
/*    */   ConfigNodeComplexValue(Collection<AbstractConfigNode> children) {
/* 12 */     this.children = new ArrayList<>(children);
/*    */   }
/*    */   
/*    */   public final Collection<AbstractConfigNode> children() {
/* 16 */     return this.children;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Collection<Token> tokens() {
/* 21 */     ArrayList<Token> tokens = new ArrayList<>();
/* 22 */     for (AbstractConfigNode child : this.children) {
/* 23 */       tokens.addAll(child.tokens());
/*    */     }
/* 25 */     return tokens;
/*    */   }
/*    */   
/*    */   protected ConfigNodeComplexValue indentText(AbstractConfigNode indentation) {
/* 29 */     ArrayList<AbstractConfigNode> childrenCopy = new ArrayList<>(this.children);
/* 30 */     for (int i = 0; i < childrenCopy.size(); i++) {
/* 31 */       AbstractConfigNode child = childrenCopy.get(i);
/* 32 */       if (child instanceof ConfigNodeSingleToken && 
/* 33 */         Tokens.isNewline(((ConfigNodeSingleToken)child).token())) {
/* 34 */         childrenCopy.add(i + 1, indentation);
/* 35 */         i++;
/* 36 */       } else if (child instanceof ConfigNodeField) {
/* 37 */         AbstractConfigNode value = ((ConfigNodeField)child).value();
/* 38 */         if (value instanceof ConfigNodeComplexValue) {
/* 39 */           childrenCopy.set(i, ((ConfigNodeField)child).replaceValue(((ConfigNodeComplexValue)value).indentText(indentation)));
/*    */         }
/* 41 */       } else if (child instanceof ConfigNodeComplexValue) {
/* 42 */         childrenCopy.set(i, ((ConfigNodeComplexValue)child).indentText(indentation));
/*    */       } 
/*    */     } 
/* 45 */     return newNode(childrenCopy);
/*    */   }
/*    */   
/*    */   abstract ConfigNodeComplexValue newNode(Collection<AbstractConfigNode> paramCollection);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigNodeComplexValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */