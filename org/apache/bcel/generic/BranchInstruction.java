/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.util.ByteSequence;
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
/*     */ public abstract class BranchInstruction
/*     */   extends Instruction
/*     */   implements InstructionTargeter
/*     */ {
/*     */   @Deprecated
/*     */   protected int index;
/*     */   @Deprecated
/*     */   protected InstructionHandle target;
/*     */   @Deprecated
/*     */   protected int position;
/*     */   
/*     */   static void notifyTarget(InstructionHandle oldIh, InstructionHandle newIh, InstructionTargeter t) {
/*  36 */     if (oldIh != null) {
/*  37 */       oldIh.removeTargeter(t);
/*     */     }
/*  39 */     if (newIh != null) {
/*  40 */       newIh.addTargeter(t);
/*     */     }
/*     */   }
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
/*     */   BranchInstruction() {}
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
/*     */   protected BranchInstruction(short opcode, InstructionHandle target) {
/*  75 */     super(opcode, (short)3);
/*  76 */     setTarget(target);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsTarget(InstructionHandle ih) {
/*  84 */     return (this.target == ih);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void dispose() {
/*  92 */     setTarget(null);
/*  93 */     this.index = -1;
/*  94 */     this.position = -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream out) throws IOException {
/* 104 */     out.writeByte(getOpcode());
/* 105 */     this.index = getTargetOffset();
/* 106 */     if (!isValidShort(this.index)) {
/* 107 */       throw new ClassGenException("Branch target offset too large for short: " + this.index);
/*     */     }
/* 109 */     out.writeShort(this.index);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getIndex() {
/* 116 */     return this.index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getPosition() {
/* 124 */     return this.position;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InstructionHandle getTarget() {
/* 131 */     return this.target;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getTargetOffset() {
/* 138 */     return getTargetOffset(this.target);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getTargetOffset(InstructionHandle target) {
/* 146 */     if (target == null) {
/* 147 */       throw new ClassGenException("Target of " + super.toString(true) + " is invalid null handle");
/*     */     }
/* 149 */     int t = target.getPosition();
/* 150 */     if (t < 0) {
/* 151 */       throw new ClassGenException("Invalid branch target position offset for " + super.toString(true) + ":" + t + ":" + target);
/*     */     }
/* 153 */     return t - this.position;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 165 */     setLength(3);
/* 166 */     this.index = bytes.readShort();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setIndex(int index) {
/* 174 */     this.index = index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setPosition(int position) {
/* 182 */     this.position = position;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTarget(InstructionHandle target) {
/* 191 */     notifyTarget(this.target, target, this);
/* 192 */     this.target = target;
/*     */   }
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
/*     */   public String toString(boolean verbose) {
/* 206 */     String s = super.toString(verbose);
/* 207 */     String t = "null";
/* 208 */     if (this.target != null) {
/* 209 */       if (verbose) {
/* 210 */         if (this.target.getInstruction() == this) {
/* 211 */           t = "<points to itself>";
/* 212 */         } else if (this.target.getInstruction() == null) {
/* 213 */           t = "<null instruction!!!?>";
/*     */         
/*     */         }
/*     */         else {
/*     */           
/* 218 */           t = "" + this.target.getPosition();
/*     */         } 
/*     */       } else {
/* 221 */         this.index = this.target.getPosition();
/*     */ 
/*     */         
/* 224 */         t = "" + this.index;
/*     */       } 
/*     */     }
/* 227 */     return s + " -> " + t;
/*     */   }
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
/*     */   protected int updatePosition(int offset, int maxOffset) {
/* 240 */     this.position += offset;
/* 241 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateTarget(InstructionHandle oldIh, InstructionHandle newIh) {
/* 250 */     if (this.target != oldIh) {
/* 251 */       throw new ClassGenException("Not targeting " + oldIh + ", but " + this.target);
/*     */     }
/* 253 */     setTarget(newIh);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\BranchInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */