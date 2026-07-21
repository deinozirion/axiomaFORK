/*      */ package org.antlr.axiom.v4.runtime.atn;
/*      */ 
/*      */ import java.util.ArrayList;
/*      */ import java.util.BitSet;
/*      */ import java.util.Collection;
/*      */ import java.util.HashMap;
/*      */ import java.util.HashSet;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Set;
/*      */ import org.antlr.axiom.v4.runtime.NoViableAltException;
/*      */ import org.antlr.axiom.v4.runtime.Parser;
/*      */ import org.antlr.axiom.v4.runtime.ParserRuleContext;
/*      */ import org.antlr.axiom.v4.runtime.Recognizer;
/*      */ import org.antlr.axiom.v4.runtime.RuleContext;
/*      */ import org.antlr.axiom.v4.runtime.TokenStream;
/*      */ import org.antlr.axiom.v4.runtime.Vocabulary;
/*      */ import org.antlr.axiom.v4.runtime.VocabularyImpl;
/*      */ import org.antlr.axiom.v4.runtime.dfa.DFA;
/*      */ import org.antlr.axiom.v4.runtime.dfa.DFAState;
/*      */ import org.antlr.axiom.v4.runtime.misc.DoubleKeyMap;
/*      */ import org.antlr.axiom.v4.runtime.misc.IntervalSet;
/*      */ import org.antlr.axiom.v4.runtime.misc.Pair;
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
/*      */ public class ParserATNSimulator
/*      */   extends ATNSimulator
/*      */ {
/*      */   public static final boolean debug = false;
/*      */   public static final boolean debug_list_atn_decisions = false;
/*      */   public static final boolean dfa_debug = false;
/*      */   public static final boolean retry_debug = false;
/*  273 */   public static final boolean TURN_OFF_LR_LOOP_ENTRY_BRANCH_OPT = Boolean.parseBoolean(getSafeEnv("TURN_OFF_LR_LOOP_ENTRY_BRANCH_OPT"));
/*      */ 
/*      */   
/*      */   protected final Parser parser;
/*      */ 
/*      */   
/*      */   public final DFA[] decisionToDFA;
/*      */   
/*  281 */   private PredictionMode mode = PredictionMode.LL;
/*      */ 
/*      */ 
/*      */   
/*      */   protected DoubleKeyMap<PredictionContext, PredictionContext, PredictionContext> mergeCache;
/*      */ 
/*      */ 
/*      */   
/*      */   protected TokenStream _input;
/*      */ 
/*      */   
/*      */   protected int _startIndex;
/*      */ 
/*      */   
/*      */   protected ParserRuleContext _outerContext;
/*      */ 
/*      */   
/*      */   protected DFA _dfa;
/*      */ 
/*      */ 
/*      */   
/*      */   public ParserATNSimulator(ATN atn, DFA[] decisionToDFA, PredictionContextCache sharedContextCache) {
/*  303 */     this((Parser)null, atn, decisionToDFA, sharedContextCache);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ParserATNSimulator(Parser parser, ATN atn, DFA[] decisionToDFA, PredictionContextCache sharedContextCache) {
/*  310 */     super(atn, sharedContextCache);
/*  311 */     this.parser = parser;
/*  312 */     this.decisionToDFA = decisionToDFA;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void reset() {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void clearDFA() {
/*  324 */     for (int d = 0; d < this.decisionToDFA.length; d++) {
/*  325 */       this.decisionToDFA[d] = new DFA(this.atn.getDecisionState(d), d);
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
/*      */   public int adaptivePredict(TokenStream input, int decision, ParserRuleContext outerContext) {
/*  338 */     this._input = input;
/*  339 */     this._startIndex = input.index();
/*  340 */     this._outerContext = outerContext;
/*  341 */     DFA dfa = this.decisionToDFA[decision];
/*  342 */     this._dfa = dfa;
/*      */     
/*  344 */     int m = input.mark();
/*  345 */     int index = this._startIndex;
/*      */ 
/*      */     
/*      */     try {
/*      */       DFAState s0;
/*      */       
/*  351 */       if (dfa.isPrecedenceDfa()) {
/*      */ 
/*      */         
/*  354 */         s0 = dfa.getPrecedenceStartState(this.parser.getPrecedence());
/*      */       }
/*      */       else {
/*      */         
/*  358 */         s0 = dfa.s0;
/*      */       } 
/*      */       
/*  361 */       if (s0 == null) {
/*  362 */         if (outerContext == null) outerContext = ParserRuleContext.EMPTY;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  369 */         boolean fullCtx = false;
/*      */         
/*  371 */         ATNConfigSet s0_closure = computeStartState(dfa.atnStartState, (RuleContext)ParserRuleContext.EMPTY, fullCtx);
/*      */ 
/*      */ 
/*      */         
/*  375 */         if (dfa.isPrecedenceDfa()) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  382 */           dfa.s0.configs = s0_closure;
/*  383 */           s0_closure = applyPrecedenceFilter(s0_closure);
/*  384 */           s0 = addDFAState(dfa, new DFAState(s0_closure));
/*  385 */           dfa.setPrecedenceStartState(this.parser.getPrecedence(), s0);
/*      */         } else {
/*      */           
/*  388 */           s0 = addDFAState(dfa, new DFAState(s0_closure));
/*  389 */           dfa.s0 = s0;
/*      */         } 
/*      */       } 
/*      */       
/*  393 */       int alt = execATN(dfa, s0, input, index, outerContext);
/*      */       
/*  395 */       return alt;
/*      */     } finally {
/*      */       
/*  398 */       this.mergeCache = null;
/*  399 */       this._dfa = null;
/*  400 */       input.seek(index);
/*  401 */       input.release(m);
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
/*      */   protected int execATN(DFA dfa, DFAState s0, TokenStream input, int startIndex, ParserRuleContext outerContext) {
/*  445 */     DFAState previousD = s0;
/*      */ 
/*      */ 
/*      */     
/*  449 */     int t = input.LA(1);
/*      */     
/*      */     while (true) {
/*  452 */       DFAState D = getExistingTargetState(previousD, t);
/*  453 */       if (D == null) {
/*  454 */         D = computeTargetState(dfa, previousD, t);
/*      */       }
/*      */       
/*  457 */       if (D == ERROR) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  467 */         NoViableAltException e = noViableAlt(input, outerContext, previousD.configs, startIndex);
/*  468 */         input.seek(startIndex);
/*  469 */         int alt = getSynValidOrSemInvalidAltThatFinishedDecisionEntryRule(previousD.configs, outerContext);
/*  470 */         if (alt != 0) {
/*  471 */           return alt;
/*      */         }
/*  473 */         throw e;
/*      */       } 
/*      */       
/*  476 */       if (D.requiresFullContext && this.mode != PredictionMode.SLL) {
/*      */         
/*  478 */         BitSet conflictingAlts = D.configs.conflictingAlts;
/*  479 */         if (D.predicates != null) {
/*      */           
/*  481 */           int conflictIndex = input.index();
/*  482 */           if (conflictIndex != startIndex) {
/*  483 */             input.seek(startIndex);
/*      */           }
/*      */           
/*  486 */           conflictingAlts = evalSemanticContext(D.predicates, outerContext, true);
/*  487 */           if (conflictingAlts.cardinality() == 1)
/*      */           {
/*  489 */             return conflictingAlts.nextSetBit(0);
/*      */           }
/*      */           
/*  492 */           if (conflictIndex != startIndex)
/*      */           {
/*      */             
/*  495 */             input.seek(conflictIndex);
/*      */           }
/*      */         } 
/*      */ 
/*      */         
/*  500 */         boolean fullCtx = true;
/*      */         
/*  502 */         ATNConfigSet s0_closure = computeStartState(dfa.atnStartState, (RuleContext)outerContext, fullCtx);
/*      */         
/*  504 */         reportAttemptingFullContext(dfa, conflictingAlts, D.configs, startIndex, input.index());
/*  505 */         int alt = execATNWithFullContext(dfa, D, s0_closure, input, startIndex, outerContext);
/*      */ 
/*      */         
/*  508 */         return alt;
/*      */       } 
/*      */       
/*  511 */       if (D.isAcceptState) {
/*  512 */         if (D.predicates == null) {
/*  513 */           return D.prediction;
/*      */         }
/*      */         
/*  516 */         int stopIndex = input.index();
/*  517 */         input.seek(startIndex);
/*  518 */         BitSet alts = evalSemanticContext(D.predicates, outerContext, true);
/*  519 */         switch (alts.cardinality()) {
/*      */           case 0:
/*  521 */             throw noViableAlt(input, outerContext, D.configs, startIndex);
/*      */           
/*      */           case 1:
/*  524 */             return alts.nextSetBit(0);
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*  529 */         reportAmbiguity(dfa, D, startIndex, stopIndex, false, alts, D.configs);
/*  530 */         return alts.nextSetBit(0);
/*      */       } 
/*      */ 
/*      */       
/*  534 */       previousD = D;
/*      */       
/*  536 */       if (t != -1) {
/*  537 */         input.consume();
/*  538 */         t = input.LA(1);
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
/*      */   protected DFAState getExistingTargetState(DFAState previousD, int t) {
/*  555 */     DFAState[] edges = previousD.edges;
/*  556 */     if (edges == null || t + 1 < 0 || t + 1 >= edges.length) {
/*  557 */       return null;
/*      */     }
/*      */     
/*  560 */     return edges[t + 1];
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
/*      */   protected DFAState computeTargetState(DFA dfa, DFAState previousD, int t) {
/*  576 */     ATNConfigSet reach = computeReachSet(previousD.configs, t, false);
/*  577 */     if (reach == null) {
/*  578 */       addDFAEdge(dfa, previousD, t, ERROR);
/*  579 */       return ERROR;
/*      */     } 
/*      */ 
/*      */     
/*  583 */     DFAState D = new DFAState(reach);
/*      */     
/*  585 */     int predictedAlt = getUniqueAlt(reach);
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
/*  596 */     if (predictedAlt != 0) {
/*      */       
/*  598 */       D.isAcceptState = true;
/*  599 */       D.configs.uniqueAlt = predictedAlt;
/*  600 */       D.prediction = predictedAlt;
/*      */     }
/*  602 */     else if (PredictionMode.hasSLLConflictTerminatingPrediction(this.mode, reach)) {
/*      */       
/*  604 */       D.configs.conflictingAlts = getConflictingAlts(reach);
/*  605 */       D.requiresFullContext = true;
/*      */       
/*  607 */       D.isAcceptState = true;
/*  608 */       D.prediction = D.configs.conflictingAlts.nextSetBit(0);
/*      */     } 
/*      */     
/*  611 */     if (D.isAcceptState && D.configs.hasSemanticContext) {
/*  612 */       predicateDFAState(D, this.atn.getDecisionState(dfa.decision));
/*  613 */       if (D.predicates != null) {
/*  614 */         D.prediction = 0;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  619 */     D = addDFAEdge(dfa, previousD, t, D);
/*  620 */     return D;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void predicateDFAState(DFAState dfaState, DecisionState decisionState) {
/*  626 */     int nalts = decisionState.getNumberOfTransitions();
/*      */ 
/*      */     
/*  629 */     BitSet altsToCollectPredsFrom = getConflictingAltsOrUniqueAlt(dfaState.configs);
/*  630 */     SemanticContext[] altToPred = getPredsForAmbigAlts(altsToCollectPredsFrom, dfaState.configs, nalts);
/*  631 */     if (altToPred != null) {
/*  632 */       dfaState.predicates = getPredicatePredictions(altsToCollectPredsFrom, altToPred);
/*  633 */       dfaState.prediction = 0;
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/*  639 */       dfaState.prediction = altsToCollectPredsFrom.nextSetBit(0);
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
/*      */   protected int execATNWithFullContext(DFA dfa, DFAState D, ATNConfigSet s0, TokenStream input, int startIndex, ParserRuleContext outerContext) {
/*      */     int predictedAlt;
/*  653 */     boolean fullCtx = true;
/*  654 */     boolean foundExactAmbig = false;
/*  655 */     ATNConfigSet reach = null;
/*  656 */     ATNConfigSet previous = s0;
/*  657 */     input.seek(startIndex);
/*  658 */     int t = input.LA(1);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     while (true) {
/*  664 */       reach = computeReachSet(previous, t, fullCtx);
/*  665 */       if (reach == null) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  675 */         NoViableAltException e = noViableAlt(input, outerContext, previous, startIndex);
/*  676 */         input.seek(startIndex);
/*  677 */         int alt = getSynValidOrSemInvalidAltThatFinishedDecisionEntryRule(previous, outerContext);
/*  678 */         if (alt != 0) {
/*  679 */           return alt;
/*      */         }
/*  681 */         throw e;
/*      */       } 
/*      */       
/*  684 */       Collection<BitSet> altSubSets = PredictionMode.getConflictingAltSubsets(reach);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  694 */       reach.uniqueAlt = getUniqueAlt(reach);
/*      */       
/*  696 */       if (reach.uniqueAlt != 0) {
/*  697 */         predictedAlt = reach.uniqueAlt;
/*      */         break;
/*      */       } 
/*  700 */       if (this.mode != PredictionMode.LL_EXACT_AMBIG_DETECTION) {
/*  701 */         predictedAlt = PredictionMode.resolvesToJustOneViableAlt(altSubSets);
/*  702 */         if (predictedAlt != 0)
/*      */         {
/*      */           break;
/*      */         
/*      */         }
/*      */       
/*      */       }
/*  709 */       else if (PredictionMode.allSubsetsConflict(altSubSets) && 
/*  710 */         PredictionMode.allSubsetsEqual(altSubSets)) {
/*      */         
/*  712 */         foundExactAmbig = true;
/*  713 */         predictedAlt = PredictionMode.getSingleViableAlt(altSubSets);
/*      */ 
/*      */ 
/*      */         
/*      */         break;
/*      */       } 
/*      */ 
/*      */       
/*  721 */       previous = reach;
/*  722 */       if (t != -1) {
/*  723 */         input.consume();
/*  724 */         t = input.LA(1);
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  731 */     if (reach.uniqueAlt != 0) {
/*  732 */       reportContextSensitivity(dfa, predictedAlt, reach, startIndex, input.index());
/*  733 */       return predictedAlt;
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
/*  763 */     reportAmbiguity(dfa, D, startIndex, input.index(), foundExactAmbig, reach
/*  764 */         .getAlts(), reach);
/*      */     
/*  766 */     return predictedAlt;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ATNConfigSet computeReachSet(ATNConfigSet closure, int t, boolean fullCtx) {
/*  775 */     if (this.mergeCache == null) {
/*  776 */       this.mergeCache = new DoubleKeyMap();
/*      */     }
/*      */     
/*  779 */     ATNConfigSet intermediate = new ATNConfigSet(fullCtx);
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
/*  791 */     List<ATNConfig> skippedStopStates = null;
/*      */ 
/*      */     
/*  794 */     for (ATNConfig c : closure) {
/*      */ 
/*      */       
/*  797 */       if (c.state instanceof RuleStopState) {
/*  798 */         assert c.context.isEmpty();
/*  799 */         if (fullCtx || t == -1) {
/*  800 */           if (skippedStopStates == null) {
/*  801 */             skippedStopStates = new ArrayList<>();
/*      */           }
/*      */           
/*  804 */           skippedStopStates.add(c);
/*      */         } 
/*      */         
/*      */         continue;
/*      */       } 
/*      */       
/*  810 */       int n = c.state.getNumberOfTransitions();
/*  811 */       for (int ti = 0; ti < n; ti++) {
/*  812 */         Transition trans = c.state.transition(ti);
/*  813 */         ATNState target = getReachableTarget(trans, t);
/*  814 */         if (target != null) {
/*  815 */           intermediate.add(new ATNConfig(c, target), this.mergeCache);
/*      */         }
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  822 */     ATNConfigSet reach = null;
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
/*  833 */     if (skippedStopStates == null && t != -1) {
/*  834 */       if (intermediate.size() == 1) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  839 */         reach = intermediate;
/*      */       }
/*  841 */       else if (getUniqueAlt(intermediate) != 0) {
/*      */ 
/*      */         
/*  844 */         reach = intermediate;
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  851 */     if (reach == null) {
/*  852 */       reach = new ATNConfigSet(fullCtx);
/*  853 */       Set<ATNConfig> closureBusy = new HashSet<>();
/*  854 */       boolean treatEofAsEpsilon = (t == -1);
/*  855 */       for (ATNConfig c : intermediate) {
/*  856 */         closure(c, reach, closureBusy, false, fullCtx, treatEofAsEpsilon);
/*      */       }
/*      */     } 
/*      */     
/*  860 */     if (t == -1)
/*      */     {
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
/*  878 */       reach = removeAllConfigsNotInRuleStopState(reach, (reach == intermediate));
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
/*  889 */     if (skippedStopStates != null && (!fullCtx || !PredictionMode.hasConfigInRuleStopState(reach))) {
/*  890 */       assert !skippedStopStates.isEmpty();
/*  891 */       for (ATNConfig c : skippedStopStates) {
/*  892 */         reach.add(c, this.mergeCache);
/*      */       }
/*      */     } 
/*      */     
/*  896 */     if (reach.isEmpty()) return null; 
/*  897 */     return reach;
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
/*      */   protected ATNConfigSet removeAllConfigsNotInRuleStopState(ATNConfigSet configs, boolean lookToEndOfRule) {
/*  921 */     if (PredictionMode.allConfigsInRuleStopStates(configs)) {
/*  922 */       return configs;
/*      */     }
/*      */     
/*  925 */     ATNConfigSet result = new ATNConfigSet(configs.fullCtx);
/*  926 */     for (ATNConfig config : configs) {
/*  927 */       if (config.state instanceof RuleStopState) {
/*  928 */         result.add(config, this.mergeCache);
/*      */         
/*      */         continue;
/*      */       } 
/*  932 */       if (lookToEndOfRule && config.state.onlyHasEpsilonTransitions()) {
/*  933 */         IntervalSet nextTokens = this.atn.nextTokens(config.state);
/*  934 */         if (nextTokens.contains(-2)) {
/*  935 */           ATNState endOfRuleState = this.atn.ruleToStopState[config.state.ruleIndex];
/*  936 */           result.add(new ATNConfig(config, endOfRuleState), this.mergeCache);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  941 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ATNConfigSet computeStartState(ATNState p, RuleContext ctx, boolean fullCtx) {
/*  950 */     PredictionContext initialContext = PredictionContext.fromRuleContext(this.atn, ctx);
/*  951 */     ATNConfigSet configs = new ATNConfigSet(fullCtx);
/*      */     
/*  953 */     for (int i = 0; i < p.getNumberOfTransitions(); i++) {
/*  954 */       ATNState target = (p.transition(i)).target;
/*  955 */       ATNConfig c = new ATNConfig(target, i + 1, initialContext);
/*  956 */       Set<ATNConfig> closureBusy = new HashSet<>();
/*  957 */       closure(c, configs, closureBusy, true, fullCtx, false);
/*      */     } 
/*      */     
/*  960 */     return configs;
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
/*      */   protected ATNConfigSet applyPrecedenceFilter(ATNConfigSet configs) {
/* 1127 */     Map<Integer, PredictionContext> statesFromAlt1 = new HashMap<>();
/* 1128 */     ATNConfigSet configSet = new ATNConfigSet(configs.fullCtx);
/* 1129 */     for (ATNConfig config : configs) {
/*      */       
/* 1131 */       if (config.alt != 1) {
/*      */         continue;
/*      */       }
/*      */       
/* 1135 */       SemanticContext updatedContext = config.semanticContext.evalPrecedence((Recognizer<?, ?>)this.parser, (RuleContext)this._outerContext);
/* 1136 */       if (updatedContext == null) {
/*      */         continue;
/*      */       }
/*      */ 
/*      */       
/* 1141 */       statesFromAlt1.put(Integer.valueOf(config.state.stateNumber), config.context);
/* 1142 */       if (updatedContext != config.semanticContext) {
/* 1143 */         configSet.add(new ATNConfig(config, updatedContext), this.mergeCache);
/*      */         continue;
/*      */       } 
/* 1146 */       configSet.add(config, this.mergeCache);
/*      */     } 
/*      */ 
/*      */     
/* 1150 */     for (ATNConfig config : configs) {
/* 1151 */       if (config.alt == 1) {
/*      */         continue;
/*      */       }
/*      */ 
/*      */       
/* 1156 */       if (!config.isPrecedenceFilterSuppressed()) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1161 */         PredictionContext context = statesFromAlt1.get(Integer.valueOf(config.state.stateNumber));
/* 1162 */         if (context != null && context.equals(config.context)) {
/*      */           continue;
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 1168 */       configSet.add(config, this.mergeCache);
/*      */     } 
/*      */     
/* 1171 */     return configSet;
/*      */   }
/*      */   
/*      */   protected ATNState getReachableTarget(Transition trans, int ttype) {
/* 1175 */     if (trans.matches(ttype, 0, this.atn.maxTokenType)) {
/* 1176 */       return trans.target;
/*      */     }
/*      */     
/* 1179 */     return null;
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
/*      */   protected SemanticContext[] getPredsForAmbigAlts(BitSet ambigAlts, ATNConfigSet configs, int nalts) {
/* 1198 */     SemanticContext[] altToPred = new SemanticContext[nalts + 1];
/* 1199 */     for (ATNConfig c : configs) {
/* 1200 */       if (ambigAlts.get(c.alt)) {
/* 1201 */         altToPred[c.alt] = SemanticContext.or(altToPred[c.alt], c.semanticContext);
/*      */       }
/*      */     } 
/*      */     
/* 1205 */     int nPredAlts = 0;
/* 1206 */     for (int i = 1; i <= nalts; i++) {
/* 1207 */       if (altToPred[i] == null) {
/* 1208 */         altToPred[i] = SemanticContext.NONE;
/*      */       }
/* 1210 */       else if (altToPred[i] != SemanticContext.NONE) {
/* 1211 */         nPredAlts++;
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1221 */     if (nPredAlts == 0) altToPred = null;
/*      */     
/* 1223 */     return altToPred;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected DFAState.PredPrediction[] getPredicatePredictions(BitSet ambigAlts, SemanticContext[] altToPred) {
/* 1229 */     List<DFAState.PredPrediction> pairs = new ArrayList<>();
/* 1230 */     boolean containsPredicate = false;
/* 1231 */     for (int i = 1; i < altToPred.length; i++) {
/* 1232 */       SemanticContext pred = altToPred[i];
/*      */ 
/*      */       
/* 1235 */       assert pred != null;
/*      */       
/* 1237 */       if (ambigAlts != null && ambigAlts.get(i)) {
/* 1238 */         pairs.add(new DFAState.PredPrediction(pred, i));
/*      */       }
/* 1240 */       if (pred != SemanticContext.NONE) containsPredicate = true;
/*      */     
/*      */     } 
/* 1243 */     if (!containsPredicate) {
/* 1244 */       return null;
/*      */     }
/*      */ 
/*      */     
/* 1248 */     return pairs.<DFAState.PredPrediction>toArray(new DFAState.PredPrediction[pairs.size()]);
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
/*      */   protected int getSynValidOrSemInvalidAltThatFinishedDecisionEntryRule(ATNConfigSet configs, ParserRuleContext outerContext) {
/* 1301 */     Pair<ATNConfigSet, ATNConfigSet> sets = splitAccordingToSemanticValidity(configs, outerContext);
/* 1302 */     ATNConfigSet semValidConfigs = (ATNConfigSet)sets.a;
/* 1303 */     ATNConfigSet semInvalidConfigs = (ATNConfigSet)sets.b;
/* 1304 */     int alt = getAltThatFinishedDecisionEntryRule(semValidConfigs);
/* 1305 */     if (alt != 0) {
/* 1306 */       return alt;
/*      */     }
/*      */     
/* 1309 */     if (semInvalidConfigs.size() > 0) {
/* 1310 */       alt = getAltThatFinishedDecisionEntryRule(semInvalidConfigs);
/* 1311 */       if (alt != 0) {
/* 1312 */         return alt;
/*      */       }
/*      */     } 
/* 1315 */     return 0;
/*      */   }
/*      */   
/*      */   protected int getAltThatFinishedDecisionEntryRule(ATNConfigSet configs) {
/* 1319 */     IntervalSet alts = new IntervalSet(new int[0]);
/* 1320 */     for (ATNConfig c : configs) {
/* 1321 */       if (c.getOuterContextDepth() > 0 || (c.state instanceof RuleStopState && c.context.hasEmptyPath())) {
/* 1322 */         alts.add(c.alt);
/*      */       }
/*      */     } 
/* 1325 */     if (alts.size() == 0) return 0; 
/* 1326 */     return alts.getMinElement();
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
/*      */   protected Pair<ATNConfigSet, ATNConfigSet> splitAccordingToSemanticValidity(ATNConfigSet configs, ParserRuleContext outerContext) {
/* 1342 */     ATNConfigSet succeeded = new ATNConfigSet(configs.fullCtx);
/* 1343 */     ATNConfigSet failed = new ATNConfigSet(configs.fullCtx);
/* 1344 */     for (ATNConfig c : configs) {
/* 1345 */       if (c.semanticContext != SemanticContext.NONE) {
/* 1346 */         boolean predicateEvaluationResult = evalSemanticContext(c.semanticContext, outerContext, c.alt, configs.fullCtx);
/* 1347 */         if (predicateEvaluationResult) {
/* 1348 */           succeeded.add(c);
/*      */           continue;
/*      */         } 
/* 1351 */         failed.add(c);
/*      */         
/*      */         continue;
/*      */       } 
/* 1355 */       succeeded.add(c);
/*      */     } 
/*      */     
/* 1358 */     return new Pair(succeeded, failed);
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
/*      */   protected BitSet evalSemanticContext(DFAState.PredPrediction[] predPredictions, ParserRuleContext outerContext, boolean complete) {
/* 1371 */     BitSet predictions = new BitSet();
/* 1372 */     for (DFAState.PredPrediction pair : predPredictions) {
/* 1373 */       if (pair.pred == SemanticContext.NONE) {
/* 1374 */         predictions.set(pair.alt);
/* 1375 */         if (!complete) {
/*      */           break;
/*      */         }
/*      */       }
/*      */       else {
/*      */         
/* 1381 */         boolean fullCtx = false;
/* 1382 */         boolean predicateEvaluationResult = evalSemanticContext(pair.pred, outerContext, pair.alt, fullCtx);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1387 */         if (predicateEvaluationResult) {
/*      */           
/* 1389 */           predictions.set(pair.alt);
/* 1390 */           if (!complete) {
/*      */             break;
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/* 1396 */     return predictions;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean evalSemanticContext(SemanticContext pred, ParserRuleContext parserCallStack, int alt, boolean fullCtx) {
/* 1430 */     return pred.eval((Recognizer<?, ?>)this.parser, (RuleContext)parserCallStack);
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
/*      */   protected void closure(ATNConfig config, ATNConfigSet configs, Set<ATNConfig> closureBusy, boolean collectPredicates, boolean fullCtx, boolean treatEofAsEpsilon) {
/* 1447 */     int initialDepth = 0;
/* 1448 */     closureCheckingStopState(config, configs, closureBusy, collectPredicates, fullCtx, 0, treatEofAsEpsilon);
/*      */ 
/*      */     
/* 1451 */     assert !fullCtx || !configs.dipsIntoOuterContext;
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
/*      */   protected void closureCheckingStopState(ATNConfig config, ATNConfigSet configs, Set<ATNConfig> closureBusy, boolean collectPredicates, boolean fullCtx, int depth, boolean treatEofAsEpsilon) {
/* 1464 */     if (config.state instanceof RuleStopState) {
/*      */ 
/*      */       
/* 1467 */       if (!config.context.isEmpty()) {
/* 1468 */         for (int i = 0; i < config.context.size(); i++) {
/* 1469 */           if (config.context.getReturnState(i) == Integer.MAX_VALUE) {
/* 1470 */             if (fullCtx) {
/* 1471 */               configs.add(new ATNConfig(config, config.state, PredictionContext.EMPTY), this.mergeCache);
/*      */ 
/*      */             
/*      */             }
/*      */             else {
/*      */ 
/*      */               
/* 1478 */               closure_(config, configs, closureBusy, collectPredicates, fullCtx, depth, treatEofAsEpsilon);
/*      */             }
/*      */           
/*      */           } else {
/*      */             
/* 1483 */             ATNState returnState = this.atn.states.get(config.context.getReturnState(i));
/* 1484 */             PredictionContext newContext = config.context.getParent(i);
/* 1485 */             ATNConfig c = new ATNConfig(returnState, config.alt, newContext, config.semanticContext);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1494 */             c.reachesIntoOuterContext = config.reachesIntoOuterContext;
/* 1495 */             assert depth > Integer.MIN_VALUE;
/* 1496 */             closureCheckingStopState(c, configs, closureBusy, collectPredicates, fullCtx, depth - 1, treatEofAsEpsilon);
/*      */           } 
/*      */         } 
/*      */         return;
/*      */       } 
/* 1501 */       if (fullCtx) {
/*      */         
/* 1503 */         configs.add(config, this.mergeCache);
/*      */ 
/*      */ 
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1513 */     closure_(config, configs, closureBusy, collectPredicates, fullCtx, depth, treatEofAsEpsilon);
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
/*      */   protected void closure_(ATNConfig config, ATNConfigSet configs, Set<ATNConfig> closureBusy, boolean collectPredicates, boolean fullCtx, int depth, boolean treatEofAsEpsilon) {
/* 1526 */     ATNState p = config.state;
/*      */     
/* 1528 */     if (!p.onlyHasEpsilonTransitions()) {
/* 1529 */       configs.add(config, this.mergeCache);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1535 */     for (int i = 0; i < p.getNumberOfTransitions(); i++) {
/* 1536 */       if (i == 0 && canDropLoopEntryEdgeInLeftRecursiveRule(config))
/*      */         continue; 
/* 1538 */       Transition t = p.transition(i);
/* 1539 */       boolean continueCollecting = (!(t instanceof ActionTransition) && collectPredicates);
/*      */       
/* 1541 */       ATNConfig c = getEpsilonTarget(config, t, continueCollecting, (depth == 0), fullCtx, treatEofAsEpsilon);
/*      */       
/* 1543 */       if (c != null) {
/* 1544 */         int newDepth = depth;
/* 1545 */         if (config.state instanceof RuleStopState) {
/* 1546 */           assert !fullCtx;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1553 */           if (this._dfa != null && this._dfa.isPrecedenceDfa()) {
/* 1554 */             int outermostPrecedenceReturn = ((EpsilonTransition)t).outermostPrecedenceReturn();
/* 1555 */             if (outermostPrecedenceReturn == this._dfa.atnStartState.ruleIndex) {
/* 1556 */               c.setPrecedenceFilterSuppressed(true);
/*      */             }
/*      */           } 
/*      */           
/* 1560 */           c.reachesIntoOuterContext++;
/*      */           
/* 1562 */           if (!closureBusy.add(c)) {
/*      */             continue;
/*      */           }
/*      */ 
/*      */           
/* 1567 */           configs.dipsIntoOuterContext = true;
/* 1568 */           assert newDepth > Integer.MIN_VALUE;
/* 1569 */           newDepth--;
/*      */         }
/*      */         else {
/*      */           
/* 1573 */           if (!t.isEpsilon() && !closureBusy.add(c)) {
/*      */             continue;
/*      */           }
/*      */ 
/*      */           
/* 1578 */           if (t instanceof RuleTransition)
/*      */           {
/* 1580 */             if (newDepth >= 0) {
/* 1581 */               newDepth++;
/*      */             }
/*      */           }
/*      */         } 
/*      */         
/* 1586 */         closureCheckingStopState(c, configs, closureBusy, continueCollecting, fullCtx, newDepth, treatEofAsEpsilon);
/*      */       } 
/*      */       continue;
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
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean canDropLoopEntryEdgeInLeftRecursiveRule(ATNConfig config) {
/* 1681 */     if (TURN_OFF_LR_LOOP_ENTRY_BRANCH_OPT) return false; 
/* 1682 */     ATNState p = config.state;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1687 */     if (p.getStateType() != 10 || !((StarLoopEntryState)p).isPrecedenceDecision || config.context
/*      */       
/* 1689 */       .isEmpty() || config.context
/* 1690 */       .hasEmptyPath())
/*      */     {
/* 1692 */       return false;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1697 */     int numCtxs = config.context.size();
/* 1698 */     for (int i = 0; i < numCtxs; i++) {
/* 1699 */       ATNState returnState = this.atn.states.get(config.context.getReturnState(i));
/* 1700 */       if (returnState.ruleIndex != p.ruleIndex) return false;
/*      */     
/*      */     } 
/* 1703 */     BlockStartState decisionStartState = (BlockStartState)(p.transition(0)).target;
/* 1704 */     int blockEndStateNum = decisionStartState.endState.stateNumber;
/* 1705 */     BlockEndState blockEndState = (BlockEndState)this.atn.states.get(blockEndStateNum);
/*      */ 
/*      */ 
/*      */     
/* 1709 */     for (int j = 0; j < numCtxs; j++) {
/* 1710 */       int returnStateNumber = config.context.getReturnState(j);
/* 1711 */       ATNState returnState = this.atn.states.get(returnStateNumber);
/*      */       
/* 1713 */       if (returnState.getNumberOfTransitions() != 1 || 
/* 1714 */         !returnState.transition(0).isEpsilon())
/*      */       {
/* 1716 */         return false;
/*      */       }
/*      */       
/* 1719 */       ATNState returnStateTarget = (returnState.transition(0)).target;
/* 1720 */       if (returnState.getStateType() != 8 || returnStateTarget != p)
/*      */       {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1726 */         if (returnState != blockEndState)
/*      */         {
/*      */ 
/*      */ 
/*      */           
/* 1731 */           if (returnStateTarget != blockEndState)
/*      */           {
/*      */ 
/*      */ 
/*      */             
/* 1736 */             if (returnStateTarget.getStateType() != 8 || returnStateTarget
/* 1737 */               .getNumberOfTransitions() != 1 || 
/* 1738 */               !returnStateTarget.transition(0).isEpsilon() || 
/* 1739 */               (returnStateTarget.transition(0)).target != p)
/*      */             {
/*      */ 
/*      */ 
/*      */ 
/*      */               
/* 1745 */               return false; }  }  } 
/*      */       }
/*      */     } 
/* 1748 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getRuleName(int index) {
/* 1753 */     if (this.parser != null && index >= 0) return this.parser.getRuleNames()[index]; 
/* 1754 */     return "<rule " + index + ">";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ATNConfig getEpsilonTarget(ATNConfig config, Transition t, boolean collectPredicates, boolean inContext, boolean fullCtx, boolean treatEofAsEpsilon) {
/* 1765 */     switch (t.getSerializationType()) {
/*      */       case 3:
/* 1767 */         return ruleTransition(config, (RuleTransition)t);
/*      */       
/*      */       case 10:
/* 1770 */         return precedenceTransition(config, (PrecedencePredicateTransition)t, collectPredicates, inContext, fullCtx);
/*      */       
/*      */       case 4:
/* 1773 */         return predTransition(config, (PredicateTransition)t, collectPredicates, inContext, fullCtx);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 6:
/* 1779 */         return actionTransition(config, (ActionTransition)t);
/*      */       
/*      */       case 1:
/* 1782 */         return new ATNConfig(config, t.target);
/*      */ 
/*      */ 
/*      */       
/*      */       case 2:
/*      */       case 5:
/*      */       case 7:
/* 1789 */         if (treatEofAsEpsilon && 
/* 1790 */           t.matches(-1, 0, 1)) {
/* 1791 */           return new ATNConfig(config, t.target);
/*      */         }
/*      */ 
/*      */         
/* 1795 */         return null;
/*      */     } 
/*      */     
/* 1798 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ATNConfig actionTransition(ATNConfig config, ActionTransition t) {
/* 1805 */     return new ATNConfig(config, t.target);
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
/*      */   public ATNConfig precedenceTransition(ATNConfig config, PrecedencePredicateTransition pt, boolean collectPredicates, boolean inContext, boolean fullCtx) {
/* 1825 */     ATNConfig c = null;
/* 1826 */     if (collectPredicates && inContext) {
/* 1827 */       if (fullCtx) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1832 */         int currentPosition = this._input.index();
/* 1833 */         this._input.seek(this._startIndex);
/* 1834 */         boolean predSucceeds = evalSemanticContext(pt.getPredicate(), this._outerContext, config.alt, fullCtx);
/* 1835 */         this._input.seek(currentPosition);
/* 1836 */         if (predSucceeds) {
/* 1837 */           c = new ATNConfig(config, pt.target);
/*      */         }
/*      */       }
/*      */       else {
/*      */         
/* 1842 */         SemanticContext newSemCtx = SemanticContext.and(config.semanticContext, pt.getPredicate());
/* 1843 */         c = new ATNConfig(config, pt.target, newSemCtx);
/*      */       } 
/*      */     } else {
/*      */       
/* 1847 */       c = new ATNConfig(config, pt.target);
/*      */     } 
/*      */ 
/*      */     
/* 1851 */     return c;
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
/*      */   protected ATNConfig predTransition(ATNConfig config, PredicateTransition pt, boolean collectPredicates, boolean inContext, boolean fullCtx) {
/* 1871 */     ATNConfig c = null;
/* 1872 */     if (collectPredicates && (!pt.isCtxDependent || (pt.isCtxDependent && inContext))) {
/*      */ 
/*      */       
/* 1875 */       if (fullCtx) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1880 */         int currentPosition = this._input.index();
/* 1881 */         this._input.seek(this._startIndex);
/* 1882 */         boolean predSucceeds = evalSemanticContext(pt.getPredicate(), this._outerContext, config.alt, fullCtx);
/* 1883 */         this._input.seek(currentPosition);
/* 1884 */         if (predSucceeds) {
/* 1885 */           c = new ATNConfig(config, pt.target);
/*      */         }
/*      */       }
/*      */       else {
/*      */         
/* 1890 */         SemanticContext newSemCtx = SemanticContext.and(config.semanticContext, pt.getPredicate());
/* 1891 */         c = new ATNConfig(config, pt.target, newSemCtx);
/*      */       } 
/*      */     } else {
/*      */       
/* 1895 */       c = new ATNConfig(config, pt.target);
/*      */     } 
/*      */ 
/*      */     
/* 1899 */     return c;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ATNConfig ruleTransition(ATNConfig config, RuleTransition t) {
/* 1909 */     ATNState returnState = t.followState;
/*      */     
/* 1911 */     PredictionContext newContext = SingletonPredictionContext.create(config.context, returnState.stateNumber);
/* 1912 */     return new ATNConfig(config, t.target, newContext);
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
/*      */   protected BitSet getConflictingAlts(ATNConfigSet configs) {
/* 1925 */     Collection<BitSet> altsets = PredictionMode.getConflictingAltSubsets(configs);
/* 1926 */     return PredictionMode.getAlts(altsets);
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
/*      */   protected BitSet getConflictingAltsOrUniqueAlt(ATNConfigSet configs) {
/*      */     BitSet conflictingAlts;
/* 1967 */     if (configs.uniqueAlt != 0) {
/* 1968 */       conflictingAlts = new BitSet();
/* 1969 */       conflictingAlts.set(configs.uniqueAlt);
/*      */     } else {
/*      */       
/* 1972 */       conflictingAlts = configs.conflictingAlts;
/*      */     } 
/* 1974 */     return conflictingAlts;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getTokenName(int t) {
/* 1979 */     if (t == -1) {
/* 1980 */       return "EOF";
/*      */     }
/*      */     
/* 1983 */     Vocabulary vocabulary = (this.parser != null) ? this.parser.getVocabulary() : (Vocabulary)VocabularyImpl.EMPTY_VOCABULARY;
/* 1984 */     String displayName = vocabulary.getDisplayName(t);
/* 1985 */     if (displayName.equals(Integer.toString(t))) {
/* 1986 */       return displayName;
/*      */     }
/*      */     
/* 1989 */     return displayName + "<" + t + ">";
/*      */   }
/*      */   
/*      */   public String getLookaheadName(TokenStream input) {
/* 1993 */     return getTokenName(input.LA(1));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void dumpDeadEndConfigs(NoViableAltException nvae) {
/* 2001 */     System.err.println("dead end configs: ");
/* 2002 */     for (ATNConfig c : nvae.getDeadEndConfigs()) {
/* 2003 */       String trans = "no edges";
/* 2004 */       if (c.state.getNumberOfTransitions() > 0) {
/* 2005 */         Transition t = c.state.transition(0);
/* 2006 */         if (t instanceof AtomTransition) {
/* 2007 */           AtomTransition at = (AtomTransition)t;
/* 2008 */           trans = "Atom " + getTokenName(at.label);
/*      */         }
/* 2010 */         else if (t instanceof SetTransition) {
/* 2011 */           SetTransition st = (SetTransition)t;
/* 2012 */           boolean not = st instanceof NotSetTransition;
/* 2013 */           trans = (not ? "~" : "") + "Set " + st.set.toString();
/*      */         } 
/*      */       } 
/* 2016 */       System.err.println(c.toString((Recognizer<?, ?>)this.parser, true) + ":" + trans);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected NoViableAltException noViableAlt(TokenStream input, ParserRuleContext outerContext, ATNConfigSet configs, int startIndex) {
/* 2026 */     return new NoViableAltException(this.parser, input, input
/* 2027 */         .get(startIndex), input
/* 2028 */         .LT(1), configs, outerContext);
/*      */   }
/*      */ 
/*      */   
/*      */   protected static int getUniqueAlt(ATNConfigSet configs) {
/* 2033 */     int alt = 0;
/* 2034 */     for (ATNConfig c : configs) {
/* 2035 */       if (alt == 0) {
/* 2036 */         alt = c.alt; continue;
/*      */       } 
/* 2038 */       if (c.alt != alt) {
/* 2039 */         return 0;
/*      */       }
/*      */     } 
/* 2042 */     return alt;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected DFAState addDFAEdge(DFA dfa, DFAState from, int t, DFAState to) {
/* 2074 */     if (to == null) {
/* 2075 */       return null;
/*      */     }
/*      */     
/* 2078 */     to = addDFAState(dfa, to);
/* 2079 */     if (from == null || t < -1 || t > this.atn.maxTokenType) {
/* 2080 */       return to;
/*      */     }
/*      */     
/* 2083 */     synchronized (from) {
/* 2084 */       if (from.edges == null) {
/* 2085 */         from.edges = new DFAState[this.atn.maxTokenType + 1 + 1];
/*      */       }
/*      */       
/* 2088 */       from.edges[t + 1] = to;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2095 */     return to;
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
/*      */   protected DFAState addDFAState(DFA dfa, DFAState D) {
/* 2114 */     if (D == ERROR) {
/* 2115 */       return D;
/*      */     }
/*      */     
/* 2118 */     synchronized (dfa.states) {
/* 2119 */       DFAState existing = (DFAState)dfa.states.get(D);
/* 2120 */       if (existing != null) return existing;
/*      */       
/* 2122 */       D.stateNumber = dfa.states.size();
/* 2123 */       if (!D.configs.isReadonly()) {
/* 2124 */         D.configs.optimizeConfigs(this);
/* 2125 */         D.configs.setReadonly(true);
/*      */       } 
/* 2127 */       dfa.states.put(D, D);
/*      */       
/* 2129 */       return D;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void reportAttemptingFullContext(DFA dfa, BitSet conflictingAlts, ATNConfigSet configs, int startIndex, int stopIndex) {
/* 2139 */     if (this.parser != null) this.parser.getErrorListenerDispatch().reportAttemptingFullContext(this.parser, dfa, startIndex, stopIndex, conflictingAlts, configs);
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void reportContextSensitivity(DFA dfa, int prediction, ATNConfigSet configs, int startIndex, int stopIndex) {
/* 2148 */     if (this.parser != null) this.parser.getErrorListenerDispatch().reportContextSensitivity(this.parser, dfa, startIndex, stopIndex, prediction, configs);
/*      */   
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
/*      */   protected void reportAmbiguity(DFA dfa, DFAState D, int startIndex, int stopIndex, boolean exact, BitSet ambigAlts, ATNConfigSet configs) {
/* 2165 */     if (this.parser != null) this.parser.getErrorListenerDispatch().reportAmbiguity(this.parser, dfa, startIndex, stopIndex, exact, ambigAlts, configs);
/*      */   
/*      */   }
/*      */   
/*      */   public final void setPredictionMode(PredictionMode mode) {
/* 2170 */     this.mode = mode;
/*      */   }
/*      */ 
/*      */   
/*      */   public final PredictionMode getPredictionMode() {
/* 2175 */     return this.mode;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Parser getParser() {
/* 2182 */     return this.parser;
/*      */   }
/*      */   
/*      */   public static String getSafeEnv(String envName) {
/*      */     try {
/* 2187 */       return System.getenv(envName);
/*      */     }
/* 2189 */     catch (SecurityException securityException) {
/*      */ 
/*      */       
/* 2192 */       return null;
/*      */     } 
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\ParserATNSimulator.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */