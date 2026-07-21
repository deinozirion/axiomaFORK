/*     */ package org.antlr.axiom.v4.runtime.atn;
/*     */ 
/*     */ import java.io.InvalidClassException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.UUID;
/*     */ import org.antlr.axiom.v4.runtime.misc.IntervalSet;
/*     */ import org.antlr.axiom.v4.runtime.misc.Pair;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ATNDeserializer
/*     */ {
/*  29 */   public static final int SERIALIZED_VERSION = 3;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  67 */   private static final UUID BASE_SERIALIZED_UUID = UUID.fromString("33761B2D-78BB-4A43-8B0B-4F5BEE8AACF3");
/*  68 */   private static final UUID ADDED_PRECEDENCE_TRANSITIONS = UUID.fromString("1DA0C57D-6C06-438A-9B27-10BCB3CE0F61");
/*  69 */   private static final UUID ADDED_LEXER_ACTIONS = UUID.fromString("AADB8D7E-AEEF-4415-AD2B-8204D6CF042E");
/*  70 */   private static final UUID ADDED_UNICODE_SMP = UUID.fromString("59627784-3BE5-417A-B9EB-8131A7286089");
/*     */   
/*  72 */   private static final List<UUID> SUPPORTED_UUIDS = new ArrayList<>(); static {
/*  73 */     SUPPORTED_UUIDS.add(BASE_SERIALIZED_UUID);
/*  74 */     SUPPORTED_UUIDS.add(ADDED_PRECEDENCE_TRANSITIONS);
/*  75 */     SUPPORTED_UUIDS.add(ADDED_LEXER_ACTIONS);
/*  76 */     SUPPORTED_UUIDS.add(ADDED_UNICODE_SMP);
/*     */   }
/*  78 */   public static final UUID SERIALIZED_UUID = ADDED_UNICODE_SMP;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final ATNDeserializationOptions deserializationOptions;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   enum UnicodeDeserializingMode
/*     */   {
/*  91 */     UNICODE_BMP,
/*  92 */     UNICODE_SMP;
/*     */   }
/*     */   
/*     */   static UnicodeDeserializer getUnicodeDeserializer(UnicodeDeserializingMode mode) {
/*  96 */     if (mode == UnicodeDeserializingMode.UNICODE_BMP) {
/*  97 */       return new UnicodeDeserializer()
/*     */         {
/*     */           public int readUnicode(char[] data, int p) {
/* 100 */             return ATNDeserializer.toInt(data[p]);
/*     */           }
/*     */ 
/*     */           
/*     */           public int size() {
/* 105 */             return 1;
/*     */           }
/*     */         };
/*     */     }
/*     */     
/* 110 */     return new UnicodeDeserializer()
/*     */       {
/*     */         public int readUnicode(char[] data, int p) {
/* 113 */           return ATNDeserializer.toInt32(data, p);
/*     */         }
/*     */ 
/*     */         
/*     */         public int size() {
/* 118 */           return 2;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ATNDeserializer() {
/* 127 */     this(ATNDeserializationOptions.getDefaultOptions());
/*     */   }
/*     */   
/*     */   public ATNDeserializer(ATNDeserializationOptions deserializationOptions) {
/* 131 */     if (deserializationOptions == null) {
/* 132 */       deserializationOptions = ATNDeserializationOptions.getDefaultOptions();
/*     */     }
/*     */     
/* 135 */     this.deserializationOptions = deserializationOptions;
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
/*     */   protected static boolean isFeatureSupported(UUID feature, UUID actualUuid) {
/* 152 */     int featureIndex = SUPPORTED_UUIDS.indexOf(feature);
/* 153 */     if (featureIndex < 0) {
/* 154 */       return false;
/*     */     }
/*     */     
/* 157 */     return (SUPPORTED_UUIDS.indexOf(actualUuid) >= featureIndex);
/*     */   }
/*     */ 
/*     */   
/*     */   public ATN deserialize(char[] data) {
/* 162 */     data = (char[])data.clone();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 179 */     for (int i = 1; i < data.length; i++) {
/* 180 */       data[i] = (char)(data[i] - 2);
/*     */     }
/*     */     
/* 183 */     int p = 0;
/* 184 */     int version = toInt(data[p++]);
/* 185 */     if (version != SERIALIZED_VERSION) {
/* 186 */       String reason = String.format(Locale.getDefault(), "Could not deserialize ATN with version %d (expected %d).", new Object[] { Integer.valueOf(version), Integer.valueOf(SERIALIZED_VERSION) });
/* 187 */       throw new UnsupportedOperationException(new InvalidClassException(ATN.class.getName(), reason));
/*     */     } 
/*     */     
/* 190 */     UUID uuid = toUUID(data, p);
/* 191 */     p += 8;
/* 192 */     if (!SUPPORTED_UUIDS.contains(uuid)) {
/* 193 */       String reason = String.format(Locale.getDefault(), "Could not deserialize ATN with UUID %s (expected %s or a legacy UUID).", new Object[] { uuid, SERIALIZED_UUID });
/* 194 */       throw new UnsupportedOperationException(new InvalidClassException(ATN.class.getName(), reason));
/*     */     } 
/*     */     
/* 197 */     boolean supportsPrecedencePredicates = isFeatureSupported(ADDED_PRECEDENCE_TRANSITIONS, uuid);
/* 198 */     boolean supportsLexerActions = isFeatureSupported(ADDED_LEXER_ACTIONS, uuid);
/*     */     
/* 200 */     ATNType grammarType = ATNType.values()[toInt(data[p++])];
/* 201 */     int maxTokenType = toInt(data[p++]);
/* 202 */     ATN atn = new ATN(grammarType, maxTokenType);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 207 */     List<Pair<LoopEndState, Integer>> loopBackStateNumbers = new ArrayList<>();
/* 208 */     List<Pair<BlockStartState, Integer>> endStateNumbers = new ArrayList<>();
/* 209 */     int nstates = toInt(data[p++]);
/* 210 */     for (int j = 0; j < nstates; j++) {
/* 211 */       int stype = toInt(data[p++]);
/*     */       
/* 213 */       if (stype == 0) {
/* 214 */         atn.addState(null);
/*     */       }
/*     */       else {
/*     */         
/* 218 */         int ruleIndex = toInt(data[p++]);
/* 219 */         if (ruleIndex == 65535) {
/* 220 */           ruleIndex = -1;
/*     */         }
/*     */         
/* 223 */         ATNState s = stateFactory(stype, ruleIndex);
/* 224 */         if (stype == 12) {
/* 225 */           int loopBackStateNumber = toInt(data[p++]);
/* 226 */           loopBackStateNumbers.add(new Pair(s, Integer.valueOf(loopBackStateNumber)));
/*     */         }
/* 228 */         else if (s instanceof BlockStartState) {
/* 229 */           int endStateNumber = toInt(data[p++]);
/* 230 */           endStateNumbers.add(new Pair(s, Integer.valueOf(endStateNumber)));
/*     */         } 
/* 232 */         atn.addState(s);
/*     */       } 
/*     */     } 
/*     */     
/* 236 */     for (Pair<LoopEndState, Integer> pair : loopBackStateNumbers) {
/* 237 */       ((LoopEndState)pair.a).loopBackState = atn.states.get(((Integer)pair.b).intValue());
/*     */     }
/*     */     
/* 240 */     for (Pair<BlockStartState, Integer> pair : endStateNumbers) {
/* 241 */       ((BlockStartState)pair.a).endState = (BlockEndState)atn.states.get(((Integer)pair.b).intValue());
/*     */     }
/*     */     
/* 244 */     int numNonGreedyStates = toInt(data[p++]);
/* 245 */     for (int k = 0; k < numNonGreedyStates; k++) {
/* 246 */       int stateNumber = toInt(data[p++]);
/* 247 */       ((DecisionState)atn.states.get(stateNumber)).nonGreedy = true;
/*     */     } 
/*     */     
/* 250 */     if (supportsPrecedencePredicates) {
/* 251 */       int numPrecedenceStates = toInt(data[p++]);
/* 252 */       for (int i3 = 0; i3 < numPrecedenceStates; i3++) {
/* 253 */         int stateNumber = toInt(data[p++]);
/* 254 */         ((RuleStartState)atn.states.get(stateNumber)).isLeftRecursiveRule = true;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 261 */     int nrules = toInt(data[p++]);
/* 262 */     if (atn.grammarType == ATNType.LEXER) {
/* 263 */       atn.ruleToTokenType = new int[nrules];
/*     */     }
/*     */     
/* 266 */     atn.ruleToStartState = new RuleStartState[nrules];
/* 267 */     for (int m = 0; m < nrules; m++) {
/* 268 */       int s = toInt(data[p++]);
/* 269 */       RuleStartState startState = (RuleStartState)atn.states.get(s);
/* 270 */       atn.ruleToStartState[m] = startState;
/* 271 */       if (atn.grammarType == ATNType.LEXER) {
/* 272 */         int tokenType = toInt(data[p++]);
/* 273 */         if (tokenType == 65535) {
/* 274 */           tokenType = -1;
/*     */         }
/*     */         
/* 277 */         atn.ruleToTokenType[m] = tokenType;
/*     */         
/* 279 */         if (!isFeatureSupported(ADDED_LEXER_ACTIONS, uuid))
/*     */         {
/*     */           
/* 282 */           int i3 = toInt(data[p++]);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 287 */     atn.ruleToStopState = new RuleStopState[nrules];
/* 288 */     for (ATNState state : atn.states) {
/* 289 */       if (!(state instanceof RuleStopState)) {
/*     */         continue;
/*     */       }
/*     */       
/* 293 */       RuleStopState stopState = (RuleStopState)state;
/* 294 */       atn.ruleToStopState[state.ruleIndex] = stopState;
/* 295 */       (atn.ruleToStartState[state.ruleIndex]).stopState = stopState;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 301 */     int nmodes = toInt(data[p++]);
/* 302 */     for (int n = 0; n < nmodes; n++) {
/* 303 */       int s = toInt(data[p++]);
/* 304 */       atn.modeToStartState.add((TokensStartState)atn.states.get(s));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 310 */     List<IntervalSet> sets = new ArrayList<>();
/*     */ 
/*     */     
/* 313 */     p = deserializeSets(data, p, sets, getUnicodeDeserializer(UnicodeDeserializingMode.UNICODE_BMP));
/*     */ 
/*     */ 
/*     */     
/* 317 */     if (isFeatureSupported(ADDED_UNICODE_SMP, uuid)) {
/* 318 */       p = deserializeSets(data, p, sets, getUnicodeDeserializer(UnicodeDeserializingMode.UNICODE_SMP));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 324 */     int nedges = toInt(data[p++]);
/* 325 */     for (int i1 = 0; i1 < nedges; i1++) {
/* 326 */       int src = toInt(data[p]);
/* 327 */       int trg = toInt(data[p + 1]);
/* 328 */       int ttype = toInt(data[p + 2]);
/* 329 */       int arg1 = toInt(data[p + 3]);
/* 330 */       int arg2 = toInt(data[p + 4]);
/* 331 */       int arg3 = toInt(data[p + 5]);
/* 332 */       Transition trans = edgeFactory(atn, ttype, src, trg, arg1, arg2, arg3, sets);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 337 */       ATNState srcState = atn.states.get(src);
/* 338 */       srcState.addTransition(trans);
/* 339 */       p += 6;
/*     */     } 
/*     */ 
/*     */     
/* 343 */     for (ATNState state : atn.states) {
/* 344 */       for (int i3 = 0; i3 < state.getNumberOfTransitions(); i3++) {
/* 345 */         Transition t = state.transition(i3);
/* 346 */         if (t instanceof RuleTransition) {
/*     */ 
/*     */ 
/*     */           
/* 350 */           RuleTransition ruleTransition = (RuleTransition)t;
/* 351 */           int outermostPrecedenceReturn = -1;
/* 352 */           if ((atn.ruleToStartState[ruleTransition.target.ruleIndex]).isLeftRecursiveRule && 
/* 353 */             ruleTransition.precedence == 0) {
/* 354 */             outermostPrecedenceReturn = ruleTransition.target.ruleIndex;
/*     */           }
/*     */ 
/*     */           
/* 358 */           EpsilonTransition returnTransition = new EpsilonTransition(ruleTransition.followState, outermostPrecedenceReturn);
/* 359 */           atn.ruleToStopState[ruleTransition.target.ruleIndex].addTransition(returnTransition);
/*     */         } 
/*     */       } 
/*     */     } 
/* 363 */     for (ATNState state : atn.states) {
/* 364 */       if (state instanceof BlockStartState) {
/*     */         
/* 366 */         if (((BlockStartState)state).endState == null) {
/* 367 */           throw new IllegalStateException();
/*     */         }
/*     */ 
/*     */         
/* 371 */         if (((BlockStartState)state).endState.startState != null) {
/* 372 */           throw new IllegalStateException();
/*     */         }
/*     */         
/* 375 */         ((BlockStartState)state).endState.startState = (BlockStartState)state;
/*     */       } 
/*     */       
/* 378 */       if (state instanceof PlusLoopbackState) {
/* 379 */         PlusLoopbackState loopbackState = (PlusLoopbackState)state;
/* 380 */         for (int i3 = 0; i3 < loopbackState.getNumberOfTransitions(); i3++) {
/* 381 */           ATNState target = (loopbackState.transition(i3)).target;
/* 382 */           if (target instanceof PlusBlockStartState)
/* 383 */             ((PlusBlockStartState)target).loopBackState = loopbackState; 
/*     */         } 
/*     */         continue;
/*     */       } 
/* 387 */       if (state instanceof StarLoopbackState) {
/* 388 */         StarLoopbackState loopbackState = (StarLoopbackState)state;
/* 389 */         for (int i3 = 0; i3 < loopbackState.getNumberOfTransitions(); i3++) {
/* 390 */           ATNState target = (loopbackState.transition(i3)).target;
/* 391 */           if (target instanceof StarLoopEntryState) {
/* 392 */             ((StarLoopEntryState)target).loopBackState = loopbackState;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 401 */     int ndecisions = toInt(data[p++]); int i2;
/* 402 */     for (i2 = 1; i2 <= ndecisions; i2++) {
/* 403 */       int s = toInt(data[p++]);
/* 404 */       DecisionState decState = (DecisionState)atn.states.get(s);
/* 405 */       atn.decisionToState.add(decState);
/* 406 */       decState.decision = i2 - 1;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 412 */     if (atn.grammarType == ATNType.LEXER) {
/* 413 */       if (supportsLexerActions) {
/* 414 */         atn.lexerActions = new LexerAction[toInt(data[p++])];
/* 415 */         for (i2 = 0; i2 < atn.lexerActions.length; i2++) {
/* 416 */           LexerActionType actionType = LexerActionType.values()[toInt(data[p++])];
/* 417 */           int data1 = toInt(data[p++]);
/* 418 */           if (data1 == 65535) {
/* 419 */             data1 = -1;
/*     */           }
/*     */           
/* 422 */           int data2 = toInt(data[p++]);
/* 423 */           if (data2 == 65535) {
/* 424 */             data2 = -1;
/*     */           }
/*     */           
/* 427 */           LexerAction lexerAction = lexerActionFactory(actionType, data1, data2);
/*     */           
/* 429 */           atn.lexerActions[i2] = lexerAction;
/*     */         
/*     */         }
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 436 */         List<LexerAction> legacyLexerActions = new ArrayList<>();
/* 437 */         for (ATNState state : atn.states) {
/* 438 */           for (int i3 = 0; i3 < state.getNumberOfTransitions(); i3++) {
/* 439 */             Transition transition = state.transition(i3);
/* 440 */             if (transition instanceof ActionTransition) {
/*     */ 
/*     */ 
/*     */               
/* 444 */               int ruleIndex = ((ActionTransition)transition).ruleIndex;
/* 445 */               int actionIndex = ((ActionTransition)transition).actionIndex;
/* 446 */               LexerCustomAction lexerAction = new LexerCustomAction(ruleIndex, actionIndex);
/* 447 */               state.setTransition(i3, new ActionTransition(transition.target, ruleIndex, legacyLexerActions.size(), false));
/* 448 */               legacyLexerActions.add(lexerAction);
/*     */             } 
/*     */           } 
/*     */         } 
/* 452 */         atn.lexerActions = legacyLexerActions.<LexerAction>toArray(new LexerAction[legacyLexerActions.size()]);
/*     */       } 
/*     */     }
/*     */     
/* 456 */     markPrecedenceDecisions(atn);
/*     */     
/* 458 */     if (this.deserializationOptions.isVerifyATN()) {
/* 459 */       verifyATN(atn);
/*     */     }
/*     */     
/* 462 */     if (this.deserializationOptions.isGenerateRuleBypassTransitions() && atn.grammarType == ATNType.PARSER) {
/* 463 */       atn.ruleToTokenType = new int[atn.ruleToStartState.length];
/* 464 */       for (i2 = 0; i2 < atn.ruleToStartState.length; i2++) {
/* 465 */         atn.ruleToTokenType[i2] = atn.maxTokenType + i2 + 1;
/*     */       }
/*     */       
/* 468 */       for (i2 = 0; i2 < atn.ruleToStartState.length; i2++) {
/* 469 */         ATNState endState; BasicBlockStartState bypassStart = new BasicBlockStartState();
/* 470 */         bypassStart.ruleIndex = i2;
/* 471 */         atn.addState(bypassStart);
/*     */         
/* 473 */         BlockEndState bypassStop = new BlockEndState();
/* 474 */         bypassStop.ruleIndex = i2;
/* 475 */         atn.addState(bypassStop);
/*     */         
/* 477 */         bypassStart.endState = bypassStop;
/* 478 */         atn.defineDecisionState(bypassStart);
/*     */         
/* 480 */         bypassStop.startState = bypassStart;
/*     */ 
/*     */         
/* 483 */         Transition excludeTransition = null;
/* 484 */         if ((atn.ruleToStartState[i2]).isLeftRecursiveRule) {
/*     */           
/* 486 */           endState = null;
/* 487 */           for (ATNState state : atn.states) {
/* 488 */             if (state.ruleIndex != i2) {
/*     */               continue;
/*     */             }
/*     */             
/* 492 */             if (!(state instanceof StarLoopEntryState)) {
/*     */               continue;
/*     */             }
/*     */             
/* 496 */             ATNState maybeLoopEndState = (state.transition(state.getNumberOfTransitions() - 1)).target;
/* 497 */             if (!(maybeLoopEndState instanceof LoopEndState)) {
/*     */               continue;
/*     */             }
/*     */             
/* 501 */             if (maybeLoopEndState.epsilonOnlyTransitions && (maybeLoopEndState.transition(0)).target instanceof RuleStopState) {
/* 502 */               endState = state;
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/* 507 */           if (endState == null) {
/* 508 */             throw new UnsupportedOperationException("Couldn't identify final state of the precedence rule prefix section.");
/*     */           }
/*     */           
/* 511 */           excludeTransition = ((StarLoopEntryState)endState).loopBackState.transition(0);
/*     */         } else {
/*     */           
/* 514 */           endState = atn.ruleToStopState[i2];
/*     */         } 
/*     */ 
/*     */         
/* 518 */         for (ATNState state : atn.states) {
/* 519 */           for (Transition transition : state.transitions) {
/* 520 */             if (transition == excludeTransition) {
/*     */               continue;
/*     */             }
/*     */             
/* 524 */             if (transition.target == endState) {
/* 525 */               transition.target = bypassStop;
/*     */             }
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 531 */         while (atn.ruleToStartState[i2].getNumberOfTransitions() > 0) {
/* 532 */           Transition transition = atn.ruleToStartState[i2].removeTransition(atn.ruleToStartState[i2].getNumberOfTransitions() - 1);
/* 533 */           bypassStart.addTransition(transition);
/*     */         } 
/*     */ 
/*     */         
/* 537 */         atn.ruleToStartState[i2].addTransition(new EpsilonTransition(bypassStart));
/* 538 */         bypassStop.addTransition(new EpsilonTransition(endState));
/*     */         
/* 540 */         ATNState matchState = new BasicState();
/* 541 */         atn.addState(matchState);
/* 542 */         matchState.addTransition(new AtomTransition(bypassStop, atn.ruleToTokenType[i2]));
/* 543 */         bypassStart.addTransition(new EpsilonTransition(matchState));
/*     */       } 
/*     */       
/* 546 */       if (this.deserializationOptions.isVerifyATN())
/*     */       {
/* 548 */         verifyATN(atn);
/*     */       }
/*     */     } 
/*     */     
/* 552 */     return atn;
/*     */   }
/*     */   
/*     */   private int deserializeSets(char[] data, int p, List<IntervalSet> sets, UnicodeDeserializer unicodeDeserializer) {
/* 556 */     int nsets = toInt(data[p++]);
/* 557 */     for (int i = 0; i < nsets; i++) {
/* 558 */       int nintervals = toInt(data[p]);
/* 559 */       p++;
/* 560 */       IntervalSet set = new IntervalSet(new int[0]);
/* 561 */       sets.add(set);
/*     */       
/* 563 */       boolean containsEof = (toInt(data[p++]) != 0);
/* 564 */       if (containsEof) {
/* 565 */         set.add(-1);
/*     */       }
/*     */       
/* 568 */       for (int j = 0; j < nintervals; j++) {
/* 569 */         int a = unicodeDeserializer.readUnicode(data, p);
/* 570 */         p += unicodeDeserializer.size();
/* 571 */         int b = unicodeDeserializer.readUnicode(data, p);
/* 572 */         p += unicodeDeserializer.size();
/* 573 */         set.add(a, b);
/*     */       } 
/*     */     } 
/* 576 */     return p;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void markPrecedenceDecisions(ATN atn) {
/* 587 */     for (ATNState state : atn.states) {
/* 588 */       if (!(state instanceof StarLoopEntryState)) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 596 */       if ((atn.ruleToStartState[state.ruleIndex]).isLeftRecursiveRule) {
/* 597 */         ATNState maybeLoopEndState = (state.transition(state.getNumberOfTransitions() - 1)).target;
/* 598 */         if (maybeLoopEndState instanceof LoopEndState && 
/* 599 */           maybeLoopEndState.epsilonOnlyTransitions && (maybeLoopEndState.transition(0)).target instanceof RuleStopState) {
/* 600 */           ((StarLoopEntryState)state).isPrecedenceDecision = true;
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void verifyATN(ATN atn) {
/* 609 */     for (ATNState state : atn.states) {
/* 610 */       if (state == null) {
/*     */         continue;
/*     */       }
/*     */       
/* 614 */       checkCondition((state.onlyHasEpsilonTransitions() || state.getNumberOfTransitions() <= 1));
/*     */       
/* 616 */       if (state instanceof PlusBlockStartState) {
/* 617 */         checkCondition((((PlusBlockStartState)state).loopBackState != null));
/*     */       }
/*     */       
/* 620 */       if (state instanceof StarLoopEntryState) {
/* 621 */         StarLoopEntryState starLoopEntryState = (StarLoopEntryState)state;
/* 622 */         checkCondition((starLoopEntryState.loopBackState != null));
/* 623 */         checkCondition((starLoopEntryState.getNumberOfTransitions() == 2));
/*     */         
/* 625 */         if ((starLoopEntryState.transition(0)).target instanceof StarBlockStartState) {
/* 626 */           checkCondition((starLoopEntryState.transition(1)).target instanceof LoopEndState);
/* 627 */           checkCondition(!starLoopEntryState.nonGreedy);
/*     */         }
/* 629 */         else if ((starLoopEntryState.transition(0)).target instanceof LoopEndState) {
/* 630 */           checkCondition((starLoopEntryState.transition(1)).target instanceof StarBlockStartState);
/* 631 */           checkCondition(starLoopEntryState.nonGreedy);
/*     */         } else {
/*     */           
/* 634 */           throw new IllegalStateException();
/*     */         } 
/*     */       } 
/*     */       
/* 638 */       if (state instanceof StarLoopbackState) {
/* 639 */         checkCondition((state.getNumberOfTransitions() == 1));
/* 640 */         checkCondition((state.transition(0)).target instanceof StarLoopEntryState);
/*     */       } 
/*     */       
/* 643 */       if (state instanceof LoopEndState) {
/* 644 */         checkCondition((((LoopEndState)state).loopBackState != null));
/*     */       }
/*     */       
/* 647 */       if (state instanceof RuleStartState) {
/* 648 */         checkCondition((((RuleStartState)state).stopState != null));
/*     */       }
/*     */       
/* 651 */       if (state instanceof BlockStartState) {
/* 652 */         checkCondition((((BlockStartState)state).endState != null));
/*     */       }
/*     */       
/* 655 */       if (state instanceof BlockEndState) {
/* 656 */         checkCondition((((BlockEndState)state).startState != null));
/*     */       }
/*     */       
/* 659 */       if (state instanceof DecisionState) {
/* 660 */         DecisionState decisionState = (DecisionState)state;
/* 661 */         checkCondition((decisionState.getNumberOfTransitions() <= 1 || decisionState.decision >= 0));
/*     */         continue;
/*     */       } 
/* 664 */       checkCondition((state.getNumberOfTransitions() <= 1 || state instanceof RuleStopState));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void checkCondition(boolean condition) {
/* 670 */     checkCondition(condition, null);
/*     */   }
/*     */   
/*     */   protected void checkCondition(boolean condition, String message) {
/* 674 */     if (!condition) {
/* 675 */       throw new IllegalStateException(message);
/*     */     }
/*     */   }
/*     */   
/*     */   protected static int toInt(char c) {
/* 680 */     return c;
/*     */   }
/*     */   
/*     */   protected static int toInt32(char[] data, int offset) {
/* 684 */     return data[offset] | data[offset + 1] << 16;
/*     */   }
/*     */   
/*     */   protected static long toLong(char[] data, int offset) {
/* 688 */     long lowOrder = toInt32(data, offset) & 0xFFFFFFFFL;
/* 689 */     return lowOrder | toInt32(data, offset + 2) << 32L;
/*     */   }
/*     */   
/*     */   protected static UUID toUUID(char[] data, int offset) {
/* 693 */     long leastSigBits = toLong(data, offset);
/* 694 */     long mostSigBits = toLong(data, offset + 4);
/* 695 */     return new UUID(mostSigBits, leastSigBits);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected Transition edgeFactory(ATN atn, int type, int src, int trg, int arg1, int arg2, int arg3, List<IntervalSet> sets) {
/*     */     RuleTransition rt;
/*     */     PredicateTransition pt;
/*     */     ActionTransition a;
/* 704 */     ATNState target = atn.states.get(trg);
/* 705 */     switch (type) { case 1:
/* 706 */         return new EpsilonTransition(target);
/*     */       case 2:
/* 708 */         if (arg3 != 0) {
/* 709 */           return new RangeTransition(target, -1, arg2);
/*     */         }
/*     */         
/* 712 */         return new RangeTransition(target, arg1, arg2);
/*     */       
/*     */       case 3:
/* 715 */         rt = new RuleTransition((RuleStartState)atn.states.get(arg1), arg2, arg3, target);
/* 716 */         return rt;
/*     */       case 4:
/* 718 */         pt = new PredicateTransition(target, arg1, arg2, (arg3 != 0));
/* 719 */         return pt;
/*     */       case 10:
/* 721 */         return new PrecedencePredicateTransition(target, arg1);
/*     */       case 5:
/* 723 */         if (arg3 != 0) {
/* 724 */           return new AtomTransition(target, -1);
/*     */         }
/*     */         
/* 727 */         return new AtomTransition(target, arg1);
/*     */       
/*     */       case 6:
/* 730 */         a = new ActionTransition(target, arg1, arg2, (arg3 != 0));
/* 731 */         return a;
/* 732 */       case 7: return new SetTransition(target, sets.get(arg1));
/* 733 */       case 8: return new NotSetTransition(target, sets.get(arg1));
/* 734 */       case 9: return new WildcardTransition(target); }
/*     */ 
/*     */     
/* 737 */     throw new IllegalArgumentException("The specified transition type is not valid.");
/*     */   }
/*     */   
/*     */   protected ATNState stateFactory(int type, int ruleIndex) {
/*     */     ATNState s;
/* 742 */     switch (type) { case 0:
/* 743 */         return null;
/* 744 */       case 1: s = new BasicState();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 761 */         s.ruleIndex = ruleIndex;
/* 762 */         return s;case 2: s = new RuleStartState(); s.ruleIndex = ruleIndex; return s;case 3: s = new BasicBlockStartState(); s.ruleIndex = ruleIndex; return s;case 4: s = new PlusBlockStartState(); s.ruleIndex = ruleIndex; return s;case 5: s = new StarBlockStartState(); s.ruleIndex = ruleIndex; return s;case 6: s = new TokensStartState(); s.ruleIndex = ruleIndex; return s;case 7: s = new RuleStopState(); s.ruleIndex = ruleIndex; return s;case 8: s = new BlockEndState(); s.ruleIndex = ruleIndex; return s;case 9: s = new StarLoopbackState(); s.ruleIndex = ruleIndex; return s;case 10: s = new StarLoopEntryState(); s.ruleIndex = ruleIndex; return s;case 11: s = new PlusLoopbackState(); s.ruleIndex = ruleIndex; return s;case 12: s = new LoopEndState(); s.ruleIndex = ruleIndex; return s; }
/*     */     
/*     */     String message = String.format(Locale.getDefault(), "The specified state type %d is not valid.", new Object[] { Integer.valueOf(type) });
/*     */     throw new IllegalArgumentException(message); } protected LexerAction lexerActionFactory(LexerActionType type, int data1, int data2) {
/* 766 */     switch (type) {
/*     */       case CHANNEL:
/* 768 */         return new LexerChannelAction(data1);
/*     */       
/*     */       case CUSTOM:
/* 771 */         return new LexerCustomAction(data1, data2);
/*     */       
/*     */       case MODE:
/* 774 */         return new LexerModeAction(data1);
/*     */       
/*     */       case MORE:
/* 777 */         return LexerMoreAction.INSTANCE;
/*     */       
/*     */       case POP_MODE:
/* 780 */         return LexerPopModeAction.INSTANCE;
/*     */       
/*     */       case PUSH_MODE:
/* 783 */         return new LexerPushModeAction(data1);
/*     */       
/*     */       case SKIP:
/* 786 */         return LexerSkipAction.INSTANCE;
/*     */       
/*     */       case TYPE:
/* 789 */         return new LexerTypeAction(data1);
/*     */     } 
/*     */     
/* 792 */     String message = String.format(Locale.getDefault(), "The specified lexer action type %d is not valid.", new Object[] { type });
/* 793 */     throw new IllegalArgumentException(message);
/*     */   }
/*     */   
/*     */   static interface UnicodeDeserializer {
/*     */     int readUnicode(char[] param1ArrayOfchar, int param1Int);
/*     */     
/*     */     int size();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\ATNDeserializer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */