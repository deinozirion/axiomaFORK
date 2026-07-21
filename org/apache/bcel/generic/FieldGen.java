/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.stream.Stream;
/*     */ import org.apache.bcel.classfile.AnnotationEntry;
/*     */ import org.apache.bcel.classfile.Annotations;
/*     */ import org.apache.bcel.classfile.Attribute;
/*     */ import org.apache.bcel.classfile.Constant;
/*     */ import org.apache.bcel.classfile.ConstantObject;
/*     */ import org.apache.bcel.classfile.ConstantPool;
/*     */ import org.apache.bcel.classfile.ConstantValue;
/*     */ import org.apache.bcel.classfile.Field;
/*     */ import org.apache.bcel.classfile.Utility;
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
/*     */ public class FieldGen
/*     */   extends FieldGenOrMethodGen
/*     */ {
/*  43 */   private static BCELComparator bcelComparator = new BCELComparator()
/*     */     {
/*     */       public boolean equals(Object o1, Object o2)
/*     */       {
/*  47 */         FieldGen THIS = (FieldGen)o1;
/*  48 */         FieldGen THAT = (FieldGen)o2;
/*  49 */         return (Objects.equals(THIS.getName(), THAT.getName()) && Objects.equals(THIS.getSignature(), THAT.getSignature()));
/*     */       }
/*     */ 
/*     */       
/*     */       public int hashCode(Object o) {
/*  54 */         FieldGen THIS = (FieldGen)o;
/*  55 */         return THIS.getSignature().hashCode() ^ THIS.getName().hashCode();
/*     */       }
/*     */     };
/*     */   
/*     */   private Object value;
/*     */   private List<FieldObserver> observers;
/*     */   
/*     */   public static BCELComparator getComparator() {
/*  63 */     return bcelComparator;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setComparator(BCELComparator comparator) {
/*  70 */     bcelComparator = comparator;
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
/*     */   public FieldGen(Field field, ConstantPoolGen cp) {
/*  84 */     this(field.getAccessFlags(), Type.getType(field.getSignature()), field.getName(), cp);
/*  85 */     Attribute[] attrs = field.getAttributes();
/*  86 */     for (Attribute attr : attrs) {
/*  87 */       if (attr instanceof ConstantValue) {
/*  88 */         setValue(((ConstantValue)attr).getConstantValueIndex());
/*  89 */       } else if (attr instanceof Annotations) {
/*  90 */         Annotations runtimeAnnotations = (Annotations)attr;
/*  91 */         runtimeAnnotations.forEach(element -> addAnnotationEntry(new AnnotationEntryGen(element, cp, false)));
/*     */       } else {
/*  93 */         addAttribute(attr);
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
/*     */   public FieldGen(int accessFlags, Type type, String name, ConstantPoolGen cp) {
/* 108 */     super(accessFlags);
/* 109 */     setType(type);
/* 110 */     setName(name);
/* 111 */     setConstantPool(cp);
/*     */   }
/*     */   
/*     */   private void addAnnotationsAsAttribute(ConstantPoolGen cp) {
/* 115 */     Stream.<Attribute>of(AnnotationEntryGen.getAnnotationAttributes(cp, getAnnotationEntries())).forEach(this::addAttribute);
/*     */   }
/*     */   
/*     */   private int addConstant() {
/* 119 */     switch (getType().getType()) {
/*     */       case 4:
/*     */       case 5:
/*     */       case 8:
/*     */       case 9:
/*     */       case 10:
/* 125 */         return getConstantPool().addInteger(((Integer)this.value).intValue());
/*     */       case 6:
/* 127 */         return getConstantPool().addFloat(((Float)this.value).floatValue());
/*     */       case 7:
/* 129 */         return getConstantPool().addDouble(((Double)this.value).doubleValue());
/*     */       case 11:
/* 131 */         return getConstantPool().addLong(((Long)this.value).longValue());
/*     */       case 14:
/* 133 */         return getConstantPool().addString((String)this.value);
/*     */     } 
/* 135 */     throw new IllegalStateException("Unhandled : " + getType().getType());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addObserver(FieldObserver o) {
/* 143 */     if (this.observers == null) {
/* 144 */       this.observers = new ArrayList<>();
/*     */     }
/* 146 */     this.observers.add(o);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelInitValue() {
/* 153 */     this.value = null;
/*     */   }
/*     */   
/*     */   private void checkType(Type atype) {
/* 157 */     Type superType = getType();
/* 158 */     if (superType == null) {
/* 159 */       throw new ClassGenException("You haven't defined the type of the field yet");
/*     */     }
/* 161 */     if (!isFinal()) {
/* 162 */       throw new ClassGenException("Only final fields may have an initial value!");
/*     */     }
/* 164 */     if (!superType.equals(atype)) {
/* 165 */       throw new ClassGenException("Types are not compatible: " + superType + " vs. " + atype);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FieldGen copy(ConstantPoolGen cp) {
/* 173 */     FieldGen fg = (FieldGen)clone();
/* 174 */     fg.setConstantPool(cp);
/* 175 */     return fg;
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
/* 186 */     return bcelComparator.equals(this, obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Field getField() {
/* 193 */     String signature = getSignature();
/* 194 */     int nameIndex = getConstantPool().addUtf8(getName());
/* 195 */     int signatureIndex = getConstantPool().addUtf8(signature);
/* 196 */     if (this.value != null) {
/* 197 */       checkType(getType());
/* 198 */       int index = addConstant();
/* 199 */       addAttribute((Attribute)new ConstantValue(getConstantPool().addUtf8("ConstantValue"), 2, index, getConstantPool().getConstantPool()));
/*     */     } 
/* 201 */     addAnnotationsAsAttribute(getConstantPool());
/* 202 */     return new Field(getAccessFlags(), nameIndex, signatureIndex, getAttributes(), getConstantPool().getConstantPool());
/*     */   }
/*     */   
/*     */   public String getInitValue() {
/* 206 */     if (this.value != null) {
/* 207 */       return this.value.toString();
/*     */     }
/* 209 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSignature() {
/* 214 */     return getType().getSignature();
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
/* 225 */     return bcelComparator.hashCode(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeObserver(FieldObserver o) {
/* 232 */     if (this.observers != null) {
/* 233 */       this.observers.remove(o);
/*     */     }
/*     */   }
/*     */   
/*     */   public void setInitValue(boolean b) {
/* 238 */     checkType(Type.BOOLEAN);
/* 239 */     if (b) {
/* 240 */       this.value = Integer.valueOf(1);
/*     */     }
/*     */   }
/*     */   
/*     */   public void setInitValue(byte b) {
/* 245 */     checkType(Type.BYTE);
/* 246 */     if (b != 0) {
/* 247 */       this.value = Integer.valueOf(b);
/*     */     }
/*     */   }
/*     */   
/*     */   public void setInitValue(char c) {
/* 252 */     checkType(Type.CHAR);
/* 253 */     if (c != '\000') {
/* 254 */       this.value = Integer.valueOf(c);
/*     */     }
/*     */   }
/*     */   
/*     */   public void setInitValue(double d) {
/* 259 */     checkType(Type.DOUBLE);
/* 260 */     if (d != 0.0D) {
/* 261 */       this.value = Double.valueOf(d);
/*     */     }
/*     */   }
/*     */   
/*     */   public void setInitValue(float f) {
/* 266 */     checkType(Type.FLOAT);
/* 267 */     if (f != 0.0D) {
/* 268 */       this.value = Float.valueOf(f);
/*     */     }
/*     */   }
/*     */   
/*     */   public void setInitValue(int i) {
/* 273 */     checkType(Type.INT);
/* 274 */     if (i != 0) {
/* 275 */       this.value = Integer.valueOf(i);
/*     */     }
/*     */   }
/*     */   
/*     */   public void setInitValue(long l) {
/* 280 */     checkType(Type.LONG);
/* 281 */     if (l != 0L) {
/* 282 */       this.value = Long.valueOf(l);
/*     */     }
/*     */   }
/*     */   
/*     */   public void setInitValue(short s) {
/* 287 */     checkType(Type.SHORT);
/* 288 */     if (s != 0) {
/* 289 */       this.value = Integer.valueOf(s);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInitValue(String str) {
/* 297 */     checkType(ObjectType.getInstance("java.lang.String"));
/* 298 */     if (str != null) {
/* 299 */       this.value = str;
/*     */     }
/*     */   }
/*     */   
/*     */   private void setValue(int index) {
/* 304 */     ConstantPool cp = getConstantPool().getConstantPool();
/* 305 */     Constant c = cp.getConstant(index);
/* 306 */     this.value = ((ConstantObject)c).getConstantValue(cp);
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
/*     */   public final String toString() {
/* 319 */     String access = Utility.accessToString(getAccessFlags());
/* 320 */     access = access.isEmpty() ? "" : (access + " ");
/* 321 */     String signature = getType().toString();
/* 322 */     String name = getName();
/* 323 */     StringBuilder buf = new StringBuilder(32);
/* 324 */     buf.append(access).append(signature).append(" ").append(name);
/* 325 */     String value = getInitValue();
/* 326 */     if (value != null) {
/* 327 */       buf.append(" = ").append(value);
/*     */     }
/* 329 */     return buf.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update() {
/* 337 */     if (this.observers != null)
/* 338 */       for (FieldObserver observer : this.observers)
/* 339 */         observer.notify(this);  
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\FieldGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */