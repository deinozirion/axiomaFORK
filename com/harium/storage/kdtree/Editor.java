/*    */ package com.harium.storage.kdtree;
/*    */ 
/*    */ import com.harium.storage.kdtree.exception.KeyDuplicateException;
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
/*    */ public interface Editor<T>
/*    */ {
/*    */   T edit(T paramT);
/*    */   
/*    */   public static abstract class BaseEditor<T>
/*    */     implements Editor<T>
/*    */   {
/*    */     final T val;
/*    */     
/*    */     public BaseEditor(T val) {
/* 35 */       this.val = val;
/*    */     }
/*    */     
/*    */     public abstract T edit(T param1T);
/*    */   }
/*    */   
/*    */   public static class Inserter<T> extends BaseEditor<T> {
/*    */     public Inserter(T val) {
/* 43 */       super(val);
/*    */     }
/*    */     
/*    */     public T edit(T current) {
/* 47 */       if (current == null) {
/* 48 */         return this.val;
/*    */       }
/* 50 */       throw new KeyDuplicateException();
/*    */     }
/*    */   }
/*    */   
/*    */   public static class OptionalInserter<T> extends BaseEditor<T> {
/*    */     public OptionalInserter(T val) {
/* 56 */       super(val);
/*    */     }
/*    */     
/*    */     public T edit(T current) {
/* 60 */       return (current == null) ? this.val : current;
/*    */     }
/*    */   }
/*    */   
/*    */   public static class Replacer<T> extends BaseEditor<T> {
/*    */     public Replacer(T val) {
/* 66 */       super(val);
/*    */     }
/*    */     
/*    */     public T edit(T current) {
/* 70 */       return this.val;
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\harium\storage\kdtree\Editor.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */