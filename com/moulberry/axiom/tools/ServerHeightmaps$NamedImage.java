/*    */ package com.moulberry.axiom.tools;
/*    */ 
/*    */ import com.moulberry.axiom.utils.AutoCleaningDynamicTexture;
/*    */ import java.awt.image.BufferedImage;
/*    */ import net.minecraft.class_1011;
/*    */ 
/*    */ 
/*    */ 
/*    */ final class NamedImage
/*    */   extends Record
/*    */ {
/*    */   private final String name;
/*    */   private final BufferedImage bufferedImage;
/*    */   private final AutoCleaningDynamicTexture texture;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/ServerHeightmaps$NamedImage;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #29	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/tools/ServerHeightmaps$NamedImage;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/ServerHeightmaps$NamedImage;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #29	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/tools/ServerHeightmaps$NamedImage;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/ServerHeightmaps$NamedImage;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #29	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/tools/ServerHeightmaps$NamedImage;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   private NamedImage(String name, BufferedImage bufferedImage, AutoCleaningDynamicTexture texture) {
/* 29 */     this.name = name; this.bufferedImage = bufferedImage; this.texture = texture; } public String name() { return this.name; } public BufferedImage bufferedImage() { return this.bufferedImage; } public AutoCleaningDynamicTexture texture() { return this.texture; }
/*    */    public NamedImage(String name, BufferedImage bufferedImage) {
/* 31 */     this(name, bufferedImage, createFromBufferedImage(bufferedImage));
/*    */   }
/*    */   
/*    */   private static AutoCleaningDynamicTexture createFromBufferedImage(BufferedImage bufferedImage) {
/* 35 */     int width = bufferedImage.getWidth();
/* 36 */     int height = bufferedImage.getHeight();
/*    */     
/* 38 */     class_1011 nativeImage = new class_1011(width, height, true);
/*    */     
/* 40 */     for (int x = 0; x < width; x++) {
/* 41 */       for (int y = 0; y < height; y++) {
/* 42 */         int argb = bufferedImage.getRGB(x, y);
/* 43 */         nativeImage.method_61941(x, y, argb);
/*    */       } 
/*    */     } 
/*    */     
/* 47 */     return new AutoCleaningDynamicTexture(nativeImage);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\ServerHeightmaps$NamedImage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */