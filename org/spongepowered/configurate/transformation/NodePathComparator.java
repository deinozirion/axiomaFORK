/*    */ package org.spongepowered.configurate.transformation;
/*    */ 
/*    */ import java.util.Comparator;
/*    */ import org.spongepowered.configurate.NodePath;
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
/*    */ final class NodePathComparator
/*    */   implements Comparator<NodePath>
/*    */ {
/* 27 */   static final NodePathComparator INSTANCE = new NodePathComparator();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int compare(NodePath pathA, NodePath pathB) {
/* 34 */     for (int i = 0; i < Math.min(pathA.size(), pathB.size()); i++) {
/* 35 */       Object a = pathA.get(i);
/* 36 */       Object b = pathB.get(i);
/*    */       
/* 38 */       if (a == ConfigurationTransformation.WILDCARD_OBJECT || b == ConfigurationTransformation.WILDCARD_OBJECT) {
/* 39 */         if (a != ConfigurationTransformation.WILDCARD_OBJECT || b != ConfigurationTransformation.WILDCARD_OBJECT) {
/* 40 */           return (a == ConfigurationTransformation.WILDCARD_OBJECT) ? 1 : -1;
/*    */         }
/*    */       }
/* 43 */       else if (a instanceof Comparable) {
/*    */         
/* 45 */         int comp = ((Comparable<Object>)a).compareTo(b);
/* 46 */         if (comp != 0) {
/* 47 */           return comp;
/*    */         }
/*    */       } else {
/* 50 */         return a.equals(b) ? 0 : Integer.compare(a.hashCode(), b.hashCode());
/*    */       } 
/*    */     } 
/*    */     
/* 54 */     return Integer.compare(pathB.size(), pathA.size());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\transformation\NodePathComparator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */