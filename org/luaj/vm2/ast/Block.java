/*    */ package org.luaj.vm2.ast;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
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
/*    */ public class Block
/*    */   extends Stat
/*    */ {
/* 29 */   public List<Stat> stats = new ArrayList<>();
/*    */   public NameScope scope;
/*    */   
/*    */   public void add(Stat s) {
/* 33 */     if (s == null)
/*    */       return; 
/* 35 */     this.stats.add(s);
/*    */   }
/*    */ 
/*    */   
/*    */   public void accept(Visitor visitor) {
/* 40 */     visitor.visit(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\ast\Block.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */