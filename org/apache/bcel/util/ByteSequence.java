/*    */ package org.apache.bcel.util;
/*    */ 
/*    */ import java.io.ByteArrayInputStream;
/*    */ import java.io.DataInputStream;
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
/*    */ public final class ByteSequence
/*    */   extends DataInputStream
/*    */ {
/*    */   private final ByteArrayStream byteStream;
/*    */   
/*    */   private static final class ByteArrayStream
/*    */     extends ByteArrayInputStream
/*    */   {
/*    */     ByteArrayStream(byte[] bytes) {
/* 31 */       super(bytes);
/*    */     }
/*    */ 
/*    */     
/*    */     int getPosition() {
/* 36 */       return this.pos;
/*    */     }
/*    */     
/*    */     void unreadByte() {
/* 40 */       if (this.pos > 0) {
/* 41 */         this.pos--;
/*    */       }
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ByteSequence(byte[] bytes) {
/* 49 */     super(new ByteArrayStream(bytes));
/* 50 */     this.byteStream = (ByteArrayStream)this.in;
/*    */   }
/*    */   
/*    */   public int getIndex() {
/* 54 */     return this.byteStream.getPosition();
/*    */   }
/*    */   
/*    */   void unreadByte() {
/* 58 */     this.byteStream.unreadByte();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\ByteSequence.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */