/*    */ package com.moulberry.axiom.pather.async;
/*    */ 
/*    */ public class AsyncToolPatherCombined
/*    */   implements AsyncToolPather {
/*    */   private final AsyncToolPather one;
/*    */   private final AsyncToolPather two;
/*    */   
/*    */   public AsyncToolPatherCombined(AsyncToolPather one, AsyncToolPather two) {
/*  9 */     this.one = one;
/* 10 */     this.two = two;
/*    */   }
/*    */ 
/*    */   
/*    */   public void update() {
/* 15 */     this.one.update();
/* 16 */     this.two.update();
/*    */   }
/*    */ 
/*    */   
/*    */   public void acceptInitial(long position) {
/* 21 */     this.one.acceptInitial(position);
/* 22 */     this.two.acceptInitial(position);
/*    */   }
/*    */ 
/*    */   
/*    */   public void accept(long[] positions) {
/* 27 */     this.one.accept(positions);
/* 28 */     this.two.accept(positions);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\pather\async\AsyncToolPatherCombined.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */