/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ import net.minecraft.class_243;
/*    */ 
/*    */ public class AngleMaskElement
/*    */   implements MaskElement
/*    */ {
/*    */   private final int angle;
/*    */   private final int comparison;
/*    */   
/*    */   public AngleMaskElement(int angle, int comparison) {
/* 15 */     this.angle = angle;
/* 16 */     this.comparison = comparison;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 21 */     class_243 vec = context.getAngleVector(x, y, z);
/* 22 */     if (vec == class_243.field_1353) {
/* 23 */       return false;
/*    */     }
/*    */     
/* 26 */     double horz = Math.sqrt(vec.field_1352 * vec.field_1352 + vec.field_1350 * vec.field_1350);
/* 27 */     int angle = (int)Math.round(Math.toDegrees(Math.atan2(vec.field_1351, horz)));
/*    */     
/* 29 */     switch (this.comparison) { case 0: return 
/* 30 */           (angle == this.angle);
/* 31 */       case 1: return (angle != this.angle);
/* 32 */       case 2: return (angle < this.angle);
/* 33 */       case 3: return (angle > this.angle);
/* 34 */       case 4: return (angle <= this.angle);
/* 35 */       case 5: return (angle >= this.angle); }
/* 36 */      throw new FaultyImplementationError();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getComparison() {
/* 41 */     return this.comparison;
/*    */   }
/*    */   
/*    */   public int getAngle() {
/* 45 */     return this.angle;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\AngleMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */