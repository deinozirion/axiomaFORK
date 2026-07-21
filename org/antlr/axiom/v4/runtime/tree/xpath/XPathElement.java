/*    */ package org.antlr.axiom.v4.runtime.tree.xpath;
/*    */ 
/*    */ import java.util.Collection;
/*    */ import org.antlr.axiom.v4.runtime.tree.ParseTree;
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
/*    */ public abstract class XPathElement
/*    */ {
/*    */   protected String nodeName;
/*    */   protected boolean invert;
/*    */   
/*    */   public XPathElement(String nodeName) {
/* 21 */     this.nodeName = nodeName;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract Collection<ParseTree> evaluate(ParseTree paramParseTree);
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 32 */     String inv = this.invert ? "!" : "";
/* 33 */     return getClass().getSimpleName() + "[" + inv + this.nodeName + "]";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\tree\xpath\XPathElement.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */