/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigRenderOptions;
/*     */ import com.typesafe.config.ConfigValueType;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class ConfigConcatenation
/*     */   extends AbstractConfigValue
/*     */   implements Unmergeable, Container
/*     */ {
/*     */   private final List<AbstractConfigValue> pieces;
/*     */   
/*     */   ConfigConcatenation(ConfigOrigin origin, List<AbstractConfigValue> pieces) {
/*  30 */     super(origin);
/*  31 */     this.pieces = pieces;
/*     */     
/*  33 */     if (pieces.size() < 2) {
/*  34 */       throw new ConfigException.BugOrBroken("Created concatenation with less than 2 items: " + this);
/*     */     }
/*     */     
/*  37 */     boolean hadUnmergeable = false;
/*  38 */     for (AbstractConfigValue p : pieces) {
/*  39 */       if (p instanceof ConfigConcatenation) {
/*  40 */         throw new ConfigException.BugOrBroken("ConfigConcatenation should never be nested: " + this);
/*     */       }
/*  42 */       if (p instanceof Unmergeable)
/*  43 */         hadUnmergeable = true; 
/*     */     } 
/*  45 */     if (!hadUnmergeable) {
/*  46 */       throw new ConfigException.BugOrBroken("Created concatenation without an unmergeable in it: " + this);
/*     */     }
/*     */   }
/*     */   
/*     */   private ConfigException.NotResolved notResolved() {
/*  51 */     return new ConfigException.NotResolved("need to Config#resolve(), see the API docs for Config#resolve(); substitution not resolved: " + this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigValueType valueType() {
/*  58 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   public Object unwrapped() {
/*  63 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   protected ConfigConcatenation newCopy(ConfigOrigin newOrigin) {
/*  68 */     return new ConfigConcatenation(newOrigin, this.pieces);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean ignoresFallbacks() {
/*  76 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<ConfigConcatenation> unmergedValues() {
/*  81 */     return Collections.singleton(this);
/*     */   }
/*     */   
/*     */   private static boolean isIgnoredWhitespace(AbstractConfigValue value) {
/*  85 */     return (value instanceof ConfigString && !((ConfigString)value).wasQuoted());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void join(ArrayList<AbstractConfigValue> builder, AbstractConfigValue origRight) {
/*  92 */     AbstractConfigValue left = builder.get(builder.size() - 1);
/*  93 */     AbstractConfigValue right = origRight;
/*     */ 
/*     */ 
/*     */     
/*  97 */     if (left instanceof com.typesafe.config.ConfigObject && right instanceof SimpleConfigList) {
/*  98 */       left = DefaultTransformer.transform(left, ConfigValueType.LIST);
/*  99 */     } else if (left instanceof SimpleConfigList && right instanceof com.typesafe.config.ConfigObject) {
/* 100 */       right = DefaultTransformer.transform(right, ConfigValueType.LIST);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 106 */     AbstractConfigValue joined = null;
/* 107 */     if (left instanceof com.typesafe.config.ConfigObject && right instanceof com.typesafe.config.ConfigObject) {
/* 108 */       joined = right.withFallback(left);
/* 109 */     } else if (left instanceof SimpleConfigList && right instanceof SimpleConfigList) {
/* 110 */       joined = ((SimpleConfigList)left).concatenate((SimpleConfigList)right);
/* 111 */     } else if ((left instanceof SimpleConfigList || left instanceof com.typesafe.config.ConfigObject) && 
/* 112 */       isIgnoredWhitespace(right)) {
/* 113 */       joined = left;
/*     */     } else {
/* 115 */       if (left instanceof ConfigConcatenation || right instanceof ConfigConcatenation)
/* 116 */         throw new ConfigException.BugOrBroken("unflattened ConfigConcatenation"); 
/* 117 */       if (!(left instanceof Unmergeable) && !(right instanceof Unmergeable)) {
/*     */ 
/*     */ 
/*     */         
/* 121 */         String s1 = left.transformToString();
/* 122 */         String s2 = right.transformToString();
/* 123 */         if (s1 == null || s2 == null) {
/* 124 */           throw new ConfigException.WrongType(left.origin(), "Cannot concatenate object or list with a non-object-or-list, " + left + " and " + right + " are not compatible");
/*     */         }
/*     */ 
/*     */         
/* 128 */         ConfigOrigin joinedOrigin = SimpleConfigOrigin.mergeOrigins(left.origin(), right
/* 129 */             .origin());
/* 130 */         joined = new ConfigString.Quoted(joinedOrigin, s1 + s2);
/*     */       } 
/*     */     } 
/*     */     
/* 134 */     if (joined == null) {
/* 135 */       builder.add(right);
/*     */     } else {
/* 137 */       builder.remove(builder.size() - 1);
/* 138 */       builder.add(joined);
/*     */     } 
/*     */   }
/*     */   
/*     */   static List<AbstractConfigValue> consolidate(List<AbstractConfigValue> pieces) {
/* 143 */     if (pieces.size() < 2) {
/* 144 */       return pieces;
/*     */     }
/* 146 */     List<AbstractConfigValue> flattened = new ArrayList<>(pieces.size());
/* 147 */     for (AbstractConfigValue v : pieces) {
/* 148 */       if (v instanceof ConfigConcatenation) {
/* 149 */         flattened.addAll(((ConfigConcatenation)v).pieces); continue;
/*     */       } 
/* 151 */       flattened.add(v);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 156 */     ArrayList<AbstractConfigValue> consolidated = new ArrayList<>(flattened.size());
/* 157 */     for (AbstractConfigValue v : flattened) {
/* 158 */       if (consolidated.isEmpty()) {
/* 159 */         consolidated.add(v); continue;
/*     */       } 
/* 161 */       join(consolidated, v);
/*     */     } 
/*     */     
/* 164 */     return consolidated;
/*     */   }
/*     */ 
/*     */   
/*     */   static AbstractConfigValue concatenate(List<AbstractConfigValue> pieces) {
/* 169 */     List<AbstractConfigValue> consolidated = consolidate(pieces);
/* 170 */     if (consolidated.isEmpty())
/* 171 */       return null; 
/* 172 */     if (consolidated.size() == 1) {
/* 173 */       return consolidated.get(0);
/*     */     }
/* 175 */     ConfigOrigin mergedOrigin = SimpleConfigOrigin.mergeOrigins(consolidated);
/* 176 */     return new ConfigConcatenation(mergedOrigin, consolidated);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ResolveResult<? extends AbstractConfigValue> resolveSubstitutions(ResolveContext context, ResolveSource source) throws AbstractConfigValue.NotPossibleToResolve {
/* 183 */     if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 184 */       int indent = context.depth() + 2;
/* 185 */       ConfigImpl.trace(indent - 1, "concatenation has " + this.pieces.size() + " pieces:");
/* 186 */       int count = 0;
/* 187 */       for (AbstractConfigValue v : this.pieces) {
/* 188 */         ConfigImpl.trace(indent, count + ": " + v);
/* 189 */         count++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 196 */     ResolveSource sourceWithParent = source;
/* 197 */     ResolveContext newContext = context;
/*     */     
/* 199 */     List<AbstractConfigValue> resolved = new ArrayList<>(this.pieces.size());
/* 200 */     for (AbstractConfigValue p : this.pieces) {
/*     */ 
/*     */       
/* 203 */       Path restriction = newContext.restrictToChild();
/*     */       
/* 205 */       ResolveResult<? extends AbstractConfigValue> result = newContext.unrestricted().resolve(p, sourceWithParent);
/* 206 */       V v = result.value;
/* 207 */       newContext = result.context.restrict(restriction);
/* 208 */       if (ConfigImpl.traceSubstitutionsEnabled())
/* 209 */         ConfigImpl.trace(context.depth(), "resolved concat piece to " + v); 
/* 210 */       if (v == null) {
/*     */         continue;
/*     */       }
/* 213 */       resolved.add((AbstractConfigValue)v);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 218 */     List<AbstractConfigValue> joined = consolidate(resolved);
/*     */ 
/*     */     
/* 221 */     if (joined.size() > 1 && context.options().getAllowUnresolved())
/* 222 */       return ResolveResult.make(newContext, new ConfigConcatenation(origin(), joined)); 
/* 223 */     if (joined.isEmpty())
/*     */     {
/* 225 */       return ResolveResult.make(newContext, null); } 
/* 226 */     if (joined.size() == 1) {
/* 227 */       return ResolveResult.make(newContext, joined.get(0));
/*     */     }
/* 229 */     throw new ConfigException.BugOrBroken("Bug in the library; resolved list was joined to too many values: " + joined);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   ResolveStatus resolveStatus() {
/* 235 */     return ResolveStatus.UNRESOLVED;
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigConcatenation replaceChild(AbstractConfigValue child, AbstractConfigValue replacement) {
/* 240 */     List<AbstractConfigValue> newPieces = replaceChildInList(this.pieces, child, replacement);
/* 241 */     if (newPieces == null) {
/* 242 */       return null;
/*     */     }
/* 244 */     return new ConfigConcatenation(origin(), newPieces);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasDescendant(AbstractConfigValue descendant) {
/* 249 */     return hasDescendantInList(this.pieces, descendant);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ConfigConcatenation relativized(Path prefix) {
/* 259 */     List<AbstractConfigValue> newPieces = new ArrayList<>();
/* 260 */     for (AbstractConfigValue p : this.pieces) {
/* 261 */       newPieces.add(p.relativized(prefix));
/*     */     }
/* 263 */     return new ConfigConcatenation(origin(), newPieces);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canEqual(Object other) {
/* 268 */     return other instanceof ConfigConcatenation;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 274 */     if (other instanceof ConfigConcatenation) {
/* 275 */       return (canEqual(other) && this.pieces.equals(((ConfigConcatenation)other).pieces));
/*     */     }
/* 277 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 284 */     return this.pieces.hashCode();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void render(StringBuilder sb, int indent, boolean atRoot, ConfigRenderOptions options) {
/* 289 */     for (AbstractConfigValue p : this.pieces)
/* 290 */       p.render(sb, indent, atRoot, options); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigConcatenation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */