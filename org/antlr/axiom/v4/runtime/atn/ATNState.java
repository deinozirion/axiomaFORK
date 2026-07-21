/*     */ package org.antlr.axiom.v4.runtime.atn;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import org.antlr.axiom.v4.runtime.misc.IntervalSet;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class ATNState
/*     */ {
/*     */   public static final int INITIAL_NUM_TRANSITIONS = 4;
/*     */   public static final int INVALID_TYPE = 0;
/*     */   public static final int BASIC = 1;
/*     */   public static final int RULE_START = 2;
/*     */   public static final int BLOCK_START = 3;
/*     */   public static final int PLUS_BLOCK_START = 4;
/*     */   public static final int STAR_BLOCK_START = 5;
/*     */   public static final int TOKEN_START = 6;
/*     */   public static final int RULE_STOP = 7;
/*     */   public static final int BLOCK_END = 8;
/*     */   public static final int STAR_LOOP_BACK = 9;
/*     */   public static final int STAR_LOOP_ENTRY = 10;
/*     */   public static final int PLUS_LOOP_BACK = 11;
/*     */   public static final int LOOP_END = 12;
/*  96 */   public static final List<String> serializationNames = Collections.unmodifiableList(Arrays.asList(new String[] { 
/*     */           "INVALID", "BASIC", "RULE_START", "BLOCK_START", "PLUS_BLOCK_START", "STAR_BLOCK_START", "TOKEN_START", "RULE_STOP", "BLOCK_END", "STAR_LOOP_BACK", 
/*     */           "STAR_LOOP_ENTRY", "PLUS_LOOP_BACK", "LOOP_END" }));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int INVALID_STATE_NUMBER = -1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 115 */   public ATN atn = null;
/*     */   
/* 117 */   public int stateNumber = -1;
/*     */ 
/*     */   
/*     */   public int ruleIndex;
/*     */   
/*     */   public boolean epsilonOnlyTransitions = false;
/*     */   
/* 124 */   protected final List<Transition> transitions = new ArrayList<>(4);
/*     */ 
/*     */   
/*     */   public IntervalSet nextTokenWithinRule;
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 131 */     return this.stateNumber;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 136 */     if (o instanceof ATNState) return (this.stateNumber == ((ATNState)o).stateNumber); 
/* 137 */     return false;
/*     */   }
/*     */   
/*     */   public boolean isNonGreedyExitState() {
/* 141 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 146 */     return String.valueOf(this.stateNumber);
/*     */   }
/*     */   
/*     */   public Transition[] getTransitions() {
/* 150 */     return this.transitions.<Transition>toArray(new Transition[this.transitions.size()]);
/*     */   }
/*     */   
/*     */   public int getNumberOfTransitions() {
/* 154 */     return this.transitions.size();
/*     */   }
/*     */   
/*     */   public void addTransition(Transition e) {
/* 158 */     addTransition(this.transitions.size(), e);
/*     */   }
/*     */   
/*     */   public void addTransition(int index, Transition e) {
/* 162 */     if (this.transitions.isEmpty()) {
/* 163 */       this.epsilonOnlyTransitions = e.isEpsilon();
/*     */     }
/* 165 */     else if (this.epsilonOnlyTransitions != e.isEpsilon()) {
/* 166 */       System.err.format(Locale.getDefault(), "ATN state %d has both epsilon and non-epsilon transitions.\n", new Object[] { Integer.valueOf(this.stateNumber) });
/* 167 */       this.epsilonOnlyTransitions = false;
/*     */     } 
/*     */     
/* 170 */     boolean alreadyPresent = false;
/* 171 */     for (Transition t : this.transitions) {
/* 172 */       if (t.target.stateNumber == e.target.stateNumber) {
/* 173 */         if (t.label() != null && e.label() != null && t.label().equals(e.label())) {
/*     */           
/* 175 */           alreadyPresent = true;
/*     */           break;
/*     */         } 
/* 178 */         if (t.isEpsilon() && e.isEpsilon()) {
/*     */           
/* 180 */           alreadyPresent = true;
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 185 */     if (!alreadyPresent)
/* 186 */       this.transitions.add(index, e); 
/*     */   }
/*     */   
/*     */   public Transition transition(int i) {
/* 190 */     return this.transitions.get(i);
/*     */   }
/*     */   public void setTransition(int i, Transition e) {
/* 193 */     this.transitions.set(i, e);
/*     */   }
/*     */   
/*     */   public Transition removeTransition(int index) {
/* 197 */     return this.transitions.remove(index);
/*     */   }
/*     */   
/*     */   public abstract int getStateType();
/*     */   
/*     */   public final boolean onlyHasEpsilonTransitions() {
/* 203 */     return this.epsilonOnlyTransitions;
/*     */   }
/*     */   public void setRuleIndex(int ruleIndex) {
/* 206 */     this.ruleIndex = ruleIndex;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\ATNState.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */