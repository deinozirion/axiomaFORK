/*    */ package org.apache.bcel.util;
/*    */ 
/*    */ import java.util.LinkedList;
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
/*    */ public class ClassQueue
/*    */ {
/*    */   @Deprecated
/* 31 */   protected LinkedList<JavaClass> vec = new LinkedList<>();
/*    */ 
/*    */   
/*    */   public JavaClass dequeue() {
/* 35 */     return this.vec.removeFirst();
/*    */   }
/*    */   
/*    */   public boolean empty() {
/* 39 */     return this.vec.isEmpty();
/*    */   }
/*    */   
/*    */   public void enqueue(JavaClass clazz) {
/* 43 */     this.vec.addLast(clazz);
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 48 */     return this.vec.toString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\ClassQueue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */