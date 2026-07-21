/*    */ package org.luaj.vm2.ast;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FuncBody
/*    */   extends SyntaxElement
/*    */ {
/*    */   public ParList parlist;
/*    */   public Block block;
/*    */   public NameScope scope;
/*    */   
/*    */   public FuncBody(ParList parlist, Block block) {
/* 30 */     this.parlist = (parlist != null) ? parlist : ParList.EMPTY_PARLIST;
/* 31 */     this.block = block;
/*    */   }
/*    */   
/*    */   public void accept(Visitor visitor) {
/* 35 */     visitor.visit(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\ast\FuncBody.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */