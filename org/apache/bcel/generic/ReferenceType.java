/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import org.apache.bcel.Const;
/*     */ import org.apache.bcel.Repository;
/*     */ import org.apache.bcel.classfile.JavaClass;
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
/*     */ public abstract class ReferenceType
/*     */   extends Type
/*     */ {
/*     */   ReferenceType() {
/*  32 */     super((byte)14, "<null object>");
/*     */   }
/*     */   
/*     */   protected ReferenceType(byte t, String s) {
/*  36 */     super(t, s);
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
/*     */   @Deprecated
/*     */   public ReferenceType firstCommonSuperclass(ReferenceType t) throws ClassNotFoundException {
/*  52 */     if (equals(Type.NULL)) {
/*  53 */       return t;
/*     */     }
/*  55 */     if (t.equals(Type.NULL) || equals(t)) {
/*  56 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  63 */     if (this instanceof ArrayType || t instanceof ArrayType) {
/*  64 */       return Type.OBJECT;
/*     */     }
/*     */     
/*  67 */     return getFirstCommonSuperclassInternal(t);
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
/*     */   public ReferenceType getFirstCommonSuperclass(ReferenceType t) throws ClassNotFoundException {
/*  83 */     if (equals(Type.NULL)) {
/*  84 */       return t;
/*     */     }
/*  86 */     if (t.equals(Type.NULL) || equals(t)) {
/*  87 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  95 */     if (this instanceof ArrayType && t instanceof ArrayType) {
/*  96 */       ArrayType arrType1 = (ArrayType)this;
/*  97 */       ArrayType arrType2 = (ArrayType)t;
/*  98 */       if (arrType1.getDimensions() == arrType2.getDimensions() && arrType1.getBasicType() instanceof ObjectType && arrType2
/*  99 */         .getBasicType() instanceof ObjectType) {
/* 100 */         return new ArrayType(((ObjectType)arrType1.getBasicType()).getFirstCommonSuperclass((ObjectType)arrType2.getBasicType()), arrType1
/* 101 */             .getDimensions());
/*     */       }
/*     */     } 
/* 104 */     if (this instanceof ArrayType || t instanceof ArrayType) {
/* 105 */       return Type.OBJECT;
/*     */     }
/*     */     
/* 108 */     return getFirstCommonSuperclassInternal(t);
/*     */   }
/*     */   
/*     */   private ReferenceType getFirstCommonSuperclassInternal(ReferenceType t) throws ClassNotFoundException {
/* 112 */     if ((this instanceof ObjectType && ((ObjectType)this).referencesInterfaceExact()) || (t instanceof ObjectType && ((ObjectType)t)
/* 113 */       .referencesInterfaceExact())) {
/* 114 */       return Type.OBJECT;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 120 */     ObjectType thiz = (ObjectType)this;
/* 121 */     ObjectType other = (ObjectType)t;
/* 122 */     JavaClass[] thizSups = Repository.getSuperClasses(thiz.getClassName());
/* 123 */     JavaClass[] otherSups = Repository.getSuperClasses(other.getClassName());
/* 124 */     if (thizSups == null || otherSups == null) {
/* 125 */       return null;
/*     */     }
/*     */     
/* 128 */     JavaClass[] thisSups = new JavaClass[thizSups.length + 1];
/* 129 */     JavaClass[] tSups = new JavaClass[otherSups.length + 1];
/* 130 */     System.arraycopy(thizSups, 0, thisSups, 1, thizSups.length);
/* 131 */     System.arraycopy(otherSups, 0, tSups, 1, otherSups.length);
/* 132 */     thisSups[0] = Repository.lookupClass(thiz.getClassName());
/* 133 */     tSups[0] = Repository.lookupClass(other.getClassName());
/* 134 */     for (JavaClass tSup : tSups) {
/* 135 */       for (JavaClass thisSup : thisSups) {
/* 136 */         if (thisSup.equals(tSup)) {
/* 137 */           return ObjectType.getInstance(thisSup.getClassName());
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 142 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAssignmentCompatibleWith(Type t) throws ClassNotFoundException {
/* 153 */     if (!(t instanceof ReferenceType)) {
/* 154 */       return false;
/*     */     }
/* 156 */     ReferenceType T = (ReferenceType)t;
/* 157 */     if (equals(Type.NULL)) {
/* 158 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 163 */     if (this instanceof ObjectType && ((ObjectType)this).referencesClassExact()) {
/*     */ 
/*     */ 
/*     */       
/* 167 */       if (T instanceof ObjectType && ((ObjectType)T).referencesClassExact() && (
/* 168 */         equals(T) || Repository.instanceOf(((ObjectType)this).getClassName(), ((ObjectType)T).getClassName()))) {
/* 169 */         return true;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 174 */       if (T instanceof ObjectType && ((ObjectType)T).referencesInterfaceExact() && 
/* 175 */         Repository.implementationOf(((ObjectType)this).getClassName(), ((ObjectType)T).getClassName())) {
/* 176 */         return true;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 182 */     if (this instanceof ObjectType && ((ObjectType)this).referencesInterfaceExact()) {
/*     */ 
/*     */ 
/*     */       
/* 186 */       if (T instanceof ObjectType && ((ObjectType)T).referencesClassExact() && T.equals(Type.OBJECT)) {
/* 187 */         return true;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 192 */       if (T instanceof ObjectType && ((ObjectType)T).referencesInterfaceExact() && (
/* 193 */         equals(T) || Repository.implementationOf(((ObjectType)this).getClassName(), ((ObjectType)T).getClassName()))) {
/* 194 */         return true;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 200 */     if (this instanceof ArrayType) {
/*     */ 
/*     */ 
/*     */       
/* 204 */       if (T instanceof ObjectType && ((ObjectType)T).referencesClassExact() && T.equals(Type.OBJECT)) {
/* 205 */         return true;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 210 */       if (T instanceof ArrayType) {
/*     */ 
/*     */ 
/*     */         
/* 214 */         Type sc = ((ArrayType)this).getElementType();
/* 215 */         Type tc = ((ArrayType)T).getElementType();
/* 216 */         if (sc instanceof BasicType && tc instanceof BasicType && sc.equals(tc)) {
/* 217 */           return true;
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 222 */         if (tc instanceof ReferenceType && sc instanceof ReferenceType && ((ReferenceType)sc).isAssignmentCompatibleWith(tc)) {
/* 223 */           return true;
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 232 */       if (T instanceof ObjectType && ((ObjectType)T).referencesInterfaceExact()) {
/* 233 */         for (String element : Const.getInterfacesImplementedByArrays()) {
/* 234 */           if (T.equals(ObjectType.getInstance(element))) {
/* 235 */             return true;
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/* 240 */     return false;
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
/*     */   public boolean isCastableTo(Type t) throws ClassNotFoundException {
/* 252 */     if (equals(Type.NULL)) {
/* 253 */       return t instanceof ReferenceType;
/*     */     }
/* 255 */     return isAssignmentCompatibleWith(t);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ReferenceType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */