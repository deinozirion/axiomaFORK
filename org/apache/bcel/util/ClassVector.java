/*    */ package org.apache.bcel.util;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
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
/*    */ @Deprecated
/*    */ public class ClassVector
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 5600397075672780806L;
/*    */   @Deprecated
/* 35 */   protected List<JavaClass> vec = new ArrayList<>();
/*    */ 
/*    */   
/*    */   public void addElement(JavaClass clazz) {
/* 39 */     this.vec.add(clazz);
/*    */   }
/*    */   
/*    */   public JavaClass elementAt(int index) {
/* 43 */     return this.vec.get(index);
/*    */   }
/*    */   
/*    */   public void removeElementAt(int index) {
/* 47 */     this.vec.remove(index);
/*    */   }
/*    */   
/*    */   public JavaClass[] toArray() {
/* 51 */     return this.vec.<JavaClass>toArray(JavaClass.EMPTY_ARRAY);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\ClassVector.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */