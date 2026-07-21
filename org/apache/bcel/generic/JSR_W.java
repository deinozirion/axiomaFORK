/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import java.io.DataOutputStream;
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
/*    */ public class JSR_W
/*    */   extends JsrInstruction
/*    */ {
/*    */   JSR_W() {}
/*    */   
/*    */   public JSR_W(InstructionHandle target) {
/* 36 */     super((short)201, target);
/* 37 */     setLength(5);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void accept(Visitor v) {
/* 48 */     v.visitStackProducer(this);
/* 49 */     v.visitBranchInstruction(this);
/* 50 */     v.visitJsrInstruction(this);
/* 51 */     v.visitJSR_W(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream out) throws IOException {
/* 61 */     setIndex(getTargetOffset());
/* 62 */     out.writeByte(getOpcode());
/* 63 */     out.writeInt(getIndex());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 71 */     setIndex(bytes.readInt());
/* 72 */     setLength(5);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\JSR_W.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */