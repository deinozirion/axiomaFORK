/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.Objects;
/*     */ import org.apache.bcel.Const;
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
/*     */ public abstract class Constant
/*     */   implements Cloneable, Node
/*     */ {
/*  33 */   private static BCELComparator bcelComparator = new BCELComparator()
/*     */     {
/*     */       public boolean equals(Object o1, Object o2)
/*     */       {
/*  37 */         Constant THIS = (Constant)o1;
/*  38 */         Constant THAT = (Constant)o2;
/*  39 */         return Objects.equals(THIS.toString(), THAT.toString());
/*     */       }
/*     */ 
/*     */       
/*     */       public int hashCode(Object o) {
/*  44 */         Constant THIS = (Constant)o;
/*  45 */         return THIS.toString().hashCode();
/*     */       }
/*     */     };
/*     */   
/*     */   @java.lang.Deprecated
/*     */   protected byte tag;
/*     */   
/*     */   public static BCELComparator getComparator() {
/*  53 */     return bcelComparator;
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
/*     */   public static Constant readConstant(DataInput dataInput) throws IOException, ClassFormatException {
/*  66 */     byte b = dataInput.readByte();
/*  67 */     switch (b) {
/*     */       case 7:
/*  69 */         return new ConstantClass(dataInput);
/*     */       case 9:
/*  71 */         return new ConstantFieldref(dataInput);
/*     */       case 10:
/*  73 */         return new ConstantMethodref(dataInput);
/*     */       case 11:
/*  75 */         return new ConstantInterfaceMethodref(dataInput);
/*     */       case 8:
/*  77 */         return new ConstantString(dataInput);
/*     */       case 3:
/*  79 */         return new ConstantInteger(dataInput);
/*     */       case 4:
/*  81 */         return new ConstantFloat(dataInput);
/*     */       case 5:
/*  83 */         return new ConstantLong(dataInput);
/*     */       case 6:
/*  85 */         return new ConstantDouble(dataInput);
/*     */       case 12:
/*  87 */         return new ConstantNameAndType(dataInput);
/*     */       case 1:
/*  89 */         return ConstantUtf8.getInstance(dataInput);
/*     */       case 15:
/*  91 */         return new ConstantMethodHandle(dataInput);
/*     */       case 16:
/*  93 */         return new ConstantMethodType(dataInput);
/*     */       case 17:
/*  95 */         return new ConstantDynamic(dataInput);
/*     */       case 18:
/*  97 */         return new ConstantInvokeDynamic(dataInput);
/*     */       case 19:
/*  99 */         return new ConstantModule(dataInput);
/*     */       case 20:
/* 101 */         return new ConstantPackage(dataInput);
/*     */     } 
/* 103 */     throw new ClassFormatException("Invalid byte tag in constant pool: " + b);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setComparator(BCELComparator comparator) {
/* 111 */     bcelComparator = comparator;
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
/*     */   
/*     */   Constant(byte tag) {
/* 128 */     this.tag = tag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void accept(Visitor paramVisitor);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object clone() {
/*     */     try {
/* 143 */       return super.clone();
/* 144 */     } catch (CloneNotSupportedException e) {
/* 145 */       throw new Error("Clone Not Supported");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Constant copy() {
/*     */     try {
/* 154 */       return (Constant)super.clone();
/* 155 */     } catch (CloneNotSupportedException cloneNotSupportedException) {
/*     */ 
/*     */       
/* 158 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void dump(DataOutputStream paramDataOutputStream) throws IOException;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 171 */     return bcelComparator.equals(this, obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final byte getTag() {
/* 178 */     return this.tag;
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
/* 189 */     return bcelComparator.hashCode(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 197 */     return Const.getConstantName(this.tag) + "[" + this.tag + "]";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\Constant.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */