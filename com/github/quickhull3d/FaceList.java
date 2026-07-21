/*    */ package com.github.quickhull3d;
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
/*    */ 
/*    */ 
/*    */ class FaceList
/*    */ {
/*    */   private Face head;
/*    */   private Face tail;
/*    */   
/*    */   public void clear() {
/* 38 */     this.head = this.tail = null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void add(Face vtx) {
/* 45 */     if (this.head == null) {
/* 46 */       this.head = vtx;
/*    */     } else {
/* 48 */       this.tail.next = vtx;
/*    */     } 
/* 50 */     vtx.next = null;
/* 51 */     this.tail = vtx;
/*    */   }
/*    */   
/*    */   public Face first() {
/* 55 */     return this.head;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isEmpty() {
/* 62 */     return (this.head == null);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\quickhull3d\FaceList.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */