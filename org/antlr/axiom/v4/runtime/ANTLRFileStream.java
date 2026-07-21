/*    */ package org.antlr.axiom.v4.runtime;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import org.antlr.axiom.v4.runtime.misc.Utils;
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
/*    */ public class ANTLRFileStream
/*    */   extends ANTLRInputStream
/*    */ {
/*    */   protected String fileName;
/*    */   
/*    */   public ANTLRFileStream(String fileName) throws IOException {
/* 22 */     this(fileName, (String)null);
/*    */   }
/*    */   
/*    */   public ANTLRFileStream(String fileName, String encoding) throws IOException {
/* 26 */     this.fileName = fileName;
/* 27 */     load(fileName, encoding);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(String fileName, String encoding) throws IOException {
/* 33 */     this.data = Utils.readFile(fileName, encoding);
/* 34 */     this.n = this.data.length;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getSourceName() {
/* 39 */     return this.fileName;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\ANTLRFileStream.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */