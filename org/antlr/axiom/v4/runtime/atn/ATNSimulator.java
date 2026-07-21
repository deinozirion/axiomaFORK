/*     */ package org.antlr.axiom.v4.runtime.atn;
/*     */ 
/*     */ import java.util.IdentityHashMap;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import org.antlr.axiom.v4.runtime.dfa.DFAState;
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
/*     */ public abstract class ATNSimulator
/*     */ {
/*     */   @Deprecated
/*  23 */   public static final int SERIALIZED_VERSION = ATNDeserializer.SERIALIZED_VERSION;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*  33 */   public static final UUID SERIALIZED_UUID = ATNDeserializer.SERIALIZED_UUID;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  65 */   public static final DFAState ERROR = new DFAState(new ATNConfigSet()); static {
/*  66 */     ERROR.stateNumber = Integer.MAX_VALUE;
/*     */   }
/*     */   public final ATN atn;
/*     */   protected final PredictionContextCache sharedContextCache;
/*     */   
/*     */   public ATNSimulator(ATN atn, PredictionContextCache sharedContextCache) {
/*  72 */     this.atn = atn;
/*  73 */     this.sharedContextCache = sharedContextCache;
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
/*     */   public void clearDFA() {
/*  90 */     throw new UnsupportedOperationException("This ATN simulator does not support clearing the DFA.");
/*     */   }
/*     */   
/*     */   public PredictionContextCache getSharedContextCache() {
/*  94 */     return this.sharedContextCache;
/*     */   }
/*     */   
/*     */   public PredictionContext getCachedContext(PredictionContext context) {
/*  98 */     if (this.sharedContextCache == null) return context;
/*     */     
/* 100 */     synchronized (this.sharedContextCache) {
/* 101 */       IdentityHashMap<PredictionContext, PredictionContext> visited = new IdentityHashMap<>();
/*     */       
/* 103 */       return PredictionContext.getCachedContext(context, this.sharedContextCache, visited);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static ATN deserialize(char[] data) {
/* 114 */     return (new ATNDeserializer()).deserialize(data);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static void checkCondition(boolean condition) {
/* 122 */     (new ATNDeserializer()).checkCondition(condition);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static void checkCondition(boolean condition, String message) {
/* 130 */     (new ATNDeserializer()).checkCondition(condition, message);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static int toInt(char c) {
/* 138 */     return ATNDeserializer.toInt(c);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static int toInt32(char[] data, int offset) {
/* 146 */     return ATNDeserializer.toInt32(data, offset);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static long toLong(char[] data, int offset) {
/* 154 */     return ATNDeserializer.toLong(data, offset);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static UUID toUUID(char[] data, int offset) {
/* 162 */     return ATNDeserializer.toUUID(data, offset);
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
/*     */   @Deprecated
/*     */   public static Transition edgeFactory(ATN atn, int type, int src, int trg, int arg1, int arg2, int arg3, List<IntervalSet> sets) {
/* 175 */     return (new ATNDeserializer()).edgeFactory(atn, type, src, trg, arg1, arg2, arg3, sets);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static ATNState stateFactory(int type, int ruleIndex) {
/* 183 */     return (new ATNDeserializer()).stateFactory(type, ruleIndex);
/*     */   }
/*     */   
/*     */   public abstract void reset();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\ATNSimulator.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */