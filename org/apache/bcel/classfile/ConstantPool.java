/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.Arrays;
/*     */ import java.util.Iterator;
/*     */ import org.apache.bcel.Const;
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
/*     */ public class ConstantPool
/*     */   implements Cloneable, Node, Iterable<Constant>
/*     */ {
/*     */   private Constant[] constantPool;
/*     */   
/*     */   private static String escape(String str) {
/*  38 */     int len = str.length();
/*  39 */     StringBuilder buf = new StringBuilder(len + 5);
/*  40 */     char[] ch = str.toCharArray();
/*  41 */     for (int i = 0; i < len; i++) {
/*  42 */       switch (ch[i]) {
/*     */         case '\n':
/*  44 */           buf.append("\\n");
/*     */           break;
/*     */         case '\r':
/*  47 */           buf.append("\\r");
/*     */           break;
/*     */         case '\t':
/*  50 */           buf.append("\\t");
/*     */           break;
/*     */         case '\b':
/*  53 */           buf.append("\\b");
/*     */           break;
/*     */         case '"':
/*  56 */           buf.append("\\\"");
/*     */           break;
/*     */         default:
/*  59 */           buf.append(ch[i]); break;
/*     */       } 
/*     */     } 
/*  62 */     return buf.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantPool(Constant[] constantPool) {
/*  71 */     this.constantPool = constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantPool(DataInput input) throws IOException {
/*  82 */     int constantPoolCount = input.readUnsignedShort();
/*  83 */     this.constantPool = new Constant[constantPoolCount];
/*     */ 
/*     */ 
/*     */     
/*  87 */     for (int i = 1; i < constantPoolCount; i++) {
/*  88 */       this.constantPool[i] = Constant.readConstant(input);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  95 */       byte tag = this.constantPool[i].getTag();
/*  96 */       if (tag == 6 || tag == 5) {
/*  97 */         i++;
/*     */       }
/*     */     } 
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
/* 110 */     v.visitConstantPool(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String constantToString(Constant c) throws IllegalArgumentException {
/*     */     String str;
/*     */     int i;
/*     */     ConstantMethodHandle cmh;
/*     */     ConstantMethodType cmt;
/*     */     ConstantInvokeDynamic cid;
/*     */     ConstantDynamic cd;
/* 123 */     byte tag = c.getTag();
/* 124 */     switch (tag) {
/*     */       case 7:
/* 126 */         i = ((ConstantClass)c).getNameIndex();
/* 127 */         c = getConstantUtf8(i);
/* 128 */         str = Utility.compactClassName(((ConstantUtf8)c).getBytes(), false);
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
/* 192 */         return str;case 8: i = ((ConstantString)c).getStringIndex(); c = getConstantUtf8(i); str = "\"" + escape(((ConstantUtf8)c).getBytes()) + "\""; return str;case 1: str = ((ConstantUtf8)c).getBytes(); return str;case 6: str = String.valueOf(((ConstantDouble)c).getBytes()); return str;case 4: str = String.valueOf(((ConstantFloat)c).getBytes()); return str;case 5: str = String.valueOf(((ConstantLong)c).getBytes()); return str;case 3: str = String.valueOf(((ConstantInteger)c).getBytes()); return str;case 12: str = constantToString(((ConstantNameAndType)c).getNameIndex(), (byte)1) + " " + constantToString(((ConstantNameAndType)c).getSignatureIndex(), (byte)1); return str;case 9: case 10: case 11: str = constantToString(((ConstantCP)c).getClassIndex(), (byte)7) + "." + constantToString(((ConstantCP)c).getNameAndTypeIndex(), (byte)12); return str;case 15: cmh = (ConstantMethodHandle)c; str = Const.getMethodHandleName(cmh.getReferenceKind()) + " " + constantToString(cmh.getReferenceIndex(), getConstant(cmh.getReferenceIndex()).getTag()); return str;case 16: cmt = (ConstantMethodType)c; str = constantToString(cmt.getDescriptorIndex(), (byte)1); return str;case 18: cid = (ConstantInvokeDynamic)c; str = cid.getBootstrapMethodAttrIndex() + ":" + constantToString(cid.getNameAndTypeIndex(), (byte)12); return str;case 17: cd = (ConstantDynamic)c; str = cd.getBootstrapMethodAttrIndex() + ":" + constantToString(cd.getNameAndTypeIndex(), (byte)12); return str;case 19: i = ((ConstantModule)c).getNameIndex(); c = getConstantUtf8(i); str = Utility.compactClassName(((ConstantUtf8)c).getBytes(), false); return str;case 20: i = ((ConstantPackage)c).getNameIndex(); c = getConstantUtf8(i); str = Utility.compactClassName(((ConstantUtf8)c).getBytes(), false); return str;
/*     */     } 
/*     */     throw new IllegalArgumentException("Unknown constant type " + tag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String constantToString(int index, byte tag) {
/* 203 */     return constantToString(getConstant(index, tag));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantPool copy() {
/* 210 */     ConstantPool c = null;
/*     */     try {
/* 212 */       c = (ConstantPool)clone();
/* 213 */       c.constantPool = new Constant[this.constantPool.length];
/* 214 */       for (int i = 1; i < this.constantPool.length; i++) {
/* 215 */         if (this.constantPool[i] != null) {
/* 216 */           c.constantPool[i] = this.constantPool[i].copy();
/*     */         }
/*     */       } 
/* 219 */     } catch (CloneNotSupportedException cloneNotSupportedException) {}
/*     */ 
/*     */     
/* 222 */     return c;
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
/*     */   public void dump(DataOutputStream file) throws IOException {
/* 236 */     int size = Math.min(this.constantPool.length, 65535);
/*     */     
/* 238 */     file.writeShort(size);
/* 239 */     for (int i = 1; i < size; i++) {
/* 240 */       if (this.constantPool[i] != null) {
/* 241 */         this.constantPool[i].dump(file);
/*     */       }
/*     */     } 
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
/*     */   public <T extends Constant> T getConstant(int index) throws ClassFormatException {
/* 256 */     return getConstant(index, (Class)Constant.class);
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
/*     */   public <T extends Constant> T getConstant(int index, byte tag) throws ClassFormatException {
/* 270 */     return getConstant(index, tag, (Class)Constant.class);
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
/*     */   public <T extends Constant> T getConstant(int index, byte tag, Class<T> castTo) throws ClassFormatException {
/* 284 */     T c = getConstant(index);
/* 285 */     if (c.getTag() != tag) {
/* 286 */       throw new ClassFormatException("Expected class `" + Const.getConstantName(tag) + "' at index " + index + " and got " + c);
/*     */     }
/* 288 */     return c;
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
/*     */   public <T extends Constant> T getConstant(int index, Class<T> castTo) throws ClassFormatException {
/* 303 */     if (index >= this.constantPool.length || index < 0) {
/* 304 */       throw new ClassFormatException("Invalid constant pool reference: " + index + ". Constant pool size is: " + this.constantPool.length);
/*     */     }
/* 306 */     Constant constant = (Constant)castTo.cast(this.constantPool[index]);
/* 307 */     if (constant == null && index != 0) {
/*     */ 
/*     */       
/* 310 */       Constant prev = this.constantPool[index - 1];
/* 311 */       if (prev == null || (prev.getTag() != 6 && prev.getTag() != 5)) {
/* 312 */         throw new ClassFormatException("Constant pool at index " + index + " is null.");
/*     */       }
/*     */     } 
/* 315 */     return (T)constant;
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
/*     */   public ConstantInteger getConstantInteger(int index) {
/* 327 */     return getConstant(index, (byte)3, ConstantInteger.class);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Constant[] getConstantPool() {
/* 335 */     return this.constantPool;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public String getConstantString(int index, byte tag) throws IllegalArgumentException {
/*     */     int i;
/* 356 */     switch (tag) {
/*     */       case 7:
/* 358 */         i = ((ConstantClass)getConstant(index, ConstantClass.class)).getNameIndex();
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
/* 376 */         return getConstantUtf8(i).getBytes();case 8: i = ((ConstantString)getConstant(index, ConstantString.class)).getStringIndex(); return getConstantUtf8(i).getBytes();case 19: i = ((ConstantModule)getConstant(index, ConstantModule.class)).getNameIndex(); return getConstantUtf8(i).getBytes();case 20: i = ((ConstantPackage)getConstant(index, ConstantPackage.class)).getNameIndex(); return getConstantUtf8(i).getBytes();
/*     */       case 1:
/*     */         return getConstantUtf8(index).getBytes();
/*     */     } 
/*     */     throw new IllegalArgumentException("getConstantString called with illegal tag " + tag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantUtf8 getConstantUtf8(int index) throws ClassFormatException {
/* 388 */     return getConstant(index, (byte)1, ConstantUtf8.class);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLength() {
/* 395 */     return (this.constantPool == null) ? 0 : this.constantPool.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterator<Constant> iterator() {
/* 400 */     return Arrays.<Constant>stream(this.constantPool).iterator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setConstant(int index, Constant constant) {
/* 407 */     this.constantPool[index] = constant;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setConstantPool(Constant[] constantPool) {
/* 414 */     this.constantPool = constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 422 */     StringBuilder buf = new StringBuilder();
/* 423 */     for (int i = 1; i < this.constantPool.length; i++) {
/* 424 */       buf.append(i).append(")").append(this.constantPool[i]).append("\n");
/*     */     }
/* 426 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ConstantPool.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */