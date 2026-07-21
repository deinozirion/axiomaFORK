/*    */ package org.luaj.vm2.ast;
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
/*    */ public class Chunk
/*    */   extends SyntaxElement
/*    */ {
/*    */   public final Block block;
/*    */   
/*    */   public Chunk(Block b) {
/* 28 */     this.block = b;
/*    */   }
/*    */   
/*    */   public void accept(Visitor visitor) {
/* 32 */     visitor.visit(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\ast\Chunk.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */