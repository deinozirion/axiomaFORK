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
/*     */ public abstract class LocalVariableInstruction
/*     */   extends Instruction
/*     */   implements TypedInstruction, IndexedInstruction
/*     */ {
/*     */   @Deprecated
/*  33 */   protected int n = -1;
/*     */ 
/*     */   
/*  36 */   private short cTag = -1;
/*  37 */   private short canonTag = -1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   LocalVariableInstruction() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   LocalVariableInstruction(short canonTag, short cTag) {
/*  50 */     this.canonTag = canonTag;
/*  51 */     this.cTag = cTag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected LocalVariableInstruction(short opcode, short cTag, int n) {
/*  60 */     super(opcode, (short)2);
/*  61 */     this.cTag = cTag;
/*  62 */     this.canonTag = opcode;
/*  63 */     setIndex(n);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream out) throws IOException {
/*  73 */     if (wide()) {
/*  74 */       out.writeByte(196);
/*     */     }
/*  76 */     out.writeByte(getOpcode());
/*  77 */     if (getLength() > 1) {
/*  78 */       if (wide()) {
/*  79 */         out.writeShort(this.n);
/*     */       } else {
/*  81 */         out.writeByte(this.n);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public short getCanonicalTag() {
/*  90 */     return this.canonTag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getIndex() {
/*  98 */     return this.n;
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
/*     */   public Type getType(ConstantPoolGen cp) {
/* 110 */     switch (this.canonTag) {
/*     */       case 21:
/*     */       case 54:
/* 113 */         return Type.INT;
/*     */       case 22:
/*     */       case 55:
/* 116 */         return Type.LONG;
/*     */       case 24:
/*     */       case 57:
/* 119 */         return Type.DOUBLE;
/*     */       case 23:
/*     */       case 56:
/* 122 */         return Type.FLOAT;
/*     */       case 25:
/*     */       case 58:
/* 125 */         return Type.OBJECT;
/*     */     } 
/* 127 */     throw new ClassGenException("Unknown case in switch" + this.canonTag);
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
/*     */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 140 */     if (wide) {
/* 141 */       this.n = bytes.readUnsignedShort();
/* 142 */       setLength(4);
/*     */     } else {
/* 144 */       short opcode = getOpcode();
/* 145 */       if ((opcode >= 21 && opcode <= 25) || (opcode >= 54 && opcode <= 58)) {
/* 146 */         this.n = bytes.readUnsignedByte();
/* 147 */         setLength(2);
/*     */       } else {
/* 149 */         if (opcode <= 45) {
/* 150 */           this.n = (opcode - 26) % 4;
/*     */         } else {
/* 152 */           this.n = (opcode - 59) % 4;
/*     */         } 
/* 154 */         setLength(1);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIndex(int n) {
/* 166 */     if (n < 0 || n > 65535) {
/* 167 */       throw new ClassGenException("Illegal value: " + n);
/*     */     }
/* 169 */     this.n = n;
/*     */     
/* 171 */     if (n <= 3) {
/* 172 */       setOpcode((short)(this.cTag + n));
/* 173 */       setLength(1);
/*     */     } else {
/* 175 */       setOpcode(this.canonTag);
/* 176 */       if (wide()) {
/* 177 */         setLength(4);
/*     */       } else {
/* 179 */         setLength(2);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setIndexOnly(int n) {
/* 191 */     this.n = n;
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
/* 205 */     short opcode = getOpcode();
/* 206 */     if ((opcode >= 26 && opcode <= 45) || (opcode >= 59 && opcode <= 78)) {
/* 207 */       return super.toString(verbose);
/*     */     }
/* 209 */     return super.toString(verbose) + " " + this.n;
/*     */   }
/*     */   
/*     */   private boolean wide() {
/* 213 */     return (this.n > 255);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LocalVariableInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */