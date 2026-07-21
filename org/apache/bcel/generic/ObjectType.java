/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import org.apache.bcel.Repository;
/*     */ import org.apache.bcel.classfile.JavaClass;
/*     */ import org.apache.bcel.classfile.Utility;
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
/*     */ public class ObjectType
/*     */   extends ReferenceType
/*     */ {
/*     */   private final String className;
/*     */   
/*     */   public static ObjectType getInstance(String className) {
/*  33 */     return new ObjectType(className);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectType(String className) {
/*  42 */     super((byte)14, "L" + className.replace('.', '/') + ";");
/*  43 */     this.className = Utility.pathToPackage(className);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean accessibleTo(ObjectType accessor) throws ClassNotFoundException {
/*  52 */     JavaClass jc = Repository.lookupClass(this.className);
/*  53 */     if (jc.isPublic()) {
/*  54 */       return true;
/*     */     }
/*  56 */     JavaClass acc = Repository.lookupClass(accessor.className);
/*  57 */     return acc.getPackageName().equals(jc.getPackageName());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object type) {
/*  65 */     return (type instanceof ObjectType && ((ObjectType)type).className.equals(this.className));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getClassName() {
/*  72 */     return this.className;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  80 */     return this.className.hashCode();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public boolean referencesClass() {
/*     */     try {
/*  92 */       JavaClass jc = Repository.lookupClass(this.className);
/*  93 */       return jc.isClass();
/*  94 */     } catch (ClassNotFoundException e) {
/*  95 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean referencesClassExact() throws ClassNotFoundException {
/* 106 */     JavaClass jc = Repository.lookupClass(this.className);
/* 107 */     return jc.isClass();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public boolean referencesInterface() {
/*     */     try {
/* 119 */       JavaClass jc = Repository.lookupClass(this.className);
/* 120 */       return !jc.isClass();
/* 121 */     } catch (ClassNotFoundException e) {
/* 122 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean referencesInterfaceExact() throws ClassNotFoundException {
/* 133 */     JavaClass jc = Repository.lookupClass(this.className);
/* 134 */     return !jc.isClass();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean subclassOf(ObjectType superclass) throws ClassNotFoundException {
/* 143 */     if (referencesInterfaceExact() || superclass.referencesInterfaceExact()) {
/* 144 */       return false;
/*     */     }
/* 146 */     return Repository.instanceOf(this.className, superclass.className);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ObjectType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */