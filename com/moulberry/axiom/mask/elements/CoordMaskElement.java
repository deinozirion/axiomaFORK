/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ import net.minecraft.class_2350;
/*    */ 
/*    */ public class CoordMaskElement
/*    */   implements MaskElement {
/*    */   private final class_2350.class_2351 axis;
/*    */   private final int value;
/*    */   private final int comparison;
/*    */   
/*    */   public CoordMaskElement(class_2350.class_2351 axis, int value, int comparison) {
/* 15 */     this.axis = axis;
/* 16 */     this.value = value;
/* 17 */     this.comparison = comparison;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 22 */     int coord = this.axis.method_10173(x, y, z);
/* 23 */     switch (this.comparison) { case 0: return 
/* 24 */           (coord == this.value);
/* 25 */       case 1: return (coord != this.value);
/* 26 */       case 2: return (coord < this.value);
/* 27 */       case 3: return (coord > this.value);
/* 28 */       case 4: return (coord <= this.value);
/* 29 */       case 5: return (coord >= this.value); }
/* 30 */      throw new FaultyImplementationError();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getComparison() {
/* 35 */     return this.comparison;
/*    */   }
/*    */   
/*    */   public int getValue() {
/* 39 */     return this.value;
/*    */   }
/*    */   
/*    */   public class_2350.class_2351 getAxis() {
/* 43 */     return this.axis;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\CoordMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */