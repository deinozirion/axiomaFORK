/*     */ package org.antlr.axiom.v4.runtime;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import org.antlr.axiom.v4.runtime.misc.Interval;
/*     */ import org.antlr.axiom.v4.runtime.tree.ParseTree;
/*     */ import org.antlr.axiom.v4.runtime.tree.ParseTreeVisitor;
/*     */ import org.antlr.axiom.v4.runtime.tree.RuleNode;
/*     */ import org.antlr.axiom.v4.runtime.tree.Tree;
/*     */ import org.antlr.axiom.v4.runtime.tree.Trees;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RuleContext
/*     */   implements RuleNode
/*     */ {
/*  69 */   public static final ParserRuleContext EMPTY = new ParserRuleContext();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RuleContext parent;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  79 */   public int invokingState = -1;
/*     */ 
/*     */ 
/*     */   
/*     */   public RuleContext(RuleContext parent, int invokingState) {
/*  84 */     this.parent = parent;
/*     */     
/*  86 */     this.invokingState = invokingState;
/*     */   }
/*     */   
/*     */   public int depth() {
/*  90 */     int n = 0;
/*  91 */     RuleContext p = this;
/*  92 */     while (p != null) {
/*  93 */       p = p.parent;
/*  94 */       n++;
/*     */     } 
/*  96 */     return n;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 103 */     return (this.invokingState == -1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Interval getSourceInterval() {
/* 110 */     return Interval.INVALID;
/*     */   }
/*     */   
/*     */   public RuleContext getRuleContext() {
/* 114 */     return this;
/*     */   }
/*     */   public RuleContext getParent() {
/* 117 */     return this.parent;
/*     */   }
/*     */   public RuleContext getPayload() {
/* 120 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getText() {
/* 131 */     if (getChildCount() == 0) {
/* 132 */       return "";
/*     */     }
/*     */     
/* 135 */     StringBuilder builder = new StringBuilder();
/* 136 */     for (int i = 0; i < getChildCount(); i++) {
/* 137 */       builder.append(getChild(i).getText());
/*     */     }
/*     */     
/* 140 */     return builder.toString();
/*     */   }
/*     */   public int getRuleIndex() {
/* 143 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getAltNumber() {
/* 154 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAltNumber(int altNumber) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParent(RuleContext parent) {
/* 169 */     this.parent = parent;
/*     */   }
/*     */ 
/*     */   
/*     */   public ParseTree getChild(int i) {
/* 174 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getChildCount() {
/* 179 */     return 0;
/*     */   }
/*     */   
/*     */   public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
/* 183 */     return (T)visitor.visitChildren(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toStringTree(Parser recog) {
/* 191 */     return Trees.toStringTree((Tree)this, recog);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toStringTree(List<String> ruleNames) {
/* 198 */     return Trees.toStringTree((Tree)this, ruleNames);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toStringTree() {
/* 203 */     return toStringTree((List<String>)null);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 208 */     return toString((List<String>)null, (RuleContext)null);
/*     */   }
/*     */   
/*     */   public final String toString(Recognizer<?, ?> recog) {
/* 212 */     return toString(recog, ParserRuleContext.EMPTY);
/*     */   }
/*     */   
/*     */   public final String toString(List<String> ruleNames) {
/* 216 */     return toString(ruleNames, (RuleContext)null);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString(Recognizer<?, ?> recog, RuleContext stop) {
/* 221 */     String[] ruleNames = (recog != null) ? recog.getRuleNames() : null;
/* 222 */     List<String> ruleNamesList = (ruleNames != null) ? Arrays.<String>asList(ruleNames) : null;
/* 223 */     return toString(ruleNamesList, stop);
/*     */   }
/*     */   
/*     */   public String toString(List<String> ruleNames, RuleContext stop) {
/* 227 */     StringBuilder buf = new StringBuilder();
/* 228 */     RuleContext p = this;
/* 229 */     buf.append("[");
/* 230 */     while (p != null && p != stop) {
/* 231 */       if (ruleNames == null) {
/* 232 */         if (!p.isEmpty()) {
/* 233 */           buf.append(p.invokingState);
/*     */         }
/*     */       } else {
/*     */         
/* 237 */         int ruleIndex = p.getRuleIndex();
/* 238 */         String ruleName = (ruleIndex >= 0 && ruleIndex < ruleNames.size()) ? ruleNames.get(ruleIndex) : Integer.toString(ruleIndex);
/* 239 */         buf.append(ruleName);
/*     */       } 
/*     */       
/* 242 */       if (p.parent != null && (ruleNames != null || !p.parent.isEmpty())) {
/* 243 */         buf.append(" ");
/*     */       }
/*     */       
/* 246 */       p = p.parent;
/*     */     } 
/*     */     
/* 249 */     buf.append("]");
/* 250 */     return buf.toString();
/*     */   }
/*     */   
/*     */   public RuleContext() {}
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\RuleContext.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */