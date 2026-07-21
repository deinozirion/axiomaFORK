/*    */ package org.apache.bcel.util;
/*    */ 
/*    */ import java.util.Stack;
/*    */ import org.apache.bcel.classfile.JavaClass;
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
/*    */ public class ClassStack
/*    */ {
/* 30 */   private final Stack<JavaClass> stack = new Stack<>();
/*    */   
/*    */   public boolean empty() {
/* 33 */     return this.stack.empty();
/*    */   }
/*    */   
/*    */   public JavaClass pop() {
/* 37 */     return this.stack.pop();
/*    */   }
/*    */   
/*    */   public void push(JavaClass clazz) {
/* 41 */     this.stack.push(clazz);
/*    */   }
/*    */   
/*    */   public JavaClass top() {
/* 45 */     return this.stack.peek();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\ClassStack.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */