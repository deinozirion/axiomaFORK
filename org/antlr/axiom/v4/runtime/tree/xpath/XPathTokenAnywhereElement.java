/*    */ package org.antlr.axiom.v4.runtime.tree.xpath;
/*    */ 
/*    */ import java.util.Collection;
/*    */ import org.antlr.axiom.v4.runtime.tree.ParseTree;
/*    */ import org.antlr.axiom.v4.runtime.tree.Trees;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class XPathTokenAnywhereElement
/*    */   extends XPathElement
/*    */ {
/*    */   protected int tokenType;
/*    */   
/*    */   public XPathTokenAnywhereElement(String tokenName, int tokenType) {
/* 17 */     super(tokenName);
/* 18 */     this.tokenType = tokenType;
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<ParseTree> evaluate(ParseTree t) {
/* 23 */     return Trees.findAllTokenNodes(t, this.tokenType);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\tree\xpath\XPathTokenAnywhereElement.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */