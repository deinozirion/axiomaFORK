/*    */ package org.luaj.vm2.luajc;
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
/*    */ final class AllocAndXRefVisitor
/*    */   extends BasicBlock.BranchVisitor
/*    */ {
/*    */   private final int[] nnext;
/*    */   private final int[] nprev;
/*    */   private final BasicBlock[] blocks;
/*    */   
/*    */   private AllocAndXRefVisitor(boolean[] isbeg, int[] nnext, int[] nprev, BasicBlock[] blocks) {
/* 80 */     super(isbeg);
/* 81 */     this.nnext = nnext;
/* 82 */     this.nprev = nprev;
/* 83 */     this.blocks = blocks;
/*    */   }
/*    */ 
/*    */   
/*    */   public void visitBranch(int pc0, int pc1) {
/* 88 */     if ((this.blocks[pc0]).next == null)
/* 89 */       (this.blocks[pc0]).next = new BasicBlock[this.nnext[pc0]]; 
/* 90 */     if ((this.blocks[pc1]).prev == null)
/* 91 */       (this.blocks[pc1]).prev = new BasicBlock[this.nprev[pc1]]; 
/* 92 */     this.nnext[pc0] = this.nnext[pc0] - 1; (this.blocks[pc0]).next[this.nnext[pc0] - 1] = this.blocks[pc1];
/* 93 */     this.nprev[pc1] = this.nprev[pc1] - 1; (this.blocks[pc1]).prev[this.nprev[pc1] - 1] = this.blocks[pc0];
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\luajc\BasicBlock$AllocAndXRefVisitor.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */