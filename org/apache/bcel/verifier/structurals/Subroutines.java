/*     */ package org.apache.bcel.verifier.structurals;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import org.apache.bcel.generic.ASTORE;
/*     */ import org.apache.bcel.generic.BranchInstruction;
/*     */ import org.apache.bcel.generic.CodeExceptionGen;
/*     */ import org.apache.bcel.generic.GotoInstruction;
/*     */ import org.apache.bcel.generic.IndexedInstruction;
/*     */ import org.apache.bcel.generic.Instruction;
/*     */ import org.apache.bcel.generic.InstructionHandle;
/*     */ import org.apache.bcel.generic.JsrInstruction;
/*     */ import org.apache.bcel.generic.LocalVariableInstruction;
/*     */ import org.apache.bcel.generic.MethodGen;
/*     */ import org.apache.bcel.generic.RET;
/*     */ import org.apache.bcel.generic.Select;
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
/*     */ public class Subroutines
/*     */ {
/*     */   private enum ColourConstants
/*     */   {
/*  61 */     WHITE, GRAY, BLACK;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private class SubroutineImpl
/*     */     implements Subroutine
/*     */   {
/*     */     private static final int UNSET = -1;
/*     */ 
/*     */ 
/*     */     
/*  74 */     private final SubroutineImpl[] EMPTY_ARRAY = new SubroutineImpl[0];
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  80 */     private int localVariable = -1;
/*     */ 
/*     */     
/*  83 */     private final Set<InstructionHandle> instructions = new HashSet<>();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     private final Set<InstructionHandle> theJSRs = new HashSet<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private InstructionHandle theRET;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private void _getRecursivelyAccessedLocalsIndicesHelper(Set<Integer> set, Subroutine[] subs) {
/* 107 */       for (Subroutine sub : subs) {
/* 108 */         int[] lvs = sub.getAccessedLocalsIndices();
/* 109 */         for (int lv : lvs) {
/* 110 */           set.add(Integer.valueOf(lv));
/*     */         }
/* 112 */         if ((sub.subSubs()).length != 0) {
/* 113 */           _getRecursivelyAccessedLocalsIndicesHelper(set, sub.subSubs());
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void addEnteringJsrInstruction(InstructionHandle jsrInst) {
/* 122 */       if (jsrInst == null || !(jsrInst.getInstruction() instanceof JsrInstruction)) {
/* 123 */         throw new AssertionViolatedException("Expecting JsrInstruction InstructionHandle.");
/*     */       }
/* 125 */       if (this.localVariable == -1) {
/* 126 */         throw new AssertionViolatedException("Set the localVariable first!");
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 131 */       if (this.localVariable != ((ASTORE)((JsrInstruction)jsrInst.getInstruction()).getTarget().getInstruction()).getIndex()) {
/* 132 */         throw new AssertionViolatedException("Setting a wrong JsrInstruction.");
/*     */       }
/* 134 */       this.theJSRs.add(jsrInst);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void addInstruction(InstructionHandle ih) {
/* 143 */       if (this.theRET != null) {
/* 144 */         throw new AssertionViolatedException("All instructions must have been added before invoking setLeavingRET().");
/*     */       }
/* 146 */       this.instructions.add(ih);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean contains(InstructionHandle inst) {
/* 154 */       return this.instructions.contains(inst);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int[] getAccessedLocalsIndices() {
/* 163 */       Set<Integer> acc = new HashSet<>();
/* 164 */       if (this.theRET == null && this != Subroutines.this.getTopLevel()) {
/* 165 */         throw new AssertionViolatedException("This subroutine object must be built up completely before calculating accessed locals.");
/*     */       }
/*     */       
/* 168 */       for (InstructionHandle ih : this.instructions) {
/*     */         
/* 170 */         if (ih.getInstruction() instanceof LocalVariableInstruction || ih.getInstruction() instanceof RET) {
/* 171 */           int idx = ((IndexedInstruction)ih.getInstruction()).getIndex();
/* 172 */           acc.add(Integer.valueOf(idx));
/*     */ 
/*     */ 
/*     */           
/*     */           try {
/* 177 */             if (ih.getInstruction() instanceof LocalVariableInstruction) {
/* 178 */               int s = ((LocalVariableInstruction)ih.getInstruction()).getType(null).getSize();
/* 179 */               if (s == 2) {
/* 180 */                 acc.add(Integer.valueOf(idx + 1));
/*     */               }
/*     */             } 
/* 183 */           } catch (RuntimeException re) {
/* 184 */             throw new AssertionViolatedException("BCEL did not like NULL as a ConstantPoolGen object.", re);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 191 */       int[] ret = new int[acc.size()];
/* 192 */       int j = -1;
/* 193 */       for (Integer accessedLocal : acc) {
/* 194 */         j++;
/* 195 */         ret[j] = accessedLocal.intValue();
/*     */       } 
/* 197 */       return ret;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public InstructionHandle[] getEnteringJsrInstructions() {
/* 206 */       if (this == Subroutines.this.getTopLevel()) {
/* 207 */         throw new AssertionViolatedException("getLeavingRET() called on top level pseudo-subroutine.");
/*     */       }
/* 209 */       return this.theJSRs.<InstructionHandle>toArray(InstructionHandle.EMPTY_ARRAY);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public InstructionHandle[] getInstructions() {
/* 217 */       return this.instructions.<InstructionHandle>toArray(InstructionHandle.EMPTY_ARRAY);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public InstructionHandle getLeavingRET() {
/* 225 */       if (this == Subroutines.this.getTopLevel()) {
/* 226 */         throw new AssertionViolatedException("getLeavingRET() called on top level pseudo-subroutine.");
/*     */       }
/* 228 */       return this.theRET;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public int[] getRecursivelyAccessedLocalsIndices() {
/* 234 */       Set<Integer> s = new HashSet<>();
/* 235 */       int[] lvs = getAccessedLocalsIndices();
/* 236 */       for (int lv : lvs) {
/* 237 */         s.add(Integer.valueOf(lv));
/*     */       }
/* 239 */       _getRecursivelyAccessedLocalsIndicesHelper(s, subSubs());
/* 240 */       int[] ret = new int[s.size()];
/* 241 */       int j = -1;
/* 242 */       for (Integer index : s) {
/* 243 */         j++;
/* 244 */         ret[j] = index.intValue();
/*     */       } 
/* 246 */       return ret;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void setLeavingRET() {
/* 254 */       if (this.localVariable == -1) {
/* 255 */         throw new AssertionViolatedException("setLeavingRET() called for top-level 'subroutine' or forgot to set local variable first.");
/*     */       }
/* 257 */       InstructionHandle ret = null;
/* 258 */       for (InstructionHandle actual : this.instructions) {
/* 259 */         if (actual.getInstruction() instanceof RET) {
/* 260 */           if (ret != null) {
/* 261 */             throw new StructuralCodeConstraintException("Subroutine with more then one RET detected: '" + ret + "' and '" + actual + "'.");
/*     */           }
/* 263 */           ret = actual;
/*     */         } 
/*     */       } 
/* 266 */       if (ret == null) {
/* 267 */         throw new StructuralCodeConstraintException("Subroutine without a RET detected.");
/*     */       }
/* 269 */       if (((RET)ret.getInstruction()).getIndex() != this.localVariable) {
/* 270 */         throw new StructuralCodeConstraintException("Subroutine uses '" + ret + "' which does not match the correct local variable '" + this.localVariable + "'.");
/*     */       }
/*     */       
/* 273 */       this.theRET = ret;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void setLocalVariable(int i) {
/* 281 */       if (this.localVariable != -1) {
/* 282 */         throw new AssertionViolatedException("localVariable set twice.");
/*     */       }
/* 284 */       this.localVariable = i;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Subroutine[] subSubs() {
/* 292 */       Set<Subroutine> h = new HashSet<>();
/*     */       
/* 294 */       for (InstructionHandle ih : this.instructions) {
/* 295 */         Instruction inst = ih.getInstruction();
/* 296 */         if (inst instanceof JsrInstruction) {
/* 297 */           InstructionHandle targ = ((JsrInstruction)inst).getTarget();
/* 298 */           h.add(Subroutines.this.getSubroutine(targ));
/*     */         } 
/*     */       } 
/* 301 */       return h.<Subroutine>toArray((Subroutine[])this.EMPTY_ARRAY);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String toString() {
/* 310 */       StringBuilder ret = new StringBuilder();
/* 311 */       ret.append("Subroutine: Local variable is '").append(this.localVariable);
/* 312 */       ret.append("', JSRs are '").append(this.theJSRs);
/* 313 */       ret.append("', RET is '").append(this.theRET);
/* 314 */       ret.append("', Instructions: '").append(this.instructions).append("'.");
/*     */       
/* 316 */       ret.append(" Accessed local variable slots: '");
/* 317 */       int[] alv = getAccessedLocalsIndices();
/* 318 */       for (int element : alv) {
/* 319 */         ret.append(element);
/* 320 */         ret.append(" ");
/*     */       } 
/* 322 */       ret.append("'.");
/*     */       
/* 324 */       ret.append(" Recursively (via subsub...routines) accessed local variable slots: '");
/* 325 */       alv = getRecursivelyAccessedLocalsIndices();
/* 326 */       for (int element : alv) {
/* 327 */         ret.append(element);
/* 328 */         ret.append(" ");
/*     */       } 
/* 330 */       ret.append("'.");
/*     */       
/* 332 */       return ret.toString();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static InstructionHandle[] getSuccessors(InstructionHandle instruction) {
/* 343 */     InstructionHandle[] single = new InstructionHandle[1];
/*     */     
/* 345 */     Instruction inst = instruction.getInstruction();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 350 */     if (inst instanceof RET || inst instanceof org.apache.bcel.generic.ReturnInstruction || inst instanceof org.apache.bcel.generic.ATHROW) {
/* 351 */       return InstructionHandle.EMPTY_ARRAY;
/*     */     }
/*     */ 
/*     */     
/* 355 */     if (inst instanceof JsrInstruction) {
/* 356 */       single[0] = instruction.getNext();
/* 357 */       return single;
/*     */     } 
/*     */     
/* 360 */     if (inst instanceof GotoInstruction) {
/* 361 */       single[0] = ((GotoInstruction)inst).getTarget();
/* 362 */       return single;
/*     */     } 
/*     */     
/* 365 */     if (inst instanceof BranchInstruction) {
/* 366 */       if (inst instanceof Select) {
/*     */ 
/*     */         
/* 369 */         InstructionHandle[] matchTargets = ((Select)inst).getTargets();
/* 370 */         InstructionHandle[] ret = new InstructionHandle[matchTargets.length + 1];
/* 371 */         ret[0] = ((Select)inst).getTarget();
/* 372 */         System.arraycopy(matchTargets, 0, ret, 1, matchTargets.length);
/* 373 */         return ret;
/*     */       } 
/* 375 */       InstructionHandle[] pair = new InstructionHandle[2];
/* 376 */       pair[0] = instruction.getNext();
/* 377 */       pair[1] = ((BranchInstruction)inst).getTarget();
/* 378 */       return pair;
/*     */     } 
/*     */ 
/*     */     
/* 382 */     single[0] = instruction.getNext();
/* 383 */     return single;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 390 */   private final Map<InstructionHandle, Subroutine> subroutines = new HashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Subroutine TOPLEVEL;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Subroutines(MethodGen mg) {
/* 407 */     this(mg, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Subroutines(MethodGen mg, boolean enableJustIceCheck) {
/* 418 */     InstructionHandle[] all = mg.getInstructionList().getInstructionHandles();
/* 419 */     CodeExceptionGen[] handlers = mg.getExceptionHandlers();
/*     */ 
/*     */     
/* 422 */     this.TOPLEVEL = new SubroutineImpl();
/*     */ 
/*     */     
/* 425 */     Set<InstructionHandle> subLeaders = new HashSet<>();
/* 426 */     for (InstructionHandle element : all) {
/* 427 */       Instruction inst = element.getInstruction();
/* 428 */       if (inst instanceof JsrInstruction) {
/* 429 */         subLeaders.add(((JsrInstruction)inst).getTarget());
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 434 */     for (InstructionHandle astore : subLeaders) {
/* 435 */       SubroutineImpl sr = new SubroutineImpl();
/* 436 */       sr.setLocalVariable(((ASTORE)astore.getInstruction()).getIndex());
/* 437 */       this.subroutines.put(astore, sr);
/*     */     } 
/*     */ 
/*     */     
/* 441 */     this.subroutines.put(all[0], this.TOPLEVEL);
/* 442 */     subLeaders.add(all[0]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 449 */     for (InstructionHandle element : all) {
/* 450 */       Instruction inst = element.getInstruction();
/* 451 */       if (inst instanceof JsrInstruction) {
/* 452 */         InstructionHandle leader = ((JsrInstruction)inst).getTarget();
/* 453 */         ((SubroutineImpl)getSubroutine(leader)).addEnteringJsrInstruction(element);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 460 */     Set<InstructionHandle> instructionsAssigned = new HashSet<>();
/*     */ 
/*     */     
/* 463 */     Map<InstructionHandle, ColourConstants> colors = new HashMap<>();
/*     */     
/* 465 */     List<InstructionHandle> qList = new ArrayList<>();
/* 466 */     for (InstructionHandle actual : subLeaders) {
/*     */ 
/*     */       
/* 469 */       for (InstructionHandle element : all) {
/* 470 */         colors.put(element, ColourConstants.WHITE);
/*     */       }
/* 472 */       colors.put(actual, ColourConstants.GRAY);
/*     */ 
/*     */       
/* 475 */       qList.clear();
/* 476 */       qList.add(actual);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 482 */       if (actual == all[0]) {
/* 483 */         for (CodeExceptionGen handler : handlers) {
/* 484 */           colors.put(handler.getHandlerPC(), ColourConstants.GRAY);
/* 485 */           qList.add(handler.getHandlerPC());
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 491 */       while (!qList.isEmpty()) {
/* 492 */         InstructionHandle u = qList.remove(0);
/* 493 */         InstructionHandle[] successors = getSuccessors(u);
/* 494 */         for (InstructionHandle successor : successors) {
/* 495 */           if (colors.get(successor) == ColourConstants.WHITE) {
/* 496 */             colors.put(successor, ColourConstants.GRAY);
/* 497 */             qList.add(successor);
/*     */           } 
/*     */         } 
/* 500 */         colors.put(u, ColourConstants.BLACK);
/*     */       } 
/*     */       
/* 503 */       for (InstructionHandle element : all) {
/* 504 */         if (colors.get(element) == ColourConstants.BLACK) {
/* 505 */           ((SubroutineImpl)((actual == all[0]) ? (SubroutineImpl)getTopLevel() : (SubroutineImpl)getSubroutine(actual))).addInstruction(element);
/* 506 */           if (instructionsAssigned.contains(element)) {
/* 507 */             throw new StructuralCodeConstraintException("Instruction '" + element + "' is part of more than one subroutine (or of the top level and a subroutine).");
/*     */           }
/*     */           
/* 510 */           instructionsAssigned.add(element);
/*     */         } 
/*     */       } 
/* 513 */       if (actual != all[0]) {
/* 514 */         ((SubroutineImpl)getSubroutine(actual)).setLeavingRET();
/*     */       }
/*     */     } 
/*     */     
/* 518 */     if (enableJustIceCheck)
/*     */     {
/*     */       
/* 521 */       for (CodeExceptionGen handler : handlers) {
/* 522 */         InstructionHandle _protected = handler.getStartPC();
/* 523 */         while (_protected != handler.getEndPC().getNext()) {
/*     */           
/* 525 */           for (Subroutine sub : this.subroutines.values()) {
/* 526 */             if (sub != this.subroutines.get(all[0]) && sub.contains(_protected)) {
/* 527 */               throw new StructuralCodeConstraintException("Subroutine instruction '" + _protected + "' is protected by an exception handler, '" + handler + "'. This is forbidden by the JustIce verifier due to its clear definition of subroutines.");
/*     */             }
/*     */           } 
/*     */           
/* 531 */           _protected = _protected.getNext();
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 542 */     noRecursiveCalls(getTopLevel(), new HashSet<>());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Subroutine getSubroutine(InstructionHandle leader) {
/* 553 */     Subroutine ret = this.subroutines.get(leader);
/*     */     
/* 555 */     if (ret == null) {
/* 556 */       throw new AssertionViolatedException("Subroutine requested for an InstructionHandle that is not a leader of a subroutine.");
/*     */     }
/*     */     
/* 559 */     if (ret == this.TOPLEVEL) {
/* 560 */       throw new AssertionViolatedException("TOPLEVEL special subroutine requested; use getTopLevel().");
/*     */     }
/*     */     
/* 563 */     return ret;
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
/*     */   public Subroutine getTopLevel() {
/* 575 */     return this.TOPLEVEL;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void noRecursiveCalls(Subroutine sub, Set<Integer> set) {
/* 586 */     Subroutine[] subs = sub.subSubs();
/*     */     
/* 588 */     for (Subroutine sub2 : subs) {
/* 589 */       int index = ((RET)sub2.getLeavingRET().getInstruction()).getIndex();
/*     */       
/* 591 */       if (!set.add(Integer.valueOf(index))) {
/*     */         
/* 593 */         SubroutineImpl si = (SubroutineImpl)sub2;
/* 594 */         throw new StructuralCodeConstraintException("Subroutine with local variable '" + si.localVariable + "', JSRs '" + si.theJSRs + "', RET '" + si
/* 595 */             .theRET + "' is called by a subroutine which uses the same local variable index as itself; maybe even a recursive call? JustIce's clean definition of a subroutine forbids both.");
/*     */       } 
/*     */ 
/*     */       
/* 599 */       noRecursiveCalls(sub2, set);
/*     */       
/* 601 */       set.remove(Integer.valueOf(index));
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
/*     */   public Subroutine subroutineOf(InstructionHandle any) {
/* 614 */     for (Subroutine s : this.subroutines.values()) {
/* 615 */       if (s.contains(any)) {
/* 616 */         return s;
/*     */       }
/*     */     } 
/* 619 */     System.err.println("DEBUG: Please verify '" + any.toString(true) + "' lies in dead code.");
/* 620 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 629 */     return "---\n" + this.subroutines + "\n---\n";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\structurals\Subroutines.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */