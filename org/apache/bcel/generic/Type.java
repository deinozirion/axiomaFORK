/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import org.apache.bcel.classfile.ClassFormatException;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class Type
/*     */ {
/*  37 */   public static final BasicType VOID = new BasicType((byte)12);
/*     */   
/*  39 */   public static final BasicType BOOLEAN = new BasicType((byte)4);
/*  40 */   public static final BasicType INT = new BasicType((byte)10);
/*  41 */   public static final BasicType SHORT = new BasicType((byte)9);
/*  42 */   public static final BasicType BYTE = new BasicType((byte)8);
/*  43 */   public static final BasicType LONG = new BasicType((byte)11);
/*  44 */   public static final BasicType DOUBLE = new BasicType((byte)7);
/*  45 */   public static final BasicType FLOAT = new BasicType((byte)6);
/*  46 */   public static final BasicType CHAR = new BasicType((byte)5);
/*  47 */   public static final ObjectType OBJECT = new ObjectType("java.lang.Object");
/*  48 */   public static final ObjectType CLASS = new ObjectType("java.lang.Class");
/*  49 */   public static final ObjectType STRING = new ObjectType("java.lang.String");
/*  50 */   public static final ObjectType STRINGBUFFER = new ObjectType("java.lang.StringBuffer");
/*  51 */   public static final ObjectType THROWABLE = new ObjectType("java.lang.Throwable");
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  56 */   public static final Type[] NO_ARGS = new Type[0];
/*  57 */   public static final ReferenceType NULL = new ReferenceType() {
/*     */     
/*     */     };
/*  60 */   public static final Type UNKNOWN = new Type((byte)15, "<unknown object>") {
/*     */     
/*     */     };
/*  63 */   private static final ThreadLocal<Integer> CONSUMED_CHARS = ThreadLocal.withInitial(() -> Integer.valueOf(0)); @Deprecated
/*     */   protected byte type;
/*     */   
/*     */   static int consumed(int coded) {
/*  67 */     return coded >> 2;
/*     */   } @Deprecated
/*     */   protected String signature;
/*     */   static int encode(int size, int consumed) {
/*  71 */     return consumed << 2 | size;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Type[] getArgumentTypes(String signature) {
/*  81 */     List<Type> vec = new ArrayList<>();
/*     */ 
/*     */     
/*     */     try {
/*  85 */       int index = signature.indexOf('(') + 1;
/*  86 */       if (index <= 0) {
/*  87 */         throw new ClassFormatException("Invalid method signature: " + signature);
/*     */       }
/*  89 */       while (signature.charAt(index) != ')') {
/*  90 */         vec.add(getType(signature.substring(index)));
/*     */         
/*  92 */         index += unwrap(CONSUMED_CHARS);
/*     */       } 
/*  94 */     } catch (StringIndexOutOfBoundsException e) {
/*  95 */       throw new ClassFormatException("Invalid method signature: " + signature, e);
/*     */     } 
/*  97 */     Type[] types = new Type[vec.size()];
/*  98 */     vec.toArray(types);
/*  99 */     return types;
/*     */   }
/*     */   
/*     */   static int getArgumentTypesSize(String signature) {
/* 103 */     int res = 0;
/*     */ 
/*     */     
/*     */     try {
/* 107 */       int index = signature.indexOf('(') + 1;
/* 108 */       if (index <= 0) {
/* 109 */         throw new ClassFormatException("Invalid method signature: " + signature);
/*     */       }
/* 111 */       while (signature.charAt(index) != ')') {
/* 112 */         int coded = getTypeSize(signature.substring(index));
/* 113 */         res += size(coded);
/* 114 */         index += consumed(coded);
/*     */       } 
/* 116 */     } catch (StringIndexOutOfBoundsException e) {
/* 117 */       throw new ClassFormatException("Invalid method signature: " + signature, e);
/*     */     } 
/* 119 */     return res;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getMethodSignature(Type returnType, Type[] argTypes) {
/* 130 */     StringBuilder buf = new StringBuilder("(");
/* 131 */     if (argTypes != null) {
/* 132 */       for (Type argType : argTypes) {
/* 133 */         buf.append(argType.getSignature());
/*     */       }
/*     */     }
/* 136 */     buf.append(')');
/* 137 */     buf.append(returnType.getSignature());
/* 138 */     return buf.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Type getReturnType(String signature) {
/*     */     try {
/* 150 */       int index = signature.lastIndexOf(')') + 1;
/* 151 */       return getType(signature.substring(index));
/* 152 */     } catch (StringIndexOutOfBoundsException e) {
/* 153 */       throw new ClassFormatException("Invalid method signature: " + signature, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   static int getReturnTypeSize(String signature) {
/* 158 */     int index = signature.lastIndexOf(')') + 1;
/* 159 */     return size(getTypeSize(signature.substring(index)));
/*     */   }
/*     */   
/*     */   public static String getSignature(Method meth) {
/* 163 */     StringBuilder sb = new StringBuilder("(");
/* 164 */     Class<?>[] params = meth.getParameterTypes();
/* 165 */     for (Class<?> param : params) {
/* 166 */       sb.append(getType(param).getSignature());
/*     */     }
/* 168 */     sb.append(")");
/* 169 */     sb.append(getType(meth.getReturnType()).getSignature());
/* 170 */     return sb.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Type getType(Class<?> cls) {
/* 180 */     Objects.requireNonNull(cls, "cls");
/*     */ 
/*     */ 
/*     */     
/* 184 */     if (cls.isArray()) {
/* 185 */       return getType(cls.getName());
/*     */     }
/* 187 */     if (!cls.isPrimitive()) {
/* 188 */       return ObjectType.getInstance(cls.getName());
/*     */     }
/* 190 */     if (cls == int.class) {
/* 191 */       return INT;
/*     */     }
/* 193 */     if (cls == void.class) {
/* 194 */       return VOID;
/*     */     }
/* 196 */     if (cls == double.class) {
/* 197 */       return DOUBLE;
/*     */     }
/* 199 */     if (cls == float.class) {
/* 200 */       return FLOAT;
/*     */     }
/* 202 */     if (cls == boolean.class) {
/* 203 */       return BOOLEAN;
/*     */     }
/* 205 */     if (cls == byte.class) {
/* 206 */       return BYTE;
/*     */     }
/* 208 */     if (cls == short.class) {
/* 209 */       return SHORT;
/*     */     }
/* 211 */     if (cls == long.class) {
/* 212 */       return LONG;
/*     */     }
/* 214 */     if (cls == char.class) {
/* 215 */       return CHAR;
/*     */     }
/* 217 */     throw new IllegalStateException("Unknown primitive type " + cls);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Type getType(String signature) throws StringIndexOutOfBoundsException {
/* 228 */     byte type = Utility.typeOfSignature(signature);
/* 229 */     if (type <= 12) {
/*     */       
/* 231 */       wrap(CONSUMED_CHARS, 1);
/* 232 */       return BasicType.getType(type);
/*     */     } 
/* 234 */     if (type != 13) {
/*     */       
/* 236 */       String parsedSignature = Utility.typeSignatureToString(signature, false);
/* 237 */       wrap(CONSUMED_CHARS, parsedSignature.length() + 2);
/* 238 */       return ObjectType.getInstance(Utility.pathToPackage(parsedSignature));
/*     */     } 
/* 240 */     int dim = 0;
/*     */     do {
/* 242 */       dim++;
/* 243 */     } while (signature.charAt(dim) == '[');
/*     */     
/* 245 */     Type t = getType(signature.substring(dim));
/*     */ 
/*     */     
/* 248 */     int temp = unwrap(CONSUMED_CHARS) + dim;
/* 249 */     wrap(CONSUMED_CHARS, temp);
/* 250 */     return new ArrayType(t, dim);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Type[] getTypes(Class<?>[] classes) {
/* 260 */     Type[] ret = new Type[classes.length];
/* 261 */     Arrays.setAll(ret, i -> getType(classes[i]));
/* 262 */     return ret;
/*     */   }
/*     */   
/*     */   static int getTypeSize(String signature) throws StringIndexOutOfBoundsException {
/* 266 */     byte type = Utility.typeOfSignature(signature);
/* 267 */     if (type <= 12) {
/* 268 */       return encode(BasicType.getType(type).getSize(), 1);
/*     */     }
/* 270 */     if (type == 13) {
/* 271 */       int dim = 0;
/*     */       do {
/* 273 */         dim++;
/* 274 */       } while (signature.charAt(dim) == '[');
/*     */       
/* 276 */       int consumed = consumed(getTypeSize(signature.substring(dim)));
/* 277 */       return encode(1, dim + consumed);
/*     */     } 
/* 279 */     int index = signature.indexOf(';');
/* 280 */     if (index < 0) {
/* 281 */       throw new ClassFormatException("Invalid signature: " + signature);
/*     */     }
/* 283 */     return encode(1, index + 1);
/*     */   }
/*     */   
/*     */   static int size(int coded) {
/* 287 */     return coded & 0x3;
/*     */   }
/*     */   
/*     */   private static int unwrap(ThreadLocal<Integer> tl) {
/* 291 */     return ((Integer)tl.get()).intValue();
/*     */   }
/*     */   
/*     */   private static void wrap(ThreadLocal<Integer> tl, int value) {
/* 295 */     tl.set(Integer.valueOf(value));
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
/*     */   protected Type(byte t, String s) {
/* 311 */     this.type = t;
/* 312 */     this.signature = s;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 320 */     if (o instanceof Type) {
/* 321 */       Type t = (Type)o;
/* 322 */       return (this.type == t.type && this.signature.equals(t.signature));
/*     */     } 
/* 324 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSignature() {
/* 331 */     return this.signature;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSize() {
/* 338 */     switch (this.type) {
/*     */       case 7:
/*     */       case 11:
/* 341 */         return 2;
/*     */       case 12:
/* 343 */         return 0;
/*     */     } 
/* 345 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte getType() {
/* 353 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 361 */     return this.type ^ this.signature.hashCode();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type normalizeForStackOrLocal() {
/* 371 */     if (this == BOOLEAN || this == BYTE || this == SHORT || this == CHAR) {
/* 372 */       return INT;
/*     */     }
/* 374 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setSignature(String signature) {
/* 382 */     this.signature = signature;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 390 */     return (equals(NULL) || this.type >= 15) ? this.signature : Utility.signatureToString(this.signature, false);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\Type.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */