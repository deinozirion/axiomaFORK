/*    */ package org.luaj.vm2.ast;
/*    */ 
/*    */ import org.luaj.vm2.LuaValue;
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
/*    */ public class Variable
/*    */ {
/*    */   public final String name;
/*    */   public final NameScope definingScope;
/*    */   public boolean isupvalue;
/*    */   public boolean hasassignments;
/*    */   public LuaValue initialValue;
/*    */   
/*    */   public Variable(String name) {
/* 52 */     this.name = name;
/* 53 */     this.definingScope = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public Variable(String name, NameScope definingScope) {
/* 58 */     this.name = name;
/* 59 */     this.definingScope = definingScope;
/*    */   }
/*    */   public boolean isLocal() {
/* 62 */     return (this.definingScope != null);
/*    */   } public boolean isConstant() {
/* 64 */     return (!this.hasassignments && this.initialValue != null);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\ast\Variable.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */