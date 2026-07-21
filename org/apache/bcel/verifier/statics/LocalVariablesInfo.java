/*    */ package org.apache.bcel.verifier.statics;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import org.apache.bcel.generic.Type;
/*    */ import org.apache.bcel.verifier.exc.AssertionViolatedException;
/*    */ import org.apache.bcel.verifier.exc.LocalVariableInfoInconsistentException;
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
/*    */ public class LocalVariablesInfo
/*    */ {
/*    */   private final LocalVariableInfo[] localVariableInfos;
/*    */   
/*    */   LocalVariablesInfo(int maxLocals) {
/* 35 */     this.localVariableInfos = new LocalVariableInfo[maxLocals];
/* 36 */     Arrays.setAll(this.localVariableInfos, i -> new LocalVariableInfo());
/*    */   }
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
/*    */   public void add(int slot, String name, int startPc, int length, Type type) throws LocalVariableInfoInconsistentException {
/* 54 */     if (slot < 0 || slot >= this.localVariableInfos.length) {
/* 55 */       throw new AssertionViolatedException("Slot number for local variable information out of range.");
/*    */     }
/*    */     
/* 58 */     this.localVariableInfos[slot].add(name, startPc, length, type);
/* 59 */     if (type == Type.LONG) {
/* 60 */       this.localVariableInfos[slot + 1].add(name, startPc, length, LONG_Upper.theInstance());
/*    */     }
/* 62 */     if (type == Type.DOUBLE) {
/* 63 */       this.localVariableInfos[slot + 1].add(name, startPc, length, DOUBLE_Upper.theInstance());
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public LocalVariableInfo getLocalVariableInfo(int slot) {
/* 74 */     if (slot < 0 || slot >= this.localVariableInfos.length) {
/* 75 */       throw new AssertionViolatedException("Slot number for local variable information out of range.");
/*    */     }
/* 77 */     return this.localVariableInfos[slot];
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\statics\LocalVariablesInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */