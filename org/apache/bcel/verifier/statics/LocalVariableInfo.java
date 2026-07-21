/*     */ package org.apache.bcel.verifier.statics;
/*     */ 
/*     */ import java.util.Hashtable;
/*     */ import org.apache.bcel.generic.Type;
/*     */ import org.apache.bcel.verifier.exc.LocalVariableInfoInconsistentException;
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
/*     */ public class LocalVariableInfo
/*     */ {
/*  31 */   private final Hashtable<String, Type> types = new Hashtable<>();
/*     */ 
/*     */   
/*  34 */   private final Hashtable<String, String> names = new Hashtable<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void add(int offset, String name, Type t) throws LocalVariableInfoInconsistentException {
/*  42 */     if (getName(offset) != null && !getName(offset).equals(name)) {
/*  43 */       throw new LocalVariableInfoInconsistentException("At bytecode offset '" + offset + "' a local variable has two different names: '" + 
/*  44 */           getName(offset) + "' and '" + name + "'.");
/*     */     }
/*  46 */     if (getType(offset) != null && !getType(offset).equals(t)) {
/*  47 */       throw new LocalVariableInfoInconsistentException("At bytecode offset '" + offset + "' a local variable has two different types: '" + 
/*  48 */           getType(offset) + "' and '" + t + "'.");
/*     */     }
/*  50 */     setName(offset, name);
/*  51 */     setType(offset, t);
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
/*     */   public void add(String name, int startPc, int length, Type type) throws LocalVariableInfoInconsistentException {
/*  65 */     for (int i = startPc; i <= startPc + length; i++) {
/*  66 */       add(i, name, type);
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
/*     */   public String getName(int offset) {
/*  79 */     return this.names.get(Integer.toString(offset));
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
/*     */   public Type getType(int offset) {
/*  91 */     return this.types.get(Integer.toString(offset));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void setName(int offset, String name) {
/*  98 */     this.names.put(Integer.toString(offset), name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void setType(int offset, Type t) {
/* 105 */     this.types.put(Integer.toString(offset), t);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\statics\LocalVariableInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */