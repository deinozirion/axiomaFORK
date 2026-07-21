/*    */ package com.moulberry.axiom.editor.styles;
/*    */ 
/*    */ import net.minecraft.class_2540;
/*    */ 
/*    */ public final class Theme extends Record {
/*    */   private final String name;
/*    */   private final String baseTheme;
/*    */   private final StyleHelper.ModifiedStyleValues values;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/styles/StyleHelper$Theme;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #18	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/styles/StyleHelper$Theme;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/styles/StyleHelper$Theme;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #18	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/styles/StyleHelper$Theme;
/*    */   }
/*    */   
/* 18 */   public Theme(String name, String baseTheme, StyleHelper.ModifiedStyleValues values) { this.name = name; this.baseTheme = baseTheme; this.values = values; } public String name() { return this.name; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/styles/StyleHelper$Theme;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #18	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/editor/styles/StyleHelper$Theme;
/* 18 */     //   0	8	1	o	Ljava/lang/Object; } public String baseTheme() { return this.baseTheme; } public StyleHelper.ModifiedStyleValues values() { return this.values; }
/*    */    public String convertToBase64() {
/* 20 */     class_2540 friendlyByteBuf = new class_2540(Unpooled.buffer());
/* 21 */     friendlyByteBuf.method_52998(31325);
/*    */     
/* 23 */     friendlyByteBuf.method_52997(0);
/*    */     
/* 25 */     friendlyByteBuf.method_10788(this.name, 64);
/* 26 */     friendlyByteBuf.method_10788(this.baseTheme, 64);
/* 27 */     this.values.write(friendlyByteBuf);
/*    */     
/* 29 */     byte[] bytes = new byte[friendlyByteBuf.writerIndex()];
/* 30 */     friendlyByteBuf.method_52952(0, bytes);
/* 31 */     return "AS" + Base64.getEncoder().encodeToString(bytes);
/*    */   }
/*    */   @Nullable
/*    */   public static Theme convertFromBase64(String base64) {
/*    */     try {
/* 36 */       if (!base64.startsWith("AS")) {
/* 37 */         return null;
/*    */       }
/* 39 */       base64 = base64.substring(2);
/*    */       
/* 41 */       byte[] bytes = Base64.getDecoder().decode(base64);
/* 42 */       class_2540 byteBuf = new class_2540(Unpooled.wrappedBuffer(bytes));
/* 43 */       if (byteBuf.readShort() != 31325) {
/* 44 */         return null;
/*    */       }
/*    */       
/* 47 */       byteBuf.readByte();
/*    */       
/* 49 */       String name = byteBuf.method_10800(64);
/* 50 */       String baseTheme = byteBuf.method_10800(64);
/*    */       
/* 52 */       StyleHelper.ModifiedStyleValues modifiedStyleValues = StyleHelper.ModifiedStyleValues.read(byteBuf);
/* 53 */       if (modifiedStyleValues == null) {
/* 54 */         return null;
/*    */       }
/*    */       
/* 57 */       return new Theme(name, baseTheme, modifiedStyleValues);
/* 58 */     } catch (Exception e) {
/* 59 */       return null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\styles\StyleHelper$Theme.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */