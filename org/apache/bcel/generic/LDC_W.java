/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import org.apache.bcel.util.ByteSequence;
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
/*    */ public class LDC_W
/*    */   extends LDC
/*    */ {
/*    */   LDC_W() {}
/*    */   
/*    */   public LDC_W(int index) {
/* 39 */     super(index);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 47 */     setIndex(bytes.readUnsignedShort());
/*    */     
/* 49 */     setOpcode((short)19);
/* 50 */     setLength(3);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LDC_W.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */