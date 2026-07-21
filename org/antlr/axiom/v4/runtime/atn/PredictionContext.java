/*     */ package org.antlr.axiom.v4.runtime.atn;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.HashMap;
/*     */ import java.util.IdentityHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import org.antlr.axiom.v4.runtime.ParserRuleContext;
/*     */ import org.antlr.axiom.v4.runtime.Recognizer;
/*     */ import org.antlr.axiom.v4.runtime.RuleContext;
/*     */ import org.antlr.axiom.v4.runtime.misc.DoubleKeyMap;
/*     */ import org.antlr.axiom.v4.runtime.misc.MurmurHash;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class PredictionContext
/*     */ {
/*  28 */   public static final EmptyPredictionContext EMPTY = new EmptyPredictionContext();
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int EMPTY_RETURN_STATE = 2147483647;
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int INITIAL_HASH = 1;
/*     */ 
/*     */   
/*  39 */   public static int globalNodeCount = 0;
/*  40 */   public final int id = globalNodeCount++;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int cachedHashCode;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected PredictionContext(int cachedHashCode) {
/*  66 */     this.cachedHashCode = cachedHashCode;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static PredictionContext fromRuleContext(ATN atn, RuleContext outerContext) {
/*     */     ParserRuleContext parserRuleContext;
/*  73 */     if (outerContext == null) parserRuleContext = RuleContext.EMPTY;
/*     */ 
/*     */ 
/*     */     
/*  77 */     if (((RuleContext)parserRuleContext).parent == null || parserRuleContext == RuleContext.EMPTY) {
/*  78 */       return EMPTY;
/*     */     }
/*     */ 
/*     */     
/*  82 */     PredictionContext parent = EMPTY;
/*  83 */     parent = fromRuleContext(atn, ((RuleContext)parserRuleContext).parent);
/*     */     
/*  85 */     ATNState state = atn.states.get(((RuleContext)parserRuleContext).invokingState);
/*  86 */     RuleTransition transition = (RuleTransition)state.transition(0);
/*  87 */     return SingletonPredictionContext.create(parent, transition.followState.stateNumber);
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract int size();
/*     */   
/*     */   public abstract PredictionContext getParent(int paramInt);
/*     */   
/*     */   public abstract int getReturnState(int paramInt);
/*     */   
/*     */   public boolean isEmpty() {
/*  98 */     return (this == EMPTY);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasEmptyPath() {
/* 103 */     return (getReturnState(size() - 1) == Integer.MAX_VALUE);
/*     */   }
/*     */ 
/*     */   
/*     */   public final int hashCode() {
/* 108 */     return this.cachedHashCode;
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract boolean equals(Object paramObject);
/*     */   
/*     */   protected static int calculateEmptyHashCode() {
/* 115 */     int hash = MurmurHash.initialize(1);
/* 116 */     hash = MurmurHash.finish(hash, 0);
/* 117 */     return hash;
/*     */   }
/*     */   
/*     */   protected static int calculateHashCode(PredictionContext parent, int returnState) {
/* 121 */     int hash = MurmurHash.initialize(1);
/* 122 */     hash = MurmurHash.update(hash, parent);
/* 123 */     hash = MurmurHash.update(hash, returnState);
/* 124 */     hash = MurmurHash.finish(hash, 2);
/* 125 */     return hash;
/*     */   }
/*     */   
/*     */   protected static int calculateHashCode(PredictionContext[] parents, int[] returnStates) {
/* 129 */     int hash = MurmurHash.initialize(1);
/*     */     
/* 131 */     for (PredictionContext parent : parents) {
/* 132 */       hash = MurmurHash.update(hash, parent);
/*     */     }
/*     */     
/* 135 */     for (int returnState : returnStates) {
/* 136 */       hash = MurmurHash.update(hash, returnState);
/*     */     }
/*     */     
/* 139 */     hash = MurmurHash.finish(hash, 2 * parents.length);
/* 140 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PredictionContext merge(PredictionContext a, PredictionContext b, boolean rootIsWildcard, DoubleKeyMap<PredictionContext, PredictionContext, PredictionContext> mergeCache) {
/* 149 */     assert a != null && b != null;
/*     */ 
/*     */     
/* 152 */     if (a == b || a.equals(b)) return a;
/*     */     
/* 154 */     if (a instanceof SingletonPredictionContext && b instanceof SingletonPredictionContext) {
/* 155 */       return mergeSingletons((SingletonPredictionContext)a, (SingletonPredictionContext)b, rootIsWildcard, mergeCache);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 162 */     if (rootIsWildcard) {
/* 163 */       if (a instanceof EmptyPredictionContext) return a; 
/* 164 */       if (b instanceof EmptyPredictionContext) return b;
/*     */     
/*     */     } 
/*     */     
/* 168 */     if (a instanceof SingletonPredictionContext) {
/* 169 */       a = new ArrayPredictionContext((SingletonPredictionContext)a);
/*     */     }
/* 171 */     if (b instanceof SingletonPredictionContext) {
/* 172 */       b = new ArrayPredictionContext((SingletonPredictionContext)b);
/*     */     }
/* 174 */     return mergeArrays((ArrayPredictionContext)a, (ArrayPredictionContext)b, rootIsWildcard, mergeCache);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PredictionContext mergeSingletons(SingletonPredictionContext a, SingletonPredictionContext b, boolean rootIsWildcard, DoubleKeyMap<PredictionContext, PredictionContext, PredictionContext> mergeCache) {
/* 211 */     if (mergeCache != null) {
/* 212 */       PredictionContext previous = (PredictionContext)mergeCache.get(a, b);
/* 213 */       if (previous != null) return previous; 
/* 214 */       previous = (PredictionContext)mergeCache.get(b, a);
/* 215 */       if (previous != null) return previous;
/*     */     
/*     */     } 
/* 218 */     PredictionContext rootMerge = mergeRoot(a, b, rootIsWildcard);
/* 219 */     if (rootMerge != null) {
/* 220 */       if (mergeCache != null) mergeCache.put(a, b, rootMerge); 
/* 221 */       return rootMerge;
/*     */     } 
/*     */     
/* 224 */     if (a.returnState == b.returnState) {
/* 225 */       PredictionContext parent = merge(a.parent, b.parent, rootIsWildcard, mergeCache);
/*     */       
/* 227 */       if (parent == a.parent) return a; 
/* 228 */       if (parent == b.parent) return b;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 233 */       PredictionContext predictionContext1 = SingletonPredictionContext.create(parent, a.returnState);
/* 234 */       if (mergeCache != null) mergeCache.put(a, b, predictionContext1); 
/* 235 */       return predictionContext1;
/*     */     } 
/*     */ 
/*     */     
/* 239 */     PredictionContext singleParent = null;
/* 240 */     if (a == b || (a.parent != null && a.parent.equals(b.parent))) {
/* 241 */       singleParent = a.parent;
/*     */     }
/* 243 */     if (singleParent != null) {
/*     */       
/* 245 */       int[] arrayOfInt = { a.returnState, b.returnState };
/* 246 */       if (a.returnState > b.returnState) {
/* 247 */         arrayOfInt[0] = b.returnState;
/* 248 */         arrayOfInt[1] = a.returnState;
/*     */       } 
/* 250 */       PredictionContext[] arrayOfPredictionContext = { singleParent, singleParent };
/* 251 */       PredictionContext predictionContext = new ArrayPredictionContext(arrayOfPredictionContext, arrayOfInt);
/* 252 */       if (mergeCache != null) mergeCache.put(a, b, predictionContext); 
/* 253 */       return predictionContext;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 258 */     int[] payloads = { a.returnState, b.returnState };
/* 259 */     PredictionContext[] parents = { a.parent, b.parent };
/* 260 */     if (a.returnState > b.returnState) {
/* 261 */       payloads[0] = b.returnState;
/* 262 */       payloads[1] = a.returnState;
/* 263 */       parents = new PredictionContext[] { b.parent, a.parent };
/*     */     } 
/* 265 */     PredictionContext a_ = new ArrayPredictionContext(parents, payloads);
/* 266 */     if (mergeCache != null) mergeCache.put(a, b, a_); 
/* 267 */     return a_;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PredictionContext mergeRoot(SingletonPredictionContext a, SingletonPredictionContext b, boolean rootIsWildcard) {
/* 313 */     if (rootIsWildcard) {
/* 314 */       if (a == EMPTY) return EMPTY; 
/* 315 */       if (b == EMPTY) return EMPTY;
/*     */     
/*     */     } else {
/* 318 */       if (a == EMPTY && b == EMPTY) return EMPTY; 
/* 319 */       if (a == EMPTY) {
/* 320 */         int[] payloads = { b.returnState, Integer.MAX_VALUE };
/* 321 */         PredictionContext[] parents = { b.parent, null };
/* 322 */         PredictionContext joined = new ArrayPredictionContext(parents, payloads);
/*     */         
/* 324 */         return joined;
/*     */       } 
/* 326 */       if (b == EMPTY) {
/* 327 */         int[] payloads = { a.returnState, Integer.MAX_VALUE };
/* 328 */         PredictionContext[] parents = { a.parent, null };
/* 329 */         PredictionContext joined = new ArrayPredictionContext(parents, payloads);
/*     */         
/* 331 */         return joined;
/*     */       } 
/*     */     } 
/* 334 */     return null;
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
/*     */   
/*     */   public static PredictionContext mergeArrays(ArrayPredictionContext a, ArrayPredictionContext b, boolean rootIsWildcard, DoubleKeyMap<PredictionContext, PredictionContext, PredictionContext> mergeCache) {
/* 362 */     if (mergeCache != null) {
/* 363 */       PredictionContext previous = (PredictionContext)mergeCache.get(a, b);
/* 364 */       if (previous != null) return previous; 
/* 365 */       previous = (PredictionContext)mergeCache.get(b, a);
/* 366 */       if (previous != null) return previous;
/*     */     
/*     */     } 
/*     */     
/* 370 */     int i = 0;
/* 371 */     int j = 0;
/* 372 */     int k = 0;
/*     */     
/* 374 */     int[] mergedReturnStates = new int[a.returnStates.length + b.returnStates.length];
/*     */     
/* 376 */     PredictionContext[] mergedParents = new PredictionContext[a.returnStates.length + b.returnStates.length];
/*     */ 
/*     */     
/* 379 */     while (i < a.returnStates.length && j < b.returnStates.length) {
/* 380 */       PredictionContext a_parent = a.parents[i];
/* 381 */       PredictionContext b_parent = b.parents[j];
/* 382 */       if (a.returnStates[i] == b.returnStates[j]) {
/*     */         
/* 384 */         int payload = a.returnStates[i];
/*     */         
/* 386 */         boolean both$ = (payload == Integer.MAX_VALUE && a_parent == null && b_parent == null);
/*     */ 
/*     */         
/* 389 */         boolean ax_ax = (a_parent != null && b_parent != null && a_parent.equals(b_parent));
/* 390 */         if (both$ || ax_ax) {
/* 391 */           mergedParents[k] = a_parent;
/* 392 */           mergedReturnStates[k] = payload;
/*     */         }
/*     */         else {
/*     */           
/* 396 */           PredictionContext mergedParent = merge(a_parent, b_parent, rootIsWildcard, mergeCache);
/* 397 */           mergedParents[k] = mergedParent;
/* 398 */           mergedReturnStates[k] = payload;
/*     */         } 
/* 400 */         i++;
/* 401 */         j++;
/*     */       }
/* 403 */       else if (a.returnStates[i] < b.returnStates[j]) {
/* 404 */         mergedParents[k] = a_parent;
/* 405 */         mergedReturnStates[k] = a.returnStates[i];
/* 406 */         i++;
/*     */       } else {
/*     */         
/* 409 */         mergedParents[k] = b_parent;
/* 410 */         mergedReturnStates[k] = b.returnStates[j];
/* 411 */         j++;
/*     */       } 
/* 413 */       k++;
/*     */     } 
/*     */ 
/*     */     
/* 417 */     if (i < a.returnStates.length) {
/* 418 */       for (int p = i; p < a.returnStates.length; p++) {
/* 419 */         mergedParents[k] = a.parents[p];
/* 420 */         mergedReturnStates[k] = a.returnStates[p];
/* 421 */         k++;
/*     */       } 
/*     */     } else {
/*     */       
/* 425 */       for (int p = j; p < b.returnStates.length; p++) {
/* 426 */         mergedParents[k] = b.parents[p];
/* 427 */         mergedReturnStates[k] = b.returnStates[p];
/* 428 */         k++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 433 */     if (k < mergedParents.length) {
/* 434 */       if (k == 1) {
/*     */         
/* 436 */         PredictionContext a_ = SingletonPredictionContext.create(mergedParents[0], mergedReturnStates[0]);
/*     */         
/* 438 */         if (mergeCache != null) mergeCache.put(a, b, a_); 
/* 439 */         return a_;
/*     */       } 
/* 441 */       mergedParents = Arrays.<PredictionContext>copyOf(mergedParents, k);
/* 442 */       mergedReturnStates = Arrays.copyOf(mergedReturnStates, k);
/*     */     } 
/*     */     
/* 445 */     PredictionContext M = new ArrayPredictionContext(mergedParents, mergedReturnStates);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 450 */     if (M.equals(a)) {
/* 451 */       if (mergeCache != null) mergeCache.put(a, b, a); 
/* 452 */       return a;
/*     */     } 
/* 454 */     if (M.equals(b)) {
/* 455 */       if (mergeCache != null) mergeCache.put(a, b, b); 
/* 456 */       return b;
/*     */     } 
/*     */     
/* 459 */     combineCommonParents(mergedParents);
/*     */     
/* 461 */     if (mergeCache != null) mergeCache.put(a, b, M); 
/* 462 */     return M;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static void combineCommonParents(PredictionContext[] parents) {
/* 470 */     Map<PredictionContext, PredictionContext> uniqueParents = new HashMap<>();
/*     */     
/*     */     int p;
/* 473 */     for (p = 0; p < parents.length; p++) {
/* 474 */       PredictionContext parent = parents[p];
/* 475 */       if (!uniqueParents.containsKey(parent)) {
/* 476 */         uniqueParents.put(parent, parent);
/*     */       }
/*     */     } 
/*     */     
/* 480 */     for (p = 0; p < parents.length; p++) {
/* 481 */       parents[p] = uniqueParents.get(parents[p]);
/*     */     }
/*     */   }
/*     */   
/*     */   public static String toDOTString(PredictionContext context) {
/* 486 */     if (context == null) return ""; 
/* 487 */     StringBuilder buf = new StringBuilder();
/* 488 */     buf.append("digraph G {\n");
/* 489 */     buf.append("rankdir=LR;\n");
/*     */     
/* 491 */     List<PredictionContext> nodes = getAllContextNodes(context);
/* 492 */     Collections.sort(nodes, new Comparator<PredictionContext>()
/*     */         {
/*     */           public int compare(PredictionContext o1, PredictionContext o2) {
/* 495 */             return o1.id - o2.id;
/*     */           }
/*     */         });
/*     */     
/* 499 */     for (PredictionContext current : nodes) {
/* 500 */       if (current instanceof SingletonPredictionContext) {
/* 501 */         String s = String.valueOf(current.id);
/* 502 */         buf.append("  s").append(s);
/* 503 */         String returnState = String.valueOf(current.getReturnState(0));
/* 504 */         if (current instanceof EmptyPredictionContext) returnState = "$"; 
/* 505 */         buf.append(" [label=\"").append(returnState).append("\"];\n");
/*     */         continue;
/*     */       } 
/* 508 */       ArrayPredictionContext arr = (ArrayPredictionContext)current;
/* 509 */       buf.append("  s").append(arr.id);
/* 510 */       buf.append(" [shape=box, label=\"");
/* 511 */       buf.append("[");
/* 512 */       boolean first = true;
/* 513 */       for (int inv : arr.returnStates) {
/* 514 */         if (!first) buf.append(", "); 
/* 515 */         if (inv == Integer.MAX_VALUE) { buf.append("$"); }
/* 516 */         else { buf.append(inv); }
/* 517 */          first = false;
/*     */       } 
/* 519 */       buf.append("]");
/* 520 */       buf.append("\"];\n");
/*     */     } 
/*     */     
/* 523 */     for (PredictionContext current : nodes) {
/* 524 */       if (current == EMPTY)
/* 525 */         continue;  for (int i = 0; i < current.size(); i++) {
/* 526 */         if (current.getParent(i) != null) {
/* 527 */           String s = String.valueOf(current.id);
/* 528 */           buf.append("  s").append(s);
/* 529 */           buf.append("->");
/* 530 */           buf.append("s");
/* 531 */           buf.append((current.getParent(i)).id);
/* 532 */           if (current.size() > 1) { buf.append(" [label=\"parent[" + i + "]\"];\n"); }
/* 533 */           else { buf.append(";\n"); }
/*     */         
/*     */         } 
/*     */       } 
/* 537 */     }  buf.append("}\n");
/* 538 */     return buf.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PredictionContext getCachedContext(PredictionContext context, PredictionContextCache contextCache, IdentityHashMap<PredictionContext, PredictionContext> visited) {
/*     */     PredictionContext updated;
/* 547 */     if (context.isEmpty()) {
/* 548 */       return context;
/*     */     }
/*     */     
/* 551 */     PredictionContext existing = visited.get(context);
/* 552 */     if (existing != null) {
/* 553 */       return existing;
/*     */     }
/*     */     
/* 556 */     existing = contextCache.get(context);
/* 557 */     if (existing != null) {
/* 558 */       visited.put(context, existing);
/* 559 */       return existing;
/*     */     } 
/*     */     
/* 562 */     boolean changed = false;
/* 563 */     PredictionContext[] parents = new PredictionContext[context.size()];
/* 564 */     for (int i = 0; i < parents.length; i++) {
/* 565 */       PredictionContext parent = getCachedContext(context.getParent(i), contextCache, visited);
/* 566 */       if (changed || parent != context.getParent(i)) {
/* 567 */         if (!changed) {
/* 568 */           parents = new PredictionContext[context.size()];
/* 569 */           for (int j = 0; j < context.size(); j++) {
/* 570 */             parents[j] = context.getParent(j);
/*     */           }
/*     */           
/* 573 */           changed = true;
/*     */         } 
/*     */         
/* 576 */         parents[i] = parent;
/*     */       } 
/*     */     } 
/*     */     
/* 580 */     if (!changed) {
/* 581 */       contextCache.add(context);
/* 582 */       visited.put(context, context);
/* 583 */       return context;
/*     */     } 
/*     */ 
/*     */     
/* 587 */     if (parents.length == 0) {
/* 588 */       updated = EMPTY;
/*     */     }
/* 590 */     else if (parents.length == 1) {
/* 591 */       updated = SingletonPredictionContext.create(parents[0], context.getReturnState(0));
/*     */     } else {
/*     */       
/* 594 */       ArrayPredictionContext arrayPredictionContext = (ArrayPredictionContext)context;
/* 595 */       updated = new ArrayPredictionContext(parents, arrayPredictionContext.returnStates);
/*     */     } 
/*     */     
/* 598 */     contextCache.add(updated);
/* 599 */     visited.put(updated, updated);
/* 600 */     visited.put(context, updated);
/*     */     
/* 602 */     return updated;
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
/*     */   public static List<PredictionContext> getAllContextNodes(PredictionContext context) {
/* 629 */     List<PredictionContext> nodes = new ArrayList<>();
/* 630 */     Map<PredictionContext, PredictionContext> visited = new IdentityHashMap<>();
/*     */     
/* 632 */     getAllContextNodes_(context, nodes, visited);
/* 633 */     return nodes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void getAllContextNodes_(PredictionContext context, List<PredictionContext> nodes, Map<PredictionContext, PredictionContext> visited) {
/* 640 */     if (context == null || visited.containsKey(context))
/* 641 */       return;  visited.put(context, context);
/* 642 */     nodes.add(context);
/* 643 */     for (int i = 0; i < context.size(); i++) {
/* 644 */       getAllContextNodes_(context.getParent(i), nodes, visited);
/*     */     }
/*     */   }
/*     */   
/*     */   public String toString(Recognizer<?, ?> recog) {
/* 649 */     return toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] toStrings(Recognizer<?, ?> recognizer, int currentState) {
/* 654 */     return toStrings(recognizer, EMPTY, currentState);
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] toStrings(Recognizer<?, ?> recognizer, PredictionContext stop, int currentState) {
/* 659 */     List<String> result = new ArrayList<>();
/*     */     
/*     */     int perm;
/* 662 */     label40: for (perm = 0;; perm++) {
/* 663 */       int i, offset = 0;
/* 664 */       boolean last = true;
/* 665 */       PredictionContext p = this;
/* 666 */       int stateNumber = currentState;
/* 667 */       StringBuilder localBuffer = new StringBuilder();
/* 668 */       localBuffer.append("[");
/* 669 */       while (!p.isEmpty() && p != stop) {
/* 670 */         int index = 0;
/* 671 */         if (p.size() > 0) {
/* 672 */           int bits = 1;
/* 673 */           while (1 << bits < p.size()) {
/* 674 */             bits++;
/*     */           }
/*     */           
/* 677 */           int mask = (1 << bits) - 1;
/* 678 */           index = perm >> offset & mask;
/* 679 */           i = last & ((index >= p.size() - 1) ? 1 : 0);
/* 680 */           if (index >= p.size()) {
/*     */             continue label40;
/*     */           }
/* 683 */           offset += bits;
/*     */         } 
/*     */         
/* 686 */         if (recognizer != null) {
/* 687 */           if (localBuffer.length() > 1)
/*     */           {
/* 689 */             localBuffer.append(' ');
/*     */           }
/*     */           
/* 692 */           ATN atn = recognizer.getATN();
/* 693 */           ATNState s = atn.states.get(stateNumber);
/* 694 */           String ruleName = recognizer.getRuleNames()[s.ruleIndex];
/* 695 */           localBuffer.append(ruleName);
/*     */         }
/* 697 */         else if (p.getReturnState(index) != Integer.MAX_VALUE && 
/* 698 */           !p.isEmpty()) {
/* 699 */           if (localBuffer.length() > 1)
/*     */           {
/* 701 */             localBuffer.append(' ');
/*     */           }
/*     */           
/* 704 */           localBuffer.append(p.getReturnState(index));
/*     */         } 
/*     */         
/* 707 */         stateNumber = p.getReturnState(index);
/* 708 */         p = p.getParent(index);
/*     */       } 
/* 710 */       localBuffer.append("]");
/* 711 */       result.add(localBuffer.toString());
/*     */       
/* 713 */       if (i != 0) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */     
/* 718 */     return result.<String>toArray(new String[result.size()]);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\PredictionContext.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */