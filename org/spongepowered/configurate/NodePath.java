/*    */ package org.spongepowered.configurate;
/*    */ 
/*    */ import java.util.Collection;
/*    */ import java.util.Iterator;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface NodePath
/*    */   extends Iterable<Object>
/*    */ {
/*    */   static NodePath of(Object[] path) {
/* 37 */     if (path.length == 0) {
/* 38 */       return NodePathImpl.EMPTY;
/*    */     }
/* 40 */     return new NodePathImpl(path, true);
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
/*    */   static NodePath of(Collection<?> path) {
/* 52 */     if (path.isEmpty()) {
/* 53 */       return NodePathImpl.EMPTY;
/*    */     }
/* 55 */     return new NodePathImpl(path.toArray(), false);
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
/*    */   
/*    */   static NodePath path(Object... elements) {
/* 70 */     return of(elements);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static NodePath path() {
/* 80 */     return NodePathImpl.EMPTY;
/*    */   }
/*    */   
/*    */   Object get(int paramInt);
/*    */   
/*    */   int size();
/*    */   
/*    */   Object[] array();
/*    */   
/*    */   NodePath withAppendedChild(Object paramObject);
/*    */   
/*    */   NodePath with(int paramInt, Object paramObject) throws IndexOutOfBoundsException;
/*    */   
/*    */   NodePath plus(NodePath paramNodePath);
/*    */   
/*    */   Iterator<Object> iterator();
/*    */   
/*    */   NodePath copy();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\NodePath.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */