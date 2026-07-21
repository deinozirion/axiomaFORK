/*    */ package org.antlr.axiom.v4.runtime.tree.pattern;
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
/*    */ class TextChunk
/*    */   extends Chunk
/*    */ {
/*    */   private final String text;
/*    */   
/*    */   public TextChunk(String text) {
/* 27 */     if (text == null) {
/* 28 */       throw new IllegalArgumentException("text cannot be null");
/*    */     }
/*    */     
/* 31 */     this.text = text;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final String getText() {
/* 41 */     return this.text;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 52 */     return "'" + this.text + "'";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\tree\pattern\TextChunk.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */