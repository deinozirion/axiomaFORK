/*     */ package org.luaj.vm2.luajc;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class CountPrevNextVistor
/*     */   extends BasicBlock.BranchVisitor
/*     */ {
/*     */   private final int[] nnext;
/*     */   private final int[] nprev;
/*     */   
/*     */   private CountPrevNextVistor(boolean[] isbeg, int[] nnext, int[] nprev) {
/* 102 */     super(isbeg);
/* 103 */     this.nnext = nnext;
/* 104 */     this.nprev = nprev;
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitBranch(int pc0, int pc1) {
/* 109 */     this.nnext[pc0] = this.nnext[pc0] + 1;
/* 110 */     this.nprev[pc1] = this.nprev[pc1] + 1;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\luajc\BasicBlock$CountPrevNextVistor.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */