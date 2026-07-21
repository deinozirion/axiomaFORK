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
/*     */ public class RET
/*     */   extends Instruction
/*     */   implements IndexedInstruction, TypedInstruction
/*     */ {
/*     */   private boolean wide;
/*     */   private int index;
/*     */   
/*     */   RET() {}
/*     */   
/*     */   public RET(int index) {
/*  43 */     super((short)169, (short)2);
/*  44 */     setIndex(index);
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
/*  55 */     v.visitRET(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream out) throws IOException {
/*  65 */     if (this.wide) {
/*  66 */       out.writeByte(196);
/*     */     }
/*  68 */     out.writeByte(getOpcode());
/*  69 */     if (this.wide) {
/*  70 */       out.writeShort(this.index);
/*     */     } else {
/*  72 */       out.writeByte(this.index);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getIndex() {
/*  81 */     return this.index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type getType(ConstantPoolGen cp) {
/*  89 */     return ReturnaddressType.NO_TARGET;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/*  97 */     this.wide = wide;
/*  98 */     if (wide) {
/*  99 */       this.index = bytes.readUnsignedShort();
/* 100 */       setLength(4);
/*     */     } else {
/* 102 */       this.index = bytes.readUnsignedByte();
/* 103 */       setLength(2);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setIndex(int n) {
/* 112 */     if (n < 0) {
/* 113 */       throw new ClassGenException("Negative index value: " + n);
/*     */     }
/* 115 */     this.index = n;
/* 116 */     setWide();
/*     */   }
/*     */   
/*     */   private void setWide() {
/* 120 */     this.wide = (this.index > 255);
/* 121 */     if (this.wide) {
/* 122 */       setLength(4);
/*     */     } else {
/* 124 */       setLength(2);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(boolean verbose) {
/* 133 */     return super.toString(verbose) + " " + this.index;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\RET.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */