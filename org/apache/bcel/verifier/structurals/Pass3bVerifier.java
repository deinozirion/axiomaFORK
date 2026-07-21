/*     */ package org.apache.bcel.verifier.structurals;
/*     */ 
/*     */ import java.io.PrintWriter;
/*     */ import java.io.StringWriter;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Random;
/*     */ import java.util.Vector;
/*     */ import org.apache.bcel.Repository;
/*     */ import org.apache.bcel.classfile.JavaClass;
/*     */ import org.apache.bcel.classfile.Method;
/*     */ import org.apache.bcel.generic.BasicType;
/*     */ import org.apache.bcel.generic.ConstantPoolGen;
/*     */ import org.apache.bcel.generic.InstructionHandle;
/*     */ import org.apache.bcel.generic.JsrInstruction;
/*     */ import org.apache.bcel.generic.MethodGen;
/*     */ import org.apache.bcel.generic.ObjectType;
/*     */ import org.apache.bcel.generic.RET;
/*     */ import org.apache.bcel.generic.ReferenceType;
/*     */ import org.apache.bcel.generic.ReturnaddressType;
/*     */ import org.apache.bcel.generic.Type;
/*     */ import org.apache.bcel.verifier.PassVerifier;
/*     */ import org.apache.bcel.verifier.VerificationResult;
/*     */ import org.apache.bcel.verifier.Verifier;
/*     */ import org.apache.bcel.verifier.exc.AssertionViolatedException;
/*     */ import org.apache.bcel.verifier.exc.StructuralCodeConstraintException;
/*     */ import org.apache.bcel.verifier.exc.VerifierConstraintViolatedException;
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
/*     */ public final class Pass3bVerifier
/*     */   extends PassVerifier
/*     */ {
/*     */   private static final boolean DEBUG = true;
/*     */   private final Verifier myOwner;
/*     */   private final int methodNo;
/*     */   
/*     */   private static final class InstructionContextQueue
/*     */   {
/*  72 */     private final List<InstructionContext> ics = new Vector<>();
/*     */     
/*  74 */     private final List<ArrayList<InstructionContext>> ecs = new Vector<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void add(InstructionContext ic, ArrayList<InstructionContext> executionChain) {
/*  83 */       this.ics.add(ic);
/*  84 */       this.ecs.add(executionChain);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ArrayList<InstructionContext> getEC(int i) {
/*  94 */       return this.ecs.get(i);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public InstructionContext getIC(int i) {
/* 104 */       return this.ics.get(i);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean isEmpty() {
/* 113 */       return this.ics.isEmpty();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void remove(int i) {
/* 122 */       this.ics.remove(i);
/* 123 */       this.ecs.remove(i);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int size() {
/* 132 */       return this.ics.size();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private InstructionContextQueue() {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Pass3bVerifier(Verifier myOwner, int methodNo) {
/* 151 */     this.myOwner = myOwner;
/* 152 */     this.methodNo = methodNo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void circulationPump(MethodGen m, ControlFlowGraph cfg, InstructionContext start, Frame vanillaFrame, InstConstraintVisitor icv, ExecutionVisitor ev) {
/* 161 */     Random random = new Random();
/* 162 */     InstructionContextQueue icq = new InstructionContextQueue();
/*     */     
/* 164 */     start.execute(vanillaFrame, new ArrayList<>(), icv, ev);
/*     */ 
/*     */     
/* 167 */     icq.add(start, new ArrayList<>());
/*     */ 
/*     */     
/* 170 */     while (!icq.isEmpty()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 179 */       InstructionContext u = icq.getIC(0);
/* 180 */       ArrayList<InstructionContext> ec = icq.getEC(0);
/* 181 */       icq.remove(0);
/*     */ 
/*     */ 
/*     */       
/* 185 */       ArrayList<InstructionContext> oldchain = (ArrayList<InstructionContext>)ec.clone();
/*     */       
/* 187 */       ArrayList<InstructionContext> newchain = (ArrayList<InstructionContext>)ec.clone();
/* 188 */       newchain.add(u);
/*     */       
/* 190 */       if (u.getInstruction().getInstruction() instanceof RET) {
/*     */ 
/*     */ 
/*     */         
/* 194 */         RET ret = (RET)u.getInstruction().getInstruction();
/* 195 */         ReturnaddressType t = (ReturnaddressType)u.getOutFrame(oldchain).getLocals().get(ret.getIndex());
/* 196 */         InstructionContext theSuccessor = cfg.contextOf(t.getTarget());
/*     */ 
/*     */         
/* 199 */         InstructionContext lastJSR = null;
/* 200 */         int skipJsr = 0;
/* 201 */         for (int ss = oldchain.size() - 1; ss >= 0; ss--) {
/* 202 */           if (skipJsr < 0) {
/* 203 */             throw new AssertionViolatedException("More RET than JSR in execution chain?!");
/*     */           }
/*     */           
/* 206 */           if (((InstructionContext)oldchain.get(ss)).getInstruction().getInstruction() instanceof JsrInstruction) {
/* 207 */             if (skipJsr == 0) {
/* 208 */               lastJSR = oldchain.get(ss);
/*     */               break;
/*     */             } 
/* 211 */             skipJsr--;
/*     */           } 
/* 213 */           if (((InstructionContext)oldchain.get(ss)).getInstruction().getInstruction() instanceof RET) {
/* 214 */             skipJsr++;
/*     */           }
/*     */         } 
/* 217 */         if (lastJSR == null) {
/* 218 */           throw new AssertionViolatedException("RET without a JSR before in ExecutionChain?! EC: '" + oldchain + "'.");
/*     */         }
/* 220 */         JsrInstruction jsr = (JsrInstruction)lastJSR.getInstruction().getInstruction();
/* 221 */         if (theSuccessor != cfg.contextOf(jsr.physicalSuccessor())) {
/* 222 */           throw new AssertionViolatedException("RET '" + u.getInstruction() + "' info inconsistent: jump back to '" + theSuccessor + "' or '" + cfg
/* 223 */               .contextOf(jsr.physicalSuccessor()) + "'?");
/*     */         }
/*     */         
/* 226 */         if (theSuccessor.execute(u.getOutFrame(oldchain), newchain, icv, ev))
/*     */         {
/* 228 */           ArrayList<InstructionContext> newchainClone = (ArrayList<InstructionContext>)newchain.clone();
/* 229 */           icq.add(theSuccessor, newchainClone);
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 234 */         InstructionContext[] succs = u.getSuccessors();
/* 235 */         for (InstructionContext v : succs) {
/* 236 */           if (v.execute(u.getOutFrame(oldchain), newchain, icv, ev)) {
/*     */             
/* 238 */             ArrayList<InstructionContext> newchainClone = (ArrayList<InstructionContext>)newchain.clone();
/* 239 */             icq.add(v, newchainClone);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 246 */       ExceptionHandler[] excHds = u.getExceptionHandlers();
/* 247 */       for (ExceptionHandler excHd : excHds) {
/* 248 */         InstructionContext v = cfg.contextOf(excHd.getHandlerStart());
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
/* 261 */         if (v.execute(new Frame(u.getOutFrame(oldchain).getLocals(), new OperandStack(u.getOutFrame(oldchain).getStack().maxStack(), 
/* 262 */                 (excHd.getExceptionType() == null) ? Type.THROWABLE : excHd.getExceptionType())), new ArrayList<>(), icv, ev)) {
/* 263 */           icq.add(v, new ArrayList<>());
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 269 */     InstructionHandle ih = start.getInstruction(); do {
/*     */       BasicType basicType;
/* 271 */       if (!(ih.getInstruction() instanceof org.apache.bcel.generic.ReturnInstruction) || cfg.isDead(ih))
/* 272 */         continue;  InstructionContext ic = cfg.contextOf(ih);
/*     */ 
/*     */       
/* 275 */       Frame f = ic.getOutFrame(new ArrayList<>());
/* 276 */       LocalVariables lvs = f.getLocals();
/* 277 */       for (int i = 0; i < lvs.maxLocals(); i++) {
/* 278 */         if (lvs.get(i) instanceof UninitializedObjectType) {
/* 279 */           addMessage("Warning: ReturnInstruction '" + ic + "' may leave method with an uninitialized object in the local variables array '" + lvs + "'.");
/*     */         }
/*     */       } 
/*     */       
/* 283 */       OperandStack os = f.getStack();
/* 284 */       for (int j = 0; j < os.size(); j++) {
/* 285 */         if (os.peek(j) instanceof UninitializedObjectType) {
/* 286 */           addMessage("Warning: ReturnInstruction '" + ic + "' may leave method with an uninitialized object on the operand stack '" + os + "'.");
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 291 */       Type returnedType = null;
/* 292 */       OperandStack inStack = ic.getInFrame().getStack();
/* 293 */       if (inStack.size() >= 1) {
/* 294 */         returnedType = inStack.peek();
/*     */       } else {
/* 296 */         basicType = Type.VOID;
/*     */       } 
/*     */       
/* 299 */       if (basicType == null)
/* 300 */         continue;  if (basicType instanceof ReferenceType) {
/*     */         try {
/* 302 */           if (!((ReferenceType)basicType).isCastableTo(m.getReturnType())) {
/* 303 */             invalidReturnTypeError((Type)basicType, m);
/*     */           }
/* 305 */         } catch (ClassNotFoundException e) {
/*     */           
/* 307 */           throw new IllegalArgumentException(e);
/*     */         } 
/* 309 */       } else if (!basicType.equals(m.getReturnType().normalizeForStackOrLocal())) {
/* 310 */         invalidReturnTypeError((Type)basicType, m);
/*     */       }
/*     */     
/*     */     }
/* 314 */     while ((ih = ih.getNext()) != null);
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
/*     */   public VerificationResult do_verify() {
/*     */     JavaClass jc;
/* 328 */     if (!this.myOwner.doPass3a(this.methodNo).equals(VerificationResult.VR_OK)) {
/* 329 */       return VerificationResult.VR_NOTYET;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 336 */       jc = Repository.lookupClass(this.myOwner.getClassName());
/* 337 */     } catch (ClassNotFoundException e) {
/*     */       
/* 339 */       throw new AssertionViolatedException("Missing class: " + e, e);
/*     */     } 
/*     */     
/* 342 */     ConstantPoolGen constantPoolGen = new ConstantPoolGen(jc.getConstantPool());
/*     */     
/* 344 */     InstConstraintVisitor icv = new InstConstraintVisitor();
/* 345 */     icv.setConstantPoolGen(constantPoolGen);
/*     */     
/* 347 */     ExecutionVisitor ev = new ExecutionVisitor();
/* 348 */     ev.setConstantPoolGen(constantPoolGen);
/*     */     
/* 350 */     Method[] methods = jc.getMethods();
/*     */ 
/*     */     
/*     */     try {
/* 354 */       MethodGen mg = new MethodGen(methods[this.methodNo], this.myOwner.getClassName(), constantPoolGen);
/*     */       
/* 356 */       icv.setMethodGen(mg);
/*     */ 
/*     */       
/* 359 */       if (!mg.isAbstract() && !mg.isNative()) {
/*     */         
/* 361 */         ControlFlowGraph cfg = new ControlFlowGraph(mg);
/*     */ 
/*     */         
/* 364 */         Frame f = new Frame(mg.getMaxLocals(), mg.getMaxStack());
/* 365 */         if (!mg.isStatic()) {
/* 366 */           if (mg.getName().equals("<init>")) {
/* 367 */             Frame.setThis(new UninitializedObjectType(ObjectType.getInstance(jc.getClassName())));
/* 368 */             f.getLocals().set(0, (Type)Frame.getThis());
/*     */           } else {
/* 370 */             Frame.setThis(null);
/* 371 */             f.getLocals().set(0, (Type)ObjectType.getInstance(jc.getClassName()));
/*     */           } 
/*     */         }
/* 374 */         Type[] argtypes = mg.getArgumentTypes();
/* 375 */         int twoslotoffset = 0;
/* 376 */         for (int j = 0; j < argtypes.length; j++) {
/* 377 */           if (argtypes[j] == Type.SHORT || argtypes[j] == Type.BYTE || argtypes[j] == Type.CHAR || argtypes[j] == Type.BOOLEAN) {
/* 378 */             argtypes[j] = (Type)Type.INT;
/*     */           }
/* 380 */           f.getLocals().set(twoslotoffset + j + (mg.isStatic() ? 0 : 1), argtypes[j]);
/* 381 */           if (argtypes[j].getSize() == 2) {
/* 382 */             twoslotoffset++;
/* 383 */             f.getLocals().set(twoslotoffset + j + (mg.isStatic() ? 0 : 1), Type.UNKNOWN);
/*     */           } 
/*     */         } 
/* 386 */         circulationPump(mg, cfg, cfg.contextOf(mg.getInstructionList().getStart()), f, icv, ev);
/*     */       } 
/* 388 */     } catch (VerifierConstraintViolatedException ce) {
/* 389 */       ce.extendMessage("Constraint violated in method '" + methods[this.methodNo] + "':\n", "");
/* 390 */       return new VerificationResult(2, ce.getMessage());
/* 391 */     } catch (RuntimeException re) {
/*     */ 
/*     */       
/* 394 */       StringWriter sw = new StringWriter();
/* 395 */       PrintWriter pw = new PrintWriter(sw);
/* 396 */       re.printStackTrace(pw);
/*     */       
/* 398 */       throw new AssertionViolatedException("Some RuntimeException occurred while verify()ing class '" + jc.getClassName() + "', method '" + methods[this.methodNo] + "'. Original RuntimeException's stack trace:\n---\n" + sw + "---\n", re);
/*     */     } 
/*     */     
/* 401 */     return VerificationResult.VR_OK;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMethodNo() {
/* 406 */     return this.methodNo;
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
/*     */   public void invalidReturnTypeError(Type returnedType, MethodGen m) {
/* 418 */     throw new StructuralCodeConstraintException("Returned type " + returnedType + " does not match Method's return type " + m.getReturnType());
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\structurals\Pass3bVerifier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */