/*     */ package org.antlr.axiom.v4.runtime.atn;
/*     */ 
/*     */ import org.antlr.axiom.v4.runtime.Recognizer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ATNConfig
/*     */ {
/*     */   private static final int SUPPRESS_PRECEDENCE_FILTER = 1073741824;
/*     */   public final ATNState state;
/*     */   public final int alt;
/*     */   public PredictionContext context;
/*     */   public int reachesIntoOuterContext;
/*     */   public final SemanticContext semanticContext;
/*     */   
/*     */   public ATNConfig(ATNConfig old) {
/*  68 */     this.state = old.state;
/*  69 */     this.alt = old.alt;
/*  70 */     this.context = old.context;
/*  71 */     this.semanticContext = old.semanticContext;
/*  72 */     this.reachesIntoOuterContext = old.reachesIntoOuterContext;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ATNConfig(ATNState state, int alt, PredictionContext context) {
/*  79 */     this(state, alt, context, SemanticContext.NONE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ATNConfig(ATNState state, int alt, PredictionContext context, SemanticContext semanticContext) {
/*  87 */     this.state = state;
/*  88 */     this.alt = alt;
/*  89 */     this.context = context;
/*  90 */     this.semanticContext = semanticContext;
/*     */   }
/*     */   
/*     */   public ATNConfig(ATNConfig c, ATNState state) {
/*  94 */     this(c, state, c.context, c.semanticContext);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ATNConfig(ATNConfig c, ATNState state, SemanticContext semanticContext) {
/* 100 */     this(c, state, c.context, semanticContext);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ATNConfig(ATNConfig c, SemanticContext semanticContext) {
/* 106 */     this(c, c.state, c.context, semanticContext);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ATNConfig(ATNConfig c, ATNState state, PredictionContext context) {
/* 112 */     this(c, state, context, c.semanticContext);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ATNConfig(ATNConfig c, ATNState state, PredictionContext context, SemanticContext semanticContext) {
/* 119 */     this.state = state;
/* 120 */     this.alt = c.alt;
/* 121 */     this.context = context;
/* 122 */     this.semanticContext = semanticContext;
/* 123 */     this.reachesIntoOuterContext = c.reachesIntoOuterContext;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getOuterContextDepth() {
/* 132 */     return this.reachesIntoOuterContext & 0xBFFFFFFF;
/*     */   }
/*     */   
/*     */   public final boolean isPrecedenceFilterSuppressed() {
/* 136 */     return ((this.reachesIntoOuterContext & 0x40000000) != 0);
/*     */   }
/*     */   
/*     */   public final void setPrecedenceFilterSuppressed(boolean value) {
/* 140 */     if (value) {
/* 141 */       this.reachesIntoOuterContext |= 0x40000000;
/*     */     } else {
/*     */       
/* 144 */       this.reachesIntoOuterContext &= 0xBFFFFFFF;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 154 */     if (!(o instanceof ATNConfig)) {
/* 155 */       return false;
/*     */     }
/*     */     
/* 158 */     return equals((ATNConfig)o);
/*     */   }
/*     */   
/*     */   public boolean equals(ATNConfig other) {
/* 162 */     if (this == other) {
/* 163 */       return true;
/*     */     }
/* 165 */     if (other == null) {
/* 166 */       return false;
/*     */     }
/*     */     
/* 169 */     return (this.state.stateNumber == other.state.stateNumber && this.alt == other.alt && (this.context == other.context || (this.context != null && this.context
/*     */       
/* 171 */       .equals(other.context))) && this.semanticContext
/* 172 */       .equals(other.semanticContext) && 
/* 173 */       isPrecedenceFilterSuppressed() == other.isPrecedenceFilterSuppressed());
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 178 */     int hashCode = MurmurHash.initialize(7);
/* 179 */     hashCode = MurmurHash.update(hashCode, this.state.stateNumber);
/* 180 */     hashCode = MurmurHash.update(hashCode, this.alt);
/* 181 */     hashCode = MurmurHash.update(hashCode, this.context);
/* 182 */     hashCode = MurmurHash.update(hashCode, this.semanticContext);
/* 183 */     hashCode = MurmurHash.finish(hashCode, 4);
/* 184 */     return hashCode;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 189 */     return toString(null, true);
/*     */   }
/*     */   
/*     */   public String toString(Recognizer<?, ?> recog, boolean showAlt) {
/* 193 */     StringBuilder buf = new StringBuilder();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 198 */     buf.append('(');
/* 199 */     buf.append(this.state);
/* 200 */     if (showAlt) {
/* 201 */       buf.append(",");
/* 202 */       buf.append(this.alt);
/*     */     } 
/* 204 */     if (this.context != null) {
/* 205 */       buf.append(",[");
/* 206 */       buf.append(this.context.toString());
/* 207 */       buf.append("]");
/*     */     } 
/* 209 */     if (this.semanticContext != null && this.semanticContext != SemanticContext.NONE) {
/* 210 */       buf.append(",");
/* 211 */       buf.append(this.semanticContext);
/*     */     } 
/* 213 */     if (getOuterContextDepth() > 0) {
/* 214 */       buf.append(",up=").append(getOuterContextDepth());
/*     */     }
/* 216 */     buf.append(')');
/* 217 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\ATNConfig.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */