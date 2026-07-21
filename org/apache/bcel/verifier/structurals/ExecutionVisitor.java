/*      */ package org.apache.bcel.verifier.structurals;
/*      */ import org.apache.bcel.classfile.Constant;
/*      */ import org.apache.bcel.generic.ALOAD;
/*      */ import org.apache.bcel.generic.ANEWARRAY;
/*      */ import org.apache.bcel.generic.ARRAYLENGTH;
/*      */ import org.apache.bcel.generic.ASTORE;
/*      */ import org.apache.bcel.generic.ArrayType;
/*      */ import org.apache.bcel.generic.BASTORE;
/*      */ import org.apache.bcel.generic.BasicType;
/*      */ import org.apache.bcel.generic.CASTORE;
/*      */ import org.apache.bcel.generic.CHECKCAST;
/*      */ import org.apache.bcel.generic.ConstantPoolGen;
/*      */ import org.apache.bcel.generic.DADD;
/*      */ import org.apache.bcel.generic.DDIV;
/*      */ import org.apache.bcel.generic.DMUL;
/*      */ import org.apache.bcel.generic.DNEG;
/*      */ import org.apache.bcel.generic.DREM;
/*      */ import org.apache.bcel.generic.DSTORE;
/*      */ import org.apache.bcel.generic.DUP;
/*      */ import org.apache.bcel.generic.EmptyVisitor;
/*      */ import org.apache.bcel.generic.FADD;
/*      */ import org.apache.bcel.generic.FALOAD;
/*      */ import org.apache.bcel.generic.FMUL;
/*      */ import org.apache.bcel.generic.FRETURN;
/*      */ import org.apache.bcel.generic.FSTORE;
/*      */ import org.apache.bcel.generic.GETFIELD;
/*      */ import org.apache.bcel.generic.GETSTATIC;
/*      */ import org.apache.bcel.generic.GOTO_W;
/*      */ import org.apache.bcel.generic.IADD;
/*      */ import org.apache.bcel.generic.IALOAD;
/*      */ import org.apache.bcel.generic.ICONST;
/*      */ import org.apache.bcel.generic.IDIV;
/*      */ import org.apache.bcel.generic.IFEQ;
/*      */ import org.apache.bcel.generic.IFGE;
/*      */ import org.apache.bcel.generic.IFNE;
/*      */ import org.apache.bcel.generic.IFNONNULL;
/*      */ import org.apache.bcel.generic.IF_ACMPEQ;
/*      */ import org.apache.bcel.generic.IF_ACMPNE;
/*      */ import org.apache.bcel.generic.IF_ICMPLE;
/*      */ import org.apache.bcel.generic.IF_ICMPLT;
/*      */ import org.apache.bcel.generic.IMUL;
/*      */ import org.apache.bcel.generic.INEG;
/*      */ import org.apache.bcel.generic.INSTANCEOF;
/*      */ import org.apache.bcel.generic.INVOKEDYNAMIC;
/*      */ import org.apache.bcel.generic.INVOKEINTERFACE;
/*      */ import org.apache.bcel.generic.INVOKESPECIAL;
/*      */ import org.apache.bcel.generic.INVOKESTATIC;
/*      */ import org.apache.bcel.generic.INVOKEVIRTUAL;
/*      */ import org.apache.bcel.generic.IOR;
/*      */ import org.apache.bcel.generic.IREM;
/*      */ import org.apache.bcel.generic.ISHL;
/*      */ import org.apache.bcel.generic.ISHR;
/*      */ import org.apache.bcel.generic.ISTORE;
/*      */ import org.apache.bcel.generic.IUSHR;
/*      */ import org.apache.bcel.generic.InvokeInstruction;
/*      */ import org.apache.bcel.generic.JSR;
/*      */ import org.apache.bcel.generic.JSR_W;
/*      */ import org.apache.bcel.generic.LADD;
/*      */ import org.apache.bcel.generic.LAND;
/*      */ import org.apache.bcel.generic.LCONST;
/*      */ import org.apache.bcel.generic.LDC;
/*      */ import org.apache.bcel.generic.LDC2_W;
/*      */ import org.apache.bcel.generic.LDC_W;
/*      */ import org.apache.bcel.generic.LDIV;
/*      */ import org.apache.bcel.generic.LLOAD;
/*      */ import org.apache.bcel.generic.LMUL;
/*      */ import org.apache.bcel.generic.LNEG;
/*      */ import org.apache.bcel.generic.LOOKUPSWITCH;
/*      */ import org.apache.bcel.generic.LREM;
/*      */ import org.apache.bcel.generic.LRETURN;
/*      */ import org.apache.bcel.generic.LSTORE;
/*      */ import org.apache.bcel.generic.MULTIANEWARRAY;
/*      */ import org.apache.bcel.generic.NEW;
/*      */ import org.apache.bcel.generic.NEWARRAY;
/*      */ import org.apache.bcel.generic.NOP;
/*      */ import org.apache.bcel.generic.ReturnaddressType;
/*      */ import org.apache.bcel.generic.SASTORE;
/*      */ import org.apache.bcel.generic.SIPUSH;
/*      */ import org.apache.bcel.generic.SWAP;
/*      */ import org.apache.bcel.generic.Type;
/*      */ 
/*      */ public class ExecutionVisitor extends EmptyVisitor {
/*      */   private LocalVariables locals() {
/*   84 */     return this.frame.getLocals();
/*      */   }
/*      */   
/*      */   private Frame frame;
/*      */   private ConstantPoolGen cpg;
/*      */   
/*      */   public void setConstantPoolGen(ConstantPoolGen cpg) {
/*   91 */     this.cpg = cpg;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFrame(Frame f) {
/*  101 */     this.frame = f;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private OperandStack stack() {
/*  110 */     return this.frame.getStack();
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
/*      */   public void visitAALOAD(AALOAD o) {
/*  126 */     stack().pop();
/*      */     
/*  128 */     Type t = stack().pop();
/*  129 */     if (t == Type.NULL) {
/*  130 */       stack().push((Type)Type.NULL);
/*      */     } else {
/*      */       
/*  133 */       ArrayType at = (ArrayType)t;
/*  134 */       stack().push(at.getElementType());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitAASTORE(AASTORE o) {
/*  141 */     stack().pop(3);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitACONST_NULL(ACONST_NULL o) {
/*  147 */     stack().push((Type)Type.NULL);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitALOAD(ALOAD o) {
/*  153 */     stack().push(locals().get(o.getIndex()));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitANEWARRAY(ANEWARRAY o) {
/*  159 */     stack().pop();
/*  160 */     stack().push((Type)new ArrayType(o.getType(this.cpg), 1));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitARETURN(ARETURN o) {
/*  166 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitARRAYLENGTH(ARRAYLENGTH o) {
/*  172 */     stack().pop();
/*  173 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitASTORE(ASTORE o) {
/*  179 */     locals().set(o.getIndex(), stack().pop());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitATHROW(ATHROW o) {
/*  186 */     Type t = stack().pop();
/*  187 */     stack().clear();
/*  188 */     if (t.equals(Type.NULL)) {
/*  189 */       stack().push(Type.getType("Ljava/lang/NullPointerException;"));
/*      */     } else {
/*  191 */       stack().push(t);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitBALOAD(BALOAD o) {
/*  198 */     stack().pop(2);
/*  199 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitBASTORE(BASTORE o) {
/*  205 */     stack().pop(3);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitBIPUSH(BIPUSH o) {
/*  211 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitCALOAD(CALOAD o) {
/*  217 */     stack().pop(2);
/*  218 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitCASTORE(CASTORE o) {
/*  224 */     stack().pop(3);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitCHECKCAST(CHECKCAST o) {
/*  235 */     stack().pop();
/*  236 */     stack().push(o.getType(this.cpg));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitD2F(D2F o) {
/*  242 */     stack().pop();
/*  243 */     stack().push((Type)Type.FLOAT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitD2I(D2I o) {
/*  249 */     stack().pop();
/*  250 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitD2L(D2L o) {
/*  256 */     stack().pop();
/*  257 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDADD(DADD o) {
/*  263 */     stack().pop(2);
/*  264 */     stack().push((Type)Type.DOUBLE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDALOAD(DALOAD o) {
/*  270 */     stack().pop(2);
/*  271 */     stack().push((Type)Type.DOUBLE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDASTORE(DASTORE o) {
/*  277 */     stack().pop(3);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDCMPG(DCMPG o) {
/*  283 */     stack().pop(2);
/*  284 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDCMPL(DCMPL o) {
/*  290 */     stack().pop(2);
/*  291 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDCONST(DCONST o) {
/*  297 */     stack().push((Type)Type.DOUBLE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDDIV(DDIV o) {
/*  303 */     stack().pop(2);
/*  304 */     stack().push((Type)Type.DOUBLE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDLOAD(DLOAD o) {
/*  310 */     stack().push((Type)Type.DOUBLE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDMUL(DMUL o) {
/*  316 */     stack().pop(2);
/*  317 */     stack().push((Type)Type.DOUBLE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDNEG(DNEG o) {
/*  323 */     stack().pop();
/*  324 */     stack().push((Type)Type.DOUBLE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDREM(DREM o) {
/*  330 */     stack().pop(2);
/*  331 */     stack().push((Type)Type.DOUBLE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDRETURN(DRETURN o) {
/*  337 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDSTORE(DSTORE o) {
/*  343 */     locals().set(o.getIndex(), stack().pop());
/*  344 */     locals().set(o.getIndex() + 1, Type.UNKNOWN);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDSUB(DSUB o) {
/*  350 */     stack().pop(2);
/*  351 */     stack().push((Type)Type.DOUBLE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDUP(DUP o) {
/*  357 */     Type t = stack().pop();
/*  358 */     stack().push(t);
/*  359 */     stack().push(t);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDUP_X1(DUP_X1 o) {
/*  365 */     Type w1 = stack().pop();
/*  366 */     Type w2 = stack().pop();
/*  367 */     stack().push(w1);
/*  368 */     stack().push(w2);
/*  369 */     stack().push(w1);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDUP_X2(DUP_X2 o) {
/*  375 */     Type w1 = stack().pop();
/*  376 */     Type w2 = stack().pop();
/*  377 */     if (w2.getSize() == 2) {
/*  378 */       stack().push(w1);
/*      */     } else {
/*  380 */       Type w3 = stack().pop();
/*  381 */       stack().push(w1);
/*  382 */       stack().push(w3);
/*      */     } 
/*  384 */     stack().push(w2);
/*  385 */     stack().push(w1);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDUP2(DUP2 o) {
/*  391 */     Type t = stack().pop();
/*  392 */     if (t.getSize() == 2) {
/*  393 */       stack().push(t);
/*      */     } else {
/*  395 */       Type u = stack().pop();
/*  396 */       stack().push(u);
/*  397 */       stack().push(t);
/*  398 */       stack().push(u);
/*      */     } 
/*  400 */     stack().push(t);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDUP2_X1(DUP2_X1 o) {
/*  406 */     Type t = stack().pop();
/*  407 */     if (t.getSize() == 2) {
/*  408 */       Type u = stack().pop();
/*  409 */       stack().push(t);
/*  410 */       stack().push(u);
/*      */     } else {
/*  412 */       Type u = stack().pop();
/*  413 */       Type v = stack().pop();
/*  414 */       stack().push(u);
/*  415 */       stack().push(t);
/*  416 */       stack().push(v);
/*  417 */       stack().push(u);
/*      */     } 
/*  419 */     stack().push(t);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitDUP2_X2(DUP2_X2 o) {
/*  425 */     Type t = stack().pop();
/*  426 */     if (t.getSize() == 2) {
/*  427 */       Type u = stack().pop();
/*  428 */       if (u.getSize() == 2) {
/*  429 */         stack().push(t);
/*      */       } else {
/*  431 */         Type v = stack().pop();
/*  432 */         stack().push(t);
/*  433 */         stack().push(v);
/*      */       } 
/*  435 */       stack().push(u);
/*  436 */       stack().push(t);
/*      */     } else {
/*  438 */       Type u = stack().pop();
/*  439 */       Type v = stack().pop();
/*  440 */       if (v.getSize() == 2) {
/*  441 */         stack().push(u);
/*  442 */         stack().push(t);
/*      */       } else {
/*  444 */         Type w = stack().pop();
/*  445 */         stack().push(u);
/*  446 */         stack().push(t);
/*  447 */         stack().push(w);
/*      */       } 
/*  449 */       stack().push(v);
/*  450 */       stack().push(u);
/*  451 */       stack().push(t);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitF2D(F2D o) {
/*  458 */     stack().pop();
/*  459 */     stack().push((Type)Type.DOUBLE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitF2I(F2I o) {
/*  465 */     stack().pop();
/*  466 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitF2L(F2L o) {
/*  472 */     stack().pop();
/*  473 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFADD(FADD o) {
/*  479 */     stack().pop(2);
/*  480 */     stack().push((Type)Type.FLOAT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFALOAD(FALOAD o) {
/*  486 */     stack().pop(2);
/*  487 */     stack().push((Type)Type.FLOAT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFASTORE(FASTORE o) {
/*  493 */     stack().pop(3);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFCMPG(FCMPG o) {
/*  499 */     stack().pop(2);
/*  500 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFCMPL(FCMPL o) {
/*  506 */     stack().pop(2);
/*  507 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFCONST(FCONST o) {
/*  513 */     stack().push((Type)Type.FLOAT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFDIV(FDIV o) {
/*  519 */     stack().pop(2);
/*  520 */     stack().push((Type)Type.FLOAT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFLOAD(FLOAD o) {
/*  526 */     stack().push((Type)Type.FLOAT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFMUL(FMUL o) {
/*  532 */     stack().pop(2);
/*  533 */     stack().push((Type)Type.FLOAT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFNEG(FNEG o) {
/*  539 */     stack().pop();
/*  540 */     stack().push((Type)Type.FLOAT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFREM(FREM o) {
/*  546 */     stack().pop(2);
/*  547 */     stack().push((Type)Type.FLOAT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFRETURN(FRETURN o) {
/*  553 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFSTORE(FSTORE o) {
/*  559 */     locals().set(o.getIndex(), stack().pop());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitFSUB(FSUB o) {
/*  565 */     stack().pop(2);
/*  566 */     stack().push((Type)Type.FLOAT);
/*      */   }
/*      */ 
/*      */   
/*      */   public void visitGETFIELD(GETFIELD o) {
/*      */     BasicType basicType;
/*  572 */     stack().pop();
/*  573 */     Type t = o.getFieldType(this.cpg);
/*  574 */     if (t.equals(Type.BOOLEAN) || t.equals(Type.CHAR) || t.equals(Type.BYTE) || t.equals(Type.SHORT)) {
/*  575 */       basicType = Type.INT;
/*      */     }
/*  577 */     stack().push((Type)basicType);
/*      */   }
/*      */ 
/*      */   
/*      */   public void visitGETSTATIC(GETSTATIC o) {
/*      */     BasicType basicType;
/*  583 */     Type t = o.getFieldType(this.cpg);
/*  584 */     if (t.equals(Type.BOOLEAN) || t.equals(Type.CHAR) || t.equals(Type.BYTE) || t.equals(Type.SHORT)) {
/*  585 */       basicType = Type.INT;
/*      */     }
/*  587 */     stack().push((Type)basicType);
/*      */   }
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
/*      */   public void visitGOTO_W(GOTO_W o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitI2B(I2B o) {
/*  605 */     stack().pop();
/*  606 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitI2C(I2C o) {
/*  612 */     stack().pop();
/*  613 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitI2D(I2D o) {
/*  619 */     stack().pop();
/*  620 */     stack().push((Type)Type.DOUBLE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitI2F(I2F o) {
/*  626 */     stack().pop();
/*  627 */     stack().push((Type)Type.FLOAT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitI2L(I2L o) {
/*  633 */     stack().pop();
/*  634 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitI2S(I2S o) {
/*  640 */     stack().pop();
/*  641 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIADD(IADD o) {
/*  647 */     stack().pop(2);
/*  648 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIALOAD(IALOAD o) {
/*  654 */     stack().pop(2);
/*  655 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIAND(IAND o) {
/*  661 */     stack().pop(2);
/*  662 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIASTORE(IASTORE o) {
/*  668 */     stack().pop(3);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitICONST(ICONST o) {
/*  674 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIDIV(IDIV o) {
/*  680 */     stack().pop(2);
/*  681 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ACMPEQ(IF_ACMPEQ o) {
/*  687 */     stack().pop(2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ACMPNE(IF_ACMPNE o) {
/*  693 */     stack().pop(2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ICMPEQ(IF_ICMPEQ o) {
/*  699 */     stack().pop(2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ICMPGE(IF_ICMPGE o) {
/*  705 */     stack().pop(2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ICMPGT(IF_ICMPGT o) {
/*  711 */     stack().pop(2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ICMPLE(IF_ICMPLE o) {
/*  717 */     stack().pop(2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ICMPLT(IF_ICMPLT o) {
/*  723 */     stack().pop(2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIF_ICMPNE(IF_ICMPNE o) {
/*  729 */     stack().pop(2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFEQ(IFEQ o) {
/*  735 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFGE(IFGE o) {
/*  741 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFGT(IFGT o) {
/*  747 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFLE(IFLE o) {
/*  753 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFLT(IFLT o) {
/*  759 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFNE(IFNE o) {
/*  765 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFNONNULL(IFNONNULL o) {
/*  771 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIFNULL(IFNULL o) {
/*  777 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIINC(IINC o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitILOAD(ILOAD o) {
/*  789 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIMUL(IMUL o) {
/*  795 */     stack().pop(2);
/*  796 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitINEG(INEG o) {
/*  802 */     stack().pop();
/*  803 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitINSTANCEOF(INSTANCEOF o) {
/*  809 */     stack().pop();
/*  810 */     stack().push((Type)Type.INT);
/*      */   }
/*      */   
/*      */   private void visitInvokedInternals(InvokeInstruction o) {
/*  814 */     stack().pop((o.getArgumentTypes(this.cpg)).length);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  819 */     if (o.getReturnType(this.cpg) != Type.VOID) {
/*  820 */       BasicType basicType; Type t = o.getReturnType(this.cpg);
/*  821 */       if (t.equals(Type.BOOLEAN) || t.equals(Type.CHAR) || t.equals(Type.BYTE) || t.equals(Type.SHORT)) {
/*  822 */         basicType = Type.INT;
/*      */       }
/*  824 */       stack().push((Type)basicType);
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
/*  835 */     visitInvokedInternals((InvokeInstruction)o);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitINVOKEINTERFACE(INVOKEINTERFACE o) {
/*  841 */     stack().pop();
/*  842 */     stack().pop((o.getArgumentTypes(this.cpg)).length);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  847 */     if (o.getReturnType(this.cpg) != Type.VOID) {
/*  848 */       BasicType basicType; Type t = o.getReturnType(this.cpg);
/*  849 */       if (t.equals(Type.BOOLEAN) || t.equals(Type.CHAR) || t.equals(Type.BYTE) || t.equals(Type.SHORT)) {
/*  850 */         basicType = Type.INT;
/*      */       }
/*  852 */       stack().push((Type)basicType);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitINVOKESPECIAL(INVOKESPECIAL o) {
/*  859 */     if (o.getMethodName(this.cpg).equals("<init>")) {
/*  860 */       UninitializedObjectType t = (UninitializedObjectType)stack().peek((o.getArgumentTypes(this.cpg)).length);
/*  861 */       if (t == Frame.getThis()) {
/*  862 */         Frame.setThis(null);
/*      */       }
/*  864 */       stack().initializeObject(t);
/*  865 */       locals().initializeObject(t);
/*      */     } 
/*  867 */     stack().pop();
/*  868 */     stack().pop((o.getArgumentTypes(this.cpg)).length);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  873 */     if (o.getReturnType(this.cpg) != Type.VOID) {
/*  874 */       BasicType basicType; Type t = o.getReturnType(this.cpg);
/*  875 */       if (t.equals(Type.BOOLEAN) || t.equals(Type.CHAR) || t.equals(Type.BYTE) || t.equals(Type.SHORT)) {
/*  876 */         basicType = Type.INT;
/*      */       }
/*  878 */       stack().push((Type)basicType);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitINVOKESTATIC(INVOKESTATIC o) {
/*  885 */     visitInvokedInternals((InvokeInstruction)o);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitINVOKEVIRTUAL(INVOKEVIRTUAL o) {
/*  891 */     stack().pop();
/*  892 */     stack().pop((o.getArgumentTypes(this.cpg)).length);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  897 */     if (o.getReturnType(this.cpg) != Type.VOID) {
/*  898 */       BasicType basicType; Type t = o.getReturnType(this.cpg);
/*  899 */       if (t.equals(Type.BOOLEAN) || t.equals(Type.CHAR) || t.equals(Type.BYTE) || t.equals(Type.SHORT)) {
/*  900 */         basicType = Type.INT;
/*      */       }
/*  902 */       stack().push((Type)basicType);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIOR(IOR o) {
/*  909 */     stack().pop(2);
/*  910 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIREM(IREM o) {
/*  916 */     stack().pop(2);
/*  917 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIRETURN(IRETURN o) {
/*  923 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitISHL(ISHL o) {
/*  929 */     stack().pop(2);
/*  930 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitISHR(ISHR o) {
/*  936 */     stack().pop(2);
/*  937 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitISTORE(ISTORE o) {
/*  943 */     locals().set(o.getIndex(), stack().pop());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitISUB(ISUB o) {
/*  949 */     stack().pop(2);
/*  950 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIUSHR(IUSHR o) {
/*  956 */     stack().pop(2);
/*  957 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitIXOR(IXOR o) {
/*  963 */     stack().pop(2);
/*  964 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitJSR(JSR o) {
/*  970 */     stack().push((Type)new ReturnaddressType(o.physicalSuccessor()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitJSR_W(JSR_W o) {
/*  977 */     stack().push((Type)new ReturnaddressType(o.physicalSuccessor()));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitL2D(L2D o) {
/*  983 */     stack().pop();
/*  984 */     stack().push((Type)Type.DOUBLE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitL2F(L2F o) {
/*  990 */     stack().pop();
/*  991 */     stack().push((Type)Type.FLOAT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitL2I(L2I o) {
/*  997 */     stack().pop();
/*  998 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLADD(LADD o) {
/* 1004 */     stack().pop(2);
/* 1005 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLALOAD(LALOAD o) {
/* 1011 */     stack().pop(2);
/* 1012 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLAND(LAND o) {
/* 1018 */     stack().pop(2);
/* 1019 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLASTORE(LASTORE o) {
/* 1025 */     stack().pop(3);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLCMP(LCMP o) {
/* 1031 */     stack().pop(2);
/* 1032 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLCONST(LCONST o) {
/* 1038 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLDC(LDC o) {
/* 1044 */     Constant c = this.cpg.getConstant(o.getIndex());
/* 1045 */     if (c instanceof org.apache.bcel.classfile.ConstantInteger) {
/* 1046 */       stack().push((Type)Type.INT);
/*      */     }
/* 1048 */     if (c instanceof org.apache.bcel.classfile.ConstantFloat) {
/* 1049 */       stack().push((Type)Type.FLOAT);
/*      */     }
/* 1051 */     if (c instanceof org.apache.bcel.classfile.ConstantString) {
/* 1052 */       stack().push((Type)Type.STRING);
/*      */     }
/* 1054 */     if (c instanceof org.apache.bcel.classfile.ConstantClass) {
/* 1055 */       stack().push((Type)Type.CLASS);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void visitLDC_W(LDC_W o) {
/* 1061 */     Constant c = this.cpg.getConstant(o.getIndex());
/* 1062 */     if (c instanceof org.apache.bcel.classfile.ConstantInteger) {
/* 1063 */       stack().push((Type)Type.INT);
/*      */     }
/* 1065 */     if (c instanceof org.apache.bcel.classfile.ConstantFloat) {
/* 1066 */       stack().push((Type)Type.FLOAT);
/*      */     }
/* 1068 */     if (c instanceof org.apache.bcel.classfile.ConstantString) {
/* 1069 */       stack().push((Type)Type.STRING);
/*      */     }
/* 1071 */     if (c instanceof org.apache.bcel.classfile.ConstantClass) {
/* 1072 */       stack().push((Type)Type.CLASS);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLDC2_W(LDC2_W o) {
/* 1079 */     Constant c = this.cpg.getConstant(o.getIndex());
/* 1080 */     if (c instanceof org.apache.bcel.classfile.ConstantLong) {
/* 1081 */       stack().push((Type)Type.LONG);
/*      */     }
/* 1083 */     if (c instanceof org.apache.bcel.classfile.ConstantDouble) {
/* 1084 */       stack().push((Type)Type.DOUBLE);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLDIV(LDIV o) {
/* 1091 */     stack().pop(2);
/* 1092 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLLOAD(LLOAD o) {
/* 1098 */     stack().push(locals().get(o.getIndex()));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLMUL(LMUL o) {
/* 1104 */     stack().pop(2);
/* 1105 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLNEG(LNEG o) {
/* 1111 */     stack().pop();
/* 1112 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLOOKUPSWITCH(LOOKUPSWITCH o) {
/* 1118 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLOR(LOR o) {
/* 1124 */     stack().pop(2);
/* 1125 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLREM(LREM o) {
/* 1131 */     stack().pop(2);
/* 1132 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLRETURN(LRETURN o) {
/* 1138 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLSHL(LSHL o) {
/* 1144 */     stack().pop(2);
/* 1145 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLSHR(LSHR o) {
/* 1151 */     stack().pop(2);
/* 1152 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLSTORE(LSTORE o) {
/* 1158 */     locals().set(o.getIndex(), stack().pop());
/* 1159 */     locals().set(o.getIndex() + 1, Type.UNKNOWN);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLSUB(LSUB o) {
/* 1165 */     stack().pop(2);
/* 1166 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLUSHR(LUSHR o) {
/* 1172 */     stack().pop(2);
/* 1173 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitLXOR(LXOR o) {
/* 1179 */     stack().pop(2);
/* 1180 */     stack().push((Type)Type.LONG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitMONITORENTER(MONITORENTER o) {
/* 1186 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitMONITOREXIT(MONITOREXIT o) {
/* 1192 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitMULTIANEWARRAY(MULTIANEWARRAY o) {
/* 1198 */     stack().pop(o.getDimensions());
/* 1199 */     stack().push(o.getType(this.cpg));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitNEW(NEW o) {
/* 1205 */     stack().push((Type)new UninitializedObjectType((ObjectType)o.getType(this.cpg)));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitNEWARRAY(NEWARRAY o) {
/* 1211 */     stack().pop();
/* 1212 */     stack().push(o.getType());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitNOP(NOP o) {}
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitPOP(POP o) {
/* 1223 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitPOP2(POP2 o) {
/* 1229 */     Type t = stack().pop();
/* 1230 */     if (t.getSize() == 1) {
/* 1231 */       stack().pop();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitPUTFIELD(PUTFIELD o) {
/* 1238 */     stack().pop(2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitPUTSTATIC(PUTSTATIC o) {
/* 1244 */     stack().pop();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitRET(RET o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitRETURN(RETURN o) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitSALOAD(SALOAD o) {
/* 1263 */     stack().pop(2);
/* 1264 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitSASTORE(SASTORE o) {
/* 1270 */     stack().pop(3);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitSIPUSH(SIPUSH o) {
/* 1276 */     stack().push((Type)Type.INT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitSWAP(SWAP o) {
/* 1282 */     Type t = stack().pop();
/* 1283 */     Type u = stack().pop();
/* 1284 */     stack().push(t);
/* 1285 */     stack().push(u);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void visitTABLESWITCH(TABLESWITCH o) {
/* 1291 */     stack().pop();
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\structurals\ExecutionVisitor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */