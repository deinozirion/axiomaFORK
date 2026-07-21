/*    */ package com.moulberry.axiom.editor;public final class ButtonSpacingSpec extends Record { private final int buttonsPerRow; private final float spacingX; private final float spacingY;
/*    */   
/*  3 */   public ButtonSpacingSpec(int buttonsPerRow, float spacingX, float spacingY) { this.buttonsPerRow = buttonsPerRow; this.spacingX = spacingX; this.spacingY = spacingY; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/ButtonSpacingSpec;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #3	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*  3 */     //   0	7	0	this	Lcom/moulberry/axiom/editor/ButtonSpacingSpec; } public int buttonsPerRow() { return this.buttonsPerRow; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/ButtonSpacingSpec;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #3	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/ButtonSpacingSpec; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/ButtonSpacingSpec;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #3	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/editor/ButtonSpacingSpec;
/*  3 */     //   0	8	1	o	Ljava/lang/Object; } public float spacingX() { return this.spacingX; } public float spacingY() { return this.spacingY; }
/*    */    public static ButtonSpacingSpec calculate(float availableSpace, float sizeX, int maxItems, float maxSpacing, boolean center) {
/*    */     float f1;
/*  6 */     int buttonsPerRow = (int)Math.floor((availableSpace / sizeX));
/*  7 */     if (maxItems > 0 && buttonsPerRow > maxItems) buttonsPerRow = maxItems;
/*    */ 
/*    */     
/* 10 */     if (buttonsPerRow <= 1) {
/* 11 */       buttonsPerRow = 1;
/* 12 */       f1 = 0.0F;
/*    */     } else {
/* 14 */       f1 = (availableSpace - buttonsPerRow * sizeX) / (buttonsPerRow + (center ? 1 : -1));
/*    */       
/* 16 */       while (f1 < 2.0F && buttonsPerRow > 1) {
/* 17 */         buttonsPerRow--;
/* 18 */         f1 = (availableSpace - buttonsPerRow * sizeX) / (buttonsPerRow + (center ? 1 : -1));
/*    */       } 
/*    */       
/* 21 */       if (f1 > maxSpacing) f1 = maxSpacing;
/*    */     
/*    */     } 
/* 24 */     if (buttonsPerRow == 1) {
/* 25 */       if (center) {
/* 26 */         f1 = availableSpace / 2.0F - sizeX / 2.0F;
/*    */       } else {
/* 28 */         f1 = 0.0F;
/*    */       } 
/*    */     }
/*    */     
/* 32 */     float spacingY = f1;
/* 33 */     if (buttonsPerRow == 1) {
/* 34 */       spacingY = 2.0F;
/* 35 */     } else if (spacingY < 2.0F) {
/* 36 */       spacingY = 2.0F;
/*    */     } 
/*    */     
/* 39 */     if (center) {
/* 40 */       return new ButtonSpacingSpec(buttonsPerRow, f1, spacingY);
/*    */     }
/* 42 */     return new ButtonSpacingSpec(buttonsPerRow, (float)Math.floor(f1), (float)Math.floor(spacingY));
/*    */   } }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\ButtonSpacingSpec.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */