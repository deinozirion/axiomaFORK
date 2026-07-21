/*    */ package org.luaj.vm2.ast;
/*    */ 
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
/*    */ public class TableConstructor
/*    */   extends Exp
/*    */ {
/*    */   public List<TableField> fields;
/*    */   
/*    */   public void accept(Visitor visitor) {
/* 31 */     visitor.visit(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\ast\TableConstructor.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */