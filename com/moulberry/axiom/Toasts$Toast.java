/*    */ package com.moulberry.axiom;
/*    */ public final class Toast extends Record { private final class_2561 text;
/*    */   private final class_2960 icon;
/*    */   private final int stripARGB;
/*    */   private final int toastId;
/*    */   private final int iconTexX;
/*    */   private final int iconTexY;
/*    */   private final int iconTexW;
/*    */   private final int iconTexH;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/Toasts$Toast;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #19	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/Toasts$Toast;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/Toasts$Toast;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #19	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/Toasts$Toast;
/*    */   }
/*    */   
/* 19 */   public Toast(class_2561 text, class_2960 icon, int stripARGB, int toastId, int iconTexX, int iconTexY, int iconTexW, int iconTexH) { this.text = text; this.icon = icon; this.stripARGB = stripARGB; this.toastId = toastId; this.iconTexX = iconTexX; this.iconTexY = iconTexY; this.iconTexW = iconTexW; this.iconTexH = iconTexH; } public class_2561 text() { return this.text; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/Toasts$Toast;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #19	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/Toasts$Toast;
/* 19 */     //   0	8	1	o	Ljava/lang/Object; } public class_2960 icon() { return this.icon; } public int stripARGB() { return this.stripARGB; } public int toastId() { return this.toastId; } public int iconTexX() { return this.iconTexX; } public int iconTexY() { return this.iconTexY; } public int iconTexW() { return this.iconTexW; } public int iconTexH() { return this.iconTexH; }
/*    */    }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\Toasts$Toast.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */