/*     */ package org.apache.bcel.util;
/*     */ 
/*     */ import java.io.PrintWriter;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import org.apache.bcel.Const;
/*     */ import org.apache.bcel.classfile.Utility;
/*     */ import org.apache.bcel.generic.AllocationInstruction;
/*     */ import org.apache.bcel.generic.ArrayInstruction;
/*     */ import org.apache.bcel.generic.ArrayType;
/*     */ import org.apache.bcel.generic.BranchHandle;
/*     */ import org.apache.bcel.generic.BranchInstruction;
/*     */ import org.apache.bcel.generic.CHECKCAST;
/*     */ import org.apache.bcel.generic.CPInstruction;
/*     */ import org.apache.bcel.generic.CodeExceptionGen;
/*     */ import org.apache.bcel.generic.ConstantPoolGen;
/*     */ import org.apache.bcel.generic.ConstantPushInstruction;
/*     */ import org.apache.bcel.generic.EmptyVisitor;
/*     */ import org.apache.bcel.generic.FieldInstruction;
/*     */ import org.apache.bcel.generic.IINC;
/*     */ import org.apache.bcel.generic.INSTANCEOF;
/*     */ import org.apache.bcel.generic.Instruction;
/*     */ import org.apache.bcel.generic.InstructionConst;
/*     */ import org.apache.bcel.generic.InstructionHandle;
/*     */ import org.apache.bcel.generic.InvokeInstruction;
/*     */ import org.apache.bcel.generic.LDC;
/*     */ import org.apache.bcel.generic.LDC2_W;
/*     */ import org.apache.bcel.generic.LocalVariableInstruction;
/*     */ import org.apache.bcel.generic.MULTIANEWARRAY;
/*     */ import org.apache.bcel.generic.MethodGen;
/*     */ import org.apache.bcel.generic.NEWARRAY;
/*     */ import org.apache.bcel.generic.ObjectType;
/*     */ import org.apache.bcel.generic.RET;
/*     */ import org.apache.bcel.generic.ReturnInstruction;
/*     */ import org.apache.bcel.generic.Select;
/*     */ import org.apache.bcel.generic.Type;
/*     */ import org.apache.bcel.generic.Visitor;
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
/*     */ class BCELFactory
/*     */   extends EmptyVisitor
/*     */ {
/*  65 */   private static final String CONSTANT_PREFIX = Const.class.getSimpleName() + ".";
/*     */   
/*     */   private final MethodGen methodGen;
/*     */   private final PrintWriter printWriter;
/*     */   private final ConstantPoolGen constantPoolGen;
/*  70 */   private final Map<Instruction, InstructionHandle> branchMap = new HashMap<>();
/*     */ 
/*     */   
/*  73 */   private final List<BranchInstruction> branches = new ArrayList<>();
/*     */   
/*     */   BCELFactory(MethodGen mg, PrintWriter out) {
/*  76 */     this.methodGen = mg;
/*  77 */     this.constantPoolGen = mg.getConstantPool();
/*  78 */     this.printWriter = out;
/*     */   }
/*     */   
/*     */   private void createConstant(Object value) {
/*  82 */     String embed = value.toString();
/*  83 */     if (value instanceof String) {
/*  84 */       embed = '"' + Utility.convertString(embed) + '"';
/*  85 */     } else if (value instanceof Character) {
/*  86 */       embed = "(char)0x" + Integer.toHexString(((Character)value).charValue());
/*  87 */     } else if (value instanceof Float) {
/*  88 */       embed = embed + "f";
/*  89 */     } else if (value instanceof Long) {
/*  90 */       embed = embed + "L";
/*  91 */     } else if (value instanceof ObjectType) {
/*  92 */       ObjectType ot = (ObjectType)value;
/*  93 */       embed = "new ObjectType(\"" + ot.getClassName() + "\")";
/*     */     } 
/*     */     
/*  96 */     this.printWriter.println("il.append(new PUSH(_cp, " + embed + "));");
/*     */   }
/*     */   
/*     */   public void start() {
/* 100 */     if (!this.methodGen.isAbstract() && !this.methodGen.isNative()) {
/* 101 */       for (InstructionHandle ih = this.methodGen.getInstructionList().getStart(); ih != null; ih = ih.getNext()) {
/* 102 */         Instruction i = ih.getInstruction();
/* 103 */         if (i instanceof BranchInstruction) {
/* 104 */           this.branchMap.put(i, ih);
/*     */         }
/* 106 */         if (ih.hasTargeters()) {
/* 107 */           if (i instanceof BranchInstruction) {
/* 108 */             this.printWriter.println("    InstructionHandle ih_" + ih.getPosition() + ";");
/*     */           } else {
/* 110 */             this.printWriter.print("    InstructionHandle ih_" + ih.getPosition() + " = ");
/*     */           } 
/*     */         } else {
/* 113 */           this.printWriter.print("    ");
/*     */         } 
/* 115 */         if (!visitInstruction(i)) {
/* 116 */           i.accept((Visitor)this);
/*     */         }
/*     */       } 
/* 119 */       updateBranchTargets();
/* 120 */       updateExceptionHandlers();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateBranchTargets() {
/* 125 */     this.branches.forEach(bi -> {
/*     */           BranchHandle bh = (BranchHandle)this.branchMap.get(bi);
/*     */           int pos = bh.getPosition();
/*     */           String name = bi.getName() + "_" + pos;
/*     */           int targetPos = bh.getTarget().getPosition();
/*     */           this.printWriter.println("    " + name + ".setTarget(ih_" + targetPos + ");");
/*     */           if (bi instanceof Select) {
/*     */             InstructionHandle[] ihs = ((Select)bi).getTargets();
/*     */             for (int j = 0; j < ihs.length; j++) {
/*     */               targetPos = ihs[j].getPosition();
/*     */               this.printWriter.println("    " + name + ".setTarget(" + j + ", ih_" + targetPos + ");");
/*     */             } 
/*     */           } 
/*     */         });
/*     */   }
/*     */   
/*     */   private void updateExceptionHandlers() {
/* 142 */     CodeExceptionGen[] handlers = this.methodGen.getExceptionHandlers();
/* 143 */     for (CodeExceptionGen h : handlers) {
/* 144 */       String type = (h.getCatchType() == null) ? "null" : BCELifier.printType((Type)h.getCatchType());
/* 145 */       this.printWriter.println("    method.addExceptionHandler(ih_" + h.getStartPC().getPosition() + ", ih_" + h.getEndPC().getPosition() + ", ih_" + h
/* 146 */           .getHandlerPC().getPosition() + ", " + type + ");");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitAllocationInstruction(AllocationInstruction i) {
/*     */     Type type;
/* 153 */     if (i instanceof CPInstruction) {
/* 154 */       type = ((CPInstruction)i).getType(this.constantPoolGen);
/*     */     } else {
/* 156 */       type = ((NEWARRAY)i).getType();
/*     */     } 
/* 158 */     short opcode = ((Instruction)i).getOpcode();
/* 159 */     int dim = 1;
/* 160 */     switch (opcode) {
/*     */       case 187:
/* 162 */         this.printWriter.println("il.append(_factory.createNew(\"" + ((ObjectType)type).getClassName() + "\"));");
/*     */         return;
/*     */       case 197:
/* 165 */         dim = ((MULTIANEWARRAY)i).getDimensions();
/*     */       
/*     */       case 188:
/*     */       case 189:
/* 169 */         if (type instanceof ArrayType) {
/* 170 */           type = ((ArrayType)type).getBasicType();
/*     */         }
/* 172 */         this.printWriter.println("il.append(_factory.createNewArray(" + BCELifier.printType(type) + ", (short) " + dim + "));");
/*     */         return;
/*     */     } 
/* 175 */     throw new IllegalArgumentException("Unhandled opcode: " + opcode);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitArrayInstruction(ArrayInstruction i) {
/* 181 */     short opcode = i.getOpcode();
/* 182 */     Type type = i.getType(this.constantPoolGen);
/* 183 */     String kind = (opcode < 79) ? "Load" : "Store";
/* 184 */     this.printWriter.println("il.append(_factory.createArray" + kind + "(" + BCELifier.printType(type) + "));");
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitBranchInstruction(BranchInstruction bi) {
/* 189 */     BranchHandle bh = (BranchHandle)this.branchMap.get(bi);
/* 190 */     int pos = bh.getPosition();
/* 191 */     String name = bi.getName() + "_" + pos;
/* 192 */     if (bi instanceof Select) {
/* 193 */       Select s = (Select)bi;
/* 194 */       this.branches.add(bi);
/* 195 */       StringBuilder args = new StringBuilder("new int[] { ");
/* 196 */       int[] matchs = s.getMatchs(); int i;
/* 197 */       for (i = 0; i < matchs.length; i++) {
/* 198 */         args.append(matchs[i]);
/* 199 */         if (i < matchs.length - 1) {
/* 200 */           args.append(", ");
/*     */         }
/*     */       } 
/* 203 */       args.append(" }");
/* 204 */       this.printWriter.print("Select " + name + " = new " + bi.getName().toUpperCase(Locale.ENGLISH) + "(" + args + ", new InstructionHandle[] { ");
/* 205 */       for (i = 0; i < matchs.length; i++) {
/* 206 */         this.printWriter.print("null");
/* 207 */         if (i < matchs.length - 1) {
/* 208 */           this.printWriter.print(", ");
/*     */         }
/*     */       } 
/* 211 */       this.printWriter.println(" }, null);");
/*     */     } else {
/* 213 */       String target; int tPos = bh.getTarget().getPosition();
/*     */       
/* 215 */       if (pos > tPos) {
/* 216 */         target = "ih_" + tPos;
/*     */       } else {
/* 218 */         this.branches.add(bi);
/* 219 */         target = "null";
/*     */       } 
/* 221 */       this.printWriter.println("    BranchInstruction " + name + " = _factory.createBranchInstruction(" + CONSTANT_PREFIX + bi
/* 222 */           .getName().toUpperCase(Locale.ENGLISH) + ", " + target + ");");
/*     */     } 
/* 224 */     if (bh.hasTargeters()) {
/* 225 */       this.printWriter.println("    ih_" + pos + " = il.append(" + name + ");");
/*     */     } else {
/* 227 */       this.printWriter.println("    il.append(" + name + ");");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitCHECKCAST(CHECKCAST i) {
/* 233 */     Type type = i.getType(this.constantPoolGen);
/* 234 */     this.printWriter.println("il.append(_factory.createCheckCast(" + BCELifier.printType(type) + "));");
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitConstantPushInstruction(ConstantPushInstruction i) {
/* 239 */     createConstant(i.getValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitFieldInstruction(FieldInstruction i) {
/* 244 */     short opcode = i.getOpcode();
/* 245 */     String className = i.getClassName(this.constantPoolGen);
/* 246 */     String fieldName = i.getFieldName(this.constantPoolGen);
/* 247 */     Type type = i.getFieldType(this.constantPoolGen);
/* 248 */     this.printWriter.println("il.append(_factory.createFieldAccess(\"" + className + "\", \"" + fieldName + "\", " + BCELifier.printType(type) + ", " + CONSTANT_PREFIX + 
/* 249 */         Const.getOpcodeName(opcode).toUpperCase(Locale.ENGLISH) + "));");
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitINSTANCEOF(INSTANCEOF i) {
/* 254 */     Type type = i.getType(this.constantPoolGen);
/* 255 */     this.printWriter.println("il.append(new INSTANCEOF(_cp.addClass(" + BCELifier.printType(type) + ")));");
/*     */   }
/*     */   
/*     */   private boolean visitInstruction(Instruction i) {
/* 259 */     short opcode = i.getOpcode();
/* 260 */     if (InstructionConst.getInstruction(opcode) != null && !(i instanceof ConstantPushInstruction) && !(i instanceof ReturnInstruction)) {
/* 261 */       this.printWriter.println("il.append(InstructionConst." + i.getName().toUpperCase(Locale.ENGLISH) + ");");
/* 262 */       return true;
/*     */     } 
/* 264 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitInvokeInstruction(InvokeInstruction i) {
/* 269 */     short opcode = i.getOpcode();
/* 270 */     String className = i.getClassName(this.constantPoolGen);
/* 271 */     String methodName = i.getMethodName(this.constantPoolGen);
/* 272 */     Type type = i.getReturnType(this.constantPoolGen);
/* 273 */     Type[] argTypes = i.getArgumentTypes(this.constantPoolGen);
/* 274 */     this.printWriter.println("il.append(_factory.createInvoke(\"" + className + "\", \"" + methodName + "\", " + BCELifier.printType(type) + ", " + 
/* 275 */         BCELifier.printArgumentTypes(argTypes) + ", " + CONSTANT_PREFIX + Const.getOpcodeName(opcode).toUpperCase(Locale.ENGLISH) + "));");
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLDC(LDC i) {
/* 280 */     createConstant(i.getValue(this.constantPoolGen));
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLDC2_W(LDC2_W i) {
/* 285 */     createConstant(i.getValue(this.constantPoolGen));
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLocalVariableInstruction(LocalVariableInstruction i) {
/* 290 */     short opcode = i.getOpcode();
/* 291 */     Type type = i.getType(this.constantPoolGen);
/* 292 */     if (opcode == 132) {
/* 293 */       this.printWriter.println("il.append(new IINC(" + i.getIndex() + ", " + ((IINC)i).getIncrement() + "));");
/*     */     } else {
/* 295 */       String kind = (opcode < 54) ? "Load" : "Store";
/* 296 */       this.printWriter.println("il.append(_factory.create" + kind + "(" + BCELifier.printType(type) + ", " + i.getIndex() + "));");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitRET(RET i) {
/* 302 */     this.printWriter.println("il.append(new RET(" + i.getIndex() + ")));");
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitReturnInstruction(ReturnInstruction i) {
/* 307 */     Type type = i.getType(this.constantPoolGen);
/* 308 */     this.printWriter.println("il.append(_factory.createReturn(" + BCELifier.printType(type) + "));");
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\BCELFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */