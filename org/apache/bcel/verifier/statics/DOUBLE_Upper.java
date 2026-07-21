/*    */ package org.apache.bcel.verifier.statics;
/*    */ 
/*    */ import org.apache.bcel.generic.Type;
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
/*    */ public final class DOUBLE_Upper
/*    */   extends Type
/*    */ {
/* 28 */   private static final DOUBLE_Upper singleton = new DOUBLE_Upper();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static DOUBLE_Upper theInstance() {
/* 36 */     return singleton;
/*    */   }
/*    */ 
/*    */   
/*    */   private DOUBLE_Upper() {
/* 41 */     super((byte)15, "Double_Upper");
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\statics\DOUBLE_Upper.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */