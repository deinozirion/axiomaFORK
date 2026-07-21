/*    */ package org.antlr.axiom.v4.runtime;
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
/*    */ public class RuleContextWithAltNum
/*    */   extends ParserRuleContext
/*    */ {
/*    */   public int altNum;
/*    */   
/*    */   public RuleContextWithAltNum() {
/* 23 */     this.altNum = 0;
/*    */   }
/*    */   public RuleContextWithAltNum(ParserRuleContext parent, int invokingStateNumber) {
/* 26 */     super(parent, invokingStateNumber);
/*    */   }
/* 28 */   public int getAltNumber() { return this.altNum; } public void setAltNumber(int altNum) {
/* 29 */     this.altNum = altNum;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\RuleContextWithAltNum.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */