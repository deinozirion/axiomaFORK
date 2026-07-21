/*     */ package org.antlr.axiom.v4.runtime.atn;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import org.antlr.axiom.v4.runtime.Recognizer;
/*     */ import org.antlr.axiom.v4.runtime.RuleContext;
/*     */ import org.antlr.axiom.v4.runtime.misc.MurmurHash;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class SemanticContext
/*     */ {
/*  35 */   public static final SemanticContext NONE = new Predicate();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SemanticContext evalPrecedence(Recognizer<?, ?> parser, RuleContext parserCallStack) {
/*  71 */     return this;
/*     */   }
/*     */   
/*     */   public static class Predicate extends SemanticContext {
/*     */     public final int ruleIndex;
/*     */     public final int predIndex;
/*     */     public final boolean isCtxDependent;
/*     */     
/*     */     protected Predicate() {
/*  80 */       this.ruleIndex = -1;
/*  81 */       this.predIndex = -1;
/*  82 */       this.isCtxDependent = false;
/*     */     }
/*     */     
/*     */     public Predicate(int ruleIndex, int predIndex, boolean isCtxDependent) {
/*  86 */       this.ruleIndex = ruleIndex;
/*  87 */       this.predIndex = predIndex;
/*  88 */       this.isCtxDependent = isCtxDependent;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean eval(Recognizer<?, ?> parser, RuleContext parserCallStack) {
/*  93 */       RuleContext localctx = this.isCtxDependent ? parserCallStack : null;
/*  94 */       return parser.sempred(localctx, this.ruleIndex, this.predIndex);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/*  99 */       int hashCode = MurmurHash.initialize();
/* 100 */       hashCode = MurmurHash.update(hashCode, this.ruleIndex);
/* 101 */       hashCode = MurmurHash.update(hashCode, this.predIndex);
/* 102 */       hashCode = MurmurHash.update(hashCode, this.isCtxDependent ? 1 : 0);
/* 103 */       hashCode = MurmurHash.finish(hashCode, 3);
/* 104 */       return hashCode;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object obj) {
/* 109 */       if (!(obj instanceof Predicate)) return false; 
/* 110 */       if (this == obj) return true; 
/* 111 */       Predicate p = (Predicate)obj;
/* 112 */       return (this.ruleIndex == p.ruleIndex && this.predIndex == p.predIndex && this.isCtxDependent == p.isCtxDependent);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String toString() {
/* 119 */       return "{" + this.ruleIndex + ":" + this.predIndex + "}?";
/*     */     }
/*     */   }
/*     */   
/*     */   public static class PrecedencePredicate extends SemanticContext implements Comparable<PrecedencePredicate> {
/*     */     public final int precedence;
/*     */     
/*     */     protected PrecedencePredicate() {
/* 127 */       this.precedence = 0;
/*     */     }
/*     */     
/*     */     public PrecedencePredicate(int precedence) {
/* 131 */       this.precedence = precedence;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean eval(Recognizer<?, ?> parser, RuleContext parserCallStack) {
/* 136 */       return parser.precpred(parserCallStack, this.precedence);
/*     */     }
/*     */ 
/*     */     
/*     */     public SemanticContext evalPrecedence(Recognizer<?, ?> parser, RuleContext parserCallStack) {
/* 141 */       if (parser.precpred(parserCallStack, this.precedence)) {
/* 142 */         return SemanticContext.NONE;
/*     */       }
/*     */       
/* 145 */       return null;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public int compareTo(PrecedencePredicate o) {
/* 151 */       return this.precedence - o.precedence;
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 156 */       int hashCode = 1;
/* 157 */       hashCode = 31 * hashCode + this.precedence;
/* 158 */       return hashCode;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object obj) {
/* 163 */       if (!(obj instanceof PrecedencePredicate)) {
/* 164 */         return false;
/*     */       }
/*     */       
/* 167 */       if (this == obj) {
/* 168 */         return true;
/*     */       }
/*     */       
/* 171 */       PrecedencePredicate other = (PrecedencePredicate)obj;
/* 172 */       return (this.precedence == other.precedence);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String toString() {
/* 178 */       return "{" + this.precedence + ">=prec}?";
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static abstract class Operator
/*     */     extends SemanticContext
/*     */   {
/*     */     public abstract Collection<SemanticContext> getOperands();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class AND
/*     */     extends Operator
/*     */   {
/*     */     public final SemanticContext[] opnds;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public AND(SemanticContext a, SemanticContext b) {
/* 209 */       Set<SemanticContext> operands = new HashSet<>();
/* 210 */       if (a instanceof AND) { operands.addAll(Arrays.asList(((AND)a).opnds)); }
/* 211 */       else { operands.add(a); }
/* 212 */        if (b instanceof AND) { operands.addAll(Arrays.asList(((AND)b).opnds)); }
/* 213 */       else { operands.add(b); }
/*     */       
/* 215 */       List<SemanticContext.PrecedencePredicate> precedencePredicates = SemanticContext.filterPrecedencePredicates(operands);
/* 216 */       if (!precedencePredicates.isEmpty()) {
/*     */         
/* 218 */         SemanticContext.PrecedencePredicate reduced = Collections.<SemanticContext.PrecedencePredicate>min(precedencePredicates);
/* 219 */         operands.add(reduced);
/*     */       } 
/*     */       
/* 222 */       this.opnds = operands.<SemanticContext>toArray(new SemanticContext[operands.size()]);
/*     */     }
/*     */ 
/*     */     
/*     */     public Collection<SemanticContext> getOperands() {
/* 227 */       return Arrays.asList(this.opnds);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object obj) {
/* 232 */       if (this == obj) return true; 
/* 233 */       if (!(obj instanceof AND)) return false; 
/* 234 */       AND other = (AND)obj;
/* 235 */       return Arrays.equals((Object[])this.opnds, (Object[])other.opnds);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 240 */       return MurmurHash.hashCode((Object[])this.opnds, AND.class.hashCode());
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
/*     */     public boolean eval(Recognizer<?, ?> parser, RuleContext parserCallStack) {
/* 252 */       for (SemanticContext opnd : this.opnds) {
/* 253 */         if (!opnd.eval(parser, parserCallStack)) return false; 
/*     */       } 
/* 255 */       return true;
/*     */     }
/*     */     
/*     */     public SemanticContext evalPrecedence(Recognizer<?, ?> parser, RuleContext parserCallStack) {
/*     */       int j;
/* 260 */       boolean differs = false;
/* 261 */       List<SemanticContext> operands = new ArrayList<>();
/* 262 */       for (SemanticContext context : this.opnds) {
/* 263 */         SemanticContext evaluated = context.evalPrecedence(parser, parserCallStack);
/* 264 */         j = differs | ((evaluated != context) ? 1 : 0);
/* 265 */         if (evaluated == null)
/*     */         {
/* 267 */           return null;
/*     */         }
/* 269 */         if (evaluated != NONE)
/*     */         {
/* 271 */           operands.add(evaluated);
/*     */         }
/*     */       } 
/*     */       
/* 275 */       if (j == 0) {
/* 276 */         return this;
/*     */       }
/*     */       
/* 279 */       if (operands.isEmpty())
/*     */       {
/* 281 */         return NONE;
/*     */       }
/*     */       
/* 284 */       SemanticContext result = operands.get(0);
/* 285 */       for (int i = 1; i < operands.size(); i++) {
/* 286 */         result = SemanticContext.and(result, operands.get(i));
/*     */       }
/*     */       
/* 289 */       return result;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 294 */       return Utils.join(Arrays.<SemanticContext>asList(this.opnds).iterator(), "&&");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class OR
/*     */     extends Operator
/*     */   {
/*     */     public final SemanticContext[] opnds;
/*     */ 
/*     */     
/*     */     public OR(SemanticContext a, SemanticContext b) {
/* 306 */       Set<SemanticContext> operands = new HashSet<>();
/* 307 */       if (a instanceof OR) { operands.addAll(Arrays.asList(((OR)a).opnds)); }
/* 308 */       else { operands.add(a); }
/* 309 */        if (b instanceof OR) { operands.addAll(Arrays.asList(((OR)b).opnds)); }
/* 310 */       else { operands.add(b); }
/*     */       
/* 312 */       List<SemanticContext.PrecedencePredicate> precedencePredicates = SemanticContext.filterPrecedencePredicates(operands);
/* 313 */       if (!precedencePredicates.isEmpty()) {
/*     */         
/* 315 */         SemanticContext.PrecedencePredicate reduced = Collections.<SemanticContext.PrecedencePredicate>max(precedencePredicates);
/* 316 */         operands.add(reduced);
/*     */       } 
/*     */       
/* 319 */       this.opnds = operands.<SemanticContext>toArray(new SemanticContext[operands.size()]);
/*     */     }
/*     */ 
/*     */     
/*     */     public Collection<SemanticContext> getOperands() {
/* 324 */       return Arrays.asList(this.opnds);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object obj) {
/* 329 */       if (this == obj) return true; 
/* 330 */       if (!(obj instanceof OR)) return false; 
/* 331 */       OR other = (OR)obj;
/* 332 */       return Arrays.equals((Object[])this.opnds, (Object[])other.opnds);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 337 */       return MurmurHash.hashCode((Object[])this.opnds, OR.class.hashCode());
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
/*     */     public boolean eval(Recognizer<?, ?> parser, RuleContext parserCallStack) {
/* 349 */       for (SemanticContext opnd : this.opnds) {
/* 350 */         if (opnd.eval(parser, parserCallStack)) return true; 
/*     */       } 
/* 352 */       return false;
/*     */     }
/*     */     
/*     */     public SemanticContext evalPrecedence(Recognizer<?, ?> parser, RuleContext parserCallStack) {
/*     */       int j;
/* 357 */       boolean differs = false;
/* 358 */       List<SemanticContext> operands = new ArrayList<>();
/* 359 */       for (SemanticContext context : this.opnds) {
/* 360 */         SemanticContext evaluated = context.evalPrecedence(parser, parserCallStack);
/* 361 */         j = differs | ((evaluated != context) ? 1 : 0);
/* 362 */         if (evaluated == NONE)
/*     */         {
/* 364 */           return NONE;
/*     */         }
/* 366 */         if (evaluated != null)
/*     */         {
/* 368 */           operands.add(evaluated);
/*     */         }
/*     */       } 
/*     */       
/* 372 */       if (j == 0) {
/* 373 */         return this;
/*     */       }
/*     */       
/* 376 */       if (operands.isEmpty())
/*     */       {
/* 378 */         return null;
/*     */       }
/*     */       
/* 381 */       SemanticContext result = operands.get(0);
/* 382 */       for (int i = 1; i < operands.size(); i++) {
/* 383 */         result = SemanticContext.or(result, operands.get(i));
/*     */       }
/*     */       
/* 386 */       return result;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 391 */       return Utils.join(Arrays.<SemanticContext>asList(this.opnds).iterator(), "||");
/*     */     }
/*     */   }
/*     */   
/*     */   public static SemanticContext and(SemanticContext a, SemanticContext b) {
/* 396 */     if (a == null || a == NONE) return b; 
/* 397 */     if (b == null || b == NONE) return a; 
/* 398 */     AND result = new AND(a, b);
/* 399 */     if (result.opnds.length == 1) {
/* 400 */       return result.opnds[0];
/*     */     }
/*     */     
/* 403 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static SemanticContext or(SemanticContext a, SemanticContext b) {
/* 411 */     if (a == null) return b; 
/* 412 */     if (b == null) return a; 
/* 413 */     if (a == NONE || b == NONE) return NONE; 
/* 414 */     OR result = new OR(a, b);
/* 415 */     if (result.opnds.length == 1) {
/* 416 */       return result.opnds[0];
/*     */     }
/*     */     
/* 419 */     return result;
/*     */   }
/*     */   
/*     */   private static List<PrecedencePredicate> filterPrecedencePredicates(Collection<? extends SemanticContext> collection) {
/* 423 */     ArrayList<PrecedencePredicate> result = null;
/* 424 */     for (Iterator<? extends SemanticContext> iterator = collection.iterator(); iterator.hasNext(); ) {
/* 425 */       SemanticContext context = iterator.next();
/* 426 */       if (context instanceof PrecedencePredicate) {
/* 427 */         if (result == null) {
/* 428 */           result = new ArrayList<>();
/*     */         }
/*     */         
/* 431 */         result.add((PrecedencePredicate)context);
/* 432 */         iterator.remove();
/*     */       } 
/*     */     } 
/*     */     
/* 436 */     if (result == null) {
/* 437 */       return Collections.emptyList();
/*     */     }
/*     */     
/* 440 */     return result;
/*     */   }
/*     */   
/*     */   public abstract boolean eval(Recognizer<?, ?> paramRecognizer, RuleContext paramRuleContext);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\SemanticContext.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */