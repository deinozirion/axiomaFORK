/*    */ package org.antlr.axiom.v4.runtime.tree.xpath;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collection;
/*    */ import org.antlr.axiom.v4.runtime.tree.ParseTree;
/*    */ import org.antlr.axiom.v4.runtime.tree.Trees;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class XPathWildcardAnywhereElement
/*    */   extends XPathElement
/*    */ {
/*    */   public XPathWildcardAnywhereElement() {
/* 17 */     super("*");
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<ParseTree> evaluate(ParseTree t) {
/* 22 */     if (this.invert) return new ArrayList<>(); 
/* 23 */     return Trees.getDescendants(t);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\tree\xpath\XPathWildcardAnywhereElement.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */