/*    */ package org.apache.bcel.util;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import org.apache.bcel.classfile.JavaClass;
/*    */ import org.apache.commons.lang3.ArrayUtils;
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
/*    */ public class ClassSet
/*    */ {
/* 32 */   private final Map<String, JavaClass> map = new HashMap<>();
/*    */   
/*    */   public boolean add(JavaClass clazz) {
/* 35 */     return (this.map.putIfAbsent(clazz.getClassName(), clazz) != null);
/*    */   }
/*    */   
/*    */   public boolean empty() {
/* 39 */     return this.map.isEmpty();
/*    */   }
/*    */   
/*    */   public String[] getClassNames() {
/* 43 */     return (String[])this.map.keySet().toArray((Object[])ArrayUtils.EMPTY_STRING_ARRAY);
/*    */   }
/*    */   
/*    */   public void remove(JavaClass clazz) {
/* 47 */     this.map.remove(clazz.getClassName());
/*    */   }
/*    */   
/*    */   public JavaClass[] toArray() {
/* 51 */     return (JavaClass[])this.map.values().toArray((Object[])JavaClass.EMPTY_ARRAY);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\ClassSet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */