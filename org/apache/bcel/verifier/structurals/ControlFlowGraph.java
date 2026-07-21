/*     */ package org.apache.bcel.verifier.structurals;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import org.apache.bcel.generic.BranchInstruction;
/*     */ import org.apache.bcel.generic.GotoInstruction;
/*     */ import org.apache.bcel.generic.Instruction;
/*     */ import org.apache.bcel.generic.InstructionHandle;
/*     */ import org.apache.bcel.generic.JsrInstruction;
/*     */ import org.apache.bcel.generic.MethodGen;
/*     */ import org.apache.bcel.generic.Select;
/*     */ import org.apache.bcel.generic.Visitor;
/*     */ import org.apache.bcel.verifier.exc.AssertionViolatedException;
/*     */ import org.apache.bcel.verifier.exc.StructuralCodeConstraintException;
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
/*     */ public class ControlFlowGraph
/*     */ {
/*     */   private final Subroutines subroutines;
/*     */   private final ExceptionHandlers exceptionhandlers;
/*     */   
/*     */   private class InstructionContextImpl
/*     */     implements InstructionContext
/*     */   {
/*     */     private int TAG;
/*     */     private final InstructionHandle instruction;
/*     */     private final Map<InstructionContext, Frame> inFrames;
/*     */     private final Map<InstructionContext, Frame> outFrames;
/*     */     private List<InstructionContext> executionPredecessors;
/*     */     
/*     */     public InstructionContextImpl(InstructionHandle inst) {
/*  82 */       if (inst == null) {
/*  83 */         throw new AssertionViolatedException("Cannot instantiate InstructionContextImpl from NULL.");
/*     */       }
/*     */       
/*  86 */       this.instruction = inst;
/*  87 */       this.inFrames = new HashMap<>();
/*  88 */       this.outFrames = new HashMap<>();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private InstructionHandle[] _getSuccessors() {
/*  98 */       InstructionHandle[] single = new InstructionHandle[1];
/*     */       
/* 100 */       Instruction inst = getInstruction().getInstruction();
/*     */       
/* 102 */       if (inst instanceof org.apache.bcel.generic.RET) {
/* 103 */         Subroutine s = ControlFlowGraph.this.subroutines.subroutineOf(getInstruction());
/* 104 */         if (s == null)
/*     */         {
/* 106 */           throw new AssertionViolatedException("Asking for successors of a RET in dead code?!");
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 113 */         InstructionHandle[] jsrs = s.getEnteringJsrInstructions();
/* 114 */         InstructionHandle[] ret = new InstructionHandle[jsrs.length];
/* 115 */         Arrays.setAll(ret, i -> jsrs[i].getNext());
/* 116 */         return ret;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 122 */       if (inst instanceof org.apache.bcel.generic.ReturnInstruction || inst instanceof org.apache.bcel.generic.ATHROW) {
/* 123 */         return InstructionHandle.EMPTY_ARRAY;
/*     */       }
/*     */ 
/*     */       
/* 127 */       if (inst instanceof JsrInstruction) {
/* 128 */         single[0] = ((JsrInstruction)inst).getTarget();
/* 129 */         return single;
/*     */       } 
/*     */       
/* 132 */       if (inst instanceof GotoInstruction) {
/* 133 */         single[0] = ((GotoInstruction)inst).getTarget();
/* 134 */         return single;
/*     */       } 
/*     */       
/* 137 */       if (inst instanceof BranchInstruction) {
/* 138 */         if (inst instanceof Select) {
/*     */ 
/*     */           
/* 141 */           InstructionHandle[] matchTargets = ((Select)inst).getTargets();
/* 142 */           InstructionHandle[] ret = new InstructionHandle[matchTargets.length + 1];
/* 143 */           ret[0] = ((Select)inst).getTarget();
/* 144 */           System.arraycopy(matchTargets, 0, ret, 1, matchTargets.length);
/* 145 */           return ret;
/*     */         } 
/* 147 */         InstructionHandle[] pair = new InstructionHandle[2];
/* 148 */         pair[0] = getInstruction().getNext();
/* 149 */         pair[1] = ((BranchInstruction)inst).getTarget();
/* 150 */         return pair;
/*     */       } 
/*     */ 
/*     */       
/* 154 */       single[0] = getInstruction().getNext();
/* 155 */       return single;
/*     */     }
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
/*     */     public boolean execute(Frame inFrame, ArrayList<InstructionContext> execPreds, InstConstraintVisitor icv, ExecutionVisitor ev) {
/* 171 */       List<InstructionContext> clone = (List<InstructionContext>)execPreds.clone();
/* 172 */       this.executionPredecessors = clone;
/*     */ 
/*     */       
/* 175 */       if ((lastExecutionJSR() == null && ControlFlowGraph.this.subroutines.subroutineOf(getInstruction()) != ControlFlowGraph.this.subroutines.getTopLevel()) || (
/* 176 */         lastExecutionJSR() != null && ControlFlowGraph.this.subroutines.subroutineOf(getInstruction()) == ControlFlowGraph.this.subroutines.getTopLevel())) {
/* 177 */         throw new AssertionViolatedException("Huh?! Am I '" + this + "' part of a subroutine or not?");
/*     */       }
/*     */       
/* 180 */       Frame inF = this.inFrames.get(lastExecutionJSR());
/* 181 */       if (inF == null) {
/* 182 */         this.inFrames.put(lastExecutionJSR(), inFrame);
/* 183 */         inF = inFrame;
/* 184 */       } else if (inF.equals(inFrame) || !mergeInFrames(inFrame)) {
/* 185 */         return false;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 191 */       Frame workingFrame = inF.getClone();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 197 */         icv.setFrame(workingFrame);
/* 198 */         getInstruction().accept((Visitor)icv);
/* 199 */       } catch (StructuralCodeConstraintException ce) {
/* 200 */         ce.extendMessage("", "\nInstructionHandle: " + getInstruction() + "\n");
/* 201 */         ce.extendMessage("", "\nExecution Frame:\n" + workingFrame);
/* 202 */         extendMessageWithFlow(ce);
/* 203 */         throw ce;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 209 */       ev.setFrame(workingFrame);
/* 210 */       getInstruction().accept((Visitor)ev);
/*     */       
/* 212 */       this.outFrames.put(lastExecutionJSR(), workingFrame);
/*     */       
/* 214 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private void extendMessageWithFlow(StructuralCodeConstraintException e) {
/* 224 */       String s = "Execution flow:\n";
/* 225 */       e.extendMessage("", "Execution flow:\n" + getExecutionChain());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ExceptionHandler[] getExceptionHandlers() {
/* 233 */       return ControlFlowGraph.this.exceptionhandlers.getExceptionHandlers(getInstruction());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private String getExecutionChain() {
/* 241 */       StringBuilder s = new StringBuilder(toString());
/* 242 */       for (int i = this.executionPredecessors.size() - 1; i >= 0; i--) {
/* 243 */         s.insert(0, (new StringBuilder()).append(this.executionPredecessors.get(i)).append("\n").toString());
/*     */       }
/* 245 */       return s.toString();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Frame getInFrame() {
/* 252 */       InstructionContext jsr = lastExecutionJSR();
/*     */       
/* 254 */       Frame org = this.inFrames.get(jsr);
/*     */       
/* 256 */       if (org == null) {
/* 257 */         throw new AssertionViolatedException("inFrame not set! This:\n" + this + "\nInFrames: '" + this.inFrames + "'.");
/*     */       }
/* 259 */       return org.getClone();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public InstructionHandle getInstruction() {
/* 267 */       return this.instruction;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Frame getOutFrame(ArrayList<InstructionContext> execChain) {
/* 275 */       this.executionPredecessors = execChain;
/*     */ 
/*     */ 
/*     */       
/* 279 */       InstructionContext jsr = lastExecutionJSR();
/*     */       
/* 281 */       Frame org = this.outFrames.get(jsr);
/*     */       
/* 283 */       if (org == null) {
/* 284 */         throw new AssertionViolatedException("outFrame not set! This:\n" + this + "\nExecutionChain: " + 
/* 285 */             getExecutionChain() + "\nOutFrames: '" + this.outFrames + "'.");
/*     */       }
/* 287 */       return org.getClone();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public InstructionContext[] getSuccessors() {
/* 293 */       return ControlFlowGraph.this.contextsOf(_getSuccessors());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public int getTag() {
/* 299 */       return this.TAG;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private InstructionContextImpl lastExecutionJSR() {
/* 308 */       int size = this.executionPredecessors.size();
/* 309 */       int retcount = 0;
/*     */       
/* 311 */       for (int i = size - 1; i >= 0; i--) {
/* 312 */         InstructionContextImpl current = (InstructionContextImpl)this.executionPredecessors.get(i);
/* 313 */         Instruction currentlast = current.getInstruction().getInstruction();
/* 314 */         if (currentlast instanceof org.apache.bcel.generic.RET) {
/* 315 */           retcount++;
/*     */         }
/*     */         
/* 318 */         retcount--;
/* 319 */         if (currentlast instanceof JsrInstruction && retcount == -1) {
/* 320 */           return current;
/*     */         }
/*     */       } 
/*     */       
/* 324 */       return null;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private boolean mergeInFrames(Frame inFrame) {
/* 333 */       Frame inF = this.inFrames.get(lastExecutionJSR());
/* 334 */       OperandStack oldstack = inF.getStack().getClone();
/* 335 */       LocalVariables oldlocals = inF.getLocals().getClone();
/*     */       try {
/* 337 */         inF.getStack().merge(inFrame.getStack());
/* 338 */         inF.getLocals().merge(inFrame.getLocals());
/* 339 */       } catch (StructuralCodeConstraintException sce) {
/* 340 */         extendMessageWithFlow(sce);
/* 341 */         throw sce;
/*     */       } 
/* 343 */       return (!oldstack.equals(inF.getStack()) || !oldlocals.equals(inF.getLocals()));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void setTag(int tag) {
/* 349 */       this.TAG = tag;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String toString() {
/* 360 */       return getInstruction().toString(false) + "\t[InstructionContext]";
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
/*     */ 
/*     */   
/* 375 */   private final Map<InstructionHandle, InstructionContext> instructionContexts = new HashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ControlFlowGraph(MethodGen methodGen) {
/* 383 */     this(methodGen, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ControlFlowGraph(MethodGen methodGen, boolean enableJustIceCheck) {
/* 394 */     this.subroutines = new Subroutines(methodGen, enableJustIceCheck);
/* 395 */     this.exceptionhandlers = new ExceptionHandlers(methodGen);
/*     */     
/* 397 */     InstructionHandle[] instructionhandles = methodGen.getInstructionList().getInstructionHandles();
/* 398 */     for (InstructionHandle instructionhandle : instructionhandles) {
/* 399 */       this.instructionContexts.put(instructionhandle, new InstructionContextImpl(instructionhandle));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InstructionContext contextOf(InstructionHandle inst) {
/* 409 */     InstructionContext ic = this.instructionContexts.get(inst);
/* 410 */     if (ic == null) {
/* 411 */       throw new AssertionViolatedException("InstructionContext requested for an InstructionHandle that's not known!");
/*     */     }
/* 413 */     return ic;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InstructionContext[] contextsOf(InstructionHandle[] insts) {
/* 420 */     InstructionContext[] ret = new InstructionContext[insts.length];
/* 421 */     Arrays.setAll(ret, i -> contextOf(insts[i]));
/* 422 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InstructionContext[] getInstructionContexts() {
/* 430 */     InstructionContext[] ret = new InstructionContext[this.instructionContexts.size()];
/* 431 */     return (InstructionContext[])this.instructionContexts.values().toArray((Object[])ret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDead(InstructionHandle i) {
/* 439 */     return (this.subroutines.subroutineOf(i) == null);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\structurals\ControlFlowGraph.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */