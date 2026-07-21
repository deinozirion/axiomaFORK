/*    */ package org.apache.bcel.generic;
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
/*    */ public final class BranchHandle
/*    */   extends InstructionHandle
/*    */ {
/*    */   private BranchInstruction bi;
/*    */   
/*    */   static BranchHandle getBranchHandle(BranchInstruction i) {
/* 33 */     return new BranchHandle(i);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private BranchHandle(BranchInstruction i) {
/* 41 */     super(i);
/* 42 */     this.bi = i;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getPosition() {
/* 51 */     return this.bi.getPosition();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InstructionHandle getTarget() {
/* 58 */     return this.bi.getTarget();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setInstruction(Instruction i) {
/* 66 */     super.setInstruction(i);
/* 67 */     if (!(i instanceof BranchInstruction)) {
/* 68 */       throw new ClassGenException("Assigning " + i + " to branch handle which is not a branch instruction");
/*    */     }
/* 70 */     this.bi = (BranchInstruction)i;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void setPosition(int pos) {
/* 76 */     this.bi.setPosition(pos);
/* 77 */     super.setPosition(pos);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setTarget(InstructionHandle ih) {
/* 84 */     this.bi.setTarget(ih);
/*    */   }
/*    */ 
/*    */   
/*    */   protected int updatePosition(int offset, int maxOffset) {
/* 89 */     int x = this.bi.updatePosition(offset, maxOffset);
/* 90 */     super.setPosition(this.bi.getPosition());
/* 91 */     return x;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateTarget(InstructionHandle oldIh, InstructionHandle newIh) {
/* 98 */     this.bi.updateTarget(oldIh, newIh);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\BranchHandle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */