/*     */ package org.apache.bcel.verifier.structurals;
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
/*     */ public class Frame
/*     */ {
/*     */   @Deprecated
/*     */   protected static UninitializedObjectType _this;
/*     */   private final LocalVariables locals;
/*     */   private final OperandStack stack;
/*     */   
/*     */   public static UninitializedObjectType getThis() {
/*  39 */     return _this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setThis(UninitializedObjectType _this) {
/*  47 */     Frame._this = _this;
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
/*     */   public Frame(int maxLocals, int maxStack) {
/*  64 */     this.locals = new LocalVariables(maxLocals);
/*  65 */     this.stack = new OperandStack(maxStack);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Frame(LocalVariables locals, OperandStack stack) {
/*  72 */     this.locals = locals;
/*  73 */     this.stack = stack;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Object clone() {
/*  81 */     return new Frame(this.locals.getClone(), this.stack.getClone());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/*  89 */     if (!(o instanceof Frame)) {
/*  90 */       return false;
/*     */     }
/*  92 */     Frame f = (Frame)o;
/*  93 */     return (this.stack.equals(f.stack) && this.locals.equals(f.locals));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Frame getClone() {
/* 100 */     return (Frame)clone();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LocalVariables getLocals() {
/* 107 */     return this.locals;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OperandStack getStack() {
/* 114 */     return this.stack;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 122 */     return this.stack.hashCode() ^ this.locals.hashCode();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 130 */     String s = "Local Variables:\n";
/* 131 */     s = s + this.locals;
/* 132 */     s = s + "OperandStack:\n";
/* 133 */     s = s + this.stack;
/* 134 */     return s;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\structurals\Frame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */