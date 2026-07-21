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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class XPathRuleAnywhereElement
/*    */   extends XPathElement
/*    */ {
/*    */   protected int ruleIndex;
/*    */   
/*    */   public XPathRuleAnywhereElement(String ruleName, int ruleIndex) {
/* 20 */     super(ruleName);
/* 21 */     this.ruleIndex = ruleIndex;
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<ParseTree> evaluate(ParseTree t) {
/* 26 */     return Trees.findAllRuleNodes(t, this.ruleIndex);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\tree\xpath\XPathRuleAnywhereElement.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */