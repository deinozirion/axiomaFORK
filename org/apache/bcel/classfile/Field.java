/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.IOException;
/*     */ import java.util.Objects;
/*     */ import org.apache.bcel.generic.Type;
/*     */ import org.apache.bcel.util.BCELComparator;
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
/*     */ public final class Field
/*     */   extends FieldOrMethod
/*     */ {
/*  38 */   public static final Field[] EMPTY_ARRAY = new Field[0];
/*     */   
/*  40 */   private static BCELComparator bcelComparator = new BCELComparator()
/*     */     {
/*     */       public boolean equals(Object o1, Object o2)
/*     */       {
/*  44 */         Field THIS = (Field)o1;
/*  45 */         Field THAT = (Field)o2;
/*  46 */         return (Objects.equals(THIS.getName(), THAT.getName()) && Objects.equals(THIS.getSignature(), THAT.getSignature()));
/*     */       }
/*     */ 
/*     */       
/*     */       public int hashCode(Object o) {
/*  51 */         Field THIS = (Field)o;
/*  52 */         return THIS.getSignature().hashCode() ^ THIS.getName().hashCode();
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  59 */   static final Field[] EMPTY_FIELD_ARRAY = new Field[0];
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BCELComparator getComparator() {
/*  65 */     return bcelComparator;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setComparator(BCELComparator comparator) {
/*  72 */     bcelComparator = comparator;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Field(DataInput file, ConstantPool constantPool) throws IOException, ClassFormatException {
/*  81 */     super(file, constantPool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Field(Field c) {
/*  89 */     super(c);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Field(int accessFlags, int nameIndex, int signatureIndex, Attribute[] attributes, ConstantPool constantPool) {
/* 100 */     super(accessFlags, nameIndex, signatureIndex, attributes, constantPool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(Visitor v) {
/* 111 */     v.visitField(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Field copy(ConstantPool constantPool) {
/* 118 */     return (Field)copy_(constantPool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 129 */     return bcelComparator.equals(this, obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantValue getConstantValue() {
/* 136 */     for (Attribute attribute : getAttributes()) {
/* 137 */       if (attribute.getTag() == 1) {
/* 138 */         return (ConstantValue)attribute;
/*     */       }
/*     */     } 
/* 141 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type getType() {
/* 148 */     return Type.getReturnType(getSignature());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 159 */     return bcelComparator.hashCode(this);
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
/*     */   public String toString() {
/* 174 */     String access = Utility.accessToString(getAccessFlags());
/* 175 */     access = access.isEmpty() ? "" : (access + " ");
/* 176 */     String signature = Utility.signatureToString(getSignature());
/* 177 */     String name = getName();
/* 178 */     StringBuilder buf = new StringBuilder(64);
/* 179 */     buf.append(access).append(signature).append(" ").append(name);
/* 180 */     ConstantValue cv = getConstantValue();
/* 181 */     if (cv != null) {
/* 182 */       buf.append(" = ").append(cv);
/*     */     }
/* 184 */     for (Attribute attribute : getAttributes()) {
/* 185 */       if (!(attribute instanceof ConstantValue)) {
/* 186 */         buf.append(" [").append(attribute).append("]");
/*     */       }
/*     */     } 
/* 189 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\Field.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */