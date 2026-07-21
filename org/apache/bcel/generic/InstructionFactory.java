/*     */ package org.apache.bcel.generic;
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
/*     */ public class InstructionFactory
/*     */   implements InstructionConstants
/*     */ {
/*     */   private static final String APPEND = "append";
/*     */   private static final String FQCN_STRING_BUFFER = "java.lang.StringBuffer";
/*     */   
/*     */   private static class MethodObject
/*     */   {
/*     */     final Type[] argTypes;
/*     */     final Type resultType;
/*     */     final String className;
/*     */     final String name;
/*     */     
/*     */     MethodObject(String c, String n, Type r, Type[] a) {
/*  45 */       this.className = c;
/*  46 */       this.name = n;
/*  47 */       this.resultType = r;
/*  48 */       this.argTypes = a;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*  53 */   private static final String[] shortNames = new String[] { "C", "F", "D", "B", "S", "I", "L" };
/*     */   
/*  55 */   private static final MethodObject[] appendMethodObjects = new MethodObject[] { new MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[] { Type.STRING }), new MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[] { Type.OBJECT }), null, null, new MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[] { Type.BOOLEAN }), new MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[] { Type.CHAR }), new MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[] { Type.FLOAT }), new MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[] { Type.DOUBLE }), new MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[] { Type.INT }), new MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[] { Type.INT }), new MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[] { Type.INT }), new MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[] { Type.LONG }) };
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   protected ClassGen cg;
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   protected ConstantPoolGen cp;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ArrayInstruction createArrayLoad(Type type) {
/*  71 */     switch (type.getType()) {
/*     */       case 4:
/*     */       case 8:
/*  74 */         return InstructionConst.BALOAD;
/*     */       case 5:
/*  76 */         return InstructionConst.CALOAD;
/*     */       case 9:
/*  78 */         return InstructionConst.SALOAD;
/*     */       case 10:
/*  80 */         return InstructionConst.IALOAD;
/*     */       case 6:
/*  82 */         return InstructionConst.FALOAD;
/*     */       case 7:
/*  84 */         return InstructionConst.DALOAD;
/*     */       case 11:
/*  86 */         return InstructionConst.LALOAD;
/*     */       case 13:
/*     */       case 14:
/*  89 */         return InstructionConst.AALOAD;
/*     */     } 
/*  91 */     throw new IllegalArgumentException("Invalid type " + type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ArrayInstruction createArrayStore(Type type) {
/*  99 */     switch (type.getType()) {
/*     */       case 4:
/*     */       case 8:
/* 102 */         return InstructionConst.BASTORE;
/*     */       case 5:
/* 104 */         return InstructionConst.CASTORE;
/*     */       case 9:
/* 106 */         return InstructionConst.SASTORE;
/*     */       case 10:
/* 108 */         return InstructionConst.IASTORE;
/*     */       case 6:
/* 110 */         return InstructionConst.FASTORE;
/*     */       case 7:
/* 112 */         return InstructionConst.DASTORE;
/*     */       case 11:
/* 114 */         return InstructionConst.LASTORE;
/*     */       case 13:
/*     */       case 14:
/* 117 */         return InstructionConst.AASTORE;
/*     */     } 
/* 119 */     throw new IllegalArgumentException("Invalid type " + type);
/*     */   }
/*     */ 
/*     */   
/*     */   private static ArithmeticInstruction createBinaryDoubleOp(char op) {
/* 124 */     switch (op) {
/*     */       case '-':
/* 126 */         return InstructionConst.DSUB;
/*     */       case '+':
/* 128 */         return InstructionConst.DADD;
/*     */       case '*':
/* 130 */         return InstructionConst.DMUL;
/*     */       case '/':
/* 132 */         return InstructionConst.DDIV;
/*     */       case '%':
/* 134 */         return InstructionConst.DREM;
/*     */     } 
/* 136 */     throw new IllegalArgumentException("Invalid operand " + op);
/*     */   }
/*     */ 
/*     */   
/*     */   private static ArithmeticInstruction createBinaryFloatOp(char op) {
/* 141 */     switch (op) {
/*     */       case '-':
/* 143 */         return InstructionConst.FSUB;
/*     */       case '+':
/* 145 */         return InstructionConst.FADD;
/*     */       case '*':
/* 147 */         return InstructionConst.FMUL;
/*     */       case '/':
/* 149 */         return InstructionConst.FDIV;
/*     */       case '%':
/* 151 */         return InstructionConst.FREM;
/*     */     } 
/* 153 */     throw new IllegalArgumentException("Invalid operand " + op);
/*     */   }
/*     */ 
/*     */   
/*     */   private static ArithmeticInstruction createBinaryIntOp(char first, String op) {
/* 158 */     switch (first) {
/*     */       case '-':
/* 160 */         return InstructionConst.ISUB;
/*     */       case '+':
/* 162 */         return InstructionConst.IADD;
/*     */       case '%':
/* 164 */         return InstructionConst.IREM;
/*     */       case '*':
/* 166 */         return InstructionConst.IMUL;
/*     */       case '/':
/* 168 */         return InstructionConst.IDIV;
/*     */       case '&':
/* 170 */         return InstructionConst.IAND;
/*     */       case '|':
/* 172 */         return InstructionConst.IOR;
/*     */       case '^':
/* 174 */         return InstructionConst.IXOR;
/*     */       case '<':
/* 176 */         return InstructionConst.ISHL;
/*     */       case '>':
/* 178 */         return op.equals(">>>") ? InstructionConst.IUSHR : InstructionConst.ISHR;
/*     */     } 
/* 180 */     throw new IllegalArgumentException("Invalid operand " + op);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ArithmeticInstruction createBinaryLongOp(char first, String op) {
/* 205 */     switch (first) {
/*     */       case '-':
/* 207 */         return InstructionConst.LSUB;
/*     */       case '+':
/* 209 */         return InstructionConst.LADD;
/*     */       case '%':
/* 211 */         return InstructionConst.LREM;
/*     */       case '*':
/* 213 */         return InstructionConst.LMUL;
/*     */       case '/':
/* 215 */         return InstructionConst.LDIV;
/*     */       case '&':
/* 217 */         return InstructionConst.LAND;
/*     */       case '|':
/* 219 */         return InstructionConst.LOR;
/*     */       case '^':
/* 221 */         return InstructionConst.LXOR;
/*     */       case '<':
/* 223 */         return InstructionConst.LSHL;
/*     */       case '>':
/* 225 */         return op.equals(">>>") ? InstructionConst.LUSHR : InstructionConst.LSHR;
/*     */     } 
/* 227 */     throw new IllegalArgumentException("Invalid operand " + op);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ArithmeticInstruction createBinaryOperation(String op, Type type) {
/* 237 */     char first = op.charAt(0);
/* 238 */     switch (type.getType()) {
/*     */       case 5:
/*     */       case 8:
/*     */       case 9:
/*     */       case 10:
/* 243 */         return createBinaryIntOp(first, op);
/*     */       case 11:
/* 245 */         return createBinaryLongOp(first, op);
/*     */       case 6:
/* 247 */         return createBinaryFloatOp(first);
/*     */       case 7:
/* 249 */         return createBinaryDoubleOp(first);
/*     */     } 
/* 251 */     throw new IllegalArgumentException("Invalid type " + type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BranchInstruction createBranchInstruction(short opcode, InstructionHandle target) {
/* 260 */     switch (opcode) {
/*     */       case 153:
/* 262 */         return new IFEQ(target);
/*     */       case 154:
/* 264 */         return new IFNE(target);
/*     */       case 155:
/* 266 */         return new IFLT(target);
/*     */       case 156:
/* 268 */         return new IFGE(target);
/*     */       case 157:
/* 270 */         return new IFGT(target);
/*     */       case 158:
/* 272 */         return new IFLE(target);
/*     */       case 159:
/* 274 */         return new IF_ICMPEQ(target);
/*     */       case 160:
/* 276 */         return new IF_ICMPNE(target);
/*     */       case 161:
/* 278 */         return new IF_ICMPLT(target);
/*     */       case 162:
/* 280 */         return new IF_ICMPGE(target);
/*     */       case 163:
/* 282 */         return new IF_ICMPGT(target);
/*     */       case 164:
/* 284 */         return new IF_ICMPLE(target);
/*     */       case 165:
/* 286 */         return new IF_ACMPEQ(target);
/*     */       case 166:
/* 288 */         return new IF_ACMPNE(target);
/*     */       case 167:
/* 290 */         return new GOTO(target);
/*     */       case 168:
/* 292 */         return new JSR(target);
/*     */       case 198:
/* 294 */         return new IFNULL(target);
/*     */       case 199:
/* 296 */         return new IFNONNULL(target);
/*     */       case 200:
/* 298 */         return new GOTO_W(target);
/*     */       case 201:
/* 300 */         return new JSR_W(target);
/*     */     } 
/* 302 */     throw new IllegalArgumentException("Invalid opcode: " + opcode);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static StackInstruction createDup(int size) {
/* 310 */     return (size == 2) ? InstructionConst.DUP2 : InstructionConst.DUP;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static StackInstruction createDup_1(int size) {
/* 317 */     return (size == 2) ? InstructionConst.DUP2_X1 : InstructionConst.DUP_X1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static StackInstruction createDup_2(int size) {
/* 324 */     return (size == 2) ? InstructionConst.DUP2_X2 : InstructionConst.DUP_X2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static LocalVariableInstruction createLoad(Type type, int index) {
/* 331 */     switch (type.getType()) {
/*     */       case 4:
/*     */       case 5:
/*     */       case 8:
/*     */       case 9:
/*     */       case 10:
/* 337 */         return new ILOAD(index);
/*     */       case 6:
/* 339 */         return new FLOAD(index);
/*     */       case 7:
/* 341 */         return new DLOAD(index);
/*     */       case 11:
/* 343 */         return new LLOAD(index);
/*     */       case 13:
/*     */       case 14:
/* 346 */         return new ALOAD(index);
/*     */     } 
/* 348 */     throw new IllegalArgumentException("Invalid type " + type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Instruction createNull(Type type) {
/* 356 */     switch (type.getType()) {
/*     */       case 13:
/*     */       case 14:
/* 359 */         return InstructionConst.ACONST_NULL;
/*     */       case 4:
/*     */       case 5:
/*     */       case 8:
/*     */       case 9:
/*     */       case 10:
/* 365 */         return InstructionConst.ICONST_0;
/*     */       case 6:
/* 367 */         return InstructionConst.FCONST_0;
/*     */       case 7:
/* 369 */         return InstructionConst.DCONST_0;
/*     */       case 11:
/* 371 */         return InstructionConst.LCONST_0;
/*     */       case 12:
/* 373 */         return InstructionConst.NOP;
/*     */     } 
/* 375 */     throw new IllegalArgumentException("Invalid type: " + type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static StackInstruction createPop(int size) {
/* 383 */     return (size == 2) ? InstructionConst.POP2 : InstructionConst.POP;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ReturnInstruction createReturn(Type type) {
/* 390 */     switch (type.getType()) {
/*     */       case 13:
/*     */       case 14:
/* 393 */         return InstructionConst.ARETURN;
/*     */       case 4:
/*     */       case 5:
/*     */       case 8:
/*     */       case 9:
/*     */       case 10:
/* 399 */         return InstructionConst.IRETURN;
/*     */       case 6:
/* 401 */         return InstructionConst.FRETURN;
/*     */       case 7:
/* 403 */         return InstructionConst.DRETURN;
/*     */       case 11:
/* 405 */         return InstructionConst.LRETURN;
/*     */       case 12:
/* 407 */         return InstructionConst.RETURN;
/*     */     } 
/* 409 */     throw new IllegalArgumentException("Invalid type: " + type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static LocalVariableInstruction createStore(Type type, int index) {
/* 417 */     switch (type.getType()) {
/*     */       case 4:
/*     */       case 5:
/*     */       case 8:
/*     */       case 9:
/*     */       case 10:
/* 423 */         return new ISTORE(index);
/*     */       case 6:
/* 425 */         return new FSTORE(index);
/*     */       case 7:
/* 427 */         return new DSTORE(index);
/*     */       case 11:
/* 429 */         return new LSTORE(index);
/*     */       case 13:
/*     */       case 14:
/* 432 */         return new ASTORE(index);
/*     */     } 
/* 434 */     throw new IllegalArgumentException("Invalid type " + type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Instruction createThis() {
/* 442 */     return new ALOAD(0);
/*     */   }
/*     */   
/*     */   private static boolean isString(Type type) {
/* 446 */     return (type instanceof ObjectType && ((ObjectType)type).getClassName().equals("java.lang.String"));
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
/*     */   public InstructionFactory(ClassGen cg) {
/* 465 */     this(cg, cg.getConstantPool());
/*     */   }
/*     */   
/*     */   public InstructionFactory(ClassGen cg, ConstantPoolGen cp) {
/* 469 */     this.cg = cg;
/* 470 */     this.cp = cp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InstructionFactory(ConstantPoolGen cp) {
/* 477 */     this(null, cp);
/*     */   }
/*     */   
/*     */   public Instruction createAppend(Type type) {
/* 481 */     byte t = type.getType();
/* 482 */     if (isString(type)) {
/* 483 */       return createInvoke(appendMethodObjects[0], (short)182);
/*     */     }
/* 485 */     switch (t) {
/*     */       case 4:
/*     */       case 5:
/*     */       case 6:
/*     */       case 7:
/*     */       case 8:
/*     */       case 9:
/*     */       case 10:
/*     */       case 11:
/* 494 */         return createInvoke(appendMethodObjects[t], (short)182);
/*     */       case 13:
/*     */       case 14:
/* 497 */         return createInvoke(appendMethodObjects[1], (short)182);
/*     */     } 
/* 499 */     throw new IllegalArgumentException("No append for this type? " + type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Instruction createCast(Type srcType, Type destType) {
/* 508 */     if (srcType instanceof BasicType && destType instanceof BasicType) {
/* 509 */       byte dest = destType.getType();
/* 510 */       byte src = srcType.getType();
/* 511 */       if (dest == 11 && (src == 5 || src == 8 || src == 9)) {
/* 512 */         src = 10;
/*     */       }
/* 514 */       String name = "org.apache.bcel.generic." + shortNames[src - 5] + "2" + shortNames[dest - 5];
/* 515 */       Instruction i = null;
/*     */       try {
/* 517 */         i = (Instruction)Class.forName(name).newInstance();
/* 518 */       } catch (Exception e) {
/* 519 */         throw new IllegalArgumentException("Could not find instruction: " + name, e);
/*     */       } 
/* 521 */       return i;
/*     */     } 
/* 523 */     if (!(srcType instanceof ReferenceType) || !(destType instanceof ReferenceType)) {
/* 524 */       throw new IllegalArgumentException("Cannot cast " + srcType + " to " + destType);
/*     */     }
/* 526 */     if (destType instanceof ArrayType) {
/* 527 */       return new CHECKCAST(this.cp.addArrayClass((ArrayType)destType));
/*     */     }
/* 529 */     return new CHECKCAST(this.cp.addClass(((ObjectType)destType).getClassName()));
/*     */   }
/*     */   
/*     */   public CHECKCAST createCheckCast(ReferenceType t) {
/* 533 */     if (t instanceof ArrayType) {
/* 534 */       return new CHECKCAST(this.cp.addArrayClass((ArrayType)t));
/*     */     }
/* 536 */     return new CHECKCAST(this.cp.addClass((ObjectType)t));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Instruction createConstant(Object value) {
/*     */     PUSH push;
/* 546 */     if (value instanceof Number) {
/* 547 */       push = new PUSH(this.cp, (Number)value);
/* 548 */     } else if (value instanceof String) {
/* 549 */       push = new PUSH(this.cp, (String)value);
/* 550 */     } else if (value instanceof Boolean) {
/* 551 */       push = new PUSH(this.cp, (Boolean)value);
/* 552 */     } else if (value instanceof Character) {
/* 553 */       push = new PUSH(this.cp, (Character)value);
/*     */     } else {
/* 555 */       throw new ClassGenException("Illegal type: " + value.getClass());
/*     */     } 
/* 557 */     return push.getInstruction();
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
/*     */   public FieldInstruction createFieldAccess(String className, String name, Type type, short kind) {
/* 571 */     String signature = type.getSignature();
/* 572 */     int index = this.cp.addFieldref(className, name, signature);
/* 573 */     switch (kind) {
/*     */       case 180:
/* 575 */         return new GETFIELD(index);
/*     */       case 181:
/* 577 */         return new PUTFIELD(index);
/*     */       case 178:
/* 579 */         return new GETSTATIC(index);
/*     */       case 179:
/* 581 */         return new PUTSTATIC(index);
/*     */     } 
/* 583 */     throw new IllegalArgumentException("Unknown getfield kind:" + kind);
/*     */   }
/*     */ 
/*     */   
/*     */   public GETFIELD createGetField(String className, String name, Type t) {
/* 588 */     return new GETFIELD(this.cp.addFieldref(className, name, t.getSignature()));
/*     */   }
/*     */   
/*     */   public GETSTATIC createGetStatic(String className, String name, Type t) {
/* 592 */     return new GETSTATIC(this.cp.addFieldref(className, name, t.getSignature()));
/*     */   }
/*     */   
/*     */   public INSTANCEOF createInstanceOf(ReferenceType t) {
/* 596 */     if (t instanceof ArrayType) {
/* 597 */       return new INSTANCEOF(this.cp.addArrayClass((ArrayType)t));
/*     */     }
/* 599 */     return new INSTANCEOF(this.cp.addClass((ObjectType)t));
/*     */   }
/*     */   
/*     */   private InvokeInstruction createInvoke(MethodObject m, short kind) {
/* 603 */     return createInvoke(m.className, m.name, m.resultType, m.argTypes, kind);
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
/*     */   public InvokeInstruction createInvoke(String className, String name, Type retType, Type[] argTypes, short kind) {
/* 617 */     return createInvoke(className, name, retType, argTypes, kind, (kind == 185));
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
/*     */   public InvokeInstruction createInvoke(String className, String name, Type retType, Type[] argTypes, short kind, boolean useInterface) {
/*     */     int index;
/* 634 */     if (kind != 183 && kind != 182 && kind != 184 && kind != 185 && kind != 186)
/*     */     {
/* 636 */       throw new IllegalArgumentException("Unknown invoke kind: " + kind);
/*     */     }
/*     */     
/* 639 */     int nargs = 0;
/* 640 */     String signature = Type.getMethodSignature(retType, argTypes);
/* 641 */     for (Type argType : argTypes) {
/* 642 */       nargs += argType.getSize();
/*     */     }
/* 644 */     if (useInterface) {
/* 645 */       index = this.cp.addInterfaceMethodref(className, name, signature);
/*     */     } else {
/* 647 */       index = this.cp.addMethodref(className, name, signature);
/*     */     } 
/* 649 */     switch (kind) {
/*     */       case 183:
/* 651 */         return new INVOKESPECIAL(index);
/*     */       case 182:
/* 653 */         return new INVOKEVIRTUAL(index);
/*     */       case 184:
/* 655 */         return new INVOKESTATIC(index);
/*     */       case 185:
/* 657 */         return new INVOKEINTERFACE(index, nargs + 1);
/*     */       case 186:
/* 659 */         return new INVOKEDYNAMIC(index);
/*     */     } 
/*     */     
/* 662 */     throw new IllegalStateException("Unknown invoke kind: " + kind);
/*     */   }
/*     */ 
/*     */   
/*     */   public NEW createNew(ObjectType t) {
/* 667 */     return new NEW(this.cp.addClass(t));
/*     */   }
/*     */   
/*     */   public NEW createNew(String s) {
/* 671 */     return createNew(ObjectType.getInstance(s));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Instruction createNewArray(Type t, short dim) {
/*     */     ArrayType at;
/* 680 */     if (dim == 1) {
/* 681 */       if (t instanceof ObjectType) {
/* 682 */         return new ANEWARRAY(this.cp.addClass((ObjectType)t));
/*     */       }
/* 684 */       if (t instanceof ArrayType) {
/* 685 */         return new ANEWARRAY(this.cp.addArrayClass((ArrayType)t));
/*     */       }
/* 687 */       return new NEWARRAY(t.getType());
/*     */     } 
/*     */     
/* 690 */     if (t instanceof ArrayType) {
/* 691 */       at = (ArrayType)t;
/*     */     } else {
/* 693 */       at = new ArrayType(t, dim);
/*     */     } 
/* 695 */     return new MULTIANEWARRAY(this.cp.addArrayClass(at), dim);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InstructionList createPrintln(String s) {
/* 704 */     InstructionList il = new InstructionList();
/* 705 */     int out = this.cp.addFieldref("java.lang.System", "out", "Ljava/io/PrintStream;");
/* 706 */     int println = this.cp.addMethodref("java.io.PrintStream", "println", "(Ljava/lang/String;)V");
/* 707 */     il.append(new GETSTATIC(out));
/* 708 */     il.append(new PUSH(this.cp, s));
/* 709 */     il.append(new INVOKEVIRTUAL(println));
/* 710 */     return il;
/*     */   }
/*     */   
/*     */   public PUTFIELD createPutField(String className, String name, Type t) {
/* 714 */     return new PUTFIELD(this.cp.addFieldref(className, name, t.getSignature()));
/*     */   }
/*     */   
/*     */   public PUTSTATIC createPutStatic(String className, String name, Type t) {
/* 718 */     return new PUTSTATIC(this.cp.addFieldref(className, name, t.getSignature()));
/*     */   }
/*     */   
/*     */   public ClassGen getClassGen() {
/* 722 */     return this.cg;
/*     */   }
/*     */   
/*     */   public ConstantPoolGen getConstantPool() {
/* 726 */     return this.cp;
/*     */   }
/*     */   
/*     */   public void setClassGen(ClassGen c) {
/* 730 */     this.cg = c;
/*     */   }
/*     */   
/*     */   public void setConstantPool(ConstantPoolGen c) {
/* 734 */     this.cp = c;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\InstructionFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */