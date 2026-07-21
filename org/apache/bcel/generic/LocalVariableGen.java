/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import org.apache.bcel.classfile.LocalVariable;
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
/*     */ public class LocalVariableGen
/*     */   implements InstructionTargeter, NamedAndTyped, Cloneable
/*     */ {
/*     */   private int index;
/*     */   private String name;
/*     */   private Type type;
/*     */   private InstructionHandle start;
/*     */   private InstructionHandle end;
/*     */   private int origIndex;
/*     */   private boolean liveToEnd;
/*     */   
/*     */   public LocalVariableGen(int index, String name, Type type, InstructionHandle start, InstructionHandle end) {
/*  50 */     if (index < 0 || index > 65535) {
/*  51 */       throw new ClassGenException("Invalid index: " + index);
/*     */     }
/*  53 */     this.name = name;
/*  54 */     this.type = type;
/*  55 */     this.index = index;
/*  56 */     setStart(start);
/*  57 */     setEnd(end);
/*  58 */     this.origIndex = index;
/*  59 */     this.liveToEnd = (end == null);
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
/*     */   public LocalVariableGen(int index, String name, Type type, InstructionHandle start, InstructionHandle end, int origIndex) {
/*  75 */     this(index, name, type, start, end);
/*  76 */     this.origIndex = origIndex;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object clone() {
/*     */     try {
/*  82 */       return super.clone();
/*  83 */     } catch (CloneNotSupportedException e) {
/*  84 */       throw new Error("Clone Not Supported");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsTarget(InstructionHandle ih) {
/*  93 */     return (this.start == ih || this.end == ih);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void dispose() {
/* 100 */     setStart(null);
/* 101 */     setEnd(null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 109 */     if (!(o instanceof LocalVariableGen)) {
/* 110 */       return false;
/*     */     }
/* 112 */     LocalVariableGen l = (LocalVariableGen)o;
/* 113 */     return (l.index == this.index && l.start == this.start && l.end == this.end);
/*     */   }
/*     */   
/*     */   public InstructionHandle getEnd() {
/* 117 */     return this.end;
/*     */   }
/*     */   
/*     */   public int getIndex() {
/* 121 */     return this.index;
/*     */   }
/*     */   
/*     */   public boolean getLiveToEnd() {
/* 125 */     return this.liveToEnd;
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
/*     */   public LocalVariable getLocalVariable(ConstantPoolGen cp) {
/* 141 */     int startPc = 0;
/* 142 */     int length = 0;
/* 143 */     if (this.start != null && this.end != null) {
/* 144 */       startPc = this.start.getPosition();
/* 145 */       length = this.end.getPosition() - startPc;
/* 146 */       if (this.end.getNext() == null && this.liveToEnd) {
/* 147 */         length += this.end.getInstruction().getLength();
/*     */       }
/*     */     } 
/* 150 */     int nameIndex = cp.addUtf8(this.name);
/* 151 */     int signatureIndex = cp.addUtf8(this.type.getSignature());
/* 152 */     return new LocalVariable(startPc, length, nameIndex, signatureIndex, this.index, cp.getConstantPool(), this.origIndex);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 157 */     return this.name;
/*     */   }
/*     */   
/*     */   public int getOrigIndex() {
/* 161 */     return this.origIndex;
/*     */   }
/*     */   
/*     */   public InstructionHandle getStart() {
/* 165 */     return this.start;
/*     */   }
/*     */ 
/*     */   
/*     */   public Type getType() {
/* 170 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 177 */     return this.name.hashCode() ^ this.type.hashCode();
/*     */   }
/*     */   
/*     */   public void setEnd(InstructionHandle end) {
/* 181 */     BranchInstruction.notifyTarget(this.end, end, this);
/* 182 */     this.end = end;
/*     */   }
/*     */   
/*     */   public void setIndex(int index) {
/* 186 */     this.index = index;
/*     */   }
/*     */   
/*     */   public void setLiveToEnd(boolean liveToEnd) {
/* 190 */     this.liveToEnd = liveToEnd;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 195 */     this.name = name;
/*     */   }
/*     */   
/*     */   public void setStart(InstructionHandle start) {
/* 199 */     BranchInstruction.notifyTarget(this.start, start, this);
/* 200 */     this.start = start;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setType(Type type) {
/* 205 */     this.type = type;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 210 */     return "LocalVariableGen(" + this.name + ", " + this.type + ", " + this.start + ", " + this.end + ")";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateTarget(InstructionHandle oldIh, InstructionHandle newIh) {
/* 219 */     boolean targeted = false;
/* 220 */     if (this.start == oldIh) {
/* 221 */       targeted = true;
/* 222 */       setStart(newIh);
/*     */     } 
/* 224 */     if (this.end == oldIh) {
/* 225 */       targeted = true;
/* 226 */       setEnd(newIh);
/*     */     } 
/* 228 */     if (!targeted)
/* 229 */       throw new ClassGenException("Not targeting " + oldIh + ", but {" + this.start + ", " + this.end + "}"); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LocalVariableGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */