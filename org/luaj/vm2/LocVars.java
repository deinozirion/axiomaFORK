/*    */ package org.luaj.vm2;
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
/*    */ public class LocVars
/*    */ {
/*    */   public LuaString varname;
/*    */   public int startpc;
/*    */   public int endpc;
/*    */   
/*    */   public LocVars(LuaString varname, int startpc, int endpc) {
/* 46 */     this.varname = varname;
/* 47 */     this.startpc = startpc;
/* 48 */     this.endpc = endpc;
/*    */   }
/*    */   
/*    */   public String tojstring() {
/* 52 */     return "" + this.varname + " " + this.varname + "-" + this.startpc;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\LocVars.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */