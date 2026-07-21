/*      */ package org.apache.bcel.verifier.statics;
/*      */ 
/*      */ import java.util.Arrays;
/*      */ import org.apache.bcel.Repository;
/*      */ import org.apache.bcel.classfile.Attribute;
/*      */ import org.apache.bcel.classfile.Code;
/*      */ import org.apache.bcel.classfile.CodeException;
/*      */ import org.apache.bcel.classfile.Constant;
/*      */ import org.apache.bcel.classfile.ConstantClass;
/*      */ import org.apache.bcel.classfile.ConstantInterfaceMethodref;
/*      */ import org.apache.bcel.classfile.ConstantMethodref;
/*      */ import org.apache.bcel.classfile.ConstantNameAndType;
/*      */ import org.apache.bcel.classfile.ConstantUtf8;
/*      */ import org.apache.bcel.classfile.Field;
/*      */ import org.apache.bcel.classfile.JavaClass;
/*      */ import org.apache.bcel.classfile.LineNumber;
/*      */ import org.apache.bcel.classfile.LineNumberTable;
/*      */ import org.apache.bcel.classfile.LocalVariable;
/*      */ import org.apache.bcel.classfile.LocalVariableTable;
/*      */ import org.apache.bcel.classfile.Method;
/*      */ import org.apache.bcel.generic.ALOAD;
/*      */ import org.apache.bcel.generic.ANEWARRAY;
/*      */ import org.apache.bcel.generic.ASTORE;
/*      */ import org.apache.bcel.generic.ArrayType;
/*      */ import org.apache.bcel.generic.CHECKCAST;
/*      */ import org.apache.bcel.generic.ConstantPoolGen;
/*      */ import org.apache.bcel.generic.DLOAD;
/*      */ import org.apache.bcel.generic.DSTORE;
/*      */ import org.apache.bcel.generic.EmptyVisitor;
/*      */ import org.apache.bcel.generic.FLOAD;
/*      */ import org.apache.bcel.generic.FSTORE;
/*      */ import org.apache.bcel.generic.FieldInstruction;
/*      */ import org.apache.bcel.generic.GETSTATIC;
/*      */ import org.apache.bcel.generic.IINC;
/*      */ import org.apache.bcel.generic.ILOAD;
/*      */ import org.apache.bcel.generic.INSTANCEOF;
/*      */ import org.apache.bcel.generic.INVOKEDYNAMIC;
/*      */ import org.apache.bcel.generic.INVOKEINTERFACE;
/*      */ import org.apache.bcel.generic.INVOKESPECIAL;
/*      */ import org.apache.bcel.generic.INVOKESTATIC;
/*      */ import org.apache.bcel.generic.INVOKEVIRTUAL;
/*      */ import org.apache.bcel.generic.ISTORE;
/*      */ import org.apache.bcel.generic.Instruction;
/*      */ import org.apache.bcel.generic.InstructionHandle;
/*      */ import org.apache.bcel.generic.InstructionList;
/*      */ import org.apache.bcel.generic.InvokeInstruction;
/*      */ import org.apache.bcel.generic.JsrInstruction;
/*      */ import org.apache.bcel.generic.LDC;
/*      */ import org.apache.bcel.generic.LDC2_W;
/*      */ import org.apache.bcel.generic.LLOAD;
/*      */ import org.apache.bcel.generic.LOOKUPSWITCH;
/*      */ import org.apache.bcel.generic.LSTORE;
/*      */ import org.apache.bcel.generic.LoadClass;
/*      */ import org.apache.bcel.generic.MULTIANEWARRAY;
/*      */ import org.apache.bcel.generic.NEW;
/*      */ import org.apache.bcel.generic.NEWARRAY;
/*      */ import org.apache.bcel.generic.ObjectType;
/*      */ import org.apache.bcel.generic.PUTSTATIC;
/*      */ import org.apache.bcel.generic.RET;
/*      */ import org.apache.bcel.generic.ReferenceType;
/*      */ import org.apache.bcel.generic.TABLESWITCH;
/*      */ import org.apache.bcel.generic.Type;
/*      */ import org.apache.bcel.generic.Visitor;
/*      */ import org.apache.bcel.verifier.PassVerifier;
/*      */ import org.apache.bcel.verifier.VerificationResult;
/*      */ import org.apache.bcel.verifier.Verifier;
/*      */ import org.apache.bcel.verifier.VerifierFactory;
/*      */ import org.apache.bcel.verifier.exc.AssertionViolatedException;
/*      */ import org.apache.bcel.verifier.exc.ClassConstraintException;
/*      */ import org.apache.bcel.verifier.exc.InvalidMethodException;
/*      */ import org.apache.bcel.verifier.exc.StaticCodeConstraintException;
/*      */ import org.apache.bcel.verifier.exc.StaticCodeInstructionConstraintException;
/*      */ import org.apache.bcel.verifier.exc.StaticCodeInstructionOperandConstraintException;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class Pass3aVerifier
/*      */   extends PassVerifier
/*      */ {
/*      */   private final Verifier myOwner;
/*      */   private final int methodNo;
/*      */   private InstructionList instructionList;
/*      */   private Code code;
/*      */   
/*      */   private class InstOperandConstraintVisitor
/*      */     extends EmptyVisitor
/*      */   {
/*      */     private final ConstantPoolGen constantPoolGen;
/*      */     
/*      */     InstOperandConstraintVisitor(ConstantPoolGen constantPoolGen) {
/*  120 */       this.constantPoolGen = constantPoolGen;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private void constraintViolated(Instruction i, String message) {
/*  127 */       throw new StaticCodeInstructionOperandConstraintException("Instruction " + Pass3aVerifier.this.tostring(i) + " constraint violated: " + message);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private Method getMethod(JavaClass jc, InvokeInstruction invoke) {
/*  138 */       Method[] ms = jc.getMethods();
/*  139 */       for (Method element : ms) {
/*  140 */         if (element.getName().equals(invoke.getMethodName(this.constantPoolGen)) && 
/*  141 */           Type.getReturnType(element.getSignature()).equals(invoke.getReturnType(this.constantPoolGen)) && 
/*  142 */           Arrays.equals((Object[])Type.getArgumentTypes(element.getSignature()), (Object[])invoke.getArgumentTypes(this.constantPoolGen))) {
/*  143 */           return element;
/*      */         }
/*      */       } 
/*      */       
/*  147 */       return null;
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
/*      */ 
/*      */     
/*      */     private Method getMethodRecursive(JavaClass jc, InvokeInstruction invoke) throws ClassNotFoundException {
/*  161 */       Method m = getMethod(jc, invoke);
/*  162 */       if (m != null)
/*      */       {
/*  164 */         return m;
/*      */       }
/*      */       
/*  167 */       for (JavaClass superclass : jc.getSuperClasses()) {
/*  168 */         m = getMethod(superclass, invoke);
/*  169 */         if (m != null)
/*      */         {
/*  171 */           return m;
/*      */         }
/*      */       } 
/*      */       
/*  175 */       for (JavaClass superclass : jc.getInterfaces()) {
/*  176 */         m = getMethod(superclass, invoke);
/*  177 */         if (m != null)
/*      */         {
/*  179 */           return m;
/*      */         }
/*      */       } 
/*      */       
/*  183 */       return null;
/*      */     }
/*      */     
/*      */     private ObjectType getObjectType(FieldInstruction o) {
/*  187 */       ReferenceType rt = o.getReferenceType(this.constantPoolGen);
/*  188 */       if (rt instanceof ObjectType) {
/*  189 */         return (ObjectType)rt;
/*      */       }
/*  191 */       constraintViolated((Instruction)o, "expecting ObjectType but got " + rt);
/*  192 */       return null;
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
/*      */ 
/*      */     
/*      */     private void indexValid(Instruction i, int idx) {
/*  206 */       if (idx < 0 || idx >= this.constantPoolGen.getSize()) {
/*  207 */         constraintViolated(i, "Illegal constant pool index '" + idx + "'.");
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private int maxLocals() {
/*      */       try {
/*  216 */         return Repository.lookupClass(Pass3aVerifier.this.myOwner.getClassName()).getMethods()[Pass3aVerifier.this.methodNo].getCode().getMaxLocals();
/*  217 */       } catch (ClassNotFoundException e) {
/*      */         
/*  219 */         throw new AssertionViolatedException("Missing class: " + e, e);
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitALOAD(ALOAD o) {
/*  226 */       int idx = o.getIndex();
/*  227 */       if (idx < 0) {
/*  228 */         constraintViolated((Instruction)o, "Index '" + idx + "' must be non-negative.");
/*      */       } else {
/*  230 */         int maxminus1 = maxLocals() - 1;
/*  231 */         if (idx > maxminus1) {
/*  232 */           constraintViolated((Instruction)o, "Index '" + idx + "' must not be greater than max_locals-1 '" + maxminus1 + "'.");
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitANEWARRAY(ANEWARRAY o) {
/*  240 */       indexValid((Instruction)o, o.getIndex());
/*  241 */       Constant c = this.constantPoolGen.getConstant(o.getIndex());
/*  242 */       if (!(c instanceof ConstantClass)) {
/*  243 */         constraintViolated((Instruction)o, "Expecting a CONSTANT_Class operand, but found a '" + Pass3aVerifier.this.tostring(c) + "'.");
/*      */       }
/*  245 */       Type t = o.getType(this.constantPoolGen);
/*  246 */       if (t instanceof ArrayType) {
/*  247 */         int dimensions = ((ArrayType)t).getDimensions();
/*  248 */         if (dimensions > 255) {
/*  249 */           constraintViolated((Instruction)o, "Not allowed to create an array with more than 255 dimensions; actual: " + dimensions);
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitASTORE(ASTORE o) {
/*  258 */       int idx = o.getIndex();
/*  259 */       if (idx < 0) {
/*  260 */         constraintViolated((Instruction)o, "Index '" + idx + "' must be non-negative.");
/*      */       } else {
/*  262 */         int maxminus1 = maxLocals() - 1;
/*  263 */         if (idx > maxminus1) {
/*  264 */           constraintViolated((Instruction)o, "Index '" + idx + "' must not be greater than max_locals-1 '" + maxminus1 + "'.");
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitCHECKCAST(CHECKCAST o) {
/*  272 */       indexValid((Instruction)o, o.getIndex());
/*  273 */       Constant c = this.constantPoolGen.getConstant(o.getIndex());
/*  274 */       if (!(c instanceof ConstantClass)) {
/*  275 */         constraintViolated((Instruction)o, "Expecting a CONSTANT_Class operand, but found a '" + Pass3aVerifier.this.tostring(c) + "'.");
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitDLOAD(DLOAD o) {
/*  282 */       int idx = o.getIndex();
/*  283 */       if (idx < 0) {
/*  284 */         constraintViolated((Instruction)o, "Index '" + idx + "' must be non-negative. [Constraint by JustIce as an analogon to the single-slot xLOAD/xSTORE instructions; may not happen anyway.]");
/*      */       } else {
/*      */         
/*  287 */         int maxminus2 = maxLocals() - 2;
/*  288 */         if (idx > maxminus2) {
/*  289 */           constraintViolated((Instruction)o, "Index '" + idx + "' must not be greater than max_locals-2 '" + maxminus2 + "'.");
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitDSTORE(DSTORE o) {
/*  297 */       int idx = o.getIndex();
/*  298 */       if (idx < 0) {
/*  299 */         constraintViolated((Instruction)o, "Index '" + idx + "' must be non-negative. [Constraint by JustIce as an analogon to the single-slot xLOAD/xSTORE instructions; may not happen anyway.]");
/*      */       } else {
/*      */         
/*  302 */         int maxminus2 = maxLocals() - 2;
/*  303 */         if (idx > maxminus2) {
/*  304 */           constraintViolated((Instruction)o, "Index '" + idx + "' must not be greater than max_locals-2 '" + maxminus2 + "'.");
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitFieldInstruction(FieldInstruction o) {
/*      */       try {
/*  314 */         indexValid((Instruction)o, o.getIndex());
/*  315 */         Constant c = this.constantPoolGen.getConstant(o.getIndex());
/*  316 */         if (!(c instanceof org.apache.bcel.classfile.ConstantFieldref)) {
/*  317 */           constraintViolated((Instruction)o, "Indexing a constant that's not a CONSTANT_Fieldref but a '" + Pass3aVerifier.this.tostring(c) + "'.");
/*      */         }
/*      */         
/*  320 */         String fieldName = o.getFieldName(this.constantPoolGen);
/*      */         
/*  322 */         JavaClass jc = Repository.lookupClass(getObjectType(o).getClassName());
/*  323 */         Field[] fields = jc.getFields();
/*  324 */         Field f = null;
/*  325 */         for (Field field : fields) {
/*  326 */           if (field.getName().equals(fieldName)) {
/*  327 */             Type fType = Type.getType(field.getSignature());
/*  328 */             Type oType = o.getType(this.constantPoolGen);
/*      */ 
/*      */ 
/*      */             
/*  332 */             if (fType.equals(oType)) {
/*  333 */               f = field;
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         } 
/*  338 */         if (f == null) {
/*  339 */           JavaClass[] superclasses = jc.getSuperClasses();
/*  340 */           label43: for (JavaClass superclass : superclasses) {
/*  341 */             fields = superclass.getFields();
/*  342 */             for (Field field : fields) {
/*  343 */               if (field.getName().equals(fieldName)) {
/*  344 */                 Type fType = Type.getType(field.getSignature());
/*  345 */                 Type oType = o.getType(this.constantPoolGen);
/*  346 */                 if (fType.equals(oType)) {
/*  347 */                   f = field;
/*  348 */                   if ((f.getAccessFlags() & 0x5) == 0) {
/*  349 */                     f = null; break label43;
/*      */                   } 
/*      */                   break label43;
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */           } 
/*  356 */           if (f == null) {
/*  357 */             constraintViolated((Instruction)o, "Referenced field '" + fieldName + "' does not exist in class '" + jc.getClassName() + "'.");
/*      */           
/*      */           }
/*      */         }
/*      */         else {
/*      */           
/*  363 */           Type.getType(f.getSignature());
/*  364 */           o.getType(this.constantPoolGen);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*  377 */       catch (ClassNotFoundException e) {
/*      */         
/*  379 */         throw new AssertionViolatedException("Missing class: " + e, e);
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitFLOAD(FLOAD o) {
/*  386 */       int idx = o.getIndex();
/*  387 */       if (idx < 0) {
/*  388 */         constraintViolated((Instruction)o, "Index '" + idx + "' must be non-negative.");
/*      */       } else {
/*  390 */         int maxminus1 = maxLocals() - 1;
/*  391 */         if (idx > maxminus1) {
/*  392 */           constraintViolated((Instruction)o, "Index '" + idx + "' must not be greater than max_locals-1 '" + maxminus1 + "'.");
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitFSTORE(FSTORE o) {
/*  400 */       int idx = o.getIndex();
/*  401 */       if (idx < 0) {
/*  402 */         constraintViolated((Instruction)o, "Index '" + idx + "' must be non-negative.");
/*      */       } else {
/*  404 */         int maxminus1 = maxLocals() - 1;
/*  405 */         if (idx > maxminus1) {
/*  406 */           constraintViolated((Instruction)o, "Index '" + idx + "' must not be greater than max_locals-1 '" + maxminus1 + "'.");
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitGETSTATIC(GETSTATIC o) {
/*      */       try {
/*  415 */         String fieldName = o.getFieldName(this.constantPoolGen);
/*  416 */         JavaClass jc = Repository.lookupClass(getObjectType((FieldInstruction)o).getClassName());
/*  417 */         Field[] fields = jc.getFields();
/*  418 */         Field f = null;
/*  419 */         for (Field field : fields) {
/*  420 */           if (field.getName().equals(fieldName)) {
/*  421 */             f = field;
/*      */             break;
/*      */           } 
/*      */         } 
/*  425 */         if (f == null) {
/*  426 */           throw new AssertionViolatedException("Field '" + fieldName + "' not found in " + jc.getClassName());
/*      */         }
/*      */         
/*  429 */         if (!f.isStatic()) {
/*  430 */           constraintViolated((Instruction)o, "Referenced field '" + f + "' is not static which it should be.");
/*      */         }
/*  432 */       } catch (ClassNotFoundException e) {
/*      */         
/*  434 */         throw new AssertionViolatedException("Missing class: " + e, e);
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitIINC(IINC o) {
/*  441 */       int idx = o.getIndex();
/*  442 */       if (idx < 0) {
/*  443 */         constraintViolated((Instruction)o, "Index '" + idx + "' must be non-negative.");
/*      */       } else {
/*  445 */         int maxminus1 = maxLocals() - 1;
/*  446 */         if (idx > maxminus1) {
/*  447 */           constraintViolated((Instruction)o, "Index '" + idx + "' must not be greater than max_locals-1 '" + maxminus1 + "'.");
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitILOAD(ILOAD o) {
/*  455 */       int idx = o.getIndex();
/*  456 */       if (idx < 0) {
/*  457 */         constraintViolated((Instruction)o, "Index '" + idx + "' must be non-negative.");
/*      */       } else {
/*  459 */         int maxminus1 = maxLocals() - 1;
/*  460 */         if (idx > maxminus1) {
/*  461 */           constraintViolated((Instruction)o, "Index '" + idx + "' must not be greater than max_locals-1 '" + maxminus1 + "'.");
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitINSTANCEOF(INSTANCEOF o) {
/*  469 */       indexValid((Instruction)o, o.getIndex());
/*  470 */       Constant c = this.constantPoolGen.getConstant(o.getIndex());
/*  471 */       if (!(c instanceof ConstantClass)) {
/*  472 */         constraintViolated((Instruction)o, "Expecting a CONSTANT_Class operand, but found a '" + Pass3aVerifier.this.tostring(c) + "'.");
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitINVOKEDYNAMIC(INVOKEDYNAMIC o) {
/*  479 */       throw new UnsupportedOperationException("INVOKEDYNAMIC instruction is not supported at this time");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitInvokeInstruction(InvokeInstruction o) {
/*  485 */       indexValid((Instruction)o, o.getIndex());
/*  486 */       if (o instanceof INVOKEVIRTUAL || o instanceof INVOKESPECIAL || o instanceof INVOKESTATIC) {
/*  487 */         Constant c = this.constantPoolGen.getConstant(o.getIndex());
/*  488 */         if (!(c instanceof ConstantMethodref)) {
/*  489 */           constraintViolated((Instruction)o, "Indexing a constant that's not a CONSTANT_Methodref but a '" + Pass3aVerifier.this.tostring(c) + "'.");
/*      */         } else {
/*      */           
/*  492 */           ConstantNameAndType cnat = (ConstantNameAndType)this.constantPoolGen.getConstant(((ConstantMethodref)c).getNameAndTypeIndex());
/*  493 */           ConstantUtf8 cutf8 = (ConstantUtf8)this.constantPoolGen.getConstant(cnat.getNameIndex());
/*  494 */           if (cutf8.getBytes().equals("<init>") && !(o instanceof INVOKESPECIAL)) {
/*  495 */             constraintViolated((Instruction)o, "Only INVOKESPECIAL is allowed to invoke instance initialization methods.");
/*      */           }
/*  497 */           if (!cutf8.getBytes().equals("<init>") && cutf8.getBytes().startsWith("<")) {
/*  498 */             constraintViolated((Instruction)o, "No method with a name beginning with '<' other than the instance initialization methods may be called by the method invocation instructions.");
/*      */           }
/*      */         } 
/*      */       } else {
/*      */         
/*  503 */         Constant c = this.constantPoolGen.getConstant(o.getIndex());
/*  504 */         if (!(c instanceof ConstantInterfaceMethodref)) {
/*  505 */           constraintViolated((Instruction)o, "Indexing a constant that's not a CONSTANT_InterfaceMethodref but a '" + Pass3aVerifier.this.tostring(c) + "'.");
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  513 */         ConstantNameAndType cnat = (ConstantNameAndType)this.constantPoolGen.getConstant(((ConstantInterfaceMethodref)c).getNameAndTypeIndex());
/*  514 */         String name = ((ConstantUtf8)this.constantPoolGen.getConstant(cnat.getNameIndex())).getBytes();
/*  515 */         if (name.equals("<init>")) {
/*  516 */           constraintViolated((Instruction)o, "Method to invoke must not be '<init>'.");
/*      */         }
/*  518 */         if (name.equals("<clinit>")) {
/*  519 */           constraintViolated((Instruction)o, "Method to invoke must not be '<clinit>'.");
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  525 */       Type t = o.getReturnType(this.constantPoolGen);
/*  526 */       if (t instanceof ArrayType) {
/*  527 */         t = ((ArrayType)t).getBasicType();
/*      */       }
/*  529 */       if (t instanceof ObjectType) {
/*  530 */         Verifier v = VerifierFactory.getVerifier(((ObjectType)t).getClassName());
/*  531 */         VerificationResult vr = v.doPass2();
/*  532 */         if (vr.getStatus() != 1) {
/*  533 */           constraintViolated((Instruction)o, "Return type class/interface could not be verified successfully: '" + vr.getMessage() + "'.");
/*      */         }
/*      */       } 
/*      */       
/*  537 */       Type[] ts = o.getArgumentTypes(this.constantPoolGen);
/*  538 */       for (Type element : ts) {
/*  539 */         t = element;
/*  540 */         if (t instanceof ArrayType) {
/*  541 */           t = ((ArrayType)t).getBasicType();
/*      */         }
/*  543 */         if (t instanceof ObjectType) {
/*  544 */           Verifier v = VerifierFactory.getVerifier(((ObjectType)t).getClassName());
/*  545 */           VerificationResult vr = v.doPass2();
/*  546 */           if (vr.getStatus() != 1) {
/*  547 */             constraintViolated((Instruction)o, "Argument type class/interface could not be verified successfully: '" + vr.getMessage() + "'.");
/*      */           }
/*      */         } 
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
/*      */     public void visitINVOKEINTERFACE(INVOKEINTERFACE o) {
/*      */       try {
/*  562 */         String className = o.getClassName(this.constantPoolGen);
/*  563 */         JavaClass jc = Repository.lookupClass(className);
/*  564 */         Method m = getMethodRecursive(jc, (InvokeInstruction)o);
/*  565 */         if (m == null) {
/*  566 */           constraintViolated((Instruction)o, "Referenced method '" + o.getMethodName(this.constantPoolGen) + "' with expected signature '" + o
/*  567 */               .getSignature(this.constantPoolGen) + "' not found in class '" + jc.getClassName() + "'.");
/*      */         }
/*  569 */         if (jc.isClass()) {
/*  570 */           constraintViolated((Instruction)o, "Referenced class '" + jc.getClassName() + "' is a class, but not an interface as expected.");
/*      */         }
/*  572 */       } catch (ClassNotFoundException e) {
/*      */         
/*  574 */         throw new AssertionViolatedException("Missing class: " + e, e);
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitINVOKESPECIAL(INVOKESPECIAL o) {
/*      */       try {
/*  586 */         String className = o.getClassName(this.constantPoolGen);
/*  587 */         JavaClass jc = Repository.lookupClass(className);
/*  588 */         Method m = getMethodRecursive(jc, (InvokeInstruction)o);
/*  589 */         if (m == null) {
/*  590 */           constraintViolated((Instruction)o, "Referenced method '" + o.getMethodName(this.constantPoolGen) + "' with expected signature '" + o
/*  591 */               .getSignature(this.constantPoolGen) + "' not found in class '" + jc.getClassName() + "'.");
/*      */         }
/*      */         
/*  594 */         JavaClass current = Repository.lookupClass(Pass3aVerifier.this.myOwner.getClassName());
/*  595 */         if (current.isSuper() && Repository.instanceOf(current, jc) && !current.equals(jc) && 
/*  596 */           !o.getMethodName(this.constantPoolGen).equals("<init>"))
/*      */         {
/*      */           
/*  599 */           int supidx = -1;
/*      */           
/*  601 */           Method meth = null;
/*  602 */           while (supidx != 0) {
/*  603 */             supidx = current.getSuperclassNameIndex();
/*  604 */             current = Repository.lookupClass(current.getSuperclassName());
/*      */             
/*  606 */             Method[] meths = current.getMethods();
/*  607 */             for (Method meth2 : meths) {
/*  608 */               if (meth2.getName().equals(o.getMethodName(this.constantPoolGen)) && 
/*  609 */                 Type.getReturnType(meth2.getSignature()).equals(o.getReturnType(this.constantPoolGen)) && 
/*  610 */                 Arrays.equals((Object[])Type.getArgumentTypes(meth2.getSignature()), (Object[])o.getArgumentTypes(this.constantPoolGen))) {
/*  611 */                 meth = meth2;
/*      */                 break;
/*      */               } 
/*      */             } 
/*  615 */             if (meth != null) {
/*      */               break;
/*      */             }
/*      */           } 
/*  619 */           if (meth == null) {
/*  620 */             constraintViolated((Instruction)o, "ACC_SUPER special lookup procedure not successful: method '" + o.getMethodName(this.constantPoolGen) + "' with proper signature not declared in superclass hierarchy.");
/*      */           }
/*      */         }
/*      */       
/*      */       }
/*  625 */       catch (ClassNotFoundException e) {
/*      */         
/*  627 */         throw new AssertionViolatedException("Missing class: " + e, e);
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
/*      */     public void visitINVOKESTATIC(INVOKESTATIC o) {
/*      */       try {
/*  640 */         String className = o.getClassName(this.constantPoolGen);
/*  641 */         JavaClass jc = Repository.lookupClass(className);
/*  642 */         Method m = getMethodRecursive(jc, (InvokeInstruction)o);
/*  643 */         if (m == null) {
/*  644 */           constraintViolated((Instruction)o, "Referenced method '" + o.getMethodName(this.constantPoolGen) + "' with expected signature '" + o
/*  645 */               .getSignature(this.constantPoolGen) + "' not found in class '" + jc.getClassName() + "'.");
/*  646 */         } else if (!m.isStatic()) {
/*  647 */           constraintViolated((Instruction)o, "Referenced method '" + o.getMethodName(this.constantPoolGen) + "' has ACC_STATIC unset.");
/*      */         }
/*      */       
/*  650 */       } catch (ClassNotFoundException e) {
/*      */         
/*  652 */         throw new AssertionViolatedException("Missing class: " + e, e);
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitINVOKEVIRTUAL(INVOKEVIRTUAL o) {
/*      */       try {
/*  664 */         String className = o.getClassName(this.constantPoolGen);
/*  665 */         JavaClass jc = Repository.lookupClass(className);
/*  666 */         Method m = getMethodRecursive(jc, (InvokeInstruction)o);
/*  667 */         if (m == null) {
/*  668 */           constraintViolated((Instruction)o, "Referenced method '" + o.getMethodName(this.constantPoolGen) + "' with expected signature '" + o
/*  669 */               .getSignature(this.constantPoolGen) + "' not found in class '" + jc.getClassName() + "'.");
/*      */         }
/*  671 */         if (!jc.isClass()) {
/*  672 */           constraintViolated((Instruction)o, "Referenced class '" + jc.getClassName() + "' is an interface, but not a class as expected.");
/*      */         }
/*      */       }
/*  675 */       catch (ClassNotFoundException e) {
/*      */ 
/*      */         
/*  678 */         Pass3aVerifier.this.addMessage("Unable to verify INVOKEVITUAL as cannot load target class: " + e.getCause());
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitISTORE(ISTORE o) {
/*  685 */       int idx = o.getIndex();
/*  686 */       if (idx < 0) {
/*  687 */         constraintViolated((Instruction)o, "Index '" + idx + "' must be non-negative.");
/*      */       } else {
/*  689 */         int maxminus1 = maxLocals() - 1;
/*  690 */         if (idx > maxminus1) {
/*  691 */           constraintViolated((Instruction)o, "Index '" + idx + "' must not be greater than max_locals-1 '" + maxminus1 + "'.");
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitLDC(LDC ldc) {
/*  700 */       indexValid((Instruction)ldc, ldc.getIndex());
/*  701 */       Constant c = this.constantPoolGen.getConstant(ldc.getIndex());
/*  702 */       if (c instanceof ConstantClass) {
/*  703 */         Pass3aVerifier.this.addMessage("Operand of LDC or LDC_W is CONSTANT_Class '" + Pass3aVerifier.this.tostring(c) + "' - this is only supported in JDK 1.5 and higher.");
/*  704 */       } else if (!(c instanceof org.apache.bcel.classfile.ConstantInteger) && !(c instanceof org.apache.bcel.classfile.ConstantFloat) && !(c instanceof org.apache.bcel.classfile.ConstantString)) {
/*  705 */         constraintViolated((Instruction)ldc, "Operand of LDC or LDC_W must be one of CONSTANT_Integer, CONSTANT_Float or CONSTANT_String, but is '" + Pass3aVerifier.this
/*  706 */             .tostring(c) + "'.");
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitLDC2_W(LDC2_W o) {
/*  714 */       indexValid((Instruction)o, o.getIndex());
/*  715 */       Constant c = this.constantPoolGen.getConstant(o.getIndex());
/*  716 */       if (!(c instanceof org.apache.bcel.classfile.ConstantLong) && !(c instanceof org.apache.bcel.classfile.ConstantDouble)) {
/*  717 */         constraintViolated((Instruction)o, "Operand of LDC2_W must be CONSTANT_Long or CONSTANT_Double, but is '" + Pass3aVerifier.this.tostring(c) + "'.");
/*      */       }
/*      */       try {
/*  720 */         indexValid((Instruction)o, o.getIndex() + 1);
/*  721 */       } catch (StaticCodeInstructionOperandConstraintException e) {
/*  722 */         throw new AssertionViolatedException("Does not BCEL handle that? LDC2_W operand has a problem.", e);
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitLLOAD(LLOAD o) {
/*  729 */       int idx = o.getIndex();
/*  730 */       if (idx < 0) {
/*  731 */         constraintViolated((Instruction)o, "Index '" + idx + "' must be non-negative. [Constraint by JustIce as an analogon to the single-slot xLOAD/xSTORE instructions; may not happen anyway.]");
/*      */       } else {
/*      */         
/*  734 */         int maxminus2 = maxLocals() - 2;
/*  735 */         if (idx > maxminus2) {
/*  736 */           constraintViolated((Instruction)o, "Index '" + idx + "' must not be greater than max_locals-2 '" + maxminus2 + "'.");
/*      */         }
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
/*      */     public void visitLoadClass(LoadClass loadClass) {
/*  749 */       ObjectType t = loadClass.getLoadClassType(this.constantPoolGen);
/*  750 */       if (t != null) {
/*  751 */         Verifier v = VerifierFactory.getVerifier(t.getClassName());
/*  752 */         VerificationResult vr = v.doPass1();
/*  753 */         if (vr.getStatus() != 1) {
/*  754 */           constraintViolated((Instruction)loadClass, "Class '" + loadClass
/*  755 */               .getLoadClassType(this.constantPoolGen).getClassName() + "' is referenced, but cannot be loaded: '" + vr + "'.");
/*      */         }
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
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitLOOKUPSWITCH(LOOKUPSWITCH o) {
/*  773 */       int[] matchs = o.getMatchs();
/*  774 */       int max = Integer.MIN_VALUE;
/*  775 */       for (int i = 0; i < matchs.length; i++) {
/*  776 */         if (matchs[i] == max && i != 0) {
/*  777 */           constraintViolated((Instruction)o, "Match '" + matchs[i] + "' occurs more than once.");
/*      */         }
/*  779 */         if (matchs[i] < max) {
/*  780 */           constraintViolated((Instruction)o, "Lookup table must be sorted but isn't.");
/*      */         } else {
/*  782 */           max = matchs[i];
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitLSTORE(LSTORE o) {
/*  790 */       int idx = o.getIndex();
/*  791 */       if (idx < 0) {
/*  792 */         constraintViolated((Instruction)o, "Index '" + idx + "' must be non-negative. [Constraint by JustIce as an analogon to the single-slot xLOAD/xSTORE instructions; may not happen anyway.]");
/*      */       } else {
/*      */         
/*  795 */         int maxminus2 = maxLocals() - 2;
/*  796 */         if (idx > maxminus2) {
/*  797 */           constraintViolated((Instruction)o, "Index '" + idx + "' must not be greater than max_locals-2 '" + maxminus2 + "'.");
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitMULTIANEWARRAY(MULTIANEWARRAY o) {
/*  805 */       indexValid((Instruction)o, o.getIndex());
/*  806 */       Constant c = this.constantPoolGen.getConstant(o.getIndex());
/*  807 */       if (!(c instanceof ConstantClass)) {
/*  808 */         constraintViolated((Instruction)o, "Expecting a CONSTANT_Class operand, but found a '" + Pass3aVerifier.this.tostring(c) + "'.");
/*      */       }
/*  810 */       int dimensions2create = o.getDimensions();
/*  811 */       if (dimensions2create < 1) {
/*  812 */         constraintViolated((Instruction)o, "Number of dimensions to create must be greater than zero.");
/*      */       }
/*  814 */       Type t = o.getType(this.constantPoolGen);
/*  815 */       if (t instanceof ArrayType) {
/*  816 */         int dimensions = ((ArrayType)t).getDimensions();
/*  817 */         if (dimensions < dimensions2create) {
/*  818 */           constraintViolated((Instruction)o, "Not allowed to create array with more dimensions ('" + dimensions2create + "') than the one referenced by the CONSTANT_Class '" + t + "'.");
/*      */         }
/*      */       } else {
/*      */         
/*  822 */         constraintViolated((Instruction)o, "Expecting a CONSTANT_Class referencing an array type. [Constraint not found in The Java Virtual Machine Specification, Second Edition, 4.8.1]");
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitNEW(NEW o) {
/*  830 */       indexValid((Instruction)o, o.getIndex());
/*  831 */       Constant c = this.constantPoolGen.getConstant(o.getIndex());
/*  832 */       if (!(c instanceof ConstantClass)) {
/*  833 */         constraintViolated((Instruction)o, "Expecting a CONSTANT_Class operand, but found a '" + Pass3aVerifier.this.tostring(c) + "'.");
/*      */       } else {
/*  835 */         ConstantUtf8 cutf8 = (ConstantUtf8)this.constantPoolGen.getConstant(((ConstantClass)c).getNameIndex());
/*  836 */         Type t = Type.getType("L" + cutf8.getBytes() + ";");
/*  837 */         if (t instanceof ArrayType) {
/*  838 */           constraintViolated((Instruction)o, "NEW must not be used to create an array.");
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitNEWARRAY(NEWARRAY o) {
/*  847 */       byte t = o.getTypecode();
/*  848 */       if (t != 4 && t != 5 && t != 6 && t != 7 && t != 8 && t != 9 && t != 10 && t != 11)
/*      */       {
/*  850 */         constraintViolated((Instruction)o, "Illegal type code '" + Pass3aVerifier.this.tostring(Byte.valueOf(t)) + "' for 'atype' operand.");
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitPUTSTATIC(PUTSTATIC o) {
/*      */       try {
/*  858 */         String fieldName = o.getFieldName(this.constantPoolGen);
/*  859 */         JavaClass jc = Repository.lookupClass(getObjectType((FieldInstruction)o).getClassName());
/*  860 */         Field[] fields = jc.getFields();
/*  861 */         Field f = null;
/*  862 */         for (Field field : fields) {
/*  863 */           if (field.getName().equals(fieldName)) {
/*  864 */             f = field;
/*      */             break;
/*      */           } 
/*      */         } 
/*  868 */         if (f == null) {
/*  869 */           throw new AssertionViolatedException("Field '" + fieldName + "' not found in " + jc.getClassName());
/*      */         }
/*      */         
/*  872 */         if (f.isFinal() && !Pass3aVerifier.this.myOwner.getClassName().equals(getObjectType((FieldInstruction)o).getClassName())) {
/*  873 */           constraintViolated((Instruction)o, "Referenced field '" + f + "' is final and must therefore be declared in the current class '" + Pass3aVerifier.this.myOwner.getClassName() + "' which is not the case: it is declared in '" + o
/*  874 */               .getReferenceType(this.constantPoolGen) + "'.");
/*      */         }
/*      */         
/*  877 */         if (!f.isStatic()) {
/*  878 */           constraintViolated((Instruction)o, "Referenced field '" + f + "' is not static which it should be.");
/*      */         }
/*      */         
/*  881 */         String methName = Repository.lookupClass(Pass3aVerifier.this.myOwner.getClassName()).getMethods()[Pass3aVerifier.this.methodNo].getName();
/*      */ 
/*      */         
/*  884 */         if (!jc.isClass() && !methName.equals("<clinit>")) {
/*  885 */           constraintViolated((Instruction)o, "Interface field '" + f + "' must be set in a '" + "<clinit>" + "' method.");
/*      */         }
/*  887 */       } catch (ClassNotFoundException e) {
/*      */         
/*  889 */         throw new AssertionViolatedException("Missing class: " + e, e);
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitRET(RET o) {
/*  896 */       int idx = o.getIndex();
/*  897 */       if (idx < 0) {
/*  898 */         constraintViolated((Instruction)o, "Index '" + idx + "' must be non-negative.");
/*      */       } else {
/*  900 */         int maxminus1 = maxLocals() - 1;
/*  901 */         if (idx > maxminus1) {
/*  902 */           constraintViolated((Instruction)o, "Index '" + idx + "' must not be greater than max_locals-1 '" + maxminus1 + "'.");
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void visitTABLESWITCH(TABLESWITCH o) {}
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static boolean contains(int[] ints, int i) {
/*  919 */     for (int k : ints) {
/*  920 */       if (k == i) {
/*  921 */         return true;
/*      */       }
/*      */     } 
/*  924 */     return false;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Pass3aVerifier(Verifier owner, int methodNo) {
/*  949 */     this.myOwner = owner;
/*  950 */     this.methodNo = methodNo;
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
/*      */   private void delayedPass2Checks() {
/*  963 */     int[] instructionPositions = this.instructionList.getInstructionPositions();
/*  964 */     int codeLength = (this.code.getCode()).length;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  969 */     LineNumberTable lnt = this.code.getLineNumberTable();
/*  970 */     if (lnt != null) {
/*  971 */       LineNumber[] lineNumbers = lnt.getLineNumberTable();
/*  972 */       IntList offsets = new IntList();
/*  973 */       for (LineNumber lineNumber : lineNumbers) {
/*  974 */         int arrayOfInt[] = instructionPositions, i = arrayOfInt.length; byte b = 0; while (true) { if (b < i) { int instructionPosition = arrayOfInt[b];
/*      */             
/*  976 */             int offset = lineNumber.getStartPC();
/*  977 */             if (instructionPosition == offset) {
/*  978 */               if (offsets.contains(offset)) {
/*  979 */                 addMessage("LineNumberTable attribute '" + this.code.getLineNumberTable() + "' refers to the same code offset ('" + offset + "') more than once which is violating the semantics [but is sometimes produced by IBM's 'jikes' compiler].");
/*      */                 break;
/*      */               } 
/*  982 */               offsets.add(offset); break;
/*      */             } 
/*      */             b++;
/*      */             continue; }
/*      */           
/*  987 */           throw new ClassConstraintException("Code attribute '" + tostring(this.code) + "' has a LineNumberTable attribute '" + this.code.getLineNumberTable() + "' referring to a code offset ('" + lineNumber
/*  988 */               .getStartPC() + "') that does not exist."); }
/*      */       
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  998 */     Attribute[] atts = this.code.getAttributes();
/*  999 */     for (Attribute att : atts) {
/* 1000 */       if (att instanceof LocalVariableTable) {
/* 1001 */         ((LocalVariableTable)att).forEach(localVariable -> {
/*      */               int startpc = localVariable.getStartPC();
/*      */ 
/*      */ 
/*      */               
/*      */               int length = localVariable.getLength();
/*      */ 
/*      */ 
/*      */               
/*      */               if (!contains(instructionPositions, startpc)) {
/*      */                 throw new ClassConstraintException("Code attribute '" + tostring(this.code) + "' has a LocalVariableTable attribute '" + this.code.getLocalVariableTable() + "' referring to a code offset ('" + startpc + "') that does not exist.");
/*      */               }
/*      */ 
/*      */ 
/*      */               
/*      */               if (!contains(instructionPositions, startpc + length) && startpc + length != codeLength) {
/*      */                 throw new ClassConstraintException("Code attribute '" + tostring(this.code) + "' has a LocalVariableTable attribute '" + this.code.getLocalVariableTable() + "' referring to a code offset start_pc+length ('" + (startpc + length) + "') that does not exist.");
/*      */               }
/*      */             });
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1024 */     CodeException[] exceptionTable = this.code.getExceptionTable();
/* 1025 */     for (CodeException element : exceptionTable) {
/* 1026 */       int startpc = element.getStartPC();
/* 1027 */       int endpc = element.getEndPC();
/* 1028 */       int handlerpc = element.getHandlerPC();
/* 1029 */       if (startpc >= endpc) {
/* 1030 */         throw new ClassConstraintException("Code attribute '" + tostring(this.code) + "' has an exception_table entry '" + element + "' that has its start_pc ('" + startpc + "') not smaller than its end_pc ('" + endpc + "').");
/*      */       }
/*      */       
/* 1033 */       if (!contains(instructionPositions, startpc)) {
/* 1034 */         throw new ClassConstraintException("Code attribute '" + tostring(this.code) + "' has an exception_table entry '" + element + "' that has a non-existant bytecode offset as its start_pc ('" + startpc + "').");
/*      */       }
/*      */       
/* 1037 */       if (!contains(instructionPositions, endpc) && endpc != codeLength) {
/* 1038 */         throw new ClassConstraintException("Code attribute '" + tostring(this.code) + "' has an exception_table entry '" + element + "' that has a non-existant bytecode offset as its end_pc ('" + startpc + "') [that is also not equal to code_length ('" + codeLength + "')].");
/*      */       }
/*      */ 
/*      */       
/* 1042 */       if (!contains(instructionPositions, handlerpc)) {
/* 1043 */         throw new ClassConstraintException("Code attribute '" + tostring(this.code) + "' has an exception_table entry '" + element + "' that has a non-existant bytecode offset as its handler_pc ('" + handlerpc + "').");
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
/*      */ 
/*      */ 
/*      */   
/*      */   public VerificationResult do_verify() {
/*      */     try {
/* 1062 */       if (this.myOwner.doPass2().equals(VerificationResult.VR_OK)) {
/*      */ 
/*      */         
/* 1065 */         JavaClass jc = Repository.lookupClass(this.myOwner.getClassName());
/* 1066 */         Method[] methods = jc.getMethods();
/* 1067 */         if (this.methodNo >= methods.length) {
/* 1068 */           throw new InvalidMethodException("METHOD DOES NOT EXIST!");
/*      */         }
/* 1070 */         Method method = methods[this.methodNo];
/* 1071 */         this.code = method.getCode();
/*      */ 
/*      */         
/* 1074 */         if (method.isAbstract() || method.isNative()) {
/* 1075 */           return VerificationResult.VR_OK;
/*      */         }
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
/*      */         try {
/* 1088 */           this.instructionList = new InstructionList(method.getCode().getCode());
/* 1089 */         } catch (RuntimeException re) {
/* 1090 */           return new VerificationResult(2, "Bad bytecode in the code array of the Code attribute of method '" + 
/* 1091 */               tostring(method) + "'.");
/*      */         } 
/*      */         
/* 1094 */         this.instructionList.setPositions(true);
/*      */ 
/*      */         
/* 1097 */         VerificationResult vr = VerificationResult.VR_OK;
/*      */         try {
/* 1099 */           delayedPass2Checks();
/* 1100 */         } catch (ClassConstraintException|org.apache.bcel.classfile.ClassFormatException cce) {
/* 1101 */           vr = new VerificationResult(2, cce.getMessage());
/* 1102 */           return vr;
/*      */         } 
/*      */         try {
/* 1105 */           pass3StaticInstructionChecks();
/* 1106 */           pass3StaticInstructionOperandsChecks();
/* 1107 */         } catch (StaticCodeConstraintException|org.apache.bcel.classfile.ClassFormatException scce) {
/* 1108 */           vr = new VerificationResult(2, scce.getMessage());
/* 1109 */         } catch (ClassCastException cce) {
/* 1110 */           vr = new VerificationResult(2, "Class Cast Exception: " + cce.getMessage());
/*      */         } 
/* 1112 */         return vr;
/*      */       } 
/*      */       
/* 1115 */       return VerificationResult.VR_NOTYET;
/* 1116 */     } catch (ClassNotFoundException e) {
/*      */       
/* 1118 */       throw new AssertionViolatedException("Missing class: " + e, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public int getMethodNo() {
/* 1124 */     return this.methodNo;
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
/*      */   private void pass3StaticInstructionChecks() {
/* 1140 */     if ((this.code.getCode()).length >= 65536) {
/* 1141 */       throw new StaticCodeInstructionConstraintException("Code array in code attribute '" + 
/* 1142 */           tostring(this.code) + "' too big: must be smaller than " + 65536 + "65536 bytes.");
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1160 */     InstructionHandle ih = this.instructionList.getStart();
/* 1161 */     while (ih != null) {
/* 1162 */       Instruction i = ih.getInstruction();
/* 1163 */       if (i instanceof org.apache.bcel.generic.IMPDEP1) {
/* 1164 */         throw new StaticCodeInstructionConstraintException("IMPDEP1 must not be in the code, it is an illegal instruction for _internal_ JVM use!");
/*      */       }
/* 1166 */       if (i instanceof org.apache.bcel.generic.IMPDEP2) {
/* 1167 */         throw new StaticCodeInstructionConstraintException("IMPDEP2 must not be in the code, it is an illegal instruction for _internal_ JVM use!");
/*      */       }
/* 1169 */       if (i instanceof org.apache.bcel.generic.BREAKPOINT) {
/* 1170 */         throw new StaticCodeInstructionConstraintException("BREAKPOINT must not be in the code, it is an illegal instruction for _internal_ JVM use!");
/*      */       }
/* 1172 */       ih = ih.getNext();
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1179 */     Instruction last = this.instructionList.getEnd().getInstruction();
/* 1180 */     if (!(last instanceof org.apache.bcel.generic.ReturnInstruction) && !(last instanceof RET) && !(last instanceof org.apache.bcel.generic.GotoInstruction) && !(last instanceof org.apache.bcel.generic.ATHROW)) {
/* 1181 */       throw new StaticCodeInstructionConstraintException("Execution must not fall off the bottom of the code array. This constraint is enforced statically as some existing verifiers do - so it may be a false alarm if the last instruction is not reachable.");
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
/*      */   private void pass3StaticInstructionOperandsChecks() {
/*      */     try {
/* 1208 */       ConstantPoolGen cpg = new ConstantPoolGen(Repository.lookupClass(this.myOwner.getClassName()).getConstantPool());
/* 1209 */       InstOperandConstraintVisitor v = new InstOperandConstraintVisitor(cpg);
/*      */ 
/*      */       
/* 1212 */       InstructionHandle ih = this.instructionList.getStart();
/* 1213 */       while (ih != null) {
/* 1214 */         Instruction i = ih.getInstruction();
/*      */ 
/*      */         
/* 1217 */         if (i instanceof JsrInstruction) {
/* 1218 */           InstructionHandle target = ((JsrInstruction)i).getTarget();
/* 1219 */           if (target == this.instructionList.getStart()) {
/* 1220 */             throw new StaticCodeInstructionOperandConstraintException("Due to JustIce's clear definition of subroutines, no JSR or JSR_W may have a top-level instruction (such as the very first instruction, which is targeted by instruction '" + 
/*      */                 
/* 1222 */                 tostring(ih) + "' as its target.");
/*      */           }
/* 1224 */           if (!(target.getInstruction() instanceof ASTORE)) {
/* 1225 */             throw new StaticCodeInstructionOperandConstraintException("Due to JustIce's clear definition of subroutines, no JSR or JSR_W may target anything else than an ASTORE instruction. Instruction '" + 
/*      */                 
/* 1227 */                 tostring(ih) + "' targets '" + tostring(target) + "'.");
/*      */           }
/*      */         } 
/*      */ 
/*      */         
/* 1232 */         ih.accept((Visitor)v);
/*      */         
/* 1234 */         ih = ih.getNext();
/*      */       }
/*      */     
/* 1237 */     } catch (ClassNotFoundException e) {
/*      */       
/* 1239 */       throw new AssertionViolatedException("Missing class: " + e, e);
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
/*      */   protected String tostring(Object obj) {
/*      */     String ret;
/*      */     try {
/* 1253 */       ret = obj.toString();
/*      */     
/*      */     }
/* 1256 */     catch (RuntimeException e) {
/*      */ 
/*      */       
/* 1259 */       String s = obj.getClass().getName();
/* 1260 */       s = s.substring(s.lastIndexOf(".") + 1);
/* 1261 */       ret = "<<" + s + ">>";
/*      */     } 
/* 1263 */     return ret;
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\statics\Pass3aVerifier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */