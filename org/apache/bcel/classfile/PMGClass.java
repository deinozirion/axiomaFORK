/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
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
/*     */ public final class PMGClass
/*     */   extends Attribute
/*     */ {
/*     */   private int pmgClassIndex;
/*     */   private int pmgIndex;
/*     */   
/*     */   PMGClass(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  45 */     this(nameIndex, length, input.readUnsignedShort(), input.readUnsignedShort(), constantPool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PMGClass(int nameIndex, int length, int pmgIndex, int pmgClassIndex, ConstantPool constantPool) {
/*  56 */     super((byte)9, nameIndex, length, constantPool);
/*  57 */     this.pmgIndex = pmgIndex;
/*  58 */     this.pmgClassIndex = pmgClassIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PMGClass(PMGClass pgmClass) {
/*  66 */     this(pgmClass.getNameIndex(), pgmClass.getLength(), pgmClass.getPMGIndex(), pgmClass.getPMGClassIndex(), pgmClass.getConstantPool());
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
/*  77 */     println("Visiting non-standard PMGClass object");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  85 */     return (Attribute)clone();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream file) throws IOException {
/*  96 */     super.dump(file);
/*  97 */     file.writeShort(this.pmgIndex);
/*  98 */     file.writeShort(this.pmgClassIndex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPMGClassIndex() {
/* 105 */     return this.pmgClassIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPMGClassName() {
/* 112 */     return getConstantPool().getConstantUtf8(this.pmgClassIndex).getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPMGIndex() {
/* 119 */     return this.pmgIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPMGName() {
/* 126 */     return getConstantPool().getConstantUtf8(this.pmgIndex).getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPMGClassIndex(int pmgClassIndex) {
/* 133 */     this.pmgClassIndex = pmgClassIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPMGIndex(int pmgIndex) {
/* 140 */     this.pmgIndex = pmgIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 148 */     return "PMGClass(" + getPMGName() + ", " + getPMGClassName() + ")";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\PMGClass.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */