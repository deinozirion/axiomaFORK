/*      */ package org.apache.bcel.verifier.structurals;
/*      */ import org.apache.bcel.Repository;
/*      */ import org.apache.bcel.classfile.Constant;
/*      */ import org.apache.bcel.classfile.Field;
/*      */ import org.apache.bcel.classfile.JavaClass;
/*      */ import org.apache.bcel.generic.AALOAD;
/*      */ import org.apache.bcel.generic.AASTORE;
/*      */ import org.apache.bcel.generic.ArrayType;
/*      */ import org.apache.bcel.generic.BALOAD;
/*      */ import org.apache.bcel.generic.BASTORE;
/*      */ import org.apache.bcel.generic.BasicType;
/*      */ import org.apache.bcel.generic.CASTORE;
/*      */ import org.apache.bcel.generic.CHECKCAST;
/*      */ import org.apache.bcel.generic.DALOAD;
/*      */ import org.apache.bcel.generic.DASTORE;
/*      */ import org.apache.bcel.generic.DUP2_X1;
/*      */ import org.apache.bcel.generic.FALOAD;
/*      */ import org.apache.bcel.generic.FASTORE;
/*      */ import org.apache.bcel.generic.FieldInstruction;
/*      */ import org.apache.bcel.generic.GETFIELD;
/*      */ import org.apache.bcel.generic.IALOAD;
/*      */ import org.apache.bcel.generic.IASTORE;
/*      */ import org.apache.bcel.generic.IINC;
/*      */ import org.apache.bcel.generic.INSTANCEOF;
/*      */ import org.apache.bcel.generic.INVOKEINTERFACE;
/*      */ import org.apache.bcel.generic.INVOKESPECIAL;
/*      */ import org.apache.bcel.generic.INVOKEVIRTUAL;
/*      */ import org.apache.bcel.generic.Instruction;
/*      */ import org.apache.bcel.generic.InvokeInstruction;
/*      */ import org.apache.bcel.generic.LALOAD;
/*      */ import org.apache.bcel.generic.LASTORE;
/*      */ import org.apache.bcel.generic.LoadClass;
/*      */ import org.apache.bcel.generic.LoadInstruction;
/*      */ import org.apache.bcel.generic.LocalVariableInstruction;
/*      */ import org.apache.bcel.generic.NEW;
/*      */ import org.apache.bcel.generic.ObjectType;
/*      */ import org.apache.bcel.generic.PUTFIELD;
/*      */ import org.apache.bcel.generic.RET;
/*      */ import org.apache.bcel.generic.ReferenceType;
/*      */ import org.apache.bcel.generic.ReturnInstruction;
/*      */ import org.apache.bcel.generic.SASTORE;
/*      */ import org.apache.bcel.generic.StoreInstruction;
/*      */ import org.apache.bcel.generic.Type;
/*      */ import org.apache.bcel.verifier.VerificationResult;
/*      */ import org.apache.bcel.verifier.Verifier;
/*      */ import org.apache.bcel.verifier.VerifierFactory;
/*      */ import org.apache.bcel.verifier.exc.AssertionViolatedException;
/*      */ 
/*      */ public class InstConstraintVisitor extends EmptyVisitor {
/*   50 */   private static final ObjectType GENERIC_ARRAY = ObjectType.getInstance(GenericArray.class.getName());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Frame frame;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private ConstantPoolGen cpg;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private MethodGen mg;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void _visitStackAccessor(Instruction o) {
/*   97 */     int consume = o.consumeStack(this.cpg);
/*   98 */     if (consume > stack().slotsUsed()) {
/*   99 */       constraintViolated(o, "Cannot consume " + consume + " stack slots: only " + stack().slotsUsed() + " slot(s) left on stack!\nStack:\n" + stack());
/*      */     }
/*      */     
/*  102 */     int produce = o.produceStack(this.cpg) - o.consumeStack(this.cpg);
/*  103 */     if (produce + stack().slotsUsed() > stack().maxStack()) {
/*  104 */       constraintViolated(o, "Cannot produce " + produce + " stack slots: only " + (stack().maxStack() - stack().slotsUsed()) + " free stack slot(s) left.\nStack:\n" + 
/*  105 */           stack());
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean arrayrefOfArrayType(Instruction o, Type arrayref) {
/*  115 */     if (!(arrayref instanceof ArrayType) && !arrayref.equals(Type.NULL)) {
/*  116 */       constraintViolated(o, "The 'arrayref' does not refer to an array but is of type " + arrayref + ".");
/*      */     }
/*  118 */     return arrayref instanceof ArrayType;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void constraintViolated(Instruction violator, String description) {
/*  128 */     String fqClassName = violator.getClass().getName();
/*  129 */     throw new StructuralCodeConstraintException("Instruction " + fqClassName
/*  130 */         .substring(fqClassName.lastIndexOf('.') + 1) + " constraint violated: " + description);
/*      */   }
/*      */   
/*      */   private ObjectType getObjectType(FieldInstruction o) {
/*  134 */     ReferenceType rt = o.getReferenceType(this.cpg);
/*  135 */     if (rt instanceof ObjectType) {
/*  136 */       return (ObjectType)rt;
/*      */     }
/*  138 */     constraintViolated((Instruction)o, "expecting ObjectType but got " + rt);
/*  139 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void indexOfInt(Instruction o, Type index) {
/*  148 */     if (!index.equals(Type.INT)) {
/*  149 */       constraintViolated(o, "The 'index' is not of type int but of type " + index + ".");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private LocalVariables locals() {
/*  159 */     return this.frame.getLocals();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void referenceTypeIsInitialized(Instruction o, ReferenceType r) {
/*  169 */     if (r instanceof UninitializedObjectType) {
/*  170 */       constraintViolated(o, "Working on an uninitialized object '" + r + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setConstantPoolGen(ConstantPoolGen cpg) {
/*  178 */     this.cpg = cpg;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFrame(Frame f) {
/*  189 */     this.frame = f;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setMethodGen(MethodGen mg) {
/*  198 */     this.mg = mg;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private OperandStack stack() {
/*  207 */     return this.frame.getStack();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void valueOfInt(Instruction o, Type value) {
/*  218 */     if (!value.equals(Type.INT)) {
/*  219 */       constraintViolated(o, "The 'value' is not of type int but of type " + value + ".");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitAALOAD(AALOAD o) {
/*  228 */     Type arrayref = stack().peek(1);
/*  229 */     Type index = stack().peek(0);
/*      */     
/*  231 */     indexOfInt((Instruction)o, index);
/*  232 */     if (arrayrefOfArrayType((Instruction)o, arrayref) && !(((ArrayType)arrayref).getElementType() instanceof ReferenceType)) {
/*  233 */       constraintViolated((Instruction)o, "The 'arrayref' does not refer to an array with elements of a ReferenceType but to an array of " + ((ArrayType)arrayref)
/*  234 */           .getElementType() + ".");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitAASTORE(AASTORE o) {
/*  244 */     Type arrayref = stack().peek(2);
/*  245 */     Type index = stack().peek(1);
/*  246 */     Type value = stack().peek(0);
/*      */     
/*  248 */     indexOfInt((Instruction)o, index);
/*  249 */     if (!(value instanceof ReferenceType)) {
/*  250 */       constraintViolated((Instruction)o, "The 'value' is not of a ReferenceType but of type " + value + ".");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  258 */     if (arrayrefOfArrayType((Instruction)o, arrayref) && !(((ArrayType)arrayref).getElementType() instanceof ReferenceType)) {
/*  259 */       constraintViolated((Instruction)o, "The 'arrayref' does not refer to an array with elements of a ReferenceType but to an array of " + ((ArrayType)arrayref)
/*  260 */           .getElementType() + ".");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitACONST_NULL(ACONST_NULL o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitALOAD(ALOAD o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitANEWARRAY(ANEWARRAY o) {
/*  288 */     if (!stack().peek().equals(Type.INT)) {
/*  289 */       constraintViolated((Instruction)o, "The 'count' at the stack top is not of type '" + Type.INT + "' but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitARETURN(ARETURN o) {
/*  300 */     if (!(stack().peek() instanceof ReferenceType)) {
/*  301 */       constraintViolated((Instruction)o, "The 'objectref' at the stack top is not of a ReferenceType but of type '" + stack().peek() + "'.");
/*      */     }
/*  303 */     ReferenceType objectref = (ReferenceType)stack().peek();
/*  304 */     referenceTypeIsInitialized((Instruction)o, objectref);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitARRAYLENGTH(ARRAYLENGTH o) {
/*  320 */     Type arrayref = stack().peek(0);
/*  321 */     arrayrefOfArrayType((Instruction)o, arrayref);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitASTORE(ASTORE o) {
/*  329 */     if (!(stack().peek() instanceof ReferenceType) && !(stack().peek() instanceof ReturnaddressType)) {
/*  330 */       constraintViolated((Instruction)o, "The 'objectref' is not of a ReferenceType or of ReturnaddressType but of " + stack().peek() + ".");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitATHROW(ATHROW o) {
/*      */     try {
/*  345 */       if (!(stack().peek() instanceof ObjectType) && !stack().peek().equals(Type.NULL)) {
/*  346 */         constraintViolated((Instruction)o, "The 'objectref' is not of an (initialized) ObjectType but of type " + stack().peek() + ".");
/*      */       }
/*      */ 
/*      */       
/*  350 */       if (stack().peek().equals(Type.NULL)) {
/*      */         return;
/*      */       }
/*      */       
/*  354 */       ObjectType exc = (ObjectType)stack().peek();
/*  355 */       ObjectType throwable = (ObjectType)Type.getType("Ljava/lang/Throwable;");
/*  356 */       if (!exc.subclassOf(throwable) && !exc.equals(throwable)) {
/*  357 */         constraintViolated((Instruction)o, "The 'objectref' is not of class Throwable or of a subclass of Throwable, but of '" + stack().peek() + "'.");
/*      */       }
/*  359 */     } catch (ClassNotFoundException e) {
/*      */       
/*  361 */       throw new AssertionViolatedException("Missing class: " + e, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitBALOAD(BALOAD o) {
/*  370 */     Type arrayref = stack().peek(1);
/*  371 */     Type index = stack().peek(0);
/*  372 */     indexOfInt((Instruction)o, index);
/*  373 */     if (arrayrefOfArrayType((Instruction)o, arrayref) && 
/*  374 */       !((ArrayType)arrayref).getElementType().equals(Type.BOOLEAN) && !((ArrayType)arrayref).getElementType().equals(Type.BYTE)) {
/*  375 */       constraintViolated((Instruction)o, "The 'arrayref' does not refer to an array with elements of a Type.BYTE or Type.BOOLEAN but to an array of '" + ((ArrayType)arrayref)
/*  376 */           .getElementType() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitBASTORE(BASTORE o) {
/*  389 */     Type arrayref = stack().peek(2);
/*  390 */     Type index = stack().peek(1);
/*  391 */     Type value = stack().peek(0);
/*      */     
/*  393 */     indexOfInt((Instruction)o, index);
/*  394 */     valueOfInt((Instruction)o, value);
/*  395 */     if (arrayrefOfArrayType((Instruction)o, arrayref) && 
/*  396 */       !((ArrayType)arrayref).getElementType().equals(Type.BOOLEAN) && !((ArrayType)arrayref).getElementType().equals(Type.BYTE)) {
/*  397 */       constraintViolated((Instruction)o, "The 'arrayref' does not refer to an array with elements of a Type.BYTE or Type.BOOLEAN but to an array of '" + ((ArrayType)arrayref)
/*  398 */           .getElementType() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitBIPUSH(BIPUSH o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitBREAKPOINT(BREAKPOINT o) {
/*  415 */     throw new AssertionViolatedException("In this JustIce verification pass there should not occur an illegal instruction such as BREAKPOINT.");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitCALOAD(CALOAD o) {
/*  423 */     Type arrayref = stack().peek(1);
/*  424 */     Type index = stack().peek(0);
/*      */     
/*  426 */     indexOfInt((Instruction)o, index);
/*  427 */     arrayrefOfArrayType((Instruction)o, arrayref);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitCASTORE(CASTORE o) {
/*  435 */     Type arrayref = stack().peek(2);
/*  436 */     Type index = stack().peek(1);
/*  437 */     Type value = stack().peek(0);
/*      */     
/*  439 */     indexOfInt((Instruction)o, index);
/*  440 */     valueOfInt((Instruction)o, value);
/*  441 */     if (arrayrefOfArrayType((Instruction)o, arrayref) && !((ArrayType)arrayref).getElementType().equals(Type.CHAR)) {
/*  442 */       constraintViolated((Instruction)o, "The 'arrayref' does not refer to an array with elements of type char but to an array of type " + ((ArrayType)arrayref)
/*  443 */           .getElementType() + ".");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitCHECKCAST(CHECKCAST o) {
/*  453 */     Type objectref = stack().peek(0);
/*  454 */     if (!(objectref instanceof ReferenceType)) {
/*  455 */       constraintViolated((Instruction)o, "The 'objectref' is not of a ReferenceType but of type " + objectref + ".");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  463 */     Constant c = this.cpg.getConstant(o.getIndex());
/*  464 */     if (!(c instanceof org.apache.bcel.classfile.ConstantClass)) {
/*  465 */       constraintViolated((Instruction)o, "The Constant at 'index' is not a ConstantClass, but '" + c + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitCPInstruction(CPInstruction o) {
/*  479 */     int idx = o.getIndex();
/*  480 */     if (idx < 0 || idx >= this.cpg.getSize()) {
/*  481 */       throw new AssertionViolatedException("Huh?! Constant pool index of instruction '" + o + "' illegal? Pass 3a should have checked this!");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitD2F(D2F o) {
/*  490 */     if (stack().peek() != Type.DOUBLE) {
/*  491 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'double', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitD2I(D2I o) {
/*  500 */     if (stack().peek() != Type.DOUBLE) {
/*  501 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'double', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitD2L(D2L o) {
/*  510 */     if (stack().peek() != Type.DOUBLE) {
/*  511 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'double', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDADD(DADD o) {
/*  520 */     if (stack().peek() != Type.DOUBLE) {
/*  521 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'double', but of type '" + stack().peek() + "'.");
/*      */     }
/*  523 */     if (stack().peek(1) != Type.DOUBLE) {
/*  524 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'double', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDALOAD(DALOAD o) {
/*  533 */     indexOfInt((Instruction)o, stack().peek());
/*  534 */     if (stack().peek(1) == Type.NULL) {
/*      */       return;
/*      */     }
/*  537 */     if (!(stack().peek(1) instanceof ArrayType)) {
/*  538 */       constraintViolated((Instruction)o, "Stack next-to-top must be of type double[] but is '" + stack().peek(1) + "'.");
/*      */     }
/*  540 */     Type t = ((ArrayType)stack().peek(1)).getBasicType();
/*  541 */     if (t != Type.DOUBLE) {
/*  542 */       constraintViolated((Instruction)o, "Stack next-to-top must be of type double[] but is '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDASTORE(DASTORE o) {
/*  551 */     if (stack().peek() != Type.DOUBLE) {
/*  552 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'double', but of type '" + stack().peek() + "'.");
/*      */     }
/*  554 */     indexOfInt((Instruction)o, stack().peek(1));
/*  555 */     if (stack().peek(2) == Type.NULL) {
/*      */       return;
/*      */     }
/*  558 */     if (!(stack().peek(2) instanceof ArrayType)) {
/*  559 */       constraintViolated((Instruction)o, "Stack next-to-next-to-top must be of type double[] but is '" + stack().peek(2) + "'.");
/*      */     }
/*  561 */     Type t = ((ArrayType)stack().peek(2)).getBasicType();
/*  562 */     if (t != Type.DOUBLE) {
/*  563 */       constraintViolated((Instruction)o, "Stack next-to-next-to-top must be of type double[] but is '" + stack().peek(2) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDCMPG(DCMPG o) {
/*  572 */     if (stack().peek() != Type.DOUBLE) {
/*  573 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'double', but of type '" + stack().peek() + "'.");
/*      */     }
/*  575 */     if (stack().peek(1) != Type.DOUBLE) {
/*  576 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'double', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDCMPL(DCMPL o) {
/*  585 */     if (stack().peek() != Type.DOUBLE) {
/*  586 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'double', but of type '" + stack().peek() + "'.");
/*      */     }
/*  588 */     if (stack().peek(1) != Type.DOUBLE) {
/*  589 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'double', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDCONST(DCONST o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDDIV(DDIV o) {
/*  606 */     if (stack().peek() != Type.DOUBLE) {
/*  607 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'double', but of type '" + stack().peek() + "'.");
/*      */     }
/*  609 */     if (stack().peek(1) != Type.DOUBLE) {
/*  610 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'double', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDLOAD(DLOAD o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDMUL(DMUL o) {
/*  629 */     if (stack().peek() != Type.DOUBLE) {
/*  630 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'double', but of type '" + stack().peek() + "'.");
/*      */     }
/*  632 */     if (stack().peek(1) != Type.DOUBLE) {
/*  633 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'double', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDNEG(DNEG o) {
/*  642 */     if (stack().peek() != Type.DOUBLE) {
/*  643 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'double', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDREM(DREM o) {
/*  652 */     if (stack().peek() != Type.DOUBLE) {
/*  653 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'double', but of type '" + stack().peek() + "'.");
/*      */     }
/*  655 */     if (stack().peek(1) != Type.DOUBLE) {
/*  656 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'double', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDRETURN(DRETURN o) {
/*  665 */     if (stack().peek() != Type.DOUBLE) {
/*  666 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'double', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDSTORE(DSTORE o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDSUB(DSUB o) {
/*  685 */     if (stack().peek() != Type.DOUBLE) {
/*  686 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'double', but of type '" + stack().peek() + "'.");
/*      */     }
/*  688 */     if (stack().peek(1) != Type.DOUBLE) {
/*  689 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'double', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDUP(DUP o) {
/*  698 */     if (stack().peek().getSize() != 1) {
/*  699 */       constraintViolated((Instruction)o, "Won't DUP type on stack top '" + 
/*  700 */           stack().peek() + "' because it must occupy exactly one slot, not '" + stack().peek().getSize() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDUP_X1(DUP_X1 o) {
/*  709 */     if (stack().peek().getSize() != 1) {
/*  710 */       constraintViolated((Instruction)o, "Type on stack top '" + stack().peek() + "' should occupy exactly one slot, not '" + stack().peek().getSize() + "'.");
/*      */     }
/*  712 */     if (stack().peek(1).getSize() != 1) {
/*  713 */       constraintViolated((Instruction)o, "Type on stack next-to-top '" + 
/*  714 */           stack().peek(1) + "' should occupy exactly one slot, not '" + stack().peek(1).getSize() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDUP_X2(DUP_X2 o) {
/*  723 */     if (stack().peek().getSize() != 1) {
/*  724 */       constraintViolated((Instruction)o, "Stack top type must be of size 1, but is '" + stack().peek() + "' of size '" + stack().peek().getSize() + "'.");
/*      */     }
/*  726 */     if (stack().peek(1).getSize() == 2) {
/*      */       return;
/*      */     }
/*      */     
/*  730 */     if (stack().peek(2).getSize() != 1) {
/*  731 */       constraintViolated((Instruction)o, "If stack top's size is 1 and stack next-to-top's size is 1, stack next-to-next-to-top's size must also be 1, but is: '" + 
/*  732 */           stack().peek(2) + "' of size '" + stack().peek(2).getSize() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDUP2(DUP2 o) {
/*  741 */     if (stack().peek().getSize() == 2) {
/*      */       return;
/*      */     }
/*      */     
/*  745 */     if (stack().peek(1).getSize() != 1) {
/*  746 */       constraintViolated((Instruction)o, "If stack top's size is 1, then stack next-to-top's size must also be 1. But it is '" + stack().peek(1) + "' of size '" + 
/*  747 */           stack().peek(1).getSize() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDUP2_X1(DUP2_X1 o) {
/*  756 */     if (stack().peek().getSize() == 2) {
/*  757 */       if (stack().peek(1).getSize() != 1) {
/*  758 */         constraintViolated((Instruction)o, "If stack top's size is 2, then stack next-to-top's size must be 1. But it is '" + stack().peek(1) + "' of size '" + 
/*  759 */             stack().peek(1).getSize() + "'.");
/*      */       }
/*      */     } else {
/*  762 */       if (stack().peek(1).getSize() != 1) {
/*  763 */         constraintViolated((Instruction)o, "If stack top's size is 1, then stack next-to-top's size must also be 1. But it is '" + stack().peek(1) + "' of size '" + 
/*  764 */             stack().peek(1).getSize() + "'.");
/*      */       }
/*  766 */       if (stack().peek(2).getSize() != 1) {
/*  767 */         constraintViolated((Instruction)o, "If stack top's size is 1, then stack next-to-next-to-top's size must also be 1. But it is '" + stack().peek(2) + "' of size '" + 
/*  768 */             stack().peek(2).getSize() + "'.");
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDUP2_X2(DUP2_X2 o) {
/*  779 */     if (stack().peek(0).getSize() == 2) {
/*      */       
/*  781 */       if (stack().peek(1).getSize() == 2 || stack().peek(2).getSize() == 1) {
/*      */         return;
/*      */       }
/*  784 */       constraintViolated((Instruction)o, "If stack top's size is 2 and stack-next-to-top's size is 1, then stack next-to-next-to-top's size must also be 1. But it is '" + 
/*  785 */           stack().peek(2) + "' of size '" + stack().peek(2).getSize() + "'.");
/*  786 */     } else if (stack().peek(1).getSize() == 1 && (stack().peek(2).getSize() == 2 || stack().peek(3).getSize() == 1)) {
/*      */       return;
/*      */     } 
/*  789 */     constraintViolated((Instruction)o, "The operand sizes on the stack do not match any of the four forms of usage of this instruction.");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitF2D(F2D o) {
/*  797 */     if (stack().peek() != Type.FLOAT) {
/*  798 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'float', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitF2I(F2I o) {
/*  807 */     if (stack().peek() != Type.FLOAT) {
/*  808 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'float', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitF2L(F2L o) {
/*  817 */     if (stack().peek() != Type.FLOAT) {
/*  818 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'float', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFADD(FADD o) {
/*  827 */     if (stack().peek() != Type.FLOAT) {
/*  828 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'float', but of type '" + stack().peek() + "'.");
/*      */     }
/*  830 */     if (stack().peek(1) != Type.FLOAT) {
/*  831 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'float', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFALOAD(FALOAD o) {
/*  840 */     indexOfInt((Instruction)o, stack().peek());
/*  841 */     if (stack().peek(1) == Type.NULL) {
/*      */       return;
/*      */     }
/*  844 */     if (!(stack().peek(1) instanceof ArrayType)) {
/*  845 */       constraintViolated((Instruction)o, "Stack next-to-top must be of type float[] but is '" + stack().peek(1) + "'.");
/*      */     }
/*  847 */     Type t = ((ArrayType)stack().peek(1)).getBasicType();
/*  848 */     if (t != Type.FLOAT) {
/*  849 */       constraintViolated((Instruction)o, "Stack next-to-top must be of type float[] but is '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFASTORE(FASTORE o) {
/*  858 */     if (stack().peek() != Type.FLOAT) {
/*  859 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'float', but of type '" + stack().peek() + "'.");
/*      */     }
/*  861 */     indexOfInt((Instruction)o, stack().peek(1));
/*  862 */     if (stack().peek(2) == Type.NULL) {
/*      */       return;
/*      */     }
/*  865 */     if (!(stack().peek(2) instanceof ArrayType)) {
/*  866 */       constraintViolated((Instruction)o, "Stack next-to-next-to-top must be of type float[] but is '" + stack().peek(2) + "'.");
/*      */     }
/*  868 */     Type t = ((ArrayType)stack().peek(2)).getBasicType();
/*  869 */     if (t != Type.FLOAT) {
/*  870 */       constraintViolated((Instruction)o, "Stack next-to-next-to-top must be of type float[] but is '" + stack().peek(2) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFCMPG(FCMPG o) {
/*  879 */     if (stack().peek() != Type.FLOAT) {
/*  880 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'float', but of type '" + stack().peek() + "'.");
/*      */     }
/*  882 */     if (stack().peek(1) != Type.FLOAT) {
/*  883 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'float', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFCMPL(FCMPL o) {
/*  892 */     if (stack().peek() != Type.FLOAT) {
/*  893 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'float', but of type '" + stack().peek() + "'.");
/*      */     }
/*  895 */     if (stack().peek(1) != Type.FLOAT) {
/*  896 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'float', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFCONST(FCONST o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFDIV(FDIV o) {
/*  913 */     if (stack().peek() != Type.FLOAT) {
/*  914 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'float', but of type '" + stack().peek() + "'.");
/*      */     }
/*  916 */     if (stack().peek(1) != Type.FLOAT) {
/*  917 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'float', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFieldInstruction(FieldInstruction o) {
/*  930 */     Constant c = this.cpg.getConstant(o.getIndex());
/*  931 */     if (!(c instanceof org.apache.bcel.classfile.ConstantFieldref)) {
/*  932 */       constraintViolated((Instruction)o, "Index '" + o.getIndex() + "' should refer to a CONSTANT_Fieldref_info structure, but refers to '" + c + "'.");
/*      */     }
/*      */     
/*  935 */     Type t = o.getType(this.cpg);
/*  936 */     if (t instanceof ObjectType) {
/*  937 */       String name = ((ObjectType)t).getClassName();
/*  938 */       Verifier v = VerifierFactory.getVerifier(name);
/*  939 */       VerificationResult vr = v.doPass2();
/*  940 */       if (vr.getStatus() != 1)
/*  941 */         constraintViolated((Instruction)o, "Class '" + name + "' is referenced, but cannot be loaded and resolved: '" + vr + "'."); 
/*      */     } 
/*      */   }
/*      */   
/*      */   private Field visitFieldInstructionInternals(FieldInstruction o) throws ClassNotFoundException {
/*      */     BasicType basicType;
/*  947 */     String fieldName = o.getFieldName(this.cpg);
/*  948 */     JavaClass jc = Repository.lookupClass(getObjectType(o).getClassName());
/*  949 */     Field[] fields = jc.getFields();
/*  950 */     Field f = null;
/*  951 */     for (Field field : fields) {
/*  952 */       if (field.getName().equals(fieldName)) {
/*  953 */         Type fType = Type.getType(field.getSignature());
/*  954 */         Type oType = o.getType(this.cpg);
/*      */ 
/*      */ 
/*      */         
/*  958 */         if (fType.equals(oType)) {
/*  959 */           f = field;
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/*  964 */     if (f == null) {
/*  965 */       throw new AssertionViolatedException("Field '" + fieldName + "' not found in " + jc.getClassName());
/*      */     }
/*  967 */     Type value = stack().peek();
/*  968 */     Type t = Type.getType(f.getSignature());
/*  969 */     Type shouldbe = t;
/*  970 */     if (shouldbe == Type.BOOLEAN || shouldbe == Type.BYTE || shouldbe == Type.CHAR || shouldbe == Type.SHORT) {
/*  971 */       basicType = Type.INT;
/*      */     }
/*  973 */     if (t instanceof ReferenceType) {
/*  974 */       ReferenceType rvalue = null;
/*  975 */       if (value instanceof ReferenceType) {
/*  976 */         rvalue = (ReferenceType)value;
/*  977 */         referenceTypeIsInitialized((Instruction)o, rvalue);
/*      */       } else {
/*  979 */         constraintViolated((Instruction)o, "The stack top type '" + value + "' is not of a reference type as expected.");
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  984 */       if (!rvalue.isAssignmentCompatibleWith((Type)basicType)) {
/*  985 */         constraintViolated((Instruction)o, "The stack top type '" + value + "' is not assignment compatible with '" + basicType + "'.");
/*      */       }
/*  987 */     } else if (basicType != value) {
/*  988 */       constraintViolated((Instruction)o, "The stack top type '" + value + "' is not of type '" + basicType + "' as expected.");
/*      */     } 
/*  990 */     return f;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFLOAD(FLOAD o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFMUL(FMUL o) {
/* 1008 */     if (stack().peek() != Type.FLOAT) {
/* 1009 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'float', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1011 */     if (stack().peek(1) != Type.FLOAT) {
/* 1012 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'float', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFNEG(FNEG o) {
/* 1021 */     if (stack().peek() != Type.FLOAT) {
/* 1022 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'float', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFREM(FREM o) {
/* 1031 */     if (stack().peek() != Type.FLOAT) {
/* 1032 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'float', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1034 */     if (stack().peek(1) != Type.FLOAT) {
/* 1035 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'float', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFRETURN(FRETURN o) {
/* 1044 */     if (stack().peek() != Type.FLOAT) {
/* 1045 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'float', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFSTORE(FSTORE o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFSUB(FSUB o) {
/* 1064 */     if (stack().peek() != Type.FLOAT) {
/* 1065 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'float', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1067 */     if (stack().peek(1) != Type.FLOAT) {
/* 1068 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'float', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitGETFIELD(GETFIELD o) {
/*      */     try {
/* 1078 */       Type objectref = stack().peek();
/* 1079 */       if (!(objectref instanceof ObjectType) && objectref != Type.NULL) {
/* 1080 */         constraintViolated((Instruction)o, "Stack top should be an object reference that's not an array reference, but is '" + objectref + "'.");
/*      */       }
/*      */       
/* 1083 */       String fieldName = o.getFieldName(this.cpg);
/*      */       
/* 1085 */       JavaClass jc = Repository.lookupClass(getObjectType((FieldInstruction)o).getClassName());
/* 1086 */       Field[] fields = jc.getFields();
/* 1087 */       Field f = null;
/* 1088 */       for (Field field : fields) {
/* 1089 */         if (field.getName().equals(fieldName)) {
/* 1090 */           Type fType = Type.getType(field.getSignature());
/* 1091 */           Type oType = o.getType(this.cpg);
/*      */ 
/*      */ 
/*      */           
/* 1095 */           if (fType.equals(oType)) {
/* 1096 */             f = field;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       } 
/* 1102 */       if (f == null) {
/* 1103 */         JavaClass[] superclasses = jc.getSuperClasses();
/* 1104 */         label53: for (JavaClass superclass : superclasses) {
/* 1105 */           fields = superclass.getFields();
/* 1106 */           for (Field field : fields) {
/* 1107 */             if (field.getName().equals(fieldName)) {
/* 1108 */               Type fType = Type.getType(field.getSignature());
/* 1109 */               Type oType = o.getType(this.cpg);
/* 1110 */               if (fType.equals(oType)) {
/* 1111 */                 f = field;
/* 1112 */                 if ((f.getAccessFlags() & 0x5) == 0) {
/* 1113 */                   f = null; break label53;
/*      */                 } 
/*      */                 break label53;
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/* 1120 */         if (f == null) {
/* 1121 */           throw new AssertionViolatedException("Field '" + fieldName + "' not found in " + jc.getClassName());
/*      */         }
/*      */       } 
/*      */       
/* 1125 */       if (f.isProtected()) {
/* 1126 */         ObjectType classtype = getObjectType((FieldInstruction)o);
/* 1127 */         ObjectType curr = ObjectType.getInstance(this.mg.getClassName());
/*      */         
/* 1129 */         if (classtype.equals(curr) || curr.subclassOf(classtype)) {
/* 1130 */           Type t = stack().peek();
/* 1131 */           if (t == Type.NULL) {
/*      */             return;
/*      */           }
/* 1134 */           if (!(t instanceof ObjectType)) {
/* 1135 */             constraintViolated((Instruction)o, "The 'objectref' must refer to an object that's not an array. Found instead: '" + t + "'.");
/*      */           }
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1151 */       if (f.isStatic()) {
/* 1152 */         constraintViolated((Instruction)o, "Referenced field '" + f + "' is static which it shouldn't be.");
/*      */       }
/*      */     }
/* 1155 */     catch (ClassNotFoundException e) {
/*      */       
/* 1157 */       throw new AssertionViolatedException("Missing class: " + e, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitGETSTATIC(GETSTATIC o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitGOTO(GOTO o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitGOTO_W(GOTO_W o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitI2B(I2B o) {
/* 1190 */     if (stack().peek() != Type.INT) {
/* 1191 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitI2C(I2C o) {
/* 1200 */     if (stack().peek() != Type.INT) {
/* 1201 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitI2D(I2D o) {
/* 1210 */     if (stack().peek() != Type.INT) {
/* 1211 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitI2F(I2F o) {
/* 1220 */     if (stack().peek() != Type.INT) {
/* 1221 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitI2L(I2L o) {
/* 1230 */     if (stack().peek() != Type.INT) {
/* 1231 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitI2S(I2S o) {
/* 1240 */     if (stack().peek() != Type.INT) {
/* 1241 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIADD(IADD o) {
/* 1250 */     if (stack().peek() != Type.INT) {
/* 1251 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1253 */     if (stack().peek(1) != Type.INT) {
/* 1254 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIALOAD(IALOAD o) {
/* 1263 */     indexOfInt((Instruction)o, stack().peek());
/* 1264 */     if (stack().peek(1) == Type.NULL) {
/*      */       return;
/*      */     }
/* 1267 */     if (!(stack().peek(1) instanceof ArrayType)) {
/* 1268 */       constraintViolated((Instruction)o, "Stack next-to-top must be of type int[] but is '" + stack().peek(1) + "'.");
/*      */     }
/* 1270 */     Type t = ((ArrayType)stack().peek(1)).getBasicType();
/* 1271 */     if (t != Type.INT) {
/* 1272 */       constraintViolated((Instruction)o, "Stack next-to-top must be of type int[] but is '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIAND(IAND o) {
/* 1281 */     if (stack().peek() != Type.INT) {
/* 1282 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1284 */     if (stack().peek(1) != Type.INT) {
/* 1285 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIASTORE(IASTORE o) {
/* 1294 */     if (stack().peek() != Type.INT) {
/* 1295 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1297 */     indexOfInt((Instruction)o, stack().peek(1));
/* 1298 */     if (stack().peek(2) == Type.NULL) {
/*      */       return;
/*      */     }
/* 1301 */     if (!(stack().peek(2) instanceof ArrayType)) {
/* 1302 */       constraintViolated((Instruction)o, "Stack next-to-next-to-top must be of type int[] but is '" + stack().peek(2) + "'.");
/*      */     }
/* 1304 */     Type t = ((ArrayType)stack().peek(2)).getBasicType();
/* 1305 */     if (t != Type.INT) {
/* 1306 */       constraintViolated((Instruction)o, "Stack next-to-next-to-top must be of type int[] but is '" + stack().peek(2) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitICONST(ICONST o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIDIV(IDIV o) {
/* 1323 */     if (stack().peek() != Type.INT) {
/* 1324 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1326 */     if (stack().peek(1) != Type.INT) {
/* 1327 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ACMPEQ(IF_ACMPEQ o) {
/* 1336 */     if (!(stack().peek() instanceof ReferenceType)) {
/* 1337 */       constraintViolated((Instruction)o, "The value at the stack top is not of a ReferenceType, but of type '" + stack().peek() + "'.");
/*      */     }
/*      */ 
/*      */     
/* 1341 */     if (!(stack().peek(1) instanceof ReferenceType)) {
/* 1342 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of a ReferenceType, but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ACMPNE(IF_ACMPNE o) {
/* 1353 */     if (!(stack().peek() instanceof ReferenceType)) {
/* 1354 */       constraintViolated((Instruction)o, "The value at the stack top is not of a ReferenceType, but of type '" + stack().peek() + "'.");
/*      */     }
/*      */     
/* 1357 */     if (!(stack().peek(1) instanceof ReferenceType)) {
/* 1358 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of a ReferenceType, but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ICMPEQ(IF_ICMPEQ o) {
/* 1368 */     if (stack().peek() != Type.INT) {
/* 1369 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1371 */     if (stack().peek(1) != Type.INT) {
/* 1372 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ICMPGE(IF_ICMPGE o) {
/* 1381 */     if (stack().peek() != Type.INT) {
/* 1382 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1384 */     if (stack().peek(1) != Type.INT) {
/* 1385 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ICMPGT(IF_ICMPGT o) {
/* 1394 */     if (stack().peek() != Type.INT) {
/* 1395 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1397 */     if (stack().peek(1) != Type.INT) {
/* 1398 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ICMPLE(IF_ICMPLE o) {
/* 1407 */     if (stack().peek() != Type.INT) {
/* 1408 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1410 */     if (stack().peek(1) != Type.INT) {
/* 1411 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ICMPLT(IF_ICMPLT o) {
/* 1420 */     if (stack().peek() != Type.INT) {
/* 1421 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1423 */     if (stack().peek(1) != Type.INT) {
/* 1424 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ICMPNE(IF_ICMPNE o) {
/* 1433 */     if (stack().peek() != Type.INT) {
/* 1434 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1436 */     if (stack().peek(1) != Type.INT) {
/* 1437 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFEQ(IFEQ o) {
/* 1446 */     if (stack().peek() != Type.INT) {
/* 1447 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFGE(IFGE o) {
/* 1456 */     if (stack().peek() != Type.INT) {
/* 1457 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFGT(IFGT o) {
/* 1466 */     if (stack().peek() != Type.INT) {
/* 1467 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFLE(IFLE o) {
/* 1476 */     if (stack().peek() != Type.INT) {
/* 1477 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFLT(IFLT o) {
/* 1486 */     if (stack().peek() != Type.INT) {
/* 1487 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFNE(IFNE o) {
/* 1496 */     if (stack().peek() != Type.INT) {
/* 1497 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFNONNULL(IFNONNULL o) {
/* 1506 */     if (!(stack().peek() instanceof ReferenceType)) {
/* 1507 */       constraintViolated((Instruction)o, "The value at the stack top is not of a ReferenceType, but of type '" + stack().peek() + "'.");
/*      */     }
/* 1509 */     referenceTypeIsInitialized((Instruction)o, (ReferenceType)stack().peek());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFNULL(IFNULL o) {
/* 1517 */     if (!(stack().peek() instanceof ReferenceType)) {
/* 1518 */       constraintViolated((Instruction)o, "The value at the stack top is not of a ReferenceType, but of type '" + stack().peek() + "'.");
/*      */     }
/* 1520 */     referenceTypeIsInitialized((Instruction)o, (ReferenceType)stack().peek());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIINC(IINC o) {
/* 1529 */     if (locals().maxLocals() <= ((o.getType(this.cpg).getSize() == 1) ? o.getIndex() : (o.getIndex() + 1))) {
/* 1530 */       constraintViolated((Instruction)o, "The 'index' is not a valid index into the local variable array.");
/*      */     }
/*      */     
/* 1533 */     indexOfInt((Instruction)o, locals().get(o.getIndex()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitILOAD(ILOAD o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIMPDEP1(IMPDEP1 o) {
/* 1549 */     throw new AssertionViolatedException("In this JustIce verification pass there should not occur an illegal instruction such as IMPDEP1.");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIMPDEP2(IMPDEP2 o) {
/* 1557 */     throw new AssertionViolatedException("In this JustIce verification pass there should not occur an illegal instruction such as IMPDEP2.");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIMUL(IMUL o) {
/* 1565 */     if (stack().peek() != Type.INT) {
/* 1566 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1568 */     if (stack().peek(1) != Type.INT) {
/* 1569 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitINEG(INEG o) {
/* 1578 */     if (stack().peek() != Type.INT) {
/* 1579 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitINSTANCEOF(INSTANCEOF o) {
/* 1589 */     Type objectref = stack().peek(0);
/* 1590 */     if (!(objectref instanceof ReferenceType)) {
/* 1591 */       constraintViolated((Instruction)o, "The 'objectref' is not of a ReferenceType but of type " + objectref + ".");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1599 */     Constant c = this.cpg.getConstant(o.getIndex());
/* 1600 */     if (!(c instanceof org.apache.bcel.classfile.ConstantClass)) {
/* 1601 */       constraintViolated((Instruction)o, "The Constant at 'index' is not a ConstantClass, but '" + c + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitINVOKEDYNAMIC(INVOKEDYNAMIC o) {
/* 1612 */     throw new UnsupportedOperationException("INVOKEDYNAMIC instruction is not supported at this time");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitInvokeInstruction(InvokeInstruction o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitINVOKEINTERFACE(INVOKEINTERFACE o) {
/* 1633 */     int count = o.getCount();
/* 1634 */     if (count == 0) {
/* 1635 */       constraintViolated((Instruction)o, "The 'count' argument must not be 0.");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1643 */     Type t = o.getType(this.cpg);
/* 1644 */     if (t instanceof ObjectType) {
/* 1645 */       String name = ((ObjectType)t).getClassName();
/* 1646 */       Verifier v = VerifierFactory.getVerifier(name);
/* 1647 */       VerificationResult vr = v.doPass2();
/* 1648 */       if (vr.getStatus() != 1) {
/* 1649 */         constraintViolated((Instruction)o, "Class '" + name + "' is referenced, but cannot be loaded and resolved: '" + vr + "'.");
/*      */       }
/*      */     } 
/*      */     
/* 1653 */     Type[] argtypes = o.getArgumentTypes(this.cpg);
/* 1654 */     int nargs = argtypes.length;
/*      */     
/* 1656 */     for (int i = nargs - 1; i >= 0; i--) {
/* 1657 */       BasicType basicType; Type fromStack = stack().peek(nargs - 1 - i);
/* 1658 */       Type fromDesc = argtypes[i];
/* 1659 */       if (fromDesc == Type.BOOLEAN || fromDesc == Type.BYTE || fromDesc == Type.CHAR || fromDesc == Type.SHORT) {
/* 1660 */         basicType = Type.INT;
/*      */       }
/* 1662 */       if (!fromStack.equals(basicType)) {
/* 1663 */         if (fromStack instanceof ReferenceType && basicType instanceof ReferenceType) {
/* 1664 */           ReferenceType rFromStack = (ReferenceType)fromStack;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1672 */           referenceTypeIsInitialized((Instruction)o, rFromStack);
/*      */         } else {
/* 1674 */           constraintViolated((Instruction)o, "Expecting a '" + basicType + "' but found a '" + fromStack + "' on the stack.");
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/* 1679 */     Type objref = stack().peek(nargs);
/* 1680 */     if (objref == Type.NULL) {
/*      */       return;
/*      */     }
/* 1683 */     if (!(objref instanceof ReferenceType)) {
/* 1684 */       constraintViolated((Instruction)o, "Expecting a reference type as 'objectref' on the stack, not a '" + objref + "'.");
/*      */     }
/* 1686 */     referenceTypeIsInitialized((Instruction)o, (ReferenceType)objref);
/* 1687 */     if (!(objref instanceof ObjectType)) {
/* 1688 */       if (!(objref instanceof ArrayType)) {
/* 1689 */         constraintViolated((Instruction)o, "Expecting an ObjectType as 'objectref' on the stack, not a '" + objref + "'.");
/*      */       } else {
/* 1691 */         ObjectType objectType = GENERIC_ARRAY;
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1703 */     int countedCount = 1;
/* 1704 */     for (int j = 0; j < nargs; j++) {
/* 1705 */       countedCount += argtypes[j].getSize();
/*      */     }
/* 1707 */     if (count != countedCount) {
/* 1708 */       constraintViolated((Instruction)o, "The 'count' argument should probably read '" + countedCount + "' but is '" + count + "'.");
/*      */     }
/*      */   }
/*      */   
/*      */   private int visitInvokeInternals(InvokeInstruction o) throws ClassNotFoundException {
/* 1713 */     Type t = o.getType(this.cpg);
/* 1714 */     if (t instanceof ObjectType) {
/* 1715 */       String name = ((ObjectType)t).getClassName();
/* 1716 */       Verifier v = VerifierFactory.getVerifier(name);
/* 1717 */       VerificationResult vr = v.doPass2();
/* 1718 */       if (vr.getStatus() != 1) {
/* 1719 */         constraintViolated((Instruction)o, "Class '" + name + "' is referenced, but cannot be loaded and resolved: '" + vr + "'.");
/*      */       }
/*      */     } 
/*      */     
/* 1723 */     Type[] argtypes = o.getArgumentTypes(this.cpg);
/* 1724 */     int nargs = argtypes.length;
/*      */     
/* 1726 */     for (int i = nargs - 1; i >= 0; i--) {
/* 1727 */       BasicType basicType; Type fromStack = stack().peek(nargs - 1 - i);
/* 1728 */       Type fromDesc = argtypes[i];
/* 1729 */       if (fromDesc == Type.BOOLEAN || fromDesc == Type.BYTE || fromDesc == Type.CHAR || fromDesc == Type.SHORT) {
/* 1730 */         basicType = Type.INT;
/*      */       }
/* 1732 */       if (!fromStack.equals(basicType)) {
/* 1733 */         if (fromStack instanceof ReferenceType && basicType instanceof ReferenceType) {
/* 1734 */           ReferenceType rFromStack = (ReferenceType)fromStack;
/* 1735 */           ReferenceType rFromDesc = (ReferenceType)basicType;
/*      */ 
/*      */           
/* 1738 */           if (!rFromStack.isAssignmentCompatibleWith((Type)rFromDesc)) {
/* 1739 */             constraintViolated((Instruction)o, "Expecting a '" + basicType + "' but found a '" + fromStack + "' on the stack (which is not assignment compatible).");
/*      */           }
/*      */           
/* 1742 */           referenceTypeIsInitialized((Instruction)o, rFromStack);
/*      */         } else {
/* 1744 */           constraintViolated((Instruction)o, "Expecting a '" + basicType + "' but found a '" + fromStack + "' on the stack.");
/*      */         } 
/*      */       }
/*      */     } 
/* 1748 */     return nargs;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitINVOKESPECIAL(INVOKESPECIAL o) {
/*      */     try {
/*      */       ObjectType objectType;
/* 1758 */       if (o.getMethodName(this.cpg).equals("<init>") && !(stack().peek((o.getArgumentTypes(this.cpg)).length) instanceof UninitializedObjectType)) {
/* 1759 */         constraintViolated((Instruction)o, "Possibly initializing object twice. A valid instruction sequence must not have an uninitialized object on the operand stack or in a local variable during a backwards branch, or in a local variable in code protected by an exception handler. Please see The Java Virtual Machine Specification, Second Edition, 4.9.4 (pages 147 and 148) for details.");
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1768 */       int nargs = visitInvokeInternals((InvokeInstruction)o);
/* 1769 */       Type objref = stack().peek(nargs);
/* 1770 */       if (objref == Type.NULL) {
/*      */         return;
/*      */       }
/* 1773 */       if (!(objref instanceof ReferenceType)) {
/* 1774 */         constraintViolated((Instruction)o, "Expecting a reference type as 'objectref' on the stack, not a '" + objref + "'.");
/*      */       }
/* 1776 */       String objRefClassName = null;
/* 1777 */       if (!o.getMethodName(this.cpg).equals("<init>")) {
/* 1778 */         referenceTypeIsInitialized((Instruction)o, (ReferenceType)objref);
/* 1779 */         if (!(objref instanceof ObjectType)) {
/* 1780 */           if (!(objref instanceof ArrayType)) {
/* 1781 */             constraintViolated((Instruction)o, "Expecting an ObjectType as 'objectref' on the stack, not a '" + objref + "'.");
/*      */           } else {
/* 1783 */             objectType = GENERIC_ARRAY;
/*      */           } 
/*      */         }
/*      */         
/* 1787 */         objRefClassName = objectType.getClassName();
/*      */       } else {
/* 1789 */         if (!(objectType instanceof UninitializedObjectType)) {
/* 1790 */           constraintViolated((Instruction)o, "Expecting an UninitializedObjectType as 'objectref' on the stack, not a '" + objectType + "'. Otherwise, you couldn't invoke a method since an array has no methods (not to speak of a return address).");
/*      */         }
/*      */         
/* 1793 */         objRefClassName = ((UninitializedObjectType)objectType).getInitialized().getClassName();
/*      */       } 
/*      */       
/* 1796 */       String theClass = o.getClassName(this.cpg);
/* 1797 */       if (!Repository.instanceOf(objRefClassName, theClass)) {
/* 1798 */         constraintViolated((Instruction)o, "The 'objref' item '" + objectType + "' does not implement '" + theClass + "' as expected.");
/*      */       }
/*      */     }
/* 1801 */     catch (ClassNotFoundException e) {
/*      */       
/* 1803 */       throw new AssertionViolatedException("Missing class: " + e, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitINVOKESTATIC(INVOKESTATIC o) {
/*      */     try {
/* 1814 */       visitInvokeInternals((InvokeInstruction)o);
/* 1815 */     } catch (ClassNotFoundException e) {
/*      */       
/* 1817 */       throw new AssertionViolatedException("Missing class: " + e, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitINVOKEVIRTUAL(INVOKEVIRTUAL o) {
/*      */     try {
/*      */       ObjectType objectType;
/* 1829 */       int nargs = visitInvokeInternals((InvokeInstruction)o);
/* 1830 */       Type objref = stack().peek(nargs);
/* 1831 */       if (objref == Type.NULL) {
/*      */         return;
/*      */       }
/* 1834 */       if (!(objref instanceof ReferenceType)) {
/* 1835 */         constraintViolated((Instruction)o, "Expecting a reference type as 'objectref' on the stack, not a '" + objref + "'.");
/*      */       }
/* 1837 */       referenceTypeIsInitialized((Instruction)o, (ReferenceType)objref);
/* 1838 */       if (!(objref instanceof ObjectType)) {
/* 1839 */         if (!(objref instanceof ArrayType)) {
/* 1840 */           constraintViolated((Instruction)o, "Expecting an ObjectType as 'objectref' on the stack, not a '" + objref + "'.");
/*      */         } else {
/* 1842 */           objectType = GENERIC_ARRAY;
/*      */         } 
/*      */       }
/*      */       
/* 1846 */       String objRefClassName = objectType.getClassName();
/*      */       
/* 1848 */       String theClass = o.getClassName(this.cpg);
/*      */       
/* 1850 */       if (!Repository.instanceOf(objRefClassName, theClass)) {
/* 1851 */         constraintViolated((Instruction)o, "The 'objref' item '" + objectType + "' does not implement '" + theClass + "' as expected.");
/*      */       }
/* 1853 */     } catch (ClassNotFoundException e) {
/*      */       
/* 1855 */       throw new AssertionViolatedException("Missing class: " + e, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIOR(IOR o) {
/* 1864 */     if (stack().peek() != Type.INT) {
/* 1865 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1867 */     if (stack().peek(1) != Type.INT) {
/* 1868 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIREM(IREM o) {
/* 1877 */     if (stack().peek() != Type.INT) {
/* 1878 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1880 */     if (stack().peek(1) != Type.INT) {
/* 1881 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIRETURN(IRETURN o) {
/* 1890 */     if (stack().peek() != Type.INT) {
/* 1891 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitISHL(ISHL o) {
/* 1900 */     if (stack().peek() != Type.INT) {
/* 1901 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1903 */     if (stack().peek(1) != Type.INT) {
/* 1904 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitISHR(ISHR o) {
/* 1913 */     if (stack().peek() != Type.INT) {
/* 1914 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1916 */     if (stack().peek(1) != Type.INT) {
/* 1917 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitISTORE(ISTORE o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitISUB(ISUB o) {
/* 1936 */     if (stack().peek() != Type.INT) {
/* 1937 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1939 */     if (stack().peek(1) != Type.INT) {
/* 1940 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIUSHR(IUSHR o) {
/* 1949 */     if (stack().peek() != Type.INT) {
/* 1950 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1952 */     if (stack().peek(1) != Type.INT) {
/* 1953 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIXOR(IXOR o) {
/* 1962 */     if (stack().peek() != Type.INT) {
/* 1963 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 1965 */     if (stack().peek(1) != Type.INT) {
/* 1966 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'int', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitJSR(JSR o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitJSR_W(JSR_W o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitL2D(L2D o) {
/* 1991 */     if (stack().peek() != Type.LONG) {
/* 1992 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitL2F(L2F o) {
/* 2001 */     if (stack().peek() != Type.LONG) {
/* 2002 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitL2I(L2I o) {
/* 2011 */     if (stack().peek() != Type.LONG) {
/* 2012 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLADD(LADD o) {
/* 2021 */     if (stack().peek() != Type.LONG) {
/* 2022 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2024 */     if (stack().peek(1) != Type.LONG) {
/* 2025 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'long', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLALOAD(LALOAD o) {
/* 2034 */     indexOfInt((Instruction)o, stack().peek());
/* 2035 */     if (stack().peek(1) == Type.NULL) {
/*      */       return;
/*      */     }
/* 2038 */     if (!(stack().peek(1) instanceof ArrayType)) {
/* 2039 */       constraintViolated((Instruction)o, "Stack next-to-top must be of type long[] but is '" + stack().peek(1) + "'.");
/*      */     }
/* 2041 */     Type t = ((ArrayType)stack().peek(1)).getBasicType();
/* 2042 */     if (t != Type.LONG) {
/* 2043 */       constraintViolated((Instruction)o, "Stack next-to-top must be of type long[] but is '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLAND(LAND o) {
/* 2052 */     if (stack().peek() != Type.LONG) {
/* 2053 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2055 */     if (stack().peek(1) != Type.LONG) {
/* 2056 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'long', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLASTORE(LASTORE o) {
/* 2065 */     if (stack().peek() != Type.LONG) {
/* 2066 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2068 */     indexOfInt((Instruction)o, stack().peek(1));
/* 2069 */     if (stack().peek(2) == Type.NULL) {
/*      */       return;
/*      */     }
/* 2072 */     if (!(stack().peek(2) instanceof ArrayType)) {
/* 2073 */       constraintViolated((Instruction)o, "Stack next-to-next-to-top must be of type long[] but is '" + stack().peek(2) + "'.");
/*      */     }
/* 2075 */     Type t = ((ArrayType)stack().peek(2)).getBasicType();
/* 2076 */     if (t != Type.LONG) {
/* 2077 */       constraintViolated((Instruction)o, "Stack next-to-next-to-top must be of type long[] but is '" + stack().peek(2) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLCMP(LCMP o) {
/* 2086 */     if (stack().peek() != Type.LONG) {
/* 2087 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2089 */     if (stack().peek(1) != Type.LONG) {
/* 2090 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'long', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLCONST(LCONST o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLDC(LDC o) {
/* 2109 */     Constant c = this.cpg.getConstant(o.getIndex());
/* 2110 */     if (!(c instanceof org.apache.bcel.classfile.ConstantInteger) && !(c instanceof org.apache.bcel.classfile.ConstantFloat) && !(c instanceof org.apache.bcel.classfile.ConstantString) && !(c instanceof org.apache.bcel.classfile.ConstantClass)) {
/* 2111 */       constraintViolated((Instruction)o, "Referenced constant should be a CONSTANT_Integer, a CONSTANT_Float, a CONSTANT_String or a CONSTANT_Class, but is '" + c + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLDC_W(LDC_W o) {
/* 2122 */     Constant c = this.cpg.getConstant(o.getIndex());
/* 2123 */     if (!(c instanceof org.apache.bcel.classfile.ConstantInteger) && !(c instanceof org.apache.bcel.classfile.ConstantFloat) && !(c instanceof org.apache.bcel.classfile.ConstantString) && !(c instanceof org.apache.bcel.classfile.ConstantClass)) {
/* 2124 */       constraintViolated((Instruction)o, "Referenced constant should be a CONSTANT_Integer, a CONSTANT_Float, a CONSTANT_String or a CONSTANT_Class, but is '" + c + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLDC2_W(LDC2_W o) {
/* 2136 */     Constant c = this.cpg.getConstant(o.getIndex());
/* 2137 */     if (!(c instanceof org.apache.bcel.classfile.ConstantLong) && !(c instanceof org.apache.bcel.classfile.ConstantDouble)) {
/* 2138 */       constraintViolated((Instruction)o, "Referenced constant should be a CONSTANT_Integer, a CONSTANT_Float or a CONSTANT_String, but is '" + c + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLDIV(LDIV o) {
/* 2147 */     if (stack().peek() != Type.LONG) {
/* 2148 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2150 */     if (stack().peek(1) != Type.LONG) {
/* 2151 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'long', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLLOAD(LLOAD o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLMUL(LMUL o) {
/* 2170 */     if (stack().peek() != Type.LONG) {
/* 2171 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2173 */     if (stack().peek(1) != Type.LONG) {
/* 2174 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'long', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLNEG(LNEG o) {
/* 2183 */     if (stack().peek() != Type.LONG) {
/* 2184 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLoadClass(LoadClass o) {
/* 2193 */     ObjectType t = o.getLoadClassType(this.cpg);
/* 2194 */     if (t != null) {
/* 2195 */       Verifier v = VerifierFactory.getVerifier(t.getClassName());
/* 2196 */       VerificationResult vr = v.doPass2();
/* 2197 */       if (vr.getStatus() != 1) {
/* 2198 */         constraintViolated((Instruction)o, "Class '" + o
/* 2199 */             .getLoadClassType(this.cpg).getClassName() + "' is referenced, but cannot be loaded and resolved: '" + vr + "'.");
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLoadInstruction(LoadInstruction o) {
/* 2212 */     if (locals().get(o.getIndex()) == Type.UNKNOWN) {
/* 2213 */       constraintViolated((Instruction)o, "Read-Access on local variable " + o.getIndex() + " with unknown content.");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2219 */     if (o.getType(this.cpg).getSize() == 2 && locals().get(o.getIndex() + 1) != Type.UNKNOWN) {
/* 2220 */       constraintViolated((Instruction)o, "Reading a two-locals value from local variables " + o
/* 2221 */           .getIndex() + " and " + (o.getIndex() + 1) + " where the latter one is destroyed.");
/*      */     }
/*      */ 
/*      */     
/* 2225 */     if (!(o instanceof ALOAD)) {
/* 2226 */       if (locals().get(o.getIndex()) != o.getType(this.cpg)) {
/* 2227 */         constraintViolated((Instruction)o, "Local Variable type and LOADing Instruction type mismatch: Local Variable: '" + locals().get(o.getIndex()) + "'; Instruction type: '" + o
/* 2228 */             .getType(this.cpg) + "'.");
/*      */       }
/* 2230 */     } else if (!(locals().get(o.getIndex()) instanceof ReferenceType)) {
/* 2231 */       constraintViolated((Instruction)o, "Local Variable type and LOADing Instruction type mismatch: Local Variable: '" + locals().get(o.getIndex()) + "'; Instruction expects a ReferenceType.");
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2238 */     if (stack().maxStack() - stack().slotsUsed() < o.getType(this.cpg).getSize()) {
/* 2239 */       constraintViolated((Instruction)o, "Not enough free stack slots to load a '" + o.getType(this.cpg) + "' onto the OperandStack.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLocalVariableInstruction(LocalVariableInstruction o) {
/* 2249 */     if (locals().maxLocals() <= ((o.getType(this.cpg).getSize() == 1) ? o.getIndex() : (o.getIndex() + 1))) {
/* 2250 */       constraintViolated((Instruction)o, "The 'index' is not a valid index into the local variable array.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLOOKUPSWITCH(LOOKUPSWITCH o) {
/* 2259 */     if (stack().peek() != Type.INT) {
/* 2260 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLOR(LOR o) {
/* 2270 */     if (stack().peek() != Type.LONG) {
/* 2271 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2273 */     if (stack().peek(1) != Type.LONG) {
/* 2274 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'long', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLREM(LREM o) {
/* 2283 */     if (stack().peek() != Type.LONG) {
/* 2284 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2286 */     if (stack().peek(1) != Type.LONG) {
/* 2287 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'long', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLRETURN(LRETURN o) {
/* 2296 */     if (stack().peek() != Type.LONG) {
/* 2297 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLSHL(LSHL o) {
/* 2306 */     if (stack().peek() != Type.INT) {
/* 2307 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2309 */     if (stack().peek(1) != Type.LONG) {
/* 2310 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'long', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLSHR(LSHR o) {
/* 2319 */     if (stack().peek() != Type.INT) {
/* 2320 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2322 */     if (stack().peek(1) != Type.LONG) {
/* 2323 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'long', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLSTORE(LSTORE o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLSUB(LSUB o) {
/* 2342 */     if (stack().peek() != Type.LONG) {
/* 2343 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2345 */     if (stack().peek(1) != Type.LONG) {
/* 2346 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'long', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLUSHR(LUSHR o) {
/* 2355 */     if (stack().peek() != Type.INT) {
/* 2356 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2358 */     if (stack().peek(1) != Type.LONG) {
/* 2359 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'long', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLXOR(LXOR o) {
/* 2368 */     if (stack().peek() != Type.LONG) {
/* 2369 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'long', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2371 */     if (stack().peek(1) != Type.LONG) {
/* 2372 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of type 'long', but of type '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitMONITORENTER(MONITORENTER o) {
/* 2381 */     if (!(stack().peek() instanceof ReferenceType)) {
/* 2382 */       constraintViolated((Instruction)o, "The stack top should be of a ReferenceType, but is '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitMONITOREXIT(MONITOREXIT o) {
/* 2392 */     if (!(stack().peek() instanceof ReferenceType)) {
/* 2393 */       constraintViolated((Instruction)o, "The stack top should be of a ReferenceType, but is '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitMULTIANEWARRAY(MULTIANEWARRAY o) {
/* 2403 */     int dimensions = o.getDimensions();
/*      */     
/* 2405 */     for (int i = 0; i < dimensions; i++) {
/* 2406 */       if (stack().peek(i) != Type.INT) {
/* 2407 */         constraintViolated((Instruction)o, "The '" + dimensions + "' upper stack types should be 'int' but aren't.");
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitNEW(NEW o) {
/* 2422 */     Type t = o.getType(this.cpg);
/* 2423 */     if (!(t instanceof ReferenceType)) {
/* 2424 */       throw new AssertionViolatedException("NEW.getType() returning a non-reference type?!");
/*      */     }
/* 2426 */     if (!(t instanceof ObjectType)) {
/* 2427 */       constraintViolated((Instruction)o, "Expecting a class type (ObjectType) to work on. Found: '" + t + "'.");
/*      */     }
/* 2429 */     ObjectType obj = (ObjectType)t;
/*      */ 
/*      */     
/*      */     try {
/* 2433 */       if (!obj.referencesClassExact()) {
/* 2434 */         constraintViolated((Instruction)o, "Expecting a class type (ObjectType) to work on. Found: '" + obj + "'.");
/*      */       }
/* 2436 */     } catch (ClassNotFoundException e) {
/* 2437 */       constraintViolated((Instruction)o, "Expecting a class type (ObjectType) to work on. Found: '" + obj + "'. which threw " + e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitNEWARRAY(NEWARRAY o) {
/* 2446 */     if (stack().peek() != Type.INT) {
/* 2447 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitNOP(NOP o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitPOP(POP o) {
/* 2464 */     if (stack().peek().getSize() != 1) {
/* 2465 */       constraintViolated((Instruction)o, "Stack top size should be 1 but stack top is '" + stack().peek() + "' of size '" + stack().peek().getSize() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitPOP2(POP2 o) {
/* 2474 */     if (stack().peek().getSize() != 2) {
/* 2475 */       constraintViolated((Instruction)o, "Stack top size should be 2 but stack top is '" + stack().peek() + "' of size '" + stack().peek().getSize() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitPUTFIELD(PUTFIELD o) {
/*      */     try {
/* 2486 */       Type objectref = stack().peek(1);
/* 2487 */       if (!(objectref instanceof ObjectType) && objectref != Type.NULL) {
/* 2488 */         constraintViolated((Instruction)o, "Stack next-to-top should be an object reference that's not an array reference, but is '" + objectref + "'.");
/*      */       }
/*      */       
/* 2491 */       Field f = visitFieldInstructionInternals((FieldInstruction)o);
/*      */       
/* 2493 */       if (f.isProtected()) {
/* 2494 */         ObjectType classtype = getObjectType((FieldInstruction)o);
/* 2495 */         ObjectType curr = ObjectType.getInstance(this.mg.getClassName());
/*      */         
/* 2497 */         if (classtype.equals(curr) || curr.subclassOf(classtype)) {
/* 2498 */           Type tp = stack().peek(1);
/* 2499 */           if (tp == Type.NULL) {
/*      */             return;
/*      */           }
/* 2502 */           if (!(tp instanceof ObjectType)) {
/* 2503 */             constraintViolated((Instruction)o, "The 'objectref' must refer to an object that's not an array. Found instead: '" + tp + "'.");
/*      */           }
/* 2505 */           ObjectType objreftype = (ObjectType)tp;
/* 2506 */           if (!objreftype.equals(curr) && !objreftype.subclassOf(curr)) {
/* 2507 */             constraintViolated((Instruction)o, "The referenced field has the ACC_PROTECTED modifier, and it's a member of the current class or a superclass of the current class. However, the referenced object type '" + 
/*      */                 
/* 2509 */                 stack().peek() + "' is not the current class or a subclass of the current class.");
/*      */           }
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2516 */       if (f.isStatic()) {
/* 2517 */         constraintViolated((Instruction)o, "Referenced field '" + f + "' is static which it shouldn't be.");
/*      */       }
/*      */     }
/* 2520 */     catch (ClassNotFoundException e) {
/*      */       
/* 2522 */       throw new AssertionViolatedException("Missing class: " + e, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitPUTSTATIC(PUTSTATIC o) {
/*      */     try {
/* 2532 */       visitFieldInstructionInternals((FieldInstruction)o);
/* 2533 */     } catch (ClassNotFoundException e) {
/*      */       
/* 2535 */       throw new AssertionViolatedException("Missing class: " + e, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitRET(RET o) {
/* 2544 */     if (!(locals().get(o.getIndex()) instanceof ReturnaddressType)) {
/* 2545 */       constraintViolated((Instruction)o, "Expecting a ReturnaddressType in local variable " + o.getIndex() + ".");
/*      */     }
/* 2547 */     if (locals().get(o.getIndex()) == ReturnaddressType.NO_TARGET) {
/* 2548 */       throw new AssertionViolatedException("RET expecting a target!");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitRETURN(RETURN o) {
/* 2559 */     if (this.mg.getName().equals("<init>") && Frame.getThis() != null && !this.mg.getClassName().equals(Type.OBJECT.getClassName())) {
/* 2560 */       constraintViolated((Instruction)o, "Leaving a constructor that itself did not call a constructor.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitReturnInstruction(ReturnInstruction o) {
/*      */     BasicType basicType;
/* 2569 */     Type methodType = this.mg.getType();
/* 2570 */     if (methodType == Type.BOOLEAN || methodType == Type.BYTE || methodType == Type.SHORT || methodType == Type.CHAR) {
/* 2571 */       basicType = Type.INT;
/*      */     }
/*      */     
/* 2574 */     if (o instanceof RETURN) {
/* 2575 */       if (basicType == Type.VOID) {
/*      */         return;
/*      */       }
/* 2578 */       constraintViolated((Instruction)o, "RETURN instruction in non-void method.");
/*      */     } 
/* 2580 */     if (o instanceof ARETURN) {
/* 2581 */       if (basicType == Type.VOID) {
/* 2582 */         constraintViolated((Instruction)o, "ARETURN instruction in void method.");
/*      */       }
/* 2584 */       if (stack().peek() == Type.NULL) {
/*      */         return;
/*      */       }
/* 2587 */       if (!(stack().peek() instanceof ReferenceType)) {
/* 2588 */         constraintViolated((Instruction)o, "Reference type expected on top of stack, but is: '" + stack().peek() + "'.");
/*      */       }
/* 2590 */       referenceTypeIsInitialized((Instruction)o, (ReferenceType)stack().peek());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 2598 */     else if (!basicType.equals(stack().peek())) {
/* 2599 */       constraintViolated((Instruction)o, "Current method has return type of '" + this.mg.getType() + "' expecting a '" + basicType + "' on top of the stack. But stack top is a '" + 
/* 2600 */           stack().peek() + "'.");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitSALOAD(SALOAD o) {
/* 2609 */     indexOfInt((Instruction)o, stack().peek());
/* 2610 */     if (stack().peek(1) == Type.NULL) {
/*      */       return;
/*      */     }
/* 2613 */     if (!(stack().peek(1) instanceof ArrayType)) {
/* 2614 */       constraintViolated((Instruction)o, "Stack next-to-top must be of type short[] but is '" + stack().peek(1) + "'.");
/*      */     }
/* 2616 */     Type t = ((ArrayType)stack().peek(1)).getBasicType();
/* 2617 */     if (t != Type.SHORT) {
/* 2618 */       constraintViolated((Instruction)o, "Stack next-to-top must be of type short[] but is '" + stack().peek(1) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitSASTORE(SASTORE o) {
/* 2627 */     if (stack().peek() != Type.INT) {
/* 2628 */       constraintViolated((Instruction)o, "The value at the stack top is not of type 'int', but of type '" + stack().peek() + "'.");
/*      */     }
/* 2630 */     indexOfInt((Instruction)o, stack().peek(1));
/* 2631 */     if (stack().peek(2) == Type.NULL) {
/*      */       return;
/*      */     }
/* 2634 */     if (!(stack().peek(2) instanceof ArrayType)) {
/* 2635 */       constraintViolated((Instruction)o, "Stack next-to-next-to-top must be of type short[] but is '" + stack().peek(2) + "'.");
/*      */     }
/* 2637 */     Type t = ((ArrayType)stack().peek(2)).getBasicType();
/* 2638 */     if (t != Type.SHORT) {
/* 2639 */       constraintViolated((Instruction)o, "Stack next-to-next-to-top must be of type short[] but is '" + stack().peek(2) + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitSIPUSH(SIPUSH o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitStackConsumer(StackConsumer o) {
/* 2656 */     _visitStackAccessor((Instruction)o);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitStackInstruction(StackInstruction o) {
/* 2664 */     _visitStackAccessor((Instruction)o);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitStackProducer(StackProducer o) {
/* 2672 */     _visitStackAccessor((Instruction)o);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitStoreInstruction(StoreInstruction o) {
/* 2682 */     if (stack().isEmpty()) {
/* 2683 */       constraintViolated((Instruction)o, "Cannot STORE: Stack to read from is empty.");
/*      */     }
/*      */     
/* 2686 */     if (!(o instanceof ASTORE)) {
/* 2687 */       if (stack().peek() != o.getType(this.cpg)) {
/* 2688 */         constraintViolated((Instruction)o, "Stack top type and STOREing Instruction type mismatch: Stack top: '" + 
/* 2689 */             stack().peek() + "'; Instruction type: '" + o.getType(this.cpg) + "'.");
/*      */       }
/*      */     } else {
/* 2692 */       Type stacktop = stack().peek();
/* 2693 */       if (!(stacktop instanceof ReferenceType) && !(stacktop instanceof ReturnaddressType)) {
/* 2694 */         constraintViolated((Instruction)o, "Stack top type and STOREing Instruction type mismatch: Stack top: '" + stack().peek() + "'; Instruction expects a ReferenceType or a ReturnadressType.");
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitSWAP(SWAP o) {
/* 2708 */     if (stack().peek().getSize() != 1) {
/* 2709 */       constraintViolated((Instruction)o, "The value at the stack top is not of size '1', but of size '" + stack().peek().getSize() + "'.");
/*      */     }
/* 2711 */     if (stack().peek(1).getSize() != 1) {
/* 2712 */       constraintViolated((Instruction)o, "The value at the stack next-to-top is not of size '1', but of size '" + stack().peek(1).getSize() + "'.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitTABLESWITCH(TABLESWITCH o) {
/* 2721 */     indexOfInt((Instruction)o, stack().peek());
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\structurals\InstConstraintVisitor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */