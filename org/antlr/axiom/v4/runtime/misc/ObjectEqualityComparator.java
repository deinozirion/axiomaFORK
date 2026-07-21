/*    */ package org.antlr.axiom.v4.runtime.misc;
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
/*    */ public final class ObjectEqualityComparator
/*    */   extends AbstractEqualityComparator<Object>
/*    */ {
/* 15 */   public static final ObjectEqualityComparator INSTANCE = new ObjectEqualityComparator();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int hashCode(Object obj) {
/* 25 */     if (obj == null) {
/* 26 */       return 0;
/*    */     }
/*    */     
/* 29 */     return obj.hashCode();
/*    */   }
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
/*    */   public boolean equals(Object a, Object b) {
/* 43 */     if (a == null) {
/* 44 */       return (b == null);
/*    */     }
/*    */     
/* 47 */     return a.equals(b);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\misc\ObjectEqualityComparator.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */