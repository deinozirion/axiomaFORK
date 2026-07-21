/*     */ package org.apache.bcel.verifier.structurals;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import org.apache.bcel.generic.ObjectType;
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
/*     */ public class OperandStack
/*     */   implements Cloneable
/*     */ {
/*  34 */   private ArrayList<Type> stack = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   private final int maxStack;
/*     */ 
/*     */ 
/*     */   
/*     */   public OperandStack(int maxStack) {
/*  43 */     this.maxStack = maxStack;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OperandStack(int maxStack, ObjectType obj) {
/*  50 */     this.maxStack = maxStack;
/*  51 */     push((Type)obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/*  58 */     this.stack = new ArrayList<>();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object clone() {
/*  67 */     OperandStack newstack = new OperandStack(this.maxStack);
/*     */     
/*  69 */     ArrayList<Type> clone = (ArrayList<Type>)this.stack.clone();
/*  70 */     newstack.stack = clone;
/*  71 */     return newstack;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/*  79 */     if (!(o instanceof OperandStack)) {
/*  80 */       return false;
/*     */     }
/*  82 */     OperandStack s = (OperandStack)o;
/*  83 */     return this.stack.equals(s.stack);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OperandStack getClone() {
/*  92 */     return (OperandStack)clone();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 100 */     return this.stack.hashCode();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initializeObject(UninitializedObjectType u) {
/* 107 */     for (int i = 0; i < this.stack.size(); i++) {
/* 108 */       if (this.stack.get(i) == u) {
/* 109 */         this.stack.set(i, u.getInitialized());
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 118 */     return this.stack.isEmpty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int maxStack() {
/* 125 */     return this.maxStack;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void merge(OperandStack s) {
/*     */     try {
/* 134 */       if (slotsUsed() != s.slotsUsed() || size() != s.size()) {
/* 135 */         throw new StructuralCodeConstraintException("Cannot merge stacks of different size:\nOperandStack A:\n" + this + "\nOperandStack B:\n" + s);
/*     */       }
/*     */       
/* 138 */       for (int i = 0; i < size(); i++) {
/*     */ 
/*     */         
/* 141 */         if (!(this.stack.get(i) instanceof UninitializedObjectType) && s.stack.get(i) instanceof UninitializedObjectType) {
/* 142 */           throw new StructuralCodeConstraintException("Backwards branch with an uninitialized object on the stack detected.");
/*     */         }
/*     */ 
/*     */         
/* 146 */         if (!((Type)this.stack.get(i)).equals(s.stack.get(i)) && this.stack.get(i) instanceof UninitializedObjectType && 
/* 147 */           !(s.stack.get(i) instanceof UninitializedObjectType)) {
/* 148 */           throw new StructuralCodeConstraintException("Backwards branch with an uninitialized object on the stack detected.");
/*     */         }
/*     */         
/* 151 */         if (this.stack.get(i) instanceof UninitializedObjectType && !(s.stack.get(i) instanceof UninitializedObjectType))
/*     */         {
/* 153 */           this.stack.set(i, ((UninitializedObjectType)this.stack.get(i)).getInitialized());
/*     */         }
/* 155 */         if (!((Type)this.stack.get(i)).equals(s.stack.get(i))) {
/* 156 */           if (!(this.stack.get(i) instanceof ReferenceType) || !(s.stack.get(i) instanceof ReferenceType)) {
/* 157 */             throw new StructuralCodeConstraintException("Cannot merge stacks of different types:\nStack A:\n" + this + "\nStack B:\n" + s);
/*     */           }
/* 159 */           this.stack.set(i, ((ReferenceType)this.stack.get(i)).getFirstCommonSuperclass((ReferenceType)s.stack.get(i)));
/*     */         } 
/*     */       } 
/* 162 */     } catch (ClassNotFoundException e) {
/*     */       
/* 164 */       throw new AssertionViolatedException("Missing class: " + e, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type peek() {
/* 172 */     return peek(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type peek(int i) {
/* 180 */     return this.stack.get(size() - i - 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type pop() {
/* 187 */     return this.stack.remove(size() - 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type pop(int count) {
/* 196 */     for (int j = 0; j < count; j++) {
/* 197 */       pop();
/*     */     }
/* 199 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void push(Type type) {
/* 206 */     if (type == null) {
/* 207 */       throw new AssertionViolatedException("Cannot push NULL onto OperandStack.");
/*     */     }
/* 209 */     if (type == Type.BOOLEAN || type == Type.CHAR || type == Type.BYTE || type == Type.SHORT) {
/* 210 */       throw new AssertionViolatedException("The OperandStack does not know about '" + type + "'; use Type.INT instead.");
/*     */     }
/* 212 */     if (slotsUsed() >= this.maxStack) {
/* 213 */       throw new AssertionViolatedException("OperandStack too small, should have thrown proper Exception elsewhere. Stack: " + this);
/*     */     }
/* 215 */     this.stack.add(type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int size() {
/* 222 */     return this.stack.size();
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
/*     */   public int slotsUsed() {
/* 235 */     int slots = 0;
/* 236 */     for (int i = 0; i < this.stack.size(); i++) {
/* 237 */       slots += peek(i).getSize();
/*     */     }
/* 239 */     return slots;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 247 */     StringBuilder sb = new StringBuilder();
/* 248 */     sb.append("Slots used: ");
/* 249 */     sb.append(slotsUsed());
/* 250 */     sb.append(" MaxStack: ");
/* 251 */     sb.append(this.maxStack);
/* 252 */     sb.append(".\n");
/* 253 */     for (int i = 0; i < size(); i++) {
/* 254 */       sb.append(peek(i));
/* 255 */       sb.append(" (Size: ");
/* 256 */       sb.append(String.valueOf(peek(i).getSize()));
/* 257 */       sb.append(")\n");
/*     */     } 
/* 259 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\structurals\OperandStack.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */