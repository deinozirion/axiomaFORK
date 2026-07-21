/*     */ package org.antlr.axiom.v4.runtime.atn;
/*     */ 
/*     */ import org.antlr.axiom.v4.runtime.CharStream;
/*     */ import org.antlr.axiom.v4.runtime.Lexer;
/*     */ import org.antlr.axiom.v4.runtime.LexerNoViableAltException;
/*     */ import org.antlr.axiom.v4.runtime.dfa.DFA;
/*     */ import org.antlr.axiom.v4.runtime.dfa.DFAState;
/*     */ import org.antlr.axiom.v4.runtime.misc.Interval;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LexerATNSimulator
/*     */   extends ATNSimulator
/*     */ {
/*     */   public static final boolean debug = false;
/*     */   public static final boolean dfa_debug = false;
/*     */   public static final int MIN_DFA_EDGE = 0;
/*     */   public static final int MAX_DFA_EDGE = 127;
/*     */   protected final Lexer recog;
/*     */   
/*     */   protected static class SimState
/*     */   {
/*  44 */     protected int index = -1;
/*  45 */     protected int line = 0;
/*  46 */     protected int charPos = -1;
/*     */     protected DFAState dfaState;
/*     */     
/*     */     protected void reset() {
/*  50 */       this.index = -1;
/*  51 */       this.line = 0;
/*  52 */       this.charPos = -1;
/*  53 */       this.dfaState = null;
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
/*  65 */   protected int startIndex = -1;
/*     */ 
/*     */   
/*  68 */   protected int line = 1;
/*     */ 
/*     */   
/*  71 */   protected int charPositionInLine = 0;
/*     */   
/*     */   public final DFA[] decisionToDFA;
/*     */   
/*  75 */   protected int mode = 0;
/*     */ 
/*     */ 
/*     */   
/*  79 */   protected final SimState prevAccept = new SimState();
/*     */   
/*  81 */   public static int match_calls = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public LexerATNSimulator(ATN atn, DFA[] decisionToDFA, PredictionContextCache sharedContextCache) {
/*  86 */     this((Lexer)null, atn, decisionToDFA, sharedContextCache);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LexerATNSimulator(Lexer recog, ATN atn, DFA[] decisionToDFA, PredictionContextCache sharedContextCache) {
/*  93 */     super(atn, sharedContextCache);
/*  94 */     this.decisionToDFA = decisionToDFA;
/*  95 */     this.recog = recog;
/*     */   }
/*     */   
/*     */   public void copyState(LexerATNSimulator simulator) {
/*  99 */     this.charPositionInLine = simulator.charPositionInLine;
/* 100 */     this.line = simulator.line;
/* 101 */     this.mode = simulator.mode;
/* 102 */     this.startIndex = simulator.startIndex;
/*     */   }
/*     */   
/*     */   public int match(CharStream input, int mode) {
/* 106 */     match_calls++;
/* 107 */     this.mode = mode;
/* 108 */     int mark = input.mark();
/*     */     try {
/* 110 */       this.startIndex = input.index();
/* 111 */       this.prevAccept.reset();
/* 112 */       DFA dfa = this.decisionToDFA[mode];
/* 113 */       if (dfa.s0 == null) {
/* 114 */         return matchATN(input);
/*     */       }
/*     */       
/* 117 */       return execATN(input, dfa.s0);
/*     */     }
/*     */     finally {
/*     */       
/* 121 */       input.release(mark);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/* 127 */     this.prevAccept.reset();
/* 128 */     this.startIndex = -1;
/* 129 */     this.line = 1;
/* 130 */     this.charPositionInLine = 0;
/* 131 */     this.mode = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearDFA() {
/* 136 */     for (int d = 0; d < this.decisionToDFA.length; d++) {
/* 137 */       this.decisionToDFA[d] = new DFA(this.atn.getDecisionState(d), d);
/*     */     }
/*     */   }
/*     */   
/*     */   protected int matchATN(CharStream input) {
/* 142 */     ATNState startState = this.atn.modeToStartState.get(this.mode);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 148 */     int old_mode = this.mode;
/*     */     
/* 150 */     ATNConfigSet s0_closure = computeStartState(input, startState);
/* 151 */     boolean suppressEdge = s0_closure.hasSemanticContext;
/* 152 */     s0_closure.hasSemanticContext = false;
/*     */     
/* 154 */     DFAState next = addDFAState(s0_closure);
/* 155 */     if (!suppressEdge) {
/* 156 */       (this.decisionToDFA[this.mode]).s0 = next;
/*     */     }
/*     */     
/* 159 */     int predict = execATN(input, next);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 165 */     return predict;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int execATN(CharStream input, DFAState ds0) {
/* 174 */     if (ds0.isAcceptState)
/*     */     {
/* 176 */       captureSimState(this.prevAccept, input, ds0);
/*     */     }
/*     */     
/* 179 */     int t = input.LA(1);
/*     */     
/* 181 */     DFAState s = ds0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     while (true) {
/* 205 */       DFAState target = getExistingTargetState(s, t);
/* 206 */       if (target == null) {
/* 207 */         target = computeTargetState(input, s, t);
/*     */       }
/*     */       
/* 210 */       if (target == ERROR) {
/*     */         break;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 218 */       if (t != -1) {
/* 219 */         consume(input);
/*     */       }
/*     */       
/* 222 */       if (target.isAcceptState) {
/* 223 */         captureSimState(this.prevAccept, input, target);
/* 224 */         if (t == -1) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */       
/* 229 */       t = input.LA(1);
/* 230 */       s = target;
/*     */     } 
/*     */     
/* 233 */     return failOrAccept(this.prevAccept, input, s.configs, t);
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
/*     */   protected DFAState getExistingTargetState(DFAState s, int t) {
/* 249 */     if (s.edges == null || t < 0 || t > 127) {
/* 250 */       return null;
/*     */     }
/*     */     
/* 253 */     DFAState target = s.edges[t - 0];
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 259 */     return target;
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
/*     */   protected DFAState computeTargetState(CharStream input, DFAState s, int t) {
/* 276 */     ATNConfigSet reach = new OrderedATNConfigSet();
/*     */ 
/*     */ 
/*     */     
/* 280 */     getReachableConfigSet(input, s.configs, reach, t);
/*     */     
/* 282 */     if (reach.isEmpty()) {
/* 283 */       if (!reach.hasSemanticContext)
/*     */       {
/*     */         
/* 286 */         addDFAEdge(s, t, ERROR);
/*     */       }
/*     */ 
/*     */       
/* 290 */       return ERROR;
/*     */     } 
/*     */ 
/*     */     
/* 294 */     return addDFAEdge(s, t, reach);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int failOrAccept(SimState prevAccept, CharStream input, ATNConfigSet reach, int t) {
/* 300 */     if (prevAccept.dfaState != null) {
/* 301 */       LexerActionExecutor lexerActionExecutor = prevAccept.dfaState.lexerActionExecutor;
/* 302 */       accept(input, lexerActionExecutor, this.startIndex, prevAccept.index, prevAccept.line, prevAccept.charPos);
/*     */       
/* 304 */       return prevAccept.dfaState.prediction;
/*     */     } 
/*     */ 
/*     */     
/* 308 */     if (t == -1 && input.index() == this.startIndex) {
/* 309 */       return -1;
/*     */     }
/*     */     
/* 312 */     throw new LexerNoViableAltException(this.recog, input, this.startIndex, reach);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void getReachableConfigSet(CharStream input, ATNConfigSet closure, ATNConfigSet reach, int t) {
/* 323 */     int skipAlt = 0;
/* 324 */     for (ATNConfig c : closure) {
/* 325 */       boolean currentAltReachedAcceptState = (c.alt == skipAlt);
/* 326 */       if (currentAltReachedAcceptState && ((LexerATNConfig)c).hasPassedThroughNonGreedyDecision()) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 334 */       int n = c.state.getNumberOfTransitions();
/* 335 */       for (int ti = 0; ti < n; ti++) {
/* 336 */         Transition trans = c.state.transition(ti);
/* 337 */         ATNState target = getReachableTarget(trans, t);
/* 338 */         if (target != null) {
/* 339 */           LexerActionExecutor lexerActionExecutor = ((LexerATNConfig)c).getLexerActionExecutor();
/* 340 */           if (lexerActionExecutor != null) {
/* 341 */             lexerActionExecutor = lexerActionExecutor.fixOffsetBeforeMatch(input.index() - this.startIndex);
/*     */           }
/*     */           
/* 344 */           boolean treatEofAsEpsilon = (t == -1);
/* 345 */           if (closure(input, new LexerATNConfig((LexerATNConfig)c, target, lexerActionExecutor), reach, currentAltReachedAcceptState, true, treatEofAsEpsilon)) {
/*     */ 
/*     */             
/* 348 */             skipAlt = c.alt;
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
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
/*     */   protected void accept(CharStream input, LexerActionExecutor lexerActionExecutor, int startIndex, int index, int line, int charPos) {
/* 364 */     input.seek(index);
/* 365 */     this.line = line;
/* 366 */     this.charPositionInLine = charPos;
/*     */     
/* 368 */     if (lexerActionExecutor != null && this.recog != null) {
/* 369 */       lexerActionExecutor.execute(this.recog, input, startIndex);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected ATNState getReachableTarget(Transition trans, int t) {
/* 375 */     if (trans.matches(t, 0, 1114111)) {
/* 376 */       return trans.target;
/*     */     }
/*     */     
/* 379 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ATNConfigSet computeStartState(CharStream input, ATNState p) {
/* 386 */     PredictionContext initialContext = PredictionContext.EMPTY;
/* 387 */     ATNConfigSet configs = new OrderedATNConfigSet();
/* 388 */     for (int i = 0; i < p.getNumberOfTransitions(); i++) {
/* 389 */       ATNState target = (p.transition(i)).target;
/* 390 */       LexerATNConfig c = new LexerATNConfig(target, i + 1, initialContext);
/* 391 */       closure(input, c, configs, false, false, false);
/*     */     } 
/* 393 */     return configs;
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
/*     */   protected boolean closure(CharStream input, LexerATNConfig config, ATNConfigSet configs, boolean currentAltReachedAcceptState, boolean speculative, boolean treatEofAsEpsilon) {
/* 411 */     if (config.state instanceof RuleStopState) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 421 */       if (config.context == null || config.context.hasEmptyPath()) {
/* 422 */         if (config.context == null || config.context.isEmpty()) {
/* 423 */           configs.add(config);
/* 424 */           return true;
/*     */         } 
/*     */         
/* 427 */         configs.add(new LexerATNConfig(config, config.state, PredictionContext.EMPTY));
/* 428 */         currentAltReachedAcceptState = true;
/*     */       } 
/*     */ 
/*     */       
/* 432 */       if (config.context != null && !config.context.isEmpty()) {
/* 433 */         for (int j = 0; j < config.context.size(); j++) {
/* 434 */           if (config.context.getReturnState(j) != Integer.MAX_VALUE) {
/* 435 */             PredictionContext newContext = config.context.getParent(j);
/* 436 */             ATNState returnState = this.atn.states.get(config.context.getReturnState(j));
/* 437 */             LexerATNConfig c = new LexerATNConfig(config, returnState, newContext);
/* 438 */             currentAltReachedAcceptState = closure(input, c, configs, currentAltReachedAcceptState, speculative, treatEofAsEpsilon);
/*     */           } 
/*     */         } 
/*     */       }
/*     */       
/* 443 */       return currentAltReachedAcceptState;
/*     */     } 
/*     */ 
/*     */     
/* 447 */     if (!config.state.onlyHasEpsilonTransitions() && (
/* 448 */       !currentAltReachedAcceptState || !config.hasPassedThroughNonGreedyDecision())) {
/* 449 */       configs.add(config);
/*     */     }
/*     */ 
/*     */     
/* 453 */     ATNState p = config.state;
/* 454 */     for (int i = 0; i < p.getNumberOfTransitions(); i++) {
/* 455 */       Transition t = p.transition(i);
/* 456 */       LexerATNConfig c = getEpsilonTarget(input, config, t, configs, speculative, treatEofAsEpsilon);
/* 457 */       if (c != null) {
/* 458 */         currentAltReachedAcceptState = closure(input, c, configs, currentAltReachedAcceptState, speculative, treatEofAsEpsilon);
/*     */       }
/*     */     } 
/*     */     
/* 462 */     return currentAltReachedAcceptState;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected LexerATNConfig getEpsilonTarget(CharStream input, LexerATNConfig config, Transition t, ATNConfigSet configs, boolean speculative, boolean treatEofAsEpsilon) {
/*     */     RuleTransition ruleTransition;
/*     */     PredictionContext newContext;
/*     */     PredicateTransition pt;
/* 474 */     LexerATNConfig c = null;
/* 475 */     switch (t.getSerializationType()) {
/*     */       case 3:
/* 477 */         ruleTransition = (RuleTransition)t;
/*     */         
/* 479 */         newContext = SingletonPredictionContext.create(config.context, ruleTransition.followState.stateNumber);
/* 480 */         c = new LexerATNConfig(config, t.target, newContext);
/*     */         break;
/*     */       
/*     */       case 10:
/* 484 */         throw new UnsupportedOperationException("Precedence predicates are not supported in lexers.");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       case 4:
/* 505 */         pt = (PredicateTransition)t;
/*     */ 
/*     */ 
/*     */         
/* 509 */         configs.hasSemanticContext = true;
/* 510 */         if (evaluatePredicate(input, pt.ruleIndex, pt.predIndex, speculative)) {
/* 511 */           c = new LexerATNConfig(config, t.target);
/*     */         }
/*     */         break;
/*     */       
/*     */       case 6:
/* 516 */         if (config.context == null || config.context.hasEmptyPath()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 529 */           LexerActionExecutor lexerActionExecutor = LexerActionExecutor.append(config.getLexerActionExecutor(), this.atn.lexerActions[((ActionTransition)t).actionIndex]);
/* 530 */           c = new LexerATNConfig(config, t.target, lexerActionExecutor);
/*     */           
/*     */           break;
/*     */         } 
/*     */         
/* 535 */         c = new LexerATNConfig(config, t.target);
/*     */         break;
/*     */ 
/*     */       
/*     */       case 1:
/* 540 */         c = new LexerATNConfig(config, t.target);
/*     */         break;
/*     */       
/*     */       case 2:
/*     */       case 5:
/*     */       case 7:
/* 546 */         if (treatEofAsEpsilon && 
/* 547 */           t.matches(-1, 0, 1114111)) {
/* 548 */           c = new LexerATNConfig(config, t.target);
/*     */         }
/*     */         break;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 556 */     return c;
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
/*     */   
/*     */   protected boolean evaluatePredicate(CharStream input, int ruleIndex, int predIndex, boolean speculative) {
/* 582 */     if (this.recog == null) {
/* 583 */       return true;
/*     */     }
/*     */     
/* 586 */     if (!speculative) {
/* 587 */       return this.recog.sempred(null, ruleIndex, predIndex);
/*     */     }
/*     */     
/* 590 */     int savedCharPositionInLine = this.charPositionInLine;
/* 591 */     int savedLine = this.line;
/* 592 */     int index = input.index();
/* 593 */     int marker = input.mark();
/*     */     try {
/* 595 */       consume(input);
/* 596 */       return this.recog.sempred(null, ruleIndex, predIndex);
/*     */     } finally {
/*     */       
/* 599 */       this.charPositionInLine = savedCharPositionInLine;
/* 600 */       this.line = savedLine;
/* 601 */       input.seek(index);
/* 602 */       input.release(marker);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void captureSimState(SimState settings, CharStream input, DFAState dfaState) {
/* 610 */     settings.index = input.index();
/* 611 */     settings.line = this.line;
/* 612 */     settings.charPos = this.charPositionInLine;
/* 613 */     settings.dfaState = dfaState;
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
/*     */   protected DFAState addDFAEdge(DFAState from, int t, ATNConfigSet q) {
/* 632 */     boolean suppressEdge = q.hasSemanticContext;
/* 633 */     q.hasSemanticContext = false;
/*     */ 
/*     */     
/* 636 */     DFAState to = addDFAState(q);
/*     */     
/* 638 */     if (suppressEdge) {
/* 639 */       return to;
/*     */     }
/*     */     
/* 642 */     addDFAEdge(from, t, to);
/* 643 */     return to;
/*     */   }
/*     */   
/*     */   protected void addDFAEdge(DFAState p, int t, DFAState q) {
/* 647 */     if (t < 0 || t > 127) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 656 */     synchronized (p) {
/* 657 */       if (p.edges == null)
/*     */       {
/* 659 */         p.edges = new DFAState[128];
/*     */       }
/* 661 */       p.edges[t - 0] = q;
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
/*     */   protected DFAState addDFAState(ATNConfigSet configs) {
/* 675 */     assert !configs.hasSemanticContext;
/*     */     
/* 677 */     DFAState proposed = new DFAState(configs);
/* 678 */     ATNConfig firstConfigWithRuleStopState = null;
/* 679 */     for (ATNConfig c : configs) {
/* 680 */       if (c.state instanceof RuleStopState) {
/* 681 */         firstConfigWithRuleStopState = c;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 686 */     if (firstConfigWithRuleStopState != null) {
/* 687 */       proposed.isAcceptState = true;
/* 688 */       proposed.lexerActionExecutor = ((LexerATNConfig)firstConfigWithRuleStopState).getLexerActionExecutor();
/* 689 */       proposed.prediction = this.atn.ruleToTokenType[firstConfigWithRuleStopState.state.ruleIndex];
/*     */     } 
/*     */     
/* 692 */     DFA dfa = this.decisionToDFA[this.mode];
/* 693 */     synchronized (dfa.states) {
/* 694 */       DFAState existing = (DFAState)dfa.states.get(proposed);
/* 695 */       if (existing != null) return existing;
/*     */       
/* 697 */       DFAState newState = proposed;
/*     */       
/* 699 */       newState.stateNumber = dfa.states.size();
/* 700 */       configs.setReadonly(true);
/* 701 */       newState.configs = configs;
/* 702 */       dfa.states.put(newState, newState);
/* 703 */       return newState;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final DFA getDFA(int mode) {
/* 709 */     return this.decisionToDFA[mode];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getText(CharStream input) {
/* 717 */     return input.getText(Interval.of(this.startIndex, input.index() - 1));
/*     */   }
/*     */   
/*     */   public int getLine() {
/* 721 */     return this.line;
/*     */   }
/*     */   
/*     */   public void setLine(int line) {
/* 725 */     this.line = line;
/*     */   }
/*     */   
/*     */   public int getCharPositionInLine() {
/* 729 */     return this.charPositionInLine;
/*     */   }
/*     */   
/*     */   public void setCharPositionInLine(int charPositionInLine) {
/* 733 */     this.charPositionInLine = charPositionInLine;
/*     */   }
/*     */   
/*     */   public void consume(CharStream input) {
/* 737 */     int curChar = input.LA(1);
/* 738 */     if (curChar == 10) {
/* 739 */       this.line++;
/* 740 */       this.charPositionInLine = 0;
/*     */     } else {
/*     */       
/* 743 */       this.charPositionInLine++;
/*     */     } 
/* 745 */     input.consume();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTokenName(int t) {
/* 750 */     if (t == -1) return "EOF";
/*     */     
/* 752 */     return "'" + (char)t + "'";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\LexerATNSimulator.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */