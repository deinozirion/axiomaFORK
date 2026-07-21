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
/*     */ public abstract class Select
/*     */   extends BranchInstruction
/*     */   implements VariableLengthInstruction, StackConsumer, StackProducer
/*     */ {
/*     */   @Deprecated
/*     */   protected int[] match;
/*     */   @Deprecated
/*     */   protected int[] indices;
/*     */   @Deprecated
/*     */   protected InstructionHandle[] targets;
/*     */   @Deprecated
/*     */   protected int fixed_length;
/*     */   @Deprecated
/*     */   protected int match_length;
/*     */   @Deprecated
/*     */   protected int padding;
/*     */   
/*     */   Select() {}
/*     */   
/*     */   Select(short opcode, int[] match, InstructionHandle[] targets, InstructionHandle defaultTarget) {
/*  87 */     super(opcode, (InstructionHandle)null);
/*  88 */     this.match = match;
/*  89 */     this.targets = targets;
/*     */     
/*  91 */     setTarget(defaultTarget);
/*  92 */     for (InstructionHandle target2 : targets) {
/*  93 */       notifyTarget((InstructionHandle)null, target2, this);
/*     */     }
/*  95 */     if ((this.match_length = match.length) != targets.length) {
/*  96 */       throw new ClassGenException("Match and target array have not the same length: Match length: " + match.length + " Target length: " + targets.length);
/*     */     }
/*  98 */     this.indices = new int[this.match_length];
/*     */   }
/*     */ 
/*     */   
/*     */   protected Object clone() throws CloneNotSupportedException {
/* 103 */     Select copy = (Select)super.clone();
/* 104 */     copy.match = (int[])this.match.clone();
/* 105 */     copy.indices = (int[])this.indices.clone();
/* 106 */     copy.targets = (InstructionHandle[])this.targets.clone();
/* 107 */     return copy;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsTarget(InstructionHandle ih) {
/* 115 */     if (getTarget() == ih) {
/* 116 */       return true;
/*     */     }
/* 118 */     for (InstructionHandle target2 : this.targets) {
/* 119 */       if (target2 == ih) {
/* 120 */         return true;
/*     */       }
/*     */     } 
/* 123 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void dispose() {
/* 131 */     super.dispose();
/* 132 */     for (InstructionHandle target2 : this.targets) {
/* 133 */       target2.removeTargeter(this);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream out) throws IOException {
/* 144 */     out.writeByte(getOpcode());
/* 145 */     for (int i = 0; i < this.padding; i++) {
/* 146 */       out.writeByte(0);
/*     */     }
/* 148 */     setIndex(getTargetOffset());
/* 149 */     out.writeInt(getIndex());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final int getFixedLength() {
/* 157 */     return this.fixed_length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int[] getIndices() {
/* 164 */     return this.indices;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final int getIndices(int index) {
/* 172 */     return this.indices[index];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final int getMatch(int index) {
/* 180 */     return this.match[index];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final int getMatchLength() {
/* 188 */     return this.match_length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int[] getMatchs() {
/* 195 */     return this.match;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final int getPadding() {
/* 204 */     return this.padding;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final InstructionHandle getTarget(int index) {
/* 212 */     return this.targets[index];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InstructionHandle[] getTargets() {
/* 219 */     return this.targets;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 227 */     this.padding = (4 - bytes.getIndex() % 4) % 4;
/* 228 */     for (int i = 0; i < this.padding; i++) {
/* 229 */       bytes.readByte();
/*     */     }
/*     */     
/* 232 */     setIndex(bytes.readInt());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setFixedLength(int fixedLength) {
/* 240 */     this.fixed_length = fixedLength;
/*     */   }
/*     */ 
/*     */   
/*     */   final int setIndices(int i, int value) {
/* 245 */     this.indices[i] = value;
/* 246 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setIndices(int[] array) {
/* 255 */     this.indices = array;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setMatch(int index, int value) {
/* 265 */     this.match[index] = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final int setMatchLength(int matchLength) {
/* 273 */     this.match_length = matchLength;
/* 274 */     return matchLength;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setMatches(int[] array) {
/* 283 */     this.match = array;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTarget(int i, InstructionHandle target) {
/* 290 */     notifyTarget(this.targets[i], target, this);
/* 291 */     this.targets[i] = target;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setTargets(InstructionHandle[] array) {
/* 300 */     this.targets = array;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(boolean verbose) {
/* 308 */     StringBuilder buf = new StringBuilder(super.toString(verbose));
/* 309 */     if (verbose) {
/* 310 */       for (int i = 0; i < this.match_length; i++) {
/* 311 */         String s = "null";
/* 312 */         if (this.targets[i] != null) {
/* 313 */           s = this.targets[i].getInstruction().toString();
/*     */         }
/* 315 */         buf.append("(").append(this.match[i]).append(", ").append(s).append(" = {").append(this.indices[i]).append("})");
/*     */       } 
/*     */     } else {
/* 318 */       buf.append(" ...");
/*     */     } 
/* 320 */     return buf.toString();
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
/*     */   protected int updatePosition(int offset, int maxOffset) {
/* 337 */     setPosition(getPosition() + offset);
/* 338 */     short oldLength = (short)getLength();
/*     */ 
/*     */ 
/*     */     
/* 342 */     this.padding = (4 - (getPosition() + 1) % 4) % 4;
/* 343 */     setLength((short)(this.fixed_length + this.padding));
/* 344 */     return getLength() - oldLength;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateTarget(InstructionHandle oldIh, InstructionHandle newIh) {
/* 353 */     boolean targeted = false;
/* 354 */     if (getTarget() == oldIh) {
/* 355 */       targeted = true;
/* 356 */       setTarget(newIh);
/*     */     } 
/* 358 */     for (int i = 0; i < this.targets.length; i++) {
/* 359 */       if (this.targets[i] == oldIh) {
/* 360 */         targeted = true;
/* 361 */         setTarget(i, newIh);
/*     */       } 
/*     */     } 
/* 364 */     if (!targeted)
/* 365 */       throw new ClassGenException("Not targeting " + oldIh); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\Select.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */