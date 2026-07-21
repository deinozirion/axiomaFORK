/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import org.apache.bcel.classfile.AccessFlags;
/*     */ import org.apache.bcel.classfile.Attribute;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class FieldGenOrMethodGen
/*     */   extends AccessFlags
/*     */   implements NamedAndTyped, Cloneable
/*     */ {
/*     */   @Deprecated
/*     */   protected String name;
/*     */   @Deprecated
/*     */   protected Type type;
/*     */   @Deprecated
/*     */   protected ConstantPoolGen cp;
/*  50 */   private final List<Attribute> attributeList = new ArrayList<>();
/*     */ 
/*     */   
/*  53 */   private final List<AnnotationEntryGen> annotationList = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   protected FieldGenOrMethodGen() {}
/*     */ 
/*     */ 
/*     */   
/*     */   protected FieldGenOrMethodGen(int accessFlags) {
/*  62 */     super(accessFlags);
/*     */   }
/*     */   
/*     */   protected void addAll(Attribute[] attrs) {
/*  66 */     Collections.addAll(this.attributeList, attrs);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addAnnotationEntry(AnnotationEntryGen ag) {
/*  73 */     this.annotationList.add(ag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addAttribute(Attribute a) {
/*  83 */     this.attributeList.add(a);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object clone() {
/*     */     try {
/*  89 */       return super.clone();
/*  90 */     } catch (CloneNotSupportedException e) {
/*  91 */       throw new Error("Clone Not Supported");
/*     */     } 
/*     */   }
/*     */   
/*     */   public AnnotationEntryGen[] getAnnotationEntries() {
/*  96 */     return this.annotationList.<AnnotationEntryGen>toArray(AnnotationEntryGen.EMPTY_ARRAY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute[] getAttributes() {
/* 103 */     return this.attributeList.<Attribute>toArray(Attribute.EMPTY_ARRAY);
/*     */   }
/*     */   
/*     */   public ConstantPoolGen getConstantPool() {
/* 107 */     return this.cp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 115 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract String getSignature();
/*     */ 
/*     */ 
/*     */   
/*     */   public Type getType() {
/* 125 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeAnnotationEntries() {
/* 132 */     this.annotationList.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeAnnotationEntry(AnnotationEntryGen ag) {
/* 139 */     this.annotationList.remove(ag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeAttribute(Attribute a) {
/* 146 */     this.attributeList.remove(a);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeAttributes() {
/* 153 */     this.attributeList.clear();
/*     */   }
/*     */   
/*     */   public void setConstantPool(ConstantPoolGen cp) {
/* 157 */     this.cp = cp;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/* 162 */     this.name = name;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setType(Type type) {
/* 167 */     if (type.getType() == 16) {
/* 168 */       throw new IllegalArgumentException("Type can not be " + type);
/*     */     }
/* 170 */     this.type = type;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\FieldGenOrMethodGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */