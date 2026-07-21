/*    */ package org.antlr.axiom.v4.runtime.tree;
/*    */ 
/*    */ import org.antlr.axiom.v4.runtime.Token;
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
/*    */ public class ErrorNodeImpl
/*    */   extends TerminalNodeImpl
/*    */   implements ErrorNode
/*    */ {
/*    */   public ErrorNodeImpl(Token token) {
/* 19 */     super(token);
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 24 */     return visitor.visitErrorNode(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\tree\ErrorNodeImpl.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */