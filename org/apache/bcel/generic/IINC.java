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
/*     */ public class IINC
/*     */   extends LocalVariableInstruction
/*     */ {
/*     */   private boolean wide;
/*     */   private int c;
/*     */   
/*     */   IINC() {}
/*     */   
/*     */   public IINC(int n, int c) {
/*  45 */     setOpcode((short)132);
/*  46 */     setLength(3);
/*  47 */     setIndex(n);
/*  48 */     setIncrement(c);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(Visitor v) {
/*  59 */     v.visitLocalVariableInstruction(this);
/*  60 */     v.visitIINC(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream out) throws IOException {
/*  70 */     if (this.wide) {
/*  71 */       out.writeByte(196);
/*     */     }
/*  73 */     out.writeByte(getOpcode());
/*  74 */     if (this.wide) {
/*  75 */       out.writeShort(getIndex());
/*  76 */       out.writeShort(this.c);
/*     */     } else {
/*  78 */       out.writeByte(getIndex());
/*  79 */       out.writeByte(this.c);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getIncrement() {
/*  87 */     return this.c;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type getType(ConstantPoolGen cp) {
/*  95 */     return Type.INT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 103 */     this.wide = wide;
/* 104 */     if (wide) {
/* 105 */       setLength(6);
/* 106 */       setIndexOnly(bytes.readUnsignedShort());
/* 107 */       this.c = bytes.readShort();
/*     */     } else {
/* 109 */       setLength(3);
/* 110 */       setIndexOnly(bytes.readUnsignedByte());
/* 111 */       this.c = bytes.readByte();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setIncrement(int c) {
/* 119 */     this.c = c;
/* 120 */     setWide();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setIndex(int n) {
/* 128 */     if (n < 0) {
/* 129 */       throw new ClassGenException("Negative index value: " + n);
/*     */     }
/* 131 */     setIndexOnly(n);
/* 132 */     setWide();
/*     */   }
/*     */   
/*     */   private void setWide() {
/* 136 */     this.wide = (getIndex() > 255);
/* 137 */     if (this.c > 0) {
/* 138 */       this.wide = (this.wide || this.c > 127);
/*     */     } else {
/* 140 */       this.wide = (this.wide || this.c < -128);
/*     */     } 
/* 142 */     if (this.wide) {
/* 143 */       setLength(6);
/*     */     } else {
/* 145 */       setLength(3);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(boolean verbose) {
/* 156 */     return super.toString(verbose) + " " + this.c;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\IINC.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */