/*    */ package com.moulberry.axiom.buildertools;
/*    */ 
/*    */ import net.minecraft.class_2350;
/*    */ 
/*    */ public class PendingAction
/*    */ {
/*  7 */   public int moveX = 0;
/*  8 */   public int moveY = 0;
/*  9 */   public int moveZ = 0;
/*    */   
/* 11 */   public int rotateY = 0;
/*    */   
/*    */   public boolean flipX = false;
/*    */   public boolean flipY = false;
/*    */   public boolean flipZ = false;
/*    */   
/*    */   public void reset() {
/* 18 */     this.moveX = 0;
/* 19 */     this.moveY = 0;
/* 20 */     this.moveZ = 0;
/*    */     
/* 22 */     this.rotateY = 0;
/*    */     
/* 24 */     this.flipX = false;
/* 25 */     this.flipY = false;
/* 26 */     this.flipZ = false;
/*    */   }
/*    */   
/*    */   public void move(class_2350 direction, int amount) {
/* 30 */     this.moveX += direction.method_10148() * amount;
/* 31 */     this.moveY += direction.method_10164() * amount;
/* 32 */     this.moveZ += direction.method_10165() * amount;
/*    */   }
/*    */   
/*    */   public void move(int x, int y, int z) {
/* 36 */     this.moveX += x;
/* 37 */     this.moveY += y;
/* 38 */     this.moveZ += z;
/*    */   }
/*    */   
/*    */   public void rotateY(int count) {
/* 42 */     if (this.flipX != this.flipZ) {
/* 43 */       this.rotateY -= count;
/*    */     } else {
/* 45 */       this.rotateY += count;
/*    */     } 
/*    */   }
/*    */   
/*    */   public void flipX() {
/* 50 */     this.flipX = !this.flipX;
/*    */   }
/*    */   
/*    */   public void flipY() {
/* 54 */     this.flipY = !this.flipY;
/*    */   }
/*    */   
/*    */   public void flipZ() {
/* 58 */     this.flipZ = !this.flipZ;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\buildertools\PendingAction.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */