/*    */ package org.antlr.axiom.v4.runtime.tree;
/*    */ 
/*    */ import java.util.IdentityHashMap;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ParseTreeProperty<V>
/*    */ {
/* 29 */   protected Map<ParseTree, V> annotations = new IdentityHashMap<>();
/*    */   
/* 31 */   public V get(ParseTree node) { return this.annotations.get(node); }
/* 32 */   public void put(ParseTree node, V value) { this.annotations.put(node, value); } public V removeFrom(ParseTree node) {
/* 33 */     return this.annotations.remove(node);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\tree\ParseTreeProperty.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */