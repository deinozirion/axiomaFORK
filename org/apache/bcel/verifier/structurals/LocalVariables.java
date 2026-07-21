/*     */ package org.apache.bcel.verifier.structurals;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import org.apache.bcel.generic.ReferenceType;
/*     */ import org.apache.bcel.generic.Type;
/*     */ import org.apache.bcel.verifier.exc.AssertionViolatedException;
/*     */ import org.apache.bcel.verifier.exc.StructuralCodeConstraintException;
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
/*     */ public class LocalVariables
/*     */   implements Cloneable
/*     */ {
/*     */   private final Type[] locals;
/*     */   
/*     */   public LocalVariables(int localVariableCount) {
/*  40 */     this.locals = new Type[localVariableCount];
/*  41 */     Arrays.fill((Object[])this.locals, Type.UNKNOWN);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object clone() {
/*  50 */     LocalVariables lvs = new LocalVariables(this.locals.length);
/*  51 */     System.arraycopy(this.locals, 0, lvs.locals, 0, this.locals.length);
/*  52 */     return lvs;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/*  60 */     if (!(o instanceof LocalVariables)) {
/*  61 */       return false;
/*     */     }
/*  63 */     LocalVariables lv = (LocalVariables)o;
/*  64 */     if (this.locals.length != lv.locals.length) {
/*  65 */       return false;
/*     */     }
/*  67 */     for (int i = 0; i < this.locals.length; i++) {
/*  68 */       if (!this.locals[i].equals(lv.locals[i]))
/*     */       {
/*  70 */         return false;
/*     */       }
/*     */     } 
/*  73 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type get(int slotIndex) {
/*  83 */     return this.locals[slotIndex];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LocalVariables getClone() {
/*  92 */     return (LocalVariables)clone();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 100 */     return this.locals.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initializeObject(UninitializedObjectType uninitializedObjectType) {
/* 110 */     for (int i = 0; i < this.locals.length; i++) {
/* 111 */       if (this.locals[i] == uninitializedObjectType) {
/* 112 */         this.locals[i] = (Type)uninitializedObjectType.getInitialized();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int maxLocals() {
/* 123 */     return this.locals.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void merge(LocalVariables localVariable) {
/* 134 */     if (this.locals.length != localVariable.locals.length) {
/* 135 */       throw new AssertionViolatedException("Merging LocalVariables of different size?!? From different methods or what?!?");
/*     */     }
/*     */     
/* 138 */     for (int i = 0; i < this.locals.length; i++) {
/* 139 */       merge(localVariable, i);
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
/*     */   private void merge(LocalVariables lv, int i) {
/*     */     try {
/* 153 */       if (!(this.locals[i] instanceof UninitializedObjectType) && lv.locals[i] instanceof UninitializedObjectType) {
/* 154 */         throw new StructuralCodeConstraintException("Backwards branch with an uninitialized object in the local variables detected.");
/*     */       }
/*     */       
/* 157 */       if (!this.locals[i].equals(lv.locals[i]) && this.locals[i] instanceof UninitializedObjectType && lv.locals[i] instanceof UninitializedObjectType) {
/* 158 */         throw new StructuralCodeConstraintException("Backwards branch with an uninitialized object in the local variables detected.");
/*     */       }
/*     */       
/* 161 */       if (this.locals[i] instanceof UninitializedObjectType && !(lv.locals[i] instanceof UninitializedObjectType)) {
/* 162 */         this.locals[i] = (Type)((UninitializedObjectType)this.locals[i]).getInitialized();
/*     */       }
/* 164 */       if (this.locals[i] instanceof ReferenceType && lv.locals[i] instanceof ReferenceType) {
/* 165 */         if (!this.locals[i].equals(lv.locals[i])) {
/* 166 */           ReferenceType referenceType = ((ReferenceType)this.locals[i]).getFirstCommonSuperclass((ReferenceType)lv.locals[i]);
/*     */           
/* 168 */           if (referenceType == null)
/*     */           {
/* 170 */             throw new AssertionViolatedException("Could not load all the super classes of '" + this.locals[i] + "' and '" + lv.locals[i] + "'.");
/*     */           }
/* 172 */           this.locals[i] = (Type)referenceType;
/*     */         } 
/* 174 */       } else if (!this.locals[i].equals(lv.locals[i])) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 180 */         this.locals[i] = Type.UNKNOWN;
/*     */       } 
/* 182 */     } catch (ClassNotFoundException e) {
/*     */       
/* 184 */       throw new AssertionViolatedException("Missing class: " + e, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(int slotIndex, Type type) {
/* 195 */     if (type == Type.BYTE || type == Type.SHORT || type == Type.BOOLEAN || type == Type.CHAR) {
/* 196 */       throw new AssertionViolatedException("LocalVariables do not know about '" + type + "'. Use Type.INT instead.");
/*     */     }
/* 198 */     this.locals[slotIndex] = type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 206 */     StringBuilder sb = new StringBuilder();
/* 207 */     for (int i = 0; i < this.locals.length; i++) {
/* 208 */       sb.append(Integer.toString(i));
/* 209 */       sb.append(": ");
/* 210 */       sb.append(this.locals[i]);
/* 211 */       sb.append("\n");
/*     */     } 
/* 213 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\structurals\LocalVariables.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */