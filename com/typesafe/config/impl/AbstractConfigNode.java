/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import com.typesafe.config.parser.ConfigNode;
/*    */ import java.util.Collection;
/*    */ 
/*    */ abstract class AbstractConfigNode
/*    */   implements ConfigNode
/*    */ {
/*    */   abstract Collection<Token> tokens();
/*    */   
/*    */   public final String render() {
/* 12 */     StringBuilder origText = new StringBuilder();
/* 13 */     Iterable<Token> tokens = tokens();
/* 14 */     for (Token t : tokens) {
/* 15 */       origText.append(t.tokenText());
/*    */     }
/* 17 */     return origText.toString();
/*    */   }
/*    */ 
/*    */   
/*    */   public final boolean equals(Object other) {
/* 22 */     return (other instanceof AbstractConfigNode && render().equals(((AbstractConfigNode)other).render()));
/*    */   }
/*    */ 
/*    */   
/*    */   public final int hashCode() {
/* 27 */     return render().hashCode();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\AbstractConfigNode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */