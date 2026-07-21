/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SWITCH
/*     */   implements CompoundInstruction
/*     */ {
/*     */   private int[] match;
/*     */   private InstructionHandle[] targets;
/*     */   private final Select instruction;
/*     */   private final int matchLength;
/*     */   
/*     */   public SWITCH(int[] match, InstructionHandle[] targets, InstructionHandle target) {
/*  33 */     this(match, targets, target, 1);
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
/*     */   public SWITCH(int[] match, InstructionHandle[] targets, InstructionHandle target, int maxGap) {
/*  49 */     this.match = (int[])match.clone();
/*  50 */     this.targets = (InstructionHandle[])targets.clone();
/*  51 */     if ((this.matchLength = match.length) < 2) {
/*  52 */       this.instruction = new TABLESWITCH(match, targets, target);
/*     */     } else {
/*  54 */       sort(0, this.matchLength - 1);
/*  55 */       if (matchIsOrdered(maxGap)) {
/*  56 */         fillup(maxGap, target);
/*  57 */         this.instruction = new TABLESWITCH(this.match, this.targets, target);
/*     */       } else {
/*  59 */         this.instruction = new LOOKUPSWITCH(this.match, this.targets, target);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void fillup(int maxGap, InstructionHandle target) {
/*  65 */     int maxSize = this.matchLength + this.matchLength * maxGap;
/*  66 */     int[] mVec = new int[maxSize];
/*  67 */     InstructionHandle[] tVec = new InstructionHandle[maxSize];
/*  68 */     int count = 1;
/*  69 */     mVec[0] = this.match[0];
/*  70 */     tVec[0] = this.targets[0];
/*  71 */     for (int i = 1; i < this.matchLength; i++) {
/*  72 */       int prev = this.match[i - 1];
/*  73 */       int gap = this.match[i] - prev;
/*  74 */       for (int j = 1; j < gap; j++) {
/*  75 */         mVec[count] = prev + j;
/*  76 */         tVec[count] = target;
/*  77 */         count++;
/*     */       } 
/*  79 */       mVec[count] = this.match[i];
/*  80 */       tVec[count] = this.targets[i];
/*  81 */       count++;
/*     */     } 
/*  83 */     this.match = Arrays.copyOf(mVec, count);
/*  84 */     this.targets = Arrays.<InstructionHandle>copyOf(tVec, count);
/*     */   }
/*     */   
/*     */   public Instruction getInstruction() {
/*  88 */     return this.instruction;
/*     */   }
/*     */ 
/*     */   
/*     */   public InstructionList getInstructionList() {
/*  93 */     return new InstructionList(this.instruction);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean matchIsOrdered(int maxGap) {
/* 100 */     for (int i = 1; i < this.matchLength; i++) {
/* 101 */       if (this.match[i] - this.match[i - 1] > maxGap) {
/* 102 */         return false;
/*     */       }
/*     */     } 
/* 105 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void sort(int l, int r) {
/* 112 */     int i = l;
/* 113 */     int j = r;
/*     */     
/* 115 */     int m = this.match[l + r >>> 1];
/*     */     
/*     */     while (true) {
/* 118 */       while (this.match[i] < m) {
/* 119 */         i++;
/*     */       }
/* 121 */       while (m < this.match[j]) {
/* 122 */         j--;
/*     */       }
/* 124 */       if (i <= j) {
/* 125 */         int h = this.match[i];
/* 126 */         this.match[i] = this.match[j];
/* 127 */         this.match[j] = h;
/* 128 */         InstructionHandle h2 = this.targets[i];
/* 129 */         this.targets[i] = this.targets[j];
/* 130 */         this.targets[j] = h2;
/* 131 */         i++;
/* 132 */         j--;
/*     */       } 
/* 134 */       if (i > j) {
/* 135 */         if (l < j) {
/* 136 */           sort(l, j);
/*     */         }
/* 138 */         if (i < r)
/* 139 */           sort(i, r); 
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\SWITCH.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */