/*     */ package org.luaj.vm2.lib;
/*     */ 
/*     */ import org.luaj.vm2.LuaClosure;
/*     */ import org.luaj.vm2.LuaFunction;
/*     */ import org.luaj.vm2.LuaValue;
/*     */ import org.luaj.vm2.Prototype;
/*     */ import org.luaj.vm2.Varargs;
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
/*     */ public class CallStack
/*     */ {
/* 576 */   static final DebugLib.CallFrame[] EMPTY = new DebugLib.CallFrame[0];
/* 577 */   DebugLib.CallFrame[] frame = EMPTY;
/* 578 */   int calls = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   synchronized int currentline() {
/* 583 */     return (this.calls > 0) ? this.frame[this.calls - 1].currentline() : -1;
/*     */   }
/*     */   
/*     */   private synchronized DebugLib.CallFrame pushcall() {
/* 587 */     if (this.calls >= this.frame.length) {
/* 588 */       int n = Math.max(4, this.frame.length * 3 / 2);
/* 589 */       DebugLib.CallFrame[] f = new DebugLib.CallFrame[n];
/* 590 */       System.arraycopy(this.frame, 0, f, 0, this.frame.length); int i;
/* 591 */       for (i = this.frame.length; i < n; i++)
/* 592 */         f[i] = new DebugLib.CallFrame(); 
/* 593 */       this.frame = f;
/* 594 */       for (i = 1; i < n; i++)
/* 595 */         (f[i]).previous = f[i - 1]; 
/*     */     } 
/* 597 */     return this.frame[this.calls++];
/*     */   }
/*     */   
/*     */   final synchronized void onCall(LuaFunction function) {
/* 601 */     pushcall().set(function);
/*     */   }
/*     */   
/*     */   final synchronized void onCall(LuaClosure function, Varargs varargs, LuaValue[] stack) {
/* 605 */     pushcall().set(function, varargs, stack);
/*     */   }
/*     */   
/*     */   final synchronized void onReturn() {
/* 609 */     if (this.calls > 0)
/* 610 */       this.frame[--this.calls].reset(); 
/*     */   }
/*     */   
/*     */   final synchronized void onInstruction(int pc, Varargs v, int top) {
/* 614 */     if (this.calls > 0) {
/* 615 */       this.frame[this.calls - 1].instr(pc, v, top);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   synchronized String traceback(int level) {
/* 625 */     StringBuffer sb = new StringBuffer();
/* 626 */     sb.append("stack traceback:"); DebugLib.CallFrame c;
/* 627 */     while ((c = getCallFrame(level++)) != null) {
/* 628 */       sb.append("\n\t");
/* 629 */       sb.append(c.shortsource());
/* 630 */       sb.append(':');
/* 631 */       if (c.currentline() > 0)
/* 632 */         sb.append("" + c.currentline() + ":"); 
/* 633 */       sb.append(" in ");
/* 634 */       DebugLib.DebugInfo ar = auxgetinfo("n", c.f, c);
/* 635 */       if (c.linedefined() == 0) {
/* 636 */         sb.append("main chunk"); continue;
/* 637 */       }  if (ar.name != null) {
/* 638 */         sb.append("function '");
/* 639 */         sb.append(ar.name);
/* 640 */         sb.append('\''); continue;
/*     */       } 
/* 642 */       sb.append("function <");
/* 643 */       sb.append(c.shortsource());
/* 644 */       sb.append(':');
/* 645 */       sb.append(c.linedefined());
/* 646 */       sb.append('>');
/*     */     } 
/*     */     
/* 649 */     sb.append("\n\t[Java]: in ?");
/* 650 */     return sb.toString();
/*     */   }
/*     */   
/*     */   synchronized DebugLib.CallFrame getCallFrame(int level) {
/* 654 */     if (level < 1 || level > this.calls)
/* 655 */       return null; 
/* 656 */     return this.frame[this.calls - level];
/*     */   }
/*     */   
/*     */   synchronized DebugLib.CallFrame findCallFrame(LuaValue func) {
/* 660 */     for (int i = 1; i <= this.calls; i++) {
/* 661 */       if ((this.frame[this.calls - i]).f == func)
/* 662 */         return this.frame[i]; 
/* 663 */     }  return null;
/*     */   }
/*     */   
/*     */   synchronized DebugLib.DebugInfo auxgetinfo(String what, LuaFunction f, DebugLib.CallFrame ci) {
/* 667 */     DebugLib.DebugInfo ar = new DebugLib.DebugInfo();
/* 668 */     for (int i = 0, n = what.length(); i < n; i++) {
/* 669 */       switch (what.charAt(i)) {
/*     */         case 'S':
/* 671 */           ar.funcinfo(f);
/*     */           break;
/*     */         case 'l':
/* 674 */           ar.currentline = (ci != null && ci.f.isclosure()) ? ci.currentline() : -1;
/*     */           break;
/*     */         case 'u':
/* 677 */           if (f != null && f.isclosure()) {
/* 678 */             Prototype p = (f.checkclosure()).p;
/* 679 */             ar.nups = (short)p.upvalues.length;
/* 680 */             ar.nparams = (short)p.numparams;
/* 681 */             ar.isvararg = (p.is_vararg != 0); break;
/*     */           } 
/* 683 */           ar.nups = 0;
/* 684 */           ar.isvararg = true;
/* 685 */           ar.nparams = 0;
/*     */           break;
/*     */         
/*     */         case 't':
/* 689 */           ar.istailcall = false;
/*     */           break;
/*     */         
/*     */         case 'n':
/* 693 */           if (ci != null && ci.previous != null && 
/* 694 */             ci.previous.f.isclosure()) {
/* 695 */             DebugLib.NameWhat nw = DebugLib.getfuncname(ci.previous);
/* 696 */             if (nw != null) {
/* 697 */               ar.name = nw.name;
/* 698 */               ar.namewhat = nw.namewhat;
/*     */             } 
/*     */           } 
/*     */           
/* 702 */           if (ar.namewhat == null) {
/* 703 */             ar.namewhat = "";
/* 704 */             ar.name = null;
/*     */           } 
/*     */           break;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     } 
/* 716 */     return ar;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\DebugLib$CallStack.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */