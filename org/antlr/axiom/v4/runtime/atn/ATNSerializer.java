/*     */ package org.antlr.axiom.v4.runtime.atn;
/*     */ 
/*     */ import java.io.InvalidClassException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.UUID;
/*     */ import org.antlr.axiom.v4.runtime.misc.IntegerList;
/*     */ import org.antlr.axiom.v4.runtime.misc.Interval;
/*     */ import org.antlr.axiom.v4.runtime.misc.IntervalSet;
/*     */ import org.antlr.axiom.v4.runtime.misc.Utils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ATNSerializer
/*     */ {
/*     */   public ATN atn;
/*     */   private List<String> tokenNames;
/*     */   
/*     */   public ATNSerializer(ATN atn) {
/*  34 */     assert atn.grammarType != null;
/*  35 */     this.atn = atn;
/*     */   }
/*     */   
/*     */   public ATNSerializer(ATN atn, List<String> tokenNames) {
/*  39 */     assert atn.grammarType != null;
/*  40 */     this.atn = atn;
/*  41 */     this.tokenNames = tokenNames;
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
/*     */   
/*     */   public IntegerList serialize() {
/*  68 */     IntegerList data = new IntegerList();
/*  69 */     data.add(ATNDeserializer.SERIALIZED_VERSION);
/*  70 */     serializeUUID(data, ATNDeserializer.SERIALIZED_UUID);
/*     */ 
/*     */     
/*  73 */     data.add(this.atn.grammarType.ordinal());
/*  74 */     data.add(this.atn.maxTokenType);
/*  75 */     int nedges = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  80 */     Map<IntervalSet, Boolean> sets = new LinkedHashMap<>();
/*     */ 
/*     */     
/*  83 */     IntegerList nonGreedyStates = new IntegerList();
/*  84 */     IntegerList precedenceStates = new IntegerList();
/*  85 */     data.add(this.atn.states.size());
/*  86 */     for (ATNState s : this.atn.states) {
/*  87 */       if (s == null) {
/*  88 */         data.add(0);
/*     */         
/*     */         continue;
/*     */       } 
/*  92 */       int stateType = s.getStateType();
/*  93 */       if (s instanceof DecisionState && ((DecisionState)s).nonGreedy) {
/*  94 */         nonGreedyStates.add(s.stateNumber);
/*     */       }
/*     */       
/*  97 */       if (s instanceof RuleStartState && ((RuleStartState)s).isLeftRecursiveRule) {
/*  98 */         precedenceStates.add(s.stateNumber);
/*     */       }
/*     */       
/* 101 */       data.add(stateType);
/*     */       
/* 103 */       if (s.ruleIndex == -1) {
/* 104 */         data.add(65535);
/*     */       } else {
/*     */         
/* 107 */         data.add(s.ruleIndex);
/*     */       } 
/*     */       
/* 110 */       if (s.getStateType() == 12) {
/* 111 */         data.add(((LoopEndState)s).loopBackState.stateNumber);
/*     */       }
/* 113 */       else if (s instanceof BlockStartState) {
/* 114 */         data.add(((BlockStartState)s).endState.stateNumber);
/*     */       } 
/*     */       
/* 117 */       if (s.getStateType() != 7)
/*     */       {
/* 119 */         nedges += s.getNumberOfTransitions();
/*     */       }
/*     */       
/* 122 */       for (int k = 0; k < s.getNumberOfTransitions(); k++) {
/* 123 */         Transition t = s.transition(k);
/* 124 */         int edgeType = ((Integer)Transition.serializationTypes.get(t.getClass())).intValue();
/* 125 */         if (edgeType == 7 || edgeType == 8) {
/* 126 */           SetTransition st = (SetTransition)t;
/* 127 */           sets.put(st.set, Boolean.valueOf(true));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 133 */     data.add(nonGreedyStates.size()); int i;
/* 134 */     for (i = 0; i < nonGreedyStates.size(); i++) {
/* 135 */       data.add(nonGreedyStates.get(i));
/*     */     }
/*     */ 
/*     */     
/* 139 */     data.add(precedenceStates.size());
/* 140 */     for (i = 0; i < precedenceStates.size(); i++) {
/* 141 */       data.add(precedenceStates.get(i));
/*     */     }
/*     */     
/* 144 */     int nrules = this.atn.ruleToStartState.length;
/* 145 */     data.add(nrules);
/* 146 */     for (int r = 0; r < nrules; r++) {
/* 147 */       ATNState ruleStartState = this.atn.ruleToStartState[r];
/* 148 */       data.add(ruleStartState.stateNumber);
/* 149 */       if (this.atn.grammarType == ATNType.LEXER) {
/* 150 */         if (this.atn.ruleToTokenType[r] == -1) {
/* 151 */           data.add(65535);
/*     */         } else {
/*     */           
/* 154 */           data.add(this.atn.ruleToTokenType[r]);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 159 */     int nmodes = this.atn.modeToStartState.size();
/* 160 */     data.add(nmodes);
/* 161 */     if (nmodes > 0) {
/* 162 */       for (ATNState modeStartState : this.atn.modeToStartState) {
/* 163 */         data.add(modeStartState.stateNumber);
/*     */       }
/*     */     }
/* 166 */     List<IntervalSet> bmpSets = new ArrayList<>();
/* 167 */     List<IntervalSet> smpSets = new ArrayList<>();
/* 168 */     for (IntervalSet set : sets.keySet()) {
/* 169 */       if (set.getMaxElement() <= 65535) {
/* 170 */         bmpSets.add(set);
/*     */         continue;
/*     */       } 
/* 173 */       smpSets.add(set);
/*     */     } 
/*     */     
/* 176 */     serializeSets(data, bmpSets, new CodePointSerializer()
/*     */         {
/*     */ 
/*     */           
/*     */           public void serializeCodePoint(IntegerList data, int cp)
/*     */           {
/* 182 */             data.add(cp);
/*     */           }
/*     */         });
/* 185 */     serializeSets(data, smpSets, new CodePointSerializer()
/*     */         {
/*     */ 
/*     */           
/*     */           public void serializeCodePoint(IntegerList data, int cp)
/*     */           {
/* 191 */             ATNSerializer.this.serializeInt(data, cp);
/*     */           }
/*     */         });
/* 194 */     Map<IntervalSet, Integer> setIndices = new HashMap<>();
/* 195 */     int setIndex = 0;
/* 196 */     for (IntervalSet bmpSet : bmpSets) {
/* 197 */       setIndices.put(bmpSet, Integer.valueOf(setIndex++));
/*     */     }
/* 199 */     for (IntervalSet smpSet : smpSets) {
/* 200 */       setIndices.put(smpSet, Integer.valueOf(setIndex++));
/*     */     }
/*     */     
/* 203 */     data.add(nedges);
/* 204 */     for (ATNState s : this.atn.states) {
/* 205 */       if (s == null) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */       
/* 210 */       if (s.getStateType() == 7) {
/*     */         continue;
/*     */       }
/*     */       
/* 214 */       for (int k = 0; k < s.getNumberOfTransitions(); k++) {
/* 215 */         PrecedencePredicateTransition ppt; PredicateTransition pt; ActionTransition at; Transition t = s.transition(k);
/*     */         
/* 217 */         if (this.atn.states.get(t.target.stateNumber) == null) {
/* 218 */           throw new IllegalStateException("Cannot serialize a transition to a removed state.");
/*     */         }
/*     */         
/* 221 */         int src = s.stateNumber;
/* 222 */         int trg = t.target.stateNumber;
/* 223 */         int edgeType = ((Integer)Transition.serializationTypes.get(t.getClass())).intValue();
/* 224 */         int arg1 = 0;
/* 225 */         int arg2 = 0;
/* 226 */         int arg3 = 0;
/* 227 */         switch (edgeType) {
/*     */           case 3:
/* 229 */             trg = ((RuleTransition)t).followState.stateNumber;
/* 230 */             arg1 = ((RuleTransition)t).target.stateNumber;
/* 231 */             arg2 = ((RuleTransition)t).ruleIndex;
/* 232 */             arg3 = ((RuleTransition)t).precedence;
/*     */             break;
/*     */           case 10:
/* 235 */             ppt = (PrecedencePredicateTransition)t;
/* 236 */             arg1 = ppt.precedence;
/*     */             break;
/*     */           case 4:
/* 239 */             pt = (PredicateTransition)t;
/* 240 */             arg1 = pt.ruleIndex;
/* 241 */             arg2 = pt.predIndex;
/* 242 */             arg3 = pt.isCtxDependent ? 1 : 0;
/*     */             break;
/*     */           case 2:
/* 245 */             arg1 = ((RangeTransition)t).from;
/* 246 */             arg2 = ((RangeTransition)t).to;
/* 247 */             if (arg1 == -1) {
/* 248 */               arg1 = 0;
/* 249 */               arg3 = 1;
/*     */             } 
/*     */             break;
/*     */           
/*     */           case 5:
/* 254 */             arg1 = ((AtomTransition)t).label;
/* 255 */             if (arg1 == -1) {
/* 256 */               arg1 = 0;
/* 257 */               arg3 = 1;
/*     */             } 
/*     */             break;
/*     */           
/*     */           case 6:
/* 262 */             at = (ActionTransition)t;
/* 263 */             arg1 = at.ruleIndex;
/* 264 */             arg2 = at.actionIndex;
/* 265 */             if (arg2 == -1) {
/* 266 */               arg2 = 65535;
/*     */             }
/*     */             
/* 269 */             arg3 = at.isCtxDependent ? 1 : 0;
/*     */             break;
/*     */           case 7:
/* 272 */             arg1 = ((Integer)setIndices.get(((SetTransition)t).set)).intValue();
/*     */             break;
/*     */           case 8:
/* 275 */             arg1 = ((Integer)setIndices.get(((SetTransition)t).set)).intValue();
/*     */             break;
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 281 */         data.add(src);
/* 282 */         data.add(trg);
/* 283 */         data.add(edgeType);
/* 284 */         data.add(arg1);
/* 285 */         data.add(arg2);
/* 286 */         data.add(arg3);
/*     */       } 
/*     */     } 
/*     */     
/* 290 */     int ndecisions = this.atn.decisionToState.size();
/* 291 */     data.add(ndecisions);
/* 292 */     for (DecisionState decStartState : this.atn.decisionToState) {
/* 293 */       data.add(decStartState.stateNumber);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 299 */     if (this.atn.grammarType == ATNType.LEXER) {
/* 300 */       data.add(this.atn.lexerActions.length);
/* 301 */       for (LexerAction action : this.atn.lexerActions) {
/* 302 */         int channel, ruleIndex, actionIndex, mode, type; String message; data.add(action.getActionType().ordinal());
/* 303 */         switch (action.getActionType()) {
/*     */           case CHANNEL:
/* 305 */             channel = ((LexerChannelAction)action).getChannel();
/* 306 */             data.add((channel != -1) ? channel : 65535);
/* 307 */             data.add(0);
/*     */             break;
/*     */           
/*     */           case CUSTOM:
/* 311 */             ruleIndex = ((LexerCustomAction)action).getRuleIndex();
/* 312 */             actionIndex = ((LexerCustomAction)action).getActionIndex();
/* 313 */             data.add((ruleIndex != -1) ? ruleIndex : 65535);
/* 314 */             data.add((actionIndex != -1) ? actionIndex : 65535);
/*     */             break;
/*     */           
/*     */           case MODE:
/* 318 */             mode = ((LexerModeAction)action).getMode();
/* 319 */             data.add((mode != -1) ? mode : 65535);
/* 320 */             data.add(0);
/*     */             break;
/*     */           
/*     */           case MORE:
/* 324 */             data.add(0);
/* 325 */             data.add(0);
/*     */             break;
/*     */           
/*     */           case POP_MODE:
/* 329 */             data.add(0);
/* 330 */             data.add(0);
/*     */             break;
/*     */           
/*     */           case PUSH_MODE:
/* 334 */             mode = ((LexerPushModeAction)action).getMode();
/* 335 */             data.add((mode != -1) ? mode : 65535);
/* 336 */             data.add(0);
/*     */             break;
/*     */           
/*     */           case SKIP:
/* 340 */             data.add(0);
/* 341 */             data.add(0);
/*     */             break;
/*     */           
/*     */           case TYPE:
/* 345 */             type = ((LexerTypeAction)action).getType();
/* 346 */             data.add((type != -1) ? type : 65535);
/* 347 */             data.add(0);
/*     */             break;
/*     */           
/*     */           default:
/* 351 */             message = String.format(Locale.getDefault(), "The specified lexer action type %s is not valid.", new Object[] { action.getActionType() });
/* 352 */             throw new IllegalArgumentException(message);
/*     */         } 
/*     */ 
/*     */ 
/*     */       
/*     */       } 
/*     */     } 
/* 359 */     for (int j = 1; j < data.size(); j++) {
/* 360 */       if (data.get(j) < 0 || data.get(j) > 65535) {
/* 361 */         throw new UnsupportedOperationException("Serialized ATN data element " + data
/* 362 */             .get(j) + " element " + j + " out of range " + Character.MIN_VALUE + ".." + Character.MAX_VALUE);
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 369 */       int value = data.get(j) + 2 & 0xFFFF;
/* 370 */       data.set(j, value);
/*     */     } 
/*     */     
/* 373 */     return data;
/*     */   }
/*     */   
/*     */   private static interface CodePointSerializer {
/*     */     void serializeCodePoint(IntegerList param1IntegerList, int param1Int);
/*     */   }
/*     */   
/*     */   private static void serializeSets(IntegerList data, Collection<IntervalSet> sets, CodePointSerializer codePointSerializer) {
/* 381 */     int nSets = sets.size();
/* 382 */     data.add(nSets);
/*     */     
/* 384 */     for (IntervalSet set : sets) {
/* 385 */       boolean containsEof = set.contains(-1);
/* 386 */       if (containsEof && ((Interval)set.getIntervals().get(0)).b == -1) {
/* 387 */         data.add(set.getIntervals().size() - 1);
/*     */       } else {
/*     */         
/* 390 */         data.add(set.getIntervals().size());
/*     */       } 
/*     */       
/* 393 */       data.add(containsEof ? 1 : 0);
/* 394 */       for (Interval I : set.getIntervals()) {
/* 395 */         if (I.a == -1) {
/* 396 */           if (I.b == -1) {
/*     */             continue;
/*     */           }
/*     */           
/* 400 */           codePointSerializer.serializeCodePoint(data, 0);
/*     */         }
/*     */         else {
/*     */           
/* 404 */           codePointSerializer.serializeCodePoint(data, I.a);
/*     */         } 
/*     */         
/* 407 */         codePointSerializer.serializeCodePoint(data, I.b);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public String decode(char[] data) {
/* 413 */     data = (char[])data.clone();
/*     */     
/* 415 */     for (int i = 1; i < data.length; i++) {
/* 416 */       data[i] = (char)(data[i] - 2);
/*     */     }
/*     */     
/* 419 */     StringBuilder buf = new StringBuilder();
/* 420 */     int p = 0;
/* 421 */     int version = ATNDeserializer.toInt(data[p++]);
/* 422 */     if (version != ATNDeserializer.SERIALIZED_VERSION) {
/* 423 */       String reason = String.format("Could not deserialize ATN with version %d (expected %d).", new Object[] { Integer.valueOf(version), Integer.valueOf(ATNDeserializer.SERIALIZED_VERSION) });
/* 424 */       throw new UnsupportedOperationException(new InvalidClassException(ATN.class.getName(), reason));
/*     */     } 
/*     */     
/* 427 */     UUID uuid = ATNDeserializer.toUUID(data, p);
/* 428 */     p += 8;
/* 429 */     if (!uuid.equals(ATNDeserializer.SERIALIZED_UUID)) {
/* 430 */       String reason = String.format(Locale.getDefault(), "Could not deserialize ATN with UUID %s (expected %s).", new Object[] { uuid, ATNDeserializer.SERIALIZED_UUID });
/* 431 */       throw new UnsupportedOperationException(new InvalidClassException(ATN.class.getName(), reason));
/*     */     } 
/*     */     
/* 434 */     p++;
/* 435 */     int maxType = ATNDeserializer.toInt(data[p++]);
/* 436 */     buf.append("max type ").append(maxType).append("\n");
/* 437 */     int nstates = ATNDeserializer.toInt(data[p++]);
/* 438 */     for (int j = 0; j < nstates; j++) {
/* 439 */       int stype = ATNDeserializer.toInt(data[p++]);
/* 440 */       if (stype != 0) {
/* 441 */         int ruleIndex = ATNDeserializer.toInt(data[p++]);
/* 442 */         if (ruleIndex == 65535) {
/* 443 */           ruleIndex = -1;
/*     */         }
/*     */         
/* 446 */         String arg = "";
/* 447 */         if (stype == 12) {
/* 448 */           int loopBackStateNumber = ATNDeserializer.toInt(data[p++]);
/* 449 */           arg = " " + loopBackStateNumber;
/*     */         }
/* 451 */         else if (stype == 4 || stype == 5 || stype == 3) {
/* 452 */           int endStateNumber = ATNDeserializer.toInt(data[p++]);
/* 453 */           arg = " " + endStateNumber;
/*     */         } 
/* 455 */         buf.append(j).append(":")
/* 456 */           .append(ATNState.serializationNames.get(stype)).append(" ")
/* 457 */           .append(ruleIndex).append(arg).append("\n");
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 465 */     int numNonGreedyStates = ATNDeserializer.toInt(data[p++]);
/* 466 */     for (int k = 0; k < numNonGreedyStates; k++) {
/* 467 */       int i4 = ATNDeserializer.toInt(data[p++]);
/*     */     }
/* 469 */     int numPrecedenceStates = ATNDeserializer.toInt(data[p++]);
/* 470 */     for (int m = 0; m < numPrecedenceStates; m++) {
/* 471 */       int i4 = ATNDeserializer.toInt(data[p++]);
/*     */     }
/*     */     
/* 474 */     int nrules = ATNDeserializer.toInt(data[p++]);
/* 475 */     for (int n = 0; n < nrules; n++) {
/* 476 */       int s = ATNDeserializer.toInt(data[p++]);
/* 477 */       if (this.atn.grammarType == ATNType.LEXER) {
/* 478 */         int arg1 = ATNDeserializer.toInt(data[p++]);
/* 479 */         buf.append("rule ").append(n).append(":").append(s).append(" ").append(arg1).append('\n');
/*     */       } else {
/*     */         
/* 482 */         buf.append("rule ").append(n).append(":").append(s).append('\n');
/*     */       } 
/*     */     } 
/* 485 */     int nmodes = ATNDeserializer.toInt(data[p++]);
/* 486 */     for (int i1 = 0; i1 < nmodes; i1++) {
/* 487 */       int s = ATNDeserializer.toInt(data[p++]);
/* 488 */       buf.append("mode ").append(i1).append(":").append(s).append('\n');
/*     */     } 
/* 490 */     int numBMPSets = ATNDeserializer.toInt(data[p++]);
/* 491 */     p = appendSets(buf, data, p, numBMPSets, 0, ATNDeserializer.getUnicodeDeserializer(ATNDeserializer.UnicodeDeserializingMode.UNICODE_BMP));
/* 492 */     int numSMPSets = ATNDeserializer.toInt(data[p++]);
/* 493 */     p = appendSets(buf, data, p, numSMPSets, numBMPSets, ATNDeserializer.getUnicodeDeserializer(ATNDeserializer.UnicodeDeserializingMode.UNICODE_SMP));
/* 494 */     int nedges = ATNDeserializer.toInt(data[p++]);
/* 495 */     for (int i2 = 0; i2 < nedges; i2++) {
/* 496 */       int src = ATNDeserializer.toInt(data[p]);
/* 497 */       int trg = ATNDeserializer.toInt(data[p + 1]);
/* 498 */       int ttype = ATNDeserializer.toInt(data[p + 2]);
/* 499 */       int arg1 = ATNDeserializer.toInt(data[p + 3]);
/* 500 */       int arg2 = ATNDeserializer.toInt(data[p + 4]);
/* 501 */       int arg3 = ATNDeserializer.toInt(data[p + 5]);
/* 502 */       buf.append(src).append("->").append(trg)
/* 503 */         .append(" ").append(Transition.serializationNames.get(ttype))
/* 504 */         .append(" ").append(arg1).append(",").append(arg2).append(",").append(arg3)
/* 505 */         .append("\n");
/* 506 */       p += 6;
/*     */     } 
/* 508 */     int ndecisions = ATNDeserializer.toInt(data[p++]);
/* 509 */     for (int i3 = 0; i3 < ndecisions; i3++) {
/* 510 */       int s = ATNDeserializer.toInt(data[p++]);
/* 511 */       buf.append(i3).append(":").append(s).append("\n");
/*     */     } 
/* 513 */     if (this.atn.grammarType == ATNType.LEXER) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 519 */       int lexerActionCount = ATNDeserializer.toInt(data[p++]);
/* 520 */       for (int i4 = 0; i4 < lexerActionCount; i4++) {
/* 521 */         LexerActionType actionType = LexerActionType.values()[ATNDeserializer.toInt(data[p++])];
/* 522 */         int data1 = ATNDeserializer.toInt(data[p++]);
/* 523 */         int i5 = ATNDeserializer.toInt(data[p++]);
/*     */       } 
/*     */     } 
/* 526 */     return buf.toString();
/*     */   }
/*     */   
/*     */   private int appendSets(StringBuilder buf, char[] data, int p, int nsets, int setIndexOffset, ATNDeserializer.UnicodeDeserializer unicodeDeserializer) {
/* 530 */     for (int i = 0; i < nsets; i++) {
/* 531 */       int nintervals = ATNDeserializer.toInt(data[p++]);
/* 532 */       buf.append(i + setIndexOffset).append(":");
/* 533 */       boolean containsEof = (data[p++] != '\000');
/* 534 */       if (containsEof) {
/* 535 */         buf.append(getTokenName(-1));
/*     */       }
/*     */       
/* 538 */       for (int j = 0; j < nintervals; j++) {
/* 539 */         if (containsEof || j > 0) {
/* 540 */           buf.append(", ");
/*     */         }
/*     */         
/* 543 */         int a = unicodeDeserializer.readUnicode(data, p);
/* 544 */         p += unicodeDeserializer.size();
/* 545 */         int b = unicodeDeserializer.readUnicode(data, p);
/* 546 */         p += unicodeDeserializer.size();
/* 547 */         buf.append(getTokenName(a)).append("..").append(getTokenName(b));
/*     */       } 
/* 549 */       buf.append("\n");
/*     */     } 
/* 551 */     return p;
/*     */   }
/*     */   
/*     */   public String getTokenName(int t) {
/* 555 */     if (t == -1) return "EOF";
/*     */     
/* 557 */     if (this.atn.grammarType == ATNType.LEXER && t >= 0 && t <= 65535) {
/*     */ 
/*     */       
/* 560 */       switch (t) {
/*     */         case 10:
/* 562 */           return "'\\n'";
/*     */         case 13:
/* 564 */           return "'\\r'";
/*     */         case 9:
/* 566 */           return "'\\t'";
/*     */         case 8:
/* 568 */           return "'\\b'";
/*     */         case 12:
/* 570 */           return "'\\f'";
/*     */         case 92:
/* 572 */           return "'\\\\'";
/*     */         case 39:
/* 574 */           return "'\\''";
/*     */       } 
/* 576 */       if (Character.UnicodeBlock.of((char)t) == Character.UnicodeBlock.BASIC_LATIN && 
/* 577 */         !Character.isISOControl((char)t)) {
/* 578 */         return '\'' + Character.toString((char)t) + '\'';
/*     */       }
/*     */ 
/*     */       
/* 582 */       String hex = Integer.toHexString(t | 0x10000).toUpperCase().substring(1, 5);
/* 583 */       String unicodeStr = "'\\u" + hex + "'";
/* 584 */       return unicodeStr;
/*     */     } 
/*     */ 
/*     */     
/* 588 */     if (this.tokenNames != null && t >= 0 && t < this.tokenNames.size()) {
/* 589 */       return this.tokenNames.get(t);
/*     */     }
/*     */     
/* 592 */     return String.valueOf(t);
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getSerializedAsString(ATN atn) {
/* 597 */     return new String(getSerializedAsChars(atn));
/*     */   }
/*     */   
/*     */   public static IntegerList getSerialized(ATN atn) {
/* 601 */     return (new ATNSerializer(atn)).serialize();
/*     */   }
/*     */   
/*     */   public static char[] getSerializedAsChars(ATN atn) {
/* 605 */     return Utils.toCharArray(getSerialized(atn));
/*     */   }
/*     */   
/*     */   public static String getDecoded(ATN atn, List<String> tokenNames) {
/* 609 */     IntegerList serialized = getSerialized(atn);
/* 610 */     char[] data = Utils.toCharArray(serialized);
/* 611 */     return (new ATNSerializer(atn, tokenNames)).decode(data);
/*     */   }
/*     */   
/*     */   private void serializeUUID(IntegerList data, UUID uuid) {
/* 615 */     serializeLong(data, uuid.getLeastSignificantBits());
/* 616 */     serializeLong(data, uuid.getMostSignificantBits());
/*     */   }
/*     */   
/*     */   private void serializeLong(IntegerList data, long value) {
/* 620 */     serializeInt(data, (int)value);
/* 621 */     serializeInt(data, (int)(value >> 32L));
/*     */   }
/*     */   
/*     */   private void serializeInt(IntegerList data, int value) {
/* 625 */     data.add((char)value);
/* 626 */     data.add((char)(value >> 16));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\ATNSerializer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */