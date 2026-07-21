/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.bytes.ByteArrayList;
/*    */ import java.io.IOException;
/*    */ import java.io.OutputStream;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ import net.minecraft.class_124;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_338;
/*    */ 
/*    */ public class Utf8ChatOutputStream
/*    */   extends OutputStream
/*    */ {
/* 15 */   private final ByteArrayList byteList = new ByteArrayList();
/*    */   private final class_338 chat;
/*    */   private final class_124 formatting;
/*    */   
/*    */   public Utf8ChatOutputStream(class_124 formatting) {
/* 20 */     this.formatting = formatting;
/* 21 */     this.chat = (class_310.method_1551()).field_1705.method_1743();
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(int i) throws IOException {
/* 26 */     if (i == 10) {
/* 27 */       int size = this.byteList.size();
/* 28 */       byte[] bytes = new byte[size];
/* 29 */       this.byteList.getElements(0, bytes, 0, size);
/* 30 */       String content = new String(bytes, StandardCharsets.UTF_8);
/* 31 */       this.chat.method_1812((class_2561)class_2561.method_43470(content).method_27692(this.formatting));
/* 32 */       this.byteList.clear();
/*    */       return;
/*    */     } 
/* 35 */     byte value = (byte)i;
/* 36 */     if (value >= 0 && value < 32) {
/*    */       return;
/*    */     }
/* 39 */     this.byteList.add((byte)i);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\Utf8ChatOutputStream.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */