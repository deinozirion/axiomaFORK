/*    */ package com.moulberry.axiom.editor.windows.clipboard;
/*    */ 
/*    */ import com.moulberry.axiom.MissingTextureImage;
/*    */ import com.moulberry.axiom.utils.DynamicTextureSupplier;
/*    */ import net.minecraft.class_1043;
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
/*    */ public final class Thumbnail
/*    */   extends Record
/*    */ {
/*    */   private final DynamicTextureSupplier textureSupplier;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$Thumbnail;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #52	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$Thumbnail;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$Thumbnail;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #52	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$Thumbnail;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$Thumbnail;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #52	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/editor/windows/clipboard/BlueprintBrowserWindow$Thumbnail;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Thumbnail(DynamicTextureSupplier textureSupplier) {
/* 52 */     this.textureSupplier = textureSupplier; } public DynamicTextureSupplier textureSupplier() { return this.textureSupplier; }
/*    */    public class_1043 getTextureOrMissing() {
/* 54 */     return (this.textureSupplier != null) ? this.textureSupplier.get() : MissingTextureImage.getDynamicTexture();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\clipboard\BlueprintBrowserWindow$Thumbnail.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */