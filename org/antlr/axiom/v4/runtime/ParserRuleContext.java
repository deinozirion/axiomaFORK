/*     */ package org.antlr.axiom.v4.runtime;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import org.antlr.axiom.v4.runtime.misc.Interval;
/*     */ import org.antlr.axiom.v4.runtime.tree.ErrorNode;
/*     */ import org.antlr.axiom.v4.runtime.tree.ErrorNodeImpl;
/*     */ import org.antlr.axiom.v4.runtime.tree.ParseTree;
/*     */ import org.antlr.axiom.v4.runtime.tree.ParseTreeListener;
/*     */ import org.antlr.axiom.v4.runtime.tree.TerminalNode;
/*     */ import org.antlr.axiom.v4.runtime.tree.TerminalNodeImpl;
/*     */ import org.antlr.axiom.v4.runtime.tree.Tree;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ParserRuleContext
/*     */   extends RuleContext
/*     */ {
/*     */   public List<ParseTree> children;
/*     */   public Token start;
/*     */   public Token stop;
/*     */   public RecognitionException exception;
/*     */   
/*     */   public ParserRuleContext() {}
/*     */   
/*     */   public void copyFrom(ParserRuleContext ctx) {
/*  94 */     this.parent = ctx.parent;
/*  95 */     this.invokingState = ctx.invokingState;
/*     */     
/*  97 */     this.start = ctx.start;
/*  98 */     this.stop = ctx.stop;
/*     */ 
/*     */     
/* 101 */     if (ctx.children != null) {
/* 102 */       this.children = new ArrayList<>();
/*     */       
/* 104 */       for (ParseTree child : ctx.children) {
/* 105 */         if (child instanceof ErrorNode) {
/* 106 */           addChild((TerminalNode)child);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public ParserRuleContext(ParserRuleContext parent, int invokingStateNumber) {
/* 113 */     super(parent, invokingStateNumber);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void enterRule(ParseTreeListener listener) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exitRule(ParseTreeListener listener) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <T extends ParseTree> T addAnyChild(T t) {
/* 133 */     if (this.children == null) this.children = new ArrayList<>(); 
/* 134 */     this.children.add((ParseTree)t);
/* 135 */     return t;
/*     */   }
/*     */   
/*     */   public RuleContext addChild(RuleContext ruleInvocation) {
/* 139 */     return addAnyChild(ruleInvocation);
/*     */   }
/*     */ 
/*     */   
/*     */   public TerminalNode addChild(TerminalNode t) {
/* 144 */     t.setParent(this);
/* 145 */     return addAnyChild(t);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ErrorNode addErrorNode(ErrorNode errorNode) {
/* 153 */     errorNode.setParent(this);
/* 154 */     return addAnyChild(errorNode);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public TerminalNode addChild(Token matchedToken) {
/* 164 */     TerminalNodeImpl t = new TerminalNodeImpl(matchedToken);
/* 165 */     addAnyChild(t);
/* 166 */     t.setParent(this);
/* 167 */     return (TerminalNode)t;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public ErrorNode addErrorNode(Token badToken) {
/* 177 */     ErrorNodeImpl t = new ErrorNodeImpl(badToken);
/* 178 */     addAnyChild(t);
/* 179 */     t.setParent(this);
/* 180 */     return (ErrorNode)t;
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
/*     */   public void removeLastChild() {
/* 193 */     if (this.children != null) {
/* 194 */       this.children.remove(this.children.size() - 1);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ParserRuleContext getParent() {
/* 201 */     return (ParserRuleContext)super.getParent();
/*     */   }
/*     */ 
/*     */   
/*     */   public ParseTree getChild(int i) {
/* 206 */     return (this.children != null && i >= 0 && i < this.children.size()) ? this.children.get(i) : null;
/*     */   }
/*     */   
/*     */   public <T extends ParseTree> T getChild(Class<? extends T> ctxType, int i) {
/* 210 */     if (this.children == null || i < 0 || i >= this.children.size()) {
/* 211 */       return null;
/*     */     }
/*     */     
/* 214 */     int j = -1;
/* 215 */     for (ParseTree o : this.children) {
/*     */       
/* 217 */       j++;
/* 218 */       if (ctxType.isInstance(o) && j == i) {
/* 219 */         return ctxType.cast(o);
/*     */       }
/*     */     } 
/*     */     
/* 223 */     return null;
/*     */   }
/*     */   
/*     */   public TerminalNode getToken(int ttype, int i) {
/* 227 */     if (this.children == null || i < 0 || i >= this.children.size()) {
/* 228 */       return null;
/*     */     }
/*     */     
/* 231 */     int j = -1;
/* 232 */     for (ParseTree o : this.children) {
/* 233 */       if (o instanceof TerminalNode) {
/* 234 */         TerminalNode tnode = (TerminalNode)o;
/* 235 */         Token symbol = tnode.getSymbol();
/*     */         
/* 237 */         j++;
/* 238 */         if (symbol.getType() == ttype && j == i) {
/* 239 */           return tnode;
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 245 */     return null;
/*     */   }
/*     */   
/*     */   public List<TerminalNode> getTokens(int ttype) {
/* 249 */     if (this.children == null) {
/* 250 */       return Collections.emptyList();
/*     */     }
/*     */     
/* 253 */     List<TerminalNode> tokens = null;
/* 254 */     for (ParseTree o : this.children) {
/* 255 */       if (o instanceof TerminalNode) {
/* 256 */         TerminalNode tnode = (TerminalNode)o;
/* 257 */         Token symbol = tnode.getSymbol();
/* 258 */         if (symbol.getType() == ttype) {
/* 259 */           if (tokens == null) {
/* 260 */             tokens = new ArrayList<>();
/*     */           }
/* 262 */           tokens.add(tnode);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 267 */     if (tokens == null) {
/* 268 */       return Collections.emptyList();
/*     */     }
/*     */     
/* 271 */     return tokens;
/*     */   }
/*     */   
/*     */   public <T extends ParserRuleContext> T getRuleContext(Class<? extends T> ctxType, int i) {
/* 275 */     return (T)getChild(ctxType, i);
/*     */   }
/*     */   
/*     */   public <T extends ParserRuleContext> List<T> getRuleContexts(Class<? extends T> ctxType) {
/* 279 */     if (this.children == null) {
/* 280 */       return Collections.emptyList();
/*     */     }
/*     */     
/* 283 */     List<T> contexts = null;
/* 284 */     for (ParseTree o : this.children) {
/* 285 */       if (ctxType.isInstance(o)) {
/* 286 */         if (contexts == null) {
/* 287 */           contexts = new ArrayList<>();
/*     */         }
/*     */         
/* 290 */         contexts.add(ctxType.cast(o));
/*     */       } 
/*     */     } 
/*     */     
/* 294 */     if (contexts == null) {
/* 295 */       return Collections.emptyList();
/*     */     }
/*     */     
/* 298 */     return contexts;
/*     */   }
/*     */   
/*     */   public int getChildCount() {
/* 302 */     return (this.children != null) ? this.children.size() : 0;
/*     */   }
/*     */   
/*     */   public Interval getSourceInterval() {
/* 306 */     if (this.start == null) {
/* 307 */       return Interval.INVALID;
/*     */     }
/* 309 */     if (this.stop == null || this.stop.getTokenIndex() < this.start.getTokenIndex()) {
/* 310 */       return Interval.of(this.start.getTokenIndex(), this.start.getTokenIndex() - 1);
/*     */     }
/* 312 */     return Interval.of(this.start.getTokenIndex(), this.stop.getTokenIndex());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Token getStart() {
/* 320 */     return this.start;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Token getStop() {
/* 326 */     return this.stop;
/*     */   }
/*     */   
/*     */   public String toInfoString(Parser recognizer) {
/* 330 */     List<String> rules = recognizer.getRuleInvocationStack(this);
/* 331 */     Collections.reverse(rules);
/* 332 */     return "ParserRuleContext" + rules + "{start=" + this.start + ", stop=" + this.stop + '}';
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\ParserRuleContext.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */